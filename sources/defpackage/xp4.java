package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class xp4 extends d51 implements b94 {
    public final fm0 m0;
    public final kqb n0;
    public boolean o0;

    public xp4(Context context, kqb kqbVar) {
        super(kqbVar, context, true);
        this.m0 = new fm0(0, this, t43.h, 320L, true);
        this.n0 = kqbVar;
        f();
        setOutlineProvider(pkc.b);
    }

    public final int m(int i) {
        kqb kqbVar = this.n0;
        if (kqbVar != null) {
            return kqbVar.h(i);
        }
        return pqb.w0(null, i, false);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        boolean o;
        this.o0 = true;
        kqb kqbVar = this.n0;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * gl.M(1.0f));
        setColor(en2.f(f3, m(pqb.d6), m(pqb.Fi)));
        setTextColor(en2.f(f3, m(pqb.q7), m(pqb.Ji)));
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
        fm0 fm0Var = this.m0;
        if (fm0Var != null && this.o0) {
            try {
                float f = fm0Var.e;
                int f2 = en2.f(f, m(pqb.d6), m(pqb.Fi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(en2.f(f, m(pqb.q7), m(pqb.Ji)));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
