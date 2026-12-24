package defpackage;

import android.content.Context;
public final class wj7 extends g22 {
    public final g22 C0;
    public final boolean D0;
    public final fk7 E0;

    public wj7(fk7 fk7Var, Context context, int i, h8c h8cVar, g22 g22Var, boolean z) {
        super(i, h8cVar, context, false);
        this.E0 = fk7Var;
        this.C0 = g22Var;
        this.D0 = z;
    }

    @Override
    public final boolean b() {
        return this.C0.b();
    }

    @Override
    public final boolean c() {
        return this.C0.c();
    }

    @Override
    public final boolean f() {
        if (this.D0 && this.E0.x0 && this.w <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override
    public final boolean j() {
        return this.C0.j();
    }
}
