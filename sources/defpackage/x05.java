package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x05 implements m47 {
    public final fh0 a;
    public final om0 b;
    public final wqb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public ooa h;
    public boolean n;
    public boolean r;

    public x05(fh0 fh0Var, om0 om0Var, wqb wqbVar, int i) {
        this.a = fh0Var;
        this.b = om0Var;
        this.c = wqbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (ooaVar != null) {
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
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, ooa ooaVar, bw5 bw5Var) {
        FrameLayout frameLayout2;
        if (ooaVar == null || ooaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(bw5Var.A instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = ooaVar;
        bw5Var.p = new by0(ooaVar, (byte) 1);
        ooaVar.e(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) bw5Var.A);
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        om0 om0Var = this.b;
        return om0Var.a(om0Var.e);
    }

    @Override
    public final bm0 getButtonsGlassColorProvider() {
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
    public final bm0 getMenuGlassColorProvider() {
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
    public final wqb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return hm.L(8.0f);
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final ooa getOpenMenuOverlay() {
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
    public final jm0 j(ooa ooaVar) {
        jm0 c = this.a.d.c(ooaVar, null, false);
        c.q(this.b);
        um8.r(c, hm.L(23.0f), 6.0f);
        return c;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = this.a.e;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }
}
