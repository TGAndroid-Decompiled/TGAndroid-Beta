package defpackage;
public final class w91 extends b4 {
    public final x91 n;

    public w91(x91 x91Var) {
        this.n = x91Var;
    }

    @Override
    public final String i() {
        v91 v91Var = (v91) this.n.a.get();
        if (v91Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + v91Var.a + "]";
    }
}
