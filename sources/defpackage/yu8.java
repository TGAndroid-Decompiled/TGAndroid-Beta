package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yu8 implements zf7 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public hj2 N;
    public final Activity a;
    public final View b;
    public final ql1 c;
    public final e5b d;
    public final ko0 e;
    public final ib5 f;
    public final ao0 h;
    public final kt1 n;
    public final h8c r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public yu8(Activity activity, View view, ql1 ql1Var, e5b e5bVar, ko0 ko0Var, ib5 ib5Var, ao0 ao0Var, kt1 kt1Var, h8c h8cVar) {
        this.a = activity;
        this.b = view;
        this.c = ql1Var;
        this.d = e5bVar;
        this.e = ko0Var;
        this.f = ib5Var;
        this.h = ao0Var;
        this.n = kt1Var;
        this.r = h8cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 1, h8cVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        if (e5bVar != null) {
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
        frameLayout.setBackground(l8c.d0(l8c.q1(0.12f, l8c.u0(l8c.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(cn.M(220.0f));
        frameLayout.setOnClickListener(new xu8(this, runnable, (byte) 0));
        this.s.a(frameLayout, mgf.o(-1, i));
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
    public final ao0 getButtonsGlassColorProvider() {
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
    public final ao0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.O();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.K;
    }

    @Override
    public final h8c getMenuResourcesProvider() {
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
    public final e5b getOpenMenuOverlay() {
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
    public final boolean j() {
        return this.x;
    }

    @Override
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        io0 c = this.e.c(e5bVar, null, false);
        c.q(this.h);
        j19.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final void n() {
        boolean z;
        e5b e5bVar = this.d;
        if (e5bVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        ql1 ql1Var = this.c;
        ql1Var.H(rectF);
        View O = ql1Var.O();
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
            i4 = (int) xyb.z(M, f3, f2 - cn.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        e5bVar.setOnClosed(new wu8(this, (byte) 1));
        e5bVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = this.f;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
        hj2 hj2Var = this.N;
        if (hj2Var != null) {
            ((hbd) hj2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            e5b e5bVar = this.d;
            if (!e5bVar.L && this.w) {
                this.y = false;
                e5bVar.post(new wu8(this, (byte) 0));
            }
        }
    }
}
