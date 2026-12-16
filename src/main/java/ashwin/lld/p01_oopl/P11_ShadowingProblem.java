package ashwin.lld.p01_oopl;

/**
 * It is convention tahat within a setter the local variable names should be same as the instance variable names.
 * However, if this is done a name clash occurs which is referred to as the shadowing problem.
 *
 * NOTE: THE SHADOWING PROBLEM CAN BE RESOLVED BY MAKING USE OF 'this' KEYWORD.
 * 'this' IS A KEYWORD WHICH  IS ONLY USE ALONG WITH INSTANCE VARIABLE AS SHOWN BELOW.
 *
 * **/
public class P11_ShadowingProblem {
    public static void main(String[] args) {

    }
}

class Computer {
    private String modelName;
    private String processorName;
    private int cost;

    public void setData(String modelName, String processorName, int cost){
        this.modelName = modelName;
        this.processorName = processorName;
        this.cost = cost;
    }
}
