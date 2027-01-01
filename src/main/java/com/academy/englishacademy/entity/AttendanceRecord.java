package com.academy.englishacademy.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="attendance_records", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","class_date"}))
public class AttendanceRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="student_id",nullable=false) private User student;
 @Column(name="class_date",nullable=false) private LocalDate classDate;
 @Column(nullable=false,length=20) private String status;
 @Column(length=500) private String note;
 @Column(length=150) private String markedBy;
 public AttendanceRecord(){} public Long getId(){return id;} public User getStudent(){return student;} public void setStudent(User v){student=v;}
 public LocalDate getClassDate(){return classDate;} public void setClassDate(LocalDate v){classDate=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getNote(){return note;} public void setNote(String v){note=v;} public String getMarkedBy(){return markedBy;} public void setMarkedBy(String v){markedBy=v;}
}
