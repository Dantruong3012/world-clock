package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import java.util.TimeZone;

@Controller
public class TimeController {
    @GetMapping("/world-clock")
    public  String getTimeByTimeZone(Model model, @RequestParam(name = "city", required = false, defaultValue = "Asia/Ha_Noi") String city){
        Date date = new Date();
        TimeZone localTimezone = TimeZone.getDefault();
        TimeZone targetTimezone = TimeZone.getTimeZone(city);
        long timeDifference = targetTimezone.getRawOffset() - localTimezone.getRawOffset();
        long targetTimeInMilliSeconds = date.getTime() + timeDifference;
        date.setTime(targetTimeInMilliSeconds);
        model.addAttribute("city", city);
        model.addAttribute("date", date);
        return  "index";
    }
}
