package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Random;
public final class x9d extends View {
    public static int d2;
    public static int e2;
    public static float f2;
    public static long h2;
    public float A0;
    public boolean A1;
    public float B0;
    public VelocityTracker B1;
    public float C0;
    public final int C1;
    public float D0;
    public String D1;
    public float E0;
    public int E1;
    public float F0;
    public boolean F1;
    public boolean G0;
    public boolean G1;
    public final LinearGradient H;
    public float H0;
    public long H1;
    public final Matrix I;
    public float I0;
    public long I1;
    public final Drawable J;
    public float J0;
    public StaticLayout J1;
    public final Drawable K;
    public float K0;
    public final ArrayList K1;
    public final String L;
    public float L0;
    public final Paint L1;
    public final String M;
    public float M0;
    public final Paint M1;
    public Drawable N;
    public float N0;
    private final Path N1;
    public final String O;
    public float O0;
    public final Paint O1;
    public final String P;
    public float P0;
    public final RectF P1;
    public String Q;
    public boolean Q0;
    public final Paint Q1;
    public tz R;
    public boolean R0;
    private final Path R1;
    public final String S;
    public boolean S0;
    public final Paint S1;
    public String T;
    public float T0;
    public final Paint T1;
    public float U;
    public float U0;
    public float U1;
    public float V;
    public boolean V0;
    public boolean V1;
    public final RectF W;
    public float W0;
    public float W1;
    public long X0;
    public Paint X1;
    public long Y0;
    public Paint Y1;
    public float Z0;
    public float Z1;
    public final u9d a;
    public final RectF a0;
    public boolean a1;
    public final z6c b;
    public final RectF b0;
    public float b1;
    public final TextPaint c;
    public Drawable c0;
    public float c1;
    public final TextPaint d;
    public Drawable d0;
    public float d1;
    public final TextPaint e;
    public boolean e0;
    public float e1;
    public final Paint f;
    public String[] f0;
    public boolean f1;
    public boolean g0;
    public float g1;
    public final Paint h;
    public Paint h0;
    public float h1;
    public Object i0;
    public int i1;
    public Object j0;
    public final RectF j1;
    public float k0;
    public final RectF k1;
    public long l0;
    public final RectF l1;
    public boolean m0;
    public final RectF m1;
    public final Paint n;
    public int n0;
    public final RectF n1;
    public int o0;
    public final RectF o1;
    public boolean p0;
    public float p1;
    public String q0;
    public float q1;
    public int r;
    public StaticLayout r0;
    public int r1;
    public final Paint s;
    public StaticLayout s0;
    public final float[] s1;
    public int t0;
    public final RectF t1;
    public final ArrayList u0;
    public float u1;
    public boolean v0;
    public Drawable v1;
    public final Paint w;
    public boolean w0;
    public float w1;
    public final Paint x;
    public long x0;
    public float x1;
    public final Paint y;
    public long y0;
    public float y1;
    public long z0;
    public boolean z1;
    public static final k93 a2 = new k93(0.4d, 0.0d, 0.2d, 1.0d);
    public static final k93 b2 = k93.h;
    public static final k93 c2 = new k93(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator g2 = new OvershootInterpolator(1.3f);

    static {
        new k93(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public x9d(Context context, z6c z6cVar, u9d u9dVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint();
        this.h = new Paint(1);
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{-603979776, -1073741824, Integer.MIN_VALUE, 939524096, 201326592, 0}, new float[]{0.0f, 0.18f, 0.42f, 0.66f, 0.86f, 1.0f}, Shader.TileMode.CLAMP);
        this.H = linearGradient;
        this.I = new Matrix();
        String M0 = uo6.M0(2131744766, null);
        this.O = M0;
        this.P = M0;
        this.S = uo6.M0(2131744785, null);
        this.W = new RectF();
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.k0 = -1.0f;
        this.o0 = -12939291;
        this.q0 = "";
        this.u0 = new ArrayList();
        this.G0 = true;
        this.M0 = -1.0f;
        this.N0 = -1.0f;
        this.P0 = -1.0f;
        this.W0 = -1.0f;
        this.a1 = true;
        this.f1 = true;
        this.g1 = 1.0f;
        this.i1 = -1;
        this.j1 = new RectF();
        this.k1 = new RectF();
        this.l1 = new RectF();
        this.m1 = new RectF();
        this.n1 = new RectF();
        this.o1 = new RectF();
        this.q1 = 1.0f;
        this.r1 = -1;
        this.s1 = new float[6];
        this.t1 = new RectF();
        this.E1 = -1;
        this.K1 = new ArrayList();
        this.L1 = new Paint(1);
        this.M1 = new Paint();
        this.N1 = new Path();
        this.O1 = new Paint(1);
        this.P1 = new RectF();
        this.Q1 = new Paint(1);
        new Paint(1);
        this.R1 = new Path();
        this.S1 = new Paint(1);
        this.T1 = new Paint(1);
        this.Z1 = 1.0f;
        this.b = z6cVar;
        this.a = u9dVar;
        this.C1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(cn.M(21.0f));
        textPaint2.setTextSize(cn.M(21.0f));
        hd9.o(textPaint3, cn.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.J = context.getResources().getDrawable(2131232131).mutate();
        this.K = y50.e(context, 2131232725);
        this.L = uo6.M0(2131751258, null);
        this.M = uo6.M0(2131744737, null);
        setVisibility(8);
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float c(int i) {
        return Math.max(cn.M(28.0f), (i - cn.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f3, float f4, float f5) {
        return pl4.z(1.0f, (float) Math.exp((-f3) / f5), f4 - f, f);
    }

    public static String p(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(Character.toLowerCase(charAt));
            }
        }
        return sb.toString();
    }

    public final StaticLayout a(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.t0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(cn.M(4.0f), 1.0f).setIncludePad(false).build();
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (!(getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        int i = 0;
        while (i < indexOfChild) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f && childAt.getWidth() > 0 && childAt.getHeight() > 0 && !(childAt instanceof SurfaceView)) {
                int save = canvas.save();
                canvas.translate(childAt.getLeft(), childAt.getTop());
                Matrix matrix = childAt.getMatrix();
                if (!matrix.isIdentity()) {
                    canvas.concat(matrix);
                }
                if (childAt.getAlpha() < 0.99f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getWidth(), childAt.getHeight(), (int) (childAt.getAlpha() * 255.0f));
                } else {
                    canvas2 = canvas;
                }
                try {
                    childAt.draw(canvas2);
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                canvas2.restoreToCount(save);
            } else {
                canvas2 = canvas;
            }
            i++;
            canvas = canvas2;
        }
        canvas.restore();
    }

    public final void e(Canvas canvas, RectF rectF, int i, float f) {
        i(canvas, this.L, rectF.left + cn.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float f3 = rectF.right;
        int M = cn.M(8.0f) + cn.M(1.0f);
        float M2 = f3 - (cn.M(10.0f) + (cn.M(14.0f) + M));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M2, centerY - cn.M(9.0f), cn.O(1.0f) + M2, centerY + cn.M(9.0f), paint);
        if (this.N1.isEmpty()) {
            this.N1.moveTo(-cn.O(3.8f), cn.O(3.8f));
            this.N1.lineTo(0.0f, 0.0f);
            this.N1.lineTo(cn.O(3.8f), cn.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.O1;
        bs1.r(paint2, style, 1.75f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f4 = f * 255.0f;
        int i2 = (int) f4;
        paint2.setAlpha(i2);
        float M3 = M2 + cn.M(1.0f) + cn.M(8.0f) + cn.M(7.0f);
        if (this.F1) {
            float M4 = cn.M(6.5f);
            Paint paint3 = this.T1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(cn.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f4 * 0.9f));
            RectF rectF2 = cn.P;
            rectF2.set(M3 - M4, centerY - M4, M3 + M4, centerY + M4);
            canvas.drawArc(rectF2, (((float) (SystemClock.uptimeMillis() % 900)) / 900.0f) * 360.0f, 270.0f, false, paint3);
        } else if (this.N != null) {
            int M5 = cn.M(20.0f);
            Drawable drawable = this.N;
            float f5 = M5 / 2.0f;
            drawable.setBounds((int) (M3 - f5), (int) (centerY - f5), (int) (M3 + f5), (int) (centerY + f5));
            this.N.setAlpha(i2);
            this.N.draw(canvas);
        } else {
            canvas.save();
            canvas.translate(M3, (centerY - cn.O(1.9f)) - cn.O(0.4f));
            canvas.drawPath(this.N1, paint2);
            canvas.restore();
        }
    }

    public final void f(Canvas canvas, float f, float f3, float f4, float f5, boolean z, float f6) {
        Matrix matrix = this.I;
        matrix.reset();
        if (z) {
            matrix.setScale(1.0f, -(f5 - f3));
            matrix.postTranslate(0.0f, f5);
        } else {
            matrix.setScale(1.0f, f5 - f3);
            matrix.postTranslate(0.0f, f3);
        }
        this.H.setLocalMatrix(matrix);
        Paint paint = this.y;
        paint.setAlpha((int) (f6 * 255.0f));
        canvas.drawRect(f, f3, f4, f5, paint);
    }

    public final void g(float f, float f3, float f4, Canvas canvas, RectF rectF) {
        canvas.save();
        float height = rectF.height() / 2.0f;
        boolean z = this.m0;
        RectF rectF2 = this.k1;
        int i = -16777216;
        Paint paint = this.Q1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.j0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.X1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.X1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.X1.setAlpha((int) (255.0f * f3));
                canvas.save();
                this.R1.rewind();
                this.R1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.R1);
                float f5 = 1.0f / f4;
                canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                float f6 = 1.0f / this.Z1;
                canvas.scale(f6, f6, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.p1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.X1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(oo0.f(this.j0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(d7c.q1(f3 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(cn.O(0.66f));
            paint.setColor(d7c.q1(0.12f * f3, -1));
            RectF rectF3 = cn.P;
            rectF3.set(rectF);
            rectF3.inset(cn.O(0.33f), cn.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.S1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(cn.O(1.0f));
            int q1 = d7c.q1(0.19f * f3, -16777216);
            int i2 = 16777215 & q1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{q1, i2, i2, q1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-cn.O(0.5f), -cn.O(0.5f));
            canvas.drawRoundRect(rectF3, cn.O(0.5f) + height, cn.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.j0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.Y1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.Y1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.Y1.setAlpha((int) (255.0f * f3));
                canvas.save();
                this.R1.rewind();
                this.R1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.R1);
                float f7 = 1.0f / f4;
                canvas.scale(f7, f7, rectF.centerX(), rectF.centerY());
                float f8 = 1.0f / this.Z1;
                canvas.scale(f8, f8, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.p1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.Y1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(oo0.f(this.j0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(d7c.q1(0.62f * f3, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{d7c.q1(0.95f * f3, -1), d7c.q1(0.25f * f3, -1), d7c.q1(f3 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = cn.P;
            rectF4.set(rectF);
            rectF4.inset(cn.O(0.5f), cn.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(cn.O(0.66f));
            paint.setColor(d7c.q1(0.07f * f3, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-cn.O(0.33f), -cn.O(0.33f));
            canvas.drawRoundRect(rectF4, cn.O(0.33f) + height, cn.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            if (this.m0) {
                i = -1;
            }
            Paint paint6 = this.w;
            paint6.setColor(i);
            paint6.setAlpha((int) (20.4f * f * f3));
            canvas.drawRoundRect(rectF, height, height, paint6);
        }
        canvas.restore();
    }

    public final void h(float f, float f3, float f4, int i, Canvas canvas, boolean z) {
        float[] fArr;
        float f5;
        int i2;
        char c;
        float b;
        float interpolation;
        int i3;
        float f6;
        float f7;
        float f8;
        int i4 = 0;
        while (true) {
            fArr = this.s1;
            float f9 = 1.0f;
            if (i4 >= fArr.length) {
                break;
            }
            float f10 = fArr[i4];
            if (this.r1 == i4) {
                f8 = 40.0f;
            } else {
                f9 = 0.0f;
                f8 = 70.0f;
            }
            fArr[i4] = k(f10, f4, f9, f8);
            i4++;
        }
        float f11 = this.u1;
        if (this.N != null && !this.F1) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        this.u1 = k(f11, f4, f5, 90.0f);
        String str = this.L;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.M);
        float c3 = c(i) - cn.M(2.0f);
        int M = cn.M(10.0f) + cn.M(14.0f) + cn.M(8.0f) + cn.M(1.0f);
        if (this.N != null) {
            i2 = cn.M(4.0f);
        } else {
            i2 = 0;
        }
        float f12 = M + i2;
        float M2 = cn.M(14.0f) + measureText + cn.M(12.0f);
        float f13 = this.U1;
        if (f13 > 0.0f) {
            M2 = k(f13, f4, M2, 110.0f);
        }
        this.U1 = M2;
        float f14 = f + f3;
        RectF rectF = this.n1;
        rectF.set(c3, f, M2 + c3, f14);
        float f15 = rectF.right;
        RectF rectF2 = this.o1;
        rectF2.set(f15, f, f12 + f15, f14);
        float f16 = rectF.left;
        float f17 = rectF2.right;
        RectF rectF3 = this.l1;
        rectF3.set(f16, f, f17, f14);
        RectF rectF4 = this.t1;
        rectF4.set(rectF3.right + cn.M(8.0f), f, rectF3.right + cn.M(8.0f) + f3, f14);
        float M3 = (((this.u1 * f3) + cn.M(8.0f)) * this.u1) + rectF3.right + cn.M(8.0f);
        RectF rectF5 = this.m1;
        rectF5.set(M3, f, measureText2 + M3 + cn.M(32.0f), f14);
        float f18 = rectF3.left;
        float f19 = rectF5.right;
        RectF rectF6 = this.k1;
        rectF6.set(f18, f, f19, f14);
        if (this.F0 > 0.001f) {
            if (z && this.Y0 == 0) {
                this.Y0 = SystemClock.uptimeMillis();
            }
            if (this.Y0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b(((float) (SystemClock.uptimeMillis() - this.Y0)) / 460.0f);
            }
            if (!this.v0) {
                interpolation = this.Z0;
            } else {
                interpolation = g2.getInterpolation(b);
            }
            this.Z0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.v0;
            float f20 = this.F0;
            if (z2) {
                f20 = b(f20 * 1.6f);
            }
            float b3 = f20 * b(this.Z0 * 1.8f);
            float V1 = cn.V1(0.6f, 1.0f, this.h1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.p1);
            float V12 = cn.V1(0.6f, 1.0f, this.Z0) * this.q1;
            canvas.scale(V12, V12, rectF6.left, rectF6.centerY());
            this.Z1 = V12;
            if (this.m0) {
                i3 = -1;
            } else {
                i3 = this.n0;
            }
            int i5 = i3;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.V1) {
                float b4 = b(1.0f - (this.W1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i5, b4 * V1);
                }
                f6 = 2.0f;
                f7 = b3;
            } else {
                canvas.save();
                float f21 = 1.0f - (max * 0.05f);
                f6 = 2.0f;
                canvas.scale(f21, f21, rectF3.centerX(), rectF3.centerY());
                g(max, b3, f21, canvas, rectF3);
                f7 = b3;
                e(canvas, rectF3, i5, V1);
                canvas.restore();
            }
            if (this.u1 > 0.01f) {
                canvas.save();
                float V13 = cn.V1(0.6f, 1.0f, this.u1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(V13, V13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.u1 * f7, V13, canvas, rectF4);
                Drawable drawable = this.v1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(2131231007).mutate();
                    this.v1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                this.v1.setAlpha((int) (255.0f * V1 * this.u1));
                float M4 = cn.M(22.0f) / f6;
                this.v1.setBounds((int) (rectF4.centerX() - M4), (int) (rectF4.centerY() - M4), (int) (rectF4.centerX() + M4), (int) (rectF4.centerY() + M4));
                this.v1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f22 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f22, f22, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f7 * 1.0f, f22, canvas, rectF5);
            i(canvas, this.M, rectF5.left + cn.M(16.0f), rectF5.centerY(), i5, V1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f3, int i, float f4) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f4 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, yw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.c0 == null) {
            this.c0 = getContext().getResources().getDrawable(2131232209).mutate();
            this.d0 = getContext().getResources().getDrawable(2131232375).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.c0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.c0.setAlpha(i2);
        int M = (int) (rectF.left + cn.M(10.0f));
        int M2 = (int) (centerY - cn.M(10.0f));
        this.c0.setBounds(M, M2, cn.M(20.0f) + M, cn.M(20.0f) + M2);
        this.c0.draw(canvas);
        float M3 = (((rectF.right - cn.M(9.0f)) - cn.M(20.0f)) - cn.M(8.0f)) - cn.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - cn.M(4.0f), rectF.bottom);
        String str = this.T;
        if (str == null) {
            str = this.S;
        }
        i(canvas, str, rectF.left + cn.M(10.0f) + cn.M(20.0f) + cn.M(6.0f), centerY, i, cn.V1(0.5f, 1.0f, this.U) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - cn.M(9.0f), cn.O(1.0f) + M3, centerY + cn.M(9.0f), paint);
        this.d0.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.d0.setAlpha(i2);
        int M4 = (int) ((rectF.right - cn.M(9.0f)) - cn.M(10.0f));
        int i3 = (int) centerY;
        this.d0.setBounds(M4 - cn.M(10.0f), i3 - cn.M(10.0f), cn.M(10.0f) + M4, cn.M(10.0f) + i3);
        this.d0.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.Z1;
        RectF rectF2 = this.k1;
        float centerY = rectF2.centerY();
        float f3 = rectF2.left;
        RectF rectF3 = this.l1;
        float z = pl4.z(rectF3.left, f3, f, f3);
        float z2 = pl4.z(rectF3.top, centerY, f, centerY);
        float f4 = this.p1;
        rectF.set(z, z2 + f4, pl4.z(rectF3.right, f3, f, f3), ((rectF3.bottom - centerY) * f) + centerY + f4);
    }

    public final void m() {
        x9d x9dVar;
        if (!this.v0) {
            if (getVisibility() != 0 && (x9dVar = this.a.h) != null) {
                cn.F2(x9dVar);
                rk4.b("VoiceLive: overlay removed");
                return;
            }
            return;
        }
        this.v0 = false;
        this.w0 = false;
        this.y0 = SystemClock.uptimeMillis();
        this.A0 = this.D0;
        this.B0 = this.E0;
        this.C0 = this.F0;
        this.r1 = -1;
        invalidate();
    }

    public final int n(float f, float f3) {
        float f4;
        float f5 = 0.7f;
        if (this.F0 >= 0.7f && this.Z0 >= 0.7f) {
            float M = cn.M(4.0f);
            float f6 = f3 - this.p1;
            int i = 0;
            RectF[] rectFArr = {this.n1, this.m1, this.o1, this.t1};
            while (i < 4) {
                if (i != 3 || this.u1 >= f5) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.k1;
                    float f7 = rectF2.left;
                    float f8 = this.q1;
                    float f9 = ((rectF.left - f7) * f8) + f7;
                    float z = pl4.z(rectF.right, f7, f8, f7);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.q1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.q1) + rectF2.centerY();
                    float f10 = 0.0f;
                    if (i == 2) {
                        f4 = 0.0f;
                    } else {
                        f4 = M;
                    }
                    if (f < f9 - f4) {
                        continue;
                    } else {
                        if (i != 0) {
                            f10 = M;
                        }
                        if (f <= z + f10 && f6 >= centerY - M && f6 <= centerY2 + M) {
                            return i;
                        }
                    }
                }
                i++;
                f5 = 0.7f;
            }
        }
        return -1;
    }

    public final int o(float f, float f3) {
        if (this.E0 >= 0.7f) {
            RectF rectF = this.W;
            if (!rectF.isEmpty() && !this.e0) {
                float M = cn.M(4.0f);
                if (f3 >= rectF.top - M && f3 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    if (f >= this.b0.left - cn.M(4.0f)) {
                        return 5;
                    }
                    return 4;
                }
            }
        }
        return -1;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
        VelocityTracker velocityTracker = this.B1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.B1 = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r73) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        String str;
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - cn.M(28.0f));
        if (c != this.t0 && c > 0) {
            this.t0 = c;
            this.U0 = 0.0f;
            this.T0 = 0.0f;
            this.s0 = a(this.P, this.d);
            q();
        }
        this.i1 = -1;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            StringBuilder sb = new StringBuilder("VoiceLive: overlay bounds top=");
            sb.append(getTop());
            sb.append(" h=");
            sb.append(i2);
            sb.append(" parent h=");
            sb.append(view.getHeight());
            if (getTop() == 0 && i2 == view.getHeight()) {
                str = " (full-screen ok)";
            } else {
                str = "  ← NOT full-screen: a strip stays unblurred";
            }
            hd9.r(str, sb);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.v0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        int i = -1;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return true;
                    }
                    this.r1 = -1;
                    this.A1 = false;
                    this.z1 = false;
                    invalidate();
                    return true;
                }
                int i2 = this.r1;
                int i3 = this.C1;
                if (i2 >= 0) {
                    int o = o(x, y);
                    if (o < 0) {
                        o = n(x, y);
                    }
                    if (o != this.r1 && Math.hypot(x - this.w1, y - this.x1) > i3) {
                        this.r1 = -1;
                    }
                }
                if (this.z1) {
                    this.B1.addMovement(motionEvent);
                    if (!this.A1 && Math.abs(y - this.x1) > i3) {
                        this.A1 = true;
                        this.a1 = false;
                        this.y1 = y;
                    }
                    if (this.A1) {
                        this.I0 -= y - this.y1;
                        this.y1 = y;
                    }
                }
                invalidate();
                return true;
            }
            int i4 = this.r1;
            this.r1 = -1;
            if (i4 >= 0) {
                int o2 = o(x, y);
                if (o2 < 0) {
                    o2 = n(x, y);
                }
                if (o2 == i4) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    post(new twc(this, i4, (byte) 3));
                }
            }
            if (this.z1 && this.A1 && (velocityTracker = this.B1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.B1.computeCurrentVelocity(1);
                this.J0 = -this.B1.getYVelocity();
            }
            this.A1 = false;
            this.z1 = false;
            invalidate();
            return true;
        }
        this.w1 = x;
        this.y1 = y;
        this.x1 = y;
        this.A1 = false;
        boolean isEmpty = this.q0.trim().isEmpty();
        int o3 = o(x, y);
        this.r1 = o3;
        if (o3 < 0) {
            if (!isEmpty) {
                i = n(x, y);
            }
            this.r1 = i;
            o3 = i;
        }
        if (o3 < 0 && this.j1.contains(x, y)) {
            z = true;
        }
        this.z1 = z;
        if (z) {
            VelocityTracker velocityTracker2 = this.B1;
            if (velocityTracker2 == null) {
                velocityTracker2 = VelocityTracker.obtain();
                this.B1 = velocityTracker2;
            }
            velocityTracker2.clear();
            this.B1.addMovement(motionEvent);
            this.J0 = 0.0f;
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.t0 <= 0) {
            return;
        }
        if (this.q0.isEmpty()) {
            this.r0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.q0);
        ArrayList arrayList = this.u0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w9d w9dVar = (w9d) obj;
            int i2 = w9dVar.b;
            if (i2 > w9dVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new zu3(w9dVar, (byte) 2), w9dVar.a, w9dVar.b, 65569);
            }
        }
        int i3 = this.E1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new g9d((byte) 1), this.E1, spannableString.length(), 33);
        }
        this.r0 = a(spannableString, this.c);
    }

    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.r0;
        this.J1 = staticLayout;
        this.I1 = uptimeMillis;
        int i = 1;
        if (this.V0) {
            this.S0 = true;
        }
        float f = this.N0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.O0 = f - this.I0;
        this.N0 = -1.0f;
        this.M0 = -1.0f;
        this.K0 = 0.0f;
        this.L0 = 0.0f;
        this.a1 = true;
        this.J0 = 0.0f;
        this.Q0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = d2;
            float f3 = 0.45f;
            float f4 = 0.5f;
            int[] iArr = {i2, mr2.f(0.45f, i2, -1), mr2.f(0.5f, d2, -10493697), -1};
            int i3 = 0;
            while (i3 < this.J1.getLineCount()) {
                float lineLeft = this.J1.getLineLeft(i3);
                float lineRight = this.J1.getLineRight(i3);
                float lineTop = this.J1.getLineTop(i3);
                float lineBottom = this.J1.getLineBottom(i3);
                float f5 = lineRight - lineLeft;
                float f6 = f3;
                float f7 = f4;
                int min = (int) Math.min(140.0f, f5 / cn.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float f8 = k09.f(random, f5, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = y50.B(f8, Math.max(i, this.t0), 520.0f, (float) uptimeMillis);
                    long j = uptimeMillis;
                    float f9 = (-((random.nextFloat() * cn.M(34.0f)) + cn.M(10.0f))) / 1000.0f;
                    float f10 = k09.f(random, 380.0f, 480.0f);
                    float e = bs1.e(0.75f, random.nextFloat(), cn.O(f6));
                    float[] fArr = new float[8];
                    fArr[0] = f8;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = ((random.nextFloat() - f7) * cn.M(36.0f)) / 1000.0f;
                    fArr[3] = f9;
                    fArr[4] = B;
                    fArr[5] = f10;
                    fArr[6] = iArr[random.nextInt(4)];
                    fArr[7] = e;
                    this.K1.add(fArr);
                    i4++;
                    i = i5;
                    uptimeMillis = j;
                    random = random;
                }
                i3++;
                f4 = f7;
                f3 = f6;
            }
        }
        long j2 = uptimeMillis;
        this.q0 = "";
        ArrayList arrayList = this.u0;
        arrayList.clear();
        this.G1 = i;
        setText(str);
        this.G1 = false;
        if (this.r0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                w9d w9dVar = (w9d) obj;
                if (w9dVar.a < this.q0.length()) {
                    w9dVar.c = j2 + (b((this.r0.getPrimaryHorizontal(Math.max(w9dVar.a, Math.min(w9dVar.b, this.q0.length()) - 1)) + cn.M(60.0f)) / jz6.d(120.0f, this.t0, 1)) * 520.0f) + 60;
                    w9dVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.j0) != null) {
            oo0.f(obj).discardDisplayList();
        }
        this.j0 = null;
        this.k0 = -1.0f;
    }

    public void setAccent(int i) {
        this.o0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.F1 == z) {
            return;
        }
        this.F1 = z;
        this.H1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.f0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.W1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.V1 = z;
        if (!z) {
            this.W1 = 0.0f;
            if (this.V0) {
                this.D1 = null;
            }
            String str = this.D1;
            if (str != null) {
                this.D1 = null;
                setText(str);
            }
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2;
        float f;
        if (charSequence == null) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence.toString();
        }
        this.T = charSequence2;
        if (this.E0 < 0.01f) {
            if (charSequence2 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.U = f;
            this.V = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.e0 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.d1 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.f1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.Q)) {
            return;
        }
        this.Q = str;
        if (str == null) {
            str = this.O;
        }
        tz tzVar = this.R;
        if (tzVar == null) {
            tz tzVar2 = new tz(this, this.d.getTextSize());
            this.R = tzVar2;
            tzVar2.j(str, false);
        } else {
            tzVar.j(str, true);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.V0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.N;
        if (drawable2 instanceof rn) {
            ((rn) drawable2).o(this);
        }
        this.N = drawable;
        if (drawable instanceof rn) {
            ((rn) drawable).b(this);
        }
        invalidate();
    }

    public void setStyleLabel(String str) {
        invalidate();
    }

    public void setText(String str) {
        t(-1, str);
    }

    public final void t(int r21, java.lang.String r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9d.t(int, java.lang.String):void");
    }
}
