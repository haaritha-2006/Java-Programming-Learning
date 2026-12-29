public class encapsulation_studentdat{
        private String name;
        private int age;
        public void setName(String name){
            this.name=name;
        }
        public String getName(){
            return name;
        }
        public void setAge(int age){
            if(age>=0 && age<=120){
                this.age=age;
            }
            else{
                System.out.println("invalid");
            }
        }
        public int getAge(){
            return age;
        }
        public static void main(String[] args) {
            encapsulation_studentdat e=new encapsulation_studentdat();
            e.setName("Haaritha");
            System.out.println(e.getName());
            e.setAge(20);
            System.out.println(e.getAge());
        }
    }
