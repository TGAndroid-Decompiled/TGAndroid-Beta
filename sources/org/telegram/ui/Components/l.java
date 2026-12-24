package org.telegram.ui.Components;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class l extends FrameLayout implements e8c {
    private final Path A0;
    public final Matrix B0;
    public float C0;
    public final Paint D0;
    public final Paint E0;
    public final Paint F0;
    public final RectF G0;
    public final se1 H;
    public io0 H0;
    public final Drawable I;
    public final RectF I0;
    public final Drawable J;
    public final Paint J0;
    public final k K;
    private final Path K0;
    public boolean L;
    private final Path L0;
    public int M;
    public final io M0;
    public final RectF N;
    public final io N0;
    public final RectF O;
    public final io O0;
    public c2d P;
    public int P0;
    public dd Q;
    public final int[] Q0;
    public final int[] R;
    public final int[] R0;
    public final int[] S;
    public bo0 S0;
    public final int[] T;
    public boolean T0;
    public long U;
    public io0 U0;
    private final Path V;
    public io0 V0;
    public final float[] W;
    public boolean W0;
    public int X0;
    public final Paint Y0;
    public final Paint Z0;
    public i22 a;
    public final float[] a0;
    public final Paint a1;
    public ws5 b;
    public final io b0;
    private final Path b1;
    public ShapeDrawable c;
    public final int[] c0;
    public final Matrix c1;
    public final Drawable d;
    public final int[] d0;
    public final RectF d1;
    public final String e;
    public final Paint e0;
    public boolean e1;
    public StaticLayout f;
    public final RectF f0;
    public boolean f1;
    public float g0;
    public final io0[] g1;
    public float h;
    public boolean h0;
    public final cyf h1;
    public final RectF i0;
    public int i1;
    public io0 j0;
    public int j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public boolean l1;
    public final Paint m0;
    public boolean m1;
    public final TextPaint n;
    public final io n0;
    public final ChatActivityEnterView n1;
    public final io o0;
    public final io p0;
    public final io q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    private final Path s0;
    private final Path t0;
    private final Path u0;
    public final Paint v0;
    public final Paint w;
    public final io w0;
    Path x;
    public final io x0;
    public final Paint y;
    public final Paint y0;
    public final Paint z0;

    public l(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.n1 = chatActivityEnterView;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new Paint(1);
        this.N = new RectF();
        this.O = new RectF();
        this.R = new int[2];
        this.S = new int[2];
        this.T = new int[2];
        this.V = new Path();
        this.W = r13;
        this.a0 = r14;
        m93 m93Var = m93.h;
        this.b0 = new io(this, 0L, 350L, m93Var);
        this.c0 = new int[2];
        this.d0 = new int[2];
        this.e0 = new Paint(1);
        this.f0 = new RectF();
        this.i0 = new RectF();
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new io(this, 0L, 320L, m93Var);
        this.o0 = new io(this, 0L, 260L, m93.k);
        this.p0 = new io(this, 0L, 60L, m93Var);
        this.q0 = new io(this, 0L, 180L, m93Var);
        this.s0 = new Path();
        this.t0 = new Path();
        this.u0 = new Path();
        this.v0 = new Paint(1);
        this.w0 = new io(this, 0L, 220L, m93Var);
        this.x0 = new io(this, 0L, 220L, m93Var);
        this.y0 = new Paint(1);
        this.z0 = new Paint(1);
        this.A0 = new Path();
        this.B0 = new Matrix();
        this.D0 = new Paint();
        this.E0 = new Paint();
        Paint paint2 = new Paint(1);
        this.F0 = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G0 = new RectF();
        this.I0 = new RectF();
        new TextPaint(1);
        new Paint(1);
        new Paint(1);
        this.J0 = new Paint(1);
        this.K0 = new Path();
        this.L0 = new Path();
        this.M0 = new io(this, 0L, 380L, m93Var);
        this.N0 = new io(this, 0L, 300L, m93Var);
        this.O0 = new io(this, 0L, 180L, m93Var);
        this.P0 = -1;
        this.Q0 = new int[2];
        this.R0 = new int[2];
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Matrix();
        this.d1 = new RectF();
        this.g1 = new io0[3];
        this.h1 = new cyf((byte) 15);
        k kVar = new k(this, this);
        this.K = kVar;
        m4d.l(this, kVar);
        se1 se1Var = new se1(5);
        this.H = se1Var;
        se1Var.setCallback(this);
        se1Var.p = true;
        se1Var.f(1, chatActivityEnterView.S, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231651);
        chatActivityEnterView.M4 = drawable;
        n9c.x(this, drawable, l8c.Me, chatActivityEnterView.N4, PorterDuff.Mode.MULTIPLY);
        this.c = l8c.Z(cn.M(5.0f), chatActivityEnterView.M0(l8c.bg));
        textPaint.setTextSize(cn.M(14.0f));
        this.d = context.getDrawable(2131232823);
        this.e = xo6.M0(2131744836, "SlideUpToLock");
        float M = cn.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r2, r2, r2, r2, 0.0f, 0.0f};
        float M2 = cn.M(3.0f);
        this.I = getResources().getDrawable(2131231516).mutate();
        this.J = getResources().getDrawable(2131231524).mutate();
        setWillNotDraw(false);
        updateColors();
    }

    public static float i() {
        float currentTimeMillis = ((float) (System.currentTimeMillis() % 2000)) / 2000.0f;
        if (currentTimeMillis < 0.5f) {
            return (currentTimeMillis * 4.0f) - 1.0f;
        }
        return 3.0f - (currentTimeMillis * 4.0f);
    }

    private void setupHintPaint(float f) {
        int M0;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.v0;
        ds1.r(paint, style, 1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = l8c.X5;
        float f2 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (cn.B(chatActivityEnterView.M0(i)) < 0.5f) {
            M0 = this.s.getColor();
        } else {
            M0 = chatActivityEnterView.M0(l8c.Yf);
        }
        paint.setColor(M0);
        paint.setAlpha((int) (Color.alpha(M0) * f));
    }

    public final void a() {
        if (!this.s0.isEmpty()) {
            return;
        }
        float O = cn.O(0.3f);
        float O2 = cn.O(3.9f) + O;
        float O3 = cn.O(6.2f);
        float O4 = cn.O(4.6f);
        Path path = this.s0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -cn.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, cn.O(2.1f));
        path.lineTo(O2 + f, cn.O(2.1f));
        float f2 = -cn.O(0.6f);
        float O5 = O - cn.O(2.6f);
        Path path2 = this.t0;
        path2.moveTo(O - cn.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - cn.O(3.2f), f2 - cn.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - cn.O(3.2f), cn.O(4.0f) + f2);
        this.u0.moveTo(-cn.O(5.0f), cn.O(4.0f));
        this.u0.lineTo(0.0f, 0.0f);
        this.u0.lineTo(cn.O(5.0f), cn.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, io0 io0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ao0 ao0Var;
        int i7;
        int i8;
        io0 io0Var2;
        float f6;
        byte b;
        float f7;
        int i9 = l8c.X5;
        float f8 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (cn.B(chatActivityEnterView.M0(i9)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.b1.rewind();
        this.b1.addRoundRect(rectF, f, f, Path.Direction.CW);
        if (f2 != 0.0f) {
            Matrix matrix = this.c1;
            matrix.setRotate(f2, f3, f4);
            this.b1.transform(matrix);
        }
        if (!this.f1) {
            canvas.save();
            int i10 = Build.VERSION.SDK_INT;
            Path path = this.b1;
            if (i10 >= 26) {
                canvas.clipOutPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            Paint paint = this.a1;
            paint.setColor(-16777216);
            ebd ebdVar = chatActivityEnterView.u1;
            if (ebdVar != null && (((b = ebdVar.c) == 2 || b == 3) && !ebdVar.Q)) {
                float O = cn.O(1.2f);
                if (z) {
                    f7 = 0.36f;
                } else {
                    f7 = 0.12f;
                }
                paint.setShadowLayer(O, 0.0f, 0.0f, l8c.q1(f7 * 1.0f, -16777216));
            } else {
                float O2 = cn.O(8.0f);
                float O3 = cn.O(2.0f);
                if (z) {
                    f6 = 0.4f;
                } else {
                    f6 = 0.16f;
                }
                paint.setShadowLayer(O2, 0.0f, O3, l8c.q1(f6 * 1.0f, -16777216));
            }
            canvas.drawPath(this.b1, paint);
            canvas.restore();
        }
        canvas.save();
        canvas.clipPath(this.b1);
        RectF rectF2 = this.d1;
        if (io0Var != null) {
            this.b1.computeBounds(rectF2, true);
            f5 = 0.5f;
            io0Var.setBounds(((int) rectF2.left) - cn.M(3.0f), ((int) rectF2.top) - cn.M(3.0f), cn.M(3.0f) + ((int) rectF2.right), cn.M(3.0f) + ((int) rectF2.bottom));
            io0Var.setAlpha(255);
            io0Var.draw(canvas);
        } else {
            f5 = 0.5f;
        }
        if (this.e1) {
            ee2 I0 = chatActivityEnterView.I0();
            if (I0 != null && (io0Var2 = I0.r) != null) {
                ao0Var = io0Var2.w;
            } else {
                ao0Var = null;
            }
            if (ao0Var instanceof k22) {
                ao0Var = ((k22) ao0Var).a;
            }
            if (ao0Var != null) {
                i7 = ao0Var.i();
            } else if (z) {
                i7 = -484038096;
            } else {
                i7 = -385875969;
            }
            int alpha = Color.alpha(i7);
            if (z) {
                i8 = 227;
            } else {
                i8 = 232;
            }
            i = or2.p(i7, Math.max(alpha, i8));
        } else if (z) {
            i = -1943655888;
        } else {
            i = -989855745;
        }
        if (chatActivityEnterView.o3()) {
            float f9 = ChatActivityEnterView.s9;
            if (f9 > 0.0f) {
                if (z) {
                    i6 = -394624370;
                } else {
                    i6 = -253104912;
                }
                i = or2.f(Math.min(1.0f, f9), i, i6);
            }
        }
        Paint paint2 = this.Y0;
        paint2.setColor(i);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        boolean z2 = this.e1;
        Paint paint3 = this.Z0;
        if (z2) {
            ds1.r(paint3, Paint.Style.STROKE, 2.0f);
            LinearGradient linearGradient = ChatActivityEnterView.v9;
            if (linearGradient == null || ChatActivityEnterView.w9 != rectF2.top || ChatActivityEnterView.x9 != rectF2.bottom || ChatActivityEnterView.y9 != z) {
                ChatActivityEnterView.w9 = rectF2.top;
                ChatActivityEnterView.x9 = rectF2.bottom;
                ChatActivityEnterView.y9 = z;
                float f10 = rectF2.top;
                float f11 = rectF2.bottom;
                if (z) {
                    i3 = 872415231;
                    i4 = 234881023;
                    i5 = 536870911;
                } else {
                    i3 = 1728053247;
                    i4 = 452984831;
                    i5 = 1090519039;
                }
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f10, 0.0f, f11, new int[]{i3, i4, i5}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
                ChatActivityEnterView.v9 = linearGradient2;
                linearGradient = linearGradient2;
            }
            paint3.setShader(linearGradient);
            paint3.setAlpha(255);
            canvas.drawPath(this.b1, paint3);
            paint3.setShader(null);
        }
        canvas.restore();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(Math.max(1.0f, cn.O(f5)));
        if (z) {
            i2 = 620756991;
        } else {
            i2 = 385875968;
        }
        paint3.setColor(i2);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.b1, paint3);
    }

    public final void d(Canvas canvas) {
        Paint paint;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (chatActivityEnterView.J8) {
            paint = chatActivityEnterView.H8;
        } else {
            paint = null;
        }
        Path path = this.u0;
        Paint paint2 = this.v0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.G0;
        path.computeBounds(rectF, true);
        rectF.inset(-cn.M(3.0f), -cn.M(3.0f));
        Paint paint3 = this.E0;
        paint3.set(paint);
        int saveLayer = canvas.saveLayer(rectF, paint3);
        canvas.drawPath(this.u0, paint2);
        canvas.restoreToCount(saveLayer);
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!super.dispatchHoverEvent(motionEvent) && !this.K.f(motionEvent)) {
            return false;
        }
        return true;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (((chatActivityEnterView.H3 != null && chatActivityEnterView.I0 != null && chatActivityEnterView.C0) || (chatActivityEnterView.W2 && chatActivityEnterView.g1)) && !chatActivityEnterView.m5 && !chatActivityEnterView.A1 && !chatActivityEnterView.l5 && chatActivityEnterView.g5 == 0.0f && chatActivityEnterView.x3) {
            z = true;
        } else {
            z = false;
        }
        float i = Utilities.i((f4 - 0.55f) / 0.45f, 1.0f, 0.0f) * this.w0.e(z);
        this.C0 = i;
        if (i <= 0.01f) {
            return;
        }
        a();
        setupHintPaint(i);
        float M = (f2 + f3) - cn.M(17.0f);
        canvas.save();
        canvas.translate(Math.round(f), M - (i() * cn.O(2.5f)));
        d(canvas);
        canvas.restore();
        invalidate();
    }

    public final void f(Canvas canvas) {
        boolean z;
        char c;
        int[] iArr;
        int[] iArr2;
        float f;
        Paint paint;
        Canvas canvas2 = canvas;
        io ioVar = this.M0;
        ioVar.getClass();
        float f2 = ioVar.f(false, 0.0f);
        ChatActivityEnterView chatActivityEnterView = this.n1;
        RectF rectF = chatActivityEnterView.J4;
        float e = this.N0.e(chatActivityEnterView.W1);
        if (this.P0 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float e2 = this.O0.e(z);
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        RectF rectF2 = this.I0;
        if (i > 0 && !rectF.isEmpty()) {
            float width = rectF.width();
            float measuredWidth = getMeasuredWidth() - rectF.right;
            rectF2.set(measuredWidth, rectF.top, width + measuredWidth, rectF.bottom);
            float V1 = (1.0f - (e2 * 0.06f)) * cn.V1(0.6f, 1.0f, f2);
            canvas2.save();
            canvas2.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            float f3 = f2 * 255.0f;
            int i2 = (int) f3;
            io0 io0Var = this.H0;
            if (io0Var != null) {
                c = 0;
                f = 0.0f;
                io0Var.setBounds((int) (rectF2.left - cn.O(3.0f)), (int) (rectF2.top - cn.O(3.0f)), (int) (cn.O(3.0f) + rectF2.right), (int) (cn.O(3.0f) + rectF2.bottom));
                this.H0.setAlpha(i2);
                this.H0.draw(canvas2);
            } else {
                c = 0;
                f = 0.0f;
                Paint paint2 = this.r;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * f2));
                canvas2.drawRoundRect(rectF2, rectF2.width() / 2.0f, rectF2.width() / 2.0f, paint2);
                paint2.setAlpha(alpha);
            }
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            if (e < 1.0f) {
                Paint.Style style = Paint.Style.STROKE;
                Paint paint3 = this.J0;
                ds1.r(paint3, style, 1.66f);
                paint3.setStrokeCap(Paint.Cap.ROUND);
                paint3.setStrokeJoin(Paint.Join.ROUND);
                paint3.setColor(this.s.getColor());
                paint3.setAlpha((int) ((1.0f - e) * Color.alpha(paint.getColor()) * f2));
                canvas2.save();
                float V12 = cn.V1(1.0f, 0.6f, e);
                canvas2.scale(V12, V12, centerX, centerY);
                float O = cn.O(3.6f) + centerX;
                float O2 = centerY - cn.O(5.85f);
                float O3 = cn.O(5.85f) + centerY;
                float O4 = cn.O(4.3f);
                canvas2.drawLine(O - O4, O3, O, O2, paint3);
                canvas.drawLine(O, O2, O + O4, O3, paint3);
                float f4 = O4 * 0.6f;
                canvas.drawLine(O - f4, cn.O(1.9f) + centerY, O + f4, cn.O(1.9f) + centerY, paint3);
                float O5 = centerY - cn.O(0.6f);
                float O6 = centerX - cn.O(2.6f);
                canvas.drawLine(centerX - cn.O(9.4f), O5, O6, O5, paint3);
                canvas.drawLine(O6 - cn.O(2.6f), O5 - cn.O(2.6f), O6, O5, paint3);
                canvas2 = canvas;
                canvas2.drawLine(O6 - cn.O(2.6f), cn.O(2.6f) + O5, O6, O5, paint3);
                canvas2.restore();
            }
            if (e > f) {
                float V13 = cn.V1(0.6f, 1.0f, e) * 0.9285f;
                Drawable drawable = this.I;
                int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / 2.0f) * V13);
                int intrinsicHeight = (int) ((drawable.getIntrinsicHeight() / 2.0f) * V13);
                int i3 = (int) centerX;
                int i4 = (int) centerY;
                drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                drawable.setAlpha((int) (f3 * e));
                drawable.draw(canvas2);
                drawable.setAlpha(255);
            }
            canvas2.restore();
        } else {
            c = 0;
            rectF2.setEmpty();
        }
        getLocationInWindow(this.R0);
        chatActivityEnterView.getLocationInWindow(this.Q0);
        chatActivityEnterView.A0(this, canvas2, iArr[c], iArr[1], -100000.0f, iArr2[1]);
    }

    public final io0 g(int i) {
        ko0 ko0Var = this.n1.N1;
        if (ko0Var == null) {
            return null;
        }
        io0[] io0VarArr = this.g1;
        if (io0VarArr[i] == null) {
            io0 c = ko0Var.c(this, this.h1, false);
            io0VarArr[i] = c;
            c.s(0.0f);
            io0VarArr[i].a0 = 0.0f;
        }
        return io0VarArr[i];
    }

    public final void h() {
        i22 i22Var = this.a;
        if (i22Var != null) {
            i22Var.u0 = new c22(this, i22Var, (byte) 1);
            i22Var.f(true);
            this.a = null;
        }
        ws5 ws5Var = this.b;
        if (ws5Var != null) {
            ws5Var.u0 = new d22(this, ws5Var, (byte) 2);
            ws5Var.f(true);
            this.b = null;
        }
    }

    public final int j(float f, float f2) {
        RectF rectF = this.I0;
        if (!rectF.isEmpty() && this.M0.c >= 0.8f) {
            RectF rectF2 = cn.P;
            rectF2.set(rectF);
            rectF2.inset(-cn.M(6.0f), -cn.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void k() {
        int i;
        h();
        ChatActivityEnterView chatActivityEnterView = this.n1;
        yx1 yx1Var = chatActivityEnterView.H3;
        int i2 = 2131743026;
        if (chatActivityEnterView.o3()) {
            ws5 ws5Var = new ws5(getContext(), 3);
            ws5Var.s(13.0f);
            if (yx1Var == null || cn.B(chatActivityEnterView.M0(l8c.X5)) >= 0.5f) {
                chatActivityEnterView.setHintGlass(ws5Var);
            } else {
                ko0 ko0Var = yx1Var.P;
                no0 no0Var = new no0(chatActivityEnterView.N4);
                no0Var.e = new b02((byte) 1);
                no0Var.f(872415231, 872415231);
                no0Var.e(452984831, 452984831);
                no0Var.d(808661811, 805306368);
                no0Var.n = cn.O(6.0f);
                no0Var.r = 0.0f;
                no0Var.f = 1.0f;
                no0Var.h = 1.0f;
                ws5Var.l(ko0Var, no0Var);
            }
            ws5Var.r(true);
            if (chatActivityEnterView.e3()) {
                i2 = 2131743025;
            }
            ws5Var.v(cn.W2(xo6.M0(i2, null)));
            ws5Var.h = ws5.a(ws5Var.getText(), ws5Var.getTextPaint());
            if (chatActivityEnterView.e3()) {
                ws5Var.m();
            }
            if (!chatActivityEnterView.e3()) {
                pq7.f1().edit().putInt("voiceoncehint", pq7.f1().getInt("voiceoncehint", 0) + 1).apply();
            }
            addView(ws5Var, mgf.e(-1, 200, 48));
            this.b = ws5Var;
            this.L = true;
            ws5Var.u0 = new d22(this, ws5Var, (byte) 1);
            RectF rectF = this.O;
            m(ws5Var, rectF.centerX(), rectF.top - cn.M(4.0f));
            return;
        }
        i22 i22Var = new i22(getContext());
        this.b = i22Var;
        i22Var.p(1.0f, 0.0f);
        this.b.r(true);
        this.b.o(15.0f, 8.0f, 8.0f, 8.0f);
        if (chatActivityEnterView.g1) {
            if (chatActivityEnterView.e3()) {
                i2 = 2131743025;
            }
        } else {
            if (chatActivityEnterView.S) {
                i = 2131742953;
            } else {
                i = 2131742954;
            }
            i2 = i;
        }
        this.b.v(cn.W2(xo6.M0(i2, null)));
        ws5 ws5Var2 = this.b;
        ws5Var2.h = ws5.a(ws5Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.e3()) {
            this.b.m();
        } else {
            pq7.f1().edit().putInt("voiceoncehint", pq7.f1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        ws5 ws5Var3 = this.b;
        ws5Var3.u0 = new d22(this, ws5Var3, (byte) 0);
        ws5Var3.y();
    }

    public final void l(Canvas canvas) {
        float height;
        boolean z;
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f2;
        int i8;
        float f3;
        float f4;
        float f5;
        h02 h02Var = this.n1.j1;
        if (h02Var != null) {
            a2d a2dVar = h02Var.c0;
            if (h02Var.a0 && a2dVar.a()) {
                int[] iArr = this.R;
                h02Var.getLocationInWindow(iArr);
                int[] iArr2 = this.S;
                getLocationInWindow(iArr2);
                int i9 = 0;
                float f6 = iArr[0] - iArr2[0];
                int i10 = 1;
                float f7 = iArr[1] - iArr2[1];
                Paint paint = a2dVar.j;
                RectF rectF = a2dVar.a;
                if (a2dVar.e != null && a2dVar.d != null) {
                    float uptimeMillis = ((float) (SystemClock.uptimeMillis() - a2dVar.g)) / 1000.0f;
                    float f8 = cn.p;
                    float width = rectF.width() / a2dVar.b;
                    float f9 = a2dVar.k;
                    if (f9 >= 0.0f) {
                        height = Math.min(f9, rectF.height() / 2.0f);
                    } else {
                        height = rectF.height() / 2.0f;
                    }
                    float f10 = height;
                    int i11 = a2dVar.b * a2dVar.c;
                    if (Build.VERSION.SDK_INT < 29 && canvas.isHardwareAccelerated()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < 6) {
                        int i14 = i12 / 3;
                        int i15 = i12 % 3;
                        int i16 = i13;
                        int i17 = i9;
                        while (i17 < i11) {
                            int i18 = a2dVar.b;
                            int i19 = i10;
                            float f11 = xyb.f(i17 % i18, 0.5f, width, rectF.left);
                            float height2 = (rectF.height() * (((i17 / i18) + 0.5f) / a2dVar.c)) + rectF.top;
                            float max = Math.max(0.0f, Math.abs(height2 - ((rectF.height() / 2.0f) + rectF.top)) - ((rectF.height() / 2.0f) - f10));
                            float f12 = f7;
                            float sqrt = f10 - ((float) Math.sqrt(Math.max((f10 * f10) - (max * max), 0.0f)));
                            if (i14 == 0) {
                                sqrt = -sqrt;
                            }
                            RectF rectF2 = rectF;
                            int max2 = (((a2dVar.b * i14) + ((int) Math.max(0.0d, Math.min(a2dVar.b - 1, Math.floor(((sqrt + f11) - rectF.left) / width))))) * 3) + i15;
                            float f13 = a2dVar.e[max2];
                            if (f13 >= -1000000.0f && (i7 = (i6 = a2dVar.d[i17]) >>> 24) >= 3) {
                                int floatToIntBits = ((-1640531535) * i17) ^ Float.floatToIntBits(f13);
                                float b = a2d.b(floatToIntBits, i19);
                                float b2 = a2d.b(floatToIntBits, 2);
                                float b3 = a2d.b(floatToIntBits, 3);
                                float b4 = a2d.b(floatToIntBits, 4);
                                float b5 = a2d.b(floatToIntBits, 5);
                                float b6 = a2d.b(floatToIntBits, 6);
                                float f14 = (0.08f * b) + f13 + 0.012f;
                                float f15 = a2dVar.f[max2];
                                if (f15 >= 0.0f && f14 > f15) {
                                    i = i11;
                                    i3 = i17;
                                    f = f6;
                                    i2 = i12;
                                } else {
                                    float f16 = uptimeMillis - f14;
                                    float f17 = 1.0f;
                                    if (f16 < 0.0f) {
                                        f5 = width + 1.0f;
                                        i8 = i6;
                                        f = f6;
                                        f4 = 1.0f;
                                    } else {
                                        float f18 = f16 / (((b2 * 0.6f) + 0.7f) * 0.85f);
                                        if (f18 < 1.0f) {
                                            if (i14 == 0) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = 1.0f;
                                            }
                                            i8 = i6;
                                            f11 = (((46.0f * b5) + 24.0f) * f2 * f8 * 0.5f * f16 * f16) + (((b3 * 30.0f) + 4.0f) * f2 * f8 * f16) + f11 + xyb.C((float) Math.sin((b5 * 6.283f) + (7.0f * f16)), 6.0f, f18, f8);
                                            height2 = ((-((70.0f * b6) + 40.0f)) * f8 * 0.5f * f16 * f16) + ((-((b4 * 40.0f) + 12.0f)) * f8 * f16) + height2 + xyb.C((float) Math.cos((6.283f * b6) + (5.0f * f16)), 6.0f, f18, f8);
                                            float A = xyb.A(f18, -0.6999999f, 1.05f, width);
                                            if (b > 0.93f) {
                                                f3 = 1.6f;
                                            } else {
                                                f3 = 1.0f;
                                            }
                                            float f19 = A * f3;
                                            f = f6;
                                            f4 = 1.0f;
                                            float j = ax2.j(f18, 0.4f, 0.6f, 1.0f, 0.0f);
                                            f17 = 1.0f - ((3.0f - (j * 2.0f)) * (j * j));
                                            f5 = f19;
                                        }
                                    }
                                    int i20 = (int) (i7 * f17 * f4);
                                    if (i20 > 0) {
                                        int i21 = (i20 << 24) | (i8 & 16777215);
                                        if (!z) {
                                            paint.setColor(i21);
                                            float f20 = f11 + f;
                                            float f21 = f5 / 2.0f;
                                            float f22 = height2 + f12;
                                            i3 = i17;
                                            i2 = i12;
                                            i = i11;
                                            canvas.drawRect(f20 - f21, f22 - f21, f20 + f21, f22 + f21, paint);
                                        } else {
                                            i = i11;
                                            float f23 = height2;
                                            i2 = i12;
                                            i3 = i17;
                                            float[] fArr = a2dVar.h;
                                            if (fArr != null && fArr.length >= (i16 + 1) * 12) {
                                                i5 = 0;
                                                i4 = 1;
                                            } else {
                                                i4 = 1;
                                                int max3 = Math.max(4096, (i16 + 1) << 1);
                                                float[] fArr2 = new float[max3 * 12];
                                                int[] iArr3 = new int[max3 * 6];
                                                float[] fArr3 = a2dVar.h;
                                                if (fArr3 != null) {
                                                    i5 = 0;
                                                    System.arraycopy(fArr3, 0, fArr2, 0, i16 * 12);
                                                    System.arraycopy(a2dVar.i, 0, iArr3, 0, i16 * 6);
                                                } else {
                                                    i5 = 0;
                                                }
                                                a2dVar.h = fArr2;
                                                a2dVar.i = iArr3;
                                                fArr = fArr2;
                                            }
                                            float f24 = f5 / 2.0f;
                                            float f25 = (f11 + f) - f24;
                                            float f26 = (f23 + f12) - f24;
                                            float f27 = f25 + f5;
                                            float f28 = f5 + f26;
                                            int i22 = i16 * 12;
                                            fArr[i22] = f25;
                                            fArr[i22 + 1] = f26;
                                            fArr[i22 + 2] = f27;
                                            fArr[i22 + 3] = f26;
                                            fArr[i22 + 4] = f25;
                                            fArr[i22 + 5] = f28;
                                            fArr[i22 + 6] = f27;
                                            fArr[i22 + 7] = f26;
                                            fArr[i22 + 8] = f25;
                                            fArr[i22 + 9] = f28;
                                            fArr[i22 + 10] = f27;
                                            fArr[i22 + 11] = f28;
                                            int i23 = i16 * 6;
                                            for (int i24 = i5; i24 < 6; i24++) {
                                                a2dVar.i[i23 + i24] = i21;
                                            }
                                            i16++;
                                            i17 = i3 + 1;
                                            int i25 = i5;
                                            i11 = i;
                                            i9 = i25;
                                            i12 = i2;
                                            i10 = i4;
                                            f6 = f;
                                            f7 = f12;
                                            rectF = rectF2;
                                        }
                                    }
                                    i = i11;
                                    i2 = i12;
                                    i3 = i17;
                                }
                                i5 = 0;
                                i4 = 1;
                                i17 = i3 + 1;
                                int i252 = i5;
                                i11 = i;
                                i9 = i252;
                                i12 = i2;
                                i10 = i4;
                                f6 = f;
                                f7 = f12;
                                rectF = rectF2;
                            }
                            f = f6;
                            i = i11;
                            i2 = i12;
                            i3 = i17;
                            i5 = 0;
                            i4 = 1;
                            i17 = i3 + 1;
                            int i2522 = i5;
                            i11 = i;
                            i9 = i2522;
                            i12 = i2;
                            i10 = i4;
                            f6 = f;
                            f7 = f12;
                            rectF = rectF2;
                        }
                        i12++;
                        i11 = i11;
                        i9 = i9;
                        i13 = i16;
                        f6 = f6;
                    }
                    if (z && i13 > 0) {
                        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i13 * 12, a2dVar.h, 0, null, 0, a2dVar.i, 0, null, 0, 0, paint);
                    }
                }
                invalidate();
            }
        }
    }

    public final void m(ws5 ws5Var, float f, float f2) {
        int M;
        if (getMeasuredWidth() > 0) {
            M = Math.max(cn.M(2.0f), Math.round((getMeasuredWidth() - f) - cn.O(25.0f)));
        } else {
            M = cn.M(8.0f);
        }
        if (ws5Var.getPaddingRight() != M || ws5Var.getPaddingLeft() != cn.M(8.0f)) {
            ws5Var.setPadding(cn.M(8.0f), 0, M, 0);
        }
        ws5Var.z(f, f2, true);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r69) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(250.0f);
        if (this.M != size) {
            this.M = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, cn.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            this.f = staticLayout;
            int lineCount = staticLayout.getLineCount();
            this.h = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                float lineWidth = this.f.getLineWidth(i3);
                if (lineWidth > this.h) {
                    this.h = lineWidth;
                }
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final boolean onSetAlpha(int i) {
        return super.onSetAlpha(i);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ChatActivityEnterView chatActivityEnterView = this.n1;
        yx1 yx1Var = chatActivityEnterView.H3;
        RectF rectF = chatActivityEnterView.J4;
        if (chatActivityEnterView.M1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int j = j(x, y);
                this.P0 = j;
                if (j >= 0) {
                    invalidate();
                    return true;
                }
            } else if (this.P0 >= 0) {
                if (actionMasked == 1) {
                    if (j(x, y) >= 0) {
                        chatActivityEnterView.i2(!chatActivityEnterView.W1, true);
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    this.P0 = -1;
                    invalidate();
                    return true;
                }
                if (actionMasked == 3) {
                    this.P0 = -1;
                    invalidate();
                    return true;
                }
                return true;
            }
        }
        int action = motionEvent.getAction();
        RectF rectF2 = this.O;
        if (action == 0) {
            if (chatActivityEnterView.m5) {
                RectF rectF3 = cn.P;
                rectF3.set(rectF);
                rectF3.inset(-cn.M(10.0f), -cn.M(10.0f));
                if (!rectF.isEmpty() && rectF3.contains(x, y)) {
                    z = true;
                } else {
                    z = false;
                }
                this.m1 = z;
            }
            if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f) {
                RectF rectF4 = cn.P;
                rectF4.set(rectF2);
                if (chatActivityEnterView.o3()) {
                    rectF4.inset(-cn.M(4.0f), -cn.M(4.0f));
                }
                boolean contains = rectF4.contains(x, y);
                this.l1 = contains;
                if (contains && this.P != null && chatActivityEnterView.o3()) {
                    c2d c2dVar = this.P;
                    if (!c2dVar.H) {
                        c2dVar.H = true;
                        c2dVar.a.invalidate();
                        dd ddVar = c2dVar.b;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF5 = cn.P;
            rectF5.set(rectF);
            rectF5.inset(-cn.M(10.0f), -cn.M(10.0f));
            if (this.m1 && rectF5.contains(x, y)) {
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    this.l1 = false;
                    this.m1 = false;
                    if (chatActivityEnterView.x3) {
                        if (!chatActivityEnterView.T6) {
                            w02 w02Var = chatActivityEnterView.I0;
                            if (w02Var != null && w02Var.length() != 0) {
                                chatActivityEnterView.r0(true, true);
                                ut3 ut3Var = chatActivityEnterView.m1;
                                if (ut3Var != null && ut3Var.s0 && ut3Var.r == 1) {
                                    ut3Var.w();
                                }
                            } else {
                                chatActivityEnterView.p0();
                                return true;
                            }
                        } else {
                            chatActivityEnterView.r0(false, true);
                            chatActivityEnterView.F0().M(true);
                        }
                        try {
                            chatActivityEnterView.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                    return true;
                }
                if (chatActivityEnterView.g1) {
                    ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
                    if (slideTextView != null) {
                        slideTextView.setEnabled(false);
                    }
                    if (chatActivityEnterView.o3() && !chatActivityEnterView.H7) {
                        chatActivityEnterView.T2(true);
                        Choreographer.getInstance().postFrameCallback(new e22(this, (byte) 0));
                    } else {
                        chatActivityEnterView.R3.E0();
                    }
                } else {
                    Runnable runnable = new Runnable(this) {
                        public final l b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            l lVar = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.e3() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.c1() || (chatActivityEnterView2.G7 && chatActivityEnterView2.H7)) {
                                            lVar.k();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        pq7.f1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.v0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    i22 i22Var = this.a;
                    if (i22Var != null && i22Var.c0) {
                        h();
                    }
                    if (chatActivityEnterView.M1) {
                        chatActivityEnterView.i2(false, false);
                        cn.r(chatActivityEnterView.Z1);
                        chatActivityEnterView.b2(true);
                    }
                    pn9 pn9Var = chatActivityEnterView.l1;
                    if (pn9Var != null) {
                        pn9Var.setPlaying(false);
                    }
                    if (MediaController.x().J() && (chatActivityEnterView.l1.getAudioLeft() > 0.01f || chatActivityEnterView.l1.getAudioRight() < 0.99f)) {
                        c12 c12Var = new c12(this, runnable, (byte) 4);
                        if (pq7.f1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, getContext());
                            String M0 = xo6.M0(2131745909, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131745910, null);
                            alertDialog$Builder.j(xo6.M0(2131747393, null), new af1(c12Var, (byte) 16));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                        } else {
                            c12Var.run();
                        }
                    } else {
                        runnable.run();
                    }
                }
                this.l1 = false;
                this.m1 = false;
                return true;
            }
            boolean z2 = this.l1;
            long j2 = 0;
            se1 se1Var = this.H;
            if (z2 && rectF2.contains(x, y) && chatActivityEnterView.o3()) {
                c2d c2dVar2 = this.P;
                if (c2dVar2 != null && c2dVar2.H) {
                    c2dVar2.H = false;
                    c2dVar2.a.invalidate();
                    dd ddVar2 = c2dVar2.b;
                    if (ddVar2 != null) {
                        ddVar2.invalidate();
                    }
                }
                if (chatActivityEnterView.d3()) {
                    chatActivityEnterView.w7 = !chatActivityEnterView.w7;
                } else {
                    boolean z3 = !chatActivityEnterView.S;
                    chatActivityEnterView.S = z3;
                    se1Var.f(1, z3, false);
                    x57 e0 = x57.e0(chatActivityEnterView.U);
                    long j3 = chatActivityEnterView.I3;
                    if (yx1Var != null && yx1Var.B4) {
                        j2 = yx1Var.c();
                    }
                    e0.i2(j3, j2, chatActivityEnterView.S);
                }
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                h();
                SharedPreferences f1 = pq7.f1();
                if (chatActivityEnterView.e3() && f1.getInt("vmonceonhint", 0) < 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                f1.edit().putInt("voiceoncehint", Math.max(3, f1.getInt("voiceoncehint", 0))).putInt("vmonceonhint", f1.getInt("vmonceonhint", 0) + i).apply();
                if (i != 0) {
                    cn.h3(new Runnable(this) {
                        public final l b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            l lVar = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.e3() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.c1() || (chatActivityEnterView2.G7 && chatActivityEnterView2.H7)) {
                                            lVar.k();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        pq7.f1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.v0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, 300L);
                }
                invalidate();
                this.l1 = false;
                this.m1 = false;
                return true;
            } else if (this.l1 && rectF2.contains(x, y)) {
                boolean z4 = !chatActivityEnterView.S;
                chatActivityEnterView.S = z4;
                se1Var.f(1, z4, true);
                x57 e02 = x57.e0(chatActivityEnterView.U);
                long j4 = chatActivityEnterView.I3;
                if (yx1Var != null && yx1Var.B4) {
                    j2 = yx1Var.c();
                }
                e02.i2(j4, j2, chatActivityEnterView.S);
                if (chatActivityEnterView.S) {
                    k();
                } else {
                    h();
                }
                invalidate();
                this.l1 = false;
                this.m1 = false;
                return true;
            } else {
                this.l1 = false;
                this.m1 = false;
                c2d c2dVar3 = this.P;
                if (c2dVar3 != null && c2dVar3.H) {
                    c2dVar3.H = false;
                    c2dVar3.a.invalidate();
                    dd ddVar3 = c2dVar3.b;
                    if (ddVar3 != null) {
                        ddVar3.invalidate();
                    }
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.l1 = false;
            this.m1 = false;
            c2d c2dVar4 = this.P;
            if (c2dVar4 != null && c2dVar4.H) {
                c2dVar4.H = false;
                c2dVar4.a.invalidate();
                dd ddVar4 = c2dVar4.b;
                if (ddVar4 != null) {
                    ddVar4.invalidate();
                }
            }
        }
        if (this.m1 || this.l1) {
            return true;
        }
        return false;
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setBlurredBackgroundFactory(ko0 ko0Var) {
        this.T0 = true;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        chatActivityEnterView.N1 = ko0Var;
        bo0 bo0Var = this.S0;
        if (bo0Var == null) {
            bo0Var = new bo0(l8c.Le, chatActivityEnterView.N4);
            this.S0 = bo0Var;
        }
        io0 c = ko0Var.c(this, bo0Var, false);
        this.U0 = c;
        c.s(cn.M(18.0f));
        this.U0.r(cn.M(3.0f));
        io0 c2 = ko0Var.c(this, this.S0, false);
        this.V0 = c2;
        c2.s(cn.M(18.0f));
        this.V0.r(cn.M(3.0f));
        io0 c3 = ko0Var.c(this, this.S0, false);
        this.H0 = c3;
        c3.s(cn.M(18.0f));
        this.H0.r(cn.M(3.0f));
        io0 c4 = ko0Var.c(this, this.S0, false);
        this.j0 = c4;
        c4.s(cn.M(18.0f));
        io0 io0Var = this.j0;
        io0Var.a0 = 0.0f;
        io0Var.r(cn.M(3.0f));
        this.W0 = false;
        updateColors();
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        se1 se1Var = this.H;
        if (se1Var != null && (textPaint = this.n) != null && (drawable = this.I) != null && (drawable2 = this.J) != null) {
            bo0 bo0Var = this.S0;
            if (bo0Var != null) {
                bo0Var.d();
            }
            io0 io0Var = this.U0;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            io0 io0Var2 = this.V0;
            if (io0Var2 != null) {
                io0Var2.updateColors();
            }
            io0 io0Var3 = this.H0;
            if (io0Var3 != null) {
                io0Var3.updateColors();
            }
            io0 io0Var4 = this.j0;
            if (io0Var4 != null) {
                io0Var4.updateColors();
            }
            if (this.T0) {
                i = l8c.Fl;
            } else {
                i = l8c.Ke;
            }
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = this.n1;
            se1Var.g(chatActivityEnterView.M0(i), chatActivityEnterView.M0(l8c.Of), -1);
            textPaint.setColor(chatActivityEnterView.M0(l8c.ag));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = l8c.bg;
                l8c.B1(chatActivityEnterView.M0(i2), shapeDrawable);
            } else {
                int M = cn.M(5.0f);
                i2 = l8c.bg;
                this.c = l8c.Z(M, chatActivityEnterView.M0(i2));
            }
            int M0 = chatActivityEnterView.M0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && M0 != this.i1) {
                this.i1 = M0;
                drawable3.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.M0(l8c.Le));
            if (this.T0) {
                i3 = l8c.Fl;
            } else {
                i3 = l8c.Ke;
            }
            this.s.setColor(chatActivityEnterView.M0(i3));
            if (this.T0) {
                i4 = l8c.Fl;
            } else {
                i4 = l8c.Ke;
            }
            this.w.setColor(chatActivityEnterView.M0(i4));
            if (this.T0) {
                i5 = l8c.Fl;
            } else {
                i5 = l8c.Ke;
            }
            int M02 = chatActivityEnterView.M0(i5);
            if (!this.k1 || M02 != this.j1) {
                this.k1 = true;
                this.j1 = M02;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(new PorterDuffColorFilter(M02, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(M02, mode));
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.H && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
