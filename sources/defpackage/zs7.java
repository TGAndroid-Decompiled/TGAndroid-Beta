package defpackage;
public final class zs7 implements Runnable {
    public final byte a;
    public final pt7 b;
    public final qt7 c;

    public zs7(pt7 pt7Var, qt7 qt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = qt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt7 qt7Var = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.z0(qt7Var.g);
                return;
            case 1:
                pt7Var.z0(qt7Var.h);
                return;
            case 2:
                pt7Var.z0(qt7Var.d);
                return;
            default:
                pt7Var.getClass();
                if (!qt7Var.j) {
                    qt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        kt7 kt7Var = pt7Var.b[i].g;
                        if (kt7Var != null) {
                            kt7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
