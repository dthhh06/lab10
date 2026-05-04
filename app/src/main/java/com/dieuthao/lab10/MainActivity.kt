package com.dieuthao.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dieuthao.lab10.viewmodel.ItemViewModel
import com.dieuthao.lab10.data.Item

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val vm: ItemViewModel = viewModel()
            val list by vm.items.collectAsState()

            var name by remember { mutableStateOf("") }
            var price by remember { mutableStateOf("") }
            var quantity by remember { mutableStateOf("") }

            Column(modifier = Modifier.padding(16.dp)) {

                Text("Inventory App", style = MaterialTheme.typography.headlineSmall)

                Spacer(modifier = Modifier.height(16.dp))

                TextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                TextField(value = price, onValueChange = { price = it }, label = { Text("Price") })
                TextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") })

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = {
                    if (name.isNotEmpty() && price.isNotEmpty() && quantity.isNotEmpty()) {
                        vm.addItem(name, price.toDouble(), quantity.toInt())
                        name = ""
                        price = ""
                        quantity = ""
                    }
                }) {
                    Text("Add Item")
                }

                Spacer(modifier = Modifier.height(20.dp))

                LazyColumn {
                    items(list) { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${item.name} | ${item.price} | ${item.quantity}")

                            Button(onClick = { vm.deleteItem(item) }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}