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
public final class l extends FrameLayout implements c6c {
    private final Path A0;
    public final Matrix B0;
    public float C0;
    public final Paint D0;
    public final Paint E0;
    public final Paint F0;
    public final RectF G0;
    public final td1 H;
    public hn0 H0;
    public final Drawable I;
    public final RectF I0;
    public final Drawable J;
    public final Paint J0;
    public final k K;
    private final Path K0;
    public boolean L;
    private final Path L0;
    public int M;
    public final hn M0;
    public final RectF N;
    public final hn N0;
    public final RectF O;
    public final hn O0;
    public rzc P;
    public int P0;
    public dt1 Q;
    public final int[] Q0;
    public final int[] R;
    public final int[] R0;
    public final int[] S;
    public an0 S0;
    public final int[] T;
    public boolean T0;
    public long U;
    public hn0 U0;
    private final Path V;
    public hn0 V0;
    public final float[] W;
    public boolean W0;
    public int X0;
    public final Paint Y0;
    public final Paint Z0;
    public l12 a;
    public final float[] a0;
    public final Paint a1;
    public pr5 b;
    public final hn b0;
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
    public final hn0[] g1;
    public float h;
    public boolean h0;
    public final pvf h1;
    public final RectF i0;
    public int i1;
    public hn0 j0;
    public int j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public boolean l1;
    public final Paint m0;
    public boolean m1;
    public final TextPaint n;
    public final hn n0;
    public final ChatActivityEnterView n1;
    public final hn o0;
    public final hn p0;
    public final hn q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    private final Path s0;
    private final Path t0;
    private final Path u0;
    public final Paint v0;
    public final Paint w;
    public final hn w0;
    Path x;
    public final hn x0;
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
        i83 i83Var = i83.h;
        this.b0 = new hn(this, 0L, 350L, i83Var);
        this.c0 = new int[2];
        this.d0 = new int[2];
        this.e0 = new Paint(1);
        this.f0 = new RectF();
        this.i0 = new RectF();
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new hn(this, 0L, 320L, i83Var);
        this.o0 = new hn(this, 0L, 260L, i83.k);
        this.p0 = new hn(this, 0L, 60L, i83Var);
        this.q0 = new hn(this, 0L, 180L, i83Var);
        this.s0 = new Path();
        this.t0 = new Path();
        this.u0 = new Path();
        this.v0 = new Paint(1);
        this.w0 = new hn(this, 0L, 220L, i83Var);
        this.x0 = new hn(this, 0L, 220L, i83Var);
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
        this.M0 = new hn(this, 0L, 380L, i83Var);
        this.N0 = new hn(this, 0L, 300L, i83Var);
        this.O0 = new hn(this, 0L, 180L, i83Var);
        this.P0 = -1;
        this.Q0 = new int[2];
        this.R0 = new int[2];
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Matrix();
        this.d1 = new RectF();
        this.g1 = new hn0[3];
        this.h1 = new pvf((byte) 15);
        k kVar = new k(this, this);
        this.K = kVar;
        c2d.l(this, kVar);
        td1 td1Var = new td1(5);
        this.H = td1Var;
        td1Var.setCallback(this);
        td1Var.p = true;
        td1Var.f(1, chatActivityEnterView.S, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231650);
        chatActivityEnterView.M4 = drawable;
        m7c.x(this, drawable, j6c.Me, chatActivityEnterView.N4, PorterDuff.Mode.MULTIPLY);
        this.c = j6c.Y(cm.M(5.0f), chatActivityEnterView.L0(j6c.bg));
        textPaint.setTextSize(cm.M(14.0f));
        this.d = context.getDrawable(2131232822);
        this.e = on6.M0(2131744910, "SlideUpToLock");
        float M = cm.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r2, r2, r2, r2, 0.0f, 0.0f};
        float M2 = cm.M(3.0f);
        this.I = getResources().getDrawable(2131231515).mutate();
        this.J = getResources().getDrawable(2131231523).mutate();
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
        int L0;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.v0;
        fr1.r(paint, style, 1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = j6c.X5;
        float f2 = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (cm.B(chatActivityEnterView.L0(i)) < 0.5f) {
            L0 = this.s.getColor();
        } else {
            L0 = chatActivityEnterView.L0(j6c.Yf);
        }
        paint.setColor(L0);
        paint.setAlpha((int) (Color.alpha(L0) * f));
    }

    public final void a() {
        if (!this.s0.isEmpty()) {
            return;
        }
        float O = cm.O(0.3f);
        float O2 = cm.O(3.9f) + O;
        float O3 = cm.O(6.2f);
        float O4 = cm.O(4.6f);
        Path path = this.s0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -cm.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, cm.O(2.1f));
        path.lineTo(O2 + f, cm.O(2.1f));
        float f2 = -cm.O(0.6f);
        float O5 = O - cm.O(2.6f);
        Path path2 = this.t0;
        path2.moveTo(O - cm.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - cm.O(3.2f), f2 - cm.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - cm.O(3.2f), cm.O(4.0f) + f2);
        this.u0.moveTo(-cm.O(5.0f), cm.O(4.0f));
        this.u0.lineTo(0.0f, 0.0f);
        this.u0.lineTo(cm.O(5.0f), cm.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, hn0 hn0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        zm0 zm0Var;
        int i7;
        int i8;
        hn0 hn0Var2;
        float f6;
        byte b;
        float f7;
        int i9 = j6c.X5;
        float f8 = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        if (cm.B(chatActivityEnterView.L0(i9)) < 0.5f) {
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
            s8d s8dVar = chatActivityEnterView.u1;
            if (s8dVar != null && (((b = s8dVar.c) == 2 || b == 3) && !s8dVar.Q)) {
                float O = cm.O(1.2f);
                if (z) {
                    f7 = 0.36f;
                } else {
                    f7 = 0.12f;
                }
                paint.setShadowLayer(O, 0.0f, 0.0f, j6c.p1(f7 * 1.0f, -16777216));
            } else {
                float O2 = cm.O(8.0f);
                float O3 = cm.O(2.0f);
                if (z) {
                    f6 = 0.4f;
                } else {
                    f6 = 0.16f;
                }
                paint.setShadowLayer(O2, 0.0f, O3, j6c.p1(f6 * 1.0f, -16777216));
            }
            canvas.drawPath(this.b1, paint);
            canvas.restore();
        }
        canvas.save();
        canvas.clipPath(this.b1);
        RectF rectF2 = this.d1;
        if (hn0Var != null) {
            this.b1.computeBounds(rectF2, true);
            f5 = 0.5f;
            hn0Var.setBounds(((int) rectF2.left) - cm.M(3.0f), ((int) rectF2.top) - cm.M(3.0f), cm.M(3.0f) + ((int) rectF2.right), cm.M(3.0f) + ((int) rectF2.bottom));
            hn0Var.setAlpha(255);
            hn0Var.draw(canvas);
        } else {
            f5 = 0.5f;
        }
        if (this.e1) {
            dd2 H0 = chatActivityEnterView.H0();
            if (H0 != null && (hn0Var2 = H0.r) != null) {
                zm0Var = hn0Var2.w;
            } else {
                zm0Var = null;
            }
            if (zm0Var instanceof n12) {
                zm0Var = ((n12) zm0Var).a;
            }
            if (zm0Var != null) {
                i7 = zm0Var.j();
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
            i = lq2.o(i7, Math.max(alpha, i8));
        } else if (z) {
            i = -1943655888;
        } else {
            i = -989855745;
        }
        if (chatActivityEnterView.i3()) {
            float f9 = ChatActivityEnterView.j9;
            if (f9 > 0.0f) {
                if (z) {
                    i6 = -394624370;
                } else {
                    i6 = -253104912;
                }
                i = lq2.f(Math.min(1.0f, f9), i, i6);
            }
        }
        Paint paint2 = this.Y0;
        paint2.setColor(i);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        boolean z2 = this.e1;
        Paint paint3 = this.Z0;
        if (z2) {
            fr1.r(paint3, Paint.Style.STROKE, 2.0f);
            LinearGradient linearGradient = ChatActivityEnterView.m9;
            if (linearGradient == null || ChatActivityEnterView.n9 != rectF2.top || ChatActivityEnterView.o9 != rectF2.bottom || ChatActivityEnterView.p9 != z) {
                ChatActivityEnterView.n9 = rectF2.top;
                ChatActivityEnterView.o9 = rectF2.bottom;
                ChatActivityEnterView.p9 = z;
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
                ChatActivityEnterView.m9 = linearGradient2;
                linearGradient = linearGradient2;
            }
            paint3.setShader(linearGradient);
            paint3.setAlpha(255);
            canvas.drawPath(this.b1, paint3);
            paint3.setShader(null);
        }
        canvas.restore();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(Math.max(1.0f, cm.O(f5)));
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
        if (chatActivityEnterView.B8) {
            paint = chatActivityEnterView.z8;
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
        rectF.inset(-cm.M(3.0f), -cm.M(3.0f));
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
        float i = Utilities.i((f4 - 0.55f) / 0.45f, 1.0f, 0.0f) * this.w0.d(z);
        this.C0 = i;
        if (i <= 0.01f) {
            return;
        }
        a();
        setupHintPaint(i);
        float M = (f2 + f3) - cm.M(17.0f);
        canvas.save();
        canvas.translate(Math.round(f), M - (i() * cm.O(2.5f)));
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
        hn hnVar = this.M0;
        hnVar.getClass();
        float e = hnVar.e(false, 0.0f);
        ChatActivityEnterView chatActivityEnterView = this.n1;
        RectF rectF = chatActivityEnterView.J4;
        float d = this.N0.d(chatActivityEnterView.W1);
        if (this.P0 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.O0.d(z);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        RectF rectF2 = this.I0;
        if (i > 0 && !rectF.isEmpty()) {
            float width = rectF.width();
            float measuredWidth = getMeasuredWidth() - rectF.right;
            rectF2.set(measuredWidth, rectF.top, width + measuredWidth, rectF.bottom);
            float U1 = (1.0f - (d2 * 0.06f)) * cm.U1(0.6f, 1.0f, e);
            canvas2.save();
            canvas2.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            float f2 = e * 255.0f;
            int i2 = (int) f2;
            hn0 hn0Var = this.H0;
            if (hn0Var != null) {
                c = 0;
                f = 0.0f;
                hn0Var.setBounds((int) (rectF2.left - cm.O(3.0f)), (int) (rectF2.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF2.right), (int) (cm.O(3.0f) + rectF2.bottom));
                this.H0.setAlpha(i2);
                this.H0.draw(canvas2);
            } else {
                c = 0;
                f = 0.0f;
                Paint paint2 = this.r;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * e));
                canvas2.drawRoundRect(rectF2, rectF2.width() / 2.0f, rectF2.width() / 2.0f, paint2);
                paint2.setAlpha(alpha);
            }
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            if (d < 1.0f) {
                Paint.Style style = Paint.Style.STROKE;
                Paint paint3 = this.J0;
                fr1.r(paint3, style, 1.66f);
                paint3.setStrokeCap(Paint.Cap.ROUND);
                paint3.setStrokeJoin(Paint.Join.ROUND);
                paint3.setColor(this.s.getColor());
                paint3.setAlpha((int) ((1.0f - d) * Color.alpha(paint.getColor()) * e));
                canvas2.save();
                float U12 = cm.U1(1.0f, 0.6f, d);
                canvas2.scale(U12, U12, centerX, centerY);
                float O = cm.O(3.6f) + centerX;
                float O2 = centerY - cm.O(5.85f);
                float O3 = cm.O(5.85f) + centerY;
                float O4 = cm.O(4.3f);
                canvas2.drawLine(O - O4, O3, O, O2, paint3);
                canvas.drawLine(O, O2, O + O4, O3, paint3);
                float f3 = O4 * 0.6f;
                canvas.drawLine(O - f3, cm.O(1.9f) + centerY, O + f3, cm.O(1.9f) + centerY, paint3);
                float O5 = centerY - cm.O(0.6f);
                float O6 = centerX - cm.O(2.6f);
                canvas.drawLine(centerX - cm.O(9.4f), O5, O6, O5, paint3);
                canvas.drawLine(O6 - cm.O(2.6f), O5 - cm.O(2.6f), O6, O5, paint3);
                canvas2 = canvas;
                canvas2.drawLine(O6 - cm.O(2.6f), cm.O(2.6f) + O5, O6, O5, paint3);
                canvas2.restore();
            }
            if (d > f) {
                float U13 = cm.U1(0.6f, 1.0f, d) * 0.9285f;
                Drawable drawable = this.I;
                int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / 2.0f) * U13);
                int intrinsicHeight = (int) ((drawable.getIntrinsicHeight() / 2.0f) * U13);
                int i3 = (int) centerX;
                int i4 = (int) centerY;
                drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                drawable.setAlpha((int) (f2 * d));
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
        chatActivityEnterView.y0(this, canvas2, iArr[c], iArr[1], -100000.0f, iArr2[1]);
    }

    public final hn0 g(int i) {
        jn0 jn0Var = this.n1.N1;
        if (jn0Var == null) {
            return null;
        }
        hn0[] hn0VarArr = this.g1;
        if (hn0VarArr[i] == null) {
            hn0 c = jn0Var.c(this, this.h1, false);
            hn0VarArr[i] = c;
            c.s(0.0f);
            hn0VarArr[i].c0 = 0.0f;
        }
        return hn0VarArr[i];
    }

    public final void h() {
        l12 l12Var = this.a;
        if (l12Var != null) {
            l12Var.u0 = new e12(this, l12Var, (byte) 1);
            l12Var.f(true);
            this.a = null;
        }
        pr5 pr5Var = this.b;
        if (pr5Var != null) {
            pr5Var.u0 = new f12(this, pr5Var, (byte) 2);
            pr5Var.f(true);
            this.b = null;
        }
    }

    public final int j(float f, float f2) {
        RectF rectF = this.I0;
        if (!rectF.isEmpty() && this.M0.c >= 0.8f) {
            RectF rectF2 = cm.P;
            rectF2.set(rectF);
            rectF2.inset(-cm.M(6.0f), -cm.M(6.0f));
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
        zw1 zw1Var = chatActivityEnterView.H3;
        int i2 = 2131743102;
        if (chatActivityEnterView.i3()) {
            pr5 pr5Var = new pr5(getContext(), 3);
            pr5Var.s(13.0f);
            if (zw1Var == null || cm.B(chatActivityEnterView.L0(j6c.X5)) >= 0.5f) {
                chatActivityEnterView.setHintGlass(pr5Var);
            } else {
                jn0 jn0Var = zw1Var.O;
                nn0 nn0Var = new nn0(chatActivityEnterView.N4);
                nn0Var.e = new dz1((byte) 1);
                nn0Var.d(872415231, 872415231);
                nn0Var.c(452984831, 452984831);
                nn0Var.b(808661811, 805306368);
                nn0Var.n = cm.O(6.0f);
                nn0Var.r = 0.0f;
                nn0Var.f = 1.0f;
                nn0Var.h = 1.0f;
                pr5Var.l(jn0Var, nn0Var);
            }
            pr5Var.r(true);
            if (chatActivityEnterView.Y2()) {
                i2 = 2131743101;
            }
            pr5Var.v(cm.V2(on6.M0(i2, null)));
            pr5Var.h = pr5.a(pr5Var.getText(), pr5Var.getTextPaint());
            if (chatActivityEnterView.Y2()) {
                pr5Var.m();
            }
            if (!chatActivityEnterView.Y2()) {
                ep7.e1().edit().putInt("voiceoncehint", ep7.e1().getInt("voiceoncehint", 0) + 1).apply();
            }
            addView(pr5Var, zdf.e(-1, 200, 48));
            this.b = pr5Var;
            this.L = true;
            pr5Var.u0 = new f12(this, pr5Var, (byte) 1);
            RectF rectF = this.O;
            m(pr5Var, rectF.centerX(), rectF.top - cm.M(4.0f));
            return;
        }
        l12 l12Var = new l12(getContext());
        this.b = l12Var;
        l12Var.p(1.0f, 0.0f);
        this.b.r(true);
        this.b.o(15.0f, 8.0f, 8.0f, 8.0f);
        if (chatActivityEnterView.g1) {
            if (chatActivityEnterView.Y2()) {
                i2 = 2131743101;
            }
        } else {
            if (chatActivityEnterView.S) {
                i = 2131743029;
            } else {
                i = 2131743030;
            }
            i2 = i;
        }
        this.b.v(cm.V2(on6.M0(i2, null)));
        pr5 pr5Var2 = this.b;
        pr5Var2.h = pr5.a(pr5Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.Y2()) {
            this.b.m();
        } else {
            ep7.e1().edit().putInt("voiceoncehint", ep7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        pr5 pr5Var3 = this.b;
        pr5Var3.u0 = new f12(this, pr5Var3, (byte) 0);
        pr5Var3.x();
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
        jz1 jz1Var = this.n1.j1;
        if (jz1Var != null) {
            pzc pzcVar = jz1Var.c0;
            if (jz1Var.a0 && pzcVar.a()) {
                int[] iArr = this.R;
                jz1Var.getLocationInWindow(iArr);
                int[] iArr2 = this.S;
                getLocationInWindow(iArr2);
                int i9 = 0;
                float f6 = iArr[0] - iArr2[0];
                int i10 = 1;
                float f7 = iArr[1] - iArr2[1];
                Paint paint = pzcVar.j;
                RectF rectF = pzcVar.a;
                if (pzcVar.e != null && pzcVar.d != null) {
                    float uptimeMillis = ((float) (SystemClock.uptimeMillis() - pzcVar.g)) / 1000.0f;
                    float f8 = cm.p;
                    float width = rectF.width() / pzcVar.b;
                    float f9 = pzcVar.k;
                    if (f9 >= 0.0f) {
                        height = Math.min(f9, rectF.height() / 2.0f);
                    } else {
                        height = rectF.height() / 2.0f;
                    }
                    float f10 = height;
                    int i11 = pzcVar.b * pzcVar.c;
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
                            int i18 = pzcVar.b;
                            int i19 = i10;
                            float e = cyb.e(i17 % i18, 0.5f, width, rectF.left);
                            float height2 = (rectF.height() * (((i17 / i18) + 0.5f) / pzcVar.c)) + rectF.top;
                            float max = Math.max(0.0f, Math.abs(height2 - ((rectF.height() / 2.0f) + rectF.top)) - ((rectF.height() / 2.0f) - f10));
                            float f11 = f7;
                            float sqrt = f10 - ((float) Math.sqrt(Math.max((f10 * f10) - (max * max), 0.0f)));
                            if (i14 == 0) {
                                sqrt = -sqrt;
                            }
                            RectF rectF2 = rectF;
                            int max2 = (((pzcVar.b * i14) + ((int) Math.max(0.0d, Math.min(pzcVar.b - 1, Math.floor(((sqrt + e) - rectF.left) / width))))) * 3) + i15;
                            float f12 = pzcVar.e[max2];
                            if (f12 >= -1000000.0f && (i7 = (i6 = pzcVar.d[i17]) >>> 24) >= 3) {
                                int floatToIntBits = ((-1640531535) * i17) ^ Float.floatToIntBits(f12);
                                float b = pzc.b(floatToIntBits, i19);
                                float b2 = pzc.b(floatToIntBits, 2);
                                float b3 = pzc.b(floatToIntBits, 3);
                                float b4 = pzc.b(floatToIntBits, 4);
                                float b5 = pzc.b(floatToIntBits, 5);
                                float b6 = pzc.b(floatToIntBits, 6);
                                float f13 = (0.08f * b) + f12 + 0.012f;
                                float f14 = pzcVar.f[max2];
                                if (f14 >= 0.0f && f13 > f14) {
                                    i = i11;
                                    i3 = i17;
                                    f = f6;
                                    i2 = i12;
                                } else {
                                    float f15 = uptimeMillis - f13;
                                    float f16 = 1.0f;
                                    if (f15 < 0.0f) {
                                        f5 = width + 1.0f;
                                        i8 = i6;
                                        f = f6;
                                        f4 = 1.0f;
                                    } else {
                                        float f17 = f15 / (((b2 * 0.6f) + 0.7f) * 0.85f);
                                        if (f17 < 1.0f) {
                                            if (i14 == 0) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = 1.0f;
                                            }
                                            i8 = i6;
                                            e = (((46.0f * b5) + 24.0f) * f2 * f8 * 0.5f * f15 * f15) + (((b3 * 30.0f) + 4.0f) * f2 * f8 * f15) + e + cyb.C((float) Math.sin((b5 * 6.283f) + (7.0f * f15)), 6.0f, f17, f8);
                                            height2 = ((-((70.0f * b6) + 40.0f)) * f8 * 0.5f * f15 * f15) + ((-((b4 * 40.0f) + 12.0f)) * f8 * f15) + height2 + cyb.C((float) Math.cos((6.283f * b6) + (5.0f * f15)), 6.0f, f17, f8);
                                            float A = cyb.A(f17, -0.6999999f, 1.05f, width);
                                            if (b > 0.93f) {
                                                f3 = 1.6f;
                                            } else {
                                                f3 = 1.0f;
                                            }
                                            float f18 = A * f3;
                                            f = f6;
                                            f4 = 1.0f;
                                            float j = xv2.j(f17, 0.4f, 0.6f, 1.0f, 0.0f);
                                            f16 = 1.0f - ((3.0f - (j * 2.0f)) * (j * j));
                                            f5 = f18;
                                        }
                                    }
                                    int i20 = (int) (i7 * f16 * f4);
                                    if (i20 > 0) {
                                        int i21 = (i20 << 24) | (i8 & 16777215);
                                        if (!z) {
                                            paint.setColor(i21);
                                            float f19 = e + f;
                                            float f20 = f5 / 2.0f;
                                            float f21 = height2 + f11;
                                            i3 = i17;
                                            i2 = i12;
                                            i = i11;
                                            canvas.drawRect(f19 - f20, f21 - f20, f19 + f20, f21 + f20, paint);
                                        } else {
                                            i = i11;
                                            float f22 = height2;
                                            i2 = i12;
                                            i3 = i17;
                                            float[] fArr = pzcVar.h;
                                            if (fArr != null && fArr.length >= (i16 + 1) * 12) {
                                                i5 = 0;
                                                i4 = 1;
                                            } else {
                                                i4 = 1;
                                                int max3 = Math.max(4096, (i16 + 1) << 1);
                                                float[] fArr2 = new float[max3 * 12];
                                                int[] iArr3 = new int[max3 * 6];
                                                float[] fArr3 = pzcVar.h;
                                                if (fArr3 != null) {
                                                    i5 = 0;
                                                    System.arraycopy(fArr3, 0, fArr2, 0, i16 * 12);
                                                    System.arraycopy(pzcVar.i, 0, iArr3, 0, i16 * 6);
                                                } else {
                                                    i5 = 0;
                                                }
                                                pzcVar.h = fArr2;
                                                pzcVar.i = iArr3;
                                                fArr = fArr2;
                                            }
                                            float f23 = f5 / 2.0f;
                                            float f24 = (e + f) - f23;
                                            float f25 = (f22 + f11) - f23;
                                            float f26 = f24 + f5;
                                            float f27 = f5 + f25;
                                            int i22 = i16 * 12;
                                            fArr[i22] = f24;
                                            fArr[i22 + 1] = f25;
                                            fArr[i22 + 2] = f26;
                                            fArr[i22 + 3] = f25;
                                            fArr[i22 + 4] = f24;
                                            fArr[i22 + 5] = f27;
                                            fArr[i22 + 6] = f26;
                                            fArr[i22 + 7] = f25;
                                            fArr[i22 + 8] = f24;
                                            fArr[i22 + 9] = f27;
                                            fArr[i22 + 10] = f26;
                                            fArr[i22 + 11] = f27;
                                            int i23 = i16 * 6;
                                            for (int i24 = i5; i24 < 6; i24++) {
                                                pzcVar.i[i23 + i24] = i21;
                                            }
                                            i16++;
                                            i17 = i3 + 1;
                                            int i25 = i5;
                                            i11 = i;
                                            i9 = i25;
                                            i12 = i2;
                                            i10 = i4;
                                            f6 = f;
                                            f7 = f11;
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
                                f7 = f11;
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
                            f7 = f11;
                            rectF = rectF2;
                        }
                        i12++;
                        i11 = i11;
                        i9 = i9;
                        i13 = i16;
                        f6 = f6;
                    }
                    if (z && i13 > 0) {
                        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i13 * 12, pzcVar.h, 0, null, 0, pzcVar.i, 0, null, 0, 0, paint);
                    }
                }
                invalidate();
            }
        }
    }

    public final void m(pr5 pr5Var, float f, float f2) {
        int M;
        if (getMeasuredWidth() > 0) {
            M = Math.max(cm.M(2.0f), Math.round((getMeasuredWidth() - f) - cm.O(25.0f)));
        } else {
            M = cm.M(8.0f);
        }
        if (pr5Var.getPaddingRight() != M || pr5Var.getPaddingLeft() != cm.M(8.0f)) {
            pr5Var.setPadding(cm.M(8.0f), 0, M, 0);
        }
        pr5Var.y(f, f2, true);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r69) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(250.0f);
        if (this.M != size) {
            this.M = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, cm.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
        zw1 zw1Var = chatActivityEnterView.H3;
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
                        chatActivityEnterView.e2(!chatActivityEnterView.W1, true);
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
                RectF rectF3 = cm.P;
                rectF3.set(rectF);
                rectF3.inset(-cm.M(10.0f), -cm.M(10.0f));
                if (!rectF.isEmpty() && rectF3.contains(x, y)) {
                    z = true;
                } else {
                    z = false;
                }
                this.m1 = z;
            }
            if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f) {
                RectF rectF4 = cm.P;
                rectF4.set(rectF2);
                if (chatActivityEnterView.i3()) {
                    rectF4.inset(-cm.M(4.0f), -cm.M(4.0f));
                }
                boolean contains = rectF4.contains(x, y);
                this.l1 = contains;
                if (contains && this.P != null && chatActivityEnterView.i3()) {
                    rzc rzcVar = this.P;
                    if (!rzcVar.H) {
                        rzcVar.H = true;
                        rzcVar.a.invalidate();
                        dt1 dt1Var = rzcVar.b;
                        if (dt1Var != null) {
                            dt1Var.invalidate();
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF5 = cm.P;
            rectF5.set(rectF);
            rectF5.inset(-cm.M(10.0f), -cm.M(10.0f));
            if (this.m1 && rectF5.contains(x, y)) {
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    this.l1 = false;
                    this.m1 = false;
                    if (chatActivityEnterView.x3) {
                        if (!chatActivityEnterView.T6) {
                            yz1 yz1Var = chatActivityEnterView.I0;
                            if (yz1Var != null && yz1Var.length() != 0) {
                                chatActivityEnterView.q0(true, true);
                                ns3 ns3Var = chatActivityEnterView.m1;
                                if (ns3Var != null && ns3Var.s0 && ns3Var.r == 1) {
                                    ns3Var.w();
                                }
                            } else {
                                chatActivityEnterView.o0();
                                return true;
                            }
                        } else {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.E0().M(true);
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
                    if (chatActivityEnterView.i3() && !chatActivityEnterView.z7) {
                        chatActivityEnterView.N2(true);
                        Choreographer.getInstance().postFrameCallback(new g12(this, (byte) 0));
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
                                    if (chatActivityEnterView2.Y2() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.Z0() || (chatActivityEnterView2.y7 && chatActivityEnterView2.z7)) {
                                            lVar.k();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        ep7.e1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.s0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    l12 l12Var = this.a;
                    if (l12Var != null && l12Var.c0) {
                        h();
                    }
                    if (chatActivityEnterView.M1) {
                        chatActivityEnterView.e2(false, false);
                        cm.r(chatActivityEnterView.Z1);
                        chatActivityEnterView.X1(true);
                    }
                    vl9 vl9Var = chatActivityEnterView.l1;
                    if (vl9Var != null) {
                        vl9Var.setPlaying(false);
                    }
                    if (MediaController.x().J() && (chatActivityEnterView.l1.getAudioLeft() > 0.01f || chatActivityEnterView.l1.getAudioRight() < 0.99f)) {
                        e02 e02Var = new e02(this, runnable, (byte) 3);
                        if (ep7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, getContext());
                            String M0 = on6.M0(2131745954, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131745955, null);
                            alertDialog$Builder.j(on6.M0(2131747437, null), new wf1(e02Var, (byte) 14));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } else {
                            e02Var.run();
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
            td1 td1Var = this.H;
            if (z2 && rectF2.contains(x, y) && chatActivityEnterView.i3()) {
                rzc rzcVar2 = this.P;
                if (rzcVar2 != null && rzcVar2.H) {
                    rzcVar2.H = false;
                    rzcVar2.a.invalidate();
                    dt1 dt1Var2 = rzcVar2.b;
                    if (dt1Var2 != null) {
                        dt1Var2.invalidate();
                    }
                }
                if (chatActivityEnterView.X2()) {
                    chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                } else {
                    boolean z3 = !chatActivityEnterView.S;
                    chatActivityEnterView.S = z3;
                    td1Var.f(1, z3, false);
                    l47 d0 = l47.d0(chatActivityEnterView.U);
                    long j3 = chatActivityEnterView.I3;
                    if (zw1Var != null && zw1Var.A4) {
                        j2 = zw1Var.c();
                    }
                    d0.h2(j3, j2, chatActivityEnterView.S);
                }
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                h();
                SharedPreferences e1 = ep7.e1();
                if (chatActivityEnterView.Y2() && e1.getInt("vmonceonhint", 0) < 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                e1.edit().putInt("voiceoncehint", Math.max(3, e1.getInt("voiceoncehint", 0))).putInt("vmonceonhint", e1.getInt("vmonceonhint", 0) + i).apply();
                if (i != 0) {
                    cm.g3(new Runnable(this) {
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
                                    if (chatActivityEnterView2.Y2() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.Z0() || (chatActivityEnterView2.y7 && chatActivityEnterView2.z7)) {
                                            lVar.k();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        ep7.e1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.s0(0);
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
                td1Var.f(1, z4, true);
                l47 d02 = l47.d0(chatActivityEnterView.U);
                long j4 = chatActivityEnterView.I3;
                if (zw1Var != null && zw1Var.A4) {
                    j2 = zw1Var.c();
                }
                d02.h2(j4, j2, chatActivityEnterView.S);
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
                rzc rzcVar3 = this.P;
                if (rzcVar3 != null && rzcVar3.H) {
                    rzcVar3.H = false;
                    rzcVar3.a.invalidate();
                    dt1 dt1Var3 = rzcVar3.b;
                    if (dt1Var3 != null) {
                        dt1Var3.invalidate();
                    }
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.l1 = false;
            this.m1 = false;
            rzc rzcVar4 = this.P;
            if (rzcVar4 != null && rzcVar4.H) {
                rzcVar4.H = false;
                rzcVar4.a.invalidate();
                dt1 dt1Var4 = rzcVar4.b;
                if (dt1Var4 != null) {
                    dt1Var4.invalidate();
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

    public void setBlurredBackgroundFactory(jn0 jn0Var) {
        this.T0 = true;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        chatActivityEnterView.N1 = jn0Var;
        an0 an0Var = this.S0;
        if (an0Var == null) {
            an0Var = new an0(j6c.Le, chatActivityEnterView.N4);
            this.S0 = an0Var;
        }
        hn0 c = jn0Var.c(this, an0Var, false);
        this.U0 = c;
        c.s(cm.M(18.0f));
        this.U0.r(cm.M(3.0f));
        hn0 c2 = jn0Var.c(this, this.S0, false);
        this.V0 = c2;
        c2.s(cm.M(18.0f));
        this.V0.r(cm.M(3.0f));
        hn0 c3 = jn0Var.c(this, this.S0, false);
        this.H0 = c3;
        c3.s(cm.M(18.0f));
        this.H0.r(cm.M(3.0f));
        hn0 c4 = jn0Var.c(this, this.S0, false);
        this.j0 = c4;
        c4.s(cm.M(18.0f));
        hn0 hn0Var = this.j0;
        hn0Var.c0 = 0.0f;
        hn0Var.r(cm.M(3.0f));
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
        td1 td1Var = this.H;
        if (td1Var != null && (textPaint = this.n) != null && (drawable = this.I) != null && (drawable2 = this.J) != null) {
            an0 an0Var = this.S0;
            if (an0Var != null) {
                an0Var.d();
            }
            hn0 hn0Var = this.U0;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            hn0 hn0Var2 = this.V0;
            if (hn0Var2 != null) {
                hn0Var2.updateColors();
            }
            hn0 hn0Var3 = this.H0;
            if (hn0Var3 != null) {
                hn0Var3.updateColors();
            }
            hn0 hn0Var4 = this.j0;
            if (hn0Var4 != null) {
                hn0Var4.updateColors();
            }
            if (this.T0) {
                i = j6c.Fl;
            } else {
                i = j6c.Ke;
            }
            float f = ChatActivityEnterView.j9;
            ChatActivityEnterView chatActivityEnterView = this.n1;
            td1Var.g(chatActivityEnterView.L0(i), chatActivityEnterView.L0(j6c.Of), -1);
            textPaint.setColor(chatActivityEnterView.L0(j6c.ag));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = j6c.bg;
                j6c.A1(chatActivityEnterView.L0(i2), shapeDrawable);
            } else {
                int M = cm.M(5.0f);
                i2 = j6c.bg;
                this.c = j6c.Y(M, chatActivityEnterView.L0(i2));
            }
            int L0 = chatActivityEnterView.L0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && L0 != this.i1) {
                this.i1 = L0;
                drawable3.setColorFilter(new PorterDuffColorFilter(L0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.L0(j6c.Le));
            if (this.T0) {
                i3 = j6c.Fl;
            } else {
                i3 = j6c.Ke;
            }
            this.s.setColor(chatActivityEnterView.L0(i3));
            if (this.T0) {
                i4 = j6c.Fl;
            } else {
                i4 = j6c.Ke;
            }
            this.w.setColor(chatActivityEnterView.L0(i4));
            if (this.T0) {
                i5 = j6c.Fl;
            } else {
                i5 = j6c.Ke;
            }
            int L02 = chatActivityEnterView.L0(i5);
            if (!this.k1 || L02 != this.j1) {
                this.k1 = true;
                this.j1 = L02;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(new PorterDuffColorFilter(L02, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(L02, mode));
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
