package defpackage;
public final class xp3 implements Runnable {
    public final byte a;
    public final cq3 b;
    public final String c;

    public xp3(cq3 cq3Var, String str, byte b) {
        this.a = b;
        this.b = cq3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cq3 cq3Var = this.b;
        switch (b) {
            case 0:
                cq3Var.D(str);
                return;
            default:
                cq3Var.L = str;
                vo3 vo3Var = new vo3(qgc.B0(qgc.G0(str, null, null)), 0L, null, false);
                vo3Var.e = str;
                vo3Var.f = 2131232506;
                cq3Var.c(vo3Var);
                return;
        }
    }
}
