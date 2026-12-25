package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
public final class vx4 extends d81 implements fg4 {
    public final ep0 p0;
    public final z6c q0;
    public boolean r0;

    public vx4(Context context, z6c z6cVar) {
        super(z6cVar, context, true);
        this.p0 = new ep0(0, this, k93.h, 320L, true);
        this.q0 = z6cVar;
        f();
        setOutlineProvider(s3d.b);
    }

    public final int m(int i) {
        z6c z6cVar = this.q0;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        ep0 ep0Var = this.p0;
        if (ep0Var != null && this.r0) {
            try {
                float f = ep0Var.e;
                int f2 = mr2.f(f, m(d7c.X5), m(d7c.xi));
                Drawable background = getBackground();
                if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                    ((ShapeDrawable) background).getPaint().setColor(f2);
                    background.invalidateSelf();
                }
                setTextColor(mr2.f(f, m(d7c.k7), m(d7c.Bi)));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        boolean o;
        this.r0 = true;
        z6c z6cVar = this.q0;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * cn.M(1.0f));
        setColor(mr2.f(f3, m(d7c.X5), m(d7c.xi)));
        setTextColor(mr2.f(f3, m(d7c.k7), m(d7c.Bi)));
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
    public final void u0(float f, int i) {
    }
}
