package defpackage;
public final class zr9 implements Runnable {
    public final byte a;
    public final fs9 b;

    public zr9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                es9 es9Var = fs9Var.a;
                if (es9Var != null) {
                    es9Var.D();
                    return;
                }
                return;
            case 1:
                fs9Var.c.a(fs9Var.r);
                ds9 ds9Var = fs9Var.d;
                ds9Var.getClass();
                ds9Var.postRunnable(new cs9(ds9Var, (byte) 1));
                fs9Var.d = null;
                return;
            default:
                fs9Var.c.q(fs9Var.y);
                return;
        }
    }
}
