package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public class vxa extends FrameLayout {
    public final zwc[] A0;
    public final cn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final aa6[] H;
    public y2b H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final s05[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final nve L;
    public final i39[] M;
    public final i39 N;
    public final FrameLayout O;
    public final wf0 P;
    public final axa Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final wue a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final oxa c;
    public final View.OnClickListener c0;
    public final wf0[] d;
    public final View.OnClickListener d0;
    public final vwc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public cxa f0;
    public final twc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public zf0 h0;
    public zf0 i0;
    public zf0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final y15 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final aa6[] r;
    public float r0;
    public final aa6 s;
    public ValueAnimator s0;
    public final jva t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public vxa(Context context, wue wueVar, Runnable runnable, View.OnClickListener onClickListener, mua muaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        float f4;
        int i3;
        float f5;
        int i4;
        i39[] i39VarArr;
        int i5;
        this.d = new wf0[5];
        this.e = new vwc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new aa6[5];
        this.H = new aa6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new s05[5];
        this.f0 = new cxa(0, 0);
        this.g0 = new twc[3];
        this.t0 = new jva(this, (byte) 7);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i6 = 1;
        this.z0 = new Paint(1);
        int i7 = 2;
        this.A0 = new zwc[2];
        this.B0 = new cn[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            cn[] cnVarArr = this.B0;
            f = 28.0f;
            if (i9 >= cnVarArr.length) {
                break;
            }
            cnVarArr[i9] = new cn(pm.M(28.0f), this);
            i9++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = wueVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            wf0[] wf0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= wf0VarArr.length) {
                break;
            }
            wf0VarArr[i10] = new lw4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i10], g2i.e(-1, -1, 119));
            wf0 wf0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            wf0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        aa6 aa6Var = new aa6(context, null);
        this.s = aa6Var;
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new rxa(this, (byte) 0));
        u8i.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        u8i.a(textView2);
        nve nveVar = new nve((byte) 19, context, this);
        this.L = nveVar;
        nveVar.setOrientation(0);
        this.M = new i39[3];
        int i11 = 0;
        while (true) {
            i39[] i39VarArr2 = this.M;
            if (i11 >= i39VarArr2.length) {
                break;
            }
            i39VarArr2[i11] = new i39(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.M[i11].a(2131231175, rf6.M0(2131750318, null), false);
                        this.M[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.M[i11].a(2131231109, rf6.M0(2131750305, null), false);
                    this.M[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.M[i11].a(2131231126, rf6.M0(2131750313, null), false);
                this.M[i11].setOnClickListener(onClickListener2);
            }
            this.M[i11].setBackground(ave.X(0, 285212671, 16, 16));
            u8i.b(this.M[i11], 0.075f, 1.5f);
            nve nveVar2 = this.L;
            i39 i39Var = this.M[i11];
            if (i11 != i39VarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            nveVar2.addView(i39Var, g2i.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        i39 i39Var2 = new i39(context);
        this.N = i39Var2;
        i39Var2.a(2131231099, rf6.M0(2131742514, null), false);
        i39Var2.setBackground(ave.X(0, 285212671, 16, 16));
        u8i.b(i39Var2, 0.075f, 1.5f);
        i39Var2.setVisibility(8);
        this.L.addView(i39Var2, i6, g2i.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
        this.y = new FrameLayout(context);
        int i12 = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.f;
            if (i12 >= linearLayoutArr.length) {
                break;
            }
            linearLayoutArr[i12] = new LinearLayout(context);
            this.f[i12].setOrientation(1);
            if (i12 == 2) {
                FrameLayout frameLayout = new FrameLayout(context);
                this.O = frameLayout;
                this.f[i12].addView(frameLayout, g2i.r(-1, 144, 119));
                wf0 wf0Var2 = new wf0(context);
                this.P = wf0Var2;
                wf0Var2.setRoundRadius(pm.M(41.0f));
                frameLayout.addView(wf0Var2, g2i.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new aa6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(pm.o());
                this.r[i12].setSingleLine();
                aa6 aa6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                aa6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], g2i.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i12] = new aa6(context, null);
                this.H[i12].setTextColor(ave.u0(ave.d5, wueVar));
                this.H[i12].setTextSize(1, 14.0f);
                bwe.G(this.H[i12], ave.Rc, wueVar);
                this.H[i12].setLineSpacing(pm.M(2.0f), 1.0f);
                this.H[i12].setDisablePaddingsOffsetY(true);
                this.H[i12].setSingleLine();
                this.H[i12].setGravity(17);
                this.H[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i12], g2i.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                axa axaVar = new axa(context, wueVar);
                this.Q = axaVar;
                this.f[i12].addView(axaVar, g2i.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = g2i.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new aa6(context, null);
                aa6[] aa6VarArr = this.r;
                if (i12 == 3) {
                    aa6VarArr[i12].setTextColor(-1);
                } else {
                    aa6VarArr[i12].setTextColor(ave.u0(ave.d5, wueVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(pm.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                aa6 aa6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(aa6Var3, g2i.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, g2i.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, g2i.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i12] = new aa6(context, null);
                    aa6[] aa6VarArr2 = this.H;
                    if (i12 == 3) {
                        aa6VarArr2[i12].setTextColor(ave.q1(0.75f, -1));
                    } else {
                        aa6VarArr2[i12].setTextColor(ave.u0(ave.d5, wueVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    bwe.G(this.H[i12], ave.Rc, wueVar);
                    this.H[i12].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i12], g2i.e(-2, -2, 17));
                    this.y.addView(this.T, g2i.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = g2i.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.H[i12] = new aa6(context, null);
                    aa6[] aa6VarArr3 = this.H;
                    if (i12 == 3) {
                        aa6VarArr3[i12].setTextColor(ave.q1(0.75f, -1));
                    } else {
                        aa6VarArr3[i12].setTextColor(ave.u0(ave.d5, wueVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    bwe.G(this.H[i12], ave.Rc, wueVar);
                    this.H[i12].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    aa6 aa6Var4 = this.H[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = g2i.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(aa6Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.g0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = pm.M(f4);
                this.J[i12] = new s05(context);
                this.J[i12].setVisibility(8);
                this.J[i12].setPadding(pm.M(30.0f), pm.M(2.0f), pm.M(30.0f), pm.M(2.0f));
                if (i12 == 0) {
                    this.K = this.J[i12].getTextPaint();
                }
                this.f[i12].addView(this.J[i12], g2i.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.L, g2i.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = g2i.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, g2i.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        oxa oxaVar = new oxa(context);
        this.c = oxaVar;
        addView(oxaVar, g2i.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(ave.I(pm.M(f2), 620756991));
        imageView.setImageResource(2131232111);
        u8i.a(imageView);
        addView(imageView, g2i.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new sm3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(2131231117);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(ave.d0(553648127, 1, -1));
        u8i.a(imageView2);
        if (muaVar != null) {
            addView(imageView2, g2i.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(muaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(rf6.M0(2131754874, null));
        imageView3.setImageResource(2131231762);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(ave.d0(553648127, 1, -1));
        u8i.a(imageView3);
        addView(imageView3, g2i.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        y15 y15Var = new y15(context);
        this.n = y15Var;
        y15Var.b(rf6.M0(2131749616, null), true);
        a25 a25Var = y15Var.a;
        if (a25Var.w == null) {
            y2b y2bVar = new y2b(2, 12);
            a25Var.w = y2bVar;
            y2bVar.h = 5.0f;
        }
        a25Var.g();
        y15Var.setScaleX(1.2f);
        y15Var.setScaleY(1.2f);
        addView(y15Var, g2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        y15Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new sxa(this, (byte) 1));
        this.F0.addListener(new txa(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(t43.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        twc[] twcVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && twcVarArr[2] != null) {
                paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                twc twcVar = twcVarArr[2];
                i2 = en2.l(en2.p(en2.f(0.25f, twcVar.edge_color | (-16777216), twcVar.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.D0 < 1.0f && twcVarArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                twc twcVar2 = twcVarArr[1];
                return en2.l(en2.p(en2.f(0.25f, twcVar2.edge_color | (-16777216), twcVar2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && twcVarArr[1] != null) {
            paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            twc twcVar3 = twcVarArr[1];
            i2 = en2.l(en2.p(en2.f(0.25f, twcVar3.edge_color | (-16777216), twcVar3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.D0 > 0.0f && twcVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            twc twcVar4 = twcVarArr[2];
            return en2.l(en2.p(en2.f(0.25f, twcVar4.edge_color | (-16777216), twcVar4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        twc[] twcVarArr = this.g0;
        twc twcVar = twcVarArr[1];
        int i2 = 0;
        if (twcVar == null) {
            i = 0;
        } else {
            i = twcVar.pattern_color | (-16777216);
        }
        twc twcVar2 = twcVarArr[2];
        if (twcVar2 != null) {
            i2 = twcVar2.pattern_color | (-16777216);
        }
        int f5 = en2.f(this.D0, i, i2);
        cn[] cnVarArr = this.B0;
        cnVarArr[1].k(Integer.valueOf(f5));
        aua.a(canvas, 0, cnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    public void d(defpackage.cxa r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxa.d(cxa):void");
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float max;
        twc[] twcVarArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        vxa vxaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        oxa oxaVar;
        float max2;
        i39 i39Var;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = pm.M(80.0f) + pm.Y1(this.f0.a(1), pm.M(8.0f), pm.M(24.0f));
        cxa cxaVar = this.f0;
        if ((cxaVar.b(0) && cxaVar.b(2)) || ((cxaVar.b(2) && cxaVar.b(3)) || (cxaVar.b(3) && cxaVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(cxaVar.a(0), Math.max(cxaVar.a(2), cxaVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        twc[] twcVarArr2 = this.g0;
        if (i2 > 0 && twcVarArr2[0] != null) {
            if (this.x0 != null && this.f0.a(2) >= 1.0f) {
                twcVarArr = twcVarArr2;
            } else {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                twcVarArr = twcVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.x0 != null && this.f0.a(2) > 0.0f) {
                Paint paint = this.z0;
                paint.setAlpha((int) (this.f0.a(2) * 255.0f));
                Matrix matrix = this.y0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.x0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            twcVarArr = twcVarArr2;
        }
        if (this.f0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        twc twcVar = twcVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (twcVar != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                twc twcVar2 = twcVarArr[0];
                iArr5[i3] = twcVar2.text_color | (-16777216);
                iArr6[i3] = en2.f(0.25f, twcVar2.edge_color | (-16777216), twcVar2.pattern_color | (-16777216));
                iArr4[i3] = twcVarArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        oxa oxaVar2 = this.c;
        if (oxaVar2.s == null && oxaVar2.w == null && oxaVar2.x == null) {
            vxaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            oxaVar = oxaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            ixa ixaVar = oxaVar2.s;
            float f10 = oxaVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            vxaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            oxaVar2.a(canvas2, ixaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar2.a(canvas2, oxaVar2.w, oxaVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar2.a(canvas2, oxaVar2.x, oxaVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar = oxaVar2;
            vxaVar.invalidate();
        }
        if (i2 > 0 && twcVarArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            cxa cxaVar2 = vxaVar.f0;
            if (cxaVar2.b(0) && cxaVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(cxaVar2.a(0), cxaVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            cn[] cnVarArr = vxaVar.B0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                cnVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                aua.a(canvas, 0, cnVarArr[0], vxaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (vxaVar.f0.a(2) > f7) {
                canvas.save();
                cnVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = pm.P;
                LinearLayout[] linearLayoutArr = vxaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = vxaVar.O;
                float x2 = frameLayout.getX() + x;
                wf0 wf0Var = vxaVar.P;
                rectF.set(wf0Var.getX() + x2, wf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), wf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + wf0Var.getWidth(), wf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + wf0Var.getHeight());
                aua.c(canvas, cnVarArr[0], vxaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, vxaVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                i39[] i39VarArr = vxaVar.M;
                if (i6 > i39VarArr.length) {
                    break;
                }
                if (i6 < i39VarArr.length) {
                    i39Var = i39VarArr[i6];
                } else {
                    i39Var = vxaVar.N;
                }
                int[] iArr10 = iArr2;
                if (ave.G1(i39Var.getBackground(), iArr10[Utilities.j(Math.round((((i39Var.getWidth() / f8) + i39Var.getX()) / vxaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    i39Var.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = vxaVar.w;
            if (textView != null && vxaVar.x != i7) {
                vxaVar.x = i7;
                textView.setTextColor(i7);
                ave.G1(textView.getBackground(), i8, false);
            }
            if (oxaVar.s != null || oxaVar.w != null || oxaVar.x != null) {
                vxaVar.H[0].setTextColor(i7);
            }
            if (vxaVar.f0.a(2) > f7) {
                if (vxaVar.H0 == null) {
                    vxaVar.H0 = new y2b(i, 12);
                }
                FrameLayout frameLayout2 = vxaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = vxaVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                vxaVar.H0.g(rectF2);
                vxaVar.H0.d();
                vxaVar.H0.a(canvas2, ave.q1(vxaVar.f0.a(2), -1));
                vxaVar.invalidate();
            }
        }
        if (vxaVar.f0.a(1) > f7) {
            vxaVar.c(f4, f3, vxaVar.getWidth(), vxaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, twc twcVar) {
        if (twcVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, pm.M(168.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.x0 = radialGradient2;
            this.z0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.w0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.u0[i].setShader(radialGradientArr[i]);
    }

    public final void f(defpackage.fwc r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxa.f(fwc, boolean, boolean, boolean):void");
    }

    public final void g(int i, zwc zwcVar, boolean z) {
        if (zwcVar != null) {
            zwc[] zwcVarArr = this.A0;
            if (zwcVarArr[i] != zwcVar) {
                zwcVarArr[i] = zwcVar;
                this.B0[i].i(zwcVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        float f = 10.0f;
        twc[] twcVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (twcVarArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + pm.M(160.0f) + pm.M(f);
        } else if (this.f0.d(1)) {
            if (twcVarArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + pm.M(160.0f) + pm.M(f);
        } else {
            if (this.f0.d(2)) {
                M = pm.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.f0.d(3)) {
                M = pm.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.f0.d(4)) {
                return 0;
            } else {
                axa axaVar = this.Q;
                if (axaVar.getMeasuredHeight() > 0) {
                    return axaVar.getMeasuredHeight();
                }
                return pm.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        twc[] twcVarArr = this.g0;
        float f3 = 10.0f;
        if (twcVarArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = pm.M(160.0f) + pm.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (twcVarArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = pm.M(160.0f) + pm.M(f2);
        float a2 = (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + pm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (twcVarArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = pm.M(f3);
        float a3 = (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + pm.M(160.0f) + M4)) + a2;
        axa axaVar = this.Q;
        if (axaVar.getMeasuredHeight() > 0) {
            M = axaVar.getMeasuredHeight();
        } else {
            M = pm.M(550.0f);
        }
        return (this.f0.a(4) * M) + a3;
    }

    public twc getUpgradeBackdropAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        twc[] twcVarArr = this.g0;
        if (i > 0) {
            return twcVarArr[2];
        }
        return twcVarArr[1];
    }

    public wf0 getUpgradeImageView() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        wf0[] wf0VarArr = this.d;
        if (i > 0) {
            return wf0VarArr[2];
        }
        return wf0VarArr[1];
    }

    public vwc getUpgradeImageViewAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        vwc[] vwcVarArr = this.e;
        if (i > 0) {
            return vwcVarArr[2];
        }
        return vwcVarArr[1];
    }

    public zwc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxa.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        nve nveVar = this.L;
        nveVar.setVisibility(0);
        i39[] i39VarArr = this.M;
        i39VarArr[0].setAlpha(1.0f);
        i39VarArr[0].a(2131231126, rf6.M0(2131750313, null), false);
        i39VarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        i39 i39Var = this.N;
        i39Var.setVisibility(i);
        i39Var.setOnClickListener(onClickListener2);
        i39VarArr[1].a(2131231109, rf6.M0(2131750305, null), false);
        i39VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) i39VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        i39VarArr[2].setVisibility(8);
        nveVar.requestLayout();
    }

    public final void l() {
        aa6[] aa6VarArr;
        twc[] twcVarArr;
        aa6 aa6Var;
        int i;
        int i2;
        int i3;
        int i4;
        aa6[] aa6VarArr2 = this.r;
        if (aa6VarArr2 != null && (aa6VarArr = this.H) != null && (twcVarArr = this.g0) != null) {
            int u0 = ave.u0(ave.d5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                aa6 aa6Var2 = aa6VarArr2[i5];
                if (aa6Var2 != null && aa6VarArr[i5] != null) {
                    if (twcVarArr[Math.min(1, i5)] == null) {
                        i = u0;
                    } else {
                        i = -1;
                    }
                    aa6Var2.setTextColor(i);
                    aa6 aa6Var3 = aa6VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        twc twcVar = twcVarArr[1];
                        if (twcVar == null) {
                            i3 = u0;
                        } else {
                            i3 = twcVar.text_color | (-16777216);
                        }
                        twc twcVar2 = twcVarArr[2];
                        if (twcVar2 == null) {
                            i4 = u0;
                        } else {
                            i4 = twcVar2.text_color | (-16777216);
                        }
                        i2 = en2.f(this.D0, i3, i4);
                    } else {
                        twc twcVar3 = twcVarArr[i5];
                        if (twcVar3 == null) {
                            i2 = u0;
                        } else {
                            i2 = (-16777216) | twcVar3.text_color;
                        }
                    }
                    aa6Var3.setTextColor(i2);
                }
            }
            if (aa6VarArr.length > 2 && (aa6Var = aa6VarArr[2]) != null) {
                twc twcVar4 = twcVarArr[0];
                if (twcVar4 != null) {
                    u0 = twcVar4.text_color | (-16777216);
                }
                aa6Var.setTextColor(u0);
            }
        }
    }

    public final void m() {
        boolean z = this.n0;
        i39[] i39VarArr = this.M;
        if (!z && !this.m0) {
            i39VarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new fn2(2131232257, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131750313, null));
            i39VarArr[0].a(2131231126, spannableStringBuilder, false);
            return;
        }
        i39VarArr[0].setAlpha(1.0f);
        i39VarArr[0].a(2131231126, rf6.M0(2131750313, null), false);
    }

    public final void n() {
        this.r0 = pm.O(33.33f) / pm.O(160.0f);
        FrameLayout frameLayout = this.b;
        aa6[] aa6VarArr = this.r;
        this.p0 = ((((Math.min(aa6VarArr[2].getPaint().measureText(aa6VarArr[2].getText().toString()), aa6VarArr[2].getWidth()) + aa6VarArr[2].getWidth()) / 2.0f) + (aa6VarArr[2].getX() + (-frameLayout.getLeft()))) + pm.M(24.0f)) - (pm.M(126.67f) / 2.0f);
        this.q0 = (pm.M(124.0f) + (-frameLayout.getTop())) - (pm.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn[] cnVarArr = this.B0;
        cnVarArr[0].a();
        cnVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn[] cnVarArr = this.B0;
        cnVarArr[0].b();
        cnVarArr[1].b();
        pm.r(this.t0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f0.b(2)) {
            n();
            d(this.f0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        m();
    }

    public void setPreviewAttributes(eua euaVar) {
        cxa cxaVar = this.f0;
        if (cxaVar != null && cxaVar.b == 1 && isAttachedToWindow()) {
            pm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            wf0[] wf0VarArr = this.d;
            a79 x = wf0VarArr[2 - i].getImageReceiver().x();
            a79 x2 = wf0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            twc twcVar = euaVar.a;
            this.g0[i2] = twcVar;
            e(i2, twcVar);
            g(1, euaVar.b, true);
            int i3 = this.C0 + 1;
            vwc vwcVar = euaVar.c;
            vwc[] vwcVarArr = this.e;
            vwcVarArr[i3] = vwcVar;
            n2b.n1(wf0VarArr[i3].getImageReceiver(), vwcVarArr[this.C0 + 1].document, 160);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new sxa(this, (byte) 0));
            this.s0.addListener(new txa(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(t43.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<hwc> arrayList) {
        this.h0 = new zf0(l0b.j(arrayList, vwc.class));
        this.i0 = new zf0(l0b.j(arrayList, zwc.class));
        this.j0 = new zf0(l0b.j(arrayList, twc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (zwc) this.i0.e(), true);
        vwc[] vwcVarArr = this.e;
        vwcVarArr[1] = (vwc) this.h0.e();
        wf0[] wf0VarArr = this.d;
        n2b.n1(wf0VarArr[1].getImageReceiver(), vwcVarArr[1].document, 160);
        twc twcVar = (twc) this.j0.e();
        this.g0[1] = twcVar;
        e(1, twcVar);
        vwcVarArr[2] = (vwc) this.h0.f;
        n2b.n1(wf0VarArr[2].getImageReceiver(), vwcVarArr[2].document, 160);
        jva jvaVar = this.t0;
        pm.r(jvaVar);
        pm.i3(jvaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(wk wkVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = wkVar.l();
        xk xkVar = wkVar.a;
        this.R = !l;
        aa6[] aa6VarArr = this.H;
        TextView textView = this.T;
        if (!l) {
            xk xkVar2 = xk.b;
            if (xkVar == xkVar2) {
                z = true;
            } else {
                z = false;
            }
            if (xkVar == xkVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) n2b.P0(wkVar.q(), 1.0f, ','));
            if (xkVar == xkVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(n2b.B1(rf6.V(null, null, 2131749529, n2b.f1(z2, str, f, null)), z));
            twc twcVar = this.g0[0];
            textView.setBackground(ave.Z(pm.M(12.0f), en2.f(0.25f, twcVar.edge_color | (-16777216), twcVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).setListener(new txa(this, (byte) 0)).start();
            aa6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(t43Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).setListener(new txa(this, (byte) 2)).setListener(new txa(this, (byte) 1)).start();
            aa6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(t43Var2).start();
        }
        boolean z3 = this.R;
        i39[] i39VarArr = this.M;
        if (z3) {
            i39VarArr[2].a(2131231124, rf6.M0(2131750312, null), true);
        } else {
            i39VarArr[2].a(2131231125, rf6.M0(2131750326, null), true);
        }
        i39VarArr[2].setOnClickListener(this.d0);
    }

    public void setShowOptions(boolean z) {
        this.a0 = z;
        d(this.f0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.l0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        i39 i39Var = this.M[1];
        if (z) {
            i = 2131231101;
            i2 = 2131742507;
        } else {
            i = 2131231098;
            i2 = 2131742515;
        }
        i39Var.a(i, rf6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        i39 i39Var = this.M[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        i39Var.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof s8d) {
            str2 = iif.r((s8d) tLObject);
            str = rf6.M0(2131747358, null);
        } else if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            String str3 = iqbVar.title;
            boolean V = gd2.V(iqbVar);
            int i = iqbVar.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = rf6.H(',', "Subscribers", i);
                } else {
                    lowerCase = rf6.M0(2131751313, null);
                }
            } else if (i > 1) {
                lowerCase = rf6.H(',', "Members", i);
            } else {
                lowerCase = rf6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        this.P.g(tLObject, nd0Var);
        this.r[2].setText(str2);
        this.H[2].setText(str);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
