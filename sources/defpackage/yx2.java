package defpackage;
public final class yx2 implements Runnable {
    public final byte a;
    public final my2 b;

    public yx2(my2 my2Var, byte b) {
        this.a = b;
        this.b = my2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                my2Var.c0 = null;
                return;
            case 1:
                my2Var.A.e0(null);
                l68 l68Var = my2Var.C;
                if (l68Var != null) {
                    l68Var.a();
                    my2Var.z.removeView(my2Var.C);
                    my2Var.C = null;
                    return;
                }
                return;
            default:
                my2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(h63.h).start();
                return;
        }
    }
}
