package com.example.jetpackpractise.Basic

import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackpractise.R

@Composable
fun Imageview(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center

    ){
        Image(
            painter = painterResource(id = R.drawable.theme),
            contentDescription = "My Image",

            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
        )

    }
}

//@Preview (showSystemUi = true)
//@Composable
//fun ImagePreview(){
//    Imageview()
//}