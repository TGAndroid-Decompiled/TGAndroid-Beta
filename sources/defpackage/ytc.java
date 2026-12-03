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
public final class ytc extends View {
    public static int a2;
    public static int b2;
    public static float c2;
    public static long e2;
    public float A0;
    public String A1;
    public float B0;
    public int B1;
    public float C0;
    public boolean C1;
    public boolean D0;
    public boolean D1;
    public final LinearGradient E;
    public float E0;
    public long E1;
    public final Matrix F;
    public float F0;
    public long F1;
    public final Drawable G;
    public float G0;
    public StaticLayout G1;
    public final Drawable H;
    public float H0;
    public final ArrayList H1;
    public final String I;
    public float I0;
    public final Paint I1;
    public final String J;
    public float J0;
    public final Paint J1;
    public Drawable K;
    public float K0;
    private final Path K1;
    public final String L;
    public float L0;
    public final Paint L1;
    public final String M;
    public float M0;
    public final RectF M1;
    public String N;
    public boolean N0;
    public final Paint N1;
    public dy O;
    public boolean O0;
    private final Path O1;
    public final String P;
    public boolean P0;
    public final Paint P1;
    public String Q;
    public float Q0;
    public final Paint Q1;
    public float R;
    public float R0;
    public float R1;
    public float S;
    public boolean S0;
    public boolean S1;
    public final RectF T;
    public float T0;
    public float T1;
    public final RectF U;
    public long U0;
    public Paint U1;
    public final RectF V;
    public long V0;
    public Paint V1;
    public Drawable W;
    public float W0;
    public float W1;
    public boolean X0;
    public float Y0;
    public float Z0;
    public final vtc a;
    public Drawable a0;
    public float a1;
    public final rtb b;
    public boolean b0;
    public float b1;
    public final TextPaint c;
    public String[] c0;
    public boolean c1;
    public final TextPaint d;
    public boolean d0;
    public float d1;
    public final TextPaint e;
    public Paint e0;
    public float e1;
    public final Paint f;
    public Object f0;
    public int f1;
    public Object g0;
    public final RectF g1;
    public final Paint h;
    public float h0;
    public final RectF h1;
    public long i0;
    public final RectF i1;
    public boolean j0;
    public final RectF j1;
    public int k0;
    public final RectF k1;
    public int l0;
    public final RectF l1;
    public boolean m0;
    public float m1;
    public final Paint n;
    public String n0;
    public float n1;
    public StaticLayout o0;
    public int o1;
    public StaticLayout p0;
    public final float[] p1;
    public int q0;
    public final RectF q1;
    public int r;
    public final ArrayList r0;
    public float r1;
    public final Paint s;
    public boolean s0;
    public Drawable s1;
    public boolean t0;
    public float t1;
    public long u0;
    public float u1;
    public long v0;
    public float v1;
    public final Paint w;
    public long w0;
    public boolean w1;
    public final Paint x;
    public float x0;
    public boolean x1;
    public final Paint y;
    public float y0;
    public VelocityTracker y1;
    public float z0;
    public final int z1;
    public static final j63 X1 = new j63(0.4d, 0.0d, 0.2d, 1.0d);
    public static final j63 Y1 = j63.h;
    public static final j63 Z1 = new j63(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator d2 = new OvershootInterpolator(1.3f);

    static {
        new j63(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public ytc(Context context, rtb rtbVar, vtc vtcVar) {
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
        this.E = linearGradient;
        this.F = new Matrix();
        String M0 = of6.M0(2131744954, null);
        this.L = M0;
        this.M = M0;
        this.P = of6.M0(2131744973, null);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.h0 = -1.0f;
        this.l0 = -12939291;
        this.n0 = "";
        this.r0 = new ArrayList();
        this.D0 = true;
        this.J0 = -1.0f;
        this.K0 = -1.0f;
        this.M0 = -1.0f;
        this.T0 = -1.0f;
        this.X0 = true;
        this.c1 = true;
        this.d1 = 1.0f;
        this.f1 = -1;
        this.g1 = new RectF();
        this.h1 = new RectF();
        this.i1 = new RectF();
        this.j1 = new RectF();
        this.k1 = new RectF();
        this.l1 = new RectF();
        this.n1 = 1.0f;
        this.o1 = -1;
        this.p1 = new float[6];
        this.q1 = new RectF();
        this.B1 = -1;
        this.H1 = new ArrayList();
        this.I1 = new Paint(1);
        this.J1 = new Paint();
        this.K1 = new Path();
        this.L1 = new Paint(1);
        this.M1 = new RectF();
        this.N1 = new Paint(1);
        new Paint(1);
        this.O1 = new Path();
        this.P1 = new Paint(1);
        this.Q1 = new Paint(1);
        this.W1 = 1.0f;
        this.b = rtbVar;
        this.a = vtcVar;
        this.z1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(ol.M(21.0f));
        textPaint2.setTextSize(ol.M(21.0f));
        cn9.p(textPaint3, ol.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.G = context.getResources().getDrawable(2131232124).mutate();
        this.H = z00.e(context, 2131232714);
        this.I = of6.M0(2131751292, null);
        this.J = of6.M0(2131744927, null);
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
        return Math.max(ol.M(28.0f), (i - ol.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f2, float f3, float f4) {
        return ig4.A(1.0f, (float) Math.exp((-f2) / f4), f3 - f, f);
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
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.q0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(ol.M(4.0f), 1.0f).setIncludePad(false).build();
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
                    ue4.g(th, true);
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
        i(canvas, this.I, rectF.left + ol.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float f2 = rectF.right;
        int M = ol.M(8.0f) + ol.M(1.0f);
        float M2 = f2 - (ol.M(10.0f) + (ol.M(14.0f) + M));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M2, centerY - ol.M(9.0f), ol.O(1.0f) + M2, centerY + ol.M(9.0f), paint);
        if (this.K1.isEmpty()) {
            this.K1.moveTo(-ol.O(3.8f), ol.O(3.8f));
            this.K1.lineTo(0.0f, 0.0f);
            this.K1.lineTo(ol.O(3.8f), ol.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.L1;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ol.O(1.75f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f3 = f * 255.0f;
        int i2 = (int) f3;
        paint2.setAlpha(i2);
        float M3 = M2 + ol.M(1.0f) + ol.M(8.0f) + ol.M(7.0f);
        if (this.C1) {
            float M4 = ol.M(6.5f);
            Paint paint3 = this.Q1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(ol.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f3 * 0.9f));
            RectF rectF2 = ol.P;
            rectF2.set(M3 - M4, centerY - M4, M3 + M4, centerY + M4);
            canvas.drawArc(rectF2, (((float) (SystemClock.uptimeMillis() % 900)) / 900.0f) * 360.0f, 270.0f, false, paint3);
        } else if (this.K != null) {
            int M5 = ol.M(20.0f);
            Drawable drawable = this.K;
            float f4 = M5 / 2.0f;
            drawable.setBounds((int) (M3 - f4), (int) (centerY - f4), (int) (M3 + f4), (int) (centerY + f4));
            this.K.setAlpha(i2);
            this.K.draw(canvas);
        } else {
            canvas.save();
            canvas.translate(M3, (centerY - ol.O(1.9f)) - ol.O(0.4f));
            canvas.drawPath(this.K1, paint2);
            canvas.restore();
        }
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z, float f5) {
        Matrix matrix = this.F;
        matrix.reset();
        if (z) {
            matrix.setScale(1.0f, -(f4 - f2));
            matrix.postTranslate(0.0f, f4);
        } else {
            matrix.setScale(1.0f, f4 - f2);
            matrix.postTranslate(0.0f, f2);
        }
        this.E.setLocalMatrix(matrix);
        Paint paint = this.y;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void g(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        canvas.save();
        float height = rectF.height() / 2.0f;
        boolean z = this.j0;
        RectF rectF2 = this.h1;
        int i = -16777216;
        Paint paint = this.N1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.U1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.U1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.U1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f4 = 1.0f / f3;
                canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
                float f5 = 1.0f / this.W1;
                canvas.scale(f5, f5, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.U1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(on0.g(this.g0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(wtb.p1(f2 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(ol.O(0.66f));
            paint.setColor(wtb.p1(0.12f * f2, -1));
            RectF rectF3 = ol.P;
            rectF3.set(rectF);
            rectF3.inset(ol.O(0.33f), ol.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.P1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(ol.O(1.0f));
            int p1 = wtb.p1(0.19f * f2, -16777216);
            int i2 = 16777215 & p1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{p1, i2, i2, p1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-ol.O(0.5f), -ol.O(0.5f));
            canvas.drawRoundRect(rectF3, ol.O(0.5f) + height, ol.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.V1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.V1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.V1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f6 = 1.0f / f3;
                canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
                float f7 = 1.0f / this.W1;
                canvas.scale(f7, f7, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.V1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(on0.g(this.g0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(wtb.p1(0.62f * f2, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{wtb.p1(0.95f * f2, -1), wtb.p1(0.25f * f2, -1), wtb.p1(f2 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = ol.P;
            rectF4.set(rectF);
            rectF4.inset(ol.O(0.5f), ol.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(ol.O(0.66f));
            paint.setColor(wtb.p1(0.07f * f2, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-ol.O(0.33f), -ol.O(0.33f));
            canvas.drawRoundRect(rectF4, ol.O(0.33f) + height, ol.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            if (this.j0) {
                i = -1;
            }
            Paint paint6 = this.w;
            paint6.setColor(i);
            paint6.setAlpha((int) (20.4f * f * f2));
            canvas.drawRoundRect(rectF, height, height, paint6);
        }
        canvas.restore();
    }

    public final void h(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        float[] fArr;
        float f4;
        int i2;
        char c;
        float b;
        float interpolation;
        int i3;
        float f5;
        float f6;
        float f7;
        int i4 = 0;
        while (true) {
            fArr = this.p1;
            float f8 = 1.0f;
            if (i4 >= fArr.length) {
                break;
            }
            float f9 = fArr[i4];
            if (this.o1 == i4) {
                f7 = 40.0f;
            } else {
                f8 = 0.0f;
                f7 = 70.0f;
            }
            fArr[i4] = k(f9, f3, f8, f7);
            i4++;
        }
        float f10 = this.r1;
        if (this.K != null && !this.C1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        this.r1 = k(f10, f3, f4, 90.0f);
        String str = this.I;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.J);
        float c3 = c(i) - ol.M(2.0f);
        int M = ol.M(10.0f) + ol.M(14.0f) + ol.M(8.0f) + ol.M(1.0f);
        if (this.K != null) {
            i2 = ol.M(4.0f);
        } else {
            i2 = 0;
        }
        float f11 = M + i2;
        float M2 = ol.M(14.0f) + measureText + ol.M(12.0f);
        float f12 = this.R1;
        if (f12 > 0.0f) {
            M2 = k(f12, f3, M2, 110.0f);
        }
        this.R1 = M2;
        float f13 = f + f2;
        RectF rectF = this.k1;
        rectF.set(c3, f, M2 + c3, f13);
        float f14 = rectF.right;
        RectF rectF2 = this.l1;
        rectF2.set(f14, f, f11 + f14, f13);
        float f15 = rectF.left;
        float f16 = rectF2.right;
        RectF rectF3 = this.i1;
        rectF3.set(f15, f, f16, f13);
        RectF rectF4 = this.q1;
        rectF4.set(rectF3.right + ol.M(8.0f), f, rectF3.right + ol.M(8.0f) + f2, f13);
        float M3 = (((this.r1 * f2) + ol.M(8.0f)) * this.r1) + rectF3.right + ol.M(8.0f);
        RectF rectF5 = this.j1;
        rectF5.set(M3, f, measureText2 + M3 + ol.M(32.0f), f13);
        float f17 = rectF3.left;
        float f18 = rectF5.right;
        RectF rectF6 = this.h1;
        rectF6.set(f17, f, f18, f13);
        if (this.C0 > 0.001f) {
            if (z && this.V0 == 0) {
                this.V0 = SystemClock.uptimeMillis();
            }
            if (this.V0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b(((float) (SystemClock.uptimeMillis() - this.V0)) / 460.0f);
            }
            if (!this.s0) {
                interpolation = this.W0;
            } else {
                interpolation = d2.getInterpolation(b);
            }
            this.W0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.s0;
            float f19 = this.C0;
            if (z2) {
                f19 = b(f19 * 1.6f);
            }
            float b3 = f19 * b(this.W0 * 1.8f);
            float S1 = ol.S1(0.6f, 1.0f, this.e1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.m1);
            float S12 = ol.S1(0.6f, 1.0f, this.W0) * this.n1;
            canvas.scale(S12, S12, rectF6.left, rectF6.centerY());
            this.W1 = S12;
            if (this.j0) {
                i3 = -1;
            } else {
                i3 = this.k0;
            }
            int i5 = i3;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.S1) {
                float b4 = b(1.0f - (this.T1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i5, b4 * S1);
                }
                f5 = 2.0f;
                f6 = b3;
            } else {
                canvas.save();
                float f20 = 1.0f - (max * 0.05f);
                f5 = 2.0f;
                canvas.scale(f20, f20, rectF3.centerX(), rectF3.centerY());
                g(max, b3, f20, canvas, rectF3);
                f6 = b3;
                e(canvas, rectF3, i5, S1);
                canvas.restore();
            }
            if (this.r1 > 0.01f) {
                canvas.save();
                float S13 = ol.S1(0.6f, 1.0f, this.r1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(S13, S13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.r1 * f6, S13, canvas, rectF4);
                Drawable drawable = this.s1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(2131231006).mutate();
                    this.s1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                this.s1.setAlpha((int) (255.0f * S1 * this.r1));
                float M4 = ol.M(22.0f) / f5;
                this.s1.setBounds((int) (rectF4.centerX() - M4), (int) (rectF4.centerY() - M4), (int) (rectF4.centerX() + M4), (int) (rectF4.centerY() + M4));
                this.s1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f21 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f21, f21, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f6 * 1.0f, f21, canvas, rectF5);
            i(canvas, this.J, rectF5.left + ol.M(16.0f), rectF5.centerY(), i5, S1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f2, int i, float f3) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f3 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, wt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.W == null) {
            this.W = getContext().getResources().getDrawable(2131232202).mutate();
            this.a0 = getContext().getResources().getDrawable(2131232368).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.W;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.W.setAlpha(i2);
        int M = (int) (rectF.left + ol.M(10.0f));
        int M2 = (int) (centerY - ol.M(10.0f));
        this.W.setBounds(M, M2, ol.M(20.0f) + M, ol.M(20.0f) + M2);
        this.W.draw(canvas);
        float M3 = (((rectF.right - ol.M(9.0f)) - ol.M(20.0f)) - ol.M(8.0f)) - ol.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - ol.M(4.0f), rectF.bottom);
        String str = this.Q;
        if (str == null) {
            str = this.P;
        }
        i(canvas, str, rectF.left + ol.M(10.0f) + ol.M(20.0f) + ol.M(6.0f), centerY, i, ol.S1(0.5f, 1.0f, this.R) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - ol.M(9.0f), ol.O(1.0f) + M3, centerY + ol.M(9.0f), paint);
        this.a0.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.a0.setAlpha(i2);
        int M4 = (int) ((rectF.right - ol.M(9.0f)) - ol.M(10.0f));
        int i3 = (int) centerY;
        this.a0.setBounds(M4 - ol.M(10.0f), i3 - ol.M(10.0f), ol.M(10.0f) + M4, ol.M(10.0f) + i3);
        this.a0.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.W1;
        RectF rectF2 = this.h1;
        float centerY = rectF2.centerY();
        float f2 = rectF2.left;
        RectF rectF3 = this.i1;
        float A = ig4.A(rectF3.left, f2, f, f2);
        float A2 = ig4.A(rectF3.top, centerY, f, centerY);
        float f3 = this.m1;
        rectF.set(A, A2 + f3, ig4.A(rectF3.right, f2, f, f2), ((rectF3.bottom - centerY) * f) + centerY + f3);
    }

    public final void m() {
        ytc ytcVar;
        if (!this.s0) {
            if (getVisibility() != 0 && (ytcVar = this.a.h) != null) {
                ol.C2(ytcVar);
                ue4.b("VoiceLive: overlay removed");
                return;
            }
            return;
        }
        this.s0 = false;
        this.t0 = false;
        this.v0 = SystemClock.uptimeMillis();
        this.x0 = this.A0;
        this.y0 = this.B0;
        this.z0 = this.C0;
        this.o1 = -1;
        invalidate();
    }

    public final int n(float f, float f2) {
        float f3;
        float f4 = 0.7f;
        if (this.C0 >= 0.7f && this.W0 >= 0.7f) {
            float M = ol.M(4.0f);
            float f5 = f2 - this.m1;
            int i = 0;
            RectF[] rectFArr = {this.k1, this.j1, this.l1, this.q1};
            while (i < 4) {
                if (i != 3 || this.r1 >= f4) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.h1;
                    float f6 = rectF2.left;
                    float f7 = this.n1;
                    float f8 = ((rectF.left - f6) * f7) + f6;
                    float A = ig4.A(rectF.right, f6, f7, f6);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    float f9 = 0.0f;
                    if (i == 2) {
                        f3 = 0.0f;
                    } else {
                        f3 = M;
                    }
                    if (f < f8 - f3) {
                        continue;
                    } else {
                        if (i != 0) {
                            f9 = M;
                        }
                        if (f <= A + f9 && f5 >= centerY - M && f5 <= centerY2 + M) {
                            return i;
                        }
                    }
                }
                i++;
                f4 = 0.7f;
            }
        }
        return -1;
    }

    public final int o(float f, float f2) {
        if (this.B0 >= 0.7f) {
            RectF rectF = this.T;
            if (!rectF.isEmpty() && !this.b0) {
                float M = ol.M(4.0f);
                if (f2 >= rectF.top - M && f2 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    if (f >= this.V.left - ol.M(4.0f)) {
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
        VelocityTracker velocityTracker = this.y1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.y1 = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r73) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        String str;
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - ol.M(28.0f));
        if (c != this.q0 && c > 0) {
            this.q0 = c;
            this.R0 = 0.0f;
            this.Q0 = 0.0f;
            this.p0 = a(this.M, this.d);
            q();
        }
        this.f1 = -1;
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
            cn9.s(str, sb);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.s0) {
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
                    this.o1 = -1;
                    this.x1 = false;
                    this.w1 = false;
                    invalidate();
                    return true;
                }
                int i2 = this.o1;
                int i3 = this.z1;
                if (i2 >= 0) {
                    int o = o(x, y);
                    if (o < 0) {
                        o = n(x, y);
                    }
                    if (o != this.o1 && Math.hypot(x - this.t1, y - this.u1) > i3) {
                        this.o1 = -1;
                    }
                }
                if (this.w1) {
                    this.y1.addMovement(motionEvent);
                    if (!this.x1 && Math.abs(y - this.u1) > i3) {
                        this.x1 = true;
                        this.X0 = false;
                        this.v1 = y;
                    }
                    if (this.x1) {
                        this.F0 -= y - this.v1;
                        this.v1 = y;
                    }
                }
                invalidate();
                return true;
            }
            int i4 = this.o1;
            this.o1 = -1;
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
                    post(new mi7(this, i4, (byte) 29));
                }
            }
            if (this.w1 && this.x1 && (velocityTracker = this.y1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.y1.computeCurrentVelocity(1);
                this.G0 = -this.y1.getYVelocity();
            }
            this.x1 = false;
            this.w1 = false;
            invalidate();
            return true;
        }
        this.t1 = x;
        this.v1 = y;
        this.u1 = y;
        this.x1 = false;
        boolean isEmpty = this.n0.trim().isEmpty();
        int o3 = o(x, y);
        this.o1 = o3;
        if (o3 < 0) {
            if (!isEmpty) {
                i = n(x, y);
            }
            this.o1 = i;
            o3 = i;
        }
        if (o3 < 0 && this.g1.contains(x, y)) {
            z = true;
        }
        this.w1 = z;
        if (z) {
            VelocityTracker velocityTracker2 = this.y1;
            if (velocityTracker2 == null) {
                velocityTracker2 = VelocityTracker.obtain();
                this.y1 = velocityTracker2;
            }
            velocityTracker2.clear();
            this.y1.addMovement(motionEvent);
            this.G0 = 0.0f;
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.q0 <= 0) {
            return;
        }
        if (this.n0.isEmpty()) {
            this.o0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.n0);
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xtc xtcVar = (xtc) obj;
            int i2 = xtcVar.b;
            if (i2 > xtcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new hq3(xtcVar, (byte) 2), xtcVar.a, xtcVar.b, 65569);
            }
        }
        int i3 = this.B1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new ktc((byte) 1), this.B1, spannableString.length(), 33);
        }
        this.o0 = a(spannableString, this.c);
    }

    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.o0;
        this.G1 = staticLayout;
        this.F1 = uptimeMillis;
        int i = 1;
        if (this.S0) {
            this.P0 = true;
        }
        float f = this.K0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.L0 = f - this.F0;
        this.K0 = -1.0f;
        this.J0 = -1.0f;
        this.H0 = 0.0f;
        this.I0 = 0.0f;
        this.X0 = true;
        this.G0 = 0.0f;
        this.N0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = a2;
            float f2 = 0.45f;
            float f3 = 0.5f;
            int[] iArr = {i2, lo2.f(0.45f, i2, -1), lo2.f(0.5f, a2, -10493697), -1};
            int i3 = 0;
            while (i3 < this.G1.getLineCount()) {
                float lineLeft = this.G1.getLineLeft(i3);
                float lineRight = this.G1.getLineRight(i3);
                float lineTop = this.G1.getLineTop(i3);
                float lineBottom = this.G1.getLineBottom(i3);
                float f4 = lineRight - lineLeft;
                float f5 = f2;
                float f6 = f3;
                int min = (int) Math.min(140.0f, f4 / ol.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float e = np8.e(random, f4, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = z00.B(e, Math.max(i, this.q0), 520.0f, (float) uptimeMillis);
                    long j = uptimeMillis;
                    float f7 = (-((random.nextFloat() * ol.M(34.0f)) + ol.M(10.0f))) / 1000.0f;
                    float e3 = np8.e(random, 380.0f, 480.0f);
                    float e4 = cq1.e(0.75f, random.nextFloat(), ol.O(f5));
                    float[] fArr = new float[8];
                    fArr[0] = e;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = ((random.nextFloat() - f6) * ol.M(36.0f)) / 1000.0f;
                    fArr[3] = f7;
                    fArr[4] = B;
                    fArr[5] = e3;
                    fArr[6] = iArr[random.nextInt(4)];
                    fArr[7] = e4;
                    this.H1.add(fArr);
                    i4++;
                    i = i5;
                    uptimeMillis = j;
                    random = random;
                }
                i3++;
                f3 = f6;
                f2 = f5;
            }
        }
        long j2 = uptimeMillis;
        this.n0 = "";
        ArrayList arrayList = this.r0;
        arrayList.clear();
        this.D1 = i;
        setText(str);
        this.D1 = false;
        if (this.o0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                xtc xtcVar = (xtc) obj;
                if (xtcVar.a < this.n0.length()) {
                    xtcVar.c = j2 + (b((this.o0.getPrimaryHorizontal(Math.max(xtcVar.a, Math.min(xtcVar.b, this.n0.length()) - 1)) + ol.M(60.0f)) / my6.e(120.0f, this.q0, 1)) * 520.0f) + 60;
                    xtcVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.g0) != null) {
            on0.g(obj).discardDisplayList();
        }
        this.g0 = null;
        this.h0 = -1.0f;
    }

    public void setAccent(int i) {
        this.l0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.C1 == z) {
            return;
        }
        this.C1 = z;
        this.E1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.c0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.T1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.S1 = z;
        if (!z) {
            this.T1 = 0.0f;
            if (this.S0) {
                this.A1 = null;
            }
            String str = this.A1;
            if (str != null) {
                this.A1 = null;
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
        this.Q = charSequence2;
        if (this.B0 < 0.01f) {
            if (charSequence2 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.R = f;
            this.S = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.b0 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.a1 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.c1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.N)) {
            return;
        }
        this.N = str;
        if (str == null) {
            str = this.L;
        }
        dy dyVar = this.O;
        if (dyVar == null) {
            dy dyVar2 = new dy(this, this.d.getTextSize());
            this.O = dyVar2;
            dyVar2.i(str, false);
        } else {
            dyVar.i(str, true);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.S0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.K;
        if (drawable2 instanceof dm) {
            ((dm) drawable2).o(this);
        }
        this.K = drawable;
        if (drawable instanceof dm) {
            ((dm) drawable).b(this);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytc.t(int, java.lang.String):void");
    }
}
