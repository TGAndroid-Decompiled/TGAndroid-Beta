package defpackage;
public final class wa7 implements kb7 {
    public final byte a;
    public final lb7 b;
    public final long c;

    public wa7(lb7 lb7Var, long j, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = j;
    }

    @Override
    public final void a(s97 s97Var) {
        byte b = this.a;
        long j = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                ta7 ta7Var = lb7Var.j;
                ta7Var.t();
                ta7Var.t.W((int) j);
                return;
            default:
                ta7 ta7Var2 = lb7Var.j;
                ta7Var2.t();
                ta7Var2.t.c(j);
                return;
        }
    }
}
