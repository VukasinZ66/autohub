package com.example.myapplication.data.model;

public class CreateMessage {
    private String messageText;
    private int messageTypeId;
    private int userId;
    private String userName;

    public int getMessageTypeId() {
        return messageTypeId;
    }

    public void setMessageTypeId(int messageTypeId) {
        this.messageTypeId = messageTypeId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "CreateMessage{" +
                "messageText='" + messageText + '\'' +
                ", messageTypeId=" + messageTypeId +
                ", userId=" + userId +
                ", userName='" + userName + '\'' +
                '}';
    }
}
