package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class w34 extends oc9 {
    public final byte a;
    public boolean b;
    public final x34 c;

    public w34(x34 x34Var, int i) {
        this.c = x34Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        l34 l34Var;
        float f;
        int i2;
        final x34 x34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = x34Var.S0;
        uc9 uc9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (uc9Var != null && uc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = x34Var.R0;
                y24 y24Var = x34Var.u1;
                if ((y24Var == null || !y24Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = gl.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = x34Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            x34Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            x34Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    x34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        tb9 w = x34Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = gl.M(f2);
                        yc9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / x34Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                x34Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (x34Var.K0) {
                x34Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (x34Var.K0) {
                x34Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        l34Var = x34Var.p0;
                    } else {
                        ue6.j(mm9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    l34Var = x34Var.W;
                }
            } else {
                l34Var = x34Var.H0;
            }
            if (l34Var != null) {
                l34Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (x34Var.U0 == null) {
                q14 q14Var = new q14(x34Var, x34Var.d1, x34Var.u1.a(), x34Var.u1.f(), (byte) 0);
                x34Var.U0 = q14Var;
                q14Var.a();
            }
            x34Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        x34 x34Var = this.c;
        byte b = this.a;
        x34Var.m(b);
        x34Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    x34Var.k(false);
                }
            } else {
                x34Var.h(false);
            }
        } else {
            x34Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = x34Var.n;
            if (SystemClock.elapsedRealtime() - x34Var.D2 >= ViewConfiguration.getTapTimeout()) {
                x34Var.I += f;
                if (x34Var.h.getCurrentItem() == 0) {
                    M = gl.M(38.0f);
                } else {
                    M = gl.M(48.0f);
                }
                float f2 = x34Var.I;
                if (f2 >= M) {
                    x34Var.M(false);
                } else if (f2 <= (-M)) {
                    x34Var.M(true);
                } else if ((frameLayout.getTag() == null && x34Var.I < 0.0f) || (frameLayout.getTag() != null && x34Var.I > 0.0f)) {
                    x34Var.I = 0.0f;
                }
            }
        }
    }
}
