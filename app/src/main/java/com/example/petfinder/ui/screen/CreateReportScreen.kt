package com.example.petfinder.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.i18n.phonenumbers.PhoneNumberUtil
import java.util.Locale

@Composable
fun CreateReportScreen(
    onSaveReportClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    var dogName by remember { mutableStateOf("") }
    var reportType by remember { mutableStateOf("Perdido") }
    var breedColorSize by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var contactPhone by remember { mutableStateOf("") }
    var contactEmail by remember { mutableStateOf("") }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPhone(phone: String): Boolean {
        return try {
            val phoneUtil = PhoneNumberUtil.getInstance()
            val cleanPhone = phone.replace(" ", "")
            val number = phoneUtil.parse(cleanPhone, null)
            phoneUtil.isValidNumber(number)
        } catch (e: Exception) {
            false
        }
    }

    fun getPhoneCountry(phone: String): String {
        return try {
            val phoneUtil = PhoneNumberUtil.getInstance()
            val cleanPhone = phone.replace(" ", "")
            val number = phoneUtil.parse(cleanPhone, null)
            val regionCode = phoneUtil.getRegionCodeForNumber(number)

            if (regionCode != null) {
                Locale("", regionCode).displayCountry
            } else {
                "Desconocido"
            }
        } catch (e: Exception) {
            "País no detectado"
        }
    }

    val emailValid = isValidEmail(contactEmail)
    val phoneValid = isValidPhone(contactPhone)
    val detectedCountry = getPhoneCountry(contactPhone)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Crear reporte",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = { imagePickerLauncher.launch("image/*") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Subir foto del perro")
        }

        if (selectedImageUri != null) {
            Image(
                painter = rememberAsyncImagePainter(selectedImageUri),
                contentDescription = "Foto del perro",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(top = 8.dp)
            )
        } else {
            Text(
                text = "No se ha seleccionado ninguna foto",
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "La foto del perro es obligatoria",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        OutlinedTextField(
            value = dogName,
            onValueChange = { newValue ->
                dogName = newValue.filter { it.isLetter() || it.isWhitespace() }
            },
            label = { Text("Nombre del perro") },
            supportingText = {
                if (dogName.isBlank()) {
                    Text("Solo se permiten letras")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        )

        Text(
            text = "Tipo de reporte",
            modifier = Modifier.padding(top = 12.dp)
        )

        Row(
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = reportType == "Perdido",
                    onClick = { reportType = "Perdido" }
                )
                Text("Perdido")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = reportType == "Encontrado",
                    onClick = { reportType = "Encontrado" }
                )
                Text("Encontrado")
            }
        }

        OutlinedTextField(
            value = breedColorSize,
            onValueChange = { breedColorSize = it },
            label = { Text("Raza / color / tamaño") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Ubicación o referencia") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descripción") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            minLines = 2
        )

        OutlinedTextField(
            value = contactPhone,
            onValueChange = { newValue ->
                contactPhone = newValue.filter {
                    it.isDigit() || it == '+' || it == ' '
                }
            },
            label = { Text("Teléfono de contacto") },
            placeholder = { Text("+505 88888888") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            isError = contactPhone.isNotEmpty() && !phoneValid,
            supportingText = {
                when {
                    contactPhone.isEmpty() -> Text("Ingrese número con código país")
                    phoneValid -> Text("País detectado: $detectedCountry")
                    else -> Text("Número inválido. Ej: +505 88888888")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        OutlinedTextField(
            value = contactEmail,
            onValueChange = { contactEmail = it },
            label = { Text("Correo de contacto") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = contactEmail.isNotEmpty() && !emailValid,
            supportingText = {
                if (contactEmail.isNotEmpty() && !emailValid) {
                    Text("Ingrese un correo válido")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        Button(
            onClick = onSaveReportClick,
            enabled = selectedImageUri != null &&
                    dogName.isNotBlank() &&
                    phoneValid &&
                    emailValid,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
        ) {
            Text("Guardar reporte")
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Volver")
        }
    }
}