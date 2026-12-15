package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wm8 implements w87 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public ah2 K;
    public final Activity a;
    public final View b;
    public final xj1 c;
    public final nva d;
    public final tm0 e;
    public final m55 f;
    public final jm0 h;
    public final sr1 n;
    public final cyb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public wm8(Activity activity, View view, xj1 xj1Var, nva nvaVar, tm0 tm0Var, m55 m55Var, jm0 jm0Var, sr1 sr1Var, cyb cybVar) {
        this.a = activity;
        this.b = view;
        this.c = xj1Var;
        this.d = nvaVar;
        this.e = tm0Var;
        this.f = m55Var;
        this.h = jm0Var;
        this.n = sr1Var;
        this.r = cybVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 1, cybVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z;
        if (nvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.s(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.v(rectF);
        if (this.x) {
            rectF.bottom += bm.M(6.0f);
            return true;
        }
        rectF.top -= bm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(gyb.c0(gyb.p1(0.12f, gyb.u0(gyb.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(bm.M(220.0f));
        frameLayout.setOnClickListener(new vm8(this, runnable, (byte) 0));
        this.s.a(frameLayout, l3f.o(-1, i));
        this.G = bm.M(i) + this.G;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.K1();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override
    public final jm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.E();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final cyb getMenuResourcesProvider() {
        return this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return 0;
    }

    @Override
    public final int getMenuShiftY() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return this.b;
    }

    @Override
    public final nva getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return this.x;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(nva nvaVar) {
        rm0 c = this.e.c(nvaVar, null, false);
        c.q(this.h);
        ft8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        nva nvaVar = this.d;
        if (nvaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        xj1 xj1Var = this.c;
        xj1Var.v(rectF);
        View E = xj1Var.E();
        int[] iArr = new int[2];
        E.getLocationInWindow(iArr);
        Rect rect = new Rect();
        E.getWindowVisibleDisplayFrame(rect);
        float M = bm.M(24.0f) + this.G;
        int i = this.H;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.F;
        int i3 = rect.bottom;
        if (i2 > 0) {
            i3 = Math.min(i3, i2);
        }
        float f = iArr[1];
        float f2 = i3 - (rectF.bottom + f);
        float f3 = (f + rectF.top) - rect.top;
        int i4 = 0;
        if (f2 < M && f2 <= f3) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (z && f3 < M) {
            i4 = (int) Math.max(0.0f, Math.min(f2 - bm.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        nvaVar.setOnClosed(new um8(this, (byte) 1));
        nvaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m55 m55Var = this.f;
        if (m55Var != null) {
            m55Var.j(f);
        }
        ah2 ah2Var = this.K;
        if (ah2Var != null) {
            ((myc) ah2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            nva nvaVar = this.d;
            if (!nvaVar.I && this.w) {
                this.y = false;
                nvaVar.post(new um8(this, (byte) 0));
            }
        }
    }
}
