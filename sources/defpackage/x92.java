package defpackage;
public final class x92 implements kyc {
    public final byte a;
    public final va2 b;
    public final int c;

    public x92(va2 va2Var, int i, byte b) {
        this.a = b;
        this.b = va2Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.w0(i, (ay8) obj);
                return;
            default:
                va2Var.w0(i, new fy8((String) obj));
                return;
        }
    }
}
