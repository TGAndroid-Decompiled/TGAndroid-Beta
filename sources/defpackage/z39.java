package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AnimationUtils;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import org.telegram.messenger.Utilities;
public final class z39 implements Consumer {
    public final g49 a;
    public final m39 b;
    public final q39 c;

    public z39(g49 g49Var, m39 m39Var, q39 q39Var) {
        this.a = g49Var;
        this.b = m39Var;
        this.c = q39Var;
    }

    @Override
    public final void accept(Object obj) {
        int[] iArr;
        float f;
        boolean z;
        float f2;
        float f3;
        float f4;
        float max;
        RectF rectF;
        float f5;
        float f6;
        float f7;
        Paint paint;
        float f8;
        int[] iArr2;
        Paint paint2;
        int[] iArr3;
        int[] iArr4;
        boolean z2;
        float f9;
        Canvas canvas;
        float f10;
        float f11;
        float f12;
        Canvas canvas2;
        float f13;
        float f14;
        float f15;
        m39 m39Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        g49 g49Var = this.a;
        float[] fArr = g49Var.T;
        int[] iArr5 = g49Var.V;
        int[] iArr6 = g49Var.U;
        RectF rectF2 = g49Var.S;
        RectF rectF3 = g49Var.i0;
        Paint paint3 = g49Var.P;
        Paint paint4 = g49Var.K;
        int[] iArr7 = g49Var.N;
        Paint paint5 = g49Var.h0;
        int[] iArr8 = g49Var.M;
        Paint paint6 = g49Var.R;
        Matrix matrix = g49Var.Q;
        m39 m39Var2 = this.b;
        if (m39Var2.isVerticalScrollBarEnabled()) {
            m39Var2.setVerticalScrollBarEnabled(false);
        }
        if (!g49Var.f0) {
            iArr = iArr5;
            e49 e49Var = g49Var.h;
            if (e49Var != null) {
                g49Var.f0 = true;
                g49.Z(e49Var);
            }
        } else {
            iArr = iArr5;
        }
        if (g49Var.h != null && !Float.isNaN(g49Var.L)) {
            u49 u49Var = g49Var.d;
            if (u49Var != null) {
                if (u49Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - u49Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!u49Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - u49Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            u49 u49Var2 = g49Var.d;
            if (u49Var2 != null && u49Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (u49Var2 != null) {
                f2 = Utilities.l(u49Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float v = pp1.v(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = g49Var.d.V0();
            } else {
                f3 = -1.0f;
            }
            int i = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i >= 0) {
                float f17 = 1.0f - f3;
                max = ((1.0f - ((f17 * f17) * f17)) * 0.25f) + 0.75f;
                f4 = f3;
            } else if (f2 >= 0.999f) {
                f4 = f3;
                max = 1.0f;
            } else {
                f4 = f3;
                max = Math.max(m39Var2.getScaleX(), (0.25f * v) + 0.75f);
            }
            if (z3) {
                rectF = rectF2;
                f5 = 1.0f;
                f6 = Math.min(1.0f, f2 / 0.55f);
            } else {
                rectF = rectF2;
                f5 = 1.0f;
                f6 = 1.0f;
            }
            if (i >= 0 && f4 < f5) {
                f7 = f5;
                g49Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                m39Var2.postInvalidateOnAnimation();
            }
            if (m39Var2.getScaleX() != max) {
                View view = m39Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == g49Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(g49Var.L)) {
                    max2 = m39Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(m39Var2.getHeight(), g49Var.L - f18));
                }
                m39Var2.setPivotX(m39Var2.getWidth() / 2.0f);
                m39Var2.setPivotY(max2);
                m39Var2.setScaleX(max);
                m39Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (m39Var2.getAlpha() != f6) {
                m39Var2.setAlpha(f6);
            }
            m39Var2.getLocationOnScreen(iArr8);
            g49Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (m39Var2.getScaleY() > 0.01f) {
                f8 = m39Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = m39Var2.getWidth();
            if (g49Var.W == null) {
                LinearGradient i0 = g49.i0(false);
                g49Var.W = i0;
                paint4.setShader(i0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient i02 = g49.i0(true);
                g49Var.O = i02;
                paint3.setShader(i02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            q39 q39Var = this.c;
            q39Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((gl.M(12.0f) + q39Var.getHeight()) / f8) + f21;
            vz3 vz3Var = g49Var.y;
            if (vz3Var != null) {
                float height = (f20 + q39Var.getHeight()) - g49Var.d0;
                paint2 = paint3;
                if (vz3Var.L != height) {
                    vz3Var.L = height;
                    vz3Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            q39Var.getLocationOnScreen(g49Var.j0);
            m39Var2.getLocationOnScreen(g49Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / m39Var2.getScaleX();
            float f22 = f8;
            rectF3.set((g49Var.b0 / f8) + scaleX, (g49Var.c0 / f8) + f21, ((q39Var.getWidth() - g49Var.b0) / f8) + scaleX, ((q39Var.getHeight() - g49Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            g49Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = gl.M(10.0f);
            float f23 = ((g49Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            g49Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, gl.M(200.0f) + m39Var2.getHeight()), paint4);
            if (f < 1.0f && !z3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3) {
                f9 = f2;
            } else {
                f9 = f;
            }
            u49 u49Var3 = g49Var.d;
            float f25 = 90.0f;
            if (u49Var3 != null) {
                g49Var.e0 = g49Var.r - (u49Var3.H0() - gl.M(8.0f));
                float translationY = q39Var.getTranslationY();
                float f26 = g49Var.e0;
                if (translationY != f26) {
                    q39Var.setTranslationY(f26);
                    q39Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = pp1.v(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (q39Var.getScaleX() != f15) {
                    q39Var.setPivotX(q39Var.getWidth() / 2.0f);
                    q39Var.setPivotY(q39Var.getHeight() / 2.0f);
                    q39Var.setScaleX(f15);
                    q39Var.setScaleY(f15);
                    q39Var.invalidate();
                }
                if (q39Var.getAlpha() != f14) {
                    q39Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (m39Var = g49Var.a0) != null) {
                    m39Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = g49Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= m39Var2.getChildCount()) {
                    break;
                }
                View childAt = m39Var2.getChildAt(i2);
                if (!(childAt instanceof l39)) {
                    canvas2 = canvas4;
                } else {
                    l39 l39Var = (l39) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float f31 = pp1.f(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (u49.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / f31))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f31 - 1.0f)))) / f30));
                            f13 = pp1.v(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (l39Var.r != f13) {
                        l39Var.r = f13;
                        l39Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float f32 = pp1.f(f28, max5, f29, 1.0f);
                if (g49Var.g0 == null) {
                    g49Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                }
                if (f >= 0.0f) {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, (f28 - (Math.max(-1.0f, ((f * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / f32)) * f29)) - (f29 / 2.0f));
                } else {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, ((Math.max(-1.0f, (((-f) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, f32 - 1.0f))) * f29) + max5) - (f29 / 2.0f));
                }
                g49Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(g49Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, m39Var2.getHeight(), paint7);
                m39Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            vz3 vz3Var2 = g49Var.y;
            if (vz3Var2 != null) {
                RectF rectF4 = vz3Var2.G;
                if (vz3Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = vz3Var2.E;
                    g49Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    m39Var2.getLocationOnScreen(iArr9);
                    if (m39Var2.getScaleX() > 0.01f) {
                        f11 = m39Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (m39Var2.getScaleY() > 0.01f) {
                        f12 = m39Var2.getScaleY();
                    } else {
                        f12 = f10;
                    }
                    float f33 = iArr6[0] - iArr9[0];
                    float f34 = iArr6[1] - iArr9[1];
                    rectF5.set((rectF5.left + f33) / f11, (rectF5.top + f34) / f12, (rectF5.right + f33) / f11, (rectF5.bottom + f34) / f12);
                    fArr[0] = fArr[0] / f12;
                    paint6.setAlpha((int) (fArr[1] * 255.0f));
                    float f35 = fArr[0];
                    canvas.drawRoundRect(rectF5, f35, f35, paint6);
                }
            }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
