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
public final class zm8 extends Dialog {
    public float E;
    public float F;
    public final d25 G;
    public final wl0 H;
    public a87 I;
    public boolean J;
    public xm8 K;
    public ym8 L;
    public yc2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public y89 R;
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
    public final ysb b;
    public float b0;
    public final vm8 c;
    public boolean c0;
    public final vm8 d;
    public boolean d0;
    public final vm8 e;
    public boolean e0;
    public final vr1 f;
    public hu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final a97 n;
    public lt5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public zm8(Activity activity, ysb ysbVar) {
        super(activity, 2131755352);
        this.r = lt5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = ysbVar;
        vm8 vm8Var = new vm8(this, activity, (byte) 0);
        this.c = vm8Var;
        vm8Var.setOnClickListener(new xu7(this, (byte) 21));
        d25 d25Var = new d25();
        this.G = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.H = wl0Var;
        wl0Var.h = new aoc(vm8Var);
        wl0Var.i = vm8Var;
        vm8 vm8Var2 = new vm8(this, activity, (byte) 1);
        this.d = vm8Var2;
        vm8Var2.setClipToPadding(false);
        vm8Var.addView(vm8Var2, uxe.e(-1, -1, 119));
        vr1 vr1Var = new vr1((byte) 6, activity, this);
        this.f = vr1Var;
        vr1Var.setAdapter(new mn0((byte) 4, activity, this));
        vm8Var2.addView(vr1Var, uxe.e(-1, -1, 119));
        vm8 vm8Var3 = new vm8(this, activity, (byte) 2);
        this.e = vm8Var3;
        vm8Var2.addView(vm8Var3, uxe.e(-1, -1, 119));
        a97 a97Var = new a97(activity, ysbVar);
        this.n = a97Var;
        a97Var.a(0, ve6.M0(2131746887, null));
        a97Var.a(1, ve6.M0(2131746886, null));
        vm8Var2.addView(a97Var, uxe.e(-1, 66, 80));
        a97Var.setOnTabClick(new vl7(vr1Var, (byte) 16));
        ul0 c = wl0Var.c(a97Var, null, false);
        c.q(hzd.k(ysbVar));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        a97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(a97Var.getColor());
        textView.setText(ve6.M0(2131746888, null));
        textView.setGravity(17);
        vm8Var2.addView(textView, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        wm8 wm8Var = new wm8(this, (byte) 0);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(vm8Var, wm8Var);
    }

    public final void a(boolean z, qm8 qm8Var) {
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
            public final zm8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                zm8 zm8Var = this.b;
                switch (b) {
                    case 0:
                        zm8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        zm8Var.c.invalidate();
                        zm8Var.d.invalidate();
                        xm8 xm8Var = zm8Var.K;
                        if (xm8Var != null) {
                            xm8Var.invalidate();
                        }
                        zm8Var.e();
                        return;
                    default:
                        zm8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new pw(this, z, qm8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        q53 q53Var = q53.h;
        valueAnimator3.setInterpolator(q53Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final zm8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                zm8 zm8Var = this.b;
                switch (b) {
                    case 0:
                        zm8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        zm8Var.c.invalidate();
                        zm8Var.d.invalidate();
                        xm8 xm8Var = zm8Var.K;
                        if (xm8Var != null) {
                            xm8Var.invalidate();
                        }
                        zm8Var.e();
                        return;
                    default:
                        zm8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new fh4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(q53Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yc2 yc2Var;
        y89 y89Var;
        if (z && (y89Var = this.R) != null && y89Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            vr1 vr1Var = this.f;
            vr1Var.h();
            if (vr1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yc2Var = this.M) != null) {
                    yc2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                yc2 yc2Var2 = this.M;
                if (yc2Var2 != null) {
                    yc2Var2.setVisibility(0);
                    yc2 yc2Var3 = this.M;
                    yc2Var3.d6 = null;
                    yc2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new qm8(this, z2));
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
            vm8 vm8Var = this.c;
            if (vm8Var.getWidth() > 0) {
                yc2 yc2Var = this.M;
                if (yc2Var != null) {
                    int[] iArr = new int[2];
                    yc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    lt5 lt5Var = this.r;
                    this.X = i2 - lt5Var.a;
                    float f = iArr[1] - lt5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = vm8Var.getHeight();
                            lt5 lt5Var2 = this.r;
                            if (height > ((height2 - lt5Var2.b) - lt5Var2.d) - gl.M(66.0f)) {
                                int height3 = vm8Var.getHeight();
                                lt5 lt5Var3 = this.r;
                                this.a0 = ((((height3 - lt5Var3.b) - lt5Var3.d) - gl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int Y1 = this.K.Y1(this.Q);
                        this.K.X1(Y1);
                        float W1 = this.K.W1(Y1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) W1;
                        int height4 = vm8Var.getHeight();
                        lt5 lt5Var4 = this.r;
                        int M = ((height4 - lt5Var4.b) - lt5Var4.d) - gl.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = vm8Var.getHeight();
                            lt5 lt5Var5 = this.r;
                            this.b0 = ((((height5 - lt5Var5.b) - lt5Var5.d) - gl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = vm8Var.getHeight();
                            lt5 lt5Var6 = this.r;
                            if (height6 > (((height7 - lt5Var6.b) - lt5Var6.d) - gl.M(78.0f)) - textView.getHeight()) {
                                int height8 = vm8Var.getHeight();
                                lt5 lt5Var7 = this.r;
                                this.b0 = (((((height8 - lt5Var7.b) - lt5Var7.d) - gl.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        vr1 vr1Var = this.f;
        float positionAnimated = vr1Var.getPositionAnimated();
        int i2 = 0;
        float V1 = gl.V1(positionAnimated, 0, -vr1Var.getWidth());
        float V12 = gl.V1(positionAnimated, vr1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                vm8 vm8Var = this.c;
                int height2 = vm8Var.getHeight();
                lt5 lt5Var = this.r;
                if (height > ((height2 - lt5Var.b) - lt5Var.d) - gl.M(66.0f)) {
                    int height3 = vm8Var.getHeight();
                    lt5 lt5Var2 = this.r;
                    this.a0 = ((((height3 - lt5Var2.b) - lt5Var2.d) - gl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        ym8 ym8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        ym8Var.setTranslationX(gl.S1(f6, 0.0f, f) + V12);
        ym8 ym8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        ym8Var2.setTranslationY(gl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        vm8 vm8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            ym8 ym8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((V12 + 0.0f) + ym8Var3.getLeft())) - gl.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (ym8Var3.b3()) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = vm8Var2.getMeasuredWidth() - (this.U.getX() - V12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - vm8Var2.getTop());
            this.U.setAlpha(this.E);
            float S1 = gl.S1(0.75f, 1.0f, this.E);
            this.U.setScaleX(S1);
            this.U.setScaleY(S1);
        }
        xm8 xm8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        xm8Var.setTranslationX(gl.S1(f10, 0.0f, f3) + V1);
        xm8 xm8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        xm8Var2.setTranslationY(gl.S1(f11, f12, f4));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            xm8 xm8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((V1 + 0.0f) + xm8Var3.getLeft())) - gl.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (xm8Var3.b3()) {
                    i2 = gl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = vm8Var2.getMeasuredWidth() - (this.S.getX() - V12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - vm8Var2.getTop());
            this.S.setAlpha(this.E);
            float S12 = gl.S1(0.75f, 1.0f, this.E);
            this.S.setScaleX(S12);
            this.S.setScaleY(S12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = V12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + gl.M(22.0f)) - vm8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(V1);
        textView.setAlpha(this.E);
        a97 a97Var = this.n;
        a97Var.setSelectedTab(positionAnimated);
        a97Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        vm8 vm8Var = this.c;
        setContentView(vm8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        vm8Var.setSystemUiVisibility(1284);
        gl.k3(vm8Var, !ctb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        fz9.d(new fw4(this, (byte) 28));
        this.P = true;
        a(true, null);
    }
}
