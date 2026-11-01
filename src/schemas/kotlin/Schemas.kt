import com.mineinabyss.bonfire.BonfireConfig
import com.mineinabyss.bonfire.extensions.BonfireMessages
import com.mineinabyss.geary.papermc.schemas.GearyPrefabSchemas.gearyPrefabs
import com.mineinabyss.jsonschema.writer.SchemaWriter
import com.mineinabyss.jsonschema.writer.writeSchemas
import kotlinx.serialization.KSerializer

fun main(args: Array<String>) = writeSchemas(args) {
    config("config", "config.yml") { BonfireConfig.serializer() }
    config("messages", "messages.yml") { BonfireMessages.serializer() }
    gearyPrefabs("bonfire", listOf("com.mineinabyss.bonfire"))
}

// Some serializers touch Bukkit registries while initializing, which fails without a server
private fun SchemaWriter.config(name: String, path: String, serializer: () -> KSerializer<*>) =
    runCatching { schema("bonfire/$name", listOf("**/plugins/Bonfire/$path"), serializer()) }
        .onFailure { println("Warn: Could not generate schema bonfire/$name: $it") }
