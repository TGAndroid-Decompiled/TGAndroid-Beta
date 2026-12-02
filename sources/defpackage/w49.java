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
public final class w49 implements Consumer {
    public final c59 a;
    public final h49 b;
    public final l49 c;

    public w49(c59 c59Var, h49 h49Var, l49 l49Var) {
        this.a = c59Var;
        this.b = h49Var;
        this.c = l49Var;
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
        h49 h49Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        c59 c59Var = this.a;
        float[] fArr = c59Var.T;
        int[] iArr5 = c59Var.V;
        int[] iArr6 = c59Var.U;
        RectF rectF2 = c59Var.S;
        RectF rectF3 = c59Var.i0;
        Paint paint3 = c59Var.P;
        Paint paint4 = c59Var.K;
        int[] iArr7 = c59Var.N;
        Paint paint5 = c59Var.h0;
        int[] iArr8 = c59Var.M;
        Paint paint6 = c59Var.R;
        Matrix matrix = c59Var.Q;
        h49 h49Var2 = this.b;
        if (h49Var2.isVerticalScrollBarEnabled()) {
            h49Var2.setVerticalScrollBarEnabled(false);
        }
        if (!c59Var.f0) {
            iArr = iArr5;
            a59 a59Var = c59Var.h;
            if (a59Var != null) {
                c59Var.f0 = true;
                c59.a0(a59Var);
            }
        } else {
            iArr = iArr5;
        }
        if (c59Var.h != null && !Float.isNaN(c59Var.L)) {
            q59 q59Var = c59Var.d;
            if (q59Var != null) {
                if (q59Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - q59Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!q59Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - q59Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            q59 q59Var2 = c59Var.d;
            if (q59Var2 != null && q59Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (q59Var2 != null) {
                f2 = Utilities.l(q59Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float v = cq1.v(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = c59Var.d.V0();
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
                max = Math.max(h49Var2.getScaleX(), (0.25f * v) + 0.75f);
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
                c59Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                h49Var2.postInvalidateOnAnimation();
            }
            if (h49Var2.getScaleX() != max) {
                View view = h49Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == c59Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(c59Var.L)) {
                    max2 = h49Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(h49Var2.getHeight(), c59Var.L - f18));
                }
                h49Var2.setPivotX(h49Var2.getWidth() / 2.0f);
                h49Var2.setPivotY(max2);
                h49Var2.setScaleX(max);
                h49Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (h49Var2.getAlpha() != f6) {
                h49Var2.setAlpha(f6);
            }
            h49Var2.getLocationOnScreen(iArr8);
            c59Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (h49Var2.getScaleY() > 0.01f) {
                f8 = h49Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = h49Var2.getWidth();
            if (c59Var.W == null) {
                LinearGradient j0 = c59.j0(false);
                c59Var.W = j0;
                paint4.setShader(j0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient j02 = c59.j0(true);
                c59Var.O = j02;
                paint3.setShader(j02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            l49 l49Var = this.c;
            l49Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((ol.M(12.0f) + l49Var.getHeight()) / f8) + f21;
            q04 q04Var = c59Var.y;
            if (q04Var != null) {
                float height = (f20 + l49Var.getHeight()) - c59Var.d0;
                paint2 = paint3;
                if (q04Var.L != height) {
                    q04Var.L = height;
                    q04Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            l49Var.getLocationOnScreen(c59Var.j0);
            h49Var2.getLocationOnScreen(c59Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / h49Var2.getScaleX();
            float f22 = f8;
            rectF3.set((c59Var.b0 / f8) + scaleX, (c59Var.c0 / f8) + f21, ((l49Var.getWidth() - c59Var.b0) / f8) + scaleX, ((l49Var.getHeight() - c59Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            c59Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = ol.M(10.0f);
            float f23 = ((c59Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            c59Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, ol.M(200.0f) + h49Var2.getHeight()), paint4);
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
            q59 q59Var3 = c59Var.d;
            float f25 = 90.0f;
            if (q59Var3 != null) {
                c59Var.e0 = c59Var.r - (q59Var3.H0() - ol.M(8.0f));
                float translationY = l49Var.getTranslationY();
                float f26 = c59Var.e0;
                if (translationY != f26) {
                    l49Var.setTranslationY(f26);
                    l49Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = cq1.v(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (l49Var.getScaleX() != f15) {
                    l49Var.setPivotX(l49Var.getWidth() / 2.0f);
                    l49Var.setPivotY(l49Var.getHeight() / 2.0f);
                    l49Var.setScaleX(f15);
                    l49Var.setScaleY(f15);
                    l49Var.invalidate();
                }
                if (l49Var.getAlpha() != f14) {
                    l49Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (h49Var = c59Var.a0) != null) {
                    h49Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = c59Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= h49Var2.getChildCount()) {
                    break;
                }
                View childAt = h49Var2.getChildAt(i2);
                if (!(childAt instanceof g49)) {
                    canvas2 = canvas4;
                } else {
                    g49 g49Var = (g49) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float f31 = cq1.f(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (q59.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / f31))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f31 - 1.0f)))) / f30));
                            f13 = cq1.v(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (g49Var.r != f13) {
                        g49Var.r = f13;
                        g49Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float f32 = cq1.f(f28, max5, f29, 1.0f);
                if (c59Var.g0 == null) {
                    c59Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
                c59Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(c59Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, h49Var2.getHeight(), paint7);
                h49Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            q04 q04Var2 = c59Var.y;
            if (q04Var2 != null) {
                RectF rectF4 = q04Var2.G;
                if (q04Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = q04Var2.E;
                    c59Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    h49Var2.getLocationOnScreen(iArr9);
                    if (h49Var2.getScaleX() > 0.01f) {
                        f11 = h49Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (h49Var2.getScaleY() > 0.01f) {
                        f12 = h49Var2.getScaleY();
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
