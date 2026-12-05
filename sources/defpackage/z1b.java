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
public class z1b extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public e7b D0;
    public final ya6[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final b05[] G;
    public final int[] G0;
    public final TextPaint H;
    public final zvb I;
    public final fu[] J;
    public final fu K;
    public final FrameLayout L;
    public final bf0 M;
    public final c1b N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final hvb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public f1b b0;
    public final s1b c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final bf0[] d;
    public ef0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public ef0 e0;
    public final LinearLayout[] f;
    public ef0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final l15 n;
    public float n0;
    public ValueAnimator o0;
    public final yma p0;
    public final Paint[] q0;
    public final ya6[] r;
    public final RadialGradient[] r0;
    public final ya6 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final cm[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public z1b(Context context, hvb hvbVar, Runnable runnable, View.OnClickListener onClickListener, nya nyaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        fu[] fuVarArr;
        int i5;
        this.d = new bf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new ya6[5];
        this.E = new ya6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new b05[5];
        this.b0 = new f1b(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new yma(this, (byte) 19);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i6 = 1;
        this.v0 = new Paint(1);
        int i7 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new cm[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.q0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            cm[] cmVarArr = this.x0;
            f = 28.0f;
            if (i9 >= cmVarArr.length) {
                break;
            }
            cmVarArr[i9] = new cm(pl.M(28.0f), this);
            i9++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = hvbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            bf0[] bf0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= bf0VarArr.length) {
                break;
            }
            bf0VarArr[i10] = new ax4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], j0f.e(-1, -1, 119));
            bf0 bf0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            bf0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        ya6 ya6Var = new ya6(context, null);
        this.s = ya6Var;
        ya6Var.setTextSize(1, 12.0f);
        ya6Var.setGravity(17);
        jwb.X(ya6Var, lvb.G6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new v1b(this, (byte) 0));
        x6f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(pl.M(7.0f), 0, pl.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        x6f.a(textView2);
        zvb zvbVar = new zvb((byte) 18, context, this);
        this.I = zvbVar;
        zvbVar.setOrientation(0);
        this.J = new fu[3];
        int i11 = 0;
        while (true) {
            fu[] fuVarArr2 = this.J;
            if (i11 >= fuVarArr2.length) {
                break;
            }
            fuVarArr2[i11] = new fu(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].e(2131231174, ag6.M0(2131750391, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].e(2131231108, ag6.M0(2131750378, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].e(2131231125, ag6.M0(2131750386, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(lvb.Z(0, 285212671, 16, 16));
            x6f.b(this.J[i11], 0.075f, 1.5f);
            zvb zvbVar2 = this.I;
            fu fuVar = this.J[i11];
            if (i11 != fuVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            zvbVar2.addView(fuVar, j0f.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        fu fuVar2 = new fu(context);
        this.K = fuVar2;
        fuVar2.e(2131231098, ag6.M0(2131742700, null), false);
        fuVar2.setBackground(lvb.Z(0, 285212671, 16, 16));
        x6f.b(fuVar2, 0.075f, 1.5f);
        fuVar2.setVisibility(8);
        this.I.addView(fuVar2, i6, j0f.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.f[i12].addView(frameLayout, j0f.r(-1, 144, 119));
                bf0 bf0Var2 = new bf0(context);
                this.M = bf0Var2;
                bf0Var2.setRoundRadius(pl.M(41.0f));
                frameLayout.addView(bf0Var2, j0f.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new ya6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(pl.o());
                this.r[i12].setSingleLine();
                ya6 ya6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                ya6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], j0f.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new ya6(context, null);
                this.E[i12].setTextColor(lvb.v0(lvb.j5, hvbVar));
                this.E[i12].setTextSize(1, 14.0f);
                jwb.G(this.E[i12], lvb.Xc, hvbVar);
                this.E[i12].setLineSpacing(pl.M(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], j0f.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                c1b c1bVar = new c1b(context, hvbVar);
                this.N = c1bVar;
                this.f[i12].addView(c1bVar, j0f.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = j0f.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new ya6(context, null);
                ya6[] ya6VarArr = this.r;
                if (i12 == 3) {
                    ya6VarArr[i12].setTextColor(-1);
                } else {
                    ya6VarArr[i12].setTextColor(lvb.v0(lvb.j5, hvbVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(pl.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                ya6 ya6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(ya6Var3, j0f.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, j0f.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, j0f.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new ya6(context, null);
                    ya6[] ya6VarArr2 = this.E;
                    if (i12 == 3) {
                        ya6VarArr2[i12].setTextColor(lvb.p1(0.75f, -1));
                    } else {
                        ya6VarArr2[i12].setTextColor(lvb.v0(lvb.j5, hvbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    jwb.G(this.E[i12], lvb.Xc, hvbVar);
                    this.E[i12].setLineSpacing(pl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], j0f.e(-2, -2, 17));
                    this.y.addView(this.P, j0f.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = j0f.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new ya6(context, null);
                    ya6[] ya6VarArr3 = this.E;
                    if (i12 == 3) {
                        ya6VarArr3[i12].setTextColor(lvb.p1(0.75f, -1));
                    } else {
                        ya6VarArr3[i12].setTextColor(lvb.v0(lvb.j5, hvbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    jwb.G(this.E[i12], lvb.Xc, hvbVar);
                    this.E[i12].setLineSpacing(pl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    ya6 ya6Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = j0f.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(ya6Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.c0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = pl.M(f4);
                this.G[i12] = new b05(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(pl.M(30.0f), pl.M(2.0f), pl.M(30.0f), pl.M(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], j0f.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, j0f.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = j0f.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, j0f.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        s1b s1bVar = new s1b(context);
        this.c = s1bVar;
        addView(s1bVar, j0f.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(lvb.K(pl.M(f2), 620756991));
        imageView.setImageResource(2131232104);
        x6f.a(imageView);
        addView(imageView, j0f.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new bn3(runnable, (byte) 8));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(lvb.f0(553648127, 1, -1));
        x6f.a(imageView2);
        if (nyaVar != null) {
            addView(imageView2, j0f.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(nyaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(ag6.M0(2131754874, null));
        imageView3.setImageResource(2131231756);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(lvb.f0(553648127, 1, -1));
        x6f.a(imageView3);
        addView(imageView3, j0f.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        l15 l15Var = new l15(context);
        this.n = l15Var;
        l15Var.b(ag6.M0(2131749691, null), true);
        n15 n15Var = l15Var.a;
        if (n15Var.w == null) {
            e7b e7bVar = new e7b(2, 12);
            n15Var.w = e7bVar;
            e7bVar.h = 5.0f;
        }
        n15Var.g();
        l15Var.setScaleX(1.2f);
        l15Var.setScaleY(1.2f);
        addView(l15Var, j0f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        l15Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new w1b(this, (byte) 1));
        this.B0.addListener(new x1b(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(j63.g);
        this.B0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.y0;
        float f5 = this.z0;
        RadialGradient[] radialGradientArr = this.r0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        Matrix[] matrixArr = this.s0;
        Paint[] paintArr = this.q0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
                paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[2];
                i2 = mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.z0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
            paintArr[1].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[1];
            i2 = mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.z0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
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
        int f5 = mo2.f(this.z0, i, i2);
        cm[] cmVarArr = this.x0;
        cmVarArr[1].k(Integer.valueOf(f5));
        cya.a(canvas, 0, cmVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    public void d(defpackage.f1b r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1b.d(f1b):void");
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
        z1b z1bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        s1b s1bVar;
        float max2;
        fu fuVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = pl.M(80.0f) + pl.W1(this.b0.a(1), pl.M(8.0f), pl.M(24.0f));
        f1b f1bVar = this.b0;
        if ((f1bVar.b(0) && f1bVar.b(2)) || ((f1bVar.b(2) && f1bVar.b(3)) || (f1bVar.b(3) && f1bVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(f1bVar.a(0), Math.max(f1bVar.a(2), f1bVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.c0;
        if (i2 > 0 && stargiftattributebackdropArr2[0] != null) {
            if (this.t0 != null && this.b0.a(2) >= 1.0f) {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            } else {
                Paint[] paintArr = this.q0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.s0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.r0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.t0 != null && this.b0.a(2) > 0.0f) {
                Paint paint = this.v0;
                paint.setAlpha((int) (this.b0.a(2) * 255.0f));
                Matrix matrix = this.u0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.t0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        }
        if (this.b0.a(1) > 0.0f) {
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
        int[] iArr4 = this.G0;
        int[] iArr5 = this.F0;
        int[] iArr6 = this.E0;
        if (stargiftattributebackdrop != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i3] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i3] = mo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        s1b s1bVar2 = this.c;
        if (s1bVar2.s == null && s1bVar2.w == null && s1bVar2.x == null) {
            z1bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            s1bVar = s1bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            m1b m1bVar = s1bVar2.s;
            float f10 = s1bVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            z1bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            s1bVar2.a(canvas2, m1bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar2.a(canvas2, s1bVar2.w, s1bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar2.a(canvas2, s1bVar2.x, s1bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar = s1bVar2;
            z1bVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            f1b f1bVar2 = z1bVar.b0;
            if (f1bVar2.b(0) && f1bVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(f1bVar2.a(0), f1bVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            cm[] cmVarArr = z1bVar.x0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                cmVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                cya.a(canvas, 0, cmVarArr[0], z1bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (z1bVar.b0.a(2) > f7) {
                canvas.save();
                cmVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = pl.P;
                LinearLayout[] linearLayoutArr = z1bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = z1bVar.L;
                float x2 = frameLayout.getX() + x;
                bf0 bf0Var = z1bVar.M;
                rectF.set(bf0Var.getX() + x2, bf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), bf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + bf0Var.getWidth(), bf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + bf0Var.getHeight());
                cya.c(canvas, cmVarArr[0], z1bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, z1bVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                fu[] fuVarArr = z1bVar.J;
                if (i6 > fuVarArr.length) {
                    break;
                }
                if (i6 < fuVarArr.length) {
                    fuVar = fuVarArr[i6];
                } else {
                    fuVar = z1bVar.K;
                }
                int[] iArr10 = iArr2;
                if (lvb.F1(fuVar.getBackground(), iArr10[Utilities.j(Math.round((((fuVar.getWidth() / f8) + fuVar.getX()) / z1bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    fuVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = z1bVar.w;
            if (textView != null && z1bVar.x != i7) {
                z1bVar.x = i7;
                textView.setTextColor(i7);
                lvb.F1(textView.getBackground(), i8, false);
            }
            if (s1bVar.s != null || s1bVar.w != null || s1bVar.x != null) {
                z1bVar.E[0].setTextColor(i7);
            }
            if (z1bVar.b0.a(2) > f7) {
                if (z1bVar.D0 == null) {
                    z1bVar.D0 = new e7b(i, 12);
                }
                FrameLayout frameLayout2 = z1bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = z1bVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                z1bVar.D0.g(rectF2);
                z1bVar.D0.d();
                z1bVar.D0.a(canvas2, lvb.p1(z1bVar.b0.a(2), -1));
                z1bVar.invalidate();
            }
        }
        if (z1bVar.b0.a(1) > f7) {
            z1bVar.c(f4, f3, z1bVar.getWidth(), z1bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, pl.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.t0 = radialGradient2;
            this.v0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.s0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.q0[i].setShader(radialGradientArr[i]);
    }

    public final void f(org.telegram.tgnet.tl.TL_stars.StarGift r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1b.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.w0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.x0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.b0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + pl.M(160.0f) + pl.M(f);
        } else if (this.b0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + pl.M(160.0f) + pl.M(f);
        } else {
            if (this.b0.d(2)) {
                M = pl.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.b0.d(3)) {
                M = pl.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.b0.d(4)) {
                return 0;
            } else {
                c1b c1bVar = this.N;
                if (c1bVar.getMeasuredHeight() > 0) {
                    return c1bVar.getMeasuredHeight();
                }
                return pl.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = pl.M(160.0f) + pl.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = pl.M(160.0f) + pl.M(f2);
        float a2 = (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + pl.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = pl.M(f3);
        float a3 = (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + pl.M(160.0f) + M4)) + a2;
        c1b c1bVar = this.N;
        if (c1bVar.getMeasuredHeight() > 0) {
            M = c1bVar.getMeasuredHeight();
        } else {
            M = pl.M(550.0f);
        }
        return (this.b0.a(4) * M) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public bf0 getUpgradeImageView() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        bf0[] bf0VarArr = this.d;
        if (i > 0) {
            return bf0VarArr[2];
        }
        return bf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        if (i > 0) {
            return stargiftattributemodelArr[2];
        }
        return stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.w0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1b.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        zvb zvbVar = this.I;
        zvbVar.setVisibility(0);
        fu[] fuVarArr = this.J;
        fuVarArr[0].setAlpha(1.0f);
        fuVarArr[0].e(2131231125, ag6.M0(2131750386, null), false);
        fuVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        fu fuVar = this.K;
        fuVar.setVisibility(i);
        fuVar.setOnClickListener(onClickListener2);
        fuVarArr[1].e(2131231108, ag6.M0(2131750378, null), false);
        fuVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) fuVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        fuVarArr[2].setVisibility(8);
        zvbVar.requestLayout();
    }

    public final void l() {
        ya6[] ya6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        ya6 ya6Var;
        int i;
        int i2;
        int i3;
        int i4;
        ya6[] ya6VarArr2 = this.r;
        if (ya6VarArr2 != null && (ya6VarArr = this.E) != null && (stargiftattributebackdropArr = this.c0) != null) {
            int v0 = lvb.v0(lvb.j5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                ya6 ya6Var2 = ya6VarArr2[i5];
                if (ya6Var2 != null && ya6VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = v0;
                    } else {
                        i = -1;
                    }
                    ya6Var2.setTextColor(i);
                    ya6 ya6Var3 = ya6VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                        if (stargiftattributebackdrop == null) {
                            i3 = v0;
                        } else {
                            i3 = stargiftattributebackdrop.text_color | (-16777216);
                        }
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
                        if (stargiftattributebackdrop2 == null) {
                            i4 = v0;
                        } else {
                            i4 = stargiftattributebackdrop2.text_color | (-16777216);
                        }
                        i2 = mo2.f(this.z0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = v0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    ya6Var3.setTextColor(i2);
                }
            }
            if (ya6VarArr.length > 2 && (ya6Var = ya6VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    v0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                ya6Var.setTextColor(v0);
            }
        }
    }

    public final void m() {
        boolean z = this.j0;
        fu[] fuVarArr = this.J;
        if (!z && !this.i0) {
            fuVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new no2(2131232250, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131750386, null));
            fuVarArr[0].e(2131231125, spannableStringBuilder, false);
            return;
        }
        fuVarArr[0].setAlpha(1.0f);
        fuVarArr[0].e(2131231125, ag6.M0(2131750386, null), false);
    }

    public final void n() {
        this.n0 = pl.O(33.33f) / pl.O(160.0f);
        FrameLayout frameLayout = this.b;
        ya6[] ya6VarArr = this.r;
        this.l0 = ((((Math.min(ya6VarArr[2].getPaint().measureText(ya6VarArr[2].getText().toString()), ya6VarArr[2].getWidth()) + ya6VarArr[2].getWidth()) / 2.0f) + (ya6VarArr[2].getX() + (-frameLayout.getLeft()))) + pl.M(24.0f)) - (pl.M(126.67f) / 2.0f);
        this.m0 = (pl.M(124.0f) + (-frameLayout.getTop())) - (pl.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm[] cmVarArr = this.x0;
        cmVarArr[0].a();
        cmVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm[] cmVarArr = this.x0;
        cmVarArr[0].b();
        cmVarArr[1].b();
        pl.r(this.p0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b0.b(2)) {
            n();
            d(this.b0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        m();
    }

    public void setPreviewAttributes(iya iyaVar) {
        f1b f1bVar = this.b0;
        if (f1bVar != null && f1bVar.b == 1 && isAttachedToWindow()) {
            pl.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            bf0[] bf0VarArr = this.d;
            u89 y = bf0VarArr[2 - i].getImageReceiver().y();
            u89 y2 = bf0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.P(false, y.p());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = iyaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, iyaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = iyaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            t6b.e1(bf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, 160);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new w1b(this, (byte) 0));
            this.o0.addListener(new x1b(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(j63.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.d0.b();
        bf0[] bf0VarArr = this.d;
        t6b.e1(bf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        t6b.e1(bf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        yma ymaVar = this.p0;
        pl.r(ymaVar);
        pl.f3(ymaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(wj wjVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = wjVar.l();
        xj xjVar = wjVar.a;
        this.O = !l;
        ya6[] ya6VarArr = this.E;
        TextView textView = this.P;
        if (!l) {
            xj xjVar2 = xj.b;
            if (xjVar == xjVar2) {
                z = true;
            } else {
                z = false;
            }
            if (xjVar == xjVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) t6b.H0(wjVar.q(), 1.0f, ','));
            if (xjVar == xjVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(t6b.t1(ag6.V(null, null, 2131749618, t6b.X0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(lvb.b0(pl.M(12.0f), mo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setListener(new x1b(this, (byte) 0)).start();
            ya6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(j63Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            j63 j63Var2 = j63.h;
            duration2.setInterpolator(j63Var2).setListener(new x1b(this, (byte) 2)).setListener(new x1b(this, (byte) 1)).start();
            ya6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(j63Var2).start();
        }
        boolean z3 = this.O;
        fu[] fuVarArr = this.J;
        if (z3) {
            fuVarArr[2].e(2131231123, ag6.M0(2131750385, null), true);
        } else {
            fuVarArr[2].e(2131231124, ag6.M0(2131750399, null), true);
        }
        fuVarArr[2].setOnClickListener(this.W);
    }

    public void setShowOptions(boolean z) {
        this.T = z;
        d(this.b0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.h0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        fu fuVar = this.J[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742693;
        } else {
            i = 2131231097;
            i2 = 2131742701;
        }
        fuVar.e(i, ag6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        fu fuVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fuVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = bjc.r((TLRPC.User) tLObject);
            str = ag6.M0(2131747500, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = ne2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = ag6.H(',', "Subscribers", i);
                } else {
                    lowerCase = ag6.M0(2131751347, null);
                }
            } else if (i > 1) {
                lowerCase = ag6.H(',', "Members", i);
            } else {
                lowerCase = ag6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        this.M.g(tLObject, pc0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
