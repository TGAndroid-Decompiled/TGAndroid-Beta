package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class w52 extends rkb {
    public final byte O = 1;
    public final Object P;

    public w52(lic licVar, Context context, js4 js4Var) {
        super(context, js4Var, 0, null);
        this.P = licVar;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                lic licVar = (lic) this.P;
                ogc ogcVar = licVar.n;
                float f = 1.0f;
                if (z2) {
                    ViewPropertyAnimator animate = ((TextView) ogcVar.d).animate();
                    if (z) {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                    return;
                }
                ((TextView) ogcVar.d).animate().cancel();
                TextView textView = (TextView) licVar.n.d;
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
        switch (this.O) {
            case 0:
                return super.getTranslationY() - ((j62) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                uka ukaVar = ((qka) this.P).d;
                super.onMeasure(i, wz8.f(ukaVar.e, ukaVar.n - ukaVar.r.getPaddingTop(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.O) {
            case 0:
                super.setTranslationY(f + ((j62) this.P).e0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public w52(int i, y93 y93Var, qka qkaVar, Context context) {
        super(context, null, i, y93Var);
        this.P = qkaVar;
    }

    public w52(j62 j62Var, Context context, js4 js4Var, f6c f6cVar) {
        super(context, js4Var, 1, f6cVar);
        this.P = j62Var;
    }
}
