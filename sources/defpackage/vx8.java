package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class vx8 extends FrameLayout implements kp7 {
    public final ur0 a;
    public final wlc b;
    public final o8b c;
    public final ux8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final aj8 w;

    public vx8(Context context, o8b o8bVar, final zia ziaVar) {
        super(context);
        this.s = new Rect();
        this.c = o8bVar;
        Objects.requireNonNull(o8bVar);
        this.w = new aj8(o8bVar, (byte) 18);
        final aja ajaVar = (aja) this;
        ur0 ur0Var = new ur0(ajaVar, context, ziaVar, (byte) 2);
        this.a = ur0Var;
        ur0Var.setAllowDisallowInterceptTouch(true);
        ux8 ux8Var = new ux8(ajaVar);
        this.d = ux8Var;
        ux8Var.a = o8bVar.a();
        ur0Var.setAdapter(ux8Var);
        ur0Var.setTranslationY(hm.L(42.0f));
        wlc l = ur0Var.l(10, true);
        this.b = l;
        l.h(brb.xi, brb.G6, brb.vi, brb.yi, brb.s8);
        l.r = 12;
        l.setPreTabClick(new lfc() {
            @Override
            public final Object i(Integer num, Object obj) {
                z8b storiesController;
                byte b = r3;
                final zia ziaVar2 = ziaVar;
                aja ajaVar2 = ajaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ajaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            jk.P(ziaVar2.a, ziaVar2.b, ziaVar2.c, new eha(ziaVar2, (byte) 2));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ajaVar2.f) {
                            final int intValue = num.intValue();
                            zla zlaVar = ziaVar2.d;
                            e eVar = zlaVar.y1;
                            storiesController = zlaVar.getStoriesController();
                            if (storiesController.h(zlaVar.m1)) {
                                bw5 I = bw5.I(eVar, view);
                                I.X(new cw8(ziaVar2));
                                I.b(2131231768, nd6.M0(2131744423, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                zlaVar.g(new dr8(I, (byte) 16), eVar, zlaVar.m1, intValue);
                                I.b(2131232122, nd6.M0(2131744418, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                I.b(2131232798, nd6.M0(2131744415, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                I.b(2131232114, nd6.M0(2131744421, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                I.a0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        l.setOnTabLongClick(new lfc() {
            @Override
            public final Object i(Integer num, Object obj) {
                z8b storiesController;
                byte b = r3;
                final zia ziaVar2 = ziaVar;
                aja ajaVar2 = ajaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ajaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            jk.P(ziaVar2.a, ziaVar2.b, ziaVar2.c, new eha(ziaVar2, (byte) 2));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ajaVar2.f) {
                            final int intValue = num.intValue();
                            zla zlaVar = ziaVar2.d;
                            e eVar = zlaVar.y1;
                            storiesController = zlaVar.getStoriesController();
                            if (storiesController.h(zlaVar.m1)) {
                                bw5 I = bw5.I(eVar, view);
                                I.X(new cw8(ziaVar2));
                                I.b(2131231768, nd6.M0(2131744423, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                zlaVar.g(new dr8(I, (byte) 16), eVar, zlaVar.m1, intValue);
                                I.b(2131232122, nd6.M0(2131744418, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                I.b(2131232798, nd6.M0(2131744415, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                I.b(2131232114, nd6.M0(2131744421, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b2) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                return;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                return;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                return;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                I.a0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(l, dve.e(-1, 42, 48));
        c(!o8bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        wlc wlcVar = this.b;
        if (wlcVar != null) {
            i = wlcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        o8b o8bVar = this.c;
        boolean a = o8bVar.a();
        ux8 ux8Var = this.d;
        ux8Var.a = a;
        this.a.m(true);
        c(!o8bVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (ux8Var.i(i2) != -1) {
                hm.d3(new tx8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (wlcVar != null && i > 0 && o8bVar.b(i) == null) {
            wlcVar.e(0, 0);
        }
    }

    public abstract void b();

    public final void c(boolean z, boolean z2, boolean z3) {
        if (this.r == z && !z3) {
            return;
        }
        this.r = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.n = f;
            b();
            return;
        }
        float f2 = this.n;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.h = ofFloat;
        ofFloat.setDuration(480L);
        this.h.setInterpolator(r53.h);
        this.h.addUpdateListener(new fx7(this, (byte) 22));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
            a();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.r && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.n;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o8b o8bVar = this.c;
        op7.f(o8bVar.a).b(this, op7.k3);
        if (this.r != o8bVar.h.isEmpty() && this.d.a == o8bVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.c.a).n(this, op7.k3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            hm.d3(new tx8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            wlc wlcVar = this.b;
            wlcVar.setReordering(z);
            boolean z2 = this.f;
            aja ajaVar = (aja) this;
            zla zlaVar = ajaVar.x;
            TextView textView = zlaVar.t0;
            textView.setVisibility(0);
            ViewPropertyAnimator animate = textView.animate();
            float f3 = 1.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z2) {
                f3 = 0.4f;
            }
            scaleX.scaleY(f3).withEndAction(new z58((byte) 14, ajaVar, z2)).start();
            zlaVar.G1(true);
            zlaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.n3(false);
                    hm.c3(new fw8(profileActivity, (byte) 1));
                }
            }
            if (!z) {
                hm.r(this.w);
                o8b o8bVar = this.c;
                o8bVar.e();
                o8bVar.f(false);
                int currentPosition = wlcVar.getCurrentPosition();
                ux8 ux8Var = this.d;
                int f4 = ux8Var.f(currentPosition);
                this.a.m(true);
                int i = ux8Var.i(f4);
                wlcVar.f(0.0f, i, i);
            }
        }
    }
}
