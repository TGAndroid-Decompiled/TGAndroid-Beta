package defpackage;

import android.content.Context;
public final class w97 implements Runnable {
    public final byte a;
    public final ga7 b;
    public final Context c;

    public w97(ga7 ga7Var, Context context, byte b) {
        this.a = b;
        this.b = ga7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ga7 ga7Var = this.b;
        switch (b) {
            case 0:
                ga7Var.d0.a(false);
                ul.e3(new w97(ga7Var, context, (byte) 1));
                return;
            default:
                if (ul.E1(context)) {
                    new tr8(43, ga7Var.d0.G, context).show();
                    return;
                }
                return;
        }
    }
}
