package defpackage;
public final class yc1 extends b4 {
    public final zc1 n;

    public yc1(zc1 zc1Var) {
        this.n = zc1Var;
    }

    @Override
    public final String i() {
        xc1 xc1Var = (xc1) this.n.a.get();
        if (xc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + xc1Var.a + "]";
    }
}
