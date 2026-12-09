package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class z44 extends yf9 {
    public final byte a;
    public boolean b;
    public final a54 c;

    public z44(a54 a54Var, int i) {
        this.c = a54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        o44 o44Var;
        float f;
        int i2;
        final a54 a54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = a54Var.S0;
        eg9 eg9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (eg9Var != null && eg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = a54Var.R0;
                b44 b44Var = a54Var.u1;
                if ((b44Var == null || !b44Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = bm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = a54Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            a54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            a54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    a54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        hf9 w = a54Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = bm.M(f2);
                        ig9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / a54Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                a54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (a54Var.K0) {
                a54Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (a54Var.K0) {
                a54Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        o44Var = a54Var.p0;
                    } else {
                        jh6.j(op9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    o44Var = a54Var.W;
                }
            } else {
                o44Var = a54Var.H0;
            }
            if (o44Var != null) {
                o44Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (a54Var.U0 == null) {
                t24 t24Var = new t24(a54Var, a54Var.d1, a54Var.u1.a(), a54Var.u1.f(), (byte) 0);
                a54Var.U0 = t24Var;
                t24Var.a();
            }
            a54Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        a54 a54Var = this.c;
        byte b = this.a;
        a54Var.m(b);
        a54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    a54Var.k(false);
                }
            } else {
                a54Var.h(false);
            }
        } else {
            a54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = a54Var.n;
            if (SystemClock.elapsedRealtime() - a54Var.D2 >= ViewConfiguration.getTapTimeout()) {
                a54Var.I += f;
                if (a54Var.h.getCurrentItem() == 0) {
                    M = bm.M(38.0f);
                } else {
                    M = bm.M(48.0f);
                }
                float f2 = a54Var.I;
                if (f2 >= M) {
                    a54Var.M(false);
                } else if (f2 <= (-M)) {
                    a54Var.M(true);
                } else if ((frameLayout.getTag() == null && a54Var.I < 0.0f) || (frameLayout.getTag() != null && a54Var.I > 0.0f)) {
                    a54Var.I = 0.0f;
                }
            }
        }
    }
}
