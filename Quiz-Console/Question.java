public class Question {
    private int id;
    private String que,opt1,opt2,opt3,opt4,ans;

    


    public Question(int id, String que,String opt1, String opt2, String opt3, String opt4, String ans) {
        this.id = id;
        this.que=que;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.ans = ans;
    }
    public void setQue(String que){
        this.que=que;
    }
    public String getQue(){
        return this.que;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getOpt1() {
        return opt1;
    }
    public void setOpt1(String opt1) {
        this.opt1 = opt1;
    }
    public String getOpt2() {
        return opt2;
    }
    public void setOpt2(String opt2) {
        this.opt2 = opt2;
    }
    public String getOpt3() {
        return opt3;
    }
    public void setOpt3(String opt3) {
        this.opt3 = opt3;
    }
    public String getOpt4() {
        return opt4;
    }
    public void setOpt4(String opt4) {
        this.opt4 = opt4;
    }
    public String getAns() {
        return ans;
    }
    public void setAns(String ans) {
        this.ans = ans;
    }

    public void displayQuestion(){
        System.out.println(this.id+". "+this.que);
        System.out.println("a. "+this.opt1);
        System.out.println("b. "+this.opt2);
        System.out.println("c. "+this.opt3);
        System.out.println("d. "+this.opt4);
    }
    
}
