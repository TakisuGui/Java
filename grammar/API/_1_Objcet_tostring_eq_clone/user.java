package API._1_Objcet_tostring_eq_clone;

public class user implements Cloneable{
    private double[] scores;

    public user() {
    }

    public user(double[] scores) {
        this.scores = scores;
    }

    public double[] getScores() {
        return scores;
    }

    public void setScores(double[] scores) {
        this.scores = scores;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        user u2=(user) super.clone();
        u2.scores=u2.scores.clone();
        return u2;
    }
}
