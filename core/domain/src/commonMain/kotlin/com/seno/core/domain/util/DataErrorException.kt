package com.seno.core.domain.util

class DataErrorException(
    val error: DataError
): Exception()