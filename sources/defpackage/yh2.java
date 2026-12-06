package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class yh2 extends rz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final y51 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final g61 T1;
    public final g61 U1;
    public hhc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public yh2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, ej7 ej7Var, nvb nvbVar) {
        super(2, nvbVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = ul.M(36.0f);
        this.q1 = 0.15f;
        y51 y51Var = new y51(activity, this.a, new ge2(this, (byte) 4), nvbVar);
        this.Q1 = y51Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        y51Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        uc0 uc0Var = new uc0((nvb) null);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(40.0f));
        uc0Var.q(X1);
        gf0Var.g(X1, uc0Var);
        linearLayout.addView(gf0Var, n0f.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        qwb.X(textView, svb.G6, nvbVar);
        textView.setGravity(17);
        textView.setTypeface(ul.o());
        textView.setText(ijc.r(X1));
        linearLayout.addView(textView, n0f.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(ijc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.y6, nvbVar);
        to9.q(textView2, 17, null, 2131745233);
        linearLayout.addView(textView2, n0f.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = ijc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            qwb.X(textView3, svb.Xc, nvbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, n0f.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = svb.a7;
        o0(svb.w0(i, this.H0));
        H(i);
        this.Y1 = this.F0;
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, ul.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, svb.w0(i, this.H0)), svb.w0(i, this.H0), svb.w0(i, this.H0)}));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        this.T1 = g61Var;
        int w0 = svb.w0(svb.lk, this.H0);
        this.a2 = w0;
        g61Var.setColor(w0);
        g61Var.setText(fg6.M0(2131743800, null));
        g61Var.setOnClickListener(new c0(this, tL_connectedBot, ej7Var, (byte) 23));
        frameLayout.addView(g61Var, n0f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        g61 g61Var2 = new g61(nvbVar, activity, true);
        g61Var2.setRoundRadius(24);
        this.U1 = g61Var2;
        g61Var2.setText(fg6.M0(2131752759, null));
        g61Var2.setOnClickListener(new xc1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(g61Var2, n0f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = n0f.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        hhc hhcVar = this.V1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        y51 y51Var = this.Q1;
        if (y51Var != null) {
            y51Var.g();
        }
        return false;
    }

    @Override
    public final boolean B() {
        y51 y51Var = this.Q1;
        if (y51Var != null && y51Var.g()) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 4), this.H0);
        this.V1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void G0(float f) {
        tta titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void T0(boolean z) {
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
        y51 y51Var = this.Q1;
        if (y51Var != null && y51Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.X1;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.X1 = Boolean.valueOf(z2);
        float f9 = 0.0f;
        g61 g61Var = this.U1;
        g61 g61Var2 = this.T1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            g61Var.setVisibility(i);
            g61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            g61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            g61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            g61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            g61Var2.setVisibility(i2);
            g61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            g61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            g61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            g61Var2.setScaleY(f10);
            return;
        }
        g61Var.setVisibility(0);
        ViewPropertyAnimator animate = g61Var.animate();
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
        n63 n63Var = n63.h;
        duration.setInterpolator(n63Var).withEndAction(new Runnable(this) {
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
                            yh2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            yh2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        g61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = g61Var2.animate();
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(n63Var).withEndAction(new Runnable(this) {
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
                            yh2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            yh2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = svb.a7;
            int w0 = svb.w0(i2, this.H0);
            if (w0 != this.Z1) {
                this.Z1 = w0;
                o0(w0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, w0), w0, w0}));
                }
            }
            int w02 = svb.w0(svb.lk, this.H0);
            g61 g61Var = this.T1;
            if (g61Var != null && w02 != this.a2) {
                this.a2 = w02;
                g61Var.setColor(w02);
            }
            int w03 = svb.w0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && w03 != i) {
                this.F0 = w03;
                this.Y1 = w03;
                t0(w03);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
