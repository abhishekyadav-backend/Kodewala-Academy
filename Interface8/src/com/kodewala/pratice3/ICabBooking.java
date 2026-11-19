package com.kodewala.pratice3;

import com.kodewala.inte8.Booking;
import com.kodewala.inte8.SearchResult;

public interface ICabBooking {
  Booking bookCab();
  void cancleBooking();
  Booking checkBookingStatus();
  SearchResult searchCab();
  
  default void autoAssignDriver() {
	  System.out.println("ICabBooking.autoAssignDriver");
  }
}
