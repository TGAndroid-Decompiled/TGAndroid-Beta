package defpackage;
public final class xo3 implements Runnable {
    public final byte a;
    public final dp3 b;
    public final String c;

    public xo3(dp3 dp3Var, String str, byte b) {
        this.a = b;
        this.b = dp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dp3 dp3Var = this.b;
        switch (b) {
            case 0:
                dp3Var.D(str);
                return;
            default:
                dp3Var.L = str;
                ao3 ao3Var = new ao3(p9c.z0(p9c.E0(str, null, null)), 0L, null, false);
                ao3Var.e = str;
                ao3Var.f = 2131232496;
                dp3Var.c(ao3Var);
                return;
        }
    }
}
