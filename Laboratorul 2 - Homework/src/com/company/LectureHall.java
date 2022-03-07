package com.company;
enum VideoProjector {
    VIDEO_PROJECTOR,
    NO_VIDEO_PROJECTOR
}
public class LectureHall extends Room {

    VideoProjector projector;

    // constructors
    public LectureHall() {
        this.type = RoomType.LECTURE_HALL;
    }
    public LectureHall(String name) {
        super(name, RoomType.LECTURE_HALL);
    }
    public LectureHall(String n, int c) {
        super(n, c, RoomType.LECTURE_HALL);
    }

    // setter + getter pt proiector
    public void setProjector(VideoProjector projector) {
        this.projector = projector;
    }
    public VideoProjector getProjector() {
        return projector;
    }

    //@Override
    //public String toString() {
//        return this.name + "{" +
  //              "type=" + "LectureHall" + ", " +
    //            "video=" + projector + ", " +
      //          "cap=" + capacity +
        //        '}';
    //}
}
