package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yt8 implements kf7 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public fj2 N;
    public final Activity a;
    public final View b;
    public final ol1 c;
    public final e4b d;
    public final jo0 e;
    public final gb5 f;
    public final zn0 h;
    public final it1 n;
    public final z6c r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public yt8(Activity activity, View view, ol1 ol1Var, e4b e4bVar, jo0 jo0Var, gb5 gb5Var, zn0 zn0Var, it1 it1Var, z6c z6cVar) {
        this.a = activity;
        this.b = view;
        this.c = ol1Var;
        this.d = e4bVar;
        this.e = jo0Var;
        this.f = gb5Var;
        this.h = zn0Var;
        this.n = it1Var;
        this.r = z6cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 1, z6cVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z;
        if (e4bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.D(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.H(rectF);
        if (this.x) {
            rectF.bottom += cn.M(6.0f);
            return true;
        }
        rectF.top -= cn.M(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(d7c.d0(d7c.q1(0.12f, d7c.u0(d7c.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(cn.M(220.0f));
        frameLayout.setOnClickListener(new xt8(this, runnable, (byte) 0));
        this.s.a(frameLayout, eff.o(-1, i));
        this.J = cn.M(i) + this.J;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.i();
    }

    @Override
    public final zn0 getButtonsGlassColorProvider() {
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
        return this.H;
    }

    @Override
    public final zn0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.O();
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.K;
    }

    @Override
    public final z6c getMenuResourcesProvider() {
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
    public final e4b getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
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
    public final float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return this.x;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final ho0 m(e4b e4bVar) {
        ho0 c = this.e.c(e4bVar, null, false);
        c.q(this.h);
        k09.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void o() {
        boolean z;
        e4b e4bVar = this.d;
        if (e4bVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        ol1 ol1Var = this.c;
        ol1Var.H(rectF);
        View O = ol1Var.O();
        int[] iArr = new int[2];
        O.getLocationInWindow(iArr);
        Rect rect = new Rect();
        O.getWindowVisibleDisplayFrame(rect);
        float M = cn.M(24.0f) + this.J;
        int i = this.K;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.I;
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
            i4 = (int) bxb.z(M, f3, f2 - cn.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        e4bVar.setOnClosed(new wt8(this, (byte) 1));
        e4bVar.h(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.f;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
        fj2 fj2Var = this.N;
        if (fj2Var != null) {
            ((x9d) fj2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            e4b e4bVar = this.d;
            if (!e4bVar.L && this.w) {
                this.y = false;
                e4bVar.post(new wt8(this, (byte) 0));
            }
        }
    }
}
