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
public final class xwc {
    public final ViewGroup a;
    public final View b;
    public final j22 c;
    public final jxc d;
    public final ov1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final uwc h;
    public final jxc i;
    public final rzc j = new rzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public rl1 p;
    public final vwc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final twc x;

    public xwc(ViewGroup viewGroup, View view, jxc jxcVar, ov1 ov1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final xwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xwc xwcVar = this.b;
                switch (b) {
                    case 0:
                        jxc jxcVar2 = xwcVar.d;
                        float f = xwcVar.l;
                        ViewGroup viewGroup2 = xwcVar.a;
                        vwc vwcVar = xwcVar.q;
                        AnimatorSet animatorSet2 = xwcVar.m;
                        jxc jxcVar3 = xwcVar.i;
                        RectF rectF = xwcVar.o;
                        RectF rectF2 = xwcVar.n;
                        if (!xwcVar.v && !xwcVar.u) {
                            xwcVar.e();
                            xwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 M6 = xwcVar.e.M6(xwcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                rl1 rl1Var = xwcVar.p;
                                if (rl1Var != M6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    xwcVar.p = M6;
                                } else {
                                    M6 = rl1Var;
                                }
                                huc hucVar = M6.J0.m;
                                if (xwcVar.t && vwcVar.n && hucVar != null && hucVar.n && hucVar.getWidth() > 0 && !xwcVar.p.isLayoutRequested()) {
                                    rectF.set(xwcVar.c(hucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        xwcVar.u = true;
                                        xwcVar.p.J0.i(true);
                                        jxcVar3.c(jxcVar2);
                                        jxcVar3.setAlpha(f);
                                        jxcVar2.setAlpha(0.0f);
                                        xwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - xwcVar.w <= 700 && !xwcVar.s && viewGroup2.isAttachedToWindow()) {
                                xwcVar.h.postOnAnimation(xwcVar.x);
                                return;
                            }
                            xwcVar.u = true;
                            jxcVar3.setAlpha(0.0f);
                            vwcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        xwcVar.d();
                        return;
                    default:
                        xwcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = j22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = jxcVar;
        this.l = jxcVar.getAlpha();
        this.e = ov1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = b0d.a(jxcVar, viewGroup);
        this.n = a;
        e();
        uwc uwcVar = new uwc(this, viewGroup.getContext());
        this.h = uwcVar;
        uwcVar.setClipChildren(false);
        uwcVar.setClipToPadding(false);
        uwcVar.setClickable(true);
        jxc jxcVar2 = new jxc(60, viewGroup.getContext(), true);
        this.i = jxcVar2;
        jxcVar2.setContinuousRotation(540.0f);
        jxcVar2.c(jxcVar);
        jxcVar2.setAlpha(0.0f);
        uwcVar.addView(jxcVar2, vxe.e(60, 60, 51));
        vwc vwcVar = new vwc(this, viewGroup.getContext(), new Runnable(this) {
            public final xwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xwc xwcVar = this.b;
                switch (b) {
                    case 0:
                        jxc jxcVar22 = xwcVar.d;
                        float f = xwcVar.l;
                        ViewGroup viewGroup2 = xwcVar.a;
                        vwc vwcVar2 = xwcVar.q;
                        AnimatorSet animatorSet2 = xwcVar.m;
                        jxc jxcVar3 = xwcVar.i;
                        RectF rectF = xwcVar.o;
                        RectF rectF2 = xwcVar.n;
                        if (!xwcVar.v && !xwcVar.u) {
                            xwcVar.e();
                            xwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 M6 = xwcVar.e.M6(xwcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                rl1 rl1Var = xwcVar.p;
                                if (rl1Var != M6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    xwcVar.p = M6;
                                } else {
                                    M6 = rl1Var;
                                }
                                huc hucVar = M6.J0.m;
                                if (xwcVar.t && vwcVar2.n && hucVar != null && hucVar.n && hucVar.getWidth() > 0 && !xwcVar.p.isLayoutRequested()) {
                                    rectF.set(xwcVar.c(hucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        xwcVar.u = true;
                                        xwcVar.p.J0.i(true);
                                        jxcVar3.c(jxcVar22);
                                        jxcVar3.setAlpha(f);
                                        jxcVar22.setAlpha(0.0f);
                                        xwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - xwcVar.w <= 700 && !xwcVar.s && viewGroup2.isAttachedToWindow()) {
                                xwcVar.h.postOnAnimation(xwcVar.x);
                                return;
                            }
                            xwcVar.u = true;
                            jxcVar3.setAlpha(0.0f);
                            vwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        xwcVar.d();
                        return;
                    default:
                        xwcVar.t = true;
                        return;
                }
            }
        });
        this.q = vwcVar;
        vwcVar.setAlpha(0.001f);
        vwcVar.setPaused(false);
        uwcVar.addView(vwcVar, vxe.e(60, 60, 51));
        viewGroup.addView(uwcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        jxcVar2.l(new Runnable(this) {
            public final xwc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xwc xwcVar = this.b;
                switch (b) {
                    case 0:
                        jxc jxcVar22 = xwcVar.d;
                        float f = xwcVar.l;
                        ViewGroup viewGroup2 = xwcVar.a;
                        vwc vwcVar2 = xwcVar.q;
                        AnimatorSet animatorSet2 = xwcVar.m;
                        jxc jxcVar3 = xwcVar.i;
                        RectF rectF = xwcVar.o;
                        RectF rectF2 = xwcVar.n;
                        if (!xwcVar.v && !xwcVar.u) {
                            xwcVar.e();
                            xwcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 M6 = xwcVar.e.M6(xwcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                rl1 rl1Var = xwcVar.p;
                                if (rl1Var != M6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    xwcVar.p = M6;
                                } else {
                                    M6 = rl1Var;
                                }
                                huc hucVar = M6.J0.m;
                                if (xwcVar.t && vwcVar2.n && hucVar != null && hucVar.n && hucVar.getWidth() > 0 && !xwcVar.p.isLayoutRequested()) {
                                    rectF.set(xwcVar.c(hucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        xwcVar.u = true;
                                        xwcVar.p.J0.i(true);
                                        jxcVar3.c(jxcVar22);
                                        jxcVar3.setAlpha(f);
                                        jxcVar22.setAlpha(0.0f);
                                        xwcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - xwcVar.w <= 700 && !xwcVar.s && viewGroup2.isAttachedToWindow()) {
                                xwcVar.h.postOnAnimation(xwcVar.x);
                                return;
                            }
                            xwcVar.u = true;
                            jxcVar3.setAlpha(0.0f);
                            vwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        xwcVar.d();
                        return;
                    default:
                        xwcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new a2c(this, (byte) 16));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new wwc(this, j22Var, jxcVar));
        uwcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        twc twcVar = this.x;
        uwc uwcVar = this.h;
        uwcVar.removeCallbacks(twcVar);
        jxc jxcVar = this.i;
        jxcVar.l(null);
        rl1 rl1Var = this.p;
        if (rl1Var != null) {
            rl1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                    iuc iucVar = this.p.J0;
                    iucVar.l();
                    uua uuaVar = new uua(new vm4(0.0f));
                    iucVar.b0 = uuaVar;
                    vua vuaVar = new vua(0.0f);
                    vuaVar.a(0.65f);
                    vuaVar.b(200.0f);
                    uuaVar.m = vuaVar;
                    iucVar.b0.f(0.001f);
                    iucVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    iucVar.b0.b(new cuc(iucVar, (byte) 1));
                    iucVar.b0.h();
                }
            }
        }
        vwc vwcVar = this.q;
        vwcVar.setPaused(true);
        uwcVar.removeView(vwcVar);
        jxcVar.setPaused(true);
        uwcVar.removeView(jxcVar);
        uwcVar.setClickable(false);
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
                        viewGroup.removeView(uwcVar);
                        uwcVar.setTranslationX(iArr[0] - iArr2[0]);
                        uwcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(uwcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new olc(this, viewGroup, (byte) 23), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        uwc uwcVar = this.h;
        float f4 = M / 2.0f;
        jxc jxcVar = this.i;
        jxcVar.setTranslationX((f - uwcVar.getLeft()) - f4);
        jxcVar.setTranslationY((f2 - uwcVar.getTop()) - f4);
        float f5 = f3 / M;
        jxcVar.setScaleX(f5);
        jxcVar.setScaleY(f5);
        float translationX = jxcVar.getTranslationX();
        vwc vwcVar = this.q;
        vwcVar.setTranslationX(translationX);
        vwcVar.setTranslationY(jxcVar.getTranslationY());
        vwcVar.setScaleX(f5);
        vwcVar.setScaleY(f5);
    }

    public final RectF c(huc hucVar) {
        j22 j22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (j22Var == null) {
            return b0d.a(hucVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) hucVar.getRootView();
        RectF a = b0d.a(hucVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        vwc vwcVar = this.q;
        if (vwcVar == null) {
            return;
        }
        jxc jxcVar = this.i;
        float flightYaw = jxcVar.getFlightYaw();
        float flightPitch = jxcVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = psb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        vwcVar.r = flightYaw;
        vwcVar.s = flightPitch;
        vwcVar.w = true;
        vwcVar.x = true;
    }

    public final void e() {
        jxc jxcVar = this.d;
        if (jxcVar.isAttachedToWindow()) {
            View rootView = jxcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                j22 j22Var = this.c;
                RectF rectF = this.n;
                if (j22Var == null) {
                    b0d.f(jxcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(b0d.a(jxcVar, viewGroup));
                rectF.offset(0.0f, -j22Var.E1);
            }
        }
    }
}
