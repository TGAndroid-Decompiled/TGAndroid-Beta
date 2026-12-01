package defpackage;

import android.content.Context;
public final class yf9 implements ag9 {
    public final Runnable a;
    public final p31 b;
    public final Context c;
    public final vsb d;
    public final Runnable e;

    public yf9(Runnable runnable, p31 p31Var, Context context, vsb vsbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = p31Var;
        this.c = context;
        this.d = vsbVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        gl.e3(new wf9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        gl.e3(new c49(this.a, this.b, (byte) 17), 200L);
    }

    @Override
    public final void m() {
        this.e.run();
    }
}
