//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

    //parent class
    public abstract class Course{
        private String title;
        private int duration;//weeks
        private double fee;
        private CourseType type;

        //a final constant
        public final String PLATFORM_NAME = "Edu";


        //counts all created courses
        protected static int totalCoursesCreated = 0;

        //constructor
        public Course(String title,int duration,double fee, CourseType type)
        {
            this.title =  title;
            this.duration = duration;
            this.fee = fee;
            this.type = type;
            totalCoursesCreated++;//increases each time a course is created
        }

        //getters
        public String getTitle()
        {
            return this.title;
        }

        public int getDuration()
        {
            return this.duration;
        }

        public double getFee()
        {
            return this.fee;
        }

        public CourseType getType()
        {
            return this.type;
        }
        
        // abstract method to be overridden
        public abstract double calculatefinalPrice();
        
        public final void displayinfo()
        {
            System.out.println("Platform:" + PLATFORM_NAME);
        }
}
