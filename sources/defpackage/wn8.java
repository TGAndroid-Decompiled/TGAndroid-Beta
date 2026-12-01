package defpackage;
public final class wn8 implements Runnable {
    public final byte a;
    public final zn8 b;

    public wn8(zn8 zn8Var, byte b) {
        this.a = b;
        this.b = zn8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zn8 zn8Var = this.b;
        switch (b) {
            case 0:
                zn8Var.a(true);
                return;
            default:
                zn8Var.d();
                return;
        }
    }
}
