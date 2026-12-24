package defpackage;

import android.content.Context;
public final class zc7 extends yd2 {
    public final js ze;

    public zc7(js jsVar, Context context, int i, b57 b57Var, k0c k0cVar) {
        super(context, i, false, b57Var, k0cVar);
        this.ze = jsVar;
    }

    @Override
    public final void L3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.L3(fc7Var, ac7Var, z, z2, z3, z4);
        int i = bd7.e0;
        ((bd7) this.ze.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((bd7) this.ze.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = bd7.e0;
        ((bd7) this.ze.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((bd7) this.ze.d).f.invalidate();
    }
}
