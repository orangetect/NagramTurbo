package tw.nekomimi.nekogram.transtale.source

import org.telegram.messenger.LocaleController
import org.telegram.messenger.R
import tw.nekomimi.nekogram.transtale.Translator
import app.nekogram.translator.MicrosoftTranslator as NekoMicrosoftTranslator

/**
 * Step 2: NagramX-only provider (X: translate/source/RealMicrosoftTranslator.kt,
 * provider id 6 there). Adapted to N 13.x's transtale interface: doTranslate
 * returns a plain String, no entities / HTMLKeeper — N's MessageTrans layer
 * handles entities. Registered as Translator.providerRealMicrosoft (14) so it
 * appears in the provider picker. Requires the Nekogram translator library
 * (app.nekogram.translator:translator:1.6.1, added to TMessagesProj/build.gradle
 * exactly as X had it); X's plain MicrosoftTranslator (edge.microsoft.com,
 * no key) stays as providerMicrosoft.
 */
object RealMicrosoftTranslator : Translator {

    private val translator = NekoMicrosoftTranslator.getInstance()

    override suspend fun doTranslate(from: String, to: String, query: String): String {
        val fromLang = from.takeUnless { it == "auto" }
        val toLang = when {
            to.equals("zh", ignoreCase = true) ||
                to.equals("zh-CN", ignoreCase = true) ||
                to.equals("zh-Hans", ignoreCase = true) -> "zh-CN"
            to.equals("zh-TW", ignoreCase = true) ||
                to.equals("zh-HK", ignoreCase = true) ||
                to.equals("zh-Hant", ignoreCase = true) -> "zh-TW"
            else -> to
        }

        if (!translator.supportLanguage(toLang)) {
            throw UnsupportedOperationException(LocaleController.getString(R.string.TranslateApiUnsupported) + " " + to)
        }

        return translator.translate(query, fromLang, toLang).translation
    }
}
