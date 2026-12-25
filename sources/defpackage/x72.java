package defpackage;
public final class x72 implements Runnable {
    public final byte a;
    public final f82 b;
    public final ew5 c;

    public x72(f82 f82Var, ew5 ew5Var, byte b) {
        this.a = b;
        this.b = f82Var;
        this.c = ew5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ew5 ew5Var = this.c;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((pq2) ew5Var).x();
                } catch (Exception unused) {
                }
                cn.g3(new x72(f82Var, ew5Var, (byte) 1));
                return;
            default:
                f82Var.i0(ew5Var);
                return;
        }
    }
}
