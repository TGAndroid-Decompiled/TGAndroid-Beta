package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class ws4 extends o61 implements pb4 {
    public final on0 m0;
    public final yxb n0;
    public boolean o0;

    public ws4(Context context, yxb yxbVar) {
        super(yxbVar, context, true);
        this.m0 = new on0(0, this, f73.h, 320L, true);
        this.n0 = yxbVar;
        f();
        setOutlineProvider(hsc.b);
    }

    public final int m(int i) {
        yxb yxbVar = this.n0;
        if (yxbVar != null) {
            return yxbVar.i(i);
        }
        return cyb.v0(null, i, false);
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        boolean o;
        this.o0 = true;
        yxb yxbVar = this.n0;
        if (yxbVar != null) {
            o = yxbVar.a();
        } else {
            o = cyb.I.o();
        }
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(hp2.f(f3, m(cyb.X5), m(cyb.xi)));
        setTextColor(hp2.f(f3, m(cyb.k7), m(cyb.Bi)));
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
                int f2 = hp2.f(f, m(cyb.X5), m(cyb.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(hp2.f(f, m(cyb.k7), m(cyb.Bi)));
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
