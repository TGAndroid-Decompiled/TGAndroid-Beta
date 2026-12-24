package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class xx4 extends f81 implements hg4 {
    public final fp0 p0;
    public final h8c q0;
    public boolean r0;

    public xx4(Context context, h8c h8cVar) {
        super(h8cVar, context, true);
        this.p0 = new fp0(0, this, m93.h, 320L, true);
        this.q0 = h8cVar;
        f();
        setOutlineProvider(d5d.b);
    }

    public final int m(int i) {
        h8c h8cVar = this.q0;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fp0 fp0Var = this.p0;
        if (fp0Var != null && this.r0) {
            try {
                float f = fp0Var.e;
                int f2 = or2.f(f, m(l8c.X5), m(l8c.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(or2.f(f, m(l8c.k7), m(l8c.Bi)));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        boolean o;
        this.r0 = true;
        h8c h8cVar = this.q0;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * cn.M(1.0f));
        setColor(or2.f(f3, m(l8c.X5), m(l8c.xi)));
        setTextColor(or2.f(f3, m(l8c.k7), m(l8c.Bi)));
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
    public final void v0(float f, int i) {
    }
}
