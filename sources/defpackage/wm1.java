package defpackage;
public final class wm1 implements Runnable {
    public final byte a;
    public final ny9 b;

    public wm1(ny9 ny9Var, byte b) {
        this.a = b;
        this.b = ny9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny9 ny9Var = this.b;
        switch (b) {
            case 0:
                if (!ny9Var.Q) {
                    ny9Var.Q = true;
                    ny9Var.a(new wm1(ny9Var, (byte) 2), false);
                    ny9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                ny9Var.dismiss();
                return;
            case 2:
                ny9Var.getClass();
                pm.h3(new wm1(ny9Var, (byte) 4));
                return;
            case 3:
                pm.h3(new wm1(ny9Var, (byte) 5));
                return;
            case 4:
                ny9Var.c();
                return;
            default:
                ny9Var.b();
                return;
        }
    }
}
