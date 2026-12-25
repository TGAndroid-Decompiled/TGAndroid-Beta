package defpackage;

import android.app.Activity;
public final class yz4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final a05 d;
    public final String e;
    public final z6c f;

    public yz4(Activity activity, int i, a05 a05Var, String str, z6c z6cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = a05Var;
        this.e = str;
        this.f = z6cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                z6c z6cVar = this.f;
                a05 a05Var = this.d;
                fwc.g(this.b, this.c, a05Var, this.e, a05Var.k1, z6cVar);
                return;
            default:
                z6c z6cVar2 = this.f;
                a05 a05Var2 = this.d;
                fwc.g(this.b, this.c, a05Var2, this.e, a05Var2.k1, z6cVar2);
                return;
        }
    }
}
