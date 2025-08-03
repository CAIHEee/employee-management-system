package com.example.hello.enums;

/**
 * 职位枚举
 */
public enum PositionEnum {
    HEAD_TEACHER(1, "班主任"),
    LECTURER(2, "讲师"),
    STUDENT_AFFAIRS_SUPERVISOR(3, "学工主管"),
    TEACHING_RESEARCH_SUPERVISOR(4, "教研主管");
    
    private final Integer code;
    private final String name;
    
    PositionEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }
    
    public Integer getCode() { return code; }
    public String getName() { return name; }
    
    public static String getNameByCode(Integer code) {
        for (PositionEnum position : PositionEnum.values()) {
            if (position.getCode().equals(code)) {
                return position.getName();
            }
        }
        return null;
    }
}