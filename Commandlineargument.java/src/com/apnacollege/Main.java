package com.apnacollege;

public class Main {


    class chain {
        int rollno;
        String name;

        public chain() {
            this(186151);
        }

        public chain(int rollno) {

            this(rollno, "Kalyani");

        }

        public chain(int rollno, String name) {
            this.rollno = rollno;
            this.name = name;
        }

        void display() {
            System.out.println("*********STUDENT DETAILS**************");
            System.out.println("Rollno : " + rollno);
            System.out.println("Name: " + name);
        }
    }

    class constructor {
        public void main(String[] args) {
            chain obj = new chain();
            obj.display();
        }
    }

}