package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class xo8 extends Dialog {
    public float E;
    public float F;
    public final g35 G;
    public final jm0 H;
    public e97 I;
    public boolean J;
    public vo8 K;
    public wo8 L;
    public ld2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public za9 R;
    public ViewGroup S;
    public float T;
    public ViewGroup U;
    public float V;
    public boolean W;
    public float X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final hvb b;
    public float b0;
    public final uo8 c;
    public boolean c0;
    public final uo8 d;
    public boolean d0;
    public final uo8 e;
    public boolean e0;
    public final is1 f;
    public uu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final ea7 n;
    public nu5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public xo8(Activity activity, hvb hvbVar) {
        super(activity, 2131755352);
        this.r = nu5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = hvbVar;
        uo8 uo8Var = new uo8(this, activity, (byte) 0);
        this.c = uo8Var;
        uo8Var.setOnClickListener(new is7(this, (byte) 22));
        g35 g35Var = new g35();
        this.G = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.H = jm0Var;
        jm0Var.h = new pqc(uo8Var);
        jm0Var.i = uo8Var;
        uo8 uo8Var2 = new uo8(this, activity, (byte) 1);
        this.d = uo8Var2;
        uo8Var2.setClipToPadding(false);
        uo8Var.addView(uo8Var2, j0f.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 6, activity, this);
        this.f = is1Var;
        is1Var.setAdapter(new zn0((byte) 4, activity, this));
        uo8Var2.addView(is1Var, j0f.e(-1, -1, 119));
        uo8 uo8Var3 = new uo8(this, activity, (byte) 2);
        this.e = uo8Var3;
        uo8Var2.addView(uo8Var3, j0f.e(-1, -1, 119));
        ea7 ea7Var = new ea7(activity, hvbVar);
        this.n = ea7Var;
        ea7Var.a(0, ag6.M0(2131746842, null));
        ea7Var.a(1, ag6.M0(2131746841, null));
        uo8Var2.addView(ea7Var, j0f.e(-1, 66, 80));
        ea7Var.setOnTabClick(new wm7(is1Var, (byte) 15));
        hm0 c = jm0Var.c(ea7Var, null, false);
        c.q(x1e.k(hvbVar));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        ea7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ea7Var.getColor());
        textView.setText(ag6.M0(2131746843, null));
        textView.setGravity(17);
        uo8Var2.addView(textView, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        or3 or3Var = new or3(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(uo8Var, or3Var);
    }

    public final void a(boolean z, oo8 oo8Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.E;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        xo8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        xo8Var.c.invalidate();
                        xo8Var.d.invalidate();
                        vo8 vo8Var = xo8Var.K;
                        if (vo8Var != null) {
                            vo8Var.invalidate();
                        }
                        xo8Var.e();
                        return;
                    default:
                        xo8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new dx(this, z, oo8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        xo8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        xo8Var.c.invalidate();
                        xo8Var.d.invalidate();
                        vo8 vo8Var = xo8Var.K;
                        if (vo8Var != null) {
                            vo8Var.invalidate();
                        }
                        xo8Var.e();
                        return;
                    default:
                        xo8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new ki4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(j63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        ld2 ld2Var;
        za9 za9Var;
        if (z && (za9Var = this.R) != null && za9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            is1 is1Var = this.f;
            is1Var.h();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (ld2Var = this.M) != null) {
                    ld2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                ld2 ld2Var2 = this.M;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                    ld2 ld2Var3 = this.M;
                    ld2Var3.g6 = null;
                    ld2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new oo8(this, z2));
            this.c.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.Z) {
            uo8 uo8Var = this.c;
            if (uo8Var.getWidth() > 0) {
                ld2 ld2Var = this.M;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    nu5 nu5Var = this.r;
                    this.X = i2 - nu5Var.a;
                    float f = iArr[1] - nu5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = uo8Var.getHeight();
                            nu5 nu5Var2 = this.r;
                            if (height > ((height2 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) {
                                int height3 = uo8Var.getHeight();
                                nu5 nu5Var3 = this.r;
                                this.a0 = ((((height3 - nu5Var3.b) - nu5Var3.d) - pl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int Y1 = this.K.Y1(this.Q);
                        this.K.X1(Y1);
                        float W1 = this.K.W1(Y1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) W1;
                        int height4 = uo8Var.getHeight();
                        nu5 nu5Var4 = this.r;
                        int M = ((height4 - nu5Var4.b) - nu5Var4.d) - pl.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = uo8Var.getHeight();
                            nu5 nu5Var5 = this.r;
                            this.b0 = ((((height5 - nu5Var5.b) - nu5Var5.d) - pl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = uo8Var.getHeight();
                            nu5 nu5Var6 = this.r;
                            if (height6 > (((height7 - nu5Var6.b) - nu5Var6.d) - pl.M(78.0f)) - textView.getHeight()) {
                                int height8 = uo8Var.getHeight();
                                nu5 nu5Var7 = this.r;
                                this.b0 = (((((height8 - nu5Var7.b) - nu5Var7.d) - pl.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.Y = 0.0f;
                    this.X = 0.0f;
                }
                this.Z = true;
            }
        }
    }

    @Override
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        is1 is1Var = this.f;
        float positionAnimated = is1Var.getPositionAnimated();
        int i2 = 0;
        float W1 = pl.W1(positionAnimated, 0, -is1Var.getWidth());
        float W12 = pl.W1(positionAnimated, is1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                uo8 uo8Var = this.c;
                int height2 = uo8Var.getHeight();
                nu5 nu5Var = this.r;
                if (height > ((height2 - nu5Var.b) - nu5Var.d) - pl.M(66.0f)) {
                    int height3 = uo8Var.getHeight();
                    nu5 nu5Var2 = this.r;
                    this.a0 = ((((height3 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        wo8 wo8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        wo8Var.setTranslationX(pl.T1(f6, 0.0f, f) + W12);
        wo8 wo8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        wo8Var2.setTranslationY(pl.T1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        uo8 uo8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            wo8 wo8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((W12 + 0.0f) + wo8Var3.getLeft())) - pl.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = W12 + 0.0f;
                if (wo8Var3.b3()) {
                    i = pl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = uo8Var2.getMeasuredWidth() - (this.U.getX() - W12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - uo8Var2.getTop());
            this.U.setAlpha(this.E);
            float T1 = pl.T1(0.75f, 1.0f, this.E);
            this.U.setScaleX(T1);
            this.U.setScaleY(T1);
        }
        vo8 vo8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        vo8Var.setTranslationX(pl.T1(f10, 0.0f, f3) + W1);
        vo8 vo8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        vo8Var2.setTranslationY(pl.T1(f11, f12, f4));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W13 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            vo8 vo8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((W1 + 0.0f) + vo8Var3.getLeft())) - pl.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = W1 + 0.0f;
                if (vo8Var3.b3()) {
                    i2 = pl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = uo8Var2.getMeasuredWidth() - (this.S.getX() - W12);
            this.S.setTranslationY(((this.K.getY() + ((int) W13)) - this.S.getTop()) - uo8Var2.getTop());
            this.S.setAlpha(this.E);
            float T12 = pl.T1(0.75f, 1.0f, this.E);
            this.S.setScaleX(T12);
            this.S.setScaleY(T12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = W12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + pl.M(22.0f)) - uo8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(W1);
        textView.setAlpha(this.E);
        ea7 ea7Var = this.n;
        ea7Var.setSelectedTab(positionAnimated);
        ea7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uo8 uo8Var = this.c;
        setContentView(uo8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        uo8Var.setSystemUiVisibility(1284);
        pl.l3(uo8Var, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        d1a.d(new ix4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
