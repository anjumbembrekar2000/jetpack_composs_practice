import android.widget.Button
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AnnotationStringList() {
    val uriHandler = LocalUriHandler.current

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val annotatedText = buildAnnotatedString {
            append("Testing link example. Click ")

            pushStringAnnotation(
                tag = "URL",
                annotation = "https://www.google.com"
            )
            withStyle(
                style = SpanStyle(
                    color = Color.Blue,
                    textDecoration = TextDecoration.Underline
                )
            ) {
                append("here")
            }
            pop()

            append(" to open Google.")
        }

        ClickableText(
            text = annotatedText,
            onClick = { offset ->
                annotatedText.getStringAnnotations(tag = "URL", start = offset, end = offset)
                    .firstOrNull()?.let { annotation ->
                        uriHandler.openUri(annotation.item)
                    }
            }
        )
    }
}


//Button
@Composable
fun filledButton(){
//    val context = LocalContext.current;
//
//
//   Box(
//       modifier = Modifier.fillMaxSize(),
//       contentAlignment = Alignment.Center
//   ){
//       Button(
//           onClick = {
//
//               Toast.makeText(context,"",Toast.LENGTH_SHORT).show()
//           }
//       )
//       {
//           Text(text = "Filled Button")
//
//
//       }
//   }

}

//tonel button
@Composable
fun tonelButton(){
//    val context = LocalContext.current;
//
//
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ){
//        OutlinedButton(
//            onClick = {
//
//                Toast.makeText(context,"",Toast.LENGTH_SHORT).show()
//            }
//        )
//        {
//            Text(text = "Filled Button")
//
//
//        }
//    }

}

//@Preview(showBackground = true, showSystemUi = true)
//
//@Composable
//fun AnnotationStringListPreview() {
//   // AnnotationStringList()
//    tonelButton()
//}
