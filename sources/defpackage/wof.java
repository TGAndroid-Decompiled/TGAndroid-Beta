package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class wof {
    public final ViewGroup a;
    public final View b;
    public final v22 c;
    public final hpf d;
    public final yv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final tof h;
    public final hpf i;
    public final prf j = new prf();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public wh2 p;
    public final uof q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final sof x;

    public wof(ViewGroup viewGroup, View view, hpf hpfVar, yv1 yv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, v22 v22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final wof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wof wofVar = this.b;
                switch (b) {
                    case 0:
                        hpf hpfVar2 = wofVar.d;
                        float f = wofVar.l;
                        ViewGroup viewGroup2 = wofVar.a;
                        uof uofVar = wofVar.q;
                        AnimatorSet animatorSet2 = wofVar.m;
                        hpf hpfVar3 = wofVar.i;
                        RectF rectF = wofVar.o;
                        RectF rectF2 = wofVar.n;
                        if (!wofVar.v && !wofVar.u) {
                            wofVar.e();
                            wofVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wh2 W6 = wofVar.e.W6(wofVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                wh2 wh2Var = wofVar.p;
                                if (wh2Var != W6) {
                                    if (wh2Var != null) {
                                        wh2Var.H0.q(false);
                                    }
                                    wofVar.p = W6;
                                } else {
                                    W6 = wh2Var;
                                }
                                fmf fmfVar = W6.H0.m;
                                if (wofVar.t && uofVar.n && fmfVar != null && fmfVar.n && fmfVar.getWidth() > 0 && !wofVar.p.isLayoutRequested()) {
                                    rectF.set(wofVar.c(fmfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wofVar.u = true;
                                        wofVar.p.H0.q(true);
                                        hpfVar3.c(hpfVar2);
                                        hpfVar3.setAlpha(f);
                                        hpfVar2.setAlpha(0.0f);
                                        wofVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wofVar.w <= 700 && !wofVar.s && viewGroup2.isAttachedToWindow()) {
                                wofVar.h.postOnAnimation(wofVar.x);
                                return;
                            }
                            wofVar.u = true;
                            hpfVar3.setAlpha(0.0f);
                            uofVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wofVar.d();
                        return;
                    default:
                        wofVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = v22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = hpfVar;
        this.l = hpfVar.getAlpha();
        this.e = yv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = asf.a(hpfVar, viewGroup);
        this.n = a;
        e();
        tof tofVar = new tof(this, viewGroup.getContext());
        this.h = tofVar;
        tofVar.setClipChildren(false);
        tofVar.setClipToPadding(false);
        tofVar.setClickable(true);
        hpf hpfVar2 = new hpf(60, viewGroup.getContext(), true);
        this.i = hpfVar2;
        hpfVar2.setContinuousRotation(540.0f);
        hpfVar2.c(hpfVar);
        hpfVar2.setAlpha(0.0f);
        tofVar.addView(hpfVar2, nqh.e(60, 60, 51));
        uof uofVar = new uof(this, viewGroup.getContext(), new Runnable(this) {
            public final wof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wof wofVar = this.b;
                switch (b) {
                    case 0:
                        hpf hpfVar22 = wofVar.d;
                        float f = wofVar.l;
                        ViewGroup viewGroup2 = wofVar.a;
                        uof uofVar2 = wofVar.q;
                        AnimatorSet animatorSet2 = wofVar.m;
                        hpf hpfVar3 = wofVar.i;
                        RectF rectF = wofVar.o;
                        RectF rectF2 = wofVar.n;
                        if (!wofVar.v && !wofVar.u) {
                            wofVar.e();
                            wofVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wh2 W6 = wofVar.e.W6(wofVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                wh2 wh2Var = wofVar.p;
                                if (wh2Var != W6) {
                                    if (wh2Var != null) {
                                        wh2Var.H0.q(false);
                                    }
                                    wofVar.p = W6;
                                } else {
                                    W6 = wh2Var;
                                }
                                fmf fmfVar = W6.H0.m;
                                if (wofVar.t && uofVar2.n && fmfVar != null && fmfVar.n && fmfVar.getWidth() > 0 && !wofVar.p.isLayoutRequested()) {
                                    rectF.set(wofVar.c(fmfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wofVar.u = true;
                                        wofVar.p.H0.q(true);
                                        hpfVar3.c(hpfVar22);
                                        hpfVar3.setAlpha(f);
                                        hpfVar22.setAlpha(0.0f);
                                        wofVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wofVar.w <= 700 && !wofVar.s && viewGroup2.isAttachedToWindow()) {
                                wofVar.h.postOnAnimation(wofVar.x);
                                return;
                            }
                            wofVar.u = true;
                            hpfVar3.setAlpha(0.0f);
                            uofVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wofVar.d();
                        return;
                    default:
                        wofVar.t = true;
                        return;
                }
            }
        });
        this.q = uofVar;
        uofVar.setAlpha(0.001f);
        uofVar.setPaused(false);
        tofVar.addView(uofVar, nqh.e(60, 60, 51));
        viewGroup.addView(tofVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        hpfVar2.l(new Runnable(this) {
            public final wof b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wof wofVar = this.b;
                switch (b) {
                    case 0:
                        hpf hpfVar22 = wofVar.d;
                        float f = wofVar.l;
                        ViewGroup viewGroup2 = wofVar.a;
                        uof uofVar2 = wofVar.q;
                        AnimatorSet animatorSet2 = wofVar.m;
                        hpf hpfVar3 = wofVar.i;
                        RectF rectF = wofVar.o;
                        RectF rectF2 = wofVar.n;
                        if (!wofVar.v && !wofVar.u) {
                            wofVar.e();
                            wofVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wh2 W6 = wofVar.e.W6(wofVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                wh2 wh2Var = wofVar.p;
                                if (wh2Var != W6) {
                                    if (wh2Var != null) {
                                        wh2Var.H0.q(false);
                                    }
                                    wofVar.p = W6;
                                } else {
                                    W6 = wh2Var;
                                }
                                fmf fmfVar = W6.H0.m;
                                if (wofVar.t && uofVar2.n && fmfVar != null && fmfVar.n && fmfVar.getWidth() > 0 && !wofVar.p.isLayoutRequested()) {
                                    rectF.set(wofVar.c(fmfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wofVar.u = true;
                                        wofVar.p.H0.q(true);
                                        hpfVar3.c(hpfVar22);
                                        hpfVar3.setAlpha(f);
                                        hpfVar22.setAlpha(0.0f);
                                        wofVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wofVar.w <= 700 && !wofVar.s && viewGroup2.isAttachedToWindow()) {
                                wofVar.h.postOnAnimation(wofVar.x);
                                return;
                            }
                            wofVar.u = true;
                            hpfVar3.setAlpha(0.0f);
                            uofVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wofVar.d();
                        return;
                    default:
                        wofVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ogb(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new vof(this, v22Var, hpfVar));
        tofVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        sof sofVar = this.x;
        tof tofVar = this.h;
        tofVar.removeCallbacks(sofVar);
        hpf hpfVar = this.i;
        hpfVar.l(null);
        wh2 wh2Var = this.p;
        if (wh2Var != null) {
            wh2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - nm.M(150.0f))) * 2.0f) / 0.6f) / nm.p;
                    gmf gmfVar = this.p.H0;
                    gmfVar.t();
                    xxa xxaVar = new xxa(new op4(0.0f));
                    gmfVar.b0 = xxaVar;
                    yxa yxaVar = new yxa(0.0f);
                    yxaVar.a(0.65f);
                    yxaVar.b(200.0f);
                    xxaVar.m = yxaVar;
                    gmfVar.b0.f(0.001f);
                    gmfVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    gmfVar.b0.b(new amf(gmfVar, (byte) 1));
                    gmfVar.b0.h();
                }
            }
        }
        uof uofVar = this.q;
        uofVar.setPaused(true);
        tofVar.removeView(uofVar);
        hpfVar.setPaused(true);
        tofVar.removeView(hpfVar);
        tofVar.setClickable(false);
        this.d.setAlpha(this.l);
        v22 v22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (v22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            v22Var.V0(1.0f);
            if (z && this.j.d()) {
                yv1 yv1Var = this.e;
                if (yv1Var.getParentLayout() != null) {
                    ViewGroup view = yv1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(tofVar);
                        tofVar.setTranslationX(iArr[0] - iArr2[0]);
                        tofVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(tofVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        nm.i3(new qkf(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = nm.M(60.0f);
        tof tofVar = this.h;
        float f4 = M / 2.0f;
        hpf hpfVar = this.i;
        hpfVar.setTranslationX((f - tofVar.getLeft()) - f4);
        hpfVar.setTranslationY((f2 - tofVar.getTop()) - f4);
        float f5 = f3 / M;
        hpfVar.setScaleX(f5);
        hpfVar.setScaleY(f5);
        float translationX = hpfVar.getTranslationX();
        uof uofVar = this.q;
        uofVar.setTranslationX(translationX);
        uofVar.setTranslationY(hpfVar.getTranslationY());
        uofVar.setScaleX(f5);
        uofVar.setScaleY(f5);
    }

    public final RectF c(fmf fmfVar) {
        v22 v22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (v22Var == null) {
            return asf.a(fmfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) fmfVar.getRootView();
        RectF a = asf.a(fmfVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        uof uofVar = this.q;
        if (uofVar == null) {
            return;
        }
        hpf hpfVar = this.i;
        float flightYaw = hpfVar.getFlightYaw();
        float flightPitch = hpfVar.getFlightPitch();
        if (this.p != null) {
            float j = du2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = emb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        uofVar.r = flightYaw;
        uofVar.s = flightPitch;
        uofVar.w = true;
        uofVar.x = true;
    }

    public final void e() {
        hpf hpfVar = this.d;
        if (hpfVar.isAttachedToWindow()) {
            View rootView = hpfVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                v22 v22Var = this.c;
                RectF rectF = this.n;
                if (v22Var == null) {
                    asf.f(hpfVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(asf.a(hpfVar, viewGroup));
                rectF.offset(0.0f, -v22Var.H1);
            }
        }
    }
}
