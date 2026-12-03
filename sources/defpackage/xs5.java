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
public final class xs5 extends ky0 implements zr7 {
    public final TextView[] h1;
    public final TextView i1;
    public final k86 j1;
    public final bw1 k1;
    public final n79 l1;
    public final ws5 m1;
    public boolean n1;
    public final k79 o1;
    public final TextView[] p1;
    public final String q1;

    public xs5(Context context, String str, bw1 bw1Var, rtb rtbVar) {
        super(1, rtbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        qc5 qc5Var = new qc5(this, (byte) 16);
        this.u0 = false;
        this.t0 = false;
        this.k1 = bw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        np8.v(textView, 1, 20.0f);
        int i = wtb.j5;
        uub.X(textView, i, rtbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        k79 k79Var = new k79(2131624063, ol.M(120.0f), ol.M(120.0f), false, null);
        this.o1 = k79Var;
        k79Var.F(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, sye.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, qc5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        np8.v(textView2, 1, 24.0f);
        uub.X(textView2, i, rtbVar);
        frameLayout.addView(textView2, sye.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        k86 k86Var = new k86(getContext());
        this.j1 = k86Var;
        int i2 = wtb.Fi;
        k86Var.setProgressColor(wtb.v0(i2, this.H0));
        k86Var.setBackColor(wtb.v0(wtb.G5, this.H0));
        frameLayout.addView(k86Var, sye.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = ol.M(4.0f);
        int v0 = wtb.v0(i2, rtbVar);
        int i3 = wtb.Hi;
        int v02 = wtb.v0(i3, rtbVar);
        eg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
        qub M2 = uub.M(i2);
        qub M3 = uub.M(i3);
        view.setBackground(i0);
        uub.j(view, i0, M2, M3, rtbVar);
        frameLayout2.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, sye.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = ol.M(20.0f);
        int i4 = wtb.Ji;
        ShapeDrawable K = wtb.K(M4, wtb.v0(i4, rtbVar));
        qub M5 = uub.M(i4);
        imageView2.setBackground(K);
        uub.j(imageView2, K, M5, null, rtbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView2, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, sye.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        ig4.w(textView3, i4, rtbVar, 1, 14.0f);
        linearLayout.addView(textView3, sye.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(of6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new me5(this, (byte) 9));
        view.setPivotY(ol.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, sye.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(ol.o());
            uub.X(this.h1[i5], wtb.j5, rtbVar);
            frameLayout.addView(this.h1[i5], sye.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            uub.X(this.p1[i5], wtb.r5, rtbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], sye.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(of6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(ol.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(ol.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(of6.M0(2131748992, null));
            tca A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(of6.a0("ImportCount", null, 2131749009, ol.j0(A.i, false, false), ol.j0(A.h, false, false)));
            this.p1[1].setText(of6.M0(2131749007, null));
            this.h1[1].setText(of6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, ds7.v1);
            return;
        }
        textView.setText(of6.M0(2131748982, null));
        xca xcaVar = (xca) cda.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(xcaVar.j)));
        this.j1.a(false, xcaVar.j / 100.0f);
        this.h1[0].setText(of6.a0("ImportCount", null, 2131749009, ol.j0(xcaVar.i, false, false), ol.j0(xcaVar.h, false, false)));
        this.p1[1].setText(of6.M0(2131748987, null));
        this.h1[1].setText(of6.M0(2131748986, null));
        ds7.f(this.a).b(this, ds7.w1);
    }

    @Override
    public final void E() {
        super.E();
        bw1 bw1Var = this.k1;
        if (bw1Var != null) {
            bw1Var.getNotificationCenter().n(this, ds7.v1);
        } else {
            ds7.f(this.a).n(this, ds7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.v1;
        k86 k86Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        n79 n79Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            bw1 bw1Var = this.k1;
            tca A = bw1Var.getSendMessagesHelper().A(bw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - n79Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                n79Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(of6.a0("ImportCount", null, 2131749009, ol.j0(A.i, false, false), ol.j0(A.h, false, false)));
            k86Var.a(true, A.l / 100.0f);
        } else if (i == ds7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            xca xcaVar = (xca) cda.B(this.a).G.get(this.q1);
            if (xcaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - n79Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= xcaVar.n) {
                n79Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(xcaVar.j)));
            textViewArr[0].setText(of6.a0("ImportCount", null, 2131749009, ol.j0(xcaVar.i, false, false), ol.j0(xcaVar.h, false, false)));
            k86Var.a(true, xcaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            k86 k86Var = this.j1;
            if (k86Var != null) {
                k86Var.setProgressColor(wtb.v0(wtb.Fi, this.H0));
                k86Var.setBackColor(wtb.v0(wtb.G5, this.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        ws5 ws5Var = this.m1;
        ws5Var.setVisibility(0);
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
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -ol.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(ws5Var.d, property2, ol.M(8.0f), 0.0f));
        ws5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ws5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ws5Var.c.d();
        animatorSet.start();
    }
}
