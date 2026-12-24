package defpackage;

import android.content.Context;
public final class ys9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final d61 c;
    public final Context d;
    public final h8c e;

    public ys9(Runnable runnable, d61 d61Var, Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = d61Var;
        this.d = context;
        this.e = h8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.e;
        Context context = this.d;
        d61 d61Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 10), h8cVar)).j();
                return;
            case 1:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 12), h8cVar)).j();
                return;
            default:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 13), h8cVar)).j();
                return;
        }
    }
}
