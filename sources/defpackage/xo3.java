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
                zn3 zn3Var = new zn3(dbc.A0(dbc.F0(str, null, null)), 0L, null, false);
                zn3Var.e = str;
                zn3Var.f = 2131232500;
                dp3Var.c(zn3Var);
                return;
        }
    }
}
