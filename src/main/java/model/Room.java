package model;

public class Room {

	//属性
	private int roomId;
	private String roomName;
	private int capacity;
	private String floor;
	private int activeFlg;

	//コンストラクタ
	public Room(int roomId, String roomName, int capacity, String floor, int activeFlg) {
		this.roomId = roomId;
		this.roomName = roomName;
		this.capacity = capacity;
		this.floor = floor;
		this.activeFlg = activeFlg;
	}

	//getter
	public int getRoomId() {
		return roomId;
	}

	public String getRoomName() {
		return roomName;
	}

	public int getCapacity() {
		return capacity;
	}

	public String getFloor() {
		return floor;
	}

	public int getActiveFlg() {
		return activeFlg;
	}

}
