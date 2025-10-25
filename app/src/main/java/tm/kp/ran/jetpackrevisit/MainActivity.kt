package tm.kp.ran.jetpackrevisit

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import tm.kp.ran.jetpackrevisit.ui.theme.JetpackRevisitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackRevisitTheme {

                var sp : SharedPreferences
                var edtr : SharedPreferences.Editor


                sp = getSharedPreferences("ran", MODE_PRIVATE)
                edtr=sp.edit()

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "meeting"

                ) {
                    composable("chat/{xyz}") {
                        val name = it.arguments?.getString("xyz")

                        ChatScreen(applicationContext,name,navController,edtr)
                    }
                    composable("meeting",) {
                        MeetingScreen(sp)
                    }
                    composable("calendr") {
                        CalendrScreen()
                    }
                    composable("setg") {
                        Setg(navController)
                    }

                }

            }
        }
    }
}

@Composable
fun tc (s : String){
    Text(s)
}


@Composable
fun ChatScreen(
    contxt: Context,
    name: String?,
    navController: NavHostController,
    edtr: SharedPreferences.Editor
) {

    var mob by remember { mutableStateOf("") }



    Column(Modifier.background(Color.Yellow).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
    Text("Chat Screen $name ", fontSize = 32.sp,
        color = Color.Magenta)

        OutlinedTextField(
            value = mob,
            onValueChange = {
                mob= it
            }
        )

        Button(onClick = {
            edtr.putString("mob",mob)
            edtr.commit()
            Toast.makeText(contxt,"saved to sp",Toast.LENGTH_SHORT).show()
            navController.navigate("meeting")
        }) {
            Text("save to sf")
        }
    }



}

@Composable
fun MeetingScreen(sp: SharedPreferences) {
    Column(Modifier.background(Color.Green).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("MeetingScreen Screen ${sp.getString("mob","")}", fontSize = 32.sp,
            color = Color.Magenta)
    }
}

@Composable
fun CalendrScreen() {
    Column(Modifier.background(Color.Magenta).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("CalendrScreen Screen ", fontSize = 32.sp,
            color = Color.Yellow)

        LazyColumn {

            item {
                Text("Header")
            }

            items(100) {
                Text("Item $it")
            }
        }
    }
}

@Composable
fun Setg(navController: NavHostController){
    var name by remember { mutableStateOf("") }

    var abc by remember { mutableStateOf(false) }


    Column(Modifier.background(Color.Yellow).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text(
            "Good Morning!",
            color = Color.Magenta
        )
        Text("Good evening!")

        OutlinedTextField(
            value = name,
            onValueChange = {
                name= it
            }
        )

        Button(onClick = {
            navController.navigate("chat/$name")
            //abc=!abc
        }) {
            Row {
                Image(
                    painter = painterResource(id = android.R.drawable.star_on),
                    contentDescription = ""
                )
                Text("Clicked!")
            }
        }

        if (abc) {
            tc(name)
        } else{

        }


    }

}
