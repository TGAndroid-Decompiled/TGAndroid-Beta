package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Array;
import org.telegram.messenger.Utilities;
public final class wc9 extends View {
    public final zm A0;
    public float B0;
    public float C0;
    public float D0;
    public final RectF E;
    public float E0;
    public final RectF F;
    public final RectF F0;
    public final RectF G;
    public float[] G0;
    private final Path H;
    public final b3b H0;
    public final RectF I;
    public final b3b I0;
    public final RectF J;
    public final int[] J0;
    public final RectF K;
    public final float[][] K0;
    public int L;
    public final Paint L0;
    public byte[] M;
    public int M0;
    private final Path N;
    public float[] N0;
    public final zm O;
    public float[] O0;
    public final zm P;
    public int P0;
    public final RectF Q;
    public byte[] Q0;
    public float R;
    public long R0;
    public boolean S;
    public Bitmap S0;
    public boolean T;
    public int T0;
    public boolean U;
    public long U0;
    public boolean V;
    public oy1 V0;
    public boolean W;
    public boolean W0;
    public final Paint X0;
    public boolean Y0;
    public boolean Z0;
    public final nvb a;
    public boolean a0;
    public float a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public float c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public int d1;
    public final Paint e;
    public vc9 e0;
    public float e1;
    public final gm8 f;
    public final RectF f0;
    public boolean f1;
    public final RectF g0;
    public final zn h;
    public final RectF h0;
    public final Paint i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final zm m0;
    public inc n;
    public final zm n0;
    public final zm o0;
    public boolean p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    private final Path t0;
    private final Path u0;
    private Path v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final float[] x0;
    public final u79 y;
    public final zm y0;
    public final zm z0;

    public wc9(Context context, nvb nvbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new u79(this, (byte) 9);
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Path();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new RectF();
        this.N = new Path();
        n63 n63Var = n63.h;
        this.O = new zm(this, 0L, 340L, n63Var);
        this.P = new zm(this, 0L, 340L, n63Var);
        this.Q = new RectF();
        this.R = -1.0f;
        this.S = true;
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Paint(1);
        this.j0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new zm(this, 0L, 340L, n63Var);
        this.n0 = new zm(this, 0L, 220L, n63Var);
        this.o0 = new zm(this, 0L, 260L, n63Var);
        this.s0 = 1.0f;
        this.t0 = new Path();
        this.u0 = new Path();
        this.w0 = new Paint(1);
        this.x0 = new float[8];
        this.y0 = new zm(this, 0L, 160L, n63.g);
        this.z0 = new zm(this, 0L, 260L, n63Var);
        this.A0 = new zm(this, 0L, 200L, n63Var);
        this.F0 = new RectF();
        new Paint(1);
        this.G0 = new float[0];
        this.H0 = new b3b(2400);
        this.I0 = new b3b(2200);
        this.J0 = new int[6];
        this.K0 = (float[][]) Array.newInstance(Float.TYPE, 6, 0);
        this.L0 = new Paint(1);
        this.M0 = 625341585;
        this.N0 = new float[0];
        this.O0 = new float[0];
        this.P0 = -1;
        this.X0 = new Paint(2);
        this.d1 = -1;
        this.a = nvbVar;
        gm8 gm8Var = new gm8(12);
        this.f = gm8Var;
        gm8Var.f = this;
        gm8Var.setCallback(this);
        zn znVar = new zn(false, false, false);
        this.h = znVar;
        znVar.n(0.5f, 200L, n63Var);
        znVar.setCallback(this);
        znVar.w(ul.M(12.0f));
        znVar.x(ul.o());
        znVar.N = ul.q.x;
    }

