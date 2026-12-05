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
public final class y0c extends Dialog {
    public float E;
    public final g35 F;
    public final jm0 G;
    public e97 H;
    public boolean I;
    public w0c J;
    public wo8 K;
    public ld2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public za9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final hvb a;
    public boolean a0;
    public final v0c b;
    public boolean b0;
    public final v0c c;
    public boolean c0;
    public final v0c d;
    public uu1 d0;
    public final is1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final ea7 h;
    public nu5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public y0c(Activity activity, hvb hvbVar) {
        super(activity, 2131755352);
        this.n = nu5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = hvbVar;
        v0c v0cVar = new v0c(this, activity, (byte) 0);
        this.b = v0cVar;
        v0cVar.setOnClickListener(new dya(this, (byte) 19));
        g35 g35Var = new g35();
        this.F = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.G = jm0Var;
        jm0Var.h = new pqc(v0cVar);
        jm0Var.i = v0cVar;
        v0c v0cVar2 = new v0c(this, activity, (byte) 1);
        this.c = v0cVar2;
        v0cVar2.setClipToPadding(false);
        v0cVar.addView(v0cVar2, j0f.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 9, activity, this);
        this.e = is1Var;
        is1Var.setAdapter(new zn0((byte) 8, activity, this));
        v0cVar2.addView(is1Var, j0f.e(-1, -1, 119));
        v0c v0cVar3 = new v0c(this, activity, (byte) 2);
        this.d = v0cVar3;
        v0cVar2.addView(v0cVar3, j0f.e(-1, -1, 119));
        ea7 ea7Var = new ea7(activity, hvbVar);
        this.h = ea7Var;
        ea7Var.a(0, ag6.M0(2131743663, null));
        ea7Var.a(1, ag6.M0(2131743664, null));
        v0cVar2.addView(ea7Var, j0f.e(-1, 66, 80));
        ea7Var.setOnTabClick(new pw9(is1Var, (byte) 20));
        hm0 c = jm0Var.c(ea7Var, null, false);
        c.q(x1e.k(hvbVar));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        ea7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ea7Var.getColor());
        textView.setText(ag6.M0(2131743665, null));
        textView.setGravity(17);
        v0cVar2.addView(textView, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        vp8 vp8Var = new vp8(this, (byte) 25);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(v0cVar, vp8Var);
    }

    public final void a(boolean z, z98 z98Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.y;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final y0c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                y0c y0cVar = this.b;
                switch (b) {
                    case 0:
                        y0cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        y0cVar.b.invalidate();
                        y0cVar.c.invalidate();
                        y0cVar.e();
                        return;
                    default:
                        y0cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new dx(this, z, z98Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final y0c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                y0c y0cVar = this.b;
                switch (b) {
                    case 0:
                        y0cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        y0cVar.b.invalidate();
                        y0cVar.c.invalidate();
                        y0cVar.e();
                        return;
                    default:
                        y0cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new b8a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(j63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        ld2 ld2Var;
        za9 za9Var;
        if (z && (za9Var = this.Q) != null && za9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            is1 is1Var = this.e;
            is1Var.h();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (ld2Var = this.L) != null) {
                    ld2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                ld2 ld2Var2 = this.L;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                    ld2 ld2Var3 = this.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new z98((byte) 19, this, z2));
            this.b.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.X) {
            v0c v0cVar = this.b;
            if (v0cVar.getWidth() > 0) {
                ld2 ld2Var = this.L;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    nu5 nu5Var = this.n;
                    this.V = i2 - nu5Var.a;
                    float f = iArr[1] - nu5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = v0cVar.getHeight();
                            nu5 nu5Var2 = this.n;
                            if (height > ((height2 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) {
                                int height3 = v0cVar.getHeight();
                                nu5 nu5Var3 = this.n;
                                this.Y = ((((height3 - nu5Var3.b) - nu5Var3.d) - pl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = v0cVar.getHeight();
                        nu5 nu5Var4 = this.n;
                        int M = ((height4 - nu5Var4.b) - nu5Var4.d) - pl.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = v0cVar.getHeight();
                            nu5 nu5Var5 = this.n;
                            this.Z = ((((height5 - nu5Var5.b) - nu5Var5.d) - pl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = v0cVar.getHeight();
                            nu5 nu5Var6 = this.n;
                            if (height6 > (((height7 - nu5Var6.b) - nu5Var6.d) - pl.M(78.0f)) - textView.getHeight()) {
                                int height8 = v0cVar.getHeight();
                                nu5 nu5Var7 = this.n;
                                this.Z = (((((height8 - nu5Var7.b) - nu5Var7.d) - pl.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.W = 0.0f;
                    this.V = 0.0f;
                }
                this.X = true;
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
        is1 is1Var = this.e;
        float positionAnimated = is1Var.getPositionAnimated();
        int i2 = 0;
        float W1 = pl.W1(positionAnimated, 0, -is1Var.getWidth());
        float W12 = pl.W1(positionAnimated, is1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                v0c v0cVar = this.b;
                int height2 = v0cVar.getHeight();
                nu5 nu5Var = this.n;
                if (height > ((height2 - nu5Var.b) - nu5Var.d) - pl.M(66.0f)) {
                    int height3 = v0cVar.getHeight();
                    nu5 nu5Var2 = this.n;
                    this.Y = ((((height3 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        wo8 wo8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        wo8Var.setTranslationX(pl.T1(f6, 0.0f, f) + W12);
        wo8 wo8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        wo8Var2.setTranslationY(pl.T1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        v0c v0cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            wo8 wo8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((W12 + 0.0f) + wo8Var3.getLeft())) - pl.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = W12 + 0.0f;
                if (wo8Var3.b3()) {
                    i = pl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = v0cVar2.getMeasuredWidth() - (this.T.getX() - W12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - v0cVar2.getTop());
            this.T.setAlpha(this.y);
            float T1 = pl.T1(0.75f, 1.0f, this.y);
            this.T.setScaleX(T1);
            this.T.setScaleY(T1);
        }
        w0c w0cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        w0cVar.setTranslationX(pl.T1(f10, 0.0f, f3) + W1);
        w0c w0cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        w0cVar2.setTranslationY(pl.T1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W13 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            w0c w0cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((W1 + 0.0f) + w0cVar3.getLeft())) - pl.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = W1 + 0.0f;
                if (w0cVar3.b3()) {
                    i2 = pl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = v0cVar2.getMeasuredWidth() - (this.R.getX() - W12);
            this.R.setTranslationY(((this.J.getY() + ((int) W13)) - this.R.getTop()) - v0cVar2.getTop());
            this.R.setAlpha(this.y);
            float T12 = pl.T1(0.75f, 1.0f, this.y);
            this.R.setScaleX(T12);
            this.R.setScaleY(T12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = W12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + pl.M(22.0f)) - v0cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(W1);
        textView.setAlpha(this.y);
        ea7 ea7Var = this.h;
        ea7Var.setSelectedTab(positionAnimated);
        ea7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        v0c v0cVar = this.b;
        setContentView(v0cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        v0cVar.setSystemUiVisibility(1284);
        pl.l3(v0cVar, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        d1a.d(new o6b(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
