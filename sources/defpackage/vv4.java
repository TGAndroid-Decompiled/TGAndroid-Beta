package defpackage;

import android.app.Activity;
public final class vv4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final xv4 d;
    public final String e;
    public final ule f;

    public vv4(Activity activity, int i, xv4 xv4Var, String str, ule uleVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = xv4Var;
        this.e = str;
        this.f = uleVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ule uleVar = this.f;
                xv4 xv4Var = this.d;
                yaf.g(this.b, this.c, xv4Var, this.e, xv4Var.k1, uleVar);
                return;
            default:
                ule uleVar2 = this.f;
                xv4 xv4Var2 = this.d;
                yaf.g(this.b, this.c, xv4Var2, this.e, xv4Var2.k1, uleVar2);
                return;
        }
    }
}
