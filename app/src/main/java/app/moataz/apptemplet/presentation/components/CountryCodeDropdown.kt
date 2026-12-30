package app.moataz.apptemplet.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

data class CountryCode(
    val name: String,
    val code: String, // e.g. "+20"
    val flag: String  // e.g. "🇪🇬"
)

val defaultCountryCodes = listOf(
    CountryCode("Egypt", "+20", "🇪🇬"),
    CountryCode("United States", "+1", "🇺🇸"),
    CountryCode("Saudi Arabia", "+966", "🇸🇦"),
    CountryCode("United Arab Emirates", "+971", "🇦🇪"),
    CountryCode("United Kingdom", "+44", "🇬🇧")
)

@Composable
fun CountryCodeDropdown(
    selectedCountry: CountryCode,
    onCountrySelected: (CountryCode) -> Unit,
    modifier: Modifier = Modifier,
    countries: List<CountryCode> = defaultCountryCodes
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier.wrapContentSize()) {
        OutlinedButton(onClick = { expanded = true }) {
            Text(text = "${selectedCountry.flag} ${selectedCountry.code}")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            countries.forEach { country ->
                DropdownMenuItem(
                    text = { Text(text = "${country.flag} ${country.name} (${country.code})") },
                    onClick = {
                        onCountrySelected(country)
                        expanded = false
                    }
                )
            }
        }
    }
}
