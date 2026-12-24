package defpackage;

import android.content.Context;
public final class wd7 extends b02 {
    public final boolean A0;
    public final fe7 B0;
    public final b02 z0;

    public wd7(fe7 fe7Var, Context context, int i, k0c k0cVar, b02 b02Var, boolean z) {
        super(i, k0cVar, context, false);
        this.B0 = fe7Var;
        this.z0 = b02Var;
        this.A0 = z;
    }

    @Override
    public final boolean b() {
        return this.z0.b();
    }

    @Override
    public final boolean c() {
        return this.z0.c();
    }

    @Override
    public final boolean d() {
        if (this.A0 && this.B0.u0 && this.w <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override
    public final boolean j() {
        return this.z0.j();
    }
}
