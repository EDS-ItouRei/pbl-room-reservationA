package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationWithNames {

	//属性
	private LocalDate reservationDate;
	private LocalTime startTime;
	private LocalTime endTime;
	private String roomName;
	private int attendees;
	private String purpose;
	private String name;

	//コンストラクタ
	public ReservationWithNames(LocalDate reservationDate, LocalTime startTime, LocalTime endTime,
			String roomName, int attendees, String purpose, String name) {
		this.reservationDate = reservationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.roomName = roomName;
		this.attendees = attendees;
		this.purpose = purpose;
		this.name = name;
	}

	public LocalDate getReservationDate() {
		return reservationDate;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public String getRoomName() {
		return roomName;
	}

	public int getAttendees() {
		return attendees;
	}

	public String getPurpose() {
		return purpose;
	}

	public String getName() {
		return name;
	}

}
