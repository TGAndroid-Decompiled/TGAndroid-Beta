package defpackage;
public final class w30 extends Exception {
    public w30(String str, t30 t30Var) {
        super(str + " " + t30Var);
    }

    public w30(t30 t30Var) {
        this("Unhandled input format:", t30Var);
    }
}
