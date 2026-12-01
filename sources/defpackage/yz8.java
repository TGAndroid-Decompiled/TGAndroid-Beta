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
public abstract class yz8 extends FrameLayout implements jr7 {
    public final fr0 a;
    public final wnc b;
    public final sab c;
    public final xz8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final dl8 w;

    public yz8(Context context, sab sabVar, final ela elaVar) {
        super(context);
        this.s = new Rect();
        this.c = sabVar;
        Objects.requireNonNull(sabVar);
        this.w = new dl8(sabVar, (byte) 19);
        final fla flaVar = (fla) this;
        fr0 fr0Var = new fr0(flaVar, context, elaVar, (byte) 2);
        this.a = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        xz8 xz8Var = new xz8(flaVar);
        this.d = xz8Var;
        xz8Var.a = sabVar.a();
        fr0Var.setAdapter(xz8Var);
        fr0Var.setTranslationY(gl.M(42.0f));
        wnc k = fr0Var.k(10, true);
        this.b = k;
        k.h(ctb.xi, ctb.G6, ctb.vi, ctb.yi, ctb.s8);
        k.r = 12;
        k.setPreTabClick(new mhc() {
            @Override
            public final Object g(Integer num, Object obj) {
                dbb storiesController;
                byte b = r3;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (flaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new cla(elaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            eoa eoaVar = elaVar2.d;
                            e eVar = eoaVar.y1;
                            storiesController = eoaVar.getStoriesController();
                            if (storiesController.h(eoaVar.m1)) {
                                ix5 K = ix5.K(eVar, view);
                                K.Z(new fy8(elaVar2));
                                K.b(2131231770, ve6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                eoaVar.g(new ic9(K, (byte) 11), eVar, eoaVar.m1, intValue);
                                K.b(2131232124, ve6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, ve6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ve6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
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
        k.setOnTabLongClick(new mhc() {
            @Override
            public final Object g(Integer num, Object obj) {
                dbb storiesController;
                byte b = r3;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (flaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new cla(elaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            eoa eoaVar = elaVar2.d;
                            e eVar = eoaVar.y1;
                            storiesController = eoaVar.getStoriesController();
                            if (storiesController.h(eoaVar.m1)) {
                                ix5 K = ix5.K(eVar, view);
                                K.Z(new fy8(elaVar2));
                                K.b(2131231770, ve6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                eoaVar.g(new ic9(K, (byte) 11), eVar, eoaVar.m1, intValue);
                                K.b(2131232124, ve6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, ve6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ve6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                return;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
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
        addView(k, uxe.e(-1, 42, 48));
        c(!sabVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        wnc wncVar = this.b;
        if (wncVar != null) {
            i = wncVar.getCurrentTabId();
        } else {
            i = 0;
        }
        sab sabVar = this.c;
        boolean a = sabVar.a();
        xz8 xz8Var = this.d;
        xz8Var.a = a;
        this.a.l(true);
        c(!sabVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (xz8Var.i(i2) != -1) {
                gl.e3(new vz8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (wncVar != null && i > 0 && sabVar.b(i) == null) {
            wncVar.e(0, 0);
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
        this.h.addUpdateListener(new vs7(this, (byte) 24));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        sab sabVar = this.c;
        nr7.f(sabVar.a).b(this, nr7.k3);
        if (this.r != sabVar.h.isEmpty() && this.d.a == sabVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.c.a).n(this, nr7.k3);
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
            gl.e3(new vz8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            wnc wncVar = this.b;
            wncVar.setReordering(z);
            boolean z2 = this.f;
            fla flaVar = (fla) this;
            eoa eoaVar = flaVar.x;
            TextView textView = eoaVar.t0;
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
            scaleX.scaleY(f3).withEndAction(new a88((byte) 14, flaVar, z2)).start();
            eoaVar.G1(true);
            eoaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new wz8(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                gl.r(this.w);
                sab sabVar = this.c;
                sabVar.e();
                sabVar.f(false);
                int currentPosition = wncVar.getCurrentPosition();
                xz8 xz8Var = this.d;
                int f4 = xz8Var.f(currentPosition);
                this.a.l(true);
                int i = xz8Var.i(f4);
                wncVar.f(0.0f, i, i);
            }
        }
    }
}
