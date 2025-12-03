package com.heripoah.pertemuan7

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

	@GET(value = "en/books")
	fun getBooks() : Call<List<Book>>
}