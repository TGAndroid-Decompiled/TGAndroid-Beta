package defpackage;
public final class zy7 implements Runnable {
    public final byte a;
    public final pz7 b;
    public final qz7 c;

    public zy7(pz7 pz7Var, qz7 qz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = qz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz7 qz7Var = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.G0(qz7Var.g);
                return;
            case 1:
                pz7Var.G0(qz7Var.h);
                return;
            case 2:
                pz7Var.G0(qz7Var.d);
                return;
            default:
                pz7Var.getClass();
                if (!qz7Var.j) {
                    qz7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        kz7 kz7Var = pz7Var.b[i].g;
                        if (kz7Var != null) {
                            kz7Var.k3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
