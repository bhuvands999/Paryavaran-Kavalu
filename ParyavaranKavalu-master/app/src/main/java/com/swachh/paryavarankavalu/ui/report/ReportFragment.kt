package com.swachh.paryavarankavalu.ui.report

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabel
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.repository.ReportRepository
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout
import com.swachh.paryavarankavalu.ui.main.MainActivity
import java.io.File
import java.util.Locale

class ReportFragment : Fragment() {
    private var selectedWasteType: String? = null
    private var capturedPhotoUri: Uri? = null
    private val wasteCards = mutableMapOf<String, MaterialCardView>()
    private lateinit var photoPreview: ImageView
    private lateinit var photoHint: TextView
    private lateinit var submitButton: MaterialButton
    private lateinit var notesInput: EditText
    private lateinit var analysisText: TextView

    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { saved ->
            if (saved) {
                capturedPhotoUri?.let { uri ->
                    photoPreview.setImageURI(uri)
                    photoPreview.visibility = View.VISIBLE
                    photoHint.text = "Photo captured. Tap to retake."
                    analyzePhoto(uri)
                    updateSubmitState()
                }
            } else {
                capturedPhotoUri = null
                updateSubmitState()
            }
        }

    private val cameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) openCamera() else Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show()
        }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val context = requireContext()
        return ScrollView(context).apply {
            setBackgroundColor(context.getColor(R.color.background))
            addView(context.verticalLayout(16).apply {
                addView(TextView(context).apply {
                    text = "New Waste Report"
                    styleText(24f, context.getColor(R.color.text_primary), true)
                })
                addView(cameraCard())
                analysisText = TextView(context).apply {
                    text = "AI suggestion will appear after photo capture."
                    styleText(13f, context.getColor(R.color.text_secondary))
                }
                addView(analysisText)
                addView(TextView(context).apply {
                    text = "Waste Type"
                    styleText(16f, context.getColor(R.color.text_primary), true)
                })
                addView(wasteGrid())
                addView(TextView(context).apply {
                    text = "Location: 12.9716, 77.5946\nAuto-detected"
                    styleText(14f, context.getColor(R.color.text_secondary))
                })
                notesInput = EditText(context).apply {
                    hint = "Any extra details? (optional)"
                    minLines = 3
                    maxLines = 4
                    setBackgroundResource(R.drawable.outline_dashed)
                    setPadding(context.dp(12), context.dp(10), context.dp(12), context.dp(10))
                }
                addView(notesInput)
                submitButton = MaterialButton(context).apply {
                    text = "Submit Report"
                    isEnabled = false
                    layoutParams = android.widget.LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        context.dp(56)
                    )
                    setOnClickListener { submitReport() }
                }
                addView(submitButton)
            })
        }
    }

    private fun cameraCard(): View {
        val context = requireContext()
        return MaterialCardView(context).apply {
            radius = context.dp(16).toFloat()
            strokeWidth = context.dp(1)
            strokeColor = context.getColor(R.color.divider)
            layoutParams = android.widget.LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                context.dp(300)
            )
            addView(context.verticalLayout(12, Gravity.CENTER).apply {
                photoPreview = ImageView(context).apply {
                    visibility = View.GONE
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    layoutParams = android.widget.LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        1f
                    )
                }
                addView(photoPreview)
                addView(ImageView(context).apply {
                    setImageResource(android.R.drawable.ic_menu_camera)
                    layoutParams = android.widget.LinearLayout.LayoutParams(context.dp(56), context.dp(56))
                })
                photoHint = TextView(context).apply {
                    text = "Tap to capture waste photo"
                    gravity = Gravity.CENTER
                    styleText(14f, context.getColor(R.color.text_secondary))
                }
                addView(photoHint)
            })
            setOnClickListener { ensureCameraPermissionAndOpen() }
        }
    }

    private fun wasteGrid(): View {
        val context = requireContext()
        return GridLayout(context).apply {
            columnCount = 2
            listOf("Plastic Waste", "Bio-degradable", "E-waste", "Construction Debris").forEach { type ->
                val card = MaterialCardView(context).apply {
                    radius = context.dp(12).toFloat()
                    cardElevation = context.dp(2).toFloat()
                    strokeWidth = context.dp(1)
                    strokeColor = context.getColor(R.color.divider)
                    layoutParams = ViewGroup.MarginLayoutParams(
                        (resources.displayMetrics.widthPixels - context.dp(56)) / 2,
                        context.dp(104)
                    ).apply {
                        setMargins(0, 0, context.dp(8), context.dp(8))
                    }
                    addView(TextView(context).apply {
                        text = type
                        gravity = Gravity.CENTER
                        styleText(13f, context.getColor(R.color.text_primary), true)
                    })
                    setOnClickListener {
                        selectWasteType(type)
                        Toast.makeText(context, "$type selected", Toast.LENGTH_SHORT).show()
                        updateSubmitState()
                    }
                }
                wasteCards[type] = card
                addView(card)
            }
        }
    }

    private fun ensureCameraPermissionAndOpen() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openCamera()
        } else {
            cameraPermission.launch(Manifest.permission.CAMERA)
        }
    }

    private fun openCamera() {
        val imagesDir = File(requireContext().cacheDir, "images").apply { mkdirs() }
        val imageFile = File.createTempFile("waste_", ".jpg", imagesDir)
        capturedPhotoUri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            imageFile
        )
        takePicture.launch(capturedPhotoUri)
    }

    private fun updateSubmitState() {
        submitButton.isEnabled = capturedPhotoUri != null && selectedWasteType != null
    }

    private fun selectWasteType(type: String) {
        selectedWasteType = type
        wasteCards.forEach { (label, card) ->
            val selected = label == type
            card.strokeWidth = requireContext().dp(if (selected) 3 else 1)
            card.strokeColor = requireContext().getColor(if (selected) R.color.primary_green else R.color.divider)
            card.cardElevation = requireContext().dp(if (selected) 6 else 2).toFloat()
        }
        updateSubmitState()
    }

    private fun analyzePhoto(photoUri: Uri) {
        analysisText.text = "Analyzing photo..."
        val image = try {
            InputImage.fromFilePath(requireContext(), photoUri)
        } catch (error: Exception) {
            analysisText.text = "Could not analyze image. Please select waste type manually."
            return
        }

        ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)
            .process(image)
            .addOnSuccessListener { labels ->
                val suggestion = WastePhotoSuggestion.fromLabels(labels)
                selectWasteType(suggestion.wasteType)
                analysisText.text = "AI detected: ${suggestion.summary}"
                if (notesInput.text.isNullOrBlank()) {
                    notesInput.setText(suggestion.description)
                }
            }
            .addOnFailureListener {
                analysisText.text = "AI suggestion unavailable. Please select waste type manually."
            }
    }

    private fun submitReport() {
        val wasteType = selectedWasteType ?: return
        val photoUri = capturedPhotoUri ?: return
        ReportRepository.addReport(
            wasteType = wasteType,
            notes = notesInput.text.toString(),
            latitude = 12.9716,
            longitude = 77.5946,
            photoUrl = photoUri.toString()
        )
        Toast.makeText(context, "Report submitted", Toast.LENGTH_SHORT).show()
        (activity as? MainActivity)?.openHome()
    }
}

