package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Stack;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class yi3 extends hh0 implements cgb, rle {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public int A4;
    public boolean B0;
    public ic9 B1;
    public int B2;
    public float B3;
    public int B4;
    public boolean C0;
    public boolean C1;
    public int C2;
    public boolean C3;
    public float C4;
    public boolean D0;
    public boolean D1;
    public StaticLayout D2;
    public boolean D3;
    public boolean D4;
    public boolean E0;
    public float E1;
    public boolean E2;
    public boolean E3;
    public ValueAnimator E4;
    public float F0;
    public float F1;
    public float F2;
    public boolean F3;
    public long F4;
    public um0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public int G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public boolean H2;
    public int H3;
    public final an3 H4;
    public boolean I;
    public final int I0;
    public final m61 I1;
    public Paint I2;
    public int I3;
    public StaticLayout I4;
    public poa J;
    public ti3 J0;
    public final Paint J1;
    public Paint J2;
    public float J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public boolean K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public mie L1;
    public int L2;
    public boolean L3;
    public int L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public int M3;
    public final vi3 M4;
    public byte N;
    public long N0;
    public fn3 N1;
    public int N2;
    public LayerDrawable N3;
    public final ule N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public boolean P3;
    public byte P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public StaticLayout R2;
    public int R3;
    public xi3 R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public int S2;
    public int S3;
    public GradientDrawable S4;
    public boolean T;
    public boolean T0;
    public ic9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public int U3;
    public int U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public Paint V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public boolean W2;
    public final fo0 W3;
    public gv8 W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public Drawable X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public ValueAnimator Y3;
    public int Y4;
    public int Z0;
    public final sy9[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public float a4;
    public Drawable a5;
    public boolean b0;
    public int b1;
    public final boolean[] b2;
    public int b3;
    public StaticLayout b4;
    public ColorFilter[] b5;
    public boolean c0;
    public boolean c1;
    public final ImageReceiver c2;
    public int c3;
    public StaticLayout c4;
    public int[] c5;
    public TextPaint d0;
    public boolean d1;
    public fi8 d2;
    public int d3;
    public StaticLayout d4;
    public Runnable d5;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public final sd0 e2;
    public int e3;
    public StaticLayout e4;
    public final boolean f;
    public qc1 f0;
    public float f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public ui3 g0;
    public boolean g1;
    public float g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public final si3 h2;
    public int h3;
    public boolean h4;
    public boolean i0;
    public dc7 i1;
    public n89 i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public k2d j2;
    public StaticLayout j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public bxb k2;
    public int k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public TLRPC.EncryptedChat l2;
    public StaticLayout l3;
    public int l4;
    public boolean m0;
    public int m1;
    public CharSequence m2;
    public final Stack m3;
    public StaticLayout m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public int n2;
    public final ArrayList n3;
    public boolean n4;
    public int o0;
    public int o1;
    public boolean o2;
    public final Stack o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public d1c p2;
    public final ArrayList p3;
    public boolean p4;
    public yqe q0;
    public boolean q1;
    public final sn q2;
    public jn q3;
    public final ub q4;
    public ic9 r;
    public Paint r0;
    public float r1;
    public boolean r2;
    public jn r3;
    public final an r4;
    public int s;
    public Paint s0;
    public float s1;
    public final sn s2;
    public jn s3;
    public final an s4;
    public boolean t0;
    public float t1;
    public long t2;
    public jn t3;
    public byte t4;
    public boolean u0;
    public float u1;
    public ab u2;
    public int u3;
    public boolean u4;
    public boolean v0;
    public int v1;
    public final boolean v2;
    public int v3;
    public final RectF v4;
    public boolean w;
    public zia w0;
    public float w1;
    public boolean w2;
    public StaticLayout w3;
    public in3 w4;
    public boolean x;
    public final r92 x0;
    public int x1;
    public boolean x2;
    public boolean x3;
    private Path x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public RectF y4;
    public kza z0;
    public float z1;
    public boolean z2;
    public int z3;
    public int z4;

    public yi3(an3 an3Var, Context context, boolean z, int i, ule uleVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        this.K = (byte) 11;
        this.L = (byte) 72;
        this.M = (byte) 70;
        this.N = (byte) 76;
        this.O = (byte) 3;
        this.P = (byte) 11;
        this.a0 = 42.0f;
        r92 r92Var = new r92(this, (byte) 1);
        this.x0 = r92Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new m61(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new sy9[3];
        this.a2 = new boolean[3];
        this.b2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c2 = imageReceiver;
        this.e2 = new sd0((ule) null);
        this.h2 = new si3((byte) 0);
        i63 i63Var = i63.h;
        this.q2 = new sn(this, 0L, 350L, i63Var);
        this.s2 = new sn(this, 0L, 350L, i63Var);
        this.m3 = new Stack();
        this.n3 = new ArrayList();
        this.o3 = new Stack();
        this.p3 = new ArrayList();
        this.P3 = true;
        this.W3 = new fo0(320L, this, i63Var);
        this.Z3 = 1.0f;
        this.a4 = 1.0f;
        this.v4 = new RectF();
        this.B4 = -1;
        this.L4 = -1;
        this.M4 = new vi3(this);
        r92Var.I = true;
        this.N4 = uleVar;
        this.H4 = an3Var;
        yle.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.o0(nm.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 < imageReceiverArr.length) {
                imageReceiverArr[i2] = new ImageReceiver(this);
                ImageReceiver imageReceiver2 = this.Y1[i2];
                imageReceiver2.y = true;
                imageReceiver2.o0(nm.M(2.0f));
                this.Y1[i2].C1 = true;
                i2++;
            } else {
                this.v2 = z;
                this.I0 = i;
                ub ubVar = new ub((byte) 11, context, this);
                this.q4 = ubVar;
                addView(ubVar);
                this.r4 = new an(nm.M(22.0f), ubVar);
                this.s4 = new an(nm.M(17.0f), this);
                this.c2.C1 = true;
                return;
            }
        }
    }

    public static SpannableStringBuilder N(int i, CharSequence charSequence, CharSequence charSequence2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return spannableStringBuilder;
                    }
                    spannableStringBuilder.append(charSequence);
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append(charSequence2).append((CharSequence) ": ").append(charSequence);
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) "\u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(charSequence2).append((CharSequence) ": \u2068").append(charSequence).append((CharSequence) "\u2069");
        return spannableStringBuilder;
    }

    private dc7 getCaptionMessage() {
        if (this.j1 == null) {
            dc7 dc7Var = this.i1;
            if (dc7Var == null || (dc7Var.z == null && !dc7.K2(dc7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        dc7 dc7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            dc7 dc7Var3 = (dc7) this.j1.get(i2);
            if (dc7Var3 != null && (dc7Var3.z != null || dc7.K2(dc7Var3.k))) {
                if (!TextUtils.isEmpty(dc7Var3.z) || dc7.K2(dc7Var3.k)) {
                    i++;
                }
                dc7Var2 = dc7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return dc7Var2;
    }

    private int getCollapsedHeight() {
        byte b;
        byte b2;
        boolean z = this.v2;
        if (!z && !apa.l1) {
            b = this.M;
        } else {
            b = this.N;
        }
        int M = nm.M(b) + 1;
        if (this.T) {
            M += nm.M(20.0f);
        }
        if (R() && ((!z && !apa.l1) || X())) {
            if (X()) {
                b2 = this.P;
            } else {
                b2 = this.O;
            }
            return nm.M(b2) + M;
        }
        return M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = yle.u0(yle.X5, this.N4);
        if (this.U4 != u0 || this.V4 == null) {
            this.U4 = u0;
            if (this.V4 == null) {
                this.V4 = new Paint(1);
            }
            this.V4.setShader(new LinearGradient(0.0f, 0.0f, nm.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.V4;
    }

    private TextPaint getTimeTextPaint() {
        if (this.K3) {
            if (S()) {
                return yle.G0;
            }
            return yle.H0;
        }
        return yle.F0;
    }

    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString n0() {
        SpannableString spannableString = new SpannableString("* ");
        to2 to2Var = new to2(2131232157, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.I = nm.M(13.0f);
        to2Var.r = -nm.M(3.5f);
        spannableString.setSpan(to2Var, 0, 1, 33);
        return spannableString;
    }

    public final void B() {
        boolean z;
        float f;
        ab abVar;
        if (this.o0 > 0 && !this.z2 && !Y() && (((abVar = this.u2) == null || !abVar.a.q) && !this.x0.w)) {
            z = true;
        } else {
            z = false;
        }
        this.A2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.p0 = f;
    }

    public final int C() {
        float f;
        if (X() && !this.m0 && !this.e) {
            if (!this.v2 && !apa.l1) {
                f = 91.0f;
            } else {
                f = 86.0f;
            }
            int M = nm.M(f);
            if (this.w2) {
                M++;
            }
            if (R()) {
                return nm.M(this.P) + M;
            }
            return M;
        }
        return getCollapsedHeight();
    }

    public final void D(int i, int i2) {
        this.C4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E4 = ofFloat;
        ofFloat.setDuration(220L);
        this.E4.setInterpolator(i63.f);
        this.A4 = i;
        this.z4 = i2;
        this.E4.addUpdateListener(new pi3(this, (byte) 2));
        this.E4.addListener(new ri3(this, (byte) 2));
        this.D4 = true;
        this.E4.start();
    }

    public final boolean E(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.E(android.graphics.Canvas):boolean");
    }

    public final void F(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0 || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                hh0.r(this.Z2, this.a3, yle.U0);
                int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, yle.U0.getBounds().centerX(), yle.T0.getBounds().centerY());
                    yle.U0.setAlpha((int) (f * 255.0f));
                }
                yle.U0.draw(canvas);
                if (i2 != 0) {
                    canvas.restore();
                    yle.U0.setAlpha(255);
                }
                invalidate();
            } else if (z3) {
                if (z2) {
                    hh0.r(this.b3, this.a3, yle.T0);
                    if (z4) {
                        canvas.save();
                        canvas.scale(f2, f2, yle.T0.getBounds().centerX(), yle.T0.getBounds().centerY());
                        yle.T0.setAlpha((int) (255.0f * f));
                    } else if (i != 0) {
                        canvas.save();
                        canvas.scale(f2, f2, yle.T0.getBounds().centerX(), yle.T0.getBounds().centerY());
                        int i3 = (int) (255.0f * f);
                        yle.T0.setAlpha(i3);
                        yle.S0.setAlpha(i3);
                    }
                    yle.T0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        canvas.save();
                        canvas.translate((1.0f - f) * nm.M(4.0f), 0.0f);
                    }
                    hh0.r(this.X2, this.a3, yle.S0);
                    yle.S0.draw(canvas);
                    if (z4) {
                        canvas.restore();
                        yle.T0.setAlpha(255);
                        return;
                    } else if (i != 0) {
                        canvas.restore();
                        yle.T0.setAlpha(255);
                        yle.S0.setAlpha(255);
                        return;
                    } else {
                        return;
                    }
                }
                hh0.r(this.Y2, this.a3, yle.Q0);
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0) {
                    canvas.save();
                    canvas.scale(f2, f2, yle.Q0.getBounds().centerX(), yle.T0.getBounds().centerY());
                    yle.Q0.setAlpha((int) (f * 255.0f));
                }
                yle.Q0.draw(canvas);
                if (i4 != 0) {
                    canvas.restore();
                    yle.Q0.setAlpha(255);
                }
            }
        }
    }

    public final void I(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        boolean z4;
        RectF rectF;
        float f4;
        float interpolation;
        int i4;
        int M;
        int i5;
        RectF rectF2;
        int i6;
        int i7;
        int v0;
        if (!X() && !W()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((this.K3 && this.P3) || this.Z3 != 1.0f) {
            if (this.V0 == 0 && !this.W0) {
                f2 = 1.0f - this.Z3;
            } else {
                f2 = this.Z3;
            }
            int i8 = 255;
            if (z2) {
                if (this.W == null) {
                    Paint paint2 = new Paint();
                    this.W = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.W.setStrokeWidth(nm.M(2.0f));
                    this.W.setStrokeJoin(Paint.Join.ROUND);
                    this.W.setStrokeCap(Paint.Cap.ROUND);
                }
                f3 = 1.0f;
                this.W.setColor(so2.f(Color.alpha(v0) / 255.0f, yle.v0(null, yle.X5, false), so2.p(yle.v0(null, yle.m9, false), 255)));
            } else {
                f3 = 1.0f;
            }
            if (this.S && this.Q.read_inbox_max_id == 0) {
                paint = this.V;
                if (paint == null) {
                    paint = new Paint();
                    this.V = paint;
                }
                if (z) {
                    i6 = yle.Nk;
                } else {
                    i6 = yle.Mk;
                }
                int u0 = yle.u0(i6, this.N4);
                paint.setColor(u0);
                yle.J0.setColor(u0);
                if (z) {
                    i7 = 30;
                } else {
                    i7 = 40;
                }
                i8 = i7;
                z4 = true;
            } else {
                if (!z && this.M0 == 0) {
                    paint = yle.t0;
                } else {
                    paint = yle.v0;
                }
                z4 = false;
            }
            StaticLayout staticLayout = this.c4;
            RectF rectF3 = this.v4;
            if (staticLayout != null && this.V0 != 0) {
                paint.setAlpha((int) ((f3 - this.B3) * i8));
                yle.J0.setAlpha((int) ((f3 - this.B3) * 255.0f));
                float f5 = f2 * 2.0f;
                if (f5 > f3) {
                    f4 = f3;
                } else {
                    f4 = f5;
                }
                float f6 = f3 - f4;
                float f7 = (i3 * f6) + (i2 * f4);
                float f8 = i;
                rectF3.set(f7, f8, (this.T3 * f6) + (this.S3 * f4) + f7 + nm.M(12.666f), nm.M(20.666f) + i);
                if (f2 <= 0.5f) {
                    interpolation = i63.g.getInterpolation(f5);
                } else {
                    interpolation = i63.i.getInterpolation(f3 - ((f2 - 0.5f) * 2.0f));
                }
                float f9 = (interpolation * 0.1f) + f3;
                canvas.save();
                float f10 = f9 * f;
                canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
                if (z3) {
                    if (this.x4 == null || (rectF2 = this.y4) == null || !rectF2.equals(rectF3)) {
                        RectF rectF4 = this.y4;
                        if (rectF4 == null) {
                            this.y4 = new RectF(rectF3);
                        } else {
                            rectF4.set(rectF3);
                        }
                        Path path = this.x4;
                        if (path == null) {
                            path = new Path();
                            this.x4 = path;
                        }
                        qwg.a(path, this.y4, nm.M(10.33f));
                    }
                    canvas.drawPath(this.x4, paint);
                    if (z2) {
                        canvas.drawPath(this.x4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), this.W);
                    }
                }
                if (this.d4 != null) {
                    canvas.save();
                    canvas.translate(nm.O(6.333f) + f7, nm.O(3.0f) + f8);
                    this.d4.draw(canvas);
                    canvas.restore();
                }
                int alpha = yle.J0.getAlpha();
                float f11 = alpha;
                yle.J0.setAlpha((int) (f11 * f4));
                if (this.e4 != null) {
                    canvas.save();
                    float O = nm.O(6.333f) + f7;
                    if (this.V3) {
                        i5 = nm.M(17.0f);
                    } else {
                        i5 = -nm.M(17.0f);
                    }
                    canvas.translate(O, nm.O(3.0f) + (i5 * f6) + f8);
                    this.e4.draw(canvas);
                    canvas.restore();
                } else if (this.b4 != null) {
                    canvas.save();
                    float O2 = nm.O(6.333f) + f7;
                    if (this.V3) {
                        i4 = nm.M(17.0f);
                    } else {
                        i4 = -nm.M(17.0f);
                    }
                    canvas.translate(O2, nm.O(3.0f) + (i4 * f6) + f8);
                    this.b4.draw(canvas);
                    canvas.restore();
                }
                if (this.c4 != null) {
                    yle.J0.setAlpha((int) (f11 * f6));
                    canvas.save();
                    float O3 = nm.O(6.333f) + f7;
                    if (this.V3) {
                        M = -nm.M(17.0f);
                    } else {
                        M = nm.M(17.0f);
                    }
                    canvas.translate(O3, nm.O(3.0f) + (M * f4) + f8);
                    this.c4.draw(canvas);
                    canvas.restore();
                }
                yle.J0.setAlpha(alpha);
                canvas.restore();
            } else {
                if (this.V0 != 0) {
                    staticLayout = this.b4;
                }
                paint.setAlpha((int) ((f3 - this.B3) * i8));
                yle.J0.setAlpha((int) ((f3 - this.B3) * 255.0f));
                float f12 = i;
                rectF3.set(i2, f12, nm.M(12.666f) + this.S3 + i2, nm.M(20.666f) + i);
                int save = canvas.save();
                if (f != f3) {
                    canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
                }
                if (f2 != f3) {
                    canvas.scale(f2, f2, rectF3.centerX(), rectF3.centerY());
                }
                if (z3) {
                    if (this.x4 == null || (rectF = this.y4) == null || !rectF.equals(rectF3)) {
                        RectF rectF5 = this.y4;
                        if (rectF5 == null) {
                            this.y4 = new RectF(rectF3);
                        } else {
                            rectF5.set(rectF3);
                        }
                        Path path2 = this.x4;
                        if (path2 == null) {
                            path2 = new Path();
                            this.x4 = path2;
                        }
                        qwg.a(path2, this.y4, nm.M(10.33f));
                    }
                    canvas.drawPath(this.x4, paint);
                    if (z2) {
                        canvas.drawPath(this.x4, this.W);
                    }
                } else {
                    canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), paint);
                    if (z2) {
                        canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), this.W);
                    }
                }
                if (staticLayout != null) {
                    canvas.save();
                    canvas.translate(nm.M(6.333f) + i2, nm.O(3.0f) + f12);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                canvas.restoreToCount(save);
            }
            if (z4) {
                yle.J0.setColor(yle.v0(null, yle.Q8, false));
            }
        }
    }

    public boolean K() {
        return false;
    }

    public final java.lang.CharSequence L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.L():java.lang.CharSequence");
    }

    public final java.lang.CharSequence M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.M():java.lang.CharSequence");
    }

    public final CharSequence O() {
        xi3 xi3Var = this.R4;
        if (xi3Var == null) {
            xi3Var = new xi3(this);
            this.R4 = xi3Var;
        }
        xi3Var.a(this.I0, this.i1, this.k2);
        this.R4.getClass();
        xi3 xi3Var2 = this.R4;
        this.Q4 = xi3Var2.c;
        this.i0 = xi3Var2.d;
        return xi3Var2.g;
    }

    public final ColorFilter P(int i, int i2) {
        ColorFilter[] colorFilterArr = this.b5;
        if (colorFilterArr == null) {
            this.c5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.b5 = colorFilterArr;
        }
        if (i2 != this.c5[i] || colorFilterArr[i] == null) {
            this.c5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.b5[i];
    }

    public final SpannableStringBuilder Q(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence charSequence2;
        CharSequence O2;
        TLRPC.Message message;
        CharSequence charSequence3;
        int size;
        String G;
        int size2;
        String M0;
        boolean z2;
        String str2;
        CharSequence charSequence4;
        SpannableStringBuilder valueOf;
        dc7 captionMessage = getCaptionMessage();
        dc7 dc7Var = this.i1;
        Paint.FontMetricsInt fontMetricsInt = null;
        if (dc7Var != null) {
            charSequence2 = dc7Var.v;
        } else {
            charSequence2 = null;
        }
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return N(i, str, charSequence);
        }
        dc7 dc7Var2 = this.i1;
        TLRPC.Message message2 = dc7Var2.k;
        int i2 = 0;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = dc7Var2.w;
            if (charSequence5 == null || ((message2.action instanceof qhc) && this.S)) {
                charSequence5 = dc7Var2.v;
            }
            if (dc7.R4(dc7Var2)) {
                valueOf = N(i, charSequence5, charSequence);
                if (this.i1.j2[0] instanceof it4) {
                    int i3 = this.I0;
                    TLRPC.TL_forumTopic g = mk7.w1(i3).m4.g(-dc7.E0(this.i1.k), dc7.j2(i3, this.i1.k, true, false));
                    if (g != null) {
                        ((it4) this.i1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                v(valueOf);
            }
            return valueOf;
        } else if (captionMessage != null && (captionMessage.z != null || dc7.K2(captionMessage.k))) {
            CharSequence charSequence6 = captionMessage.z;
            if (charSequence6 != null) {
                str2 = charSequence6.toString();
            } else {
                str2 = captionMessage.k.message;
            }
            if (dc7.f5(captionMessage.k)) {
                charSequence4 = n0();
            } else if (!this.b0) {
                charSequence4 = "";
            } else if (dc7.Z4(captionMessage.k)) {
                charSequence4 = "📹 ";
            } else if (dc7.f5(captionMessage.k)) {
                charSequence4 = "🎤 ";
            } else if (captionMessage.W3()) {
                charSequence4 = "🎧 ";
            } else if (dc7.f4(captionMessage.k)) {
                charSequence4 = "🖼 ";
            } else {
                charSequence4 = "📎 ";
            }
            if (captionMessage.C2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - nm.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = nm.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(charSequence4).append(charSequence7);
            }
            int length = str2.length();
            CharSequence charSequence8 = str2;
            if (length > 150) {
                charSequence8 = str2.subSequence(0, 150);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.k6();
            zz6.j(captionMessage.k.entities, charSequence8, spannableString, 264);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                zz6.a(arrayList, spannableString, fontMetricsInt);
            }
            CharSequence append = new SpannableStringBuilder(charSequence4).append(nm.O2(spannableString));
            if (z) {
                append = v(append);
            }
            return N(i, append, charSequence);
        } else {
            dc7 dc7Var3 = this.i1;
            TLRPC.Message message4 = dc7Var3.k;
            qoc qocVar = message4.rich_message;
            ule uleVar = this.N4;
            if (qocVar != null) {
                if (qocVar.blocks.size() == 1) {
                    z2 = dc7.a3(this.i1.k.rich_message.blocks.get(0));
                } else {
                    z2 = false;
                }
                SpannableStringBuilder N = N(i, this.i1.v, charSequence);
                if (z2 && !X()) {
                    try {
                        bt4 bt4Var = new bt4(yle.j9, uleVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        N.setSpan(bt4Var, i2, N.length(), 33);
                        return N;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                return N;
            } else if (message4.media != null && !dc7Var3.T3()) {
                this.d0 = yle.E0[this.H0 ? 1 : 0];
                int i4 = yle.i9;
                dc7 dc7Var4 = this.i1;
                TLRPC.MessageMedia messageMedia = dc7Var4.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
                    if (tL_textWithEntities != null && tL_textWithEntities.entities != null) {
                        SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                        zz6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString2, -1);
                        zz6.a(tL_messageMediaPoll.poll.question.entities, spannableString2, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = fj3.a(2131231059, spannableString2, true);
                    } else {
                        charSequence3 = fj3.a(2131231059, tL_textWithEntities.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
                    if (tL_textWithEntities3 != null && tL_textWithEntities3.entities != null) {
                        SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                        TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                        zz6.j(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString3, -1);
                        zz6.a(tL_messageMediaToDo.todo.title.entities, spannableString3, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                        charSequence3 = fj3.a(2131231053, spannableString3, true);
                    } else {
                        charSequence3 = fj3.a(2131231053, tL_textWithEntities3.text, true);
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                    charSequence3 = fj3.a(2131231054, messageMedia.game.title, true);
                } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
                    charSequence3 = messageMedia.title;
                } else if (dc7Var4.D == 14) {
                    charSequence3 = h50.j("🎧 \u2068", dc7Var4.B1(true), " - ", this.i1.D1(true), "\u2069");
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    int size3 = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
                    if (this.V1) {
                        if (size3 > 1) {
                            M0 = fj6.G(size3, "Media", new Object[0]);
                        } else {
                            M0 = fj6.M0(2131753886, null);
                        }
                    } else if (size3 > 1) {
                        M0 = fj6.G(size3, "Photos", new Object[0]);
                    } else {
                        M0 = fj6.M0(2131753901, null);
                    }
                    charSequence3 = l9b.b1(fj6.a0(null, null, 2131753902, M0));
                    i4 = yle.j9;
                } else if (this.U1 > 1) {
                    boolean z3 = this.V1;
                    ArrayList arrayList2 = this.j1;
                    if (z3) {
                        if (arrayList2 == null) {
                            size2 = 0;
                        } else {
                            size2 = arrayList2.size();
                        }
                        G = fj6.G(size2, "Media", new Object[0]);
                    } else {
                        if (arrayList2 == null) {
                            size = 0;
                        } else {
                            size = arrayList2.size();
                        }
                        G = fj6.G(size, "Photos", new Object[0]);
                    }
                    charSequence3 = G;
                    i4 = yle.j9;
                } else {
                    charSequence3 = charSequence2.toString();
                    i4 = yle.j9;
                }
                if (charSequence3 instanceof String) {
                    charSequence3 = ((String) charSequence3).replace('\n', ' ');
                }
                if (dc7.f5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
                    charSequence3 = new SpannableStringBuilder(n0()).append(charSequence3);
                }
                if (z) {
                    charSequence3 = v(charSequence3);
                }
                SpannableStringBuilder N2 = N(i, charSequence3, charSequence);
                if (!X()) {
                    try {
                        bt4 bt4Var2 = new bt4(i4, uleVar);
                        if (this.c0) {
                            i2 = charSequence.length() + 2;
                        }
                        N2.setSpan(bt4Var2, i2, N2.length(), 33);
                        return N2;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                return N2;
            } else {
                dc7 dc7Var5 = this.i1;
                String str3 = dc7Var5.k.message;
                if (str3 != null) {
                    if (dc7Var5.C2()) {
                        CharSequence charSequence9 = this.i1.d2;
                        O2 = str3;
                        if (charSequence9 != null) {
                            O2 = charSequence9;
                        }
                        int measuredWidth2 = getMeasuredWidth() - nm.M(this.L + 33);
                        if (this.c0) {
                            if (!TextUtils.isEmpty(charSequence)) {
                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                            }
                            measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                        }
                        if (measuredWidth2 > 0) {
                            O2 = nm.R(O2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                        }
                    } else {
                        int length2 = str3.length();
                        CharSequence charSequence10 = str3;
                        if (length2 > 150) {
                            charSequence10 = str3.subSequence(0, 150);
                        }
                        O2 = nm.O2(charSequence10);
                    }
                    ?? spannableString4 = new SpannableString(O2);
                    dc7 dc7Var6 = this.i1;
                    if (dc7Var6 != null) {
                        dc7Var6.k6();
                    }
                    dc7 dc7Var7 = this.i1;
                    Pattern pattern = zz6.X1;
                    zz6.j(dc7Var7.k.entities, dc7Var7.v, spannableString4, 264);
                    dc7 dc7Var8 = this.i1;
                    if (dc7Var8 != null && (message = dc7Var8.k) != null) {
                        ArrayList<TLRPC.MessageEntity> arrayList3 = message.entities;
                        TextPaint textPaint2 = this.d0;
                        if (textPaint2 != null) {
                            fontMetricsInt = textPaint2.getFontMetricsInt();
                        }
                        zz6.a(arrayList3, spannableString4, fontMetricsInt);
                    }
                    if (z) {
                        spannableString4 = v(spannableString4);
                    }
                    return N(i, spannableString4, charSequence);
                }
                return new SpannableStringBuilder();
            }
        }
    }

    public final boolean R() {
        zia ziaVar = this.w0;
        if (ziaVar != null && !((ArrayList) ziaVar.d).isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        if (qe2.Y(this.k2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        bxb bxbVar = this.k2;
        if (bxbVar != null && bxbVar.forum && this.Q == null) {
            if (!this.g1) {
                return true;
            }
            return false;
        }
        return this.c1;
    }

    public final boolean U() {
        if (this.M0 > 0) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        if (this.M0 != 0) {
            return true;
        }
        return false;
    }

    public boolean X() {
        bxb bxbVar;
        if (!U() && !this.S0 && (bxbVar = this.k2) != null) {
            if (!bxbVar.forum) {
                if (qe2.p0(bxbVar)) {
                    if (!qe2.A(this.I0, this.k2, 24)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            if (!this.S) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Y() {
        k2d k2dVar;
        if (!X() && !this.x0.w && (k2dVar = this.j2) != null && !k2dVar.self) {
            h3d h3dVar = k2dVar.status;
            int i = this.I0;
            if (h3dVar == null || h3dVar.expires > 0 || !mk7.w1(i).f0.containsKey(Long.valueOf(this.j2.id))) {
                h3d h3dVar2 = this.j2.status;
                if (h3dVar2 != null && h3dVar2.expires > ConnectionsManager.getInstance(i).getCurrentTime()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean Z(float f) {
        if (!fj6.a0) {
            if (f >= 0.0f && f < nm.M(60.0f)) {
                return true;
            }
            return false;
        } else if (f >= getMeasuredWidth() - nm.M(60.0f) && f < getMeasuredWidth()) {
            return true;
        } else {
            return false;
        }
    }

    public final void a0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.C3 == z) {
            if (!getIsPinned()) {
                this.C3 = false;
                return;
            }
            return;
        }
        this.C3 = z;
        float f = 1.0f;
        if (z2) {
            if (z) {
                f = 0.0f;
            }
            this.B3 = f;
        } else {
            if (!z) {
                f = 0.0f;
            }
            this.B3 = f;
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.S8));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.i9));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.e9));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.S5));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.h9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.f9));
        hashSet.add(Integer.valueOf(yle.b9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.Bi));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.uk));
        hashSet.add(Integer.valueOf(yle.vk));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.Nk));
        hashSet.add(Integer.valueOf(yle.Mk));
        hashSet.add(Integer.valueOf(yle.Q8));
    }

    public final void b0() {
        float f;
        boolean z = apa.m1;
        this.p1 = z;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.G1 = f;
        this.e2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        if (!getIsPinned() || !this.C3) {
            f2 = 0.0f;
        }
        this.B3 = f2;
        this.A3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        an anVar = this.r4;
        if (anVar != null && this.A3) {
            anVar.a();
        }
        an anVar2 = this.s4;
        if (anVar2 != null && this.A3) {
            anVar2.a();
        }
    }

    public final void c0(boolean z, boolean z2) {
        if (this.u2 == null) {
            if (!z) {
                return;
            }
            ab abVar = new ab(this, getContext(), this.N4, (byte) 1);
            this.u2 = abVar;
            abVar.b(-1, yle.X5, yle.e7);
            this.u2.setDrawUnchecked(false);
            this.u2.setDrawBackgroundAsArc(3);
            addView(this.u2);
        }
        this.u2.a(z, z2);
        B();
    }

    public final void d0(long j, dc7 dc7Var, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = dc7Var;
        this.y2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (dc7Var != null) {
            int i3 = dc7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        if (dc7Var != null) {
            i2 = dc7Var.j1();
        } else {
            i2 = 0;
        }
        this.o1 = i2;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        if (dc7Var != null && dc7Var.T4()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a1 = z3;
        dc7 dc7Var2 = this.i1;
        if (dc7Var2 != null) {
            this.b1 = dc7Var2.k.send_state;
        }
        j0(0, z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(g0c g0cVar, int i, int i2) {
        boolean z;
        if (this.K0 != g0cVar.id) {
            ValueAnimator valueAnimator = this.E4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.E4.cancel();
            }
            this.D4 = false;
            this.B4 = -1;
        }
        this.K0 = g0cVar.id;
        this.F4 = System.currentTimeMillis();
        boolean z2 = true;
        this.Q0 = true;
        if (g0cVar instanceof r0c) {
            this.N0 = g0cVar.community_id;
        } else {
            this.N0 = 0L;
        }
        if (g0cVar instanceof s0c) {
            this.M0 = ((s0c) g0cVar).folder.id;
            n89 n89Var = this.i2;
            if (n89Var != null) {
                n89Var.H = this;
                n89Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        Runnable runnable = this.d5;
        if (runnable == null) {
            z2 = false;
        }
        if (z != z2) {
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                    this.d5 = null;
                }
            } else {
                this.d5 = ex7.f(this.I0).h(this, ex7.o3, new ng2(this, (byte) 29));
            }
        }
        if (this.w0 == null) {
            this.w0 = new zia(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (j0(0, false)) {
            requestLayout();
        }
        z();
        y();
        x();
        B();
    }

    public final void f0(TLRPC.TL_forumTopic tL_forumTopic, long j, dc7 dc7Var, boolean z, boolean z2) {
        boolean z3;
        n89 n89Var;
        this.Q = tL_forumTopic;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.S = z3;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        Drawable drawable = dc7Var.j2[0];
        if (drawable instanceof it4) {
            ((it4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = dc7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = dc7Var.k.date;
        this.W0 = false;
        this.o1 = dc7Var.j1();
        this.a1 = dc7Var.T4();
        dc7 dc7Var2 = this.i1;
        if (dc7Var2 != null) {
            this.b1 = dc7Var2.k.send_state;
        }
        if (!z2) {
            this.B4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (n89Var = this.i2) != null) {
            n89Var.H = this;
            n89Var.h();
        }
        j0(0, z2);
    }

    public final void g0(int i, dc7 dc7Var) {
        boolean z;
        boolean z2;
        int i2;
        String str;
        float f;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = dc7Var.p0;
        TLObject tLObject = dc7Var.n0;
        if (dc7Var.L4()) {
            TL_stories.StoryItem storyItem = dc7Var.k.media.storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    arrayList = document.thumbs;
                    tLObject = document;
                } else {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        arrayList = photo.sizes;
                        tLObject = photo;
                    }
                }
            } else {
                return;
            }
        }
        TLRPC.PhotoSize T = pg4.T(arrayList);
        TLRPC.PhotoSize photoSize = null;
        if (T == null) {
            T = pg4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = pg4.y(arrayList, nm.b1(false), false, null, true);
        if (T != y) {
            photoSize = y;
        }
        if (photoSize == null || !bu3.q(this.I0).d(dc7Var)) {
            photoSize = T;
        }
        if (T != null) {
            if (!this.V1 && !dc7.Z4(dc7Var.k) && !dc7Var.u4()) {
                z = false;
            } else {
                z = true;
            }
            this.V1 = z;
            int i3 = this.U1;
            if (i3 < 3) {
                this.U1 = i3 + 1;
                if ((dc7.Z4(dc7Var.k) || dc7Var.u4()) && !dc7Var.E2()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a2[i] = z2;
                this.b2[i] = dc7Var.E2();
                if (dc7Var.D == 1 && photoSize != null) {
                    i2 = photoSize.size;
                } else {
                    i2 = 0;
                }
                if (dc7Var.E2()) {
                    str = "5_5_b";
                } else {
                    str = "20_20";
                }
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].X(au5.f(photoSize, tLObject), str, au5.f(T, tLObject), str, null, i2, null, dc7Var, 0);
                ImageReceiver imageReceiver = imageReceiverArr[i];
                if (dc7Var.u4()) {
                    f = 18.0f;
                } else {
                    f = 2.0f;
                }
                imageReceiver.o0(nm.M(f));
                h0(i, dc7Var.W1(30));
                this.b0 = false;
            }
        }
    }

    public float getClipProgress() {
        return this.w1;
    }

    public int getCurrentDialogFolderId() {
        return this.M0;
    }

    public long getDialogId() {
        return this.K0;
    }

    public boolean getHasUnread() {
        if (this.V0 == 0 && !this.W0) {
            return false;
        }
        return true;
    }

    public boolean getIsMuted() {
        return this.c1;
    }

    public boolean getIsPinned() {
        if (!this.E3 && !this.F3) {
            return false;
        }
        return true;
    }

    public dc7 getMessage() {
        return this.i1;
    }

    public int getMessageId() {
        return this.o1;
    }

    public java.lang.String getMessageNameString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.getMessageNameString():java.lang.String");
    }

    public long getStarsPrice() {
        return this.t2;
    }

    @Override
    public float getTranslationX() {
        return this.z1;
    }

    public final void h0(int i, qz9 qz9Var) {
        ImageReceiver imageReceiver = this.Y1[i];
        if (qz9Var == null) {
            imageReceiver.H1 = null;
            return;
        }
        sy9[] sy9VarArr = this.Z1;
        if (sy9VarArr[i] == null) {
            sy9VarArr[i] = new sy9();
        }
        sy9 sy9Var = sy9VarArr[i];
        sy9Var.f(qz9Var, 0L);
        imageReceiver.H1 = new f92(sy9Var, imageReceiver, (byte) 24);
    }

    public final void i0() {
        n89 n89Var = this.i2;
        if (n89Var != null) {
            if (this.S) {
                n89Var.K = nm.M(24.0f);
                this.i2.L = nm.M(24.0f);
                this.i2.M = 0.0f;
            } else {
                r92 r92Var = this.x0;
                RectF rectF = r92Var.F;
                RectF rectF2 = r92Var.F;
                n89Var.K = rectF.centerY();
                this.i2.L = rectF2.centerX();
                this.i2.M = rectF2.width() / 2.0f;
                if (!mk7.w1(this.I0).S1().h.isEmpty()) {
                    this.i2.M -= nm.O(3.5f);
                }
                n89 n89Var2 = this.i2;
                this.c2.p();
                n89Var2.getClass();
            }
            n89 n89Var3 = this.i2;
            if (!n89Var3.E && n89Var3.I != null) {
                AnimatorSet animatorSet = n89Var3.B;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    n89Var3.B.cancel();
                }
                n89Var3.E = true;
                n89Var3.F = true;
                n89Var3.D = 0.0f;
                n89Var3.I.getTranslationY();
                Typeface typeface = nm.a;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new l89(n89Var3, (byte) 3));
                ofFloat.setInterpolator(i63.h);
                ofFloat.setDuration(250L);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new l89(n89Var3, (byte) 4));
                i63 i63Var = i63.j;
                ofFloat2.setInterpolator(i63Var);
                ofFloat2.setDuration(150L);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new l89(n89Var3, (byte) 5));
                ofFloat3.setInterpolator(i63Var);
                ofFloat3.setDuration(135L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                n89Var3.B = animatorSet2;
                animatorSet2.addListener(new by8(n89Var3, (byte) 6));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(ofFloat2, ofFloat3);
                animatorSet3.setStartDelay(180L);
                n89Var3.B.playTogether(ofFloat, animatorSet3);
                n89Var3.B.start();
            }
        }
    }

    @Override
    public final void invalidate() {
        if (lmb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable != this.B1 && drawable != yle.s1) {
            super.invalidateDrawable(drawable);
        } else {
            invalidate(drawable.getBounds());
        }
    }

    public final boolean j0(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.j0(int, boolean):boolean");
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.k0():void");
    }

    public final void l0(boolean z) {
        koc kocVar;
        boolean z2;
        if (this.d5 != null && this.j2 != null) {
            kocVar = mk7.w1(this.I0).R2(this.j2.id);
        } else {
            kocVar = null;
        }
        boolean z3 = kocVar instanceof noc;
        if (this.r2 == z3 && this.t2 == gj3.j(kocVar)) {
            return;
        }
        this.r2 = z3;
        this.t2 = gj3.j(kocVar);
        if (!z) {
            this.q2.g(this.r2, true);
            if (this.t2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.s2.g(z2, true);
        }
        invalidate();
    }

    public final void m0() {
        StaticLayout staticLayout;
        int i;
        if (this.U1 > 0) {
            if (X()) {
                staticLayout = this.l3;
            } else {
                staticLayout = this.i3;
            }
            if (X()) {
                i = this.g3;
            } else {
                i = this.f3;
            }
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        wi3[] wi3VarArr = (wi3[]) ((Spanned) text).getSpans(0, text.length(), wi3.class);
                        boolean[] zArr = this.X1;
                        if (wi3VarArr != null && wi3VarArr.length > 0) {
                            int spanStart = ((Spanned) text).getSpanStart(wi3VarArr[0]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                            if (ceil != 0 && !this.A0 && !this.B0) {
                                ceil += nm.M(3.0f);
                            }
                            for (int i2 = 0; i2 < this.U1; i2++) {
                                this.Y1[i2].O0 = i + ceil + nm.M((this.P4 + 2) * i2);
                                zArr[i2] = true;
                            }
                            return;
                        }
                        for (int i3 = 0; i3 < 3; i3++) {
                            zArr[i3] = false;
                        }
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        b0();
        this.q3 = nn.update(0, this, this.q3, this.i3);
        this.r3 = nn.update(0, this, this.r3, this.w3);
        this.s3 = nn.update(0, this, this.s3, this.l3);
        this.t3 = nn.update(0, this, this.t3, this.D2);
        an anVar = this.r4;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.s4;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        float f;
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.A3 = false;
        if (getIsPinned() && this.C3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.B3 = f;
        this.c2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        ic9 ic9Var = this.B1;
        if (ic9Var != null) {
            ic9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        in3 in3Var = this.w4;
        if (in3Var != null) {
            in3Var.d.remove(Long.valueOf(this.K0));
        }
        an anVar = this.r4;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.s4;
        if (anVar2 != null) {
            anVar2.b();
        }
        nn.release(this, this.q3);
        nn.release(this, this.r3);
        nn.release(this, this.s3);
        nn.release(this, this.t3);
        this.x0.g();
        this.f0 = null;
    }

    @Override
    public void onDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        n89 n89Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (W() && (n89Var = this.i2) != null && apa.m1 && n89Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!W() && this.H4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296262, fj6.M0(2131754936, null)));
            }
        }
        ab abVar = this.u2;
        if (abVar != null && abVar.a.q) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l0 == 0.0f && !this.S && !this.I && this.x0.a(this, motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b;
        int i5;
        int M;
        int i6;
        if (this.K0 != 0 || this.J0 != null) {
            ub ubVar = this.q4;
            if (ubVar != null) {
                ubVar.layout(0, 0, nm.M(22.0f), nm.M(22.0f));
            }
            if (this.u2 != null) {
                byte b2 = this.L;
                boolean z2 = this.v2;
                if (!z2 && !apa.l1) {
                    b = 27;
                } else {
                    b = 29;
                }
                int M2 = nm.M(b2 - b);
                if (this.n0) {
                    i6 = nm.M(8.0f);
                    M = (getMeasuredHeight() - this.u2.getMeasuredHeight()) >> 1;
                } else {
                    if (fj6.a0) {
                        M2 = (i3 - i) - M2;
                    }
                    float f = this.a0;
                    if (!z2 && !apa.l1) {
                        i5 = 0;
                    } else {
                        i5 = 6;
                    }
                    int i7 = M2;
                    M = nm.M(f + i5);
                    i6 = i7;
                }
                ab abVar = this.u2;
                abVar.layout(i6, M, abVar.getMeasuredWidth() + i6, this.u2.getMeasuredHeight() + M);
            }
            int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
            if (measuredWidth == this.O4 && !this.D0) {
                return;
            }
            this.D0 = false;
            this.O4 = measuredWidth;
            try {
                w();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b;
        byte b2;
        ub ubVar = this.q4;
        if (ubVar != null) {
            ubVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(22.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(22.0f), 1073741824));
        }
        ab abVar = this.u2;
        if (abVar != null) {
            abVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.v2;
            if (!z && !apa.l1) {
                b = this.M;
            } else {
                b = this.N;
            }
            if (R() && ((!z && !apa.l1) || X())) {
                if (X()) {
                    b2 = this.P;
                } else {
                    b2 = this.O;
                }
            } else {
                b2 = 0;
            }
            setMeasuredDimension(size, nm.M(b + b2) + (this.w2 ? 1 : 0));
            this.T = false;
            if (this.S && !R()) {
                w();
                if (this.U) {
                    this.T = true;
                    w();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), C());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        dc7 captionMessage;
        k2d b2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(fj6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.l2 != null) {
                sb.append(fj6.M0(2131754772, null));
                sb.append(". ");
            }
            if (this.S && this.Q != null) {
                sb.append(fj6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            } else {
                k2d k2dVar = this.j2;
                if (k2dVar != null) {
                    if (faf.B(k2dVar)) {
                        sb.append(fj6.M0(2131745795, null));
                    } else if (faf.u(this.j2)) {
                        sb.append(fj6.M0(2131754205, null));
                    } else {
                        if (this.j2.bot) {
                            sb.append(fj6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        k2d k2dVar2 = this.j2;
                        if (k2dVar2.self) {
                            sb.append(fj6.M0(2131745430, null));
                        } else {
                            sb.append(jx2.m(0, k2dVar2.first_name, k2dVar2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    bxb bxbVar = this.k2;
                    if (bxbVar != null) {
                        if (bxbVar.broadcast) {
                            sb.append(fj6.M0(2131754900, null));
                        } else {
                            sb.append(fj6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.k2.title);
                        sb.append(". ");
                    }
                }
            }
        }
        if (this.n4) {
            sb.append(fj6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(fj6.M0(2131754824, null));
            sb.append(". ");
        }
        if (Y()) {
            sb.append(fj6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(fj6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(fj6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(fj6.M0(2131754836, null));
            sb.append(". ");
        }
        dc7 dc7Var = this.i1;
        if (dc7Var != null && this.M0 == 0) {
            int i3 = this.U0;
            if (i3 == 0) {
                i3 = dc7Var.k.date;
            }
            String s = fj6.s(i3, true);
            if (this.i1.b4()) {
                sb.append(fj6.a0("AccDescrSentDate", null, 2131754760, s));
            } else {
                sb.append(fj6.a0("AccDescrReceivedDate", null, 2131754784, s));
            }
            sb.append(". ");
            if (this.k2 != null && !this.i1.b4() && this.i1.D3() && this.i1.k.action == null && (b2 = mk7.w1(this.I0).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                sb.append(jx2.m(0, b2.first_name, b2.last_name));
                sb.append(". ");
            }
            if (this.l2 == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.i1.v);
                if (!this.i1.T3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                    if (sb2.length() > 0) {
                        sb2.append(". ");
                    }
                    sb2.append(captionMessage.z);
                }
                StaticLayout staticLayout = this.i3;
                if (staticLayout == null) {
                    length = -1;
                } else {
                    length = staticLayout.getText().length();
                }
                if (length > 0) {
                    int length2 = sb2.length();
                    int indexOf = sb2.indexOf("\n", length);
                    if (indexOf < length2 && indexOf >= 0) {
                        length2 = indexOf;
                    }
                    int indexOf2 = sb2.indexOf("\t", length);
                    if (indexOf2 < length2 && indexOf2 >= 0) {
                        length2 = indexOf2;
                    }
                    int indexOf3 = sb2.indexOf(" ", length);
                    if (indexOf3 < length2 && indexOf3 >= 0) {
                        length2 = indexOf3;
                    }
                    sb.append(sb2.substring(0, length2));
                } else {
                    sb.append((CharSequence) sb2);
                }
            }
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        accessibilityEvent.setContentDescription(sb);
        setContentDescription(sb);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        an3 an3Var;
        if (i == 2131296262 && (an3Var = this.H4) != null) {
            an3Var.k5(this);
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    @Override
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(n89 n89Var) {
        this.i2 = n89Var;
    }

    public void setBottomClip(int i) {
        this.y1 = i;
    }

    public void setClipProgress(float f) {
        this.w1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.K0 = j;
    }

    public void setCustomMessage(String str) {
        if (!TextUtils.equals(this.L0, str)) {
            this.L0 = str;
            w();
            requestLayout();
        }
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(ti3 ti3Var) {
        this.J0 = ti3Var;
        this.o1 = 0;
        j0(0, true);
        z();
        y();
        x();
        B();
    }

    public void setDialogCellDelegate(ui3 ui3Var) {
        this.g0 = ui3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.u4 != z) {
            invalidate();
        }
        this.u4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.m0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.H1 == z) {
            return;
        }
        if (this.L1 == null) {
            this.L1 = new mie(fj6.M0(2131752966, null), 14.0f, nm.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.F3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            w();
        }
        invalidate();
    }

    public void setPreloader(in3 in3Var) {
        this.w4 = in3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.A1 = z;
    }

    public void setTitleOverride(String str) {
        this.O0 = str;
    }

    public void setTopClip(int i) {
        this.x1 = i;
    }

    @Override
    public void setTranslationX(float f) {
        if (f == this.z1) {
            return;
        }
        this.z1 = f;
        ic9 ic9Var = this.B1;
        boolean z = true;
        if (ic9Var != null && f == 0.0f) {
            ic9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = apa.m1;
            this.E1 = 0.0f;
            this.A1 = false;
        }
        float f2 = this.z1;
        if (f2 != 0.0f) {
            this.A1 = true;
        } else {
            this.F1 = 0.0f;
            this.E1 = 0.0f;
            this.D1 = false;
        }
        if (this.A1 && !this.w) {
            boolean z2 = this.D1;
            if (Math.abs(f2) < getMeasuredWidth() * 0.45f) {
                z = false;
            }
            this.D1 = z;
            if (z2 != z && this.p1 == apa.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 != 0 || this.J0 != null) {
                    j0(0, true);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final CharSequence v(CharSequence charSequence) {
        if (this.U1 > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.insert(0, (CharSequence) " ");
            valueOf.setSpan(new wi3(nm.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
            return valueOf;
        }
        return charSequence;
    }

    public void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.w():void");
    }

    public final void x() {
        TLRPC.Message message;
        dc7 dc7Var = this.i1;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            aec aecVar = message.action;
            if ((aecVar instanceof ogc) && this.a1) {
                tg2 e = tg2.e(this.I0);
                long j = this.K0;
                czb czbVar = ((ogc) aecVar).theme;
                e.q(j, fne.c(czbVar), czbVar, false);
            }
        }
    }

    public final void y() {
        boolean z;
        float f;
        bxb bxbVar = this.k2;
        if (bxbVar != null && bxbVar.call_active && bxbVar.call_not_empty) {
            z = true;
        } else {
            z = false;
        }
        this.z2 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.t1 = f;
    }

    public final void z() {
        float f;
        k2d b2;
        if (this.j2 != null && (b2 = mk7.w1(this.I0).b2(Long.valueOf(this.j2.id))) != null) {
            this.j2 = b2;
        }
        if (Y()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.s1 = f;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lmb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public yi3(Context context, boolean z) {
        this(null, context, z, t9f.w0, null);
    }
}
