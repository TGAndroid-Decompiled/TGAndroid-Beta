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
public abstract class zz8 extends FrameLayout implements kr7 {
    public final fr0 a;
    public final aoc b;
    public final tab c;
    public final yz8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final bj8 w;

    public zz8(Context context, tab tabVar, final ela elaVar) {
        super(context);
        this.s = new Rect();
        this.c = tabVar;
        Objects.requireNonNull(tabVar);
        this.w = new bj8(tabVar, (byte) 21);
        final fla flaVar = (fla) this;
        fr0 fr0Var = new fr0(flaVar, context, elaVar, (byte) 2);
        this.a = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        yz8 yz8Var = new yz8(flaVar);
        this.d = yz8Var;
        yz8Var.a = tabVar.a();
        fr0Var.setAdapter(yz8Var);
        fr0Var.setTranslationY(gl.M(42.0f));
        aoc k = fr0Var.k(10, true);
        this.b = k;
        k.h(etb.xi, etb.G6, etb.vi, etb.yi, etb.s8);
        k.r = 12;
        k.setPreTabClick(new phc() {
            @Override
            public final Object g(Integer num, Object obj) {
                ebb storiesController;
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
                            ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new tj9(elaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            foa foaVar = elaVar2.d;
                            e eVar = foaVar.y1;
                            storiesController = foaVar.getStoriesController();
                            if (storiesController.h(foaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new gy8(elaVar2));
                                K.b(2131231770, ue6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                foaVar.g(new jc9(K, (byte) 11), eVar, foaVar.m1, intValue);
                                K.b(2131232124, ue6.M0(2131744440, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, ue6.M0(2131744437, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ue6.M0(2131744443, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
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
        k.setOnTabLongClick(new phc() {
            @Override
            public final Object g(Integer num, Object obj) {
                ebb storiesController;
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
                            ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new tj9(elaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            foa foaVar = elaVar2.d;
                            e eVar = foaVar.y1;
                            storiesController = foaVar.getStoriesController();
                            if (storiesController.h(foaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new gy8(elaVar2));
                                K.b(2131231770, ue6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                foaVar.g(new jc9(K, (byte) 11), eVar, foaVar.m1, intValue);
                                K.b(2131232124, ue6.M0(2131744440, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, ue6.M0(2131744437, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ue6.M0(2131744443, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b2) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                return;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                return;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                return;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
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
        addView(k, vxe.e(-1, 42, 48));
        c(!tabVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        aoc aocVar = this.b;
        if (aocVar != null) {
            i = aocVar.getCurrentTabId();
        } else {
            i = 0;
        }
        tab tabVar = this.c;
        boolean a = tabVar.a();
        yz8 yz8Var = this.d;
        yz8Var.a = a;
        this.a.l(true);
        c(!tabVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (yz8Var.i(i2) != -1) {
                gl.e3(new wz8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (aocVar != null && i > 0 && tabVar.b(i) == null) {
            aocVar.e(0, 0);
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
        this.h.addUpdateListener(new ws7(this, (byte) 24));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        tab tabVar = this.c;
        or7.f(tabVar.a).b(this, or7.k3);
        if (this.r != tabVar.h.isEmpty() && this.d.a == tabVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.c.a).n(this, or7.k3);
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
            gl.e3(new wz8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            aoc aocVar = this.b;
            aocVar.setReordering(z);
            boolean z2 = this.f;
            fla flaVar = (fla) this;
            foa foaVar = flaVar.x;
            TextView textView = foaVar.t0;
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
            scaleX.scaleY(f3).withEndAction(new b88((byte) 14, flaVar, z2)).start();
            foaVar.G1(true);
            foaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    gl.d3(new xz8(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                gl.r(this.w);
                tab tabVar = this.c;
                tabVar.e();
                tabVar.f(false);
                int currentPosition = aocVar.getCurrentPosition();
                yz8 yz8Var = this.d;
                int f4 = yz8Var.f(currentPosition);
                this.a.l(true);
                int i = yz8Var.i(f4);
                aocVar.f(0.0f, i, i);
            }
        }
    }
}
