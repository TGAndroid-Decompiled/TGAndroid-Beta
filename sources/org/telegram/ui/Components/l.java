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
public final class l extends FrameLayout implements ptb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public am0 D0;
    public final pc1 E;
    public boolean E0;
    public final Drawable F;
    public hm0 F0;
    public final Drawable G;
    public hm0 G0;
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
    public final um P;
    public final hm0[] P0;
    public final RectF Q;
    public final xk7 Q0;
    public hm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final um V;
    public boolean V0;
    public final um W;
    public final ChatActivityEnterView W0;
    public f02 a;
    public final um a0;
    public f02 b;
    public final um b0;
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
    public final um h0;
    public final um i0;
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
    public hm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final um x0;
    public final Paint y;
    public final um y0;
    public final um z0;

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
        k63 k63Var = k63.h;
        this.P = new um(this, 0L, 350L, k63Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new um(this, 0L, 320L, k63Var);
        this.W = new um(this, 0L, 260L, k63.k);
        this.a0 = new um(this, 0L, 60L, k63Var);
        this.b0 = new um(this, 0L, 180L, k63Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new um(this, 0L, 220L, k63Var);
        this.i0 = new um(this, 0L, 220L, k63Var);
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
        this.x0 = new um(this, 0L, 380L, k63Var);
        this.y0 = new um(this, 0L, 300L, k63Var);
        this.z0 = new um(this, 0L, 180L, k63Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new hm0[3];
        this.Q0 = new xk7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        knc.l(this, kVar);
        pc1 pc1Var = new pc1(5);
        this.E = pc1Var;
        pc1Var.setCallback(this);
        pc1Var.p = true;
        pc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pl.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231648);
        chatActivityEnterView.J4 = drawable;
        uub.x(this, drawable, wtb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = wtb.b0(pl.M(5.0f), chatActivityEnterView.I0(wtb.hg));
        textPaint.setTextSize(pl.M(14.0f));
        this.d = context.getDrawable(2131232811);
        this.e = qf6.M0(2131745025, "SlideUpToLock");
        float M = pl.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r3, r3, r3, r3, 0.0f, 0.0f};
        float M2 = pl.M(3.0f);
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
        paint.setStrokeWidth(pl.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = wtb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (pl.B(chatActivityEnterView.I0(i)) < 0.5f) {
            I0 = this.s.getColor();
        } else {
            I0 = chatActivityEnterView.I0(wtb.eg);
        }
        paint.setColor(I0);
        paint.setAlpha((int) (Color.alpha(I0) * f));
    }

    public final void a() {
        if (!this.d0.isEmpty()) {
            return;
        }
        float O = pl.O(0.3f);
        float O2 = pl.O(3.9f) + O;
        float O3 = pl.O(6.2f);
        float O4 = pl.O(4.6f);
        Path path = this.d0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -pl.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, pl.O(2.1f));
        path.lineTo(O2 + f, pl.O(2.1f));
        float f2 = -pl.O(0.6f);
        float O5 = O - pl.O(2.6f);
        Path path2 = this.e0;
        path2.moveTo(O - pl.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - pl.O(3.2f), f2 - pl.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - pl.O(3.2f), pl.O(4.0f) + f2);
        this.f0.moveTo(-pl.O(5.0f), pl.O(4.0f));
        this.f0.lineTo(0.0f, 0.0f);
        this.f0.lineTo(pl.O(5.0f), pl.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, hm0 hm0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        byte b;
        float f6;
        int i3 = wtb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (pl.B(chatActivityEnterView.I0(i3)) < 0.5f) {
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
        wtc wtcVar = chatActivityEnterView.r1;
        if (wtcVar != null && (((b = wtcVar.c) == 2 || b == 3) && !wtcVar.K)) {
            float O = pl.O(1.2f);
            if (z) {
                f6 = 0.36f;
            } else {
                f6 = 0.12f;
            }
            paint.setShadowLayer(O, 0.0f, 0.0f, wtb.p1(f6 * 1.0f, -16777216));
        } else {
            float O2 = pl.O(8.0f);
            float O3 = pl.O(2.0f);
            if (z) {
                f5 = 0.4f;
            } else {
                f5 = 0.16f;
            }
            paint.setShadowLayer(O2, 0.0f, O3, wtb.p1(f5 * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (hm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            hm0Var.setBounds(((int) rectF2.left) - pl.M(3.0f), ((int) rectF2.top) - pl.M(3.0f), pl.M(3.0f) + ((int) rectF2.right), pl.M(3.0f) + ((int) rectF2.bottom));
            hm0Var.setAlpha(255);
            hm0Var.draw(canvas);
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
        paint3.setStrokeWidth(Math.max(1.0f, pl.O(0.5f)));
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
        if (chatActivityEnterView.s7) {
            paint = chatActivityEnterView.q7;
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
        rectF.inset(-pl.M(3.0f), -pl.M(3.0f));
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

    public final hm0 e(int i) {
        jm0 jm0Var = this.W0.K1;
        if (jm0Var == null) {
            return null;
        }
        hm0[] hm0VarArr = this.P0;
        if (hm0VarArr[i] == null) {
            hm0 c = jm0Var.c(this, this.Q0, false);
            hm0VarArr[i] = c;
            c.s(0.0f);
            hm0VarArr[i].X = 0.0f;
        }
        return hm0VarArr[i];
    }

    public final void f() {
        f02 f02Var = this.a;
        if (f02Var != null) {
            f02Var.r0 = new b02(this, f02Var, (byte) 0);
            f02Var.f(true);
            this.a = null;
        }
        f02 f02Var2 = this.b;
        if (f02Var2 != null) {
            f02Var2.r0 = new b02(this, f02Var2, (byte) 1);
            f02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = pl.P;
            rectF2.set(rectF);
            rectF2.inset(-pl.M(6.0f), -pl.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        f();
        f02 f02Var = new f02(getContext());
        this.b = f02Var;
        f02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        if (z) {
            if (z2) {
                i = 2131743218;
            } else {
                i = 2131743219;
            }
        } else if (z2) {
            i = 2131743146;
        } else {
            i = 2131743147;
        }
        this.b.u(pl.U2(qf6.M0(i, null)));
        f02 f02Var2 = this.b;
        f02Var2.h = gk5.a(f02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            f02 f02Var3 = this.b;
            f02Var3.getClass();
            l79 l79Var = new l79(2131624021, pl.M(34.0f), pl.M(34.0f));
            l79Var.start();
            f02Var3.m(l79Var);
        } else {
            ah7.e1().edit().putInt("voiceoncehint", ah7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        f02 f02Var4 = this.b;
        f02Var4.r0 = new b02(this, f02Var4, (byte) 3);
        f02Var4.w();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r57) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, pl.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
                RectF rectF3 = pl.P;
                rectF3.set(rectF);
                rectF3.inset(-pl.M(10.0f), -pl.M(10.0f));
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
            RectF rectF4 = pl.P;
            rectF4.set(rectF);
            rectF4.inset(-pl.M(10.0f), -pl.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (!chatActivityEnterView.U6) {
                            wy1 wy1Var = chatActivityEnterView.F0;
                            if (wy1Var != null && wy1Var.length() != 0) {
                                chatActivityEnterView.q0(true, true);
                                dp3 dp3Var = chatActivityEnterView.j1;
                                if (dp3Var != null && dp3Var.p0 && dp3Var.r == 1) {
                                    dp3Var.w();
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
                    chatActivityEnterView.O3.R0();
                } else {
                    cp1 cp1Var = new cp1(this, (byte) 18);
                    f02 f02Var = this.a;
                    if (f02Var != null && f02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.b2(false, false);
                        pl.r(chatActivityEnterView.W1);
                        chatActivityEnterView.U1(true);
                    }
                    gb9 gb9Var = chatActivityEnterView.i1;
                    if (gb9Var != null) {
                        gb9Var.setPlaying(false);
                    }
                    if (MediaController.z().J() && (chatActivityEnterView.i1.getAudioLeft() > 0.01f || chatActivityEnterView.i1.getAudioRight() < 0.99f)) {
                        gz1 gz1Var = new gz1(this, cp1Var, (byte) 3);
                        if (ah7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = qf6.M0(2131746062, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            qdVar.U = qf6.M0(2131746063, null);
                            alertDialog$Builder.j(qf6.M0(2131747545, null), new se1(gz1Var, (byte) 15));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                        } else {
                            gz1Var.run();
                        }
                    } else {
                        cp1Var.run();
                    }
                }
                this.U0 = false;
                this.V0 = false;
                return true;
            } else if (this.U0 && rectF2.contains(x, y)) {
                boolean z2 = !chatActivityEnterView.P;
                chatActivityEnterView.P = z2;
                this.E.f(1, z2, true);
                iw6 d0 = iw6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                cw1 cw1Var = chatActivityEnterView.E3;
                if (cw1Var != null && cw1Var.x4) {
                    j = cw1Var.c();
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

    public void setBlurredBackgroundFactory(jm0 jm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = jm0Var;
        am0 am0Var = this.D0;
        if (am0Var == null) {
            am0Var = new am0(wtb.Re, chatActivityEnterView.K4);
            this.D0 = am0Var;
        }
        hm0 c = jm0Var.c(this, am0Var, false);
        this.F0 = c;
        c.s(pl.M(18.0f));
        this.F0.r(pl.M(3.0f));
        hm0 c2 = jm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(pl.M(18.0f));
        this.G0.r(pl.M(3.0f));
        hm0 c3 = jm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(pl.M(18.0f));
        this.s0.r(pl.M(3.0f));
        hm0 c4 = jm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(pl.M(18.0f));
        hm0 hm0Var = this.R;
        hm0Var.X = 0.0f;
        hm0Var.r(pl.M(3.0f));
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
        pc1 pc1Var = this.E;
        if (pc1Var != null && (textPaint = this.n) != null && (drawable = this.F) != null && (drawable2 = this.G) != null) {
            am0 am0Var = this.D0;
            if (am0Var != null) {
                am0Var.d();
            }
            hm0 hm0Var = this.F0;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            hm0 hm0Var2 = this.G0;
            if (hm0Var2 != null) {
                hm0Var2.updateColors();
            }
            hm0 hm0Var3 = this.s0;
            if (hm0Var3 != null) {
                hm0Var3.updateColors();
            }
            hm0 hm0Var4 = this.R;
            if (hm0Var4 != null) {
                hm0Var4.updateColors();
            }
            if (this.E0) {
                i = wtb.Nl;
            } else {
                i = wtb.Qe;
            }
            ChatActivityEnterView chatActivityEnterView = this.W0;
            pc1Var.g(chatActivityEnterView.I0(i), chatActivityEnterView.I0(wtb.Uf), -1);
            textPaint.setColor(chatActivityEnterView.I0(wtb.gg));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = wtb.hg;
                wtb.A1(chatActivityEnterView.I0(i2), shapeDrawable);
            } else {
                int M = pl.M(5.0f);
                i2 = wtb.hg;
                this.c = wtb.b0(M, chatActivityEnterView.I0(i2));
            }
            int I0 = chatActivityEnterView.I0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && I0 != this.R0) {
                this.R0 = I0;
                drawable3.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.I0(wtb.Re));
            if (this.E0) {
                i3 = wtb.Nl;
            } else {
                i3 = wtb.Qe;
            }
            this.s.setColor(chatActivityEnterView.I0(i3));
            if (this.E0) {
                i4 = wtb.Nl;
            } else {
                i4 = wtb.Qe;
            }
            this.w.setColor(chatActivityEnterView.I0(i4));
            if (this.E0) {
                i5 = wtb.Nl;
            } else {
                i5 = wtb.Qe;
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
