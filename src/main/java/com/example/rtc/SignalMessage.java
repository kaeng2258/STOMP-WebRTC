package com.example.rtc;


import lombok.Data;


@Data
public class SignalMessage {
    private String type; // offer | answer | candidate | chat
    private String sdp; // SDP 문자열
    private String candidate; // ICE candidate(JSON 문자열)
    private String chat; // 채팅 텍스트
    private String from; // 닉네임
}