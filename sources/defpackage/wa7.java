package defpackage;

import android.content.Context;
public final class wa7 extends td2 {
    public final is Yd;

    public wa7(is isVar, Context context, int i, x27 x27Var, ewb ewbVar) {
        super(context, i, false, x27Var, ewbVar);
        this.Yd = isVar;
    }

    @Override
    public final void A3(ca7 ca7Var, x97 x97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.A3(ca7Var, x97Var, z, z2, z3, z4);
        int i = ya7.e0;
        ((ya7) this.Yd.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((ya7) this.Yd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ya7.e0;
        ((ya7) this.Yd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ya7) this.Yd.d).f.invalidate();
    }
}