    public static float c(int i) {
        int i2 = i * (-1640531535);
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144777);
        int i4 = (i3 ^ (i3 >>> 13)) * (-1028477379);
        return ((i4 ^ (i4 >>> 16)) >>> 8) / 1.6777216E7f;
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        Paint paint;
        Paint paint2;
        zn znVar;
        gm8 gm8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float f2;
        float i2;
        boolean z;
        if (this.d0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = svb.bg;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i3, nvbVar);
        Paint paint5 = this.b;
        paint5.setColor(w0);
        int w02 = svb.w0(svb.cg, nvbVar);
        Paint paint6 = this.c;
        paint6.setColor(w02);
        int i4 = svb.Zf;
        int w03 = svb.w0(i4, nvbVar);
        zn znVar2 = this.h;
        znVar2.u(w03);
        int w04 = svb.w0(svb.Xf, nvbVar);
        gm8 gm8Var2 = this.f;
        gm8Var2.a.setColor(w04);
        int w05 = svb.w0(svb.Yf, nvbVar);
        Paint paint7 = this.d;
        paint7.setColor(w05);
        int w06 = svb.w0(i4, nvbVar);
        Paint paint8 = this.e;
        paint8.setColor(w06);
        int T1 = (int) ul.T1(rectF.left + ul.M(11.33f), rectF.right - ul.M(11.33f), Utilities.l(this.s));
        int T12 = (int) ul.T1(rectF.left + ul.M(11.33f), rectF.right - ul.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - ul.M(27.0f);
        if (this.L == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            znVar = znVar2;
            gm8Var = gm8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / ul.M(3.0f);
            int M2 = ul.M(2.0f);
            int M3 = ul.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            znVar = znVar2;
            int i5 = 0;
            while (true) {
                gm8Var = gm8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.M;
                if (bArr == null) {
                    i = i5;
                    paint4 = paint8;
                    b3 = 0;
                } else {
                    paint4 = paint8;
                    i = i5;
                    b3 = bArr[(int) ((i5 / M) * bArr.length)];
                }
                b4 = (byte) Math.min((int) b4, (int) b3);
                b5 = (byte) Math.max((int) b5, (int) b3);
                i5 = i + 1;
                gm8Var2 = gm8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.N.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.M;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float W1 = ul.W1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = ul.M(3.0f) * i6;
                RectF rectF2 = ul.P;
                rectF2.set(M4, (-W1) / 2.0f, ul.M(2.0f) + M4, W1 / 2.0f);
                this.N.addRoundRect(rectF2, ul.M(1.0f), ul.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.L = measuredWidth;
        }
        canvas.save();
        this.H.rewind();
        this.H.addRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.H);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, T1 - ul.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(ul.M(1.33f) + T12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + ul.M(14.0f), rectF.centerY());
        int i7 = svb.Yf;
        paint7.setColor(svb.r1(0.3f, svb.w0(i7, nvbVar)));
        canvas.drawPath(this.N, paint7);
        canvas.restore();
        float f3 = T1;
        float f4 = T12;
        canvas.drawRect(f3, rectF.top, f4, rectF.bottom, paint2);
        if (this.a0) {
            i2 = this.c0;
        } else {
            inc incVar = this.n;
            if (incVar != null) {
                f2 = ((float) incVar.S()) / ((float) this.n.U());
            } else {
                f2 = 1.0f;
            }
            i2 = Utilities.i(f2, this.w, this.s);
        }
        float i8 = Utilities.i(ul.T1(rectF.left + ul.M(13.0f), rectF.right - ul.M(14.0f), i2), f4, f3);
        if (i8 < f4) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f4, rectF.bottom);
            canvas.translate(rectF.left + ul.M(14.0f), rectF.centerY());
            if (this.x && i2 < this.s && !this.a0) {
                paint7.setColor(svb.w0(svb.Zf, nvbVar));
            } else {
                paint7.setColor(svb.w0(i7, nvbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        if (i8 > f3) {
            canvas.save();
            canvas.clipRect(f3, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + ul.M(14.0f), rectF.centerY());
            if (!g() && !this.x && !this.a0) {
                paint7.setColor(svb.w0(i7, nvbVar));
            } else {
                paint7.setColor(svb.w0(svb.Zf, nvbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        float centerY = rectF.centerY() + ul.M(5.33f);
        RectF rectF3 = this.G;
        rectF3.set(T1 - ul.M(7.0f), rectF.centerY() - ul.M(5.33f), T1 - ul.M(5.33f), centerY);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(ul.M(5.33f) + T12, rectF.centerY() - ul.M(5.33f), ul.M(7.0f) + T12, rectF.centerY() + ul.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.J.set(T1 - ul.M(24.0f), 0.0f, ul.M(6.0f) + T1, getHeight());
        this.K.set(T12 - ul.M(6.0f), 0.0f, ul.M(24.0f) + T12, getHeight());
        float d = this.P.d(!this.a0);
        if (d > 0.0f) {
            float c = (int) (znVar.c() + ul.M(30.0f));
            if (c <= (T12 - T1) - ul.M(8.0f)) {
                z = true;
            } else {
                z = false;
            }
            float d2 = this.O.d(z);
            float T13 = ul.T1(ul.M(24.0f), c, d2);
            float f5 = T1 + T12;
            float M5 = ul.M(20.0f) / 2.0f;
            float centerY2 = rectF.centerY() + M5;
            RectF rectF4 = this.F;
            rectF4.set((f5 - T13) / 2.0f, rectF.centerY() - M5, (f5 + T13) / 2.0f, centerY2);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * d));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.I;
            rectF5.set(rectF4);
            rectF5.inset(-ul.M(6.0f), -ul.M(6.0f));
            canvas.save();
            int M6 = ul.M(12.0f);
            canvas.translate(ul.T1(rectF4.centerX() - (M6 / 2.0f), rectF4.left + ul.M(6.0f), d2), rectF4.centerY());
            gm8 gm8Var3 = gm8Var;
            gm8Var3.setBounds(0, (-M6) / 2, M6, M6 / 2);
            gm8Var3.g = (int) (d * 255.0f);
            gm8Var3.draw(canvas);
            canvas.restore();
            if (d2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + ul.M(21.66f), rectF4.centerY() - ul.M(1.0f));
                zn znVar3 = znVar;
                znVar3.setBounds(-1, -1, 1, 1);
                znVar3.C = (int) (d2 * 255.0f * d);
                znVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final void b(android.graphics.Canvas r86, android.graphics.RectF r87, float r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc9.b(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.G0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.G0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.d0;
        if (z && !this.S) {
            float f = this.R;
            if (f >= 0.0f) {
                a(canvas, this.Q, f);
                return;
            }
        }
        if (this.S) {
            if (z) {
                RectF rectF = this.f0;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                a(canvas, rectF, 1.0f);
                return;
            }
            a(canvas, this.E, 1.0f);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        float i;
        inc incVar;
        inc incVar2;
        inc incVar3;
        int i2;
        float f;
        float f2 = 1.0f;
        if (this.d0) {
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.S0 == null && !this.W0) {
                if (actionMasked == 0) {
                    RectF rectF = this.g0;
                    if (y >= rectF.top - ul.M(10.0f) && y <= rectF.bottom + ul.M(10.0f) && x >= rectF.left - ul.M(8.0f) && x <= rectF.right + ul.M(8.0f)) {
                        this.a1 = x;
                        this.c1 = false;
                        this.d1 = -1;
                        float M = ul.M(10.0f) / 2.0f;
                        float f3 = this.C0 + M;
                        float abs = Math.abs(x - (this.B0 - M));
                        float abs2 = Math.abs(x - f3);
                        if (Math.min(abs, abs2) < ul.M(22.0f) && !this.F0.contains(x, y)) {
                            if (abs <= abs2) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            this.d1 = i2;
                            if (i2 == 0) {
                                f = this.B0;
                            } else {
                                f = this.C0;
                            }
                            this.e1 = x - f;
                            this.p0 = true;
                            this.f1 = g();
                            setPlaying(false);
                            vc9 vc9Var = this.e0;
                            if (vc9Var != null) {
                                ((my1) vc9Var).a(true);
                            }
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        } else {
                            this.W = true;
                        }
                        this.b1 = true;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        invalidate();
                        return true;
                    }
                } else if (actionMasked == 2) {
                    if (this.b1) {
                        float max = Math.max(1.0f, this.E0 - this.D0);
                        if (this.p0) {
                            float max2 = Math.max(1.0f / Math.max(1.0f, this.r), ul.M(40.0f) / max);
                            float f4 = x - this.e1;
                            if (this.d1 == 0) {
                                this.s = Utilities.i(((f4 + ul.M(4.0f)) - this.D0) / max, this.w - max2, 0.0f);
                            } else {
                                this.w = Utilities.i(((f4 - ul.M(4.0f)) - this.D0) / max, 1.0f, this.s + max2);
                            }
                            i(true);
                            invalidate();
                            return true;
                        }
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (!this.c1 && Math.abs(x - this.a1) > scaledTouchSlop) {
                            this.W = false;
                            this.c1 = true;
                            this.a0 = true;
                            this.b0 = g();
                            inc incVar4 = this.n;
                            if (incVar4 != null) {
                                incVar4.t0(false);
                            }
                        }
                        if (this.c1) {
                            this.c0 = Utilities.i((x - this.D0) / max, this.w, this.s);
                            inc incVar5 = this.n;
                            if (incVar5 != null && incVar5.U() > 0) {
                                this.n.p0(this.c0 * ((float) incVar3.U()), false);
                            }
                            this.x = true;
                            invalidate();
                            return true;
                        }
                        return true;
                    }
                } else if (actionMasked != 1 && actionMasked != 3) {
                    return this.b1;
                } else {
                    if (this.b1) {
                        if (this.p0) {
                            this.p0 = false;
                            inc incVar6 = this.n;
                            if (incVar6 != null && incVar6.U() > 0) {
                                this.n.p0(this.s * ((float) incVar2.U()), false);
                            }
                            if (this.f1) {
                                setPlaying(true);
                            }
                            vc9 vc9Var2 = this.e0;
                            if (vc9Var2 != null) {
                                ((my1) vc9Var2).a(false);
                            }
                        } else if (this.c1) {
                            this.a0 = false;
                            if (this.b0 && (incVar = this.n) != null) {
                                incVar.t0(true);
                                u79 u79Var = this.y;
                                ul.r(u79Var);
                                ul.f3(u79Var, 16L);
                            }
                        } else if (actionMasked == 1) {
                            setPlaying(!g());
                        }
                        i(true);
                        this.b1 = false;
                        this.c1 = false;
                        this.W = false;
                        invalidate();
                        return true;
                    }
                }
            } else if (actionMasked != 0) {
                return this.b1;
            }
            return false;
        }
        boolean contains = this.I.contains(motionEvent.getX(), motionEvent.getY());
        RectF rectF2 = this.J;
        if (!contains && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
            z = true;
        } else {
            z = false;
        }
        RectF rectF3 = this.K;
        if (!contains && rectF3.contains(motionEvent.getX(), motionEvent.getY())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!contains && !z && !z2 && motionEvent.getX() > rectF2.right && motionEvent.getX() < rectF3.left) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (motionEvent.getAction() == 0) {
            this.W = contains;
            this.U = z;
            this.V = z2;
            if (z || z2) {
                this.b0 = g();
                setPlaying(false);
            }
            this.a0 = z3;
            if (z3) {
                this.b0 = g();
                inc incVar7 = this.n;
                if (incVar7 != null) {
                    f2 = ((float) incVar7.S()) / ((float) this.n.U());
                }
                this.c0 = f2;
                setPlaying(false);
            }
            if (getParent() != null && (this.W || this.U || this.V || this.a0)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z4 = this.U;
            RectF rectF4 = this.E;
            if (z4) {
                this.s = Utilities.i(ul.z1(motionEvent.getX(), rectF4.left + ul.M(11.33f), rectF4.right - ul.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, ul.M(30.0f) / (rectF4.width() - ul.M(22.66f)))), 0.0f);
                invalidate();
            } else if (this.V) {
                this.w = Utilities.i(ul.z1(motionEvent.getX(), rectF4.left + ul.M(11.33f), rectF4.right - ul.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, ul.M(30.0f) / (rectF4.width() - ul.M(22.66f))) + this.s));
                invalidate();
            } else if (this.a0) {
                inc incVar8 = this.n;
                if (incVar8 != null) {
                    this.c0 = Utilities.i(ul.z1(motionEvent.getX(), rectF4.left + ul.M(11.33f), rectF4.right - ul.M(11.33f)), this.w, this.s);
                    incVar8.p0(i * ((float) this.n.U()), false);
                }
                invalidate();
            }
            this.h.t(ul.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && this.W) {
                setPlaying(!g());
            } else if (this.U && this.x) {
                inc incVar9 = this.n;
                if (incVar9 != null) {
                    incVar9.p0(this.s * ((float) incVar9.U()), false);
                }
                setPlaying(true);
            } else if (this.V && this.x) {
                inc incVar10 = this.n;
                if (incVar10 != null) {
                    incVar10.p0(Math.max(this.s * ((float) incVar10.U()), (this.w * ((float) this.n.U())) - 1500), false);
                }
                setPlaying(true);
            } else if (this.a0 && !g()) {
                setPlaying(true);
            }
            this.W = false;
            this.U = false;
            this.V = false;
            this.a0 = false;
        }
        if (this.W || this.U || this.V || this.a0 || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean e(int i) {
        int w0 = svb.w0(svb.Pe, this.a);
        int green = Color.green(i) * 6;
        int blue = (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
        int green2 = Color.green(w0) * 6;
        if (blue > ((Color.blue(w0) + (green2 + (Color.red(w0) * 3))) / 10) + 40) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (ul.B(svb.w0(svb.d6, this.a)) < 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        inc incVar = this.n;
        if (incVar != null && incVar.c0()) {
            return true;
        }
        return false;
    }

    public float getAudioLeft() {
        return this.s;
    }

    public long getAudioLeftMs() {
        return this.s * ((float) getDuration());
    }

    public float getAudioRight() {
        return this.w;
    }

    public long getAudioRightMs() {
        return this.w * ((float) getDuration());
    }

    public long getDuration() {
        inc incVar = this.n;
        if (incVar == null) {
            return 0L;
        }
        return incVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * ((float) getDuration())) / 1000.0d;
    }

    public String getTrimBubbleText() {
        float f = this.r;
        return ul.h0((int) Math.floor(this.s * f), false, false) + " - " + ul.h0(Math.round(f * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = ul.M(10.0f);
        if (this.d1 == 1) {
            return (M / 2.0f) + this.C0;
        }
        return this.B0 - (M / 2.0f);
    }

    public float getTrimProgress() {
        return this.m0.c;
    }

    public float getTrimWindowCenterX() {
        return this.q0;
    }

    public float getTrimWindowTop() {
        return this.r0;
    }

    public final float h() {
        int i = this.M0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        int i4 = i3 ^ (i3 << 5);
        this.M0 = i4;
        return (i4 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (!this.d0) {
            return;
        }
        if (this.n != null && (g() || (this.x && this.f != null && ((float) this.n.S()) > (this.s * ((float) this.n.U())) + 30.0f && ((float) this.n.S()) < (this.w * ((float) this.n.U())) - 60.0f))) {
            round = (int) Math.floor(Math.max(0.0f, ((float) this.n.S()) - (this.s * ((float) this.n.U()))) / 1000.0f);
        } else {
            round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
        }
        boolean z2 = false;
        String h0 = ul.h0(round, false, false);
        if (z && !fg6.a0) {
            z2 = true;
        }
        this.h.t(h0, z2, true);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = ul.M(32.0f);
        this.E.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = ul.M(32.0f);
        this.E.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.R = -1.0f;
        if (this.S != z) {
            this.S = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (z) {
            zn znVar = this.h;
            znVar.w(ul.M(14.0f));
            znVar.x(ul.o());
            znVar.n(0.35f, 260L, n63.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.k0;
        paint.setStyle(style);
        paint.setStrokeWidth(ul.M(2.0f));
        Paint paint2 = this.l0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ul.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(vc9 vc9Var) {
        this.e0 = vc9Var;
    }

    public void setPlaying(boolean z) {
        inc incVar;
        if (this.T) {
            z = false;
        }
        inc incVar2 = this.n;
        if (incVar2 != null) {
            float S = ((float) incVar2.S()) / ((float) this.n.U());
            if (S < this.s || S > this.w || (this.d0 && z && this.n.S() >= (this.w * ((float) this.n.U())) - 60)) {
                this.n.p0(this.s * ((float) incVar.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.d0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        u79 u79Var = this.y;
        ul.r(u79Var);
        if (z) {
            ul.f3(u79Var, 16L);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && this.f != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
