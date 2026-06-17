package app.creation.customlayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintSet
import androidx.constraintlayout.compose.Dimension
import app.creation.customlayout.ui.theme.CustomLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomLayoutTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.fillMaxSize().padding(innerPadding))
                }
            }
        }
    }
}

//@Composable
//fun MainScreen(modifier: Modifier = Modifier){
/*
* Contains: Guideline, Barrier, bias, opposing constraints,
* Dimension, chains, margins, */
//    ConstraintLayout(
//        Modifier.size(width = 350.dp,
//            height = 220.dp)
//            .background(color = Color.Black)) {
//        val (button1, button2, button3) = createRefs()
////        val guide = createGuidelineFromStart(fraction = .60f)
//        val barrier = createEndBarrier(button1, button2)
////        createGuidelineFromBottom(offset = 60.dp)
//
//        MyButton("Button1",
//            modifier = Modifier.width(100.dp).constrainAs(button1){
//                top.linkTo(parent.top, margin = 30.dp)
//                start.linkTo(parent.start, margin = 8.dp)
//            })
//        MyButton("Button2",
//            modifier = Modifier.width(200.dp).constrainAs(button2){
//                top.linkTo(button1.bottom, margin = 20.dp)
//                start.linkTo(parent.start, margin = 8.dp)
//            })
//        MyButton("Button3",
//            modifier = Modifier.constrainAs(button3){
//                linkTo(parent.top, parent.bottom,
//                    topMargin = 8.dp, bottomMargin = 8.dp)
//                linkTo(button1.end, parent.end,
//                    startMargin = 30.dp,
//                    endMargin = 8.dp)
//                start.linkTo(barrier, margin = 30.dp)
//                width = Dimension.fillToConstraints
//                height = Dimension.fillToConstraints
//            })
//    }
//}


//object ButtonOne //Singleton object
//// Constraint set (for reusability).
//private fun myConstraintSet(margin: Dp) : ConstraintSet{
//    return ConstraintSet{
//        val button1 = createRefFor(ButtonOne)
//
//        constrain(button1){
//            linkTo(parent.top, parent.bottom,
//                topMargin = margin, bottomMargin = margin)
//            linkTo(parent.start, parent.end,
//                startMargin = margin, endMargin = margin)
//            width = Dimension.fillToConstraints
//            height = Dimension.fillToConstraints
//        }
//    }
//}
//@Composable
//fun MainScreen(modifier: Modifier = Modifier){
//    val constraints = myConstraintSet(margin = 8.dp)
//    ConstraintLayout(
//        constraintSet = constraints,
//        modifier = Modifier
//            .size(width = 200.dp,
//                height = 200.dp)
//            .background(
//                color = Color.Black
//            )
//    ) {
//        MyButton("Button1",
//            Modifier.size(200.dp)
//                .layoutId(ButtonOne))
//    }
//}

@Composable
fun MainScreen(modifier: Modifier = Modifier){
    ConstraintLayout(
        Modifier.size(width = 350.dp,
            height = 250.dp)
            .background(
                color = Color.Black
            )
    ) {
        val (buttonX, buttonY, buttonZ) = createRefs()
        val barrierToTheEndOfComponents = createEndBarrier(buttonX, buttonY)
        MyButton(text = "Turn On",
            Modifier.width(100.dp)
                .constrainAs(buttonX){
                    linkTo(parent.top, buttonY.top)
                    start.linkTo(parent.start, margin = 8.dp)
                })
        MyButton(text = "Turn Off",
            Modifier.width(200.dp)
                .constrainAs(buttonY){
                    linkTo(buttonX.bottom, parent.bottom)
                    start.linkTo(parent.start, margin = 8.dp)
                })
        MyButton(text = "Light\nStatus",
            Modifier
                .constrainAs(buttonZ){
                    linkTo(parent.top, parent.bottom,
                        topMargin = 8.dp,
                        bottomMargin = 8.dp)
                    linkTo(buttonX.end, parent.end,
                        startMargin = 30.dp,
                        endMargin = 8.dp)
                    start.linkTo(barrierToTheEndOfComponents, margin = 30.dp)
                    width = Dimension.fillToConstraints
                    height = Dimension.fillToConstraints
                })
    }
}

@Composable
fun MyButton(text: String, modifier: Modifier = Modifier){
    Button(onClick = {},
        modifier = modifier) {
        Text(text)
    }
}

@Preview(showBackground = false)
@Composable
fun MainScreenPreview(){
    CustomLayoutTheme {
        MainScreen(Modifier.fillMaxSize())
    }
}