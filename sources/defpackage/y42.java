package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class y42 extends kbb {
    public final byte L = 1;
    public final Object M;

    public y42(f8c f8cVar, Context context, bo4 bo4Var) {
        super(context, bo4Var, 0, null);
        this.M = f8cVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                f8c f8cVar = (f8c) this.M;
                j6c j6cVar = f8cVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) j6cVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) j6cVar.d).animate().cancel();
                TextView textView = (TextView) f8cVar.n.d;
                if (z) {
                    f = 0.0f;
                }
                textView.setAlpha(f);
                return;
            default:
                super.e(z, z2);
                return;
        }
    }

    @Override
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((l52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                xba xbaVar = ((tba) this.M).d;
                super.onMeasure(i, js8.f(xbaVar.e, xbaVar.n - xbaVar.r.getPaddingTop(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((l52) this.M).b0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public y42(int i, g83 g83Var, tba tbaVar, Context context) {
        super(context, null, i, g83Var);
        this.M = tbaVar;
    }

    public y42(l52 l52Var, Context context, bo4 bo4Var, iwb iwbVar) {
        super(context, bo4Var, 1, iwbVar);
        this.M = l52Var;
    }
}
