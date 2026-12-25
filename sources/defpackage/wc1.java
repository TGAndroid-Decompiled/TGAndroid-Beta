package defpackage;
public final class wc1 extends b4 {
    public final xc1 n;

    public wc1(xc1 xc1Var) {
        this.n = xc1Var;
    }

    @Override
    public final String i() {
        vc1 vc1Var = (vc1) this.n.a.get();
        if (vc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + vc1Var.a + "]";
    }
}
