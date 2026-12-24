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
public final class ws8 extends Dialog {
    public float E;
    public float F;
    public final t55 G;
    public final sm0 H;
    public fc7 I;
    public boolean J;
    public us8 K;
    public vs8 L;
    public yd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public hf9 R;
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
    public final k0c b;
    public float b0;
    public final ts8 c;
    public boolean c0;
    public final ts8 d;
    public boolean d0;
    public final ts8 e;
    public boolean e0;
    public final ks1 f;
    public su1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final fd7 n;
    public hx5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ws8(Activity activity, k0c k0cVar) {
        super(activity, 2131755352);
        this.r = hx5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = k0cVar;
        ts8 ts8Var = new ts8(this, activity, (byte) 0);
        this.c = ts8Var;
        ts8Var.setOnClickListener(new v17(this, (byte) 26));
        t55 t55Var = new t55();
        this.G = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.H = sm0Var;
        sm0Var.h = new rwc(ts8Var);
        sm0Var.i = ts8Var;
        ts8 ts8Var2 = new ts8(this, activity, (byte) 1);
        this.d = ts8Var2;
        ts8Var2.setClipToPadding(false);
        ts8Var.addView(ts8Var2, o6f.e(-1, -1, 119));
        ks1 ks1Var = new ks1((byte) 6, activity, this);
        this.f = ks1Var;
        ks1Var.setAdapter(new io0((byte) 4, activity, this));
        ts8Var2.addView(ks1Var, o6f.e(-1, -1, 119));
        ts8 ts8Var3 = new ts8(this, activity, (byte) 2);
        this.e = ts8Var3;
        ts8Var2.addView(ts8Var3, o6f.e(-1, -1, 119));
        fd7 fd7Var = new fd7(activity, k0cVar);
        this.n = fd7Var;
        fd7Var.a(0, wi6.M0(2131746760, null));
        fd7Var.a(1, wi6.M0(2131746759, null));
        ts8Var2.addView(fd7Var, o6f.e(-1, 66, 80));
        fd7Var.setOnTabClick(new qc7(ks1Var, (byte) 17));
        qm0 c = sm0Var.c(fd7Var, null, false);
        c.q(v7e.k(k0cVar));
        c.S.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        fd7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(fd7Var.getColor());
        textView.setText(wi6.M0(2131746761, null));
        textView.setGravity(17);
        ts8Var2.addView(textView, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        en4 en4Var = new en4(this, (byte) 22);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(ts8Var, en4Var);
    }

    public final void a(boolean z, os8 os8Var) {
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
            public final ws8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ws8 ws8Var = this.b;
                switch (b) {
                    case 0:
                        ws8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ws8Var.c.invalidate();
                        ws8Var.d.invalidate();
                        us8 us8Var = ws8Var.K;
                        if (us8Var != null) {
                            us8Var.invalidate();
                        }
                        ws8Var.e();
                        return;
                    default:
                        ws8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new nx(this, z, os8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        a73 a73Var = a73.h;
        valueAnimator3.setInterpolator(a73Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ws8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ws8 ws8Var = this.b;
                switch (b) {
                    case 0:
                        ws8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ws8Var.c.invalidate();
                        ws8Var.d.invalidate();
                        us8 us8Var = ws8Var.K;
                        if (us8Var != null) {
                            us8Var.invalidate();
                        }
                        ws8Var.e();
                        return;
                    default:
                        ws8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new xk4((byte) 22, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(a73Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        hf9 hf9Var;
        if (z && (hf9Var = this.R) != null && hf9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            ks1 ks1Var = this.f;
            ks1Var.k();
            if (ks1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yd2Var = this.M) != null) {
                    yd2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                yd2 yd2Var2 = this.M;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                    yd2 yd2Var3 = this.M;
                    yd2Var3.g6 = null;
                    yd2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new os8(this, z2));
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
            ts8 ts8Var = this.c;
            if (ts8Var.getWidth() > 0) {
                yd2 yd2Var = this.M;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    hx5 hx5Var = this.r;
                    this.X = i2 - hx5Var.a;
                    float f = iArr[1] - hx5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = ts8Var.getHeight();
                            hx5 hx5Var2 = this.r;
                            if (height > ((height2 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) {
                                int height3 = ts8Var.getHeight();
                                hx5 hx5Var3 = this.r;
                                this.a0 = ((((height3 - hx5Var3.b) - hx5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int b2 = this.K.b2(this.Q);
                        this.K.a2(b2);
                        float Z1 = this.K.Z1(b2);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) Z1;
                        int height4 = ts8Var.getHeight();
                        hx5 hx5Var4 = this.r;
                        int M = ((height4 - hx5Var4.b) - hx5Var4.d) - bm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = ts8Var.getHeight();
                            hx5 hx5Var5 = this.r;
                            this.b0 = ((((height5 - hx5Var5.b) - hx5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = ts8Var.getHeight();
                            hx5 hx5Var6 = this.r;
                            if (height6 > (((height7 - hx5Var6.b) - hx5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = ts8Var.getHeight();
                                hx5 hx5Var7 = this.r;
                                this.b0 = (((((height8 - hx5Var7.b) - hx5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        ks1 ks1Var = this.f;
        float positionAnimated = ks1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = bm.Y1(positionAnimated, 0, -ks1Var.getWidth());
        float Y12 = bm.Y1(positionAnimated, ks1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ts8 ts8Var = this.c;
                int height2 = ts8Var.getHeight();
                hx5 hx5Var = this.r;
                if (height > ((height2 - hx5Var.b) - hx5Var.d) - bm.M(66.0f)) {
                    int height3 = ts8Var.getHeight();
                    hx5 hx5Var2 = this.r;
                    this.a0 = ((((height3 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        vs8 vs8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        vs8Var.setTranslationX(bm.V1(f6, 0.0f, f) + Y12);
        vs8 vs8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        vs8Var2.setTranslationY(bm.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        ts8 ts8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            vs8 vs8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((Y12 + 0.0f) + vs8Var3.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (vs8Var3.m3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = ts8Var2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - ts8Var2.getTop());
            this.U.setAlpha(this.E);
            float V1 = bm.V1(0.75f, 1.0f, this.E);
            this.U.setScaleX(V1);
            this.U.setScaleY(V1);
        }
        us8 us8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        us8Var.setTranslationX(bm.V1(f10, 0.0f, f3) + Y1);
        us8 us8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        us8Var2.setTranslationY(bm.V1(f11, f12, f4));
        if (this.S != null) {
            int b2 = this.K.b2(this.Q);
            this.K.a2(b2);
            float Z1 = this.K.Z1(b2);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            us8 us8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((Y1 + 0.0f) + us8Var3.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (us8Var3.m3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = ts8Var2.getMeasuredWidth() - (this.S.getX() - Y12);
            this.S.setTranslationY(((this.K.getY() + ((int) Z1)) - this.S.getTop()) - ts8Var2.getTop());
            this.S.setAlpha(this.E);
            float V12 = bm.V1(0.75f, 1.0f, this.E);
            this.S.setScaleX(V12);
            this.S.setScaleY(V12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = Y12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - ts8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.E);
        fd7 fd7Var = this.n;
        fd7Var.setSelectedTab(positionAnimated);
        fd7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ts8 ts8Var = this.c;
        setContentView(ts8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        ts8Var.setSystemUiVisibility(1284);
        bm.n3(ts8Var, !p0c.I.o());
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        super.show();
        g5a.d(new ny4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
