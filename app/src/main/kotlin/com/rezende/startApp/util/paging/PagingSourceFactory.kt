package com.rezende.startApp.util.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState

class PagingSourceFactory<Value: Any> {

    private var firstPage = 1
    private var pageSize = 15
    private lateinit var onLoadMoreData: suspend (page: Int, pageSize: Int) -> List<Value>

    inner class Builder {
        /**
         * Sets the first page to be queried
         */
        fun setFirstPage(page: Int): Builder {
            firstPage = page
            return this
        }

        /**
         * Sets how many items will return on each page
         */
        fun setPageSize(size: Int): Builder {
            pageSize = size
            return this
        }

        /**
         * Use this method to implement your own logic for the async load (database, network, etc)
         */
        fun onLoad(
            runnable: suspend (page: Int, pageSize: Int) -> List<Value>
        ): Builder {
            onLoadMoreData = runnable
            return this
        }

        fun build(): PagingSource<Int, Value> {
            return object: PagingSource<Int, Value>() {
                override fun getRefreshKey(state: PagingState<Int, Value>): Int? {
                    return state.anchorPosition?.let { anchorPosition ->
                        state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1) ?:
                        state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
                    }
                }

                override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Value> {
                    val page = params.key ?: firstPage

                    return try {
                        if(!this@PagingSourceFactory::onLoadMoreData.isInitialized){
                            throw Exception("A call to PagingSourceFactory.Builder.onLoad() is expected before building the PagingSource")
                        }

                        val pageableData = onLoadMoreData(page, pageSize)

                        LoadResult.Page(
                            data = pageableData,
                            prevKey = if (page == firstPage) null else page - 1,
                            nextKey = if (pageableData.isEmpty()) null else page + 1
                        )
                    } catch (e: Exception) {
                        e.printStackTrace()
                        LoadResult.Error(e)
                    }
                }
            }
        }
    }

}