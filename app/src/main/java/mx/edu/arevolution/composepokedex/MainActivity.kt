package mx.edu.arevolution.composepokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.arevolution.composepokedex.domain.Pokemon
import mx.edu.arevolution.composepokedex.ui.theme.ComposepokedexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposepokedexTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class PokemonStats(
    val hp: Int,
    val attack: Int,
    val defense: Int,
    val speed: Int
)

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val pokemonList = remember {
        listOf(
            Pokemon(
                name = "Pikachu",
                number = 25,
                type = "Eléctrico",
                description = "Es un Pokémon de tipo eléctrico. Acumula electricidad en sus mejillas y puede liberarla en combate.",
                height = 0.4f,
                weight = 6.0f,
                fav = true,
                ability = "Estática",
                image = R.drawable.pikachu
            ),
            Pokemon(
                name = "Gengar",
                number = 94,
                type = "Fantasma/Veneno",
                description = "Le encanta esconderse en las sombras y asustar a la gente. Se dice que roba el calor del cuerpo de sus víctimas.",
                height = 1.5f,
                weight = 40.5f,
                fav = false,
                ability = "Levitación",
                image = R.drawable.gengar
            ),
            Pokemon(
                name = "Charizard",
                number = 6,
                type = "Fuego/Volador",
                description = "Escupe llamas capaces de derretir rocas. Su fuego se intensifica cuando enfrenta enemigos fuertes.",
                height = 1.7f,
                weight = 90.5f,
                fav = false,
                ability = "Mar Llamas",
                image = R.drawable.charizard
            )
        )
    }

    var selectedPokemon by remember { mutableStateOf<Pokemon?>(null) }

    if (selectedPokemon == null) {
        PokemonMenuScreen(
            pokemonList = pokemonList,
            onPokemonSelected = { selectedPokemon = it },
            modifier = modifier
        )
    } else {
        BackHandler {
            selectedPokemon = null
        }
        PokedexScreen(
            pokemon = selectedPokemon!!,
            onBackToMenu = { selectedPokemon = null },
            modifier = modifier
        )
    }
}

fun getPokemonStats(name: String): PokemonStats {
    return when (name.lowercase()) {
        "pikachu" -> PokemonStats(35, 55, 40, 90)
        "charmander" -> PokemonStats(39, 52, 43, 65)
        "eevee" -> PokemonStats(55, 55, 50, 55)
        "mew" -> PokemonStats(100, 100, 100, 100)
        else -> PokemonStats(0, 0, 0, 0)
    }
}

@Composable
fun PokemonMenuScreen(
    pokemonList: List<Pokemon>,
    onPokemonSelected: (Pokemon) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF6F6FB))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Selecciona tu Pokémon",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        pokemonList.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
            ) {
                rowItems.forEach { pokemon ->
                    PokemonMenuItem(
                        pokemon = pokemon,
                        onClick = { onPokemonSelected(pokemon) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PokemonMenuItem(
    pokemon: Pokemon,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .wrapContentHeight()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE9ECF5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = pokemon.image),
                contentDescription = pokemon.name,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = pokemon.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text(
                text = "#${pokemon.number}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = pokemon.type,
                fontSize = 14.sp,
                color = Color(0xFF1D4ED8),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun PokedexScreen(
    pokemon: Pokemon,
    onBackToMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stats = getPokemonStats(pokemon.name)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Red)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color.Cyan)
                    .border(2.dp, Color.Black, CircleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(Color.Yellow)
                    .border(1.dp, Color.Black, CircleShape)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(Color.Green)
                    .border(1.dp, Color.Black, CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.LightGray)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = pokemon.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(10.dp))

                Image(
                    painter = painterResource(id = pokemon.image),
                    contentDescription = pokemon.name,
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "HP: ${stats.hp}", fontSize = 18.sp)
                Text(text = "Attack: ${stats.attack}", fontSize = 18.sp)
                Text(text = "Defense: ${stats.defense}", fontSize = 18.sp)
                Text(text = "Speed: ${stats.speed}", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.Blue)
            )

            Box(
                modifier = Modifier
                    .width(64.dp)
                    .height(18.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.Green)
            )

            Box(
                modifier = Modifier
                    .width(64.dp)
                    .height(18.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.Yellow)
            )

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBackToMenu,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                text = "Busca tu pokemon",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        PokemonInfoCard(pokemon = pokemon)
    }
}

@Composable
fun PokemonInfoCard(pokemon: Pokemon) {
    var showDetails by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(pokemon.fav) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDetails = !showDetails },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF1F8))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = pokemon.image),
                    contentDescription = pokemon.name,
                    modifier = Modifier.size(52.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = pokemon.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "#${pokemon.number}",
                        color = Color.DarkGray
                    )
                }

                Image(
                    painter = painterResource(
                        id = if (isFavorite) R.drawable.star_filled else R.drawable.star_outline
                    ),
                    contentDescription = if (isFavorite) "Favorito" else "No favorito",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable { isFavorite = !isFavorite }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (showDetails) "Ocultar información" else "Toca para ver información",
                color = Color(0xFF1D4ED8),
                fontSize = 14.sp
            )

            if (showDetails) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "Tipo: ${pokemon.type}")
                Text(text = "Descripción: ${pokemon.description}")
                Text(text = "Altura: ${pokemon.height} m")
                Text(text = "Peso: ${pokemon.weight} kg")
                Text(text = "Habilidad: ${pokemon.ability}")

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isFavorite) "Pokémon favorito" else "Pokémon no favorito",
                    fontWeight = FontWeight.SemiBold,
                    color = if (isFavorite) Color(0xFF2E7D32) else Color(0xFF616161)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    ComposepokedexTheme {
        AppNavigation()
    }
}