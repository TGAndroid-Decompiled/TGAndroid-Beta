package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class zq4 extends o51 implements z94 {
    public final qm0 m0;
    public final ysb n0;
    public boolean o0;

    public zq4(Context context, ysb ysbVar) {
        super(ysbVar, context, true);
        this.m0 = new qm0(0, this, q53.h, 320L, true);
        this.n0 = ysbVar;
        f();
        setOutlineProvider(bnc.b);
    }

    public final int m(int i) {
        ysb ysbVar = this.n0;
        if (ysbVar != null) {
            return ysbVar.i(i);
        }
        return ctb.w0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        qm0 qm0Var = this.m0;
        if (qm0Var != null && this.o0) {
            try {
                float f = qm0Var.e;
                int f2 = yn2.f(f, m(ctb.d6), m(ctb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(yn2.f(f, m(ctb.q7), m(ctb.Ji)));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        boolean o;
        this.o0 = true;
        ysb ysbVar = this.n0;
        if (ysbVar != null) {
            o = ysbVar.b();
        } else {
            o = ctb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * gl.M(1.0f));
        setColor(yn2.f(f3, m(ctb.d6), m(ctb.Fi)));
        setTextColor(yn2.f(f3, m(ctb.q7), m(ctb.Ji)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (o) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
                return;
            }
            setOutlineAmbientShadowColor(1610612736);
            setOutlineSpotShadowColor(1610612736);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
