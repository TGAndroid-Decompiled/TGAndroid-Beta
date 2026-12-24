package defpackage;

import android.content.Context;
public final class yi7 extends eg2 {
    public final lt Ke;

    public yi7(lt ltVar, Context context, int i, bb7 bb7Var, h8c h8cVar) {
        super(context, i, false, bb7Var, h8cVar);
        this.Ke = ltVar;
    }

    @Override
    public final void M3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.M3(fi7Var, ai7Var, z, z2, z3, z4);
        int i = aj7.h0;
        ((aj7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((aj7) this.Ke.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = aj7.h0;
        ((aj7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((aj7) this.Ke.d).f.invalidate();
    }
}
