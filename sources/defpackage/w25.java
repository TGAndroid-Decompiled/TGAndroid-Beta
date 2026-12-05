package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class w25 implements x67 {
    public final dh0 a;
    public final mm0 b;
    public final hvb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public wsa h;
    public boolean n;
    public boolean r;

    public w25(dh0 dh0Var, mm0 mm0Var, hvb hvbVar, int i) {
        this.a = dh0Var;
        this.b = mm0Var;
        this.c = hvbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(wsa wsaVar, s7 s7Var) {
        boolean z;
        int i = 0;
        if (wsaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        FrameLayout frameLayout = this.e;
        if (z) {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    @Override
    public final boolean c(s7 s7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e(s7 s7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, wsa wsaVar, ny5 ny5Var) {
        FrameLayout frameLayout2;
        if (wsaVar == null || wsaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(ny5Var.G instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = wsaVar;
        ny5Var.p = new ay0(wsaVar, (byte) 1);
        wsaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) ny5Var.G);
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        mm0 mm0Var = this.b;
        return mm0Var.a(mm0Var.e);
    }

    @Override
    public final zl0 getButtonsGlassColorProvider() {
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
    public final zl0 getMenuGlassColorProvider() {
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
    public final hvb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return pl.M(8.0f);
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final wsa getOpenMenuOverlay() {
        if (this.r) {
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
    public final boolean j(s7 s7Var) {
        return true;
    }

    @Override
    public final hm0 k(wsa wsaVar) {
        hm0 c = this.a.d.c(wsaVar, null, false);
        c.q(this.b);
        xq8.r(c, pl.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i35 i35Var = this.a.e;
        if (i35Var != null) {
            i35Var.k(f);
        }
    }
}
