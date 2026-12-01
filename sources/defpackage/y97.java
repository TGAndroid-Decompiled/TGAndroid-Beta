package defpackage;

import android.content.Context;
public final class y97 extends yc2 {
    public int Md;
    public int Nd;
    public int Od;
    public final z97 Pd;

    public y97(z97 z97Var, Context context, int i, atb atbVar) {
        super(context, i, true, null, atbVar);
        this.Pd = z97Var;
        this.Md = Integer.MAX_VALUE;
        this.Nd = Integer.MAX_VALUE;
        this.Od = -1;
    }

    @Override
    public final lua Y2() {
        return lua.d(1, this, this.Pd.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int e1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.vb.x0 && i2 != 0 && this.Md != Integer.MAX_VALUE && i4 != 0 && this.Nd != Integer.MAX_VALUE) {
            int i5 = this.Od;
            int i6 = 0;
            if (getMessageObject() == null) {
                e1 = 0;
            } else {
                e1 = getMessageObject().e1();
            }
            if (i5 == e1) {
                if (!this.Pd.A0) {
                    setTranslationY(-(i2 - this.Md));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(q53.h).start();
                }
                this.Md = getTop();
                this.Nd = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().e1();
                }
                this.Od = i6;
            }
        }
    }
}
