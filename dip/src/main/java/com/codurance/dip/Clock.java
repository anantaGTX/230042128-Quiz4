package com.codurance.dip;

import java.time.MonthDay;

public class Clock implements IClock {

    @Override
    public MonthDay monthDay() {
        return MonthDay.now();
    }
}