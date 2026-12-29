package defpackage;
public final class yh5 implements Runnable {
    public final byte a;
    public final zh5 b;

    public yh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                int width = zh5Var.getWidth();
                int height = zh5Var.getHeight();
                if (zh5Var.w && !zh5Var.y && width > 0 && height > 0 && !zh5Var.a.isEmpty() && zh5Var.I > 0.0f && zh5Var.b() && Math.abs(Math.log((width / height) / zh5Var.I)) > 0.06d) {
                    zh5Var.f(true);
                    return;
                }
                return;
            default:
                if (zh5Var.y) {
                    zh5Var.g();
                    zh5Var.post(new yh5(zh5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
