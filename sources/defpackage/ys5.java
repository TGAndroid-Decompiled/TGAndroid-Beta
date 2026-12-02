package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ys5 extends ky0 implements as7 {
    public final TextView[] h1;
    public final TextView i1;
    public final l86 j1;
    public final bw1 k1;
    public final o79 l1;
    public final xs5 m1;
    public boolean n1;
    public final l79 o1;
    public final TextView[] p1;
    public final String q1;

    public ys5(Context context, String str, bw1 bw1Var, stb stbVar) {
        super(1, stbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        rc5 rc5Var = new rc5(this, (byte) 16);
        this.u0 = false;
        this.t0 = false;
        this.k1 = bw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        op8.v(textView, 1, 20.0f);
        int i = xtb.j5;
        vub.X(textView, i, stbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        l79 l79Var = new l79(2131624063, ol.M(120.0f), ol.M(120.0f), false, null);
        this.o1 = l79Var;
        l79Var.E(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, tye.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, rc5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        op8.v(textView2, 1, 24.0f);
        vub.X(textView2, i, stbVar);
        frameLayout.addView(textView2, tye.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        l86 l86Var = new l86(getContext());
        this.j1 = l86Var;
        int i2 = xtb.Fi;
        l86Var.setProgressColor(xtb.v0(i2, this.H0));
        l86Var.setBackColor(xtb.v0(xtb.G5, this.H0));
        frameLayout.addView(l86Var, tye.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = ol.M(4.0f);
        int v0 = xtb.v0(i2, stbVar);
        int i3 = xtb.Hi;
        int v02 = xtb.v0(i3, stbVar);
        eg0 i0 = xtb.i0(M, M, M, M, v0, v02, v02);
        rub M2 = vub.M(i2);
        rub M3 = vub.M(i3);
        view.setBackground(i0);
        vub.j(view, i0, M2, M3, stbVar);
        frameLayout2.addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, tye.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = ol.M(20.0f);
        int i4 = xtb.Ji;
        ShapeDrawable K = xtb.K(M4, xtb.v0(i4, stbVar));
        rub M5 = vub.M(i4);
        imageView2.setBackground(K);
        vub.j(imageView2, K, M5, null, stbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView2, i2, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, tye.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        jg4.w(textView3, i4, stbVar, 1, 14.0f);
        linearLayout.addView(textView3, tye.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(pf6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new ne5(this, (byte) 9));
        view.setPivotY(ol.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, tye.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(ol.o());
            vub.X(this.h1[i5], xtb.j5, stbVar);
            frameLayout.addView(this.h1[i5], tye.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            vub.X(this.p1[i5], xtb.r5, stbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], tye.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(pf6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(ol.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(ol.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(pf6.M0(2131748992, null));
            uca A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(pf6.a0("ImportCount", null, 2131749009, ol.j0(A.i, false, false), ol.j0(A.h, false, false)));
            this.p1[1].setText(pf6.M0(2131749007, null));
            this.h1[1].setText(pf6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, es7.v1);
            return;
        }
        textView.setText(pf6.M0(2131748982, null));
        yca ycaVar = (yca) dda.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(ycaVar.j)));
        this.j1.a(false, ycaVar.j / 100.0f);
        this.h1[0].setText(pf6.a0("ImportCount", null, 2131749009, ol.j0(ycaVar.i, false, false), ol.j0(ycaVar.h, false, false)));
        this.p1[1].setText(pf6.M0(2131748987, null));
        this.h1[1].setText(pf6.M0(2131748986, null));
        es7.f(this.a).b(this, es7.w1);
    }

    @Override
    public final void E() {
        super.E();
        bw1 bw1Var = this.k1;
        if (bw1Var != null) {
            bw1Var.getNotificationCenter().n(this, es7.v1);
        } else {
            es7.f(this.a).n(this, es7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.v1;
        l86 l86Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        o79 o79Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            bw1 bw1Var = this.k1;
            uca A = bw1Var.getSendMessagesHelper().A(bw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - o79Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                o79Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(pf6.a0("ImportCount", null, 2131749009, ol.j0(A.i, false, false), ol.j0(A.h, false, false)));
            l86Var.a(true, A.l / 100.0f);
        } else if (i == es7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            yca ycaVar = (yca) dda.B(this.a).G.get(this.q1);
            if (ycaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - o79Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= ycaVar.n) {
                o79Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(ycaVar.j)));
            textViewArr[0].setText(pf6.a0("ImportCount", null, 2131749009, ol.j0(ycaVar.i, false, false), ol.j0(ycaVar.h, false, false)));
            l86Var.a(true, ycaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            l86 l86Var = this.j1;
            if (l86Var != null) {
                l86Var.setProgressColor(xtb.v0(xtb.Fi, this.H0));
                l86Var.setBackColor(xtb.v0(xtb.G5, this.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        xs5 xs5Var = this.m1;
        xs5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(j63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -ol.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -ol.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -ol.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(xs5Var.d, property2, ol.M(8.0f), 0.0f));
        xs5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        xs5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        xs5Var.c.d();
        animatorSet.start();
    }
}
