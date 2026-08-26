package com.example.myapplication.Pojo;

public class CoursePojo
{
   private String courseImage,CourseName,CoursePrice,CourseDuration;

    public CoursePojo(String courseImage, String courseName, String coursePrice, String courseDuration) {
        this.courseImage = courseImage;
        CourseName = courseName;
        CoursePrice = coursePrice;
        CourseDuration = courseDuration;
    }

    public String getCourseImage() {
        return courseImage;
    }

    public void setCourseImage(String courseImage) {
        this.courseImage = courseImage;
    }

    public String getCourseName() {
        return CourseName;
    }

    public void setCourseName(String courseName) {
        CourseName = courseName;
    }

    public String getCoursePrice() {
        return CoursePrice;
    }

    public void setCoursePrice(String coursePrice) {
        CoursePrice = coursePrice;
    }

    public String getCourseDuration() {
        return CourseDuration;
    }

    public void setCourseDuration(String courseDuration) {
        CourseDuration = courseDuration;
    }
}
