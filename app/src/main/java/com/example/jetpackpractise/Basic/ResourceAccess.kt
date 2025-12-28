package com.example.jetpackcomposs.Basic

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text


import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.jetpackpractise.R



@Composable
fun AccessString(){
  Box(
      modifier = Modifier.fillMaxSize(),
      contentAlignment = Alignment.Center
  ){

      Text(
          text = stringResource(R.string.app_name),
          color = colorResource(R.color.purple_200),
      )
  }
}

@Composable
fun ImageWidgets(){
//    Box (
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//            ){
//
//        Image(painter = painterResource(R.drawable.images), contentDescription = "Banner Image")
//    }
}


//@Preview(showSystemUi = true)
//
//@Composable
//fun ImagePreviw(){
//    ImageWidgets()
//}