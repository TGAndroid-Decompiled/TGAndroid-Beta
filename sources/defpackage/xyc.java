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
public final class xyc {
    public final s12 a;
    public final ViewGroup b;
    public final View c;
    public final ewc d;
    public final zuc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final vyc h;
    public final ewc i;
    public final myc j = new myc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public j6c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final tyc u;

    public xyc(ViewGroup viewGroup, View view, ewc ewcVar, zuc zucVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final xyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                j6c j6cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xyc xycVar = this.b;
                switch (b) {
                    case 0:
                        ewc ewcVar2 = xycVar.d;
                        ViewGroup viewGroup2 = xycVar.b;
                        AnimatorSet animatorSet2 = xycVar.m;
                        ewc ewcVar3 = xycVar.i;
                        RectF rectF = xycVar.o;
                        RectF rectF2 = xycVar.n;
                        if (!xycVar.s && !xycVar.r) {
                            xycVar.e();
                            xycVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            zuc zucVar2 = xycVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xycVar.f;
                            odc odcVar = zucVar2.z0[0];
                            j6c j6cVar2 = null;
                            if (odcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < odcVar.getChildCount()) {
                                        View childAt = odcVar.getChildAt(i);
                                        if ((childAt instanceof j6c) && (wallettransaction2 = (j6cVar = (j6c) childAt).W) != null && h6c.j(wallettransaction2, wallettransaction3)) {
                                            j6cVar2 = j6cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (j6cVar2 != null && j6cVar2.getWidth() > 0) {
                                j6c j6cVar3 = xycVar.p;
                                if (j6cVar3 != j6cVar2) {
                                    if (j6cVar3 != null) {
                                        j6cVar3.f(false);
                                    }
                                    xycVar.p = j6cVar2;
                                    j6cVar2.f(true);
                                }
                                ewc pendingDiamond = xycVar.p.getPendingDiamond();
                                if (xycVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xycVar.p.isLayoutRequested()) {
                                    rectF.set(xycVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xycVar.r = true;
                                        ewcVar3.c(ewcVar2);
                                        ewcVar3.setAlpha(1.0f);
                                        ewcVar2.setAlpha(0.0f);
                                        xycVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xycVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xycVar.h.postOnAnimation(xycVar.u);
                                return;
                            }
                            xycVar.r = true;
                            ewcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xycVar.q = true;
                        return;
                }
            }
        };
        this.a = s12Var;
        this.b = viewGroup;
        this.c = view;
        this.d = ewcVar;
        this.l = ewcVar.getAlpha();
        this.e = zucVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(ewcVar, viewGroup);
        this.n = a;
        vyc vycVar = new vyc(this, viewGroup.getContext());
        this.h = vycVar;
        vycVar.setClipChildren(false);
        vycVar.setClipToPadding(false);
        vycVar.setClickable(true);
        ewc ewcVar2 = new ewc(60, viewGroup.getContext(), true);
        this.i = ewcVar2;
        ewcVar2.setContinuousRotation(540.0f);
        ewcVar2.c(ewcVar);
        ewcVar2.setAlpha(0.0f);
        vycVar.addView(ewcVar2, rwe.e(60, 60, 51));
        viewGroup.addView(vycVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        ewcVar2.l(new Runnable(this) {
            public final xyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                j6c j6cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                xyc xycVar = this.b;
                switch (b) {
                    case 0:
                        ewc ewcVar22 = xycVar.d;
                        ViewGroup viewGroup2 = xycVar.b;
                        AnimatorSet animatorSet2 = xycVar.m;
                        ewc ewcVar3 = xycVar.i;
                        RectF rectF = xycVar.o;
                        RectF rectF2 = xycVar.n;
                        if (!xycVar.s && !xycVar.r) {
                            xycVar.e();
                            xycVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            zuc zucVar2 = xycVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = xycVar.f;
                            odc odcVar = zucVar2.z0[0];
                            j6c j6cVar2 = null;
                            if (odcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < odcVar.getChildCount()) {
                                        View childAt = odcVar.getChildAt(i);
                                        if ((childAt instanceof j6c) && (wallettransaction2 = (j6cVar = (j6c) childAt).W) != null && h6c.j(wallettransaction2, wallettransaction3)) {
                                            j6cVar2 = j6cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (j6cVar2 != null && j6cVar2.getWidth() > 0) {
                                j6c j6cVar3 = xycVar.p;
                                if (j6cVar3 != j6cVar2) {
                                    if (j6cVar3 != null) {
                                        j6cVar3.f(false);
                                    }
                                    xycVar.p = j6cVar2;
                                    j6cVar2.f(true);
                                }
                                ewc pendingDiamond = xycVar.p.getPendingDiamond();
                                if (xycVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !xycVar.p.isLayoutRequested()) {
                                    rectF.set(xycVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        xycVar.r = true;
                                        ewcVar3.c(ewcVar22);
                                        ewcVar3.setAlpha(1.0f);
                                        ewcVar22.setAlpha(0.0f);
                                        xycVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - xycVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                xycVar.h.postOnAnimation(xycVar.u);
                                return;
                            }
                            xycVar.r = true;
                            ewcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        xycVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new o3c(this, (byte) 19));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new wyc(this, s12Var, ewcVar));
        zucVar.V0();
        zucVar.e1(false);
        wa waVar = zucVar.a;
        if (waVar != null) {
            waVar.F0();
            zucVar.a.f3.g1(0, 0);
            odc odcVar = zucVar.z0[0];
            if (odcVar != null) {
                jdc jdcVar = odcVar.g3;
                odcVar.F0();
                jdcVar.O(false);
                for (int i = 0; i < jdcVar.E.size(); i++) {
                    acc G = jdcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = h6c.b;
                            if ((wallettransaction2 instanceof g6c ? ((g6c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                odcVar.f3.g1(i, 0);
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
        tyc tycVar = this.u;
        vyc vycVar = this.h;
        vycVar.removeCallbacks(tycVar);
        ewc ewcVar = this.i;
        ewcVar.l(null);
        j6c j6cVar = this.p;
        if (j6cVar != null && (wallettransaction = j6cVar.W) != null && h6c.j(wallettransaction, this.f)) {
            ewc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(ewcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - hl.M(150.0f))) * 2.0f) / 0.6f) / hl.p;
                j6c j6cVar2 = this.p;
                j6cVar2.d();
                pta ptaVar = new pta(new yl4(0.0f));
                j6cVar2.M = ptaVar;
                qta qtaVar = new qta(0.0f);
                qtaVar.a(0.65f);
                qtaVar.b(200.0f);
                ptaVar.m = qtaVar;
                j6cVar2.M.f(0.001f);
                j6cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                j6cVar2.M.b(new h10(j6cVar2, (byte) 19));
                j6cVar2.M.h();
            }
        }
        ewcVar.setPaused(true);
        vycVar.removeView(ewcVar);
        vycVar.setClickable(false);
        this.d.setAlpha(this.l);
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            s12Var.t1(1.0f);
            if (this.j.d()) {
                zuc zucVar = this.e;
                if (zucVar.getParentLayout() != null) {
                    ViewGroup view = zucVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(vycVar);
                        vycVar.setTranslationX(iArr[0] - iArr2[0]);
                        vycVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(vycVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        hl.e3(new uyc(this, viewGroup, (byte) 0), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = hl.M(60.0f);
        vyc vycVar = this.h;
        float f4 = M / 2.0f;
        ewc ewcVar = this.i;
        ewcVar.setTranslationX((f - vycVar.getLeft()) - f4);
        ewcVar.setTranslationY((f2 - vycVar.getTop()) - f4);
        float f5 = f3 / M;
        ewcVar.setScaleX(f5);
        ewcVar.setScaleY(f5);
    }

    public final RectF d(ewc ewcVar) {
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            return a(ewcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) ewcVar.getRootView();
        RectF a = a(ewcVar, viewGroup2);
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
        s12 s12Var = this.a;
        ewc ewcVar = this.d;
        if (s12Var == null) {
            f(ewcVar, this.c, viewGroup, rectF);
        } else if (ewcVar.isAttachedToWindow() && ewcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(ewcVar, viewGroup));
            rectF.offset(0.0f, s12Var.i4 - s12Var.s2);
        }
    }
}
