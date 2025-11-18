

package com.example.deportes.data

import com.example.deportes.R
import com.example.deportes.model.Sport


object LocalSportsDataProvider {
    val defaultSport = getSportsData()[0]

    fun getSportsData(): List<Sport> {
        return listOf(
            Sport(1, R.string.baseball, R.string.baseball_subtitle, 9, true, R.drawable.ic_baseball_square, R.drawable.ic_baseball_banner, R.string.baseball_detail),
            Sport(2, R.string.badminton, R.string.badminton_subtitle, 1, true, R.drawable.ic_badminton_square, R.drawable.ic_badminton_banner, R.string.badminton_detail),
            Sport(3, R.string.basketball, R.string.basketball_subtitle, 5, true, R.drawable.ic_basketball_square, R.drawable.ic_basketball_banner, R.string.basketball_detail),
            Sport(4, R.string.bowling, R.string.bowling_subtitle, 1, false, R.drawable.ic_bowling_square, R.drawable.ic_bowling_banner, R.string.bowling_detail),
            Sport(5, R.string.cycling, R.string.cycling_subtitle, 1, true, R.drawable.ic_cycling_square, R.drawable.ic_cycling_banner, R.string.cycling_detail),
            Sport(6, R.string.golf, R.string.golf_subtitle, 1, false, R.drawable.ic_golf_square, R.drawable.ic_golf_banner, R.string.golf_detail),
            Sport(7, R.string.running, R.string.running_subtitle, 1, true, R.drawable.ic_running_square, R.drawable.ic_running_banner, R.string.running_detail),
            Sport(8, R.string.soccer, R.string.soccer_subtitle, 11, true, R.drawable.ic_soccer_square, R.drawable.ic_soccer_banner, R.string.soccer_detail),
            Sport(9, R.string.swimming, R.string.swimming_subtitle, 1, true, R.drawable.ic_swimming_square, R.drawable.ic_swimming_banner, R.string.swimming_detail),
            Sport(10, R.string.table_tennis, R.string.table_tennis_subtitle, 1, true, R.drawable.ic_table_tennis_square, R.drawable.ic_table_tennis_banner, R.string.table_tennis_detail),
            Sport(11, R.string.tennis, R.string.tennis_subtitle, 1, true, R.drawable.ic_tennis_square, R.drawable.ic_tennis_banner, R.string.tennis_detail)

        )
    }
}