private data class WastePhotoSuggestion(
    val wasteType: String,
    val summary: String,
    val description: String
) {
    companion object {
        fun fromLabels(labels: List<ImageLabel>): WastePhotoSuggestion {
            val detected = labels
                .sortedByDescending { it.confidence }
                .take(4)
                .map { it.text.lowercase(Locale.getDefault()) }

            val joined = detected.joinToString(", ").ifBlank { "waste material" }
            val type = when {
                detected.any { it.containsAny("bottle", "plastic", "bag", "container", "packaging", "wrapper") } -> "Plastic Waste"
                detected.any { it.containsAny("food", "plant", "leaf", "vegetable", "fruit", "organic") } -> "Bio-degradable"
                detected.any { it.containsAny("electronics", "computer", "phone", "cable", "wire", "battery") } -> "E-waste"
                detected.any { it.containsAny("brick", "concrete", "wood", "metal", "construction", "rubble") } -> "Construction Debris"
                else -> "Plastic Waste"
            }
            val description = when (type) {
                "Bio-degradable" -> "Possible organic or biodegradable waste visible in the photo. Recommended action: collect separately for composting or municipal organic-waste pickup."
                "E-waste" -> "Possible electronic waste visible in the photo. Recommended action: handle separately and route to an authorized e-waste collection point."
                "Construction Debris" -> "Possible construction debris visible in the photo. Recommended action: arrange debris pickup and keep it separate from household waste."
                else -> "Possible plastic or dry waste visible in the photo. Recommended action: collect, segregate, and route for recycling or municipal pickup."
            }
            return WastePhotoSuggestion(type, joined, description)
        }

        private fun String.containsAny(vararg needles: String): Boolean =
            needles.any { contains(it) }
    }
}
