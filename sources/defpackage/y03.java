package defpackage;
public final class y03 implements Runnable {
    public final byte a;
    public final n13 b;

    public y03(n13 n13Var, byte b) {
        this.a = b;
        this.b = n13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n13 n13Var = this.b;
        switch (b) {
            case 0:
                n13Var.c0 = null;
                return;
            case 1:
                n13Var.A.f0(null);
                kd8 kd8Var = n13Var.C;
                if (kd8Var != null) {
                    kd8Var.a();
                    n13Var.z.removeView(n13Var.C);
                    n13Var.C = null;
                    return;
                }
                return;
            default:
                n13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(k93.h).start();
                return;
        }
    }
}
