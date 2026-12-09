package defpackage;
public final class zo1 implements Runnable {
    public final byte a;
    public final wz5 b;

    public zo1(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5Var.s();
                return;
            case 1:
                wz5Var.s();
                return;
            case 2:
                wz5Var.s();
                return;
            case 3:
                pz5 pz5Var = wz5Var.m;
                if (pz5Var != null) {
                    bm.w1(pz5Var.getContentView());
                    return;
                }
                return;
            case 4:
                pz5 pz5Var2 = wz5Var.m;
                if (pz5Var2 != null) {
                    bm.w1(pz5Var2.getContentView());
                    return;
                }
                return;
            case 5:
                pz5 pz5Var3 = wz5Var.m;
                if (pz5Var3 != null) {
                    bm.w1(pz5Var3.getContentView());
                    return;
                }
                return;
            case 6:
                wz5Var.s();
                return;
            case 7:
                wz5Var.s();
                return;
            default:
                wz5Var.v();
                return;
        }
    }
}
