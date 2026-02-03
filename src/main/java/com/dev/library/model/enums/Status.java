package com.dev.library.model.enums;

public enum Status {
    AVAILABLE(1),
    BORROWED(2),
    RESERVED(3),
    UNAVAILABLE(4),
    DELAYED(5);

    private Integer num;

    private Status(Integer num){
        this.num = num;
    }

    public Integer getNum(){
        return num;
    }

    public static Status valueOf(Integer num){
        for(Status value: Status.values()){
            if(value.getNum() == num){
                return value;
            }
        }

        throw new IllegalArgumentException("Illegal code of status");
    }

}
