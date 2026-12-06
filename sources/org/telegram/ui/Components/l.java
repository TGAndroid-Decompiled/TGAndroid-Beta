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
public final class l extends FrameLayout implements kvb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public em0 D0;
    public final uc1 E;
    public boolean E0;
    public final Drawable F;
    public lm0 F0;
    public final Drawable G;
    public lm0 G0;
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
    public final zm P;
    public final lm0[] P0;
    public final RectF Q;
    public final ol7 Q0;
    public lm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final zm V;
    public boolean V0;
    public final zm W;
    public final ChatActivityEnterView W0;
    public j02 a;
    public final zm a0;
    public j02 b;
    public final zm b0;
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
    public final zm h0;
    public final zm i0;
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
    public lm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final zm x0;
    public final Paint y;
    public final zm y0;
    public final zm z0;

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
        n63 n63Var = n63.h;
        this.P = new zm(this, 0L, 350L, n63Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new zm(this, 0L, 320L, n63Var);
        this.W = new zm(this, 0L, 260L, n63.k);
        this.a0 = new zm(this, 0L, 60L, n63Var);
        this.b0 = new zm(this, 0L, 180L, n63Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new zm(this, 0L, 220L, n63Var);
        this.i0 = new zm(this, 0L, 220L, n63Var);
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
        this.x0 = new zm(this, 0L, 380L, n63Var);
        this.y0 = new zm(this, 0L, 300L, n63Var);
        this.z0 = new zm(this, 0L, 180L, n63Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new lm0[3];
        this.Q0 = new ol7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        gpc.l(this, kVar);
        uc1 uc1Var = new uc1(5);
        this.E = uc1Var;
        uc1Var.setCallback(this);
        uc1Var.p = true;
        uc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(ul.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231648);
        chatActivityEnterView.J4 = drawable;
        qwb.x(this, drawable, svb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = svb.b0(ul.M(5.0f), chatActivityEnterView.I0(svb.hg));
        textPaint.setTextSize(ul.M(14.0f));
        this.d = context.getDrawable(2131232815);
        this.e = fg6.M0(2131744985, "SlideUpToLock");
        float M = ul.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r3, r3, r3, r3, 0.0f, 0.0f};
        float M2 = ul.M(3.0f);
        this.F = getResources().getDrawable(2131231513).mutate();
        this.G = getResources().getDrawable(2131231521).mutate();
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
        int I0;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.g0;
        paint.setStyle(style);
        paint.setStrokeWidth(ul.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = svb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (ul.B(chatActivityEnterView.I0(i)) < 0.5f) {
            I0 = this.s.getColor();
        } else {
            I0 = chatActivityEnterView.I0(svb.eg);
        }
        paint.setColor(I0);
        paint.setAlpha((int) (Color.alpha(I0) * f));
    }

    public final void a() {
        if (!this.d0.isEmpty()) {
            return;
        }
        float O = ul.O(0.3f);
        float O2 = ul.O(3.9f) + O;
        float O3 = ul.O(6.2f);
        float O4 = ul.O(4.6f);
        Path path = this.d0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -ul.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, ul.O(2.1f));
        path.lineTo(O2 + f, ul.O(2.1f));
        float f2 = -ul.O(0.6f);
        float O5 = O - ul.O(2.6f);
        Path path2 = this.e0;
        path2.moveTo(O - ul.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - ul.O(3.2f), f2 - ul.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - ul.O(3.2f), ul.O(4.0f) + f2);
        this.f0.moveTo(-ul.O(5.0f), ul.O(4.0f));
        this.f0.lineTo(0.0f, 0.0f);
        this.f0.lineTo(ul.O(5.0f), ul.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, lm0 lm0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        byte b;
        float f6;
        int i3 = svb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (ul.B(chatActivityEnterView.I0(i3)) < 0.5f) {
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
        svc svcVar = chatActivityEnterView.r1;
        if (svcVar != null && (((b = svcVar.c) == 2 || b == 3) && !svcVar.K)) {
            float O = ul.O(1.2f);
            if (z) {
                f6 = 0.36f;
            } else {
                f6 = 0.12f;
            }
            paint.setShadowLayer(O, 0.0f, 0.0f, svb.r1(f6 * 1.0f, -16777216));
        } else {
            float O2 = ul.O(8.0f);
            float O3 = ul.O(2.0f);
            if (z) {
                f5 = 0.4f;
            } else {
                f5 = 0.16f;
            }
            paint.setShadowLayer(O2, 0.0f, O3, svb.r1(f5 * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (lm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            lm0Var.setBounds(((int) rectF2.left) - ul.M(3.0f), ((int) rectF2.top) - ul.M(3.0f), ul.M(3.0f) + ((int) rectF2.right), ul.M(3.0f) + ((int) rectF2.bottom));
            lm0Var.setAlpha(255);
            lm0Var.draw(canvas);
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
        paint3.setStrokeWidth(Math.max(1.0f, ul.O(0.5f)));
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
        if (chatActivityEnterView.q7) {
            paint = chatActivityEnterView.o7;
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
        rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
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

    public final lm0 e(int i) {
        nm0 nm0Var = this.W0.K1;
        if (nm0Var == null) {
            return null;
        }
        lm0[] lm0VarArr = this.P0;
        if (lm0VarArr[i] == null) {
            lm0 c = nm0Var.c(this, this.Q0, false);
            lm0VarArr[i] = c;
            c.s(0.0f);
            lm0VarArr[i].Z = 0.0f;
        }
        return lm0VarArr[i];
    }

    public final void f() {
        j02 j02Var = this.a;
        if (j02Var != null) {
            j02Var.r0 = new f02(this, j02Var, (byte) 0);
            j02Var.f(true);
            this.a = null;
        }
        j02 j02Var2 = this.b;
        if (j02Var2 != null) {
            j02Var2.r0 = new f02(this, j02Var2, (byte) 1);
            j02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = ul.P;
            rectF2.set(rectF);
            rectF2.inset(-ul.M(6.0f), -ul.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        f();
        j02 j02Var = new j02(getContext());
        this.b = j02Var;
        j02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        if (z) {
            if (z2) {
                i = 2131743176;
            } else {
                i = 2131743177;
            }
        } else if (z2) {
            i = 2131743104;
        } else {
            i = 2131743105;
        }
        this.b.u(ul.U2(fg6.M0(i, null)));
        j02 j02Var2 = this.b;
        j02Var2.h = uk5.a(j02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            j02 j02Var3 = this.b;
            j02Var3.getClass();
            d99 d99Var = new d99(2131624021, ul.M(34.0f), ul.M(34.0f));
            d99Var.start();
            j02Var3.m(d99Var);
        } else {
            qh7.e1().edit().putInt("voiceoncehint", qh7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        j02 j02Var4 = this.b;
        j02Var4.r0 = new f02(this, j02Var4, (byte) 3);
        j02Var4.w();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r57) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, ul.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
                        chatActivityEnterView.b2(!chatActivityEnterView.T1, true);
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
                RectF rectF3 = ul.P;
                rectF3.set(rectF);
                rectF3.inset(-ul.M(10.0f), -ul.M(10.0f));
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
            RectF rectF4 = ul.P;
            rectF4.set(rectF);
            rectF4.inset(-ul.M(10.0f), -ul.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (!chatActivityEnterView.S6) {
                            az1 az1Var = chatActivityEnterView.F0;
                            if (az1Var != null && az1Var.length() != 0) {
                                chatActivityEnterView.q0(true, true);
                                ip3 ip3Var = chatActivityEnterView.j1;
                                if (ip3Var != null && ip3Var.p0 && ip3Var.r == 1) {
                                    ip3Var.w();
                                }
                            } else {
                                chatActivityEnterView.o0();
                                return true;
                            }
                        } else {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.C0().M(true);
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
                    chatActivityEnterView.O3.U0();
                } else {
                    hp1 hp1Var = new hp1(this, (byte) 18);
                    j02 j02Var = this.a;
                    if (j02Var != null && j02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.b2(false, false);
                        ul.r(chatActivityEnterView.W1);
                        chatActivityEnterView.U1(true);
                    }
                    wc9 wc9Var = chatActivityEnterView.i1;
                    if (wc9Var != null) {
                        wc9Var.setPlaying(false);
                    }
                    if (MediaController.z().J() && (chatActivityEnterView.i1.getAudioLeft() > 0.01f || chatActivityEnterView.i1.getAudioRight() < 0.99f)) {
                        kz1 kz1Var = new kz1(this, hp1Var, (byte) 3);
                        if (qh7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = fg6.M0(2131746023, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131746024, null);
                            alertDialog$Builder.j(fg6.M0(2131747506, null), new gf1(kz1Var, (byte) 14));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                        } else {
                            kz1Var.run();
                        }
                    } else {
                        hp1Var.run();
                    }
                }
                this.U0 = false;
                this.V0 = false;
                return true;
            } else if (this.U0 && rectF2.contains(x, y)) {
                boolean z2 = !chatActivityEnterView.P;
                chatActivityEnterView.P = z2;
                this.E.f(1, z2, true);
                yw6 d0 = yw6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                gw1 gw1Var = chatActivityEnterView.E3;
                if (gw1Var != null && gw1Var.x4) {
                    j = gw1Var.c();
                } else {
                    j = 0;
                }
                d0.h2(j2, j, chatActivityEnterView.P);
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

    public void setBlurredBackgroundFactory(nm0 nm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = nm0Var;
        em0 em0Var = this.D0;
        if (em0Var == null) {
            em0Var = new em0(svb.Re, chatActivityEnterView.K4);
            this.D0 = em0Var;
        }
        lm0 c = nm0Var.c(this, em0Var, false);
        this.F0 = c;
        c.s(ul.M(18.0f));
        this.F0.r(ul.M(3.0f));
        lm0 c2 = nm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(ul.M(18.0f));
        this.G0.r(ul.M(3.0f));
        lm0 c3 = nm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(ul.M(18.0f));
        this.s0.r(ul.M(3.0f));
        lm0 c4 = nm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(ul.M(18.0f));
        lm0 lm0Var = this.R;
        lm0Var.Z = 0.0f;
        lm0Var.r(ul.M(3.0f));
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
        uc1 uc1Var = this.E;
        if (uc1Var != null && (textPaint = this.n) != null && (drawable = this.F) != null && (drawable2 = this.G) != null) {
            em0 em0Var = this.D0;
            if (em0Var != null) {
                em0Var.d();
            }
            lm0 lm0Var = this.F0;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            lm0 lm0Var2 = this.G0;
            if (lm0Var2 != null) {
                lm0Var2.updateColors();
            }
            lm0 lm0Var3 = this.s0;
            if (lm0Var3 != null) {
                lm0Var3.updateColors();
            }
            lm0 lm0Var4 = this.R;
            if (lm0Var4 != null) {
                lm0Var4.updateColors();
            }
            if (this.E0) {
                i = svb.Ll;
            } else {
                i = svb.Qe;
            }
            ChatActivityEnterView chatActivityEnterView = this.W0;
            uc1Var.g(chatActivityEnterView.I0(i), chatActivityEnterView.I0(svb.Uf), -1);
            textPaint.setColor(chatActivityEnterView.I0(svb.gg));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = svb.hg;
                svb.C1(chatActivityEnterView.I0(i2), shapeDrawable);
            } else {
                int M = ul.M(5.0f);
                i2 = svb.hg;
                this.c = svb.b0(M, chatActivityEnterView.I0(i2));
            }
            int I0 = chatActivityEnterView.I0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && I0 != this.R0) {
                this.R0 = I0;
                drawable3.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.I0(svb.Re));
            if (this.E0) {
                i3 = svb.Ll;
            } else {
                i3 = svb.Qe;
            }
            this.s.setColor(chatActivityEnterView.I0(i3));
            if (this.E0) {
                i4 = svb.Ll;
            } else {
                i4 = svb.Qe;
            }
            this.w.setColor(chatActivityEnterView.I0(i4));
            if (this.E0) {
                i5 = svb.Ll;
            } else {
                i5 = svb.Qe;
            }
            int I02 = chatActivityEnterView.I0(i5);
            if (!this.T0 || I02 != this.S0) {
                this.T0 = true;
                this.S0 = I02;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawable.setColorFilter(new PorterDuffColorFilter(I02, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(I02, mode));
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
