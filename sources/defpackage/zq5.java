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
public final class zq5 extends my0 implements kp7 {
    public final TextView[] l1;
    public final TextView m1;
    public final l66 n1;
    public final zv1 o1;
    public final t49 p1;
    public final yq5 q1;
    public boolean r1;
    public final q49 s1;
    public final TextView[] t1;
    public final String u1;

    public zq5(Context context, String str, zv1 zv1Var, wqb wqbVar) {
        super(1, wqbVar, context, false);
        this.l1 = new TextView[2];
        this.t1 = new TextView[2];
        na5 na5Var = new na5(this, (byte) 17);
        this.w0 = false;
        this.v0 = false;
        this.o1 = zv1Var;
        this.u1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        TextView textView = new TextView(context);
        um8.v(textView, 1, 20.0f);
        int i = brb.j5;
        asb.X(textView, i, wqbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        q49 q49Var = new q49(2131624063, hm.L(120.0f), hm.L(120.0f), false, null);
        this.s1 = q49Var;
        q49Var.E(true);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, dve.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, na5Var);
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        um8.v(textView2, 1, 24.0f);
        asb.X(textView2, i, wqbVar);
        frameLayout.addView(textView2, dve.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        l66 l66Var = new l66(getContext());
        this.n1 = l66Var;
        int i2 = brb.Fi;
        l66Var.setProgressColor(brb.v0(i2, this.J0));
        l66Var.setBackColor(brb.v0(brb.G5, this.J0));
        frameLayout.addView(l66Var, dve.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int L = hm.L(4.0f);
        int v0 = brb.v0(i2, wqbVar);
        int i3 = brb.Hi;
        int v02 = brb.v0(i3, wqbVar);
        hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
        wrb M = asb.M(i2);
        wrb M2 = asb.M(i3);
        view.setBackground(i0);
        asb.j(view, i0, M, M2, wqbVar);
        frameLayout2.addView(view, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, dve.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int L2 = hm.L(20.0f);
        int i4 = brb.Ji;
        ShapeDrawable K = brb.K(L2, brb.v0(i4, wqbVar));
        wrb M3 = asb.M(i4);
        imageView2.setBackground(K);
        asb.j(imageView2, K, M3, null, wqbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView2, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, dve.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        te4.w(textView3, i4, wqbVar, 1, 14.0f);
        linearLayout.addView(textView3, dve.t(-2, -2, 16, 10, 0, 0, 0));
        this.q1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(nd6.M0(2131748984, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new fc5(this, (byte) 10));
        view.setPivotY(hm.L(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, dve.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.l1[i5] = new TextView(context);
            this.l1[i5].setTextSize(1, 16.0f);
            this.l1[i5].setTypeface(hm.o());
            asb.X(this.l1[i5], brb.j5, wqbVar);
            frameLayout.addView(this.l1[i5], dve.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.t1[i5] = new TextView(context);
            this.t1[i5].setTextSize(1, 14.0f);
            asb.X(this.t1[i5], brb.r5, wqbVar);
            this.t1[i5].setGravity(1);
            frameLayout.addView(this.t1[i5], dve.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.t1;
            if (i5 == 0) {
                textViewArr[i5].setText(nd6.M0(2131748969, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.t1[i5].setTranslationY(hm.L(10.0f));
                this.l1[i5].setAlpha(0.0f);
                this.l1[i5].setTranslationY(hm.L(10.0f));
            }
        }
        if (this.o1 != null) {
            textView.setText(nd6.M0(2131748968, null));
            aaa A = this.o1.getSendMessagesHelper().A(this.o1.a());
            this.m1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.n1.a(false, A.l / 100.0f);
            this.l1[0].setText(nd6.a0("ImportCount", null, 2131748985, hm.i0(A.i, false, false), hm.i0(A.h, false, false)));
            this.t1[1].setText(nd6.M0(2131748983, null));
            this.l1[1].setText(nd6.M0(2131748982, null));
            this.o1.getNotificationCenter().b(this, op7.v1);
            return;
        }
        textView.setText(nd6.M0(2131748958, null));
        eaa eaaVar = (eaa) jaa.B(this.a).G.get(str);
        this.m1.setText(String.format("%d%%", Integer.valueOf(eaaVar.j)));
        this.n1.a(false, eaaVar.j / 100.0f);
        this.l1[0].setText(nd6.a0("ImportCount", null, 2131748985, hm.i0(eaaVar.i, false, false), hm.i0(eaaVar.h, false, false)));
        this.t1[1].setText(nd6.M0(2131748963, null));
        this.l1[1].setText(nd6.M0(2131748962, null));
        op7.f(this.a).b(this, op7.w1);
    }

    public final void E0() {
        this.r1 = true;
        this.p1.setAutoRepeat(false);
        yq5 yq5Var = this.q1;
        yq5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(r53.g);
        Property property = View.ALPHA;
        TextView textView = this.m1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -hm.L(10.0f));
        TextView[] textViewArr = this.t1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -hm.L(10.0f));
        TextView[] textViewArr2 = this.l1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -hm.L(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.n1, property, 0.0f), ObjectAnimator.ofFloat(yq5Var.d, property2, hm.L(8.0f), 0.0f));
        yq5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        yq5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        yq5Var.c.d();
        animatorSet.start();
    }

    @Override
    public final void H() {
        super.H();
        zv1 zv1Var = this.o1;
        if (zv1Var != null) {
            zv1Var.getNotificationCenter().n(this, op7.v1);
        } else {
            op7.f(this.a).n(this, op7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.v1;
        l66 l66Var = this.n1;
        TextView[] textViewArr = this.l1;
        TextView textView = this.m1;
        t49 t49Var = this.p1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            zv1 zv1Var = this.o1;
            aaa A = zv1Var.getSendMessagesHelper().A(zv1Var.a());
            if (A == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - t49Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                t49Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(nd6.a0("ImportCount", null, 2131748985, hm.i0(A.i, false, false), hm.i0(A.h, false, false)));
            l66Var.a(true, A.l / 100.0f);
        } else if (i == op7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            eaa eaaVar = (eaa) jaa.B(this.a).G.get(this.u1);
            if (eaaVar == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - t49Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= eaaVar.n) {
                t49Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(eaaVar.j)));
            textViewArr[0].setText(nd6.a0("ImportCount", null, 2131748985, hm.i0(eaaVar.i, false, false), hm.i0(eaaVar.h, false, false)));
            l66Var.a(true, eaaVar.j / 100.0f);
        }
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            l66 l66Var = this.n1;
            if (l66Var != null) {
                l66Var.setProgressColor(brb.v0(brb.Fi, this.J0));
                l66Var.setBackColor(brb.v0(brb.G5, this.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
