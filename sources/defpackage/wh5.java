package defpackage;
public final class wh5 implements Runnable {
    public final byte a;
    public final xh5 b;

    public wh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                int width = xh5Var.getWidth();
                int height = xh5Var.getHeight();
                if (xh5Var.w && !xh5Var.y && width > 0 && height > 0 && !xh5Var.a.isEmpty() && xh5Var.I > 0.0f && xh5Var.b() && Math.abs(Math.log((width / height) / xh5Var.I)) > 0.06d) {
                    xh5Var.f(true);
                    return;
                }
                return;
            default:
                if (xh5Var.y) {
                    xh5Var.g();
                    xh5Var.post(new wh5(xh5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
