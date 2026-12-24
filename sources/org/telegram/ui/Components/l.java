package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class l extends FrameLayout implements h0c {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public jm0 D0;
    public final zc1 E;
    public boolean E0;
    public final Drawable F;
    public qm0 F0;
    public final Drawable G;
    public qm0 G0;
    public final k H;
    public boolean H0;
    public int I;
    public int I0;
    public final RectF J;
    public final Paint J0;
    public final RectF K;
    public final Paint K0;
    public long L;
    public final Paint L0;
    private final Path M;
    private final Path M0;
    public final float[] N;
    public final Matrix N0;
    public final float[] O;
    public final RectF O0;
    public final gn P;
    public final qm0[] P0;
    public final RectF Q;
    public final mo7 Q0;
    public qm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final gn V;
    public boolean V0;
    public final gn W;
    public final ChatActivityEnterView W0;
    public d02 a;
    public final gn a0;
    public d02 b;
    public final gn b0;
    public ShapeDrawable c;
    public boolean c0;
    public final Drawable d;
    private final Path d0;
    public final String e;
    private final Path e0;
    public StaticLayout f;
    private final Path f0;
    public final Paint g0;
    public float h;
    public final gn h0;
    public final gn i0;
    public final Paint j0;
    public final Paint k0;
    private final Path l0;
    public final Matrix m0;
    public final TextPaint n;
    public float n0;
    public final Paint o0;
    public final Paint p0;
    public final Paint q0;
    public final Paint r;
    public final RectF r0;
    public final Paint s;
    public qm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final gn x0;
    public final Paint y;
    public final gn y0;
    public final gn z0;

    public l(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.W0 = chatActivityEnterView;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new Paint(1);
        this.J = new RectF();
        this.K = new RectF();
        this.M = new Path();
        this.N = r12;
        this.O = r13;
        a73 a73Var = a73.h;
        this.P = new gn(this, 0L, 350L, a73Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new gn(this, 0L, 320L, a73Var);
        this.W = new gn(this, 0L, 260L, a73.k);
        this.a0 = new gn(this, 0L, 60L, a73Var);
        this.b0 = new gn(this, 0L, 180L, a73Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new gn(this, 0L, 220L, a73Var);
        this.i0 = new gn(this, 0L, 220L, a73Var);
        this.j0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.m0 = new Matrix();
        this.o0 = new Paint();
        this.p0 = new Paint();
        Paint paint2 = new Paint(1);
        this.q0 = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.r0 = new RectF();
        this.t0 = new RectF();
        new TextPaint(1);
        new Paint(1);
        new Paint(1);
        this.u0 = new Paint(1);
        this.v0 = new Path();
        this.w0 = new Path();
        this.x0 = new gn(this, 0L, 380L, a73Var);
        this.y0 = new gn(this, 0L, 300L, a73Var);
        this.z0 = new gn(this, 0L, 180L, a73Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new qm0[3];
        this.Q0 = new mo7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        cvc.l(this, kVar);
        zc1 zc1Var = new zc1(5);
        this.E = zc1Var;
        zc1Var.setCallback(this);
        zc1Var.p = true;
        zc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231650);
        chatActivityEnterView.J4 = drawable;
        r1c.x(this, drawable, p0c.Me, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = p0c.Z(bm.M(5.0f), chatActivityEnterView.J0(p0c.bg));
        textPaint.setTextSize(bm.M(14.0f));
        this.d = context.getDrawable(2131232822);
        this.e = wi6.M0(2131744867, "SlideUpToLock");
        float M = bm.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r3, r3, r3, r3, 0.0f, 0.0f};
        float M2 = bm.M(3.0f);
        this.F = getResources().getDrawable(2131231515).mutate();
        this.G = getResources().getDrawable(2131231523).mutate();
        setWillNotDraw(false);
        updateColors();
    }

    public static float g() {
        float currentTimeMillis = ((float) (System.currentTimeMillis() % 2000)) / 2000.0f;
        if (currentTimeMillis < 0.5f) {
            return (currentTimeMillis * 4.0f) - 1.0f;
        }
        return 3.0f - (currentTimeMillis * 4.0f);
    }

    private void setupHintPaint(float f) {
        int J0;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.g0;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = p0c.X5;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (bm.B(chatActivityEnterView.J0(i)) < 0.5f) {
            J0 = this.s.getColor();
        } else {
            J0 = chatActivityEnterView.J0(p0c.Yf);
        }
        paint.setColor(J0);
        paint.setAlpha((int) (Color.alpha(J0) * f));
    }

    public final void a() {
        if (!this.d0.isEmpty()) {
            return;
        }
        float O = bm.O(0.3f);
        float O2 = bm.O(3.9f) + O;
        float O3 = bm.O(6.2f);
        float O4 = bm.O(4.6f);
        Path path = this.d0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -bm.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, bm.O(2.1f));
        path.lineTo(O2 + f, bm.O(2.1f));
        float f2 = -bm.O(0.6f);
        float O5 = O - bm.O(2.6f);
        Path path2 = this.e0;
        path2.moveTo(O - bm.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - bm.O(3.2f), f2 - bm.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - bm.O(3.2f), bm.O(4.0f) + f2);
        this.f0.moveTo(-bm.O(5.0f), bm.O(4.0f));
        this.f0.lineTo(0.0f, 0.0f);
        this.f0.lineTo(bm.O(5.0f), bm.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, qm0 qm0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        byte b;
        float f6;
        int i3 = p0c.X5;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (bm.B(chatActivityEnterView.J0(i3)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.M0.rewind();
        this.M0.addRoundRect(rectF, f, f, Path.Direction.CW);
        if (f2 != 0.0f) {
            Matrix matrix = this.N0;
            matrix.setRotate(f2, f3, f4);
            this.M0.transform(matrix);
        }
        canvas.save();
        int i4 = Build.VERSION.SDK_INT;
        Path path = this.M0;
        if (i4 >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        Paint paint = this.L0;
        paint.setColor(-16777216);
        q1d q1dVar = chatActivityEnterView.r1;
        if (q1dVar != null && (((b = q1dVar.c) == 2 || b == 3) && !q1dVar.N)) {
            float O = bm.O(1.2f);
            if (z) {
                f6 = 0.36f;
            } else {
                f6 = 0.12f;
            }
            paint.setShadowLayer(O, 0.0f, 0.0f, p0c.p1(f6 * 1.0f, -16777216));
        } else {
            float O2 = bm.O(8.0f);
            float O3 = bm.O(2.0f);
            if (z) {
                f5 = 0.4f;
            } else {
                f5 = 0.16f;
            }
            paint.setShadowLayer(O2, 0.0f, O3, p0c.p1(f5 * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (qm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            qm0Var.setBounds(((int) rectF2.left) - bm.M(3.0f), ((int) rectF2.top) - bm.M(3.0f), bm.M(3.0f) + ((int) rectF2.right), bm.M(3.0f) + ((int) rectF2.bottom));
            qm0Var.setAlpha(255);
            qm0Var.draw(canvas);
        }
        if (z) {
            i = -1943655888;
        } else {
            i = -989855745;
        }
        Paint paint2 = this.J0;
        paint2.setColor(i);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        canvas.restore();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.K0;
        paint3.setStyle(style);
        paint3.setStrokeWidth(Math.max(1.0f, bm.O(0.5f)));
        if (z) {
            i2 = 620756991;
        } else {
            i2 = 385875968;
        }
        paint3.setColor(i2);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.M0, paint3);
    }

    public final void d(Canvas canvas) {
        Paint paint;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (chatActivityEnterView.o7) {
            paint = chatActivityEnterView.m7;
        } else {
            paint = null;
        }
        Path path = this.f0;
        Paint paint2 = this.g0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.r0;
        path.computeBounds(rectF, true);
        rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
        Paint paint3 = this.p0;
        paint3.set(paint);
        int saveLayer = canvas.saveLayer(rectF, paint3);
        canvas.drawPath(this.f0, paint2);
        canvas.restoreToCount(saveLayer);
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!super.dispatchHoverEvent(motionEvent) && !this.H.f(motionEvent)) {
            return false;
        }
        return true;
    }

    public final qm0 e(int i) {
        sm0 sm0Var = this.W0.K1;
        if (sm0Var == null) {
            return null;
        }
        qm0[] qm0VarArr = this.P0;
        if (qm0VarArr[i] == null) {
            qm0 c = sm0Var.c(this, this.Q0, false);
            qm0VarArr[i] = c;
            c.s(0.0f);
            qm0VarArr[i].X = 0.0f;
        }
        return qm0VarArr[i];
    }

    public final void f() {
        d02 d02Var = this.a;
        if (d02Var != null) {
            d02Var.r0 = new yz1(this, d02Var, (byte) 0);
            d02Var.f(true);
            this.a = null;
        }
        d02 d02Var2 = this.b;
        if (d02Var2 != null) {
            d02Var2.r0 = new yz1(this, d02Var2, (byte) 1);
            d02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = bm.P;
            rectF2.set(rectF);
            rectF2.inset(-bm.M(6.0f), -bm.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        f();
        d02 d02Var = new d02(getContext());
        this.b = d02Var;
        d02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        if (z) {
            if (z2) {
                i = 2131743056;
            } else {
                i = 2131743057;
            }
        } else if (z2) {
            i = 2131742984;
        } else {
            i = 2131742985;
        }
        this.b.u(bm.W2(wi6.M0(i, null)));
        d02 d02Var2 = this.b;
        d02Var2.h = in5.a(d02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            d02 d02Var3 = this.b;
            d02Var3.getClass();
            cd9 cd9Var = new cd9(2131624021, bm.M(34.0f), bm.M(34.0f));
            cd9Var.start();
            d02Var3.m(cd9Var);
        } else {
            pk7.e1().edit().putInt("voiceoncehint", pk7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        d02 d02Var4 = this.b;
        d02Var4.r0 = new yz1(this, d02Var4, (byte) 3);
        d02Var4.x();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r57) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, bm.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
        long j;
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ChatActivityEnterView chatActivityEnterView = this.W0;
        RectF rectF = chatActivityEnterView.G4;
        if (chatActivityEnterView.J1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int h = h(x, y);
                this.A0 = h;
                if (h >= 0) {
                    invalidate();
                    return true;
                }
            } else if (this.A0 >= 0) {
                if (actionMasked == 1) {
                    if (h(x, y) >= 0) {
                        chatActivityEnterView.c2(!chatActivityEnterView.T1, true);
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    this.A0 = -1;
                    invalidate();
                    return true;
                }
                if (actionMasked == 3) {
                    this.A0 = -1;
                    invalidate();
                    return true;
                }
                return true;
            }
        }
        int action = motionEvent.getAction();
        RectF rectF2 = this.K;
        if (action == 0) {
            if (chatActivityEnterView.j5) {
                RectF rectF3 = bm.P;
                rectF3.set(rectF);
                rectF3.inset(-bm.M(10.0f), -bm.M(10.0f));
                if (!rectF.isEmpty() && rectF3.contains(x, y)) {
                    z = true;
                } else {
                    z = false;
                }
                this.V0 = z;
            }
            if (chatActivityEnterView.Q && chatActivityEnterView.C2 != null && chatActivityEnterView.b5 > 0.1f) {
                this.U0 = rectF2.contains(x, y);
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF4 = bm.P;
            rectF4.set(rectF);
            rectF4.inset(-bm.M(10.0f), -bm.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (!chatActivityEnterView.Q6) {
                            ty1 ty1Var = chatActivityEnterView.F0;
                            if (ty1Var != null && ty1Var.length() != 0) {
                                chatActivityEnterView.r0(true, true);
                                cq3 cq3Var = chatActivityEnterView.j1;
                                if (cq3Var != null && cq3Var.p0 && cq3Var.r == 1) {
                                    cq3Var.w();
                                }
                            } else {
                                chatActivityEnterView.p0();
                                return true;
                            }
                        } else {
                            chatActivityEnterView.r0(false, true);
                            chatActivityEnterView.D0().M(true);
                        }
                        try {
                            chatActivityEnterView.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                    return true;
                }
                if (chatActivityEnterView.d1) {
                    ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.Z1;
                    if (slideTextView != null) {
                        slideTextView.setEnabled(false);
                    }
                    chatActivityEnterView.O3.E0();
                } else {
                    ep1 ep1Var = new ep1(this, (byte) 18);
                    d02 d02Var = this.a;
                    if (d02Var != null && d02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.c2(false, false);
                        bm.r(chatActivityEnterView.W1);
                        chatActivityEnterView.V1(true);
                    }
                    vg9 vg9Var = chatActivityEnterView.i1;
                    if (vg9Var != null) {
                        vg9Var.setPlaying(false);
                    }
                    if (MediaController.y().J() && (chatActivityEnterView.i1.getAudioLeft() > 0.01f || chatActivityEnterView.i1.getAudioRight() < 0.99f)) {
                        dz1 dz1Var = new dz1(this, ep1Var, (byte) 2);
                        if (pk7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = wi6.M0(2131745940, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131745941, null);
                            alertDialog$Builder.j(wi6.M0(2131747424, null), new bf1(dz1Var, (byte) 14));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } else {
                            dz1Var.run();
                        }
                    } else {
                        ep1Var.run();
                    }
                }
                this.U0 = false;
                this.V0 = false;
                return true;
            } else if (this.U0 && rectF2.contains(x, y)) {
                boolean z2 = !chatActivityEnterView.P;
                chatActivityEnterView.P = z2;
                this.E.f(1, z2, true);
                uz6 e0 = uz6.e0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var != null && zv1Var.y4) {
                    j = zv1Var.c();
                } else {
                    j = 0;
                }
                e0.i2(j2, j, chatActivityEnterView.P);
                if (chatActivityEnterView.P) {
                    i();
                } else {
                    f();
                }
                invalidate();
                this.U0 = false;
                this.V0 = false;
                return true;
            } else {
                this.U0 = false;
                this.V0 = false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.U0 = false;
            this.V0 = false;
        }
        if (this.V0 || this.U0) {
            return true;
        }
        return false;
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setBlurredBackgroundFactory(sm0 sm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = sm0Var;
        jm0 jm0Var = this.D0;
        if (jm0Var == null) {
            jm0Var = new jm0(p0c.Le, chatActivityEnterView.K4);
            this.D0 = jm0Var;
        }
        qm0 c = sm0Var.c(this, jm0Var, false);
        this.F0 = c;
        c.s(bm.M(18.0f));
        this.F0.r(bm.M(3.0f));
        qm0 c2 = sm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(bm.M(18.0f));
        this.G0.r(bm.M(3.0f));
        qm0 c3 = sm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(bm.M(18.0f));
        this.s0.r(bm.M(3.0f));
        qm0 c4 = sm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(bm.M(18.0f));
        qm0 qm0Var = this.R;
        qm0Var.X = 0.0f;
        qm0Var.r(bm.M(3.0f));
        this.H0 = false;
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
        zc1 zc1Var = this.E;
        if (zc1Var != null && (textPaint = this.n) != null && (drawable = this.F) != null && (drawable2 = this.G) != null) {
            jm0 jm0Var = this.D0;
            if (jm0Var != null) {
                jm0Var.d();
            }
            qm0 qm0Var = this.F0;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            qm0 qm0Var2 = this.G0;
            if (qm0Var2 != null) {
                qm0Var2.updateColors();
            }
            qm0 qm0Var3 = this.s0;
            if (qm0Var3 != null) {
                qm0Var3.updateColors();
            }
            qm0 qm0Var4 = this.R;
            if (qm0Var4 != null) {
                qm0Var4.updateColors();
            }
            if (this.E0) {
                i = p0c.Fl;
            } else {
                i = p0c.Ke;
            }
            ChatActivityEnterView chatActivityEnterView = this.W0;
            zc1Var.g(chatActivityEnterView.J0(i), chatActivityEnterView.J0(p0c.Of), -1);
            textPaint.setColor(chatActivityEnterView.J0(p0c.ag));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = p0c.bg;
                p0c.A1(chatActivityEnterView.J0(i2), shapeDrawable);
            } else {
                int M = bm.M(5.0f);
                i2 = p0c.bg;
                this.c = p0c.Z(M, chatActivityEnterView.J0(i2));
            }
            int J0 = chatActivityEnterView.J0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && J0 != this.R0) {
                this.R0 = J0;
                drawable3.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.J0(p0c.Le));
            if (this.E0) {
                i3 = p0c.Fl;
            } else {
                i3 = p0c.Ke;
            }
            this.s.setColor(chatActivityEnterView.J0(i3));
            if (this.E0) {
                i4 = p0c.Fl;
            } else {
                i4 = p0c.Ke;
            }
            this.w.setColor(chatActivityEnterView.J0(i4));
            if (this.E0) {
                i5 = p0c.Fl;
            } else {
                i5 = p0c.Ke;
            }
            int J02 = chatActivityEnterView.J0(i5);
            if (!this.T0 || J02 != this.S0) {
                this.T0 = true;
                this.S0 = J02;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(new PorterDuffColorFilter(J02, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(J02, mode));
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.E && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
