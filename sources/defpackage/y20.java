package defpackage;
public final class y20 extends Exception {
    public y20(String str, v20 v20Var) {
        super(str + " " + v20Var);
    }

    public y20(v20 v20Var) {
        this("Unhandled input format:", v20Var);
    }
}
