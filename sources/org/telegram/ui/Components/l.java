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
public final class l extends FrameLayout implements bwb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public km0 D0;
    public final zc1 E;
    public boolean E0;
    public final Drawable F;
    public rm0 F0;
    public final Drawable G;
    public rm0 G0;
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
    public final fn P;
    public final rm0[] P0;
    public final RectF Q;
    public final hm7 Q0;
    public rm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final fn V;
    public boolean V0;
    public final fn W;
    public final ChatActivityEnterView W0;
    public k02 a;
    public final fn a0;
    public k02 b;
    public final fn b0;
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
    public final fn h0;
    public final fn i0;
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
    public rm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final fn x0;
    public final Paint y;
    public final fn y0;
    public final fn z0;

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
        r63 r63Var = r63.h;
        this.P = new fn(this, 0L, 350L, r63Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new fn(this, 0L, 320L, r63Var);
        this.W = new fn(this, 0L, 260L, r63.k);
        this.a0 = new fn(this, 0L, 60L, r63Var);
        this.b0 = new fn(this, 0L, 180L, r63Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new fn(this, 0L, 220L, r63Var);
        this.i0 = new fn(this, 0L, 220L, r63Var);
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
        this.x0 = new fn(this, 0L, 380L, r63Var);
        this.y0 = new fn(this, 0L, 300L, r63Var);
        this.z0 = new fn(this, 0L, 180L, r63Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new rm0[3];
        this.Q0 = new hm7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        qpc.l(this, kVar);
        zc1 zc1Var = new zc1(5);
        this.E = zc1Var;
        zc1Var.setCallback(this);
        zc1Var.p = true;
        zc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(am.O(1.7f));
        Drawable drawable = getResources().getDrawable(2131231648);
        chatActivityEnterView.J4 = drawable;
        hxb.x(this, drawable, jwb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = jwb.b0(am.M(5.0f), chatActivityEnterView.I0(jwb.hg));
        textPaint.setTextSize(am.M(14.0f));
        this.d = context.getDrawable(2131232818);
        this.e = jh6.M0(2131744962, "SlideUpToLock");
        float M = am.M(3.0f);
        float[] fArr = {M, M, 0.0f, 0.0f, 0.0f, 0.0f, M, M};
        float[] fArr2 = {0.0f, 0.0f, r3, r3, r3, r3, 0.0f, 0.0f};
        float M2 = am.M(3.0f);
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
        paint.setStrokeWidth(am.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = jwb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (am.B(chatActivityEnterView.I0(i)) < 0.5f) {
            I0 = this.s.getColor();
        } else {
            I0 = chatActivityEnterView.I0(jwb.eg);
        }
        paint.setColor(I0);
        paint.setAlpha((int) (Color.alpha(I0) * f));
    }

    public final void a() {
        if (!this.d0.isEmpty()) {
            return;
        }
        float O = am.O(0.3f);
        float O2 = am.O(3.9f) + O;
        float O3 = am.O(6.2f);
        float O4 = am.O(4.6f);
        Path path = this.d0;
        path.moveTo(O2 - O4, O3);
        path.lineTo(O2, -am.O(6.2f));
        path.lineTo(O2 + O4, O3);
        float f = O4 * 0.6f;
        path.moveTo(O2 - f, am.O(2.1f));
        path.lineTo(O2 + f, am.O(2.1f));
        float f2 = -am.O(0.6f);
        float O5 = O - am.O(2.6f);
        Path path2 = this.e0;
        path2.moveTo(O - am.O(9.2f), f2);
        path2.lineTo(O5, f2);
        path2.moveTo(O5 - am.O(3.2f), f2 - am.O(4.0f));
        path2.lineTo(O5, f2);
        path2.lineTo(O5 - am.O(3.2f), am.O(4.0f) + f2);
        this.f0.moveTo(-am.O(5.0f), am.O(4.0f));
        this.f0.lineTo(0.0f, 0.0f);
        this.f0.lineTo(am.O(5.0f), am.O(4.0f));
    }

    public final void b(float r33, float r34, float r35, float r36, android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.b(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, rm0 rm0Var) {
        boolean z;
        float f5;
        int i;
        int i2;
        byte b;
        float f6;
        int i3 = jwb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (am.B(chatActivityEnterView.I0(i3)) < 0.5f) {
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
        dwc dwcVar = chatActivityEnterView.r1;
        if (dwcVar != null && (((b = dwcVar.c) == 2 || b == 3) && !dwcVar.K)) {
            float O = am.O(1.2f);
            if (z) {
                f6 = 0.36f;
            } else {
                f6 = 0.12f;
            }
            paint.setShadowLayer(O, 0.0f, 0.0f, jwb.r1(f6 * 1.0f, -16777216));
        } else {
            float O2 = am.O(8.0f);
            float O3 = am.O(2.0f);
            if (z) {
                f5 = 0.4f;
            } else {
                f5 = 0.16f;
            }
            paint.setShadowLayer(O2, 0.0f, O3, jwb.r1(f5 * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (rm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            rm0Var.setBounds(((int) rectF2.left) - am.M(3.0f), ((int) rectF2.top) - am.M(3.0f), am.M(3.0f) + ((int) rectF2.right), am.M(3.0f) + ((int) rectF2.bottom));
            rm0Var.setAlpha(255);
            rm0Var.draw(canvas);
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
        paint3.setStrokeWidth(Math.max(1.0f, am.O(0.5f)));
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
        rectF.inset(-am.M(3.0f), -am.M(3.0f));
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

    public final rm0 e(int i) {
        tm0 tm0Var = this.W0.K1;
        if (tm0Var == null) {
            return null;
        }
        rm0[] rm0VarArr = this.P0;
        if (rm0VarArr[i] == null) {
            rm0 c = tm0Var.c(this, this.Q0, false);
            rm0VarArr[i] = c;
            c.s(0.0f);
            rm0VarArr[i].Z = 0.0f;
        }
        return rm0VarArr[i];
    }

    public final void f() {
        k02 k02Var = this.a;
        if (k02Var != null) {
            k02Var.r0 = new f02(this, k02Var, (byte) 0);
            k02Var.f(true);
            this.a = null;
        }
        k02 k02Var2 = this.b;
        if (k02Var2 != null) {
            k02Var2.r0 = new f02(this, k02Var2, (byte) 1);
            k02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = am.P;
            rectF2.set(rectF);
            rectF2.inset(-am.M(6.0f), -am.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        f();
        k02 k02Var = new k02(getContext());
        this.b = k02Var;
        k02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        if (z) {
            if (z2) {
                i = 2131743153;
            } else {
                i = 2131743154;
            }
        } else if (z2) {
            i = 2131743081;
        } else {
            i = 2131743082;
        }
        this.b.u(am.V2(jh6.M0(i, null)));
        k02 k02Var2 = this.b;
        k02Var2.h = xl5.a(k02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            k02 k02Var3 = this.b;
            k02Var3.getClass();
            z99 z99Var = new z99(2131624021, am.M(34.0f), am.M(34.0f));
            z99Var.start();
            k02Var3.m(z99Var);
        } else {
            li7.e1().edit().putInt("voiceoncehint", li7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 54.0f, 58.0f));
        k02 k02Var4 = this.b;
        k02Var4.r0 = new f02(this, k02Var4, (byte) 3);
        k02Var4.w();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r57) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.l.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, am.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
                RectF rectF3 = am.P;
                rectF3.set(rectF);
                rectF3.inset(-am.M(10.0f), -am.M(10.0f));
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
            RectF rectF4 = am.P;
            rectF4.set(rectF);
            rectF4.inset(-am.M(10.0f), -am.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (!chatActivityEnterView.S6) {
                            az1 az1Var = chatActivityEnterView.F0;
                            if (az1Var != null && az1Var.length() != 0) {
                                chatActivityEnterView.q0(true, true);
                                kp3 kp3Var = chatActivityEnterView.j1;
                                if (kp3Var != null && kp3Var.p0 && kp3Var.r == 1) {
                                    kp3Var.w();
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
                    chatActivityEnterView.O3.V0();
                } else {
                    jp1 jp1Var = new jp1(this, (byte) 18);
                    k02 k02Var = this.a;
                    if (k02Var != null && k02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.b2(false, false);
                        am.r(chatActivityEnterView.W1);
                        chatActivityEnterView.U1(true);
                    }
                    sd9 sd9Var = chatActivityEnterView.i1;
                    if (sd9Var != null) {
                        sd9Var.setPlaying(false);
                    }
                    if (MediaController.y().K() && (chatActivityEnterView.i1.getAudioLeft() > 0.01f || chatActivityEnterView.i1.getAudioRight() < 0.99f)) {
                        gz1 gz1Var = new gz1(this, jp1Var, (byte) 4);
                        if (li7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = jh6.M0(2131746006, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131746007, null);
                            alertDialog$Builder.j(jh6.M0(2131747489, null), new bf1(gz1Var, (byte) 15));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } else {
                            gz1Var.run();
                        }
                    } else {
                        jp1Var.run();
                    }
                }
                this.U0 = false;
                this.V0 = false;
                return true;
            } else if (this.U0 && rectF2.contains(x, y)) {
                boolean z2 = !chatActivityEnterView.P;
                chatActivityEnterView.P = z2;
                this.E.f(1, z2, true);
                rx6 d0 = rx6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                hw1 hw1Var = chatActivityEnterView.E3;
                if (hw1Var != null && hw1Var.x4) {
                    j = hw1Var.c();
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

    public void setBlurredBackgroundFactory(tm0 tm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = tm0Var;
        km0 km0Var = this.D0;
        if (km0Var == null) {
            km0Var = new km0(jwb.Re, chatActivityEnterView.K4);
            this.D0 = km0Var;
        }
        rm0 c = tm0Var.c(this, km0Var, false);
        this.F0 = c;
        c.s(am.M(18.0f));
        this.F0.r(am.M(3.0f));
        rm0 c2 = tm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(am.M(18.0f));
        this.G0.r(am.M(3.0f));
        rm0 c3 = tm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(am.M(18.0f));
        this.s0.r(am.M(3.0f));
        rm0 c4 = tm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(am.M(18.0f));
        rm0 rm0Var = this.R;
        rm0Var.Z = 0.0f;
        rm0Var.r(am.M(3.0f));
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
            km0 km0Var = this.D0;
            if (km0Var != null) {
                km0Var.d();
            }
            rm0 rm0Var = this.F0;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            rm0 rm0Var2 = this.G0;
            if (rm0Var2 != null) {
                rm0Var2.updateColors();
            }
            rm0 rm0Var3 = this.s0;
            if (rm0Var3 != null) {
                rm0Var3.updateColors();
            }
            rm0 rm0Var4 = this.R;
            if (rm0Var4 != null) {
                rm0Var4.updateColors();
            }
            if (this.E0) {
                i = jwb.Ll;
            } else {
                i = jwb.Qe;
            }
            ChatActivityEnterView chatActivityEnterView = this.W0;
            zc1Var.g(chatActivityEnterView.I0(i), chatActivityEnterView.I0(jwb.Uf), -1);
            textPaint.setColor(chatActivityEnterView.I0(jwb.gg));
            ShapeDrawable shapeDrawable = this.c;
            if (shapeDrawable != null) {
                i2 = jwb.hg;
                jwb.C1(chatActivityEnterView.I0(i2), shapeDrawable);
            } else {
                int M = am.M(5.0f);
                i2 = jwb.hg;
                this.c = jwb.b0(M, chatActivityEnterView.I0(i2));
            }
            int I0 = chatActivityEnterView.I0(i2);
            Drawable drawable3 = this.d;
            if (drawable3 != null && I0 != this.R0) {
                this.R0 = I0;
                drawable3.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
            }
            this.r.setColor(chatActivityEnterView.I0(jwb.Re));
            if (this.E0) {
                i3 = jwb.Ll;
            } else {
                i3 = jwb.Qe;
            }
            this.s.setColor(chatActivityEnterView.I0(i3));
            if (this.E0) {
                i4 = jwb.Ll;
            } else {
                i4 = jwb.Qe;
            }
            this.w.setColor(chatActivityEnterView.I0(i4));
            if (this.E0) {
                i5 = jwb.Ll;
            } else {
                i5 = jwb.Qe;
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
