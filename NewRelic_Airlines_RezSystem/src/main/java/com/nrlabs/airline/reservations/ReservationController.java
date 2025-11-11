package com.nrlabs.airline.reservations;

import com.nrlabs.airline.reservations.forms.CancelResponse;
import com.nrlabs.airline.reservations.forms.CancelSearchRequest;
import com.nrlabs.airline.reservations.forms.CancelSearchResponse;
import com.nrlabs.airline.reservations.forms.CapacityByDateRequest;
import com.nrlabs.airline.reservations.forms.CapacityByDateResponse;
import com.nrlabs.airline.reservations.forms.CapacityByFlightsRequest;
import com.nrlabs.airline.reservations.forms.CapacityByFlightsResponse;
import com.nrlabs.airline.reservations.forms.CitiesServedResponse;
import com.nrlabs.airline.reservations.forms.CreateFlightRequest;
import com.nrlabs.airline.reservations.forms.CreateFlightResponse;
import com.nrlabs.airline.reservations.forms.CreateReservationResponse;
import com.nrlabs.airline.reservations.forms.DeleteFlightRequest;
import com.nrlabs.airline.reservations.forms.DeleteFlightResponse;
import com.nrlabs.airline.reservations.forms.FindReservationsResponse;
import com.nrlabs.airline.reservations.forms.FlightRosterRequest;
import com.nrlabs.airline.reservations.forms.FlightRosterResponse;
import com.nrlabs.airline.reservations.forms.FlightSearchRequest;
import com.nrlabs.airline.reservations.forms.FlightSearchResults;
import com.nrlabs.airline.reservations.forms.GetWaitPeriodRequest;
import com.nrlabs.airline.reservations.forms.GetWaitPeriodResponse;
import com.nrlabs.airline.reservations.forms.ReservationRequest;
import com.nrlabs.airline.reservations.forms.RevenueDateRequest;
import com.nrlabs.airline.reservations.forms.RevenueDateResponse;
import com.nrlabs.airline.reservations.forms.RevenueSinceRequest;
import com.nrlabs.airline.reservations.forms.RevenueResponse;
import com.nrlabs.airline.reservations.forms.ScheduleListResponse;
import com.nrlabs.airline.reservations.forms.SearchIDRequest;
import com.nrlabs.airline.reservations.forms.SearchIDResponse;
import com.nrlabs.airline.reservations.forms.SetWaitPeriodRequest;
import com.nrlabs.airline.reservations.forms.SetWaitPeriodResponse;
import com.nrlabs.airline.reservations.forms.UpdateFlightRequest;
import com.nrlabs.airline.reservations.forms.UpdateFlightResponse;

/**
 * Interface for handling requests that are received
 * ReservationControllerImpl is the implementation class
 * 
 * @author dhilpipre
 *
 */
public interface ReservationController {

	public FindReservationsResponse findReservationByConf(String confirmation);
	
	public CreateReservationResponse createReservation(ReservationRequest request);
	
	public FindReservationsResponse findReservationsByName(String firstName, String lastName);
	
	public CitiesServedResponse getCitiesServed();
	
	public FlightSearchResults findFlights(FlightSearchRequest request);
	
	public FindReservationsResponse findAllReservations();
	
	public CancelResponse cancelReservation(String confirmation);
	
	public void setWait_period(long wait);
	public long getWait_period();
	
	public ScheduleListResponse getSchedule();
	
	public SearchIDResponse getSearchID(SearchIDRequest request);
	
	public CancelSearchResponse cancelSearch(CancelSearchRequest request);
	
	public GetWaitPeriodResponse getWaitPeriod(GetWaitPeriodRequest request);
	
	public SetWaitPeriodResponse setWaitPeriod(SetWaitPeriodRequest request);
	
	public CreateFlightResponse addNewFlightToSchedule(CreateFlightRequest request);
	
	public DeleteFlightResponse deleteFlight(DeleteFlightRequest request);
	
	public UpdateFlightResponse updateFlight(UpdateFlightRequest request);
	
	public FlightRosterResponse getFlightRoster(FlightRosterRequest request);
	
	public RevenueResponse getRevenue(RevenueSinceRequest request);
	
	public RevenueDateResponse getRevenue(RevenueDateRequest request);
	
	public CapacityByDateResponse getCapacityByDate(CapacityByDateRequest request);

	public CapacityByFlightsResponse getCapacityByFlights(CapacityByFlightsRequest request);

}
