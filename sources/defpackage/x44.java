package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class x44 extends pf9 {
    public final byte a;
    public boolean b;
    public final y44 c;

    public x44(y44 y44Var, int i) {
        this.c = y44Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        m44 m44Var;
        float f;
        int i2;
        final y44 y44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = y44Var.S0;
        vf9 vf9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (vf9Var != null && vf9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = y44Var.R0;
                z34 z34Var = y44Var.u1;
                if ((z34Var == null || !z34Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = am.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = y44Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            y44Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            y44Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    y44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        ye9 w = y44Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = am.M(f2);
                        zf9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / y44Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                y44Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (y44Var.K0) {
                y44Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (y44Var.K0) {
                y44Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        m44Var = y44Var.p0;
                    } else {
                        ih6.i(gp9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    m44Var = y44Var.W;
                }
            } else {
                m44Var = y44Var.H0;
            }
            if (m44Var != null) {
                m44Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (y44Var.U0 == null) {
                r24 r24Var = new r24(y44Var, y44Var.d1, y44Var.u1.a(), y44Var.u1.f(), (byte) 0);
                y44Var.U0 = r24Var;
                r24Var.a();
            }
            y44Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        y44 y44Var = this.c;
        byte b = this.a;
        y44Var.m(b);
        y44Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    y44Var.k(false);
                }
            } else {
                y44Var.h(false);
            }
        } else {
            y44Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = y44Var.n;
            if (SystemClock.elapsedRealtime() - y44Var.D2 >= ViewConfiguration.getTapTimeout()) {
                y44Var.I += f;
                if (y44Var.h.getCurrentItem() == 0) {
                    M = am.M(38.0f);
                } else {
                    M = am.M(48.0f);
                }
                float f2 = y44Var.I;
                if (f2 >= M) {
                    y44Var.M(false);
                } else if (f2 <= (-M)) {
                    y44Var.M(true);
                } else if ((frameLayout.getTag() == null && y44Var.I < 0.0f) || (frameLayout.getTag() != null && y44Var.I > 0.0f)) {
                    y44Var.I = 0.0f;
                }
            }
        }
    }
}
