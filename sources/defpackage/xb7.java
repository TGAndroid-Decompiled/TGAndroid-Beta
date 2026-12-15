package defpackage;

import android.content.Context;
public final class xb7 extends yd2 {
    public final js je;

    public xb7(js jsVar, Context context, int i, y37 y37Var, cyb cybVar) {
        super(context, i, false, y37Var, cybVar);
        this.je = jsVar;
    }

    @Override
    public final void B3(db7 db7Var, ya7 ya7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(db7Var, ya7Var, z, z2, z3, z4);
        int i = zb7.e0;
        ((zb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((zb7) this.je.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = zb7.e0;
        ((zb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((zb7) this.je.d).f.invalidate();
    }
}
