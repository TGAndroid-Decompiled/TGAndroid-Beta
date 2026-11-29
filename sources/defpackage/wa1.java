package defpackage;
public final class wa1 extends b4 {
    public final xa1 n;

    public wa1(xa1 xa1Var) {
        this.n = xa1Var;
    }

    @Override
    public final String i() {
        va1 va1Var = (va1) this.n.a.get();
        if (va1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + va1Var.a + "]";
    }
}
