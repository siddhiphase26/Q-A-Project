package Dto;

public class answer_dto {
    private int ans_id;
    private int que_id;
    private String ans_text;
    private int answerd_by;

    public int getAns_id() {
        return ans_id;
    }

    public void setAns_id(int ans_id) {
        this.ans_id = ans_id;
    }

    public int getQue_id() {
        return que_id;
    }

    public void setQue_id(int que_id) {
        this.que_id = que_id;
    }

    public String getAns_text() {
        return ans_text;
    }

    public void setAns_text(String ans_text) {
        this.ans_text = ans_text;
    }

    public int getAnswerd_by() {
        return answerd_by;
    }

    public void setAnswerd_by(int answerd_by) {
        this.answerd_by = answerd_by;
    }
}
