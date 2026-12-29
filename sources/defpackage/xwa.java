package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class xwa extends View {
    public float H;
    public int I;
    public String[] J;
    public int[] K;
    public Drawable[] L;
    public int M;
    public int N;
    public float O;
    public final sn P;
    public final sn Q;
    public wwa R;
    public final ule S;
    public final kf6 a;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public float y;

    public xwa(Context context, ule uleVar) {
        super(context);
        this.s = -1;
        this.N = Integer.MIN_VALUE;
        i63 i63Var = i63.f;
        this.P = new sn(120L, this, i63Var);
        this.Q = new sn(150L, this, i63Var);
        this.S = uleVar;
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setTextSize(nm.M(13.0f));
        this.a = new kf6(this, (byte) 2);
    }

    public void setOption(int i) {
        if (this.M != i) {
            nm.c4(this);
        }
        this.M = i;
        wwa wwaVar = this.R;
        if (wwaVar != null) {
            wwaVar.m(i);
        }
        invalidate();
    }

    public final void b(int i, Drawable[] drawableArr, String... strArr) {
        String[] strArr2;
        this.J = strArr;
        this.L = drawableArr;
        this.M = i;
        this.K = new int[strArr.length];
        int i2 = 0;
        while (true) {
            if (i2 >= this.J.length) {
                break;
            }
            this.K[i2] = (int) Math.ceil(this.d.measureText(strArr2[i2]));
            i2++;
        }
        Drawable[] drawableArr2 = this.L;
        if (drawableArr2 != null) {
            for (Drawable drawable : drawableArr2) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        }
        requestLayout();
    }

    public int getSelectedIndex() {
        return this.M;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        int M;
        int M2;
        int i2;
        Canvas canvas2 = canvas;
        char c = 0;
        float f6 = this.P.f(false, this.M);
        float f7 = 0.0f;
        float f8 = 1.0f;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f9 = this.Q.f(false, f);
        int i3 = 2;
        int M3 = nm.M(11.0f) + (getMeasuredHeight() / 2);
        int i4 = 0;
        while (true) {
            int length = this.J.length;
            int i5 = this.n;
            int i6 = this.r;
            ule uleVar = this.S;
            Paint paint = this.b;
            if (i4 < length) {
                int i7 = i6 + (this.h << 1);
                int i8 = this.f;
                int i9 = (i8 / i3) + ((i7 + i8) * i4) + i5;
                float f10 = i4;
                float f11 = f10 - f6;
                char c2 = c;
                float max = Math.max(f7, f8 - Math.abs(f11));
                float a = mvh.a((f6 - f10) + f8, f7, f8);
                int u0 = yle.u0(yle.G6, uleVar);
                float f12 = f8;
                int u02 = yle.u0(yle.H6, uleVar);
                int i10 = this.N;
                int i11 = i3;
                if (i10 != Integer.MIN_VALUE && i4 <= i10) {
                    f2 = 0.5f;
                } else {
                    f2 = f12;
                }
                int f13 = so2.f(a, u0, yle.q1(f2, u02));
                paint.setColor(f13);
                Paint paint2 = this.c;
                paint2.setColor(f13);
                float f14 = M3;
                canvas2.drawCircle(i9, f14, nm.Y1(max, this.f / 2, nm.M(6.0f)), paint);
                if (i4 != 0) {
                    int i12 = (i9 - (this.f / 2)) - this.h;
                    int i13 = this.r;
                    int i14 = i12 - i13;
                    f3 = 3.0f;
                    int i15 = this.s;
                    if (i15 != -1 && i4 - 1 >= i15) {
                        int M4 = nm.M(3.0f) + i14;
                        int M5 = (i13 - nm.M(3.0f)) / nm.M(13.0f);
                        if (this.e != M5) {
                            i2 = M4;
                            i = i9;
                            float[] fArr = new float[i11];
                            fArr[c2] = nm.M(6.0f);
                            fArr[1] = (M2 - (nm.M(8.0f) * M5)) / (M5 - 1);
                            paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                            this.e = M5;
                        } else {
                            i2 = M4;
                            i = i9;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(nm.M(f12) + i2, f14, (i2 + M2) - nm.M(f12), f14, paint2);
                    } else {
                        i = i9;
                        float f15 = f11 - f12;
                        float a2 = mvh.a(f12 - Math.abs(f15), 0.0f, f12);
                        int M6 = (int) (i13 - (nm.M(3.0f) * mvh.a(f12 - Math.min(Math.abs(f11), Math.abs(f15)), 0.0f, f12)));
                        f12 = 1.0f;
                        canvas2 = canvas;
                        canvas2.drawRect((int) ((nm.M(3.0f) * a2) + i14), M3 - nm.M(1.0f), M6 + M, nm.M(1.0f) + M3, paint);
                    }
                } else {
                    i = i9;
                    f3 = 3.0f;
                }
                int i16 = this.K[i4];
                String str = this.J[i4];
                int f16 = so2.f(max, yle.u0(yle.s6, uleVar), yle.u0(yle.h6, uleVar));
                TextPaint textPaint = this.d;
                textPaint.setColor(f16);
                if (this.L != null) {
                    canvas2.save();
                    if (i4 == 0) {
                        canvas2.translate(nm.M(12.0f), nm.M(15.5f));
                    } else if (i4 == this.J.length - 1) {
                        canvas2.translate(((getMeasuredWidth() - i16) - nm.M(22.0f)) - nm.M(10.0f), nm.M(28.0f) - nm.M(12.5f));
                    } else {
                        canvas2.translate((i - (i16 / 2)) - nm.M(10.0f), nm.M(28.0f) - nm.M(12.5f));
                    }
                    this.L[i4].setColorFilter(textPaint.getColor(), PorterDuff.Mode.MULTIPLY);
                    this.L[i4].draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    float intrinsicWidth = this.L[i4].getIntrinsicWidth() / 2.0f;
                    if (i4 == 0) {
                        f5 = f3;
                    } else {
                        f5 = 2.0f;
                    }
                    f4 = 0.0f;
                    canvas2.translate(intrinsicWidth - nm.M(f5), 0.0f);
                } else {
                    f4 = 0.0f;
                }
                if (i4 == 0) {
                    canvas2.drawText(str, nm.M(22.0f), nm.M(28.0f), textPaint);
                } else if (i4 == this.J.length - 1) {
                    canvas2.drawText(str, (getMeasuredWidth() - i16) - nm.M(22.0f), nm.M(28.0f), textPaint);
                } else {
                    canvas2.drawText(str, i - (i16 / 2), nm.M(28.0f), textPaint);
                }
                if (this.L != null) {
                    canvas2.restore();
                }
                i4++;
                f7 = f4;
                c = c2;
                f8 = f12;
                i3 = 2;
            } else {
                int i17 = this.f;
                float f17 = ((i6 + (this.h << 1) + i17) * f6) + i5 + (i17 / 2);
                int i18 = yle.H6;
                paint.setColor(so2.p(yle.u0(i18, uleVar), 80));
                float f18 = M3;
                canvas2.drawCircle(f17, f18, nm.M(f9 * 12.0f), paint);
                paint.setColor(yle.u0(i18, uleVar));
                canvas2.drawCircle(f17, f18, nm.M(6.0f), paint);
                return;
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(74.0f), 1073741824));
        this.f = nm.M(6.0f);
        this.h = nm.M(2.0f);
        this.n = nm.M(22.0f);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f;
        String[] strArr = this.J;
        this.r = (((measuredWidth - (i3 * strArr.length)) - ((strArr.length - 1) * (this.h << 1))) - (this.n << 1)) / Math.max(1, strArr.length - 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float a = mvh.a(((this.f / 2.0f) + (x - this.n)) / ((this.r + (this.h << 1)) + i), 0.0f, this.J.length - 1);
        if (Math.abs(a - Math.round(a)) < 0.35f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a = Math.round(a);
        }
        int i2 = this.N;
        if (i2 != Integer.MIN_VALUE) {
            a = Math.max(a, i2);
        }
        if (motionEvent.getAction() == 0) {
            this.y = x;
            this.H = y;
            this.O = a;
            this.I = this.M;
            this.x = true;
            invalidate();
            return true;
        } else if (motionEvent.getAction() == 2) {
            if (!this.w && Math.abs(this.y - x) > Math.abs(this.H - y)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (this.x && Math.abs(this.y - x) >= nm.e) {
                this.w = true;
                this.x = false;
            }
            if (this.w) {
                this.O = a;
                invalidate();
                if (Math.round(this.O) != this.M && z) {
                    setOption(Math.round(this.O));
                }
            }
            invalidate();
            return true;
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return true;
        } else {
            if (!this.w) {
                this.O = a;
                if (motionEvent.getAction() == 1 && Math.round(this.O) != this.M) {
                    setOption(Math.round(this.O));
                }
            } else {
                int i3 = this.M;
                if (i3 != this.I) {
                    setOption(i3);
                }
            }
            wwa wwaVar = this.R;
            if (wwaVar != null) {
                wwaVar.o();
            }
            this.x = false;
            this.w = false;
            invalidate();
            getParent().requestDisallowInterceptTouchEvent(false);
            return true;
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    public void setCallback(wwa wwaVar) {
        this.R = wwaVar;
    }

    public void setDashedFrom(int i) {
        this.s = i;
    }

    public void setMinAllowedIndex(int i) {
        String[] strArr;
        if (i != -1 && (strArr = this.J) != null) {
            i = Math.min(i, strArr.length - 1);
        }
        if (this.N != i) {
            this.N = i;
            if (this.M < i) {
                this.M = i;
            }
            invalidate();
        }
    }
}
