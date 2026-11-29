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
public final class vxc {
    public final o22 a;
    public final ViewGroup b;
    public final View c;
    public final evc d;
    public final ytc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final txc h;
    public final evc i;
    public final lxc j = new lxc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public m5c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final sxc u;

    public vxc(ViewGroup viewGroup, View view, evc evcVar, ytc ytcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, o22 o22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final vxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                m5c m5cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                vxc vxcVar = this.b;
                switch (b) {
                    case 0:
                        evc evcVar2 = vxcVar.d;
                        ViewGroup viewGroup2 = vxcVar.b;
                        AnimatorSet animatorSet2 = vxcVar.m;
                        evc evcVar3 = vxcVar.i;
                        RectF rectF = vxcVar.o;
                        RectF rectF2 = vxcVar.n;
                        if (!vxcVar.s && !vxcVar.r) {
                            vxcVar.e();
                            vxcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ytc ytcVar2 = vxcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = vxcVar.f;
                            scc sccVar = ytcVar2.u0[0];
                            m5c m5cVar2 = null;
                            if (sccVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < sccVar.getChildCount()) {
                                        View childAt = sccVar.getChildAt(i);
                                        if ((childAt instanceof m5c) && (wallettransaction2 = (m5cVar = (m5c) childAt).S) != null && k5c.j(wallettransaction2, wallettransaction3)) {
                                            m5cVar2 = m5cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (m5cVar2 != null && m5cVar2.getWidth() > 0) {
                                m5c m5cVar3 = vxcVar.p;
                                if (m5cVar3 != m5cVar2) {
                                    if (m5cVar3 != null) {
                                        m5cVar3.f(false);
                                    }
                                    vxcVar.p = m5cVar2;
                                    m5cVar2.f(true);
                                }
                                evc pendingDiamond = vxcVar.p.getPendingDiamond();
                                if (vxcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !vxcVar.p.isLayoutRequested()) {
                                    rectF.set(vxcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        vxcVar.r = true;
                                        evcVar3.c(evcVar2);
                                        evcVar3.setAlpha(1.0f);
                                        evcVar2.setAlpha(0.0f);
                                        vxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - vxcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                vxcVar.h.postOnAnimation(vxcVar.u);
                                return;
                            }
                            vxcVar.r = true;
                            evcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        vxcVar.q = true;
                        return;
                }
            }
        };
        this.a = o22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = evcVar;
        this.l = evcVar.getAlpha();
        this.e = ytcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(evcVar, viewGroup);
        this.n = a;
        txc txcVar = new txc(this, viewGroup.getContext());
        this.h = txcVar;
        txcVar.setClipChildren(false);
        txcVar.setClipToPadding(false);
        txcVar.setClickable(true);
        evc evcVar2 = new evc(60, viewGroup.getContext(), true);
        this.i = evcVar2;
        evcVar2.setContinuousRotation(540.0f);
        evcVar2.c(evcVar);
        evcVar2.setAlpha(0.0f);
        txcVar.addView(evcVar2, dve.e(60, 60, 51));
        viewGroup.addView(txcVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        evcVar2.l(new Runnable(this) {
            public final vxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                m5c m5cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                vxc vxcVar = this.b;
                switch (b) {
                    case 0:
                        evc evcVar22 = vxcVar.d;
                        ViewGroup viewGroup2 = vxcVar.b;
                        AnimatorSet animatorSet2 = vxcVar.m;
                        evc evcVar3 = vxcVar.i;
                        RectF rectF = vxcVar.o;
                        RectF rectF2 = vxcVar.n;
                        if (!vxcVar.s && !vxcVar.r) {
                            vxcVar.e();
                            vxcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ytc ytcVar2 = vxcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = vxcVar.f;
                            scc sccVar = ytcVar2.u0[0];
                            m5c m5cVar2 = null;
                            if (sccVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < sccVar.getChildCount()) {
                                        View childAt = sccVar.getChildAt(i);
                                        if ((childAt instanceof m5c) && (wallettransaction2 = (m5cVar = (m5c) childAt).S) != null && k5c.j(wallettransaction2, wallettransaction3)) {
                                            m5cVar2 = m5cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (m5cVar2 != null && m5cVar2.getWidth() > 0) {
                                m5c m5cVar3 = vxcVar.p;
                                if (m5cVar3 != m5cVar2) {
                                    if (m5cVar3 != null) {
                                        m5cVar3.f(false);
                                    }
                                    vxcVar.p = m5cVar2;
                                    m5cVar2.f(true);
                                }
                                evc pendingDiamond = vxcVar.p.getPendingDiamond();
                                if (vxcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !vxcVar.p.isLayoutRequested()) {
                                    rectF.set(vxcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        vxcVar.r = true;
                                        evcVar3.c(evcVar22);
                                        evcVar3.setAlpha(1.0f);
                                        evcVar22.setAlpha(0.0f);
                                        vxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - vxcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                vxcVar.h.postOnAnimation(vxcVar.u);
                                return;
                            }
                            vxcVar.r = true;
                            evcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        vxcVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new w1c(this, (byte) 21));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new uxc(this, o22Var, evcVar));
        ytcVar.S0();
        ytcVar.b1(false);
        wa waVar = ytcVar.a;
        if (waVar != null) {
            waVar.E0();
            ytcVar.a.f3.g1(0, 0);
            scc sccVar = ytcVar.u0[0];
            if (sccVar != null) {
                ncc nccVar = sccVar.g3;
                sccVar.E0();
                nccVar.O(false);
                for (int i = 0; i < nccVar.E.size(); i++) {
                    ebc G = nccVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = k5c.b;
                            if ((wallettransaction2 instanceof j5c ? ((j5c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.w0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                sccVar.f3.g1(i, 0);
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
        sxc sxcVar = this.u;
        txc txcVar = this.h;
        txcVar.removeCallbacks(sxcVar);
        evc evcVar = this.i;
        evcVar.l(null);
        m5c m5cVar = this.p;
        if (m5cVar != null && (wallettransaction = m5cVar.S) != null && k5c.j(wallettransaction, this.f)) {
            evc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(evcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - hm.L(150.0f))) * 2.0f) / 0.6f) / hm.p;
                m5c m5cVar2 = this.p;
                m5cVar2.d();
                qsa qsaVar = new qsa(new bm4(0.0f));
                m5cVar2.I = qsaVar;
                rsa rsaVar = new rsa(0.0f);
                rsaVar.a(0.65f);
                rsaVar.b(200.0f);
                qsaVar.m = rsaVar;
                m5cVar2.I.f(0.001f);
                m5cVar2.I.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                m5cVar2.I.b(new h20(m5cVar2, (byte) 19));
                m5cVar2.I.h();
            }
        }
        evcVar.setPaused(true);
        txcVar.removeView(evcVar);
        txcVar.setClickable(false);
        this.d.setAlpha(this.l);
        o22 o22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (o22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            o22Var.t1(1.0f);
            if (this.j.d()) {
                ytc ytcVar = this.e;
                if (ytcVar.getParentLayout() != null) {
                    ViewGroup view = ytcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(txcVar);
                        txcVar.setTranslationX(iArr[0] - iArr2[0]);
                        txcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(txcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        hm.d3(new xmc(this, viewGroup, (byte) 27), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float L = hm.L(60.0f);
        txc txcVar = this.h;
        float f4 = L / 2.0f;
        evc evcVar = this.i;
        evcVar.setTranslationX((f - txcVar.getLeft()) - f4);
        evcVar.setTranslationY((f2 - txcVar.getTop()) - f4);
        float f5 = f3 / L;
        evcVar.setScaleX(f5);
        evcVar.setScaleY(f5);
    }

    public final RectF d(evc evcVar) {
        o22 o22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (o22Var == null) {
            return a(evcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) evcVar.getRootView();
        RectF a = a(evcVar, viewGroup2);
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
        o22 o22Var = this.a;
        evc evcVar = this.d;
        if (o22Var == null) {
            f(evcVar, this.c, viewGroup, rectF);
        } else if (evcVar.isAttachedToWindow() && evcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(evcVar, viewGroup));
            rectF.offset(0.0f, o22Var.i4 - o22Var.s2);
        }
    }
}
