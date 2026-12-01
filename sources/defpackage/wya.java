package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class wya extends FrameLayout {
    public final mya[] E;
    public final fm F;
    public final nya G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final w69 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public g05[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public kj5 U;
    public final int[] V;
    public final int[] W;
    public final atb a;
    public int a0;
    public final vya b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final rt[] d;
    public String d0;
    public final rt e;
    public ArrayList e0;
    public final sya f;
    public qhc f0;
    public ohc g0;
    public final qya h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public w69 m0;
    public final uya[] n;
    public SpannableStringBuilder n0;
    public final sua r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final mya[] y;

    public wya(Context context, atb atbVar) {
        super(context);
        rt[] rtVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{etb.p1(0.08f, -1), etb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = atbVar;
        vya vyaVar = new vya();
        this.b = vyaVar;
        Drawable e = m00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        vyaVar.g = e;
        setBackground(vyaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, vxe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232522);
        imageView.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
        frameLayout.addView(imageView, vxe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new lya(this, (byte) 0));
        g4f.a(imageView);
        ImageView k = nf4.k(context, 2131232104);
        k.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
        frameLayout.addView(k, vxe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new lya(this, (byte) 1));
        g4f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131749696, null));
        addView(textView, vxe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, vxe.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, vxe.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, vxe.e(-1, -1, 119));
        sua suaVar = new sua(context);
        this.r = suaVar;
        suaVar.setGravity(17);
        suaVar.setTextSize(1, 13.0f);
        suaVar.setTextColor(-1);
        frameLayout2.addView(suaVar, vxe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        q53 q53Var = q53.h;
        layoutTransition.setInterpolator(2, q53Var);
        layoutTransition.setInterpolator(3, q53Var);
        layoutTransition.setInterpolator(0, q53Var);
        layoutTransition.setInterpolator(1, q53Var);
        layoutTransition.setInterpolator(4, q53Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, q53Var);
        layoutTransition2.setInterpolator(3, q53Var);
        layoutTransition2.setInterpolator(0, q53Var);
        layoutTransition2.setInterpolator(1, q53Var);
        layoutTransition2.setInterpolator(4, q53Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new mya[4];
        this.E = new mya[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            mya[] myaVarArr = this.y;
            mya myaVar = new mya(context);
            myaVarArr[i3] = myaVar;
            linearLayout3.addView(myaVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new lya(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            mya[] myaVarArr2 = this.E;
            mya myaVar2 = new mya(context);
            myaVarArr2[i4] = myaVar2;
            linearLayout4.addView(myaVar2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new lya(this, (byte) 3));
        }
        this.n = new uya[4];
        this.d = new rt[6];
        int i5 = 0;
        while (true) {
            rtVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            rt rtVar = new rt(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
            rtVar.addView(frameLayout5, vxe.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            ne0 ne0Var = new ne0(context);
            ne0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            ne0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(ne0Var, vxe.e(i, i, 17));
            if (z) {
                ne0Var.setTranslationX(gl.M(-4.0f));
                rya ryaVar = new rya(context);
                rtVar.c = ryaVar;
                ryaVar.e = gl.M(37.0f);
                ryaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(ryaVar, vxe.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                rtVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, vxe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            rtVarArr[i5] = rtVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = rtVarArr[5];
        sya syaVar = new sya(context);
        this.f = syaVar;
        syaVar.setVisibility(8);
        syaVar.setAlpha(0.0f);
        addView(syaVar, vxe.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        qya qyaVar = new qya(context, this.d);
        this.h = qyaVar;
        addView(qyaVar, vxe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(ue6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        fmVar.setAlpha(f);
        fmVar.setBackground(new kza(gl.M(14.0f), etb.p1(0.08f, -1)));
        g4f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, vxe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new f29(this, atbVar, (byte) 21));
        this.R.addView(this.w, vxe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, vxe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        nya nyaVar = new nya();
        this.G = nyaVar;
        linearLayout5.setBackground(nyaVar);
        nyaVar.a(etb.p1(0.08f, -1), etb.p1(0.08f, -1));
        g4f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, vxe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new lya(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(etb.p1(0.75f, -1));
        hnVar2.setText(ue6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, vxe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(etb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(ue6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, vxe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, vxe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(ue6.M0(2131749712, null));
        linearLayout6.addView(textView2, vxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, vxe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(etb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = zo8.l(this.S, textView3, vxe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new kza(gl.M(14.0f), etb.p1(0.08f, -1)));
        TextView l2 = zo8.l(this.S, l, vxe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(etb.p1(0.5f, -1));
        nm9.p(l2, 17, null, 2131749713);
        TextView l3 = zo8.l(this.S, l2, vxe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ue6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = zo8.l(this.T, l3, vxe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, vxe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, vxe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        uya[] uyaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            uyaVarArr = this.n;
            if (i2 >= uyaVarArr.length) {
                break;
            }
            uya uyaVar = uyaVarArr[i2];
            if (uyaVar != null) {
                gl.C2(uyaVar);
            }
            i2++;
        }
        qya qyaVar = this.h;
        View[] viewArr = qyaVar.a;
        pya pyaVar = qyaVar.I;
        if (pyaVar != null) {
            pyaVar.e = true;
            pyaVar.l = false;
            pyaVar.a.I = null;
            qyaVar.I = null;
        }
        ValueAnimator valueAnimator = qyaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            qyaVar.H = null;
        }
        qyaVar.G = -1;
        qyaVar.F = 0.0f;
        qyaVar.w.clear();
        qyaVar.x.clear();
        qyaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            qyaVar.E[i3] = 0.0f;
        }
        qyaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            qyaVar.addView(viewArr[i4], vxe.e(108, 108, 17));
        }
        Matrix.setIdentityM(qyaVar.c, 0);
        qyaVar.e = 0.0f;
        qyaVar.d = 0.0f;
        qyaVar.f = true;
        uya uyaVar2 = new uya(getContext());
        uyaVarArr[0] = uyaVar2;
        addView(uyaVar2, vxe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        uya uyaVar3 = new uya(getContext());
        uyaVarArr[1] = uyaVar3;
        addView(uyaVar3, vxe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        uya uyaVar4 = new uya(getContext());
        uyaVarArr[2] = uyaVar4;
        addView(uyaVar4, vxe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        uya uyaVar5 = new uya(getContext());
        uyaVarArr[3] = uyaVar5;
        addView(uyaVar5, vxe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < uyaVarArr.length; i5++) {
            g4f.a(uyaVarArr[i5]);
            uyaVarArr[i5].setClickable(true);
            uyaVarArr[i5].setOnClickListener(new lya(this, (byte) 5));
        }
        d(false);
        this.i0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        if (this.s) {
            f = 0.0f;
        } else if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        this.F.setAlpha(f);
        sya syaVar = this.f;
        syaVar.setVisibility(8);
        syaVar.setAlpha(0.0f);
        String M0 = ue6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        cy4.c(i).j(j, new gn1(this, j, j, (byte) 2));
    }

    public final void b(mya myaVar) {
        if (myaVar.d != null) {
            c(myaVar, gl.T2(ue6.G(Math.round(myaVar.f * 100.0f), "GiftCraftBackdropChance", myaVar.d.name)));
        } else if (myaVar.e != null) {
            c(myaVar, gl.T2(ue6.G(Math.round(myaVar.f * 100.0f), "GiftCraftSymbolChance", myaVar.e.name)));
        }
    }

    public final void c(mya myaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        kj5 kj5Var = this.U;
        View view = null;
        if (kj5Var != null) {
            kj5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (myaVar.getParent() instanceof View) {
                view = (View) myaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = myaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = myaVar.getY() + f2;
            kj5 kj5Var2 = new kj5(getContext(), 3);
            this.U = kj5Var2;
            kj5Var2.q(true);
            this.U.u(spannableStringBuilder);
            kj5 kj5Var3 = this.U;
            kj5Var3.h = kj5.a(kj5Var3.getText(), this.U.getTextPaint());
            kj5 kj5Var4 = this.U;
            kj5Var4.L = Layout.Alignment.ALIGN_CENTER;
            kj5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
            addView(this.U, vxe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - gl.M(100.0f));
            this.U.p(0.0f, ((myaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wya.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i >= uyaVarArr.length) {
                return null;
            }
            uya uyaVar = uyaVarArr[i];
            if (uyaVar != null) {
                TL_stars.StarGift starGift2 = uyaVar.h;
                if (starGift2 != null) {
                    starGift = starGift2;
                } else {
                    starGift = null;
                }
                if (starGift != null) {
                    if (starGift2 == null) {
                        return null;
                    }
                    return starGift2;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i < uyaVarArr.length) {
                uya uyaVar = uyaVarArr[i];
                if (uyaVar != null) {
                    TL_stars.StarGift starGift = uyaVar.h;
                    if (starGift == null) {
                        starGift = null;
                    }
                    if (starGift != null) {
                        i2++;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public int getGiftsSuccessChance() {
        TL_stars.StarGift starGift;
        int i = 0;
        int i2 = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i < uyaVarArr.length) {
                uya uyaVar = uyaVarArr[i];
                if (uyaVar != null) {
                    TL_stars.StarGift starGift2 = uyaVar.h;
                    if (starGift2 != null) {
                        starGift = starGift2;
                    } else {
                        starGift = null;
                    }
                    if (starGift != null) {
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        i2 += starGift2.craft_chance_permille;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setOnAddGift(ohc ohcVar) {
        this.g0 = ohcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(qhc qhcVar) {
        this.f0 = qhcVar;
    }
}
