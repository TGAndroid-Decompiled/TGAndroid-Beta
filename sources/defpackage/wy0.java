package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class wy0 extends p84 {
    public final RectF o;
    public final Rect p;
    public final yy0 q;

    public wy0(yy0 yy0Var, yy0 yy0Var2) {
        super(yy0Var2);
        this.q = yy0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        vy0 c;
        yy0 yy0Var = this.q;
        if (yy0Var.b) {
            ArrayList<xy0> tabs = yy0Var.getTabs();
            if (!tabs.isEmpty() && (c = yy0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                yy0Var.d(rectF, c2);
                Rect bounds = c.l.getBounds();
                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
                    return 2;
                }
                if (rectF.contains(f, f2)) {
                    return 1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final void h(ArrayList arrayList) {
        yy0 yy0Var = this.q;
        if (yy0Var.b) {
            ArrayList<xy0> tabs = yy0Var.getTabs();
            if (tabs.isEmpty() || yy0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            yy0 yy0Var = this.q;
            ArrayList<xy0> tabs = yy0Var.getTabs();
            if (!tabs.isEmpty()) {
                xy0 xy0Var = tabs.get(0);
                if (i == 1) {
                    yy0Var.b();
                    return true;
                } else if (i == 2) {
                    yy0Var.g(xy0Var, new bn0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        xy0 xy0Var;
        vy0 c;
        String k;
        String k2;
        yy0 yy0Var = this.q;
        ArrayList<xy0> tabs = yy0Var.getTabs();
        if (tabs.isEmpty()) {
            xy0Var = null;
        } else {
            xy0Var = tabs.get(0);
        }
        if (xy0Var == null) {
            c = null;
        } else {
            c = yy0Var.c(xy0Var);
        }
        v4Var.i("android.widget.Button");
        v4Var.b(s4.e);
        String str = "";
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            v4Var.h(rect);
            v4Var.j("");
            v4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        yy0Var.d(rectF, c2);
        if (xy0Var.b() != null) {
            str = xy0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = nd6.M0(2131751974, null);
            } else {
                k2 = b10.k(new StringBuilder(nd6.M0(2131751974, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = nd6.M0(2131747512, null);
        } else {
            k = b10.k(new StringBuilder(nd6.M0(2131747512, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
