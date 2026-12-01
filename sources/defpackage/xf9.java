package defpackage;

import android.app.Activity;
public final class xf9 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final Activity c;
    public final ysb d;
    public final a87 e;

    public xf9(ov1 ov1Var, Activity activity, ysb ysbVar, a87 a87Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = activity;
        this.d = ysbVar;
        this.e = a87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.e;
        ysb ysbVar = this.d;
        Activity activity = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                return;
            case 1:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                return;
            default:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                return;
        }
    }
}
