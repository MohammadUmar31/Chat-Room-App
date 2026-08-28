package com.example.chatroomapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatroomapp.repository.AuthViewModel


import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.chatroomapp.database.Result

@Composable
fun SignUpScreen(
    authViewModel: AuthViewModel,
    onNavigateToLogin : () -> Unit,
    onSignUpSuccess : () -> Unit
){
    var email by remember{ mutableStateOf("") }
    var password by remember{mutableStateOf("")}
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }

    val context = LocalContext.current

    val authResult by authViewModel.authResult.observeAsState()

    LaunchedEffect(authResult) {
        when(val result = authResult){
            is Result.Success->{
                Toast.makeText(context,"Sign Up Successful", Toast.LENGTH_SHORT).show()
                onSignUpSuccess()
                authViewModel.clearAuthResult()
            }
            is Result.Error->{
                Toast.makeText(context, "Sign Up Failed: ${(result as Result.Error).exception.message}", Toast.LENGTH_SHORT).show()
                authViewModel.clearAuthResult()
            }
            else ->{

            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text="Sign Up",
            fontSize = 30.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(
            value = firstName,
            onValueChange = {firstName=it},
            label={Text("First Name")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp,end=16.dp)
        )
        OutlinedTextField(
            value = lastName,
            onValueChange = {lastName=it},
            label={Text("Last Name")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp,end=16.dp)
        )
        OutlinedTextField(
            value = email,
            onValueChange = {email=it},
            label={Text("Email")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp,end=16.dp)
        )
        OutlinedTextField(
            value = password,
            onValueChange = {password=it},
            label={Text("Password")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp,end=16.dp),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            onClick = {
                authViewModel.signUp(email,password,firstName,lastName)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Sign Up")
        }
        Text(
            text="Already have an account? Sign in",
            modifier = Modifier.clickable{onNavigateToLogin()}
        )
    }
}