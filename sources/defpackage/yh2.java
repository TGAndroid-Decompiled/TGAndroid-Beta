package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yh2 extends d01 {
    public static final int e2 = -2;
    public final pxb R1;
    public final qzc S1;
    public final k61 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final v61 W1;
    public final v61 X1;
    public o4f Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public yh2(Activity activity, pxb pxbVar, sk7 sk7Var, wie wieVar) {
        super(2, wieVar, (Context) activity, false);
        this.R1 = pxbVar;
        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(pxbVar.bot_id));
        this.S1 = b2;
        this.D1 = nm.M(36.0f);
        this.t1 = 0.15f;
        k61 k61Var = new k61(activity, this.a, new va2(this, (byte) 6), wieVar);
        this.T1 = k61Var;
        vrb vrbVar = pxbVar.recipients;
        this.Z1 = vrbVar.exclude_selected;
        k61Var.i(vrbVar);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        sd0 sd0Var = new sd0((wie) null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(40.0f));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout.addView(cg0Var, nqh.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        cke.X(textView, aje.A6, wieVar);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setText(n6f.r(b2));
        linearLayout.addView(textView, nqh.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(n6f.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.s6, wieVar);
        g59.p(textView2, 17, null, 2131745116);
        linearLayout.addView(textView2, nqh.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = n6f.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            cke.X(textView3, aje.Rc, wieVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, nqh.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = aje.U6;
        p0(aje.u0(i, this.K0));
        F(i);
        this.b2 = this.I0;
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, nm.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, aje.u0(i, this.K0)), aje.u0(i, this.K0), aje.u0(i, this.K0)}));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        this.W1 = v61Var;
        int u0 = aje.u0(aje.fk, this.K0);
        this.d2 = u0;
        v61Var.setColor(u0);
        v61Var.setText(ki6.M0(2131743654, null));
        v61Var.setOnClickListener(new b0(this, pxbVar, sk7Var, (byte) 23));
        frameLayout.addView(v61Var, nqh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        v61 v61Var2 = new v61(wieVar, activity, true);
        v61Var2.setRoundRadius(24);
        this.X1 = v61Var2;
        v61Var2.setText(ki6.M0(2131752728, null));
        v61Var2.setOnClickListener(new gd1(this, pxbVar, (byte) 21));
        frameLayout.addView(v61Var2, nqh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = nqh.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        o4f o4fVar = this.Y1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        k61 k61Var = this.T1;
        if (k61Var != null && k61Var.g()) {
            return false;
        }
        return this.f0;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new fa2(this, (byte) 4), this.K0);
        this.Y1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void H0(float f) {
        hua titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        k61 k61Var = this.T1;
        if (k61Var != null && k61Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.a2;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.a2 = Boolean.valueOf(z2);
        float f9 = 0.0f;
        v61 v61Var = this.X1;
        v61 v61Var2 = this.W1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            v61Var.setVisibility(i);
            v61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            v61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            v61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            v61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            v61Var2.setVisibility(i2);
            v61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            v61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            v61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            v61Var2.setScaleY(f10);
            return;
        }
        v61Var.setVisibility(0);
        ViewPropertyAnimator animate = v61Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(320L);
        h63 h63Var = h63.h;
        duration.setInterpolator(h63Var).withEndAction(new Runnable(this) {
            public final yh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                yh2 yh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            yh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            yh2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        v61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = v61Var2.animate();
        if (!z2) {
            f9 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f9);
        if (!z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
        if (!z2) {
            f10 = 1.0f;
        }
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(h63Var).withEndAction(new Runnable(this) {
            public final yh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                yh2 yh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            yh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            yh2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void m0() {
        int i;
        try {
            super.m0();
            int i2 = aje.U6;
            int u0 = aje.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = aje.u0(aje.fk, this.K0);
            v61 v61Var = this.W1;
            if (v61Var != null && u02 != this.d2) {
                this.d2 = u02;
                v61Var.setColor(u02);
            }
            int u03 = aje.u0(i2, this.K0);
            if (this.H0 < 0 && (i = this.I0) == this.b2 && u03 != i) {
                this.I0 = u03;
                this.b2 = u03;
                u0(u03);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        k61 k61Var = this.T1;
        if (k61Var != null) {
            k61Var.g();
        }
        return false;
    }
}
