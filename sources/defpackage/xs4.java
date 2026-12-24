package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class xs4 extends l61 implements nb4 {
    public final mn0 m0;
    public final k0c n0;
    public boolean o0;

    public xs4(Context context, k0c k0cVar) {
        super(k0cVar, context, true);
        this.m0 = new mn0(0, this, a73.h, 320L, true);
        this.n0 = k0cVar;
        f();
        setOutlineProvider(svc.b);
    }

    public final int m(int i) {
        k0c k0cVar = this.n0;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        mn0 mn0Var = this.m0;
        if (mn0Var != null && this.o0) {
            try {
                float f = mn0Var.e;
                int f2 = fp2.f(f, m(p0c.X5), m(p0c.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(fp2.f(f, m(p0c.k7), m(p0c.Bi)));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        boolean o;
        this.o0 = true;
        k0c k0cVar = this.n0;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(fp2.f(f3, m(p0c.X5), m(p0c.xi)));
        setTextColor(fp2.f(f3, m(p0c.k7), m(p0c.Bi)));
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
    public final void o0(float f, int i) {
    }
}
