package defpackage;
public final class w48 implements Runnable {
    public final byte a;
    public final r58 b;
    public final ny9 c;

    public w48(r58 r58Var, ny9 ny9Var, byte b) {
        this.a = b;
        this.b = r58Var;
        this.c = ny9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny9 ny9Var = this.c;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.x0(ny9Var, true);
                return;
            default:
                r58Var.v0(ny9Var);
                return;
        }
    }
}
