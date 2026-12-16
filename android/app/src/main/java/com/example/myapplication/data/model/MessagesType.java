package com.example.myapplication.data.model;

public class MessagesType {

    private int idMessageType;
    public String messageTypeName;


    public String getMessageTypeName() {
        return messageTypeName;
    }

    public void setMessageTypeName(String messageTypeName) {
        this.messageTypeName = messageTypeName;
    }

    public int getIdMessageType() {
        return idMessageType;
    }

    public void setIdMessageType(int idMessageType) {
        this.idMessageType = idMessageType;
    }

    @Override
    public String toString(){
        return messageTypeName;
    }
}
