package com.example.petfinder.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.i18n.phonenumbers.PhoneNumberUtil
import java.util.Locale

@Composable
fun RegisterScreen(
    onCreateAccountClick: () -> Unit,
    onBackToLoginClick: () -> Unit
) {
    var profileImage by remember { mutableStateOf<Uri?>(null) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        profileImage = uri
    }

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPhone(phone: String): Boolean {
        return try {
            val util = PhoneNumberUtil.getInstance()
            val cleanPhone = phone.replace(" ", "")
            val number = util.parse(cleanPhone, null)
            util.isValidNumber(number)
        } catch (e: Exception) {
            false
        }
    }

    fun getPhoneCountry(phone: String): String {
        return try {
            val util = PhoneNumberUtil.getInstance()
            val cleanPhone = phone.replace(" ", "")
            val number = util.parse(cleanPhone, null)
            val regionCode = util.getRegionCodeForNumber(number)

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
    val passwordValid = password.length >= 6
    val passwordsMatch = password == confirmPassword

    val formValid = name.isNotBlank() &&
            emailValid &&
            phoneValid &&
            city.isNotBlank() &&
            passwordValid &&
            passwordsMatch

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6FAF8))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Crear cuenta",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E4B),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Text(
            text = "Únete a PetFinder y ayuda a reunir mascotas con sus dueños.",
            color = Color(0xFF5F7D73),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFDDEFE7))
                        .clickable {
                            imagePicker.launch("image/*")
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (profileImage != null) {
                        Image(
                            painter = rememberAsyncImagePainter(profileImage),
                            contentDescription = "Foto de perfil",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(
                            text = "+",
                            style = MaterialTheme.typography.displayMedium,
                            color = Color(0xFF1B5E4B)
                        )
                    }
                }

                Text(
                    text = "Foto de perfil opcional",
                    color = Color(0xFF5F7D73),
                    modifier = Modifier.padding(top = 8.dp)
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { newValue ->
                        name = newValue.filter { it.isLetter() || it.isWhitespace() }
                    },
                    label = { Text("Nombre completo") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo electrónico") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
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
                        phone = newValue.filter {
                            it.isDigit() || it == '+' || it == ' '
                        }
                    },
                    label = { Text("Teléfono con código de país") },
                    placeholder = { Text("+505 88888888") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = phone.isNotEmpty() && !phoneValid,
                    supportingText = {
                        when {
                            phone.isEmpty() -> Text("Ejemplo: +505 88888888")
                            phoneValid -> Text("País detectado: $detectedCountry")
                            else -> Text("Número inválido")
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("Ciudad") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = password.isNotEmpty() && !passwordValid,
                    supportingText = {
                        if (password.isNotEmpty() && !passwordValid) {
                            Text("Mínimo 6 caracteres")
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirmar contraseña") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = confirmPassword.isNotEmpty() && !passwordsMatch,
                    supportingText = {
                        if (confirmPassword.isNotEmpty() && !passwordsMatch) {
                            Text("Las contraseñas no coinciden")
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                Button(
                    onClick = onCreateAccountClick,
                    enabled = formValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E4B)
                    )
                ) {
                    Text("Crear cuenta")
                }

                OutlinedButton(
                    onClick = onBackToLoginClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text("Ya tengo cuenta")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}