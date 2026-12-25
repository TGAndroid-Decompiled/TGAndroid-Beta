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
public final class xgd {
    public final y42 a;
    public final ViewGroup b;
    public final View c;
    public final ded d;
    public final ycd e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final vgd h;
    public final ded i;
    public final mgd j = new mgd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public amc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final ugd u;

    public xgd(ViewGroup viewGroup, View view, ded dedVar, ycd ycdVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, y42 y42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final xgd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                amc amcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xgd xgdVar = this.b;
                switch (b) {
                    case 0:
                        ded dedVar2 = xgdVar.d;
                        ViewGroup viewGroup2 = xgdVar.b;
                        AnimatorSet animatorSet2 = xgdVar.m;
                        ded dedVar3 = xgdVar.i;
                        RectF rectF = xgdVar.o;
                        RectF rectF2 = xgdVar.n;
                        if (!xgdVar.s && !xgdVar.r) {
                            xgdVar.e();
                            xgdVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ycd ycdVar2 = xgdVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xgdVar.f;
                            ptc ptcVar = ycdVar2.C0[0];
                            amc amcVar2 = null;
                            if (ptcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ptcVar.getChildCount()) {
                                        View childAt = ptcVar.getChildAt(i);
                                        if ((childAt instanceof amc) && (wallettransaction2 = (amcVar = (amc) childAt).c0) != null && ylc.j(wallettransaction2, wallettransaction3)) {
                                            amcVar2 = amcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (amcVar2 != null && amcVar2.getWidth() > 0) {
                                amc amcVar3 = xgdVar.p;
                                if (amcVar3 != amcVar2) {
                                    if (amcVar3 != null) {
                                        amcVar3.f(false);
                                    }
                                    xgdVar.p = amcVar2;
                                    amcVar2.f(true);
                                }
                                ded pendingDiamond = xgdVar.p.getPendingDiamond();
                                if (xgdVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xgdVar.p.isLayoutRequested()) {
                                    rectF.set(xgdVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xgdVar.r = true;
                                        dedVar3.c(dedVar2);
                                        dedVar3.setAlpha(1.0f);
                                        dedVar2.setAlpha(0.0f);
                                        xgdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xgdVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xgdVar.h.postOnAnimation(xgdVar.u);
                                return;
                            }
                            xgdVar.r = true;
                            dedVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xgdVar.q = true;
                        return;
                }
            }
        };
        this.a = y42Var;
        this.b = viewGroup;
        this.c = view;
        this.d = dedVar;
        this.l = dedVar.getAlpha();
        this.e = ycdVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(dedVar, viewGroup);
        this.n = a;
        vgd vgdVar = new vgd(this, viewGroup.getContext());
        this.h = vgdVar;
        vgdVar.setClipChildren(false);
        vgdVar.setClipToPadding(false);
        vgdVar.setClickable(true);
        ded dedVar2 = new ded(60, viewGroup.getContext(), true);
        this.i = dedVar2;
        dedVar2.setContinuousRotation(540.0f);
        dedVar2.c(dedVar);
        dedVar2.setAlpha(0.0f);
        vgdVar.addView(dedVar2, eff.e(60, 60, 51));
        viewGroup.addView(vgdVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        dedVar2.l(new Runnable(this) {
            public final xgd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                amc amcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xgd xgdVar = this.b;
                switch (b) {
                    case 0:
                        ded dedVar22 = xgdVar.d;
                        ViewGroup viewGroup2 = xgdVar.b;
                        AnimatorSet animatorSet2 = xgdVar.m;
                        ded dedVar3 = xgdVar.i;
                        RectF rectF = xgdVar.o;
                        RectF rectF2 = xgdVar.n;
                        if (!xgdVar.s && !xgdVar.r) {
                            xgdVar.e();
                            xgdVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ycd ycdVar2 = xgdVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xgdVar.f;
                            ptc ptcVar = ycdVar2.C0[0];
                            amc amcVar2 = null;
                            if (ptcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ptcVar.getChildCount()) {
                                        View childAt = ptcVar.getChildAt(i);
                                        if ((childAt instanceof amc) && (wallettransaction2 = (amcVar = (amc) childAt).c0) != null && ylc.j(wallettransaction2, wallettransaction3)) {
                                            amcVar2 = amcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (amcVar2 != null && amcVar2.getWidth() > 0) {
                                amc amcVar3 = xgdVar.p;
                                if (amcVar3 != amcVar2) {
                                    if (amcVar3 != null) {
                                        amcVar3.f(false);
                                    }
                                    xgdVar.p = amcVar2;
                                    amcVar2.f(true);
                                }
                                ded pendingDiamond = xgdVar.p.getPendingDiamond();
                                if (xgdVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xgdVar.p.isLayoutRequested()) {
                                    rectF.set(xgdVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xgdVar.r = true;
                                        dedVar3.c(dedVar22);
                                        dedVar3.setAlpha(1.0f);
                                        dedVar22.setAlpha(0.0f);
                                        xgdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xgdVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xgdVar.h.postOnAnimation(xgdVar.u);
                                return;
                            }
                            xgdVar.r = true;
                            dedVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xgdVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new oed(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new wgd(this, y42Var, dedVar));
        ycdVar.h1();
        ycdVar.q1(false);
        za zaVar = ycdVar.a;
        if (zaVar != null) {
            zaVar.I0();
            ycdVar.a.i3.g1(0, 0);
            ptc ptcVar = ycdVar.C0[0];
            if (ptcVar != null) {
                jtc jtcVar = ptcVar.j3;
                ptcVar.I0();
                jtcVar.O(false);
                for (int i = 0; i < jtcVar.H.size(); i++) {
                    yrc G = jtcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = ylc.b;
                            if ((wallettransaction2 instanceof xlc ? ((xlc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                ptcVar.i3.g1(i, 0);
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
        ugd ugdVar = this.u;
        vgd vgdVar = this.h;
        vgdVar.removeCallbacks(ugdVar);
        ded dedVar = this.i;
        dedVar.l(null);
        amc amcVar = this.p;
        if (amcVar != null && (wallettransaction = amcVar.c0) != null && ylc.j(wallettransaction, this.f)) {
            ded pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(dedVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cn.M(150.0f))) * 2.0f) / 0.6f) / cn.p;
                amc amcVar2 = this.p;
                amcVar2.d();
                h8b h8bVar = new h8b(new rt4(0.0f));
                amcVar2.P = h8bVar;
                i8b i8bVar = new i8b(0.0f);
                i8bVar.a(0.65f);
                i8bVar.b(200.0f);
                h8bVar.m = i8bVar;
                amcVar2.P.f(0.001f);
                amcVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                amcVar2.P.b(new a40(amcVar2, (byte) 18));
                amcVar2.P.h();
            }
        }
        dedVar.setPaused(true);
        vgdVar.removeView(dedVar);
        vgdVar.setClickable(false);
        this.d.setAlpha(this.l);
        y42 y42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (y42Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            y42Var.V0(1.0f);
            if (this.j.d()) {
                ycd ycdVar = this.e;
                if (ycdVar.getParentLayout() != null) {
                    ViewGroup view = ycdVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(vgdVar);
                        vgdVar.setTranslationX(iArr[0] - iArr2[0]);
                        vgdVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(vgdVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cn.h3(new l9d(this, viewGroup, (byte) 23), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = cn.M(60.0f);
        vgd vgdVar = this.h;
        float f4 = M / 2.0f;
        ded dedVar = this.i;
        dedVar.setTranslationX((f - vgdVar.getLeft()) - f4);
        dedVar.setTranslationY((f2 - vgdVar.getTop()) - f4);
        float f5 = f3 / M;
        dedVar.setScaleX(f5);
        dedVar.setScaleY(f5);
    }

    public final RectF d(ded dedVar) {
        y42 y42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (y42Var == null) {
            return a(dedVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) dedVar.getRootView();
        RectF a = a(dedVar, viewGroup2);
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
        y42 y42Var = this.a;
        ded dedVar = this.d;
        if (y42Var == null) {
            f(dedVar, this.c, viewGroup, rectF);
        } else if (dedVar.isAttachedToWindow() && dedVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(dedVar, viewGroup));
            rectF.offset(0.0f, -y42Var.H1);
        }
    }
}
