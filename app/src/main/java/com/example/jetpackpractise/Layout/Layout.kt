package com.example.jetpackpractise.Layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun columnLayout(){
  Box(modifier = Modifier
      .fillMaxSize()
      .background(Color.Red), contentAlignment = Alignment.Center,){
      Column() {

          Text(
              modifier = Modifier.padding(10.dp),
            text =   "Text1"
          )
          Text("Text1")
          Text("Text1")
          Text("Text1")
          Text("Text1")
          Text("Text1")

      }
  }
}

@Composable
fun RowLayout(){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Row() {

            Text(
                modifier = Modifier.padding(10.dp),
                text =   "Text1"
            )
            Text("Text1")
            Text("Text1")
            Text("Text1")
            Text("Text1")
            Text("Text1")

        }
    }
}

//box
@Composable
fun boxLayout(){
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.Red), contentAlignment = Alignment.Center){
        Box(modifier = Modifier
            .fillMaxSize()
            .background(Color.White), contentAlignment = Alignment.Center ){

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleBottomSheetExample() {
    var openSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        // 👇 Button to open BottomSheet
        Button(onClick = { openSheet = true }) {
            Text("Open Bottom Sheet")
        }

        // 👇 Actual BottomSheet
        if (openSheet) {
            ModalBottomSheet(
                onDismissRequest = { openSheet = false },
                sheetState = sheetState
            ) {
                // Sheet Content
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("This is a Bottom Sheet")
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(onClick = { openSheet = false }) {
                        Text("Close")
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun practiceUI(){

    var openSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)



Box( modifier = Modifier.fillMaxSize(),
      contentAlignment = Alignment.Center){
    Button(
        onClick = {
            openSheet = true
        }) {
        Text(text = "Bottomsheet")
    }
}


    if(openSheet){
        ModalBottomSheet(
            onDismissRequest = { openSheet = false },
            sheetState = sheetState){

            Column {
                Text(text = "This is bottomsheet")
            }

        }

        }



}



@Preview (showSystemUi = true)
@Composable
fun columnPreview(){
    practiceUI()
}