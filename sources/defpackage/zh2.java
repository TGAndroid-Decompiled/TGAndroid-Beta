package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zh2 extends d01 {
    public static final int e2 = -2;
    public final xzb R1;
    public final k2d S1;
    public final l61 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final w61 W1;
    public final w61 X1;
    public f8f Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public zh2(Activity activity, xzb xzbVar, yl7 yl7Var, ule uleVar) {
        super(2, uleVar, (Context) activity, false);
        this.R1 = xzbVar;
        k2d b2 = mk7.w1(this.a).b2(Long.valueOf(xzbVar.bot_id));
        this.S1 = b2;
        this.D1 = nm.M(36.0f);
        this.t1 = 0.15f;
        l61 l61Var = new l61(activity, this.a, new wa2(this, (byte) 6), uleVar);
        this.T1 = l61Var;
        dub dubVar = xzbVar.recipients;
        this.Z1 = dubVar.exclude_selected;
        l61Var.i(dubVar);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        sd0 sd0Var = new sd0((ule) null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(40.0f));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout.addView(cg0Var, euh.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        ane.X(textView, yle.A6, uleVar);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setText(faf.r(b2));
        linearLayout.addView(textView, euh.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(faf.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.s6, uleVar);
        y69.p(textView2, 17, null, 2131745083);
        linearLayout.addView(textView2, euh.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = faf.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            ane.X(textView3, yle.Rc, uleVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, euh.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = yle.U6;
        p0(yle.u0(i, this.K0));
        F(i);
        this.b2 = this.I0;
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, nm.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i, this.K0)), yle.u0(i, this.K0), yle.u0(i, this.K0)}));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        this.W1 = w61Var;
        int u0 = yle.u0(yle.fk, this.K0);
        this.d2 = u0;
        w61Var.setColor(u0);
        w61Var.setText(fj6.M0(2131743620, null));
        w61Var.setOnClickListener(new b0(this, xzbVar, yl7Var, (byte) 23));
        frameLayout.addView(w61Var, euh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        w61 w61Var2 = new w61(uleVar, activity, true);
        w61Var2.setRoundRadius(24);
        this.X1 = w61Var2;
        w61Var2.setText(fj6.M0(2131752728, null));
        w61Var2.setOnClickListener(new hd1(this, xzbVar, (byte) 21));
        frameLayout.addView(w61Var2, euh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        f8f f8fVar = this.Y1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        l61 l61Var = this.T1;
        if (l61Var != null && l61Var.g()) {
            return false;
        }
        return this.f0;
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 4), this.K0);
        this.Y1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void H0(float f) {
        bwa titleTextView = this.n1.getTitleTextView();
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
        l61 l61Var = this.T1;
        if (l61Var != null && l61Var.g()) {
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
        w61 w61Var = this.X1;
        w61 w61Var2 = this.W1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            w61Var.setVisibility(i);
            w61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            w61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            w61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            w61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            w61Var2.setVisibility(i2);
            w61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            w61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            w61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            w61Var2.setScaleY(f10);
            return;
        }
        w61Var.setVisibility(0);
        ViewPropertyAnimator animate = w61Var.animate();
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
        i63 i63Var = i63.h;
        duration.setInterpolator(i63Var).withEndAction(new Runnable(this) {
            public final zh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                zh2 zh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            zh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            zh2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        w61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = w61Var2.animate();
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(i63Var).withEndAction(new Runnable(this) {
            public final zh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                zh2 zh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            zh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            zh2Var.W1.setVisibility(8);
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
            int i2 = yle.U6;
            int u0 = yle.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = yle.u0(yle.fk, this.K0);
            w61 w61Var = this.W1;
            if (w61Var != null && u02 != this.d2) {
                this.d2 = u02;
                w61Var.setColor(u02);
            }
            int u03 = yle.u0(i2, this.K0);
            if (this.H0 < 0 && (i = this.I0) == this.b2 && u03 != i) {
                this.I0 = u03;
                this.b2 = u03;
                u0(u03);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        l61 l61Var = this.T1;
        if (l61Var != null) {
            l61Var.g();
        }
        return false;
    }
}
