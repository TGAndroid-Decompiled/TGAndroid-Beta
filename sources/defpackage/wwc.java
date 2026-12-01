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
public final class wwc {
    public final ViewGroup a;
    public final View b;
    public final j22 c;
    public final ixc d;
    public final ov1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final twc h;
    public final ixc i;
    public final pzc j = new pzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public rl1 p;
    public final uwc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final swc x;

    public wwc(ViewGroup viewGroup, View view, ixc ixcVar, ov1 ov1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final wwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wwc wwcVar = this.b;
                switch (b) {
                    case 0:
                        ixc ixcVar2 = wwcVar.d;
                        float f = wwcVar.l;
                        ViewGroup viewGroup2 = wwcVar.a;
                        uwc uwcVar = wwcVar.q;
                        AnimatorSet animatorSet2 = wwcVar.m;
                        ixc ixcVar3 = wwcVar.i;
                        RectF rectF = wwcVar.o;
                        RectF rectF2 = wwcVar.n;
                        if (!wwcVar.v && !wwcVar.u) {
                            wwcVar.e();
                            wwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = wwcVar.e.L6(wwcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = wwcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    wwcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                fuc fucVar = L6.J0.m;
                                if (wwcVar.t && uwcVar.n && fucVar != null && fucVar.n && fucVar.getWidth() > 0 && !wwcVar.p.isLayoutRequested()) {
                                    rectF.set(wwcVar.c(fucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wwcVar.u = true;
                                        wwcVar.p.J0.i(true);
                                        ixcVar3.c(ixcVar2);
                                        ixcVar3.setAlpha(f);
                                        ixcVar2.setAlpha(0.0f);
                                        wwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wwcVar.w <= 700 && !wwcVar.s && viewGroup2.isAttachedToWindow()) {
                                wwcVar.h.postOnAnimation(wwcVar.x);
                                return;
                            }
                            wwcVar.u = true;
                            ixcVar3.setAlpha(0.0f);
                            uwcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wwcVar.d();
                        return;
                    default:
                        wwcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = j22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = ixcVar;
        this.l = ixcVar.getAlpha();
        this.e = ov1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a0d.a(ixcVar, viewGroup);
        this.n = a;
        e();
        twc twcVar = new twc(this, viewGroup.getContext());
        this.h = twcVar;
        twcVar.setClipChildren(false);
        twcVar.setClipToPadding(false);
        twcVar.setClickable(true);
        ixc ixcVar2 = new ixc(60, viewGroup.getContext(), true);
        this.i = ixcVar2;
        ixcVar2.setContinuousRotation(540.0f);
        ixcVar2.c(ixcVar);
        ixcVar2.setAlpha(0.0f);
        twcVar.addView(ixcVar2, uxe.e(60, 60, 51));
        uwc uwcVar = new uwc(this, viewGroup.getContext(), new Runnable(this) {
            public final wwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wwc wwcVar = this.b;
                switch (b) {
                    case 0:
                        ixc ixcVar22 = wwcVar.d;
                        float f = wwcVar.l;
                        ViewGroup viewGroup2 = wwcVar.a;
                        uwc uwcVar2 = wwcVar.q;
                        AnimatorSet animatorSet2 = wwcVar.m;
                        ixc ixcVar3 = wwcVar.i;
                        RectF rectF = wwcVar.o;
                        RectF rectF2 = wwcVar.n;
                        if (!wwcVar.v && !wwcVar.u) {
                            wwcVar.e();
                            wwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = wwcVar.e.L6(wwcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = wwcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    wwcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                fuc fucVar = L6.J0.m;
                                if (wwcVar.t && uwcVar2.n && fucVar != null && fucVar.n && fucVar.getWidth() > 0 && !wwcVar.p.isLayoutRequested()) {
                                    rectF.set(wwcVar.c(fucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wwcVar.u = true;
                                        wwcVar.p.J0.i(true);
                                        ixcVar3.c(ixcVar22);
                                        ixcVar3.setAlpha(f);
                                        ixcVar22.setAlpha(0.0f);
                                        wwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wwcVar.w <= 700 && !wwcVar.s && viewGroup2.isAttachedToWindow()) {
                                wwcVar.h.postOnAnimation(wwcVar.x);
                                return;
                            }
                            wwcVar.u = true;
                            ixcVar3.setAlpha(0.0f);
                            uwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wwcVar.d();
                        return;
                    default:
                        wwcVar.t = true;
                        return;
                }
            }
        });
        this.q = uwcVar;
        uwcVar.setAlpha(0.001f);
        uwcVar.setPaused(false);
        twcVar.addView(uwcVar, uxe.e(60, 60, 51));
        viewGroup.addView(twcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        ixcVar2.l(new Runnable(this) {
            public final wwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wwc wwcVar = this.b;
                switch (b) {
                    case 0:
                        ixc ixcVar22 = wwcVar.d;
                        float f = wwcVar.l;
                        ViewGroup viewGroup2 = wwcVar.a;
                        uwc uwcVar2 = wwcVar.q;
                        AnimatorSet animatorSet2 = wwcVar.m;
                        ixc ixcVar3 = wwcVar.i;
                        RectF rectF = wwcVar.o;
                        RectF rectF2 = wwcVar.n;
                        if (!wwcVar.v && !wwcVar.u) {
                            wwcVar.e();
                            wwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = wwcVar.e.L6(wwcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = wwcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    wwcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                fuc fucVar = L6.J0.m;
                                if (wwcVar.t && uwcVar2.n && fucVar != null && fucVar.n && fucVar.getWidth() > 0 && !wwcVar.p.isLayoutRequested()) {
                                    rectF.set(wwcVar.c(fucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        wwcVar.u = true;
                                        wwcVar.p.J0.i(true);
                                        ixcVar3.c(ixcVar22);
                                        ixcVar3.setAlpha(f);
                                        ixcVar22.setAlpha(0.0f);
                                        wwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - wwcVar.w <= 700 && !wwcVar.s && viewGroup2.isAttachedToWindow()) {
                                wwcVar.h.postOnAnimation(wwcVar.x);
                                return;
                            }
                            wwcVar.u = true;
                            ixcVar3.setAlpha(0.0f);
                            uwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        wwcVar.d();
                        return;
                    default:
                        wwcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new y1c(this, (byte) 16));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new vwc(this, j22Var, ixcVar));
        twcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        swc swcVar = this.x;
        twc twcVar = this.h;
        twcVar.removeCallbacks(swcVar);
        ixc ixcVar = this.i;
        ixcVar.l(null);
        rl1 rl1Var = this.p;
        if (rl1Var != null) {
            rl1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                    guc gucVar = this.p.J0;
                    gucVar.l();
                    tua tuaVar = new tua(new wm4(0.0f));
                    gucVar.b0 = tuaVar;
                    uua uuaVar = new uua(0.0f);
                    uuaVar.a(0.65f);
                    uuaVar.b(200.0f);
                    tuaVar.m = uuaVar;
                    gucVar.b0.f(0.001f);
                    gucVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    gucVar.b0.b(new auc(gucVar, (byte) 1));
                    gucVar.b0.h();
                }
            }
        }
        uwc uwcVar = this.q;
        uwcVar.setPaused(true);
        twcVar.removeView(uwcVar);
        ixcVar.setPaused(true);
        twcVar.removeView(ixcVar);
        twcVar.setClickable(false);
        this.d.setAlpha(this.l);
        j22 j22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (j22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            j22Var.V0(1.0f);
            if (z && this.j.d()) {
                ov1 ov1Var = this.e;
                if (ov1Var.getParentLayout() != null) {
                    ViewGroup view = ov1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(twcVar);
                        twcVar.setTranslationX(iArr[0] - iArr2[0]);
                        twcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(twcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new roc(this, viewGroup, (byte) 22), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        twc twcVar = this.h;
        float f4 = M / 2.0f;
        ixc ixcVar = this.i;
        ixcVar.setTranslationX((f - twcVar.getLeft()) - f4);
        ixcVar.setTranslationY((f2 - twcVar.getTop()) - f4);
        float f5 = f3 / M;
        ixcVar.setScaleX(f5);
        ixcVar.setScaleY(f5);
        float translationX = ixcVar.getTranslationX();
        uwc uwcVar = this.q;
        uwcVar.setTranslationX(translationX);
        uwcVar.setTranslationY(ixcVar.getTranslationY());
        uwcVar.setScaleX(f5);
        uwcVar.setScaleY(f5);
    }

    public final RectF c(fuc fucVar) {
        j22 j22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (j22Var == null) {
            return a0d.a(fucVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) fucVar.getRootView();
        RectF a = a0d.a(fucVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        uwc uwcVar = this.q;
        if (uwcVar == null) {
            return;
        }
        ixc ixcVar = this.i;
        float flightYaw = ixcVar.getFlightYaw();
        float flightPitch = ixcVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = nsb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        uwcVar.r = flightYaw;
        uwcVar.s = flightPitch;
        uwcVar.w = true;
        uwcVar.x = true;
    }

    public final void e() {
        ixc ixcVar = this.d;
        if (ixcVar.isAttachedToWindow()) {
            View rootView = ixcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                j22 j22Var = this.c;
                RectF rectF = this.n;
                if (j22Var == null) {
                    a0d.f(ixcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(a0d.a(ixcVar, viewGroup));
                rectF.offset(0.0f, -j22Var.E1);
            }
        }
    }
}
