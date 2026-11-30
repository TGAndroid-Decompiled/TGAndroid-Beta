package defpackage;

import android.content.Context;
public final class ye9 implements af9 {
    public final Runnable a;
    public final e31 b;
    public final Context c;
    public final trb d;
    public final Runnable e;

    public ye9(Runnable runnable, e31 e31Var, Context context, trb trbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = e31Var;
        this.c = context;
        this.d = trbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        hl.e3(new we9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        hl.e3(new c39(this.a, this.b, (byte) 17), 200L);
    }

    @Override
    public final void i() {
        this.e.run();
    }
}
