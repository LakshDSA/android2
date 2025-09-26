package com.example.unitconverter

import android.os.Bundle
import android.widget.Toast
import androidx.compose.material3.Text

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UnitConverter(innerPadding)
                }
            }
        }
    }
}
@Composable //i created my own composable
fun UnitConverter(innerPadding: PaddingValues) {

    var inputValue by remember{mutableStateOf("")}
    var outputValue by remember { mutableStateOf("") }
    var inputUnit = remember { mutableStateOf("Meters") }
    var outputUnit by remember { mutableStateOf("Meters") }
    var iExpanded by remember { mutableStateOf(false) }
    var oExpanded by remember { mutableStateOf(false) }
    var conversionFactor = remember { mutableStateOf(1.00) }
    var oconversionFactor = remember { mutableStateOf(1.00) }
    fun convertUnits(){
        val inputValueDouble = inputValue.toDoubleOrNull() ?:0.0
        val result = (inputValueDouble * conversionFactor.value * 100/oconversionFactor.value).roundToInt() / 100.0
        outputValue = result.toString()
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) // this coloumn is also composable
    {
        //here all the UI elements will be stacked below each other
        Text(text = "Unit Converter", style = MaterialTheme.typography.headlineLarge)  //text feild where we can text
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = inputValue,
            onValueChange = {

            inputValue = it //it is used for updating the state (inputValue) so that the text field stays in sync with what the user is typing.
                convertUnits()
            },
            label = {Text(text = "Enter Value")})
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            //input box
            //val context = LocalContext.current
            //here all the UI elements will be next to each other
//            Greeting(
//                name = "Android",
//                modifier = Modifier.padding(innerPadding)
//            )
//            Greeting(
//                name = "Android",
//                modifier = Modifier.padding(innerPadding)
//            )
//            Button(onClick = {Toast.makeText(context, "Thanks for Clicking!", Toast.LENGTH_LONG).show()})
//            {
//                Text(text="My Button")
//            }
            Box {
                //input button
                Button(onClick = { iExpanded = true}) {
                    Text(text = inputUnit.value)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "it is arrow down")
                }
                DropdownMenu(expanded = iExpanded, onDismissRequest = {iExpanded = false}) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeters") },
                        onClick = {
                            iExpanded = false
                            inputUnit.value = "Centimeters"
                            conversionFactor.value = 0.01
                            convertUnits()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meters") },
                        onClick = { iExpanded = false
                            inputUnit.value = "Meters"
                            conversionFactor.value = 1.0
                            convertUnits()}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = { iExpanded = false
                            inputUnit.value = "Feet"
                            conversionFactor.value = 0.3048
                            convertUnits()}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Millimeters") },
                        onClick = {
                            iExpanded = false
                            inputUnit.value = "Millimeters"
                            conversionFactor.value = 0.001
                            convertUnits()}
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))
            //output box
            Box {
                //output button
                Button(onClick = {oExpanded=true}) {
                    Text(text = outputUnit)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "it is arrow down")
                }
                DropdownMenu(expanded = oExpanded, onDismissRequest = {oExpanded = false}) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeters") },
                        onClick = { oExpanded = false
                            outputUnit = "Centimeters"
                            oconversionFactor.value = 0.01
                            convertUnits()}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meters") },
                        onClick = { oExpanded = false
                            outputUnit = "Meters"
                            oconversionFactor.value = 1.00
                            convertUnits()}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = {oExpanded = false
                            outputUnit = "Feet"
                            oconversionFactor.value = 0.3048
                            convertUnits()}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Millimeters") },
                        onClick = {oExpanded = false
                            outputUnit = "Millimeters"
                            oconversionFactor.value = 0.001
                            convertUnits()}
                    )
                }


            }

        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Result: ${outputValue} ${outputUnit}",
             style = MaterialTheme.typography.headlineMedium



            )
    }

}


//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

@Preview(showBackground = true) // creating our own preview of our composable
@Composable
fun UnitConverterPreview(){
    UnitConverter(PaddingValues())
}