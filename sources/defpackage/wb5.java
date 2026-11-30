package defpackage;
public final class wb5 implements Runnable {
    public final byte a;
    public final xb5 b;

    public wb5(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                int width = xb5Var.getWidth();
                int height = xb5Var.getHeight();
                if (xb5Var.w && !xb5Var.y && width > 0 && height > 0 && !xb5Var.a.isEmpty() && xb5Var.F > 0.0f && xb5Var.b() && Math.abs(Math.log((width / height) / xb5Var.F)) > 0.06d) {
                    xb5Var.f(true);
                    return;
                }
                return;
            default:
                if (xb5Var.y) {
                    xb5Var.g();
                    xb5Var.post(new wb5(xb5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
