package defpackage;

import android.content.Context;
public final class we9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final e31 c;
    public final Context d;
    public final trb e;

    public we9(Runnable runnable, e31 e31Var, Context context, trb trbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = e31Var;
        this.d = context;
        this.e = trbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        trb trbVar = this.e;
        Context context = this.d;
        e31 e31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 10), trbVar)).j();
                return;
            case 1:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 12), trbVar)).j();
                return;
            default:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 13), trbVar)).j();
                return;
        }
    }
}
