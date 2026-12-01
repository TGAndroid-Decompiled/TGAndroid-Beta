package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class yq4 extends o51 implements y94 {
    public final qm0 m0;
    public final vsb n0;
    public boolean o0;

    public yq4(Context context, vsb vsbVar) {
        super(vsbVar, context, true);
        this.m0 = new qm0(0, this, q53.h, 320L, true);
        this.n0 = vsbVar;
        f();
        setOutlineProvider(ymc.b);
    }

    public final int m(int i) {
        vsb vsbVar = this.n0;
        if (vsbVar != null) {
            return vsbVar.i(i);
        }
        return zsb.w0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        qm0 qm0Var = this.m0;
        if (qm0Var != null && this.o0) {
            try {
                float f = qm0Var.e;
                int f2 = yn2.f(f, m(zsb.d6), m(zsb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(yn2.f(f, m(zsb.q7), m(zsb.Ji)));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        boolean o;
        this.o0 = true;
        vsb vsbVar = this.n0;
        if (vsbVar != null) {
            o = vsbVar.b();
        } else {
            o = zsb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * gl.M(1.0f));
        setColor(yn2.f(f3, m(zsb.d6), m(zsb.Fi)));
        setTextColor(yn2.f(f3, m(zsb.q7), m(zsb.Ji)));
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
