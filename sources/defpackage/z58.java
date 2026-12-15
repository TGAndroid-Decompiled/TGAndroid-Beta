package defpackage;
public final class z58 implements Runnable {
    public final byte a;
    public final b68 b;
    public final oy c;

    public z58(b68 b68Var, oy oyVar, byte b) {
        this.a = b;
        this.b = b68Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.p(oyVar, true);
                return;
            default:
                b68Var.f.f(new z58(b68Var, oyVar, (byte) 0));
                return;
        }
    }
}
