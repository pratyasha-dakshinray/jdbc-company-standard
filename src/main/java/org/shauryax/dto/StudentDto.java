package org.shauryax.dto;

import lombok.Data;

@Data
public class StudentDto {

    private Integer studId;

    private String studName;

    private Integer studAge;

    public StudentDto() {
    }

    public Integer getStudId() {
        return studId;
    }

    public void setStudId(Integer studId) {
        this.studId = studId;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public Integer getStudAge() {
        return studAge;
    }

    public void setStudAge(Integer studAge) {
        this.studAge = studAge;
    }
}
