package com.example.productsStore.logger

import timber.log.Timber

class MainLogger: Logger {
    override fun e(tag: String, message: String) {
        Timber.tag(tag).e(message)
    }

    override fun w(tag: String, message: String) {
        Timber.tag(tag).w(message)
    }

    override fun i(tag: String, message: String) {
        Timber.tag(tag).i(message)
    }

    override fun d(tag: String, message: String) {
        Timber.tag(tag).d(message)
    }
}
