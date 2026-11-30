package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class w05 implements u47 {
    public final eg0 a;
    public final ol0 b;
    public final trb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public mpa h;
    public boolean n;
    public boolean r;

    public w05(eg0 eg0Var, ol0 ol0Var, trb trbVar, int i) {
        this.a = eg0Var;
        this.b = ol0Var;
        this.c = trbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(mpa mpaVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (mpaVar != null) {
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
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final boolean e(FrameLayout frameLayout, View view, boolean z, mpa mpaVar, jw5 jw5Var) {
        FrameLayout frameLayout2;
        if (mpaVar == null || mpaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(jw5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = mpaVar;
        jw5Var.p = new cx0(mpaVar, (byte) 1);
        mpaVar.e(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) jw5Var.F);
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        ol0 ol0Var = this.b;
        return ol0Var.a(ol0Var.e);
    }

    @Override
    public final bl0 getButtonsGlassColorProvider() {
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
    public final bl0 getMenuGlassColorProvider() {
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
    public final trb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return hl.M(8.0f);
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final mpa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final jl0 i(mpa mpaVar) {
        jl0 c = this.a.d.c(mpaVar, null, false);
        c.q(this.b);
        tn8.r(c, hl.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h15 h15Var = this.a.e;
        if (h15Var != null) {
            h15Var.k(f);
        }
    }
}
