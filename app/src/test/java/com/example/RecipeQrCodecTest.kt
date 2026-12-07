package com.example

import com.example.data.local.OfflineRecipeSeed
import com.example.data.qr.RecipeQrCodec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RecipeQrCodecTest {

    @Test
    fun `encode generate scan and decode recipe QR round-trip`() {
        val original = OfflineRecipeSeed.bundledRecipes.first()
        val encoded = RecipeQrCodec.encodeRecipe(original)
        assertTrue(encoded.startsWith(RecipeQrCodec.PAYLOAD_PREFIX))

        val bitmap = RecipeQrCodec.generateQrBitmap(encoded, sizePx = 512)
        val scannedText = RecipeQrCodec.decodeQrFromBitmap(bitmap)
        assertEquals(encoded, scannedText)

        val decoded = RecipeQrCodec.decodeRecipe(scannedText!!)
        assertNotNull(decoded)
        assertEquals(original.title, decoded!!.title)
        assertEquals(original.category, decoded.category)
        assertEquals(original.cookMinutes, decoded.cookMinutes)
        assertEquals(original.servings, decoded.servings)
        assertEquals(original.ingredients, decoded.ingredients)
        assertEquals(original.steps.size, decoded.steps.size)
    }
}
