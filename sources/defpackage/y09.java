package defpackage;
public final class y09 implements Runnable {
    public final byte a;
    public final e19 b;

    public y09(e19 e19Var, byte b) {
        this.a = b;
        this.b = e19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e19 e19Var = this.b;
        switch (b) {
            case 0:
                e19Var.h0 = true;
                return;
            case 1:
                e19Var.r();
                return;
            default:
                if (!e19Var.n0) {
                    ox6 ox6Var = e19Var.M;
                    ox6Var.getClass();
                    ox6Var.r(e19Var);
                    return;
                }
                return;
        }
    }
}
