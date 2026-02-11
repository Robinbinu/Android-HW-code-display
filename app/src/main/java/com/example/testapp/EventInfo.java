package com.example.testapp;

public class EventInfo {
    public String eventType;    // "HARDWARE", "KEYBOARD", "TOUCH"
    public int code;            // KeyEvent.KEYCODE_* or MotionEvent action
    public String name;         // Human-readable key name
    public String action;       // "DOWN", "UP", "MOVE"
    public long timestamp;      // System.currentTimeMillis()
    public String extraInfo;    // Touch coordinates or other details

    public EventInfo(String eventType, int code, String name, String action, long timestamp, String extraInfo) {
        this.eventType = eventType;
        this.code = code;
        this.name = name;
        this.action = action;
        this.timestamp = timestamp;
        this.extraInfo = extraInfo;
    }
}
