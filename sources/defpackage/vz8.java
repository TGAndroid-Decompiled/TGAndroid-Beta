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
public abstract class vz8 extends FrameLayout implements gr7 {
    public final fr0 a;
    public final tnc b;
    public final pab c;
    public final uz8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final xi8 w;

    public vz8(Context context, pab pabVar, final bla blaVar) {
        super(context);
        this.s = new Rect();
        this.c = pabVar;
        Objects.requireNonNull(pabVar);
        this.w = new xi8(pabVar, (byte) 21);
        final cla claVar = (cla) this;
        fr0 fr0Var = new fr0(claVar, context, blaVar, (byte) 2);
        this.a = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        uz8 uz8Var = new uz8(claVar);
        this.d = uz8Var;
        uz8Var.a = pabVar.a();
        fr0Var.setAdapter(uz8Var);
        fr0Var.setTranslationY(gl.M(42.0f));
        tnc k = fr0Var.k(10, true);
        this.b = k;
        k.h(zsb.xi, zsb.G6, zsb.vi, zsb.yi, zsb.s8);
        k.r = 12;
        k.setPreTabClick(new jhc() {
            @Override
            public final Object g(Integer num, Object obj) {
                abb storiesController;
                byte b = r3;
                final bla blaVar2 = blaVar;
                cla claVar2 = claVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (claVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(blaVar2.a, blaVar2.b, blaVar2.c, new zka(blaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !claVar2.f) {
                            final int intValue = num.intValue();
                            coa coaVar = blaVar2.d;
                            e eVar = coaVar.y1;
                            storiesController = coaVar.getStoriesController();
                            if (storiesController.h(coaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new cy8(blaVar2));
                                K.b(2131231770, ue6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                coaVar.g(new fc9(K, (byte) 11), eVar, coaVar.m1, intValue);
                                K.b(2131232124, ue6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, ue6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ue6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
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
        k.setOnTabLongClick(new jhc() {
            @Override
            public final Object g(Integer num, Object obj) {
                abb storiesController;
                byte b = r3;
                final bla blaVar2 = blaVar;
                cla claVar2 = claVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (claVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(blaVar2.a, blaVar2.b, blaVar2.c, new zka(blaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !claVar2.f) {
                            final int intValue = num.intValue();
                            coa coaVar = blaVar2.d;
                            e eVar = coaVar.y1;
                            storiesController = coaVar.getStoriesController();
                            if (storiesController.h(coaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new cy8(blaVar2));
                                K.b(2131231770, ue6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                coaVar.g(new fc9(K, (byte) 11), eVar, coaVar.m1, intValue);
                                K.b(2131232124, ue6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, ue6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ue6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        bla blaVar3 = blaVar2;
                                        switch (b2) {
                                            case 0:
                                                coa coaVar2 = blaVar3.d;
                                                coaVar2.U0(i, coaVar2.m1, coaVar2.y1);
                                                return;
                                            case 1:
                                                coa coaVar3 = blaVar3.d;
                                                coaVar3.W0(i, coaVar3.m1, coaVar3.y1);
                                                return;
                                            case 2:
                                                blaVar3.d.o1(i);
                                                return;
                                            default:
                                                coa coaVar4 = blaVar3.d;
                                                coaVar4.V0(i, coaVar4.m1, coaVar4.y1);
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
        addView(k, rxe.e(-1, 42, 48));
        c(!pabVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        tnc tncVar = this.b;
        if (tncVar != null) {
            i = tncVar.getCurrentTabId();
        } else {
            i = 0;
        }
        pab pabVar = this.c;
        boolean a = pabVar.a();
        uz8 uz8Var = this.d;
        uz8Var.a = a;
        this.a.l(true);
        c(!pabVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (uz8Var.i(i2) != -1) {
                gl.e3(new sz8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (tncVar != null && i > 0 && pabVar.b(i) == null) {
            tncVar.e(0, 0);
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
        this.h.setInterpolator(q53.h);
        this.h.addUpdateListener(new ss7(this, (byte) 24));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        pab pabVar = this.c;
        kr7.f(pabVar.a).b(this, kr7.k3);
        if (this.r != pabVar.h.isEmpty() && this.d.a == pabVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.c.a).n(this, kr7.k3);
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
            gl.e3(new sz8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            tnc tncVar = this.b;
            tncVar.setReordering(z);
            boolean z2 = this.f;
            cla claVar = (cla) this;
            coa coaVar = claVar.x;
            TextView textView = coaVar.t0;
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
            scaleX.scaleY(f3).withEndAction(new x78((byte) 14, claVar, z2)).start();
            coaVar.G1(true);
            coaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new tz8(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                gl.r(this.w);
                pab pabVar = this.c;
                pabVar.e();
                pabVar.f(false);
                int currentPosition = tncVar.getCurrentPosition();
                uz8 uz8Var = this.d;
                int f4 = uz8Var.f(currentPosition);
                this.a.l(true);
                int i = uz8Var.i(f4);
                tncVar.f(0.0f, i, i);
            }
        }
    }
}
