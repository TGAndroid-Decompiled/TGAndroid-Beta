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
public final class z1c extends Dialog {
    public float E;
    public final r45 F;
    public final sm0 G;
    public pa7 H;
    public boolean I;
    public x1c J;
    public jq8 K;
    public vd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public nc9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final iwb a;
    public boolean a0;
    public final w1c b;
    public boolean b0;
    public final w1c c;
    public boolean c0;
    public final w1c d;
    public dv1 d0;
    public final ts1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final pb7 h;
    public yv5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public z1c(Activity activity, iwb iwbVar) {
        super(activity, 2131755352);
        this.n = yv5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = iwbVar;
        w1c w1cVar = new w1c(this, activity, (byte) 0);
        this.b = w1cVar;
        w1cVar.setOnClickListener(new lra(this, (byte) 22));
        r45 r45Var = new r45();
        this.F = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.G = sm0Var;
        sm0Var.h = new prc(w1cVar);
        sm0Var.i = w1cVar;
        w1c w1cVar2 = new w1c(this, activity, (byte) 1);
        this.c = w1cVar2;
        w1cVar2.setClipToPadding(false);
        w1cVar.addView(w1cVar2, k1f.e(-1, -1, 119));
        ts1 ts1Var = new ts1((byte) 9, activity, this);
        this.e = ts1Var;
        ts1Var.setAdapter(new jo0((byte) 8, activity, this));
        w1cVar2.addView(ts1Var, k1f.e(-1, -1, 119));
        w1c w1cVar3 = new w1c(this, activity, (byte) 2);
        this.d = w1cVar3;
        w1cVar2.addView(w1cVar3, k1f.e(-1, -1, 119));
        pb7 pb7Var = new pb7(activity, iwbVar);
        this.h = pb7Var;
        pb7Var.a(0, kh6.M0(2131743655, null));
        pb7Var.a(1, kh6.M0(2131743656, null));
        w1cVar2.addView(pb7Var, k1f.e(-1, 66, 80));
        pb7Var.setOnTabClick(new xx9(ts1Var, (byte) 21));
        qm0 c = sm0Var.c(pb7Var, null, false);
        c.q(v2e.k(iwbVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        pb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(pb7Var.getColor());
        textView.setText(kh6.M0(2131743657, null));
        textView.setGravity(17);
        w1cVar2.addView(textView, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        sm9 sm9Var = new sm9(this, (byte) 17);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(w1cVar, sm9Var);
    }

    public final void a(boolean z, lb8 lb8Var) {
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
            public final z1c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                z1c z1cVar = this.b;
                switch (b) {
                    case 0:
                        z1cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        z1cVar.b.invalidate();
                        z1cVar.c.invalidate();
                        z1cVar.e();
                        return;
                    default:
                        z1cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new nx(this, z, lb8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        t63 t63Var = t63.h;
        valueAnimator3.setInterpolator(t63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final z1c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                z1c z1cVar = this.b;
                switch (b) {
                    case 0:
                        z1cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        z1cVar.b.invalidate();
                        z1cVar.c.invalidate();
                        z1cVar.e();
                        return;
                    default:
                        z1cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new h9a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(t63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        vd2 vd2Var;
        nc9 nc9Var;
        if (z && (nc9Var = this.Q) != null && nc9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            ts1 ts1Var = this.e;
            ts1Var.h();
            if (ts1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (vd2Var = this.L) != null) {
                    vd2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                vd2 vd2Var2 = this.L;
                if (vd2Var2 != null) {
                    vd2Var2.setVisibility(0);
                    vd2 vd2Var3 = this.L;
                    vd2Var3.e6 = -1;
                    vd2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new lb8((byte) 19, this, z2));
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
            w1c w1cVar = this.b;
            if (w1cVar.getWidth() > 0) {
                vd2 vd2Var = this.L;
                if (vd2Var != null) {
                    int[] iArr = new int[2];
                    vd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    yv5 yv5Var = this.n;
                    this.V = i2 - yv5Var.a;
                    float f = iArr[1] - yv5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = w1cVar.getHeight();
                            yv5 yv5Var2 = this.n;
                            if (height > ((height2 - yv5Var2.b) - yv5Var2.d) - bm.M(66.0f)) {
                                int height3 = w1cVar.getHeight();
                                yv5 yv5Var3 = this.n;
                                this.Y = ((((height3 - yv5Var3.b) - yv5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int d2 = this.J.d2(this.P);
                        this.J.W1(d2);
                        float V1 = this.J.V1(d2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) V1;
                        int height4 = w1cVar.getHeight();
                        yv5 yv5Var4 = this.n;
                        int M = ((height4 - yv5Var4.b) - yv5Var4.d) - bm.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = w1cVar.getHeight();
                            yv5 yv5Var5 = this.n;
                            this.Z = ((((height5 - yv5Var5.b) - yv5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = w1cVar.getHeight();
                            yv5 yv5Var6 = this.n;
                            if (height6 > (((height7 - yv5Var6.b) - yv5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = w1cVar.getHeight();
                                yv5 yv5Var7 = this.n;
                                this.Z = (((((height8 - yv5Var7.b) - yv5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        ts1 ts1Var = this.e;
        float positionAnimated = ts1Var.getPositionAnimated();
        int i2 = 0;
        float X1 = bm.X1(positionAnimated, 0, -ts1Var.getWidth());
        float X12 = bm.X1(positionAnimated, ts1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                w1c w1cVar = this.b;
                int height2 = w1cVar.getHeight();
                yv5 yv5Var = this.n;
                if (height > ((height2 - yv5Var.b) - yv5Var.d) - bm.M(66.0f)) {
                    int height3 = w1cVar.getHeight();
                    yv5 yv5Var2 = this.n;
                    this.Y = ((((height3 - yv5Var2.b) - yv5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        jq8 jq8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        jq8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        jq8 jq8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        jq8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        w1c w1cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            jq8 jq8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + jq8Var3.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (jq8Var3.Z2()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = w1cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - w1cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = bm.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        x1c x1cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        x1cVar.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        x1c x1cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        x1cVar2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.R != null) {
            int d2 = this.J.d2(this.P);
            this.J.W1(d2);
            float V1 = this.J.V1(d2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            x1c x1cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + x1cVar3.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (x1cVar3.Z2()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = w1cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) V1)) - this.R.getTop()) - w1cVar2.getTop());
            this.R.setAlpha(this.y);
            float U12 = bm.U1(0.75f, 1.0f, this.y);
            this.R.setScaleX(U12);
            this.R.setScaleY(U12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = X12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - w1cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(X1);
        textView.setAlpha(this.y);
        pb7 pb7Var = this.h;
        pb7Var.setSelectedTab(positionAnimated);
        pb7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        w1c w1cVar = this.b;
        setContentView(w1cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        w1cVar.setSystemUiVisibility(1284);
        bm.m3(w1cVar, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        j2a.d(new u7b(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
