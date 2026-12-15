package defpackage;
public final class z48 implements Runnable {
    public final byte a;
    public final u58 b;
    public final qy9 c;

    public z48(u58 u58Var, qy9 qy9Var, byte b) {
        this.a = b;
        this.b = u58Var;
        this.c = qy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy9 qy9Var = this.c;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.x0(qy9Var, true);
                return;
            default:
                u58Var.v0(qy9Var);
                return;
        }
    }
}
