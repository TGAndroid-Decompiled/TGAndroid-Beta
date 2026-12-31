package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class wx implements th0, jz0 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final l O;
    public final ep a = new ep((int[]) null);
    public e b;
    public final vx c;
    public View d;
    public xy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public hb8 w;
    public float x;
    public float y;

    public wx(l lVar, e eVar) {
        this.O = lVar;
        this.b = eVar;
        eVar.getResourceProvider();
        vx vxVar = new vx(this, eVar.getContext());
        this.c = vxVar;
        new d16(vxVar, true, new af2(this, (byte) 3));
    }

    public final void A() {
        float f;
        View view = this.d;
        if (view == null) {
            return;
        }
        float x = x();
        float f2 = 1.0f - this.x;
        if (this.n) {
            f = 0.0f;
        } else {
            f = this.y;
        }
        view.setTranslationY(Math.max(f2, f) * x);
        this.c.invalidate();
    }

    @Override
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.N1.A0.b(this);
        } else {
            m(true, new b1(this, (byte) 27));
        }
        u();
        r();
    }

    @Override
    public final void b(boolean z) {
        this.N = z;
        l lVar = this.O;
        lVar.y0[0].setLastVisible(z);
        lVar.y0[1].setLastVisible(false);
    }

    @Override
    public final cz0 c() {
        int v0;
        int v02;
        float progress;
        cz0 cz0Var = new cz0();
        l lVar = this.O;
        cz0Var.E = lVar.l0.getTitle();
        cz0Var.J = lVar;
        k kVar = lVar.y0[0];
        Bitmap bitmap = null;
        if (kVar != null && oia.q0) {
            v0 = kVar.getActionBarColor();
        } else {
            v0 = ave.v0(null, ave.yl, false);
        }
        cz0Var.q = v0;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && oia.q0) {
            v02 = kVar2.getBackgroundColor();
        } else {
            v02 = ave.v0(null, ave.yl, false);
        }
        cz0Var.r = v02;
        cz0Var.n = true;
        if (!this.J) {
            progress = 0.0f;
        } else {
            progress = lVar.y0[0].getProgress();
        }
        cz0Var.I = progress;
        k kVar3 = lVar.y0[0];
        cz0Var.c = kVar3;
        if (kVar3 != null && kVar3.getWebView() != null) {
            bitmap = lVar.y0[0].getWebView().getFavicon();
        }
        cz0Var.F = bitmap;
        k kVar4 = cz0Var.c;
        if (kVar4 != null) {
            cz0Var.g = kVar4.getWidth();
            cz0Var.h = cz0Var.c.getHeight();
        }
        cz0Var.i = y();
        cz0Var.D = ave.I.o();
        return cz0Var;
    }

    @Override
    public final kz0 mo24d() {
        return this.c;
    }

    @Override
    public final void dismiss() {
        a(true);
    }

    @Override
    public final int e(int i) {
        float min;
        if (this.n) {
            min = 0.0f;
        } else {
            min = Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        }
        int v = v();
        gv gvVar = this.O.l0;
        if (gvVar != null) {
            v = en2.f(gvVar.e0, v, gvVar.y);
        }
        return en2.f(min, i, v);
    }

    @Override
    public final boolean f() {
        float min;
        int f;
        float f2 = 0.0f;
        if (this.n) {
            min = 0.0f;
        } else {
            min = (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        }
        if (this.J && min > 0.25f) {
            if (!oia.q0) {
                f = ave.v0(null, ave.yl, false);
            } else {
                l lVar = this.O;
                if (lVar.y0[0].getVisibility() == 0) {
                    f2 = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
                }
                f = en2.f(1.0f - f2, lVar.y0[0].getActionBarColor(), lVar.y0[1].getActionBarColor());
            }
            if (pm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean h() {
        if (this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i() {
        return this.f;
    }

    @Override
    public final defpackage.j41 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx.j():j41");
    }

    @Override
    public final boolean k(xy0 xy0Var) {
        this.e = xy0Var;
        if (xy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new tx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, b1 b1Var) {
        float f;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.y;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new tx(this, (byte) 2));
        this.I.addListener(new ux(this, z, b1Var, (byte) 0));
        this.I.setInterpolator(t43.h);
        this.I.setDuration(250L);
        this.I.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (hb8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new tx(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 14));
        this.H.setInterpolator(t43.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override
    public final void p() {
        l lVar = this.O;
        if (lVar.s0) {
            pm.x1(this.c);
            return;
        }
        gv gvVar = lVar.l0;
        if (gvVar.a0) {
            gvVar.h(false);
        } else if (gvVar.d0) {
            gvVar.k(false);
        } else {
            if (lVar.G()) {
                k kVar = lVar.y0[0];
                if (kVar.s) {
                    if (kVar.e() && kVar.getWebView() != null) {
                        kVar.getWebView().goBack();
                        return;
                    }
                    return;
                }
            }
            if (lVar.h0.size() > 1) {
                lVar.D();
            } else {
                a(false);
            }
        }
    }

    public final void q(e eVar) {
        wu1 wu1Var;
        xr1 xr1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof wu1) && (xr1Var = (wu1Var = (wu1) eVar).e0) != null) {
            xr1Var.W();
            wu1Var.e0.Q0();
        }
        xy0 xy0Var = this.e;
        if (xy0Var != null) {
            if (!xy0Var.e) {
                xy0Var.e = true;
                try {
                    xy0Var.show();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else {
            vx vxVar = this.c;
            pm.F2(vxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(vxVar);
            }
        }
        l lVar = this.O;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.J) {
            if (kVar.getWebView() != null) {
                kVar.getWebView().onResume();
            }
            kVar.J = false;
        }
        k kVar2 = lVar.y0[1];
        if (kVar2 != null && kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onResume();
            }
            kVar2.J = false;
        }
        l.g1.add(lVar);
    }

    public final void r() {
        if (this.s != h()) {
            this.s = h();
            if (this.b.getParentLayout() instanceof ActionBarLayout) {
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b.getParentLayout();
                b bVar = actionBarLayout.s;
                if (bVar != null) {
                    bVar.invalidate();
                }
                b bVar2 = actionBarLayout.x;
                if (bVar2 != null) {
                    bVar2.invalidate();
                    return;
                }
                return;
            }
            vx vxVar = this.c;
            if (vxVar.getParent() instanceof View) {
                ((View) vxVar.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void release() {
        this.r = true;
        l lVar = this.O;
        k[] kVarArr = lVar.y0;
        k kVar = kVarArr[0];
        if (kVar != null && kVar.h) {
            nx nxVar = kVar.e;
            nxVar.setSwipeOffsetY((-nxVar.f) + nxVar.e);
            kVarArr = lVar.y0;
            kVarArr[0].h = false;
        }
        k kVar2 = kVarArr[0];
        if (kVar2 != null && !kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onPause();
            }
            kVar2.J = true;
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && !kVar3.J) {
            if (kVar3.getWebView() != null) {
                kVar3.getWebView().onPause();
            }
            kVar3.J = true;
        }
        xy0 xy0Var = this.e;
        if (xy0Var != null) {
            xy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            pm.F2(this.c);
        }
        hb8 hb8Var = this.w;
        if (hb8Var != null) {
            hb8Var.run();
            this.w = null;
        }
        l.g1.remove(lVar);
    }

    @Override
    public final boolean s() {
        vx vxVar;
        if (!this.h && !this.r && this.x > 0.5f && (vxVar = this.c) != null && vxVar.isAttachedToWindow()) {
            if (pm.Y1(Utilities.l(vxVar.e0.c), vxVar.l0.y() - pm.M(20.0f), 0) < vxVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        View view;
        xy0 xy0Var = this.e;
        vx vxVar = this.c;
        if (xy0Var != null) {
            view = xy0Var.b;
        } else {
            view = vxVar;
        }
        pm.r3(view, f());
        xy0 xy0Var2 = this.e;
        boolean z = false;
        if (xy0Var2 != null) {
            int e = xy0Var2.a.e(ave.v0(null, ave.U6, false));
            xy0Var2.d.setColor(e);
            xy0Var2.c.invalidate();
            pm.t3(xy0Var2, e, true, null);
            if (pm.B(e) >= 0.721f) {
                z = true;
            }
            pm.n3(xy0Var2, z);
            LaunchActivity.N1.H(true, true, true);
            return;
        }
        LaunchActivity.N1.H(true, true, true);
        if (pm.B(e(ave.v0(null, ave.U6, false))) >= 0.721f) {
            z = true;
        }
        pm.o3(vxVar, z);
    }

    public final int v() {
        float translationX;
        if (!oia.q0) {
            return ave.v0(null, ave.Bl, false);
        }
        l lVar = this.O;
        if (lVar.y0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        }
        return en2.f(1.0f - translationX, lVar.y0[0].getBackgroundColor(), lVar.y0[1].getBackgroundColor());
    }

    @Override
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int height;
        int M = pm.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = pm.q.y;
        } else {
            height = view.getHeight();
        }
        return dd8.e(20.0f, y(), M + height);
    }

    public final int y() {
        float f;
        l lVar = this.O;
        int i = 0;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.getVisibility() == 0) {
            f = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        } else {
            f = 0.0f;
        }
        float f2 = 1.0f - f;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && kVar2.getVisibility() == 0) {
            i = (int) (lVar.y0[0].getAlpha() * lVar.y0[0].getListTop() * f);
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && kVar3.getVisibility() == 0) {
            return i + ((int) (lVar.y0[1].getAlpha() * lVar.y0[1].getListTop() * f2));
        }
        return i;
    }

    public final void z() {
        l lVar = this.O;
        lVar.y0[0].setLastVisible(this.N);
        lVar.y0[1].setLastVisible(false);
    }

    @Override
    public final View d() {
        return this.c;
    }

    @Override
    public final void g(int i) {
    }
}
