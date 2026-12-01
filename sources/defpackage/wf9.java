package defpackage;

import android.content.Context;
public final class wf9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final p31 c;
    public final Context d;
    public final vsb e;

    public wf9(Runnable runnable, p31 p31Var, Context context, vsb vsbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = p31Var;
        this.d = context;
        this.e = vsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vsb vsbVar = this.e;
        Context context = this.d;
        p31 p31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 10), vsbVar)).j();
                return;
            case 1:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 12), vsbVar)).j();
                return;
            default:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 13), vsbVar)).j();
                return;
        }
    }
}
