package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationWithNames {

	//属性
	private int reservationId;
	private LocalDate reservationDate;
	private LocalTime startTime;
	private LocalTime endTime;
	private int attendees;
	private String purpose;
	private int accountId;
	private String roomName;
	private String name;
	private String note;

	//コンストラクタ
	public ReservationWithNames(int reservationId, LocalDate reservationDate, LocalTime startTime, LocalTime endTime,
			int attendees, String purpose, int accountId, String roomName, String name) {
		this.reservationId = reservationId;
		this.reservationDate = reservationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.attendees = attendees;
		this.purpose = purpose;
		this.accountId = accountId;
		this.roomName = roomName;
		this.name = name;
	}

	//コンストラクタC0020
	public ReservationWithNames(int reservationId, LocalDate reservationDate, LocalTime startTime, LocalTime endTime,
			String purpose,
			String roomName) {
		this.reservationId = reservationId;
		this.reservationDate = reservationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.purpose = purpose;
		this.roomName = roomName;
	}
	
	//コンストラクタS0022
	public ReservationWithNames(int reservationId, LocalDate reservationDate, LocalTime startTime, LocalTime endTime,
			int attendees, String purpose, int accountId, String roomName, String name, String note) {
		this.reservationId = reservationId;
		this.reservationDate = reservationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.attendees = attendees;
		this.purpose = purpose;
		this.accountId = accountId;
		this.roomName = roomName;
		this.name = name;
		this.note = note;
	}

	public int getReservationId() {
		return reservationId;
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

	public int getAttendees() {
		return attendees;
	}

	public String getPurpose() {
		return purpose;
	}

	public int getAccountId() {
		return accountId;
	}

	public String getRoomName() {
		return roomName;
	}

	public String getName() {
		return name;
	}

	public String getNote() {
		return note;
	}
	

}
