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
public abstract class vy8 extends FrameLayout implements hq7 {
    public final uq0 a;
    public final tmc b;
    public final o9b c;
    public final uy8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final hk8 w;

    public vy8(Context context, o9b o9bVar, final yja yjaVar) {
        super(context);
        this.s = new Rect();
        this.c = o9bVar;
        Objects.requireNonNull(o9bVar);
        this.w = new hk8(o9bVar, (byte) 17);
        final zja zjaVar = (zja) this;
        uq0 uq0Var = new uq0(zjaVar, context, yjaVar, (byte) 2);
        this.a = uq0Var;
        uq0Var.setAllowDisallowInterceptTouch(true);
        uy8 uy8Var = new uy8(zjaVar);
        this.d = uy8Var;
        uy8Var.a = o9bVar.a();
        uq0Var.setAdapter(uy8Var);
        uq0Var.setTranslationY(hl.M(42.0f));
        tmc l = uq0Var.l(10, true);
        this.b = l;
        l.h(xrb.xi, xrb.G6, xrb.vi, xrb.yi, xrb.s8);
        l.r = 12;
        l.setPreTabClick(new hgc() {
            @Override
            public final Object g(Integer num, Object obj) {
                z9b storiesController;
                byte b = r3;
                final yja yjaVar2 = yjaVar;
                zja zjaVar2 = zjaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (zjaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            jj.P(yjaVar2.a, yjaVar2.b, yjaVar2.c, new pi9(yjaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !zjaVar2.f) {
                            final int intValue = num.intValue();
                            yma ymaVar = yjaVar2.d;
                            e eVar = ymaVar.y1;
                            storiesController = ymaVar.getStoriesController();
                            if (storiesController.h(ymaVar.m1)) {
                                jw5 K = jw5.K(eVar, view);
                                K.Z(new cx8(yjaVar2));
                                K.b(2131231770, xd6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                ymaVar.g(new es8(K, (byte) 16), eVar, ymaVar.m1, intValue);
                                K.b(2131232124, xd6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, xd6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, xd6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        l.setOnTabLongClick(new hgc() {
            @Override
            public final Object g(Integer num, Object obj) {
                z9b storiesController;
                byte b = r3;
                final yja yjaVar2 = yjaVar;
                zja zjaVar2 = zjaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (zjaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            jj.P(yjaVar2.a, yjaVar2.b, yjaVar2.c, new pi9(yjaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !zjaVar2.f) {
                            final int intValue = num.intValue();
                            yma ymaVar = yjaVar2.d;
                            e eVar = ymaVar.y1;
                            storiesController = ymaVar.getStoriesController();
                            if (storiesController.h(ymaVar.m1)) {
                                jw5 K = jw5.K(eVar, view);
                                K.Z(new cx8(yjaVar2));
                                K.b(2131231770, xd6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                ymaVar.g(new es8(K, (byte) 16), eVar, ymaVar.m1, intValue);
                                K.b(2131232124, xd6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, xd6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, xd6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b2) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                return;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                return;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                return;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(l, rwe.e(-1, 42, 48));
        c(!o9bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        tmc tmcVar = this.b;
        if (tmcVar != null) {
            i = tmcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        o9b o9bVar = this.c;
        boolean a = o9bVar.a();
        uy8 uy8Var = this.d;
        uy8Var.a = a;
        this.a.m(true);
        c(!o9bVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (uy8Var.i(i2) != -1) {
                hl.e3(new sy8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (tmcVar != null && i > 0 && o9bVar.b(i) == null) {
            tmcVar.e(0, 0);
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
        this.h.setInterpolator(v43.h);
        this.h.addUpdateListener(new p18(this, (byte) 20));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        o9b o9bVar = this.c;
        lq7.f(o9bVar.a).b(this, lq7.k3);
        if (this.r != o9bVar.h.isEmpty() && this.d.a == o9bVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.c.a).n(this, lq7.k3);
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
            hl.e3(new sy8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            tmc tmcVar = this.b;
            tmcVar.setReordering(z);
            boolean z2 = this.f;
            zja zjaVar = (zja) this;
            yma ymaVar = zjaVar.x;
            TextView textView = ymaVar.t0;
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
            scaleX.scaleY(f3).withEndAction(new x68((byte) 14, zjaVar, z2)).start();
            ymaVar.G1(true);
            ymaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    hl.d3(new ty8(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                hl.r(this.w);
                o9b o9bVar = this.c;
                o9bVar.e();
                o9bVar.f(false);
                int currentPosition = tmcVar.getCurrentPosition();
                uy8 uy8Var = this.d;
                int f4 = uy8Var.f(currentPosition);
                this.a.m(true);
                int i = uy8Var.i(f4);
                tmcVar.f(0.0f, i, i);
            }
        }
    }
}
