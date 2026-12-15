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
public final class w3c extends Dialog {
    public float E;
    public final k55 F;
    public final tm0 G;
    public db7 H;
    public boolean I;
    public u3c J;
    public fr8 K;
    public yd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public md9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final cyb a;
    public boolean a0;
    public final t3c b;
    public boolean b0;
    public final t3c c;
    public boolean c0;
    public final t3c d;
    public zu1 d0;
    public final rs1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final dc7 h;
    public xw5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public w3c(Activity activity, cyb cybVar) {
        super(activity, 2131755352);
        this.n = xw5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = cybVar;
        t3c t3cVar = new t3c(this, activity, (byte) 0);
        this.b = t3cVar;
        t3cVar.setOnClickListener(new pra(this, (byte) 22));
        k55 k55Var = new k55();
        this.F = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.G = tm0Var;
        tm0Var.h = new ktc(t3cVar);
        tm0Var.i = t3cVar;
        t3c t3cVar2 = new t3c(this, activity, (byte) 1);
        this.c = t3cVar2;
        t3cVar2.setClipToPadding(false);
        t3cVar.addView(t3cVar2, l3f.e(-1, -1, 119));
        rs1 rs1Var = new rs1((byte) 9, activity, this);
        this.e = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 8, activity, this));
        t3cVar2.addView(rs1Var, l3f.e(-1, -1, 119));
        t3c t3cVar3 = new t3c(this, activity, (byte) 2);
        this.d = t3cVar3;
        t3cVar2.addView(t3cVar3, l3f.e(-1, -1, 119));
        dc7 dc7Var = new dc7(activity, cybVar);
        this.h = dc7Var;
        dc7Var.a(0, ki6.M0(2131743625, null));
        dc7Var.a(1, ki6.M0(2131743626, null));
        t3cVar2.addView(dc7Var, l3f.e(-1, 66, 80));
        dc7Var.setOnTabClick(new kp9(rs1Var, (byte) 23));
        rm0 c = tm0Var.c(dc7Var, null, false);
        c.q(u4e.k(cybVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        dc7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(dc7Var.getColor());
        textView.setText(ki6.M0(2131743627, null));
        textView.setGravity(17);
        t3cVar2.addView(textView, l3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        c09 c09Var = new c09(this, (byte) 20);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(t3cVar, c09Var);
    }

    public final void a(boolean z, kc8 kc8Var) {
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
            public final w3c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                w3c w3cVar = this.b;
                switch (b) {
                    case 0:
                        w3cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        w3cVar.b.invalidate();
                        w3cVar.c.invalidate();
                        w3cVar.e();
                        return;
                    default:
                        w3cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new nx(this, z, kc8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final w3c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                w3c w3cVar = this.b;
                switch (b) {
                    case 0:
                        w3cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        w3cVar.b.invalidate();
                        w3cVar.c.invalidate();
                        w3cVar.e();
                        return;
                    default:
                        w3cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new kaa((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(f73Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        md9 md9Var;
        if (z && (md9Var = this.Q) != null && md9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            rs1 rs1Var = this.e;
            rs1Var.j();
            if (rs1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yd2Var = this.L) != null) {
                    yd2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                yd2 yd2Var2 = this.L;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                    yd2 yd2Var3 = this.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new kc8((byte) 19, this, z2));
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
            t3c t3cVar = this.b;
            if (t3cVar.getWidth() > 0) {
                yd2 yd2Var = this.L;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    xw5 xw5Var = this.n;
                    this.V = i2 - xw5Var.a;
                    float f = iArr[1] - xw5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = t3cVar.getHeight();
                            xw5 xw5Var2 = this.n;
                            if (height > ((height2 - xw5Var2.b) - xw5Var2.d) - bm.M(66.0f)) {
                                int height3 = t3cVar.getHeight();
                                xw5 xw5Var3 = this.n;
                                this.Y = ((((height3 - xw5Var3.b) - xw5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.W1(e2);
                        float V1 = this.J.V1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) V1;
                        int height4 = t3cVar.getHeight();
                        xw5 xw5Var4 = this.n;
                        int M = ((height4 - xw5Var4.b) - xw5Var4.d) - bm.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = t3cVar.getHeight();
                            xw5 xw5Var5 = this.n;
                            this.Z = ((((height5 - xw5Var5.b) - xw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = t3cVar.getHeight();
                            xw5 xw5Var6 = this.n;
                            if (height6 > (((height7 - xw5Var6.b) - xw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = t3cVar.getHeight();
                                xw5 xw5Var7 = this.n;
                                this.Z = (((((height8 - xw5Var7.b) - xw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        rs1 rs1Var = this.e;
        float positionAnimated = rs1Var.getPositionAnimated();
        int i2 = 0;
        float X1 = bm.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = bm.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                t3c t3cVar = this.b;
                int height2 = t3cVar.getHeight();
                xw5 xw5Var = this.n;
                if (height > ((height2 - xw5Var.b) - xw5Var.d) - bm.M(66.0f)) {
                    int height3 = t3cVar.getHeight();
                    xw5 xw5Var2 = this.n;
                    this.Y = ((((height3 - xw5Var2.b) - xw5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        fr8 fr8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        fr8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        fr8 fr8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        fr8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        t3c t3cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            fr8 fr8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + fr8Var3.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (fr8Var3.d3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = t3cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - t3cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = bm.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        u3c u3cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        u3cVar.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        u3c u3cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        u3cVar2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.W1(e2);
            float V1 = this.J.V1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            u3c u3cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + u3cVar3.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (u3cVar3.d3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = t3cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) V1)) - this.R.getTop()) - t3cVar2.getTop());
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - t3cVar2.getTop()));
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
        dc7 dc7Var = this.h;
        dc7Var.setSelectedTab(positionAnimated);
        dc7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        t3c t3cVar = this.b;
        setContentView(t3cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        t3cVar.setSystemUiVisibility(1284);
        bm.m3(t3cVar, !gyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        m3a.d(new i9b(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
