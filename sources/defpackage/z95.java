package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class z95 implements t95, in0, c95 {
    public final t95 a;
    public final t95 b;
    public final oo9 c = new oo9(0, false);
    public float d;

    public z95(t95 t95Var, t95 t95Var2) {
        this.a = t95Var;
        this.b = t95Var2;
    }

    public static c95 h(t95 t95Var) {
        if (t95Var instanceof c95) {
            c95 c95Var = (c95) t95Var;
            if (c95Var.g()) {
                return c95Var;
            }
        }
        return null;
    }

    @Override
    public final int a() {
        return i().a();
    }

    @Override
    public final hn0 b() {
        hn0 hn0Var = new hn0(this, this, this);
        c(hn0Var);
        return hn0Var;
    }

    @Override
    public final void c(hn0 hn0Var) {
        this.c.add(hn0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        if (this.d < 1.0f) {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            h(this.a).d(f3, f4, i2, canvas2, rectF2);
        } else {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        float f5 = this.d;
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas2.saveLayerAlpha(null, (int) (f5 * 255.0f));
            }
            RectF rectF3 = rectF2;
            Canvas canvas3 = canvas2;
            int i3 = i2;
            h(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int e() {
        return i().e();
    }

    @Override
    public final int f() {
        return i().f();
    }

    @Override
    public final boolean g() {
        if (h(this.a) != null && h(this.b) != null) {
            return true;
        }
        return false;
    }

    public final c95 i() {
        c95 h = h(this.a);
        c95 h2 = h(this.b);
        if (h.e() <= h2.e()) {
            return h;
        }
        return h2;
    }

    public final void j(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                hn0 hn0Var = (hn0) it.next();
                hn0Var.updateColors();
                hn0Var.invalidateSelf();
            }
        }
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.t(f, f2, f3, f4, canvas);
            f5 = f;
            canvas2 = canvas;
            f8 = f4;
            f7 = f3;
            f6 = f2;
        } else {
            f5 = f;
            f6 = f2;
            f7 = f3;
            f8 = f4;
            canvas2 = canvas;
        }
        float f9 = this.d;
        if (f9 > 0.0f) {
            if (f9 < 1.0f) {
                canvas2.saveLayerAlpha(f5, f6, f7, f8, (int) (f9 * 255.0f));
            }
            Canvas canvas3 = canvas2;
            this.b.t(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }
}
