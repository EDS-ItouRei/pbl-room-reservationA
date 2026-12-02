package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservations {

	//属性
	private int reservationId;
	private int roomId;
	private int accountId;
	private LocalDate reservationDate;
	private LocalTime startTime;
	private LocalTime endTime;
	private int attendees;
	private String purpose;
	private String note;

	//コンストラクタ
	public Reservations(int reservationId, int roomId, int accountId, LocalDate reservationDate, LocalTime startTime,
			LocalTime endTime, int attendees, String purpose, String note) {
		this.reservationId = reservationId;
		this.roomId = roomId;
		this.accountId = accountId;
		this.reservationDate = reservationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.attendees = attendees;
		this.purpose = purpose;
		this.note = note;
	}

	//gtter
	public int getReservationId() {
		return reservationId;
	}

	public int getRoomId() {
		return roomId;
	}

	public int getAccountId() {
		return accountId;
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

	public String getNote() {
		return note;
	}

}
