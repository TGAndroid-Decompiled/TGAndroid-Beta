package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class z24 extends kb9 {
    public final byte a;
    public boolean b;
    public final a34 c;

    public z24(a34 a34Var, int i) {
        this.c = a34Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        o24 o24Var;
        float f;
        int i2;
        final a34 a34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = a34Var.S0;
        qb9 qb9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (qb9Var != null && qb9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = a34Var.R0;
                b24 b24Var = a34Var.u1;
                if ((b24Var == null || !b24Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = hl.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = a34Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            a34Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            a34Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    a34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        ra9 v = a34Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = hl.M(f2);
                        ub9 L = v.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / a34Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                a34Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (a34Var.K0) {
                a34Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (a34Var.K0) {
                a34Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        o24Var = a34Var.p0;
                    } else {
                        wd6.i(jl9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    o24Var = a34Var.W;
                }
            } else {
                o24Var = a34Var.H0;
            }
            if (o24Var != null) {
                o24Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (a34Var.U0 == null) {
                t04 t04Var = new t04(a34Var, a34Var.d1, a34Var.u1.a(), a34Var.u1.f(), (byte) 0);
                a34Var.U0 = t04Var;
                t04Var.a();
            }
            a34Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        a34 a34Var = this.c;
        byte b = this.a;
        a34Var.m(b);
        a34Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    a34Var.k(false);
                }
            } else {
                a34Var.h(false);
            }
        } else {
            a34Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = a34Var.n;
            if (SystemClock.elapsedRealtime() - a34Var.D2 >= ViewConfiguration.getTapTimeout()) {
                a34Var.I += f;
                if (a34Var.h.getCurrentItem() == 0) {
                    M = hl.M(38.0f);
                } else {
                    M = hl.M(48.0f);
                }
                float f2 = a34Var.I;
                if (f2 >= M) {
                    a34Var.L(false);
                } else if (f2 <= (-M)) {
                    a34Var.L(true);
                } else if ((frameLayout.getTag() == null && a34Var.I < 0.0f) || (frameLayout.getTag() != null && a34Var.I > 0.0f)) {
                    a34Var.I = 0.0f;
                }
            }
        }
    }
}
