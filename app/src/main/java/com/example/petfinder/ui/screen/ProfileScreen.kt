package com.example.petfinder.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.google.i18n.phonenumbers.PhoneNumberUtil
import java.util.Locale

@Composable
fun ProfileScreen(
    onBackClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var name by remember { mutableStateOf("Mario") }
    var email by remember { mutableStateOf("mario@email.com") }
    var phone by remember { mutableStateOf("+505 88888888") }
    var address by remember { mutableStateOf("Managua, Nicaragua") }

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPhone(phone: String): Boolean {
        return try {
            val phoneUtil = PhoneNumberUtil.getInstance()
            val cleanPhone = phone.replace(" ", "") // 🔥 elimina espacios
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

    val emailValid = isValidEmail(email)
    val phoneValid = isValidPhone(phone)
    val detectedCountry = getPhoneCountry(phone)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Mi perfil",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = name,
            onValueChange = { newValue ->
                // ✔ Solo letras y espacios
                name = newValue.filter { it.isLetter() || it.isWhitespace() }
            },
            label = { Text("Nombre") },
            isError = name.isNotEmpty() && name.any { it.isDigit() },
            supportingText = {
                if (name.isNotEmpty() && name.any { it.isDigit() }) {
                    Text("El nombre solo puede contener letras")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = email.isNotEmpty() && !emailValid,
            supportingText = {
                if (email.isNotEmpty() && !emailValid) {
                    Text("Ingrese un correo válido")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { newValue ->
                // ✔ permite números, + y espacio
                phone = newValue.filter { it.isDigit() || it == '+' || it == ' ' }
            },
            label = { Text("Teléfono con código de país") },
            placeholder = { Text("+505 88888888") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            isError = phone.isNotEmpty() && !phoneValid,
            supportingText = {
                when {
                    phone.isEmpty() -> Text("Ejemplo: +505 88888888")
                    phoneValid -> Text("País detectado: $detectedCountry")
                    else -> Text("Número inválido. Incluya código de país")
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Dirección / zona") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        Text(
            text = "Reportes publicados: 2",
            modifier = Modifier.padding(top = 16.dp)
        )

        Button(
            onClick = { },
            enabled = emailValid && phoneValid,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
        ) {
            Text("Guardar cambios")
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Volver al inicio")
        }

        OutlinedButton(
            onClick = onLogoutClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Cerrar sesión")
        }
    }
}