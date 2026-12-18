package defpackage;
public final class zb1 extends b4 {
    public final ac1 n;

    public zb1(ac1 ac1Var) {
        this.n = ac1Var;
    }

    @Override
    public final String i() {
        yb1 yb1Var = (yb1) this.n.a.get();
        if (yb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + yb1Var.a + "]";
    }
}
