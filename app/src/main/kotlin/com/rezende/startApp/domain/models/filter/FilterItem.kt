package com.rezende.startApp.domain.models.filter

import androidx.annotation.StringRes
import com.rezende.startApp.R

enum class FilterItem(val id: Int, @StringRes val title: Int) {
    THIS_WEEK(0, R.string.this_week),
    NEXT_WEEK(1, R.string.next_week),
    LAST_MONTH(2, R.string.last_month),
    POPULAR_LAST_YEAR(3, R.string.popular_last_year),
    BEST_OF_THE_YEAR(4, R.string.best_of_the_year),
    ALL_TIME(5, R.string.all_time_top_250),
    CALENDAR(6, R.string.by_date),
}
