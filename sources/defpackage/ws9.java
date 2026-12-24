package defpackage;

import android.app.Activity;
public final class ws9 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final Activity c;
    public final h8c d;
    public final fi7 e;

    public ws9(yx1 yx1Var, Activity activity, h8c h8cVar, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = activity;
        this.d = h8cVar;
        this.e = fi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.e;
        h8c h8cVar = this.d;
        Activity activity = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                return;
            case 1:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                return;
            default:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                return;
        }
    }
}
