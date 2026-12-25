package defpackage;

import android.content.Context;
public final class yr9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final b61 c;
    public final Context d;
    public final z6c e;

    public yr9(Runnable runnable, b61 b61Var, Context context, z6c z6cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b61Var;
        this.d = context;
        this.e = z6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z6c z6cVar = this.e;
        Context context = this.d;
        b61 b61Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 10), z6cVar)).j();
                return;
            case 1:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 12), z6cVar)).j();
                return;
            default:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 13), z6cVar)).j();
                return;
        }
    }
}
