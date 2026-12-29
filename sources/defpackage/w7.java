package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
public abstract class w7 extends FrameLayout implements rle {
    public final Paint H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public final Paint N;
    public final Paint O;
    public boolean P;
    public float[] Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public int U;
    public Matrix V;
    public int W;
    public float a;
    public ValueAnimator a0;
    public nbf b;
    public int b0;
    public final s7 c;
    public boolean c0;
    public final s7 d;
    public boolean d0;
    public final sn e;
    public final b1 e0;
    public Bitmap f;
    public PorterDuffColorFilter f0;
    public float g0;
    public BitmapShader h;
    public float h0;
    public long i0;
    public boolean j0;
    public Matrix n;
    public final int[] r;
    public float s;
    public boolean w;
    public boolean x;
    public final ule y;

    public w7(Context context, ule uleVar) {
        super(context);
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        this.a = 0.5f;
        i63 i63Var = i63.h;
        this.e = new sn(1.0f, this, 0L, 320L, i63Var);
        this.r = new int[2];
        this.s = 0.0f;
        Paint paint = new Paint(1);
        this.H = paint;
        Paint paint2 = new Paint(1);
        this.I = paint2;
        this.J = new Paint(1);
        Paint paint3 = new Paint(1);
        this.K = paint3;
        Paint paint4 = new Paint(1);
        this.L = paint4;
        Paint paint5 = new Paint(1);
        this.M = paint5;
        this.N = new Paint(1);
        Paint paint6 = new Paint(1);
        this.O = paint6;
        this.R = true;
        this.d0 = false;
        this.e0 = new b1(this, (byte) 5);
        this.y = uleVar;
        setWillNotDraw(false);
        s7 s7Var = new s7(this, (byte) 0);
        this.c = s7Var;
        s7Var.setCallback(this);
        s7Var.x(nm.o());
        s7Var.n(0.3f, 165L, i63Var);
        s7Var.w(nm.O(14.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = s7Var.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(nm.O(0.3f));
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        s7Var.b = i;
        s7 s7Var2 = new s7(this, (byte) 1);
        this.d = s7Var2;
        s7Var2.setCallback(this);
        s7Var2.x(nm.o());
        s7Var2.n(0.3f, 165L, i63Var);
        s7Var2.w(nm.O(14.0f));
        TextPaint textPaint2 = s7Var2.a;
        textPaint2.setStyle(style);
        textPaint2.setStrokeWidth(nm.O(0.3f));
        if (fj6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        s7Var2.b = i2;
        paint.setColor(0);
        paint.setShadowLayer(nm.O(1.33f), 0.0f, nm.O(0.33f), 1056964608);
        ColorMatrix colorMatrix = new ColorMatrix();
        nm.i(colorMatrix, -0.4f);
        nm.h(colorMatrix, 0.1f);
        paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        int u0 = yle.u0(yle.A8, uleVar);
        this.b0 = u0;
        paint2.setColor(u0);
        if (nm.B(paint2.getColor()) <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        if (z) {
            i3 = -1;
        } else {
            i3 = -16777216;
        }
        s7Var.u(i3);
        if (this.P) {
            i4 = -1;
        } else {
            i4 = -16777216;
        }
        s7Var2.u(i4);
        paint4.setColor(yle.q1(0.025f, -16777216));
        paint3.setColor(yle.q1(0.35f, -1));
        paint6.setColor(yle.q1(0.2f, -1));
    }

    public final void a(Canvas canvas) {
        if (this.Q != null) {
            int i = 0;
            while (true) {
                float[] fArr = this.Q;
                if (i < fArr.length) {
                    float f = fArr[i];
                    RectF rectF = nm.P;
                    canvas.drawRect((rectF.width() * f) + rectF.left, rectF.top, (rectF.width() * f) + rectF.left + nm.M(0.66f), rectF.bottom, this.O);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void b(Canvas canvas, boolean z) {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = null;
        if (z) {
            porterDuffColorFilter = this.f0;
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.f0 = porterDuffColorFilter;
            }
        } else {
            porterDuffColorFilter = null;
        }
        s7 s7Var = this.c;
        s7Var.setColorFilter(porterDuffColorFilter);
        s7Var.setBounds(nm.M(20.0f) + getPaddingLeft(), getMeasuredHeight() / 2, (getMeasuredWidth() - getPaddingRight()) - nm.M(20.0f), getMeasuredHeight() / 2);
        s7Var.draw(canvas);
        if (z && (porterDuffColorFilter2 = this.f0) == null) {
            porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
            this.f0 = porterDuffColorFilter2;
        }
        s7 s7Var2 = this.d;
        s7Var2.setColorFilter(porterDuffColorFilter2);
        s7Var2.setBounds(nm.M(20.0f) + getPaddingLeft(), getMeasuredHeight() / 2, (getMeasuredWidth() - getPaddingRight()) - nm.M(20.0f), getMeasuredHeight() / 2);
        s7Var2.draw(canvas);
    }

    public final int c(float f) {
        int i = yle.bk;
        ule uleVar = this.y;
        return so2.f(mvh.a((((f * 2.8f) + 0.2f) - 1.0f) / 1.0f, 0.0f, 1.0f), yle.u0(i, uleVar), yle.u0(yle.ck, uleVar));
    }

    public final void d(boolean z, float f) {
        ValueAnimator valueAnimator = this.a0;
        String str = null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        float a = mvh.a(f, 0.0f, 1.0f);
        if (!z) {
            this.a = a;
            invalidate();
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, a);
            this.a0 = ofFloat;
            ofFloat.addUpdateListener(new f0(this, (byte) 1));
            this.a0.addListener(new t7(this, a, (byte) 0));
            this.a0.setInterpolator(i63.h);
            this.a0.setDuration(220L);
            this.a0.start();
        }
        v7 v7Var = (v7) this;
        String str2 = v7Var.l0;
        if (str2 == null) {
            str2 = vya.a((a * 2.8f) + 0.2f).concat("x");
        }
        s7 s7Var = this.c;
        if (!TextUtils.equals(s7Var.i, str2)) {
            s7Var.a();
            s7Var.t(str2, true, true);
        }
        if (v7Var.l0 != null) {
            str = vya.a((2.8f * a) + 0.2f).concat("x");
        }
        if (str != null) {
            s7 s7Var2 = this.d;
            if (!TextUtils.equals(s7Var2.i, str)) {
                s7Var2.a();
                s7Var2.t(str, true, true);
            }
        }
        this.N.setColor(c(a));
    }

    public float getValue() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        RectF rectF = nm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.w) {
            canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), this.H);
        }
        boolean z = this.x;
        Paint paint = this.N;
        if (z) {
            if (this.f != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float f2 = this.e.f(false, f);
            if (f2 < 1.0f) {
                if (this.V == null || this.W != ((int) rectF.width())) {
                    Matrix matrix = this.V;
                    if (matrix == null) {
                        this.V = new Matrix();
                    } else {
                        matrix.reset();
                    }
                    Matrix matrix2 = this.V;
                    int width = (int) rectF.width();
                    this.W = width;
                    matrix2.postScale(width, 1.0f);
                    this.S.setLocalMatrix(this.V);
                }
                Paint paint2 = this.M;
                paint2.setAlpha((int) ((1.0f - f2) * 255.0f));
                canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), paint2);
            }
            if (this.f != null && this.a < 1.0f && f2 > 0.0f) {
                Paint paint3 = this.J;
                paint3.setAlpha((int) (f2 * 255.0f));
                canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), paint3);
            }
            canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), this.K);
            canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), this.L);
            paint.setColor(-1);
        } else {
            canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), this.I);
        }
        a(canvas);
        if (!this.P) {
            b(canvas, false);
        }
        if (this.a < 1.0f) {
            canvas.save();
            canvas.clipRect(getPaddingLeft(), getPaddingTop(), (((getWidth() - getPaddingLeft()) - getPaddingRight()) * this.a) + getPaddingLeft(), getHeight() - getPaddingBottom());
        }
        canvas.drawRoundRect(rectF, nm.M(this.s), nm.M(this.s), paint);
        a(canvas);
        if (!this.P) {
            b(canvas, true);
        }
        if (this.a < 1.0f) {
            canvas.restore();
        }
        if (this.P) {
            b(canvas, false);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int u0;
        int i5;
        Bitmap bitmap;
        super.onLayout(z, i, i2, i3, i4);
        int[] iArr = this.r;
        getLocationOnScreen(iArr);
        Matrix matrix = this.n;
        if (matrix != null) {
            matrix.reset();
            this.n.postScale(8.0f, 8.0f);
            this.n.postTranslate(-iArr[0], -iArr[1]);
            BitmapShader bitmapShader = this.h;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.n);
                invalidate();
            }
        }
        boolean z2 = this.R;
        ule uleVar = this.y;
        if (z2) {
            Drawable q0 = yle.q0();
            if (q0 instanceof ColorDrawable) {
                u0 = ((ColorDrawable) q0).getColor();
            } else {
                Pair pair = null;
                if (q0 instanceof bp7) {
                    bitmap = ((bp7) q0).h;
                } else if (q0 instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) q0).getBitmap();
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    int i6 = iArr[0];
                    Point point = nm.q;
                    int width = (int) ((i6 / point.x) * bitmap.getWidth());
                    int measuredWidth = (int) (((getMeasuredWidth() + i6) / point.x) * bitmap.getWidth());
                    int currentActionBarHeight = (int) ((((iArr[1] - nm.m) - a.getCurrentActionBarHeight()) / point.y) * bitmap.getHeight());
                    if (width >= 0 && width < bitmap.getWidth() && measuredWidth >= 0 && measuredWidth < bitmap.getWidth() && currentActionBarHeight >= 0 && currentActionBarHeight < bitmap.getHeight()) {
                        pair = new Pair(Integer.valueOf(bitmap.getPixel(width, currentActionBarHeight)), Integer.valueOf(bitmap.getPixel(measuredWidth, currentActionBarHeight)));
                    }
                }
                if (pair != null) {
                    u0 = ((Integer) pair.first).intValue();
                    i5 = ((Integer) pair.second).intValue();
                    if (this.S == null && this.T == u0 && this.U == i5) {
                        return;
                    }
                    this.T = u0;
                    this.U = i5;
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, i5}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    this.S = linearGradient;
                    this.M.setShader(linearGradient);
                }
                u0 = yle.q1(0.25f, yle.u0(yle.X5, uleVar));
            }
        } else {
            u0 = yle.u0(yle.X5, uleVar);
            if (!yle.I.o()) {
                u0 = yle.s(u0, yle.q1(0.18f, -16777216));
            }
        }
        i5 = u0;
        if (this.S == null) {
        }
        this.T = u0;
        this.U = i5;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, i5}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.S = linearGradient2;
        this.M.setShader(linearGradient2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (this.w) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingLeft() + getPaddingRight() + View.MeasureSpec.getSize(i), 1073741824);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + nm.M(44.0f), 1073741824));
        if (apa.o() >= 2 && tuh.e(256)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x && this.f == null && !this.d0 && z) {
            this.e0.run();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - getPaddingLeft();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j0 = true;
            this.g0 = x;
            this.h0 = this.a;
            this.i0 = System.currentTimeMillis();
            return true;
        }
        if (action == 2 || action == 1) {
            int i = 0;
            if (action == 1) {
                this.j0 = false;
                if (System.currentTimeMillis() - this.i0 < ViewConfiguration.getTapTimeout()) {
                    float paddingLeft = (x - getPaddingLeft()) / ((getWidth() - getPaddingLeft()) - getPaddingRight());
                    if (this.Q != null) {
                        while (true) {
                            float[] fArr = this.Q;
                            if (i >= fArr.length) {
                                break;
                            } else if (Math.abs(paddingLeft - fArr[i]) < 0.1f) {
                                paddingLeft = this.Q[i];
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    nbf nbfVar = this.b;
                    if (nbfVar != null) {
                        nbfVar.a(Float.valueOf(paddingLeft), Boolean.TRUE);
                        return true;
                    }
                }
            }
            float max = ((x - this.g0) / Math.max(1, (getWidth() - getPaddingLeft()) - getPaddingRight())) + this.h0;
            if (this.Q != null) {
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.Q;
                    if (i2 >= fArr2.length) {
                        break;
                    } else if (Math.abs(max - fArr2[i2]) < 0.05f) {
                        max = this.Q[i2];
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            boolean z = !this.j0;
            d(false, max);
            nbf nbfVar2 = this.b;
            if (nbfVar2 != null) {
                nbfVar2.a(Float.valueOf(this.a), Boolean.valueOf(z));
            }
        }
        return true;
    }

    @Override
    public void setBackgroundColor(int i) {
        boolean z;
        int i2;
        Paint paint = this.I;
        paint.setColor(i);
        if (nm.B(paint.getColor()) <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        int i3 = -16777216;
        if (z) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.c.u(i2);
        if (this.P) {
            i3 = -1;
        }
        this.d.u(i3);
    }

    public void setDrawBlur(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setDrawShadow(boolean z) {
        int i;
        this.w = z;
        if (z) {
            i = nm.M(8.0f);
        } else {
            i = 0;
        }
        setPadding(i, i, i, i);
        invalidate();
    }

    public void setOnValueChange(nbf nbfVar) {
        this.b = nbfVar;
    }

    public void setRoundRadiusDp(float f) {
        this.s = f;
        invalidate();
    }

    public void setStops(float[] fArr) {
        this.Q = fArr;
    }

    public void setTextColor(int i) {
        this.c0 = true;
        this.c.u(i);
        this.d.u(i);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z;
        int i;
        Paint paint = this.I;
        if (paint != null) {
            try {
                if (paint.getColor() == this.b0 && (u0 = yle.u0(yle.A8, this.y)) != this.b0) {
                    this.b0 = u0;
                    paint.setColor(u0);
                    if (nm.B(u0) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.P = z;
                    if (!this.c0) {
                        s7 s7Var = this.c;
                        int i2 = -16777216;
                        if (s7Var != null) {
                            if (z) {
                                i = -1;
                            } else {
                                i = -16777216;
                            }
                            s7Var.u(i);
                        }
                        s7 s7Var2 = this.d;
                        if (s7Var2 != null) {
                            if (this.P) {
                                i2 = -1;
                            }
                            s7Var2.u(i2);
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        Paint paint2 = this.N;
        if (paint2 != null) {
            paint2.setColor(c(this.a));
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
