package defpackage;
public final class yz2 implements Runnable {
    public final byte a;
    public final n03 b;

    public yz2(n03 n03Var, byte b) {
        this.a = b;
        this.b = n03Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n03 n03Var = this.b;
        switch (b) {
            case 0:
                n03Var.c0 = null;
                return;
            case 1:
                n03Var.A.f0(null);
                vc8 vc8Var = n03Var.C;
                if (vc8Var != null) {
                    vc8Var.a();
                    n03Var.z.removeView(n03Var.C);
                    n03Var.C = null;
                    return;
                }
                return;
            default:
                n03Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(i83.h).start();
                return;
        }
    }
}
