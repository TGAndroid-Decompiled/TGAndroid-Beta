package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class xo3 extends FrameLayout {
    public static TextPaint K0;
    public static Paint L0;
    public boolean A0;
    public float B0;
    public final lm C0;
    public final lm D0;
    public final Paint E;
    public final lm E0;
    public final Paint F;
    public String[] F0;
    public final Paint G;
    public final lm G0;
    private final Path H;
    public ny4 H0;
    public ul0 I;
    public final lm I0;
    public ul0 J;
    public ul0 K;
    public ul0 L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final int[] S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final lm W;
    public final ho3 a;
    public final lm a0;
    public final vsb b;
    public final lm b0;
    public final View c;
    public final lm c0;
    public final View d;
    public final lm d0;
    public final gc e;
    public final lm e0;
    public final Drawable f;
    public final lm f0;
    public int g0;
    public final Drawable h;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final Drawable n;
    public boolean n0;
    public final RectF o0;
    public float p0;
    private final Path q0;
    public final Drawable r;
    public boolean r0;
    public final gn s;
    public final lm s0;
    public final Paint t0;
    public long u0;
    public final lm v0;
    public final Paint w;
    public final String w0;
    public final Paint x;
    public final gn x0;
    public final Paint y;
    public boolean y0;
    public boolean z0;
    public static final q53 J0 = new q53(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF M0 = new RectF();
    public static final float N0 = gl.M(36.0f);
    public static final float O0 = gl.M(8.0f);

    public xo3(Context context, vsb vsbVar, ho3 ho3Var) {
        super(context);
        this.w = new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.E = new Paint(1);
        new Paint(1);
        this.F = new Paint(1);
        Paint paint2 = new Paint(1);
        this.G = paint2;
        Path path = new Path();
        this.H = path;
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new int[2];
        this.W = new lm(this, 0L, 280L, new q53(0.0f, 0.0f, 1.0f, 1.0f));
        q53 q53Var = q53.h;
        this.a0 = new lm(this, 0L, 240L, q53Var);
        q53 q53Var2 = J0;
        this.b0 = new lm(this, 0L, 460L, q53Var2);
        q53 q53Var3 = q53.g;
        this.c0 = new lm(this, 0L, 260L, q53Var3);
        this.d0 = new lm(this, 0L, 160L, q53Var);
        this.e0 = new lm(this, 0L, 160L, q53Var);
        this.f0 = new lm(this, 0L, 160L, q53Var);
        this.g0 = -1;
        this.o0 = new RectF();
        this.p0 = -1.0f;
        this.q0 = new Path();
        this.s0 = new lm(this, 0L, 300L, q53Var);
        this.t0 = new Paint(1);
        this.v0 = new lm(this, 0L, 260L, q53Var3);
        String M02 = ue6.M0(2131744978, null);
        this.w0 = M02;
        this.z0 = true;
        this.C0 = new lm(this, 0L, 380L, q53Var2);
        this.D0 = new lm(this, 0L, 260L, q53Var3);
        this.E0 = new lm(this, 0L, 260L, q53Var3);
        this.G0 = new lm(this, 0L, 160L, q53Var);
        this.I0 = new lm(this, 0L, 300L, q53Var);
        this.a = ho3Var;
        this.b = vsbVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(gl.M(10.0f), gl.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(gl.M(10.0f), gl.M(10.0f)));
        gc gcVar = new gc(context);
        this.e = gcVar;
        gcVar.setCallback(this);
        this.f = context.getResources().getDrawable(2131230874).mutate();
        this.h = m00.e(context, 2131231006);
        this.n = m00.e(context, 2131232368);
        this.r = m00.e(context, 2131232202);
        gn gnVar = new gn(false, false, false);
        this.s = gnVar;
        gnVar.n(0.33f, 260L, q53Var3);
        gnVar.A = true;
        gnVar.w(gl.M(15.0f));
        gnVar.x(gl.o());
        gnVar.setCallback(this);
        gnVar.t(ue6.M0(2131744971, null), false, true);
        gn gnVar2 = new gn(false, false, false);
        this.x0 = gnVar2;
        gnVar2.n(0.33f, 260L, q53Var3);
        gnVar2.w(gl.M(15.0f));
        gnVar2.x(gl.o());
        gnVar2.setCallback(this);
        gnVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(gl.O(1.75f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-gl.O(3.8f), gl.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(gl.O(3.8f), gl.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(gl.O(0.66f));
        f();
    }

    public static void b(Canvas canvas, String[] strArr, float f, float f2, int i, boolean z, float f3) {
        int i2;
        Paint paint;
        int i3;
        Paint paint2;
        if (strArr != null && strArr.length != 0) {
            float f4 = 0.0f;
            if (f3 > 0.0f) {
                if (K0 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    K0 = textPaint;
                    textPaint.setTypeface(Typeface.MONOSPACE);
                    L0 = new Paint(1);
                }
                K0.setTextSize(gl.M(12.0f));
                K0.setColor(i);
                K0.setAlpha((int) (255.0f * f3));
                for (String str : strArr) {
                    f4 = Math.max(f4, K0.measureText(str));
                }
                float M = gl.M(16.0f);
                float M2 = gl.M(12.0f);
                float M3 = gl.M(8.0f);
                float M4 = gl.M(14.0f);
                float i4 = et2.i(M2, 2.0f, f, f4);
                RectF rectF = M0;
                rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i4, f2);
                L0.setStyle(Paint.Style.FILL);
                Paint paint3 = L0;
                if (z) {
                    i2 = -265934287;
                } else {
                    i2 = -167772161;
                }
                paint3.setColor(i2);
                L0.setAlpha((int) (paint.getAlpha() * f3));
                canvas.drawRoundRect(rectF, M4, M4, L0);
                L0.setStyle(Paint.Style.STROKE);
                L0.setStrokeWidth(gl.O(0.66f));
                Paint paint4 = L0;
                if (z) {
                    i3 = 654311423;
                } else {
                    i3 = 335544320;
                }
                paint4.setColor(i3);
                L0.setAlpha((int) (paint2.getAlpha() * f3));
                canvas.drawRoundRect(rectF, M4, M4, L0);
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    canvas.drawText(strArr[i5], rectF.left + M2, (i5 * M) + rectF.top + M3 + gl.M(12.0f), K0);
                }
            }
        }
    }

    public final void a() {
        ny4 ny4Var = this.H0;
        if (ny4Var != null && !ny4Var.O) {
            ny4Var.c(null);
            invalidate();
        }
    }

    public final void c(Canvas canvas, ul0 ul0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (ul0Var != null) {
            if (ul0Var == this.I && Math.abs(this.p0 - height) > 0.5f) {
                this.p0 = height;
                ul0Var.s(height);
            }
            ul0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            ul0Var.setAlpha((int) (f * 255.0f));
            ul0Var.draw(canvas);
            return;
        }
        Paint paint = this.y;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawRoundRect(rectF, height, height, paint);
        Paint paint2 = this.w;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, height, height, paint2);
        paint2.setAlpha(alpha);
        Paint paint3 = this.x;
        int alpha2 = paint3.getAlpha();
        paint3.setAlpha((int) (alpha2 * f));
        canvas.drawRoundRect(rectF, height, height, paint3);
        paint3.setAlpha(alpha2);
    }

    public final int d(float f, float f2) {
        float M = gl.M(4.0f);
        if (this.y0 && this.C0.c > 0.7f) {
            RectF rectF = this.P;
            if (!rectF.isEmpty() && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                RectF rectF2 = this.R;
                int i = (f > (rectF2.left - M) ? 1 : (f == (rectF2.left - M) ? 0 : -1));
                float f3 = O0;
                if (i >= 0) {
                    if (f < (f3 / 2.0f) + rectF2.right) {
                        return 3;
                    }
                }
                if (f >= rectF.left - (f3 / 2.0f) && f <= rectF.right + M) {
                    return 4;
                }
            }
        }
        if (this.T && this.W.c >= 0.7f) {
            RectF rectF3 = this.O;
            if (!rectF3.isEmpty() && f >= rectF3.left - M && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                return 2;
            }
            RectF rectF4 = this.N;
            if (!rectF4.isEmpty() && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M && f >= rectF4.left - M && f <= rectF4.right + M) {
                RectF rectF5 = this.Q;
                if (!rectF5.isEmpty() && rectF5.contains(f, Math.max(rectF4.top, Math.min(rectF4.bottom - 1.0f, f2)))) {
                    return 1;
                }
                return 0;
            }
        }
        return -1;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int[] iArr;
        boolean z;
        gn gnVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        boolean z4;
        boolean z5;
        float f4;
        float f5;
        int i;
        gn gnVar2;
        float f6;
        float f7;
        float f8;
        boolean z6;
        boolean z7;
        float f9;
        RectF rectF2;
        float f10;
        float S1;
        float min;
        float f11;
        float f12;
        float f13;
        RectF rectF3;
        RectF rectF4;
        float f14;
        float f15;
        boolean z8;
        float f16;
        int M;
        long j;
        Canvas canvas2 = canvas;
        boolean z9 = this.T;
        lm lmVar = this.W;
        float d = lmVar.d(z9);
        float d2 = this.a0.d(!this.T);
        if (!this.T) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (!this.T && d2 >= 1.0f) {
            lmVar.e(true, 0.0f);
            f = 0.0f;
        } else {
            f = d;
        }
        float d3 = this.C0.d(this.y0);
        int M2 = gl.M(18.0f) + gl.M(12.0f);
        gn gnVar3 = this.x0;
        float M3 = gl.M(6.0f) + M2 + gnVar3.d + gl.M(8.0f) + gl.M(8.0f) + gl.M(13.0f);
        boolean z10 = this.z0;
        lm lmVar2 = this.D0;
        if (z10) {
            this.z0 = false;
            lmVar2.e(true, M3);
        }
        this.B0 = lmVar2.e(false, M3);
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF5 = this.M;
        if ((i2 <= 0 && d3 <= 0.0f) || !this.a.p(rectF5)) {
            z = false;
        } else {
            getLocationInWindow(this.S);
            rectF5.offset(-iArr[0], -iArr[1]);
            z = true;
        }
        float f17 = O0;
        float f18 = N0;
        RectF rectF6 = this.N;
        RectF rectF7 = this.O;
        Paint paint2 = this.G;
        if (i2 > 0 && z) {
            boolean z11 = this.T;
            float M4 = gl.M(36.0f);
            f3 = 2.0f;
            float d4 = this.v0.d(this.V);
            gn gnVar4 = this.s;
            float f19 = gnVar4.d;
            TextPaint textPaint = gnVar4.a;
            float M5 = gl.M(16.0f);
            if (this.V) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            float f20 = (M5 * f4) + f19;
            float d5 = this.s0.d(this.r0);
            float M6 = gl.M(6.0f) + gl.M(24.0f) + gl.M(12.0f) + f20 + gl.M(12.0f);
            if (this.r0) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            int M7 = gl.M(1.0f);
            int M8 = gl.M(14.0f);
            float M9 = ((1.0f - f5) * (gl.M(10.0f) + M8 + gl.M(8.0f) + M7)) + M6;
            if (this.r0) {
                i = gl.M(4.0f);
            } else {
                i = 0;
            }
            float f21 = M9 + i;
            boolean z12 = this.n0;
            lm lmVar3 = this.c0;
            if (z12) {
                gnVar2 = gnVar3;
                this.n0 = false;
                lmVar3.e(true, f21);
            } else {
                gnVar2 = gnVar3;
            }
            float e = lmVar3.e(false, f21);
            float M10 = rectF5.left + gl.M(2.0f);
            if (this.y0) {
                f6 = e;
                f7 = f18 + f17 + this.B0 + f17;
            } else {
                f6 = e;
                f7 = 0.0f;
            }
            float f22 = M10 + f7;
            float M11 = rectF5.top - gl.M(8.0f);
            rectF6.set(f22, M11 - M4, f22 + f6, M11);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) <= 1.0f && Math.abs(view.getTop() - rectF6.top) <= 1.0f && Math.abs(view.getWidth() - rectF6.width()) <= 1.0f && view.getHeight() == ((int) M4)) {
                f8 = M4;
            } else {
                f8 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            }
            ny4 ny4Var = this.H0;
            if (ny4Var != null && !ny4Var.O) {
                z6 = true;
            } else {
                z6 = false;
            }
            float d6 = this.I0.d(z6);
            int i3 = this.g0;
            if (i3 != 0 && i3 != 1) {
                z7 = false;
            } else {
                z7 = true;
            }
            float d7 = this.d0.d(z7);
            RectF rectF8 = this.o0;
            if (z11 && f < 1.0f) {
                float max = Math.max(0.0f, f);
                float f23 = 1.0f - max;
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f23) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f8;
                float max2 = Math.max(sin, gl.S1(f8 * 0.62f, rectF6.width(), 1.0f - ((float) Math.pow(f23, 3.0d))));
                float f24 = rectF6.left;
                float f25 = rectF6.bottom;
                f9 = d7;
                rectF2 = rectF8;
                rectF2.set(f24, f25 - sin, max2 + f24, f25);
                f10 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                S1 = 1.0f;
                f11 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            } else {
                f9 = d7;
                rectF2 = rectF8;
                f10 = 1.0f;
                rectF2.set(rectF6);
                if (z11) {
                    S1 = 1.0f;
                } else {
                    S1 = gl.S1(0.85f, 1.0f, f);
                }
                min = Math.min(1.0f, f) * 1.0f;
                f11 = min;
            }
            canvas2.save();
            float f26 = (f10 - (f9 * 0.04f)) * S1;
            float f27 = f10;
            canvas2.scale(f26, f26, rectF6.left + gl.M(18.0f), rectF6.bottom);
            if (z11 && f < f27 && rectF2.width() > 0.0f) {
                c(canvas2, this.I, rectF2, min);
                RectF rectF9 = rectF2;
                f12 = d4;
                gnVar = gnVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f13 = f;
                rectF4 = rectF7;
                r15.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.i0, min * this.m0, this.l0);
                this.q0.rewind();
                this.q0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.q0);
                canvas2 = canvas;
            } else {
                float f28 = min;
                f12 = d4;
                f13 = f;
                gnVar = gnVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.I, rectF3, f28);
                canvas2 = canvas;
                r15.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.i0, this.m0 * f28, this.l0);
            }
            if (f11 > 0.0f) {
                float M12 = rectF3.left + gl.M(12.0f);
                float centerY = rectF3.centerY();
                int i4 = (int) (f11 * 255.0f);
                if (d5 < 1.0f) {
                    f14 = 0.01f;
                    gc gcVar = this.e;
                    gcVar.setAlpha((int) (i4 * (1.0f - d5)));
                    canvas2.save();
                    float S12 = gl.S1(1.0f, 0.6f, d5);
                    canvas2.scale(S12, S12, gl.M(12.0f) + M12, centerY);
                    f15 = 0.4f;
                    gcVar.setBounds((int) M12, (int) (centerY - gl.M(12.0f)), (int) (gl.M(24.0f) + M12), (int) (gl.M(12.0f) + centerY));
                    gcVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f14 = 0.01f;
                    f15 = 0.4f;
                }
                if (d5 > 0.0f) {
                    int i5 = this.j0;
                    Paint paint3 = this.t0;
                    paint3.setColor(i5);
                    paint3.setAlpha((int) (i4 * d5));
                    float S13 = gl.S1(0.6f, 1.0f, d5) * gl.O(5.0f);
                    RectF rectF10 = gl.P;
                    f16 = M12;
                    rectF10.set((gl.M(12.0f) + M12) - S13, centerY - S13, f16 + gl.M(12.0f) + S13, S13 + centerY);
                    canvas2.drawRoundRect(rectF10, gl.O(2.2f), gl.O(2.2f), paint3);
                } else {
                    f16 = M12;
                }
                float M13 = f16 + gl.M(6.0f) + gl.M(24.0f);
                gnVar4.C = i4;
                gnVar4.setBounds((int) M13, (int) (centerY - gl.M(12.0f)), (int) (gl.M(240.0f) + M13), (int) (gl.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M14 = M13 - gl.M(2.0f);
                float f29 = rectF3.top;
                boolean z13 = this.r0;
                float f30 = rectF3.right;
                if (z13) {
                    M = gl.M(6.0f);
                } else {
                    f30 = (((f30 - gl.M(10.0f)) - gl.M(14.0f)) - gl.M(8.0f)) - gl.M(1.0f);
                    M = gl.M(4.0f);
                }
                canvas2.clipRect(M14, f29, f30 - M, rectF3.bottom);
                gnVar4.draw(canvas2);
                if (f12 > f14) {
                    float c = gnVar4.c() + M13 + gl.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i6 = this.j0;
                    Paint paint4 = this.F;
                    paint4.setColor(i6);
                    for (int i7 = z2; i7 < 3; i7++) {
                        float f31 = c;
                        paint4.setAlpha((int) (i4 * f12 * ((Math.max(0.0f, (float) Math.sin(((((float) (j - this.u0)) / 1200.0f) - (((float) i7) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((gl.M(4.5f) * i7) + f31, gl.M(4.5f) + centerY, gl.O(1.4f), paint4);
                        c = f31;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M15 = (((rectF3.right - gl.M(10.0f)) - gl.M(14.0f)) - gl.M(8.0f)) - gl.M(1.0f);
                Paint paint5 = this.E;
                paint5.setAlpha((zsb.p1(0.14f, this.j0) >>> 24) & 255);
                int alpha = paint5.getAlpha();
                float f32 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f11 * f32));
                canvas2.drawRect(M15, centerY - gl.M(9.0f), gl.O(1.0f) + M15, gl.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z14 = this.r0;
                RectF rectF11 = this.Q;
                if (z14) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M15 - gl.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M16 = (rectF3.right - gl.M(10.0f)) - gl.M(7.0f);
                paint.setAlpha((int) (i4 * f32));
                canvas2.save();
                canvas2.translate(M16, ((centerY - gl.O(1.9f)) - gl.O(f15)) - (gl.O(1.0f) * d6));
                canvas2.drawPath(this.H, paint);
                canvas2.restore();
            } else {
                f14 = 0.01f;
                f15 = 0.4f;
            }
            canvas2.restore();
            float d8 = this.b0.d(this.U) * f13;
            if (d8 > f14) {
                if (this.g0 == 2) {
                    z8 = z3;
                } else {
                    z8 = z2;
                }
                float d9 = this.e0.d(z8);
                rectF4.set(rectF3.right + gl.M(6.0f), rectF3.top, rectF3.right + gl.M(6.0f) + f8, rectF3.bottom);
                float S14 = (1.0f - (d9 * 0.08f)) * gl.S1(f15, 1.0f, d8);
                canvas2.save();
                canvas2.scale(S14, S14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.J, rectF4, min3);
                r15.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.i0, this.m0 * min3, this.l0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M17 = centerX - gl.M(12.0f);
                int M18 = centerY2 - gl.M(12.0f);
                int M19 = gl.M(12.0f) + centerX;
                int M20 = gl.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M17, M18, M19, M20);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        } else {
            gnVar = gnVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = d3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        }
        int i8 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        RectF rectF12 = this.P;
        if (i8 > 0 && z) {
            float M21 = gl.M(36.0f);
            RectF rectF13 = rectF;
            float M22 = rectF13.top - gl.M(8.0f);
            float f33 = M22 - M21;
            RectF rectF14 = this.R;
            rectF14.set(rectF13.left + gl.M(f3), f33, rectF13.left + gl.M(f3) + f18, M22);
            float f34 = rectF14.right + f17;
            rectF12.set(f34, f33, this.B0 + f34, M22);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M21)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f35 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f35));
            float B = ksb.B(max3, f3, 3.0f, max3 * max3);
            float f36 = f35 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f36));
            if (this.g0 == 3) {
                z4 = z3;
            } else {
                z4 = z2;
            }
            float d10 = this.f0.d(z4);
            canvas2.save();
            float f37 = 1.0f - B;
            canvas2.translate(0.0f, gl.M(6.0f) * f37);
            float f38 = (B * 0.1f) + 0.9f;
            float B2 = ksb.B(d10, 0.06f, 1.0f, f38);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.L, rectF14, max4);
            float f39 = M21 / 2.0f;
            r15.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f39, this.i0, this.m0 * max4, this.l0);
            int M23 = gl.M(18.5f);
            float f40 = M23 / 2.0f;
            float centerX2 = ((int) rectF14.centerX()) - f40;
            int round = Math.round(centerX2);
            float centerY3 = ((int) rectF14.centerY()) - f40;
            int round2 = Math.round(centerY3);
            int round3 = Math.round(centerX2) + M23;
            int round4 = Math.round(centerY3) + M23;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f41 = max4 * 255.0f;
            int i9 = (int) f41;
            drawable2.setAlpha(i9);
            drawable2.draw(canvas2);
            canvas2.restore();
            if (this.g0 == 4) {
                z5 = z3;
            } else {
                z5 = z2;
            }
            float d11 = this.G0.d(z5);
            canvas2.save();
            canvas2.translate(0.0f, gl.M(6.0f) * f37);
            float f42 = (1.0f - (d11 * 0.04f)) * f38;
            canvas2.scale(f42, f42, rectF12.left + gl.M(18.0f), rectF12.bottom);
            c(canvas2, this.K, rectF12, max4);
            r15.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f39, this.i0, this.m0 * max4, this.l0);
            float centerY4 = rectF12.centerY();
            int M24 = (int) (rectF12.left + gl.M(12.0f));
            int M25 = (int) (centerY4 - gl.M(9.0f));
            Drawable drawable3 = this.r;
            drawable3.setBounds(M24, M25, gl.M(18.0f) + M24, gl.M(18.0f) + M25);
            drawable3.setAlpha(i9);
            drawable3.draw(canvas2);
            float M26 = (rectF12.right - gl.M(13.0f)) - gl.M(4.0f);
            float M27 = rectF12.left + gl.M(12.0f) + gl.M(18.0f) + gl.M(6.0f);
            gn gnVar5 = gnVar;
            gnVar5.C = (int) (gl.S1(0.5f, 1.0f, this.E0.d(this.A0)) * f41);
            float O = centerY4 - gl.O(1.0f);
            gnVar5.setBounds((int) M27, (int) (O - gl.M(12.0f)), (int) (M27 + gl.M(240.0f)), (int) (O + gl.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M26 - gl.M(8.0f), rectF12.bottom);
            gnVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M26, centerY4 - gl.O(1.9f));
            canvas2.drawPath(this.H, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.F0, rectF13.left + gl.M(2.0f), ((rectF13.top - gl.M(8.0f)) - gl.M(36.0f)) - gl.M(8.0f), this.j0, this.i0, Math.max(0.0f, Math.min(1.0f, f36)));
        } else {
            rectF12.setEmpty();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(String str, boolean z) {
        String str2;
        if (z && !this.V) {
            this.u0 = SystemClock.uptimeMillis();
        }
        this.V = z;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str.toString();
        }
        if (str2.endsWith("…")) {
            str2 = et2.m(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = et2.m(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = zsb.d6;
        vsb vsbVar = this.b;
        if (gl.B(zsb.v0(i4, vsbVar)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        int v0 = zsb.v0(zsb.G6, vsbVar);
        this.j0 = v0;
        this.k0 = v0;
        this.s.u(v0);
        this.x0.u(this.j0);
        int i5 = this.k0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(new PorterDuffColorFilter(i5, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.G.setColor(this.k0);
        this.h.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.r.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        if (this.i0) {
            i = -651810255;
        } else {
            i = -335544321;
        }
        this.w.setColor(i);
        if (this.i0) {
            i2 = 654311423;
        } else {
            i2 = 335544320;
        }
        this.x.setColor(i2);
        this.E.setColor(zsb.p1(0.14f, this.j0));
        Paint paint = this.y;
        paint.setColor(16777216);
        float M = gl.M(8.0f);
        float M2 = gl.M(2.0f);
        if (this.i0) {
            i3 = 1426063360;
        } else {
            i3 = 570425344;
        }
        paint.setShadowLayer(M, 0.0f, M2, i3);
        ul0 ul0Var = this.I;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.J;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.K;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        ul0 ul0Var4 = this.L;
        if (ul0Var4 != null) {
            ul0Var4.updateColors();
        }
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt != this.c && childAt != this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.H0) {
            this.H0 = null;
            invalidate();
        }
    }

    public void setDetected(String[] strArr) {
        this.F0 = strArr;
        invalidate();
    }

    public void setGearGlass(ul0 ul0Var) {
        this.L = ul0Var;
        if (ul0Var != null) {
            ul0Var.s(gl.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        if (z) {
            this.a0.e(true, 0.0f);
            this.W.e(true, 0.0f);
            this.n0 = true;
            gc gcVar = this.e;
            Objects.requireNonNull(gcVar);
            gl.e3(new fc(gcVar, (byte) 1), 160L);
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        boolean z;
        boolean z2 = false;
        if (charSequence != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.y0 && this.C0.c > 0.0f) {
            z2 = true;
        }
        if (!z2) {
            this.E0.a(z);
            this.z0 = true;
        }
        this.A0 = z;
        if (!z) {
            charSequence = this.w0;
        }
        this.x0.t(charSequence, z2, true);
        invalidate();
    }

    public void setRevert(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        invalidate();
    }

    public void setSettings(boolean z) {
        if (this.y0 == z) {
            return;
        }
        this.y0 = z;
        if (z && this.C0.c <= 0.0f) {
            this.z0 = true;
        }
        invalidate();
    }

    public void setStopMode(boolean z) {
        float f;
        if (this.r0 == z) {
            return;
        }
        this.r0 = z;
        if (!this.T) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.s0.e(true, f);
        }
        if (!z) {
            gc gcVar = this.e;
            Objects.requireNonNull(gcVar);
            gl.e3(new fc(gcVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && drawable != this.s && drawable != this.x0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
