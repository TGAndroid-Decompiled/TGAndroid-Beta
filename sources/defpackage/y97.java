package defpackage;

import android.content.Context;
public final class y97 extends ld2 {
    public final wr Pd;

    public y97(wr wrVar, Context context, int i, z17 z17Var, hvb hvbVar) {
        super(context, i, false, z17Var, hvbVar);
        this.Pd = wrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((aa7) this.Pd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = aa7.e0;
        ((aa7) this.Pd.d).h(this);
    }

    @Override
    public final void z3(e97 e97Var, z87 z87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(e97Var, z87Var, z, z2, z3, z4);
        int i = aa7.e0;
        ((aa7) this.Pd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((aa7) this.Pd.d).f.invalidate();
    }
}
