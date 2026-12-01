package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class xzc {
    public final j22 a;
    public final ViewGroup b;
    public final View c;
    public final fxc d;
    public final zvc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final vzc h;
    public final fxc i;
    public final mzc j = new mzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public l7c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final tzc u;

    public xzc(ViewGroup viewGroup, View view, fxc fxcVar, zvc zvcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final xzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                l7c l7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xzc xzcVar = this.b;
                switch (b) {
                    case 0:
                        fxc fxcVar2 = xzcVar.d;
                        ViewGroup viewGroup2 = xzcVar.b;
                        AnimatorSet animatorSet2 = xzcVar.m;
                        fxc fxcVar3 = xzcVar.i;
                        RectF rectF = xzcVar.o;
                        RectF rectF2 = xzcVar.n;
                        if (!xzcVar.s && !xzcVar.r) {
                            xzcVar.e();
                            xzcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            zvc zvcVar2 = xzcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xzcVar.f;
                            qec qecVar = zvcVar2.z0[0];
                            l7c l7cVar2 = null;
                            if (qecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qecVar.getChildCount()) {
                                        View childAt = qecVar.getChildAt(i);
                                        if ((childAt instanceof l7c) && (wallettransaction2 = (l7cVar = (l7c) childAt).W) != null && j7c.j(wallettransaction2, wallettransaction3)) {
                                            l7cVar2 = l7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (l7cVar2 != null && l7cVar2.getWidth() > 0) {
                                l7c l7cVar3 = xzcVar.p;
                                if (l7cVar3 != l7cVar2) {
                                    if (l7cVar3 != null) {
                                        l7cVar3.f(false);
                                    }
                                    xzcVar.p = l7cVar2;
                                    l7cVar2.f(true);
                                }
                                fxc pendingDiamond = xzcVar.p.getPendingDiamond();
                                if (xzcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xzcVar.p.isLayoutRequested()) {
                                    rectF.set(xzcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xzcVar.r = true;
                                        fxcVar3.c(fxcVar2);
                                        fxcVar3.setAlpha(1.0f);
                                        fxcVar2.setAlpha(0.0f);
                                        xzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xzcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xzcVar.h.postOnAnimation(xzcVar.u);
                                return;
                            }
                            xzcVar.r = true;
                            fxcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xzcVar.q = true;
                        return;
                }
            }
        };
        this.a = j22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = fxcVar;
        this.l = fxcVar.getAlpha();
        this.e = zvcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(fxcVar, viewGroup);
        this.n = a;
        vzc vzcVar = new vzc(this, viewGroup.getContext());
        this.h = vzcVar;
        vzcVar.setClipChildren(false);
        vzcVar.setClipToPadding(false);
        vzcVar.setClickable(true);
        fxc fxcVar2 = new fxc(60, viewGroup.getContext(), true);
        this.i = fxcVar2;
        fxcVar2.setContinuousRotation(540.0f);
        fxcVar2.c(fxcVar);
        fxcVar2.setAlpha(0.0f);
        vzcVar.addView(fxcVar2, rxe.e(60, 60, 51));
        viewGroup.addView(vzcVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        fxcVar2.l(new Runnable(this) {
            public final xzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                l7c l7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xzc xzcVar = this.b;
                switch (b) {
                    case 0:
                        fxc fxcVar22 = xzcVar.d;
                        ViewGroup viewGroup2 = xzcVar.b;
                        AnimatorSet animatorSet2 = xzcVar.m;
                        fxc fxcVar3 = xzcVar.i;
                        RectF rectF = xzcVar.o;
                        RectF rectF2 = xzcVar.n;
                        if (!xzcVar.s && !xzcVar.r) {
                            xzcVar.e();
                            xzcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            zvc zvcVar2 = xzcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xzcVar.f;
                            qec qecVar = zvcVar2.z0[0];
                            l7c l7cVar2 = null;
                            if (qecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qecVar.getChildCount()) {
                                        View childAt = qecVar.getChildAt(i);
                                        if ((childAt instanceof l7c) && (wallettransaction2 = (l7cVar = (l7c) childAt).W) != null && j7c.j(wallettransaction2, wallettransaction3)) {
                                            l7cVar2 = l7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (l7cVar2 != null && l7cVar2.getWidth() > 0) {
                                l7c l7cVar3 = xzcVar.p;
                                if (l7cVar3 != l7cVar2) {
                                    if (l7cVar3 != null) {
                                        l7cVar3.f(false);
                                    }
                                    xzcVar.p = l7cVar2;
                                    l7cVar2.f(true);
                                }
                                fxc pendingDiamond = xzcVar.p.getPendingDiamond();
                                if (xzcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xzcVar.p.isLayoutRequested()) {
                                    rectF.set(xzcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xzcVar.r = true;
                                        fxcVar3.c(fxcVar22);
                                        fxcVar3.setAlpha(1.0f);
                                        fxcVar22.setAlpha(0.0f);
                                        xzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xzcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xzcVar.h.postOnAnimation(xzcVar.u);
                                return;
                            }
                            xzcVar.r = true;
                            fxcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xzcVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new v1c(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new wzc(this, j22Var, fxcVar));
        zvcVar.V0();
        zvcVar.e1(false);
        va vaVar = zvcVar.a;
        if (vaVar != null) {
            vaVar.G0();
            zvcVar.a.f3.g1(0, 0);
            qec qecVar = zvcVar.z0[0];
            if (qecVar != null) {
                lec lecVar = qecVar.g3;
                qecVar.G0();
                lecVar.O(false);
                for (int i = 0; i < lecVar.E.size(); i++) {
                    cdc G = lecVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = j7c.b;
                            if ((wallettransaction2 instanceof i7c ? ((i7c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                qecVar.f3.g1(i, 0);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        this.h.post(this.u);
    }

    public static RectF a(View view, ViewGroup viewGroup) {
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
            rectF.offset(-view.getScrollX(), -view.getScrollY());
        }
        return rectF;
    }

    public static void f(View view, View view2, ViewGroup viewGroup, RectF rectF) {
        if (view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
            RectF rectF2 = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
            while (view != viewGroup) {
                view.getMatrix().mapRect(rectF2);
                if (view == view2) {
                    rectF2.offset(0.0f, -view2.getTranslationY());
                }
                rectF2.offset(view.getLeft(), view.getTop());
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    rectF2.offset(-view.getScrollX(), -view.getScrollY());
                } else {
                    return;
                }
            }
            rectF.set(rectF2);
        }
    }

    public final void b() {
        TL_wallet.walletTransaction wallettransaction;
        if (this.s) {
            return;
        }
        this.s = true;
        tzc tzcVar = this.u;
        vzc vzcVar = this.h;
        vzcVar.removeCallbacks(tzcVar);
        fxc fxcVar = this.i;
        fxcVar.l(null);
        l7c l7cVar = this.p;
        if (l7cVar != null && (wallettransaction = l7cVar.W) != null && j7c.j(wallettransaction, this.f)) {
            fxc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(fxcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                l7c l7cVar2 = this.p;
                l7cVar2.d();
                qua quaVar = new qua(new vm4(0.0f));
                l7cVar2.M = quaVar;
                rua ruaVar = new rua(0.0f);
                ruaVar.a(0.65f);
                ruaVar.b(200.0f);
                quaVar.m = ruaVar;
                l7cVar2.M.f(0.001f);
                l7cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                l7cVar2.M.b(new s10(l7cVar2, (byte) 18));
                l7cVar2.M.h();
            }
        }
        fxcVar.setPaused(true);
        vzcVar.removeView(fxcVar);
        vzcVar.setClickable(false);
        this.d.setAlpha(this.l);
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            j22Var.V0(1.0f);
            if (this.j.d()) {
                zvc zvcVar = this.e;
                if (zvcVar.getParentLayout() != null) {
                    ViewGroup view = zvcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(vzcVar);
                        vzcVar.setTranslationX(iArr[0] - iArr2[0]);
                        vzcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(vzcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new uzc(this, viewGroup, (byte) 0), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        vzc vzcVar = this.h;
        float f4 = M / 2.0f;
        fxc fxcVar = this.i;
        fxcVar.setTranslationX((f - vzcVar.getLeft()) - f4);
        fxcVar.setTranslationY((f2 - vzcVar.getTop()) - f4);
        float f5 = f3 / M;
        fxcVar.setScaleX(f5);
        fxcVar.setScaleY(f5);
    }

    public final RectF d(fxc fxcVar) {
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            return a(fxcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) fxcVar.getRootView();
        RectF a = a(fxcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void e() {
        RectF rectF = this.n;
        ViewGroup viewGroup = this.b;
        j22 j22Var = this.a;
        fxc fxcVar = this.d;
        if (j22Var == null) {
            f(fxcVar, this.c, viewGroup, rectF);
        } else if (fxcVar.isAttachedToWindow() && fxcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(fxcVar, viewGroup));
            rectF.offset(0.0f, -j22Var.E1);
        }
    }
}
