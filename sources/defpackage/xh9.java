package defpackage;

import android.content.Context;
public final class xh9 implements zh9 {
    public final Runnable a;
    public final c41 b;
    public final Context c;
    public final hvb d;
    public final Runnable e;

    public xh9(Runnable runnable, c41 c41Var, Context context, hvb hvbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = c41Var;
        this.c = context;
        this.d = hvbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        pl.f3(new vh9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        pl.f3(new qy8(this.a, this.b, (byte) 28), 200L);
    }

    @Override
    public final void n() {
        this.e.run();
    }
}
