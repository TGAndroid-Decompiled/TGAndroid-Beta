package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class xx0 extends x74 {
    public final RectF o;
    public final Rect p;
    public final zx0 q;

    public xx0(zx0 zx0Var, zx0 zx0Var2) {
        super(zx0Var2);
        this.q = zx0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        wx0 c;
        zx0 zx0Var = this.q;
        if (zx0Var.b) {
            ArrayList<yx0> tabs = zx0Var.getTabs();
            if (!tabs.isEmpty() && (c = zx0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                zx0Var.d(rectF, c2);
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
        zx0 zx0Var = this.q;
        if (zx0Var.b) {
            ArrayList<yx0> tabs = zx0Var.getTabs();
            if (tabs.isEmpty() || zx0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            zx0 zx0Var = this.q;
            ArrayList<yx0> tabs = zx0Var.getTabs();
            if (!tabs.isEmpty()) {
                yx0 yx0Var = tabs.get(0);
                if (i == 1) {
                    zx0Var.b();
                    return true;
                } else if (i == 2) {
                    zx0Var.g(yx0Var, new bm0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        yx0 yx0Var;
        wx0 c;
        String k;
        String k2;
        zx0 zx0Var = this.q;
        ArrayList<yx0> tabs = zx0Var.getTabs();
        if (tabs.isEmpty()) {
            yx0Var = null;
        } else {
            yx0Var = tabs.get(0);
        }
        if (yx0Var == null) {
            c = null;
        } else {
            c = zx0Var.c(yx0Var);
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
        zx0Var.d(rectF, c2);
        if (yx0Var.b() != null) {
            str = yx0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = xd6.M0(2131751998, null);
            } else {
                k2 = b00.k(new StringBuilder(xd6.M0(2131751998, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = xd6.M0(2131747536, null);
        } else {
            k = b00.k(new StringBuilder(xd6.M0(2131747536, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
