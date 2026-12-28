package defpackage;
public final class wr8 implements Runnable {
    public final byte a;
    public final zr8 b;

    public wr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                zr8Var.a(true);
                return;
            default:
                zr8Var.d();
                return;
        }
    }
}
