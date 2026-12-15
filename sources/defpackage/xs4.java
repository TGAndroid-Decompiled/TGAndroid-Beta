package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class xs4 extends o61 implements qb4 {
    public final on0 m0;
    public final ayb n0;
    public boolean o0;

    public xs4(Context context, ayb aybVar) {
        super(aybVar, context, true);
        this.m0 = new on0(0, this, f73.h, 320L, true);
        this.n0 = aybVar;
        f();
        setOutlineProvider(jsc.b);
    }

    public final int m(int i) {
        ayb aybVar = this.n0;
        if (aybVar != null) {
            return aybVar.i(i);
        }
        return eyb.v0(null, i, false);
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        boolean o;
        this.o0 = true;
        ayb aybVar = this.n0;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(hp2.f(f3, m(eyb.X5), m(eyb.xi)));
        setTextColor(hp2.f(f3, m(eyb.k7), m(eyb.Bi)));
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
    public final void updateColors() {
        super.updateColors();
        on0 on0Var = this.m0;
        if (on0Var != null && this.o0) {
            try {
                float f = on0Var.e;
                int f2 = hp2.f(f, m(eyb.X5), m(eyb.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(hp2.f(f, m(eyb.k7), m(eyb.Bi)));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
