package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class w24 extends da9 {
    public final byte a;
    public boolean b;
    public final x24 c;

    public w24(x24 x24Var, int i) {
        this.c = x24Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        l24 l24Var;
        float f;
        int i2;
        final x24 x24Var = this.c;
        ObjectAnimator[] objectAnimatorArr = x24Var.S0;
        ja9 ja9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (ja9Var != null && ja9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = x24Var.R0;
                y14 y14Var = x24Var.u1;
                if ((y14Var == null || !y14Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = gl.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = x24Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            x24Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            x24Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    x24.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        l99 w = x24Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = gl.M(f2);
                        na9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / x24Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                x24Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (x24Var.K0) {
                x24Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (x24Var.K0) {
                x24Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        l24Var = x24Var.p0;
                    } else {
                        kr5.i(ck9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    l24Var = x24Var.W;
                }
            } else {
                l24Var = x24Var.H0;
            }
            if (l24Var != null) {
                l24Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (x24Var.U0 == null) {
                q04 q04Var = new q04(x24Var, x24Var.d1, x24Var.u1.a(), x24Var.u1.f(), (byte) 0);
                x24Var.U0 = q04Var;
                q04Var.a();
            }
            x24Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        x24 x24Var = this.c;
        byte b = this.a;
        x24Var.m(b);
        x24Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    x24Var.k(false);
                }
            } else {
                x24Var.h(false);
            }
        } else {
            x24Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = x24Var.n;
            if (SystemClock.elapsedRealtime() - x24Var.D2 >= ViewConfiguration.getTapTimeout()) {
                x24Var.I += f;
                if (x24Var.h.getCurrentItem() == 0) {
                    M = gl.M(38.0f);
                } else {
                    M = gl.M(48.0f);
                }
                float f2 = x24Var.I;
                if (f2 >= M) {
                    x24Var.L(false);
                } else if (f2 <= (-M)) {
                    x24Var.L(true);
                } else if ((frameLayout.getTag() == null && x24Var.I < 0.0f) || (frameLayout.getTag() != null && x24Var.I > 0.0f)) {
                    x24Var.I = 0.0f;
                }
            }
        }
    }
}
