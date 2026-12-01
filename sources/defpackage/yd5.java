package defpackage;
public final class yd5 implements Runnable {
    public final byte a;
    public final zd5 b;

    public yd5(zd5 zd5Var, byte b) {
        this.a = b;
        this.b = zd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zd5 zd5Var = this.b;
        switch (b) {
            case 0:
                int width = zd5Var.getWidth();
                int height = zd5Var.getHeight();
                if (zd5Var.w && !zd5Var.y && width > 0 && height > 0 && !zd5Var.a.isEmpty() && zd5Var.F > 0.0f && zd5Var.b() && Math.abs(Math.log((width / height) / zd5Var.F)) > 0.06d) {
                    zd5Var.f(true);
                    return;
                }
                return;
            default:
                if (zd5Var.y) {
                    zd5Var.g();
                    zd5Var.post(new yd5(zd5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
