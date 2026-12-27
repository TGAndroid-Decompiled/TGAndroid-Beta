package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public class z4b implements qf7 {
    public final w4b a;
    public final wi0 b;
    public final krd c;
    public final jo0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public z4b(w4b w4bVar, wi0 wi0Var, krd krdVar) {
        this.a = w4bVar;
        this.b = wi0Var;
        this.c = krdVar;
        this.d = r1g.m(krdVar);
    }

    @Override
    public final boolean a() {
        return this instanceof a5b;
    }

    @Override
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z;
        if (w4bVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public void e(View view, boolean z) {
        if (z) {
            this.h = view.getVisibility();
            view.setVisibility(4);
        } else if (view.getVisibility() == 4) {
            view.setVisibility(this.h);
        }
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = this.d;
        return jo0Var.a(jo0Var.e);
    }

    @Override
    public final wn0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final wn0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override
    public final View getMenuHostView() {
        return this.e;
    }

    @Override
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final krd getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override
    public int getMenuShiftY() {
        return this.w;
    }

    @Override
    public View getMenuView() {
        return this.e;
    }

    @Override
    public final w4b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public boolean k() {
        int i;
        View view = this.e;
        if (view != null && !this.n) {
            int[] iArr = this.x;
            view.getLocationOnScreen(iArr);
            View view2 = this.e;
            Rect rect = this.y;
            view2.getWindowVisibleDisplayFrame(rect);
            if (rect.height() > 0) {
                i = rect.centerY();
            } else {
                i = an.q.y / 2;
            }
            if ((this.e.getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return !(this instanceof a5b);
    }

    @Override
    public final eo0 m(w4b w4bVar) {
        eo0 c = this.b.e.c(w4bVar, null, false);
        c.q(this.d);
        g19.s(c, an.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.b.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }
}
