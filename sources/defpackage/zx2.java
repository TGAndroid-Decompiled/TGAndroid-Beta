package defpackage;
public final class zx2 implements Runnable {
    public final byte a;
    public final oy2 b;

    public zx2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.c0 = null;
                return;
            case 1:
                oy2Var.A.g0(null);
                o28 o28Var = oy2Var.C;
                if (o28Var != null) {
                    o28Var.a();
                    oy2Var.z.removeView(oy2Var.C);
                    oy2Var.C = null;
                    return;
                }
                return;
            default:
                oy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(j63.h).start();
                return;
        }
    }
}
