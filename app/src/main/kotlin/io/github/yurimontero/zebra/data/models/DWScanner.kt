package io.github.yurimontero.zebra.data.models

data class DWScanner(
    val name: String,
    val connectionState: Boolean,
    val index: String,
    val identifier: String
) {
    override fun toString(): String {
        return name
    }
}
