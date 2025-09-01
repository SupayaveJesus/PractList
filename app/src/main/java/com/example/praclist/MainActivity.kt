package com.example.praclist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.praclist.ui.theme.PracListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Contactlist(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Contactlist(
    modifier: Modifier
) {
   var contacts = getContactList()
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = modifier.fillMaxSize()
    ){
        items(contacts){it ->
            ContactItem(it)
            HorizontalDivider(thickness = 1.dp)
        }
    }
}


@Composable
fun ContactItem(contact: Contact) {
    Spacer(modifier = Modifier.size(8.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(contact.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = "Profile Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text(
                text = "${contact.name} ${contact.lastName}",
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = contact.phoneNumber,
                modifier = Modifier.fillMaxWidth(),

            )
        }
    }
    Spacer(modifier = Modifier.size(8.dp))
}


fun getContactList(): List<Contact> {
    return listOf(
        Contact(1, "John", "Doe", "123-456-7890", "https://randomuser.me/api/portraits/men/1.jpg"),
        Contact(2, "Ana", "Pérez", "765-432-100", "https://randomuser.me/api/portraits/women/2.jpg"),
        Contact(3, "Miguel", "Rojas", "700-111-222", "https://randomuser.me/api/portraits/men/3.jpg"),
        Contact(4, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/4.jpg"),
        Contact(5, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/5.jpg"),
        Contact(6, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/men/6.jpg"),
        Contact(7, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/7.jpg"),
        Contact(8, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/8.jpg"),
        Contact(9, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/9.jpg"),
        Contact(10, "Lucía", "García", "600-222-333", "https://randomuser.me/api/portraits/women/10.jpg")

    )
}

@Composable
fun MessageList(modifier: Modifier = Modifier) {
    val nameList = arrayListOf(
        "Ana", "Juan", "Pedro", "Maria", "Luis", "Carmen", "Jose", "Lucia", "Miguel", "Sofia"
    )
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(nameList) { it ->
            Text(text = it, modifier = modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContactListPreview() {
    PracListTheme {
        Contactlist(Modifier)
    }
}

@Preview(showBackground = true)
@Composable
fun ContactItemPreview() {
    PracListTheme {
        ContactItem(Contact(1, "Ana", "Perez", "123456789", "https://www.google.com/url?sa=i&url=https%3A%2F%2Fwww.shutterstock.com%2Fes%2Fsearch%2Fperfil-jovenes&psig=AOvVaw23v1fzNU_6bykfd6OBe_cX&ust=1756780369976000&source=images&cd=vfe&opi=89978449&ved=0CBUQjRxqFwoTCKiF4YHDto8DFQAAAAAdAAAAABAK"))
    }
}


@Preview(showBackground = true)
@Composable
fun MessageListPreview() {
    PracListTheme {
        MessageList()
    }
}