package defpackage;
public final class xs7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final ot7 c;

    public xs7(nt7 nt7Var, ot7 ot7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = ot7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot7 ot7Var = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.z0(ot7Var.g);
                return;
            case 1:
                nt7Var.z0(ot7Var.h);
                return;
            case 2:
                nt7Var.z0(ot7Var.d);
                return;
            default:
                nt7Var.getClass();
                if (!ot7Var.j) {
                    ot7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        it7 it7Var = nt7Var.b[i].g;
                        if (it7Var != null) {
                            it7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
