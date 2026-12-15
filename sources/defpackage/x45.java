package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x45 implements w87 {
    public final oh0 a;
    public final jm0 b;
    public final cyb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public nva h;
    public boolean n;

    public x45(oh0 oh0Var, jm0 jm0Var, cyb cybVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = cybVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z;
        int i = 0;
        if (nvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        FrameLayout frameLayout = this.e;
        if (z) {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, nva nvaVar, v06 v06Var) {
        FrameLayout frameLayout2;
        if (nvaVar == null || nvaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(v06Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = nvaVar;
        v06Var.p = new ky0(nvaVar, (byte) 2);
        nvaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) v06Var.H);
        return true;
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
        return this.b.K1();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return this.b;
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
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final jm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override
    public final View getMenuHostView() {
        return this.e;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final cyb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return bm.M(8.0f);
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
        return this.f;
    }

    @Override
    public final nva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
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
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(nva nvaVar) {
        rm0 c = this.a.e.c(nvaVar, null, false);
        c.q(this.b);
        ft8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m55 m55Var = this.a.f;
        if (m55Var != null) {
            m55Var.j(f);
        }
    }
}
