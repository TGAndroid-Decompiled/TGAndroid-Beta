package defpackage;
public final class zu1 implements Runnable {
    public final byte a;
    public final av1 b;

    public zu1(av1 av1Var, byte b) {
        this.a = b;
        this.b = av1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        av1 av1Var = this.b;
        switch (b) {
            case 0:
                eu1 eu1Var = av1Var.L.e0;
                if (eu1Var != null) {
                    eu1Var.X0 = false;
                    j12 j12Var = eu1Var.Y0;
                    if (j12Var != null) {
                        j12Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                eu1 eu1Var2 = av1Var.L.e0;
                if (eu1Var2 != null) {
                    eu1Var2.u1();
                    return;
                }
                return;
        }
    }
}
