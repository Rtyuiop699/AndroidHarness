package com.androidharness.app.ui.chat.components

import com.androidharness.app.llm.ProviderTls

internal object ChatErrorMessages {

    fun arabic(error: String): String {
        val message = error.lowercase()

        return when {
            ProviderTls.verdict(null, error) != null ->
                "تعذّر التحقق من شهادة أمان الخادم. تحقق من صحة التاريخ والوقت واتصالك بالخادم."

            listOf(
                "unknownhostexception",
                "unable to resolve host",
                "no address associated with hostname",
                "connection refused",
                "failed to connect",
                "connectexception",
                "network is unreachable",
                "no internet",
                "connection reset"
            ).any(message::contains) ->
                "تعذّر الاتصال بالخادم. تحقق من اتصال الإنترنت ثم حاول مرة أخرى."

            listOf(
                "stream stalled",
                "sockettimeoutexception",
                "timeout",
                "timed out"
            ).any(message::contains) ->
                "انتهت مهلة انتظار استجابة النموذج. قد يكون الخادم بطيئاً أو توقف عن إرسال البيانات. حاول مرة أخرى."

            else -> error
        }
    }
}
