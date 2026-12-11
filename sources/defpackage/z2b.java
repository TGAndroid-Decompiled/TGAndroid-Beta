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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class z2b extends FrameLayout {
    public float A0;
    public float B0;
    public ValueAnimator C0;
    public final RectF D0;
    public final hc6[] E;
    public e8b E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final l15[] G;
    public final int[] G0;
    public final TextPaint H;
    public final int[] H0;
    public final xwb I;
    public final y2b[] J;
    public final y2b K;
    public final FrameLayout L;
    public final lf0 M;
    public final b2b N;
    public boolean O;
    public boolean P;
    public final TextView Q;
    public final ImageView R;
    public final ImageView S;
    public final ImageView T;
    public boolean U;
    public Boolean V;
    public final View.OnClickListener W;
    public final ewb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public final View.OnClickListener b0;
    public final r2b c;
    public e2b c0;
    public final lf0[] d;
    public final TL_stars.starGiftAttributeBackdrop[] d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public of0 e0;
    public final LinearLayout[] f;
    public of0 f0;
    public of0 g0;
    public final FrameLayout.LayoutParams[] h;
    public boolean h0;
    public CharSequence i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public float m0;
    public final v25 n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public final jia q0;
    public final hc6[] r;
    public final Paint[] r0;
    public final hc6 s;
    public final RadialGradient[] s0;
    public final Matrix[] t0;
    public RadialGradient u0;
    public final Matrix v0;
    public final TextView w;
    public final Paint w0;
    public int x;
    public final TL_stars.starGiftAttributePattern[] x0;
    public final FrameLayout y;
    public final nm[] y0;
    public int z0;

    public z2b(Context context, ewb ewbVar, Runnable runnable, View.OnClickListener onClickListener, lza lzaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        y2b[] y2bVarArr;
        int i5;
        this.d = new lf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new hc6[5];
        this.E = new hc6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new l15[5];
        this.c0 = new e2b(0, 0);
        this.d0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.q0 = new jia(this, (byte) 23);
        this.r0 = new Paint[3];
        this.s0 = new RadialGradient[3];
        this.t0 = new Matrix[3];
        this.v0 = new Matrix();
        int i6 = 1;
        this.w0 = new Paint(1);
        int i7 = 2;
        this.x0 = new TL_stars.starGiftAttributePattern[2];
        this.y0 = new nm[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.r0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            nm[] nmVarArr = this.y0;
            f = 28.0f;
            if (i9 >= nmVarArr.length) {
                break;
            }
            nmVarArr[i9] = new nm(am.M(28.0f), this);
            i9++;
        }
        this.B0 = 1.0f;
        this.D0 = new RectF();
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.H0 = new int[12];
        this.a = ewbVar;
        this.W = onClickListener4;
        this.a0 = onClickListener5;
        this.b0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            lf0[] lf0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= lf0VarArr.length) {
                break;
            }
            lf0VarArr[i10] = new ix4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], b1f.e(-1, -1, 119));
            lf0 lf0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            lf0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        hc6 hc6Var = new hc6(context, null);
        this.s = hc6Var;
        hc6Var.setTextSize(1, 12.0f);
        hc6Var.setGravity(17);
        hxb.X(hc6Var, jwb.G6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new u2b(this, (byte) 0));
        n7f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(am.M(7.0f), 0, am.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.Q = textView2;
        textView2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(am.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        n7f.a(textView2);
        xwb xwbVar = new xwb((byte) 17, context, this);
        this.I = xwbVar;
        xwbVar.setOrientation(0);
        this.J = new y2b[3];
        int i11 = 0;
        while (true) {
            y2b[] y2bVarArr2 = this.J;
            if (i11 >= y2bVarArr2.length) {
                break;
            }
            y2bVarArr2[i11] = new y2b(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].a(2131231174, jh6.M0(2131750393, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].a(2131231108, jh6.M0(2131750380, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].a(2131231125, jh6.M0(2131750388, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(jwb.Z(0, 285212671, 16, 16));
            n7f.b(this.J[i11], 0.075f, 1.5f);
            xwb xwbVar2 = this.I;
            y2b y2bVar = this.J[i11];
            if (i11 != y2bVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            xwbVar2.addView(y2bVar, b1f.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        y2b y2bVar2 = new y2b(context);
        this.K = y2bVar2;
        y2bVar2.a(2131231098, jh6.M0(2131742678, null), false);
        y2bVar2.setBackground(jwb.Z(0, 285212671, 16, 16));
        n7f.b(y2bVar2, 0.075f, 1.5f);
        y2bVar2.setVisibility(8);
        this.I.addView(y2bVar2, i6, b1f.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.L = frameLayout;
                this.f[i12].addView(frameLayout, b1f.r(-1, 144, 119));
                lf0 lf0Var2 = new lf0(context);
                this.M = lf0Var2;
                lf0Var2.setRoundRadius(am.M(41.0f));
                frameLayout.addView(lf0Var2, b1f.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new hc6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(am.o());
                this.r[i12].setSingleLine();
                hc6 hc6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                hc6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], b1f.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new hc6(context, null);
                this.E[i12].setTextColor(jwb.w0(jwb.j5, ewbVar));
                this.E[i12].setTextSize(1, 14.0f);
                hxb.G(this.E[i12], jwb.Xc, ewbVar);
                this.E[i12].setLineSpacing(am.M(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], b1f.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                b2b b2bVar = new b2b(context, ewbVar);
                this.N = b2bVar;
                this.f[i12].addView(b2bVar, b1f.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = b1f.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new hc6(context, null);
                hc6[] hc6VarArr = this.r;
                if (i12 == 3) {
                    hc6VarArr[i12].setTextColor(-1);
                } else {
                    hc6VarArr[i12].setTextColor(jwb.w0(jwb.j5, ewbVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(am.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                hc6 hc6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(hc6Var3, b1f.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, b1f.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, b1f.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new hc6(context, null);
                    hc6[] hc6VarArr2 = this.E;
                    if (i12 == 3) {
                        hc6VarArr2[i12].setTextColor(jwb.r1(0.75f, -1));
                    } else {
                        hc6VarArr2[i12].setTextColor(jwb.w0(jwb.j5, ewbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    hxb.G(this.E[i12], jwb.Xc, ewbVar);
                    this.E[i12].setLineSpacing(am.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], b1f.e(-2, -2, 17));
                    this.y.addView(this.Q, b1f.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = b1f.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new hc6(context, null);
                    hc6[] hc6VarArr3 = this.E;
                    if (i12 == 3) {
                        hc6VarArr3[i12].setTextColor(jwb.r1(0.75f, -1));
                    } else {
                        hc6VarArr3[i12].setTextColor(jwb.w0(jwb.j5, ewbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    hxb.G(this.E[i12], jwb.Xc, ewbVar);
                    this.E[i12].setLineSpacing(am.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    hc6 hc6Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = b1f.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(hc6Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.d0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = am.M(f4);
                this.G[i12] = new l15(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(am.M(30.0f), am.M(2.0f), am.M(30.0f), am.M(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], b1f.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, b1f.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = b1f.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, b1f.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        r2b r2bVar = new r2b(context);
        this.c = r2bVar;
        addView(r2bVar, b1f.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.R = imageView;
        imageView.setBackground(jwb.K(am.M(f2), 620756991));
        imageView.setImageResource(2131232106);
        n7f.a(imageView);
        addView(imageView, b1f.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new kn3(runnable, (byte) 9));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.S = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(jwb.f0(553648127, 1, -1));
        n7f.a(imageView2);
        if (lzaVar != null) {
            addView(imageView2, b1f.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(lzaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setContentDescription(jh6.M0(2131754874, null));
        imageView3.setImageResource(2131231757);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(jwb.f0(553648127, 1, -1));
        n7f.a(imageView3);
        addView(imageView3, b1f.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        v25 v25Var = new v25(context);
        this.n = v25Var;
        v25Var.b(jh6.M0(2131749694, null), true);
        x25 x25Var = v25Var.a;
        if (x25Var.w == null) {
            e8b e8bVar = new e8b(2, 12);
            x25Var.w = e8bVar;
            e8bVar.h = 5.0f;
        }
        x25Var.g();
        v25Var.setScaleX(1.2f);
        v25Var.setScaleY(1.2f);
        addView(v25Var, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        v25Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.C0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new v2b(this, (byte) 1));
        this.C0.addListener(new w2b(this, (byte) 4));
        this.C0.setDuration(320L);
        this.C0.setInterpolator(r63.g);
        this.C0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.z0;
        float f5 = this.A0;
        RadialGradient[] radialGradientArr = this.s0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        Matrix[] matrixArr = this.t0;
        Paint[] paintArr = this.r0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
                paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[2];
                i2 = vo2.k(vo2.o(vo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.A0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.A0) * this.c0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return vo2.k(vo2.o(vo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
            paintArr[1].setAlpha((int) (this.c0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[1];
            i2 = vo2.k(vo2.o(vo2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.A0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f * this.A0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return vo2.k(vo2.o(vo2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i2 = 0;
        if (stargiftattributebackdrop == null) {
            i = 0;
        } else {
            i = stargiftattributebackdrop.pattern_color | (-16777216);
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        if (stargiftattributebackdrop2 != null) {
            i2 = stargiftattributebackdrop2.pattern_color | (-16777216);
        }
        int f5 = vo2.f(this.A0, i, i2);
        nm[] nmVarArr = this.y0;
        nmVarArr[1].k(Integer.valueOf(f5));
        bza.a(canvas, 0, nmVarArr[1], f3, f4, this.c0.a(1), this.B0);
        canvas.restore();
    }

    public void d(defpackage.e2b r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2b.d(e2b):void");
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float max;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        z2b z2bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        r2b r2bVar;
        float max2;
        y2b y2bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = am.M(80.0f) + am.X1(this.c0.a(1), am.M(8.0f), am.M(24.0f));
        e2b e2bVar = this.c0;
        if ((e2bVar.b(0) && e2bVar.b(2)) || ((e2bVar.b(2) && e2bVar.b(3)) || (e2bVar.b(3) && e2bVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(e2bVar.a(0), Math.max(e2bVar.a(2), e2bVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.d0;
        if (i2 > 0 && stargiftattributebackdropArr2[0] != null) {
            if (this.u0 != null && this.c0.a(2) >= 1.0f) {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            } else {
                Paint[] paintArr = this.r0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.t0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.s0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.u0 != null && this.c0.a(2) > 0.0f) {
                Paint paint = this.w0;
                paint.setAlpha((int) (this.c0.a(2) * 255.0f));
                Matrix matrix = this.v0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.u0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        }
        if (this.c0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.H0;
        int[] iArr5 = this.G0;
        int[] iArr6 = this.F0;
        if (stargiftattributebackdrop != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i3] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i3] = vo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        r2b r2bVar2 = this.c;
        if (r2bVar2.s == null && r2bVar2.w == null && r2bVar2.x == null) {
            z2bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            r2bVar = r2bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            l2b l2bVar = r2bVar2.s;
            float f10 = r2bVar2.y;
            int[] iArr7 = this.G0;
            int[] iArr8 = this.F0;
            int[] iArr9 = this.H0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            z2bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            r2bVar2.a(canvas2, l2bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar2.a(canvas2, r2bVar2.w, r2bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar2.a(canvas2, r2bVar2.x, r2bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar = r2bVar2;
            z2bVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            e2b e2bVar2 = z2bVar.c0;
            if (e2bVar2.b(0) && e2bVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(e2bVar2.a(0), e2bVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            nm[] nmVarArr = z2bVar.y0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                nmVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                bza.a(canvas, 0, nmVarArr[0], z2bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (z2bVar.c0.a(2) > f7) {
                canvas.save();
                nmVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = am.P;
                LinearLayout[] linearLayoutArr = z2bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = z2bVar.L;
                float x2 = frameLayout.getX() + x;
                lf0 lf0Var = z2bVar.M;
                rectF.set(lf0Var.getX() + x2, lf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), lf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + lf0Var.getWidth(), lf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + lf0Var.getHeight());
                bza.c(canvas, nmVarArr[0], z2bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, z2bVar.c0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                y2b[] y2bVarArr = z2bVar.J;
                if (i6 > y2bVarArr.length) {
                    break;
                }
                if (i6 < y2bVarArr.length) {
                    y2bVar = y2bVarArr[i6];
                } else {
                    y2bVar = z2bVar.K;
                }
                int[] iArr10 = iArr2;
                if (jwb.H1(y2bVar.getBackground(), iArr10[Utilities.j(Math.round((((y2bVar.getWidth() / f8) + y2bVar.getX()) / z2bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    y2bVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = z2bVar.w;
            if (textView != null && z2bVar.x != i7) {
                z2bVar.x = i7;
                textView.setTextColor(i7);
                jwb.H1(textView.getBackground(), i8, false);
            }
            if (r2bVar.s != null || r2bVar.w != null || r2bVar.x != null) {
                z2bVar.E[0].setTextColor(i7);
            }
            if (z2bVar.c0.a(2) > f7) {
                if (z2bVar.E0 == null) {
                    z2bVar.E0 = new e8b(i, 12);
                }
                FrameLayout frameLayout2 = z2bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = z2bVar.D0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                z2bVar.E0.g(rectF2);
                z2bVar.E0.d();
                z2bVar.E0.a(canvas2, jwb.r1(z2bVar.c0.a(2), -1));
                z2bVar.invalidate();
            }
        }
        if (z2bVar.c0.a(1) > f7) {
            z2bVar.c(f4, f3, z2bVar.getWidth(), z2bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, am.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.s0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, am.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.u0 = radialGradient2;
            this.w0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.t0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.r0[i].setShader(radialGradientArr[i]);
    }

    public final void f(org.telegram.tgnet.tl.TL_stars.StarGift r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2b.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.x0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.y0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.c0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + am.M(160.0f) + am.M(f);
        } else if (this.c0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + am.M(160.0f) + am.M(f);
        } else {
            if (this.c0.d(2)) {
                M = am.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.c0.d(3)) {
                M = am.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.c0.d(4)) {
                return 0;
            } else {
                b2b b2bVar = this.N;
                if (b2bVar.getMeasuredHeight() > 0) {
                    return b2bVar.getMeasuredHeight();
                }
                return am.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = am.M(160.0f) + am.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.c0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = am.M(160.0f) + am.M(f2);
        float a2 = (this.c0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + am.M(64.0f))) + (this.c0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = am.M(f3);
        float a3 = (this.c0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + am.M(160.0f) + M4)) + a2;
        b2b b2bVar = this.N;
        if (b2bVar.getMeasuredHeight() > 0) {
            M = b2bVar.getMeasuredHeight();
        } else {
            M = am.M(550.0f);
        }
        return (this.c0.a(4) * M) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public lf0 getUpgradeImageView() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        lf0[] lf0VarArr = this.d;
        if (i > 0) {
            return lf0VarArr[2];
        }
        return lf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        if (i > 0) {
            return stargiftattributemodelArr[2];
        }
        return stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.x0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2b.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        xwb xwbVar = this.I;
        xwbVar.setVisibility(0);
        y2b[] y2bVarArr = this.J;
        y2bVarArr[0].setAlpha(1.0f);
        y2bVarArr[0].a(2131231125, jh6.M0(2131750388, null), false);
        y2bVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        y2b y2bVar = this.K;
        y2bVar.setVisibility(i);
        y2bVar.setOnClickListener(onClickListener2);
        y2bVarArr[1].a(2131231108, jh6.M0(2131750380, null), false);
        y2bVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) y2bVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        y2bVarArr[2].setVisibility(8);
        xwbVar.requestLayout();
    }

    public final void l() {
        hc6[] hc6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        hc6 hc6Var;
        int i;
        int i2;
        int i3;
        int i4;
        hc6[] hc6VarArr2 = this.r;
        if (hc6VarArr2 != null && (hc6VarArr = this.E) != null && (stargiftattributebackdropArr = this.d0) != null) {
            int w0 = jwb.w0(jwb.j5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                hc6 hc6Var2 = hc6VarArr2[i5];
                if (hc6Var2 != null && hc6VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = w0;
                    } else {
                        i = -1;
                    }
                    hc6Var2.setTextColor(i);
                    hc6 hc6Var3 = hc6VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                        if (stargiftattributebackdrop == null) {
                            i3 = w0;
                        } else {
                            i3 = stargiftattributebackdrop.text_color | (-16777216);
                        }
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
                        if (stargiftattributebackdrop2 == null) {
                            i4 = w0;
                        } else {
                            i4 = stargiftattributebackdrop2.text_color | (-16777216);
                        }
                        i2 = vo2.f(this.A0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = w0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    hc6Var3.setTextColor(i2);
                }
            }
            if (hc6VarArr.length > 2 && (hc6Var = hc6VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    w0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                hc6Var.setTextColor(w0);
            }
        }
    }

    public final void m() {
        boolean z = this.k0;
        y2b[] y2bVarArr = this.J;
        if (!z && !this.j0) {
            y2bVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new wo2(2131232252, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131750388, null));
            y2bVarArr[0].a(2131231125, spannableStringBuilder, false);
            return;
        }
        y2bVarArr[0].setAlpha(1.0f);
        y2bVarArr[0].a(2131231125, jh6.M0(2131750388, null), false);
    }

    public final void n() {
        this.o0 = am.O(33.33f) / am.O(160.0f);
        FrameLayout frameLayout = this.b;
        hc6[] hc6VarArr = this.r;
        this.m0 = ((((Math.min(hc6VarArr[2].getPaint().measureText(hc6VarArr[2].getText().toString()), hc6VarArr[2].getWidth()) + hc6VarArr[2].getWidth()) / 2.0f) + (hc6VarArr[2].getX() + (-frameLayout.getLeft()))) + am.M(24.0f)) - (am.M(126.67f) / 2.0f);
        this.n0 = (am.M(124.0f) + (-frameLayout.getTop())) - (am.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm[] nmVarArr = this.y0;
        nmVarArr[0].a();
        nmVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm[] nmVarArr = this.y0;
        nmVarArr[0].b();
        nmVarArr[1].b();
        am.r(this.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c0.b(2)) {
            n();
            d(this.c0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        m();
    }

    public void setPreviewAttributes(gza gzaVar) {
        e2b e2bVar = this.c0;
        if (e2bVar != null && e2bVar.b == 1 && isAttachedToWindow()) {
            am.r(this.q0);
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            int i = 1 - this.z0;
            this.z0 = i;
            lf0[] lf0VarArr = this.d;
            z99 y = lf0VarArr[2 - i].getImageReceiver().y();
            z99 y2 = lf0VarArr[this.z0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.P(false, y.p());
            }
            int i2 = this.z0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = gzaVar.a;
            this.d0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, gzaVar.b, true);
            int i3 = this.z0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = gzaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            t7b.f1(lf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.z0 + 1].document, 160);
            a();
            float f = this.z0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new v2b(this, (byte) 0));
            this.p0.addListener(new w2b(this, (byte) 3));
            this.p0.setDuration(320L);
            this.p0.setInterpolator(r63.h);
            this.p0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.e0 = new of0(o5b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.f0 = new of0(o5b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.g0 = new of0(o5b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.A0 = 0.0f;
        this.z0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.f0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.e0.b();
        lf0[] lf0VarArr = this.d;
        t7b.f1(lf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.g0.b();
        this.d0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.e0.f;
        t7b.f1(lf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        jia jiaVar = this.q0;
        am.r(jiaVar);
        am.g3(jiaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(hk hkVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = hkVar.l();
        ik ikVar = hkVar.a;
        this.O = !l;
        hc6[] hc6VarArr = this.E;
        TextView textView = this.Q;
        if (!l) {
            ik ikVar2 = ik.b;
            if (ikVar == ikVar2) {
                z = true;
            } else {
                z = false;
            }
            if (ikVar == ikVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) t7b.I0(hkVar.q(), 1.0f, ','));
            if (ikVar == ikVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(t7b.u1(jh6.V(null, null, 2131749605, t7b.Y0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.d0[0];
            textView.setBackground(jwb.b0(am.M(12.0f), vo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.l0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).setListener(new w2b(this, (byte) 0)).start();
            hc6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(r63Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            r63 r63Var2 = r63.h;
            duration2.setInterpolator(r63Var2).setListener(new w2b(this, (byte) 2)).setListener(new w2b(this, (byte) 1)).start();
            hc6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(r63Var2).start();
        }
        boolean z3 = this.O;
        y2b[] y2bVarArr = this.J;
        if (z3) {
            y2bVarArr[2].a(2131231123, jh6.M0(2131750387, null), true);
        } else {
            y2bVarArr[2].a(2131231124, jh6.M0(2131750401, null), true);
        }
        y2bVarArr[2].setOnClickListener(this.a0);
    }

    public void setShowOptions(boolean z) {
        this.U = z;
        d(this.c0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.i0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        y2b y2bVar = this.J[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742671;
        } else {
            i = 2131231097;
            i2 = 2131742679;
        }
        y2bVar.a(i, jh6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        y2b y2bVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        y2bVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = rjc.r((TLRPC.User) tLObject);
            str = jh6.M0(2131747484, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = ve2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = jh6.H(',', "Subscribers", i);
                } else {
                    lowerCase = jh6.M0(2131751349, null);
                }
            } else if (i > 1) {
                lowerCase = jh6.H(',', "Members", i);
            } else {
                lowerCase = jh6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(tLObject);
        this.M.g(tLObject, zc0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.c0);
    }

    public void k(int i) {
    }
}
