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
public final class vya extends FrameLayout {
    public final lya[] E;
    public final fm F;
    public final mya G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final u69 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public h05[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public lj5 U;
    public final int[] V;
    public final int[] W;
    public final ysb a;
    public int a0;
    public final uya b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final rt[] d;
    public String d0;
    public final rt e;
    public ArrayList e0;
    public final rya f;
    public nhc f0;
    public lhc g0;
    public final pya h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public u69 m0;
    public final tya[] n;
    public SpannableStringBuilder n0;
    public final rua r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final lya[] y;

    public vya(Context context, ysb ysbVar) {
        super(context);
        rt[] rtVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{ctb.p1(0.08f, -1), ctb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = ysbVar;
        uya uyaVar = new uya();
        this.b = uyaVar;
        Drawable e = m00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        uyaVar.g = e;
        setBackground(uyaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, uxe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232521);
        imageView.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new kya(this, (byte) 0));
        f4f.a(imageView);
        ImageView k = of4.k(context, 2131232104);
        k.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
        frameLayout.addView(k, uxe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new kya(this, (byte) 1));
        f4f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131749696, null));
        addView(textView, uxe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, uxe.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, uxe.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, uxe.e(-1, -1, 119));
        rua ruaVar = new rua(context);
        this.r = ruaVar;
        ruaVar.setGravity(17);
        ruaVar.setTextSize(1, 13.0f);
        ruaVar.setTextColor(-1);
        frameLayout2.addView(ruaVar, uxe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new lya[4];
        this.E = new lya[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            lya[] lyaVarArr = this.y;
            lya lyaVar = new lya(context);
            lyaVarArr[i3] = lyaVar;
            linearLayout3.addView(lyaVar, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new kya(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            lya[] lyaVarArr2 = this.E;
            lya lyaVar2 = new lya(context);
            lyaVarArr2[i4] = lyaVar2;
            linearLayout4.addView(lyaVar2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new kya(this, (byte) 3));
        }
        this.n = new tya[4];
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
            frameLayout5.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
            rtVar.addView(frameLayout5, uxe.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(ne0Var, uxe.e(i, i, 17));
            if (z) {
                ne0Var.setTranslationX(gl.M(-4.0f));
                qya qyaVar = new qya(context);
                rtVar.c = qyaVar;
                qyaVar.e = gl.M(37.0f);
                qyaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(qyaVar, uxe.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                rtVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, uxe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            rtVarArr[i5] = rtVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = rtVarArr[5];
        rya ryaVar = new rya(context);
        this.f = ryaVar;
        ryaVar.setVisibility(8);
        ryaVar.setAlpha(0.0f);
        addView(ryaVar, uxe.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        pya pyaVar = new pya(context, this.d);
        this.h = pyaVar;
        addView(pyaVar, uxe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(ve6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        fmVar.setAlpha(f);
        fmVar.setBackground(new jza(gl.M(14.0f), ctb.p1(0.08f, -1)));
        f4f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, uxe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new e29(this, ysbVar, (byte) 21));
        this.R.addView(this.w, uxe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, uxe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        mya myaVar = new mya();
        this.G = myaVar;
        linearLayout5.setBackground(myaVar);
        myaVar.a(ctb.p1(0.08f, -1), ctb.p1(0.08f, -1));
        f4f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, uxe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new kya(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(ctb.p1(0.75f, -1));
        hnVar2.setText(ve6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, uxe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(ctb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(ve6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, uxe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, uxe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(ve6.M0(2131749712, null));
        linearLayout6.addView(textView2, uxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, uxe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ctb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = yo8.l(this.S, textView3, uxe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new jza(gl.M(14.0f), ctb.p1(0.08f, -1)));
        TextView l2 = yo8.l(this.S, l, uxe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(ctb.p1(0.5f, -1));
        mm9.p(l2, 17, null, 2131749713);
        TextView l3 = yo8.l(this.S, l2, uxe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ve6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = yo8.l(this.T, l3, uxe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, uxe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, uxe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        tya[] tyaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            tyaVarArr = this.n;
            if (i2 >= tyaVarArr.length) {
                break;
            }
            tya tyaVar = tyaVarArr[i2];
            if (tyaVar != null) {
                gl.C2(tyaVar);
            }
            i2++;
        }
        pya pyaVar = this.h;
        View[] viewArr = pyaVar.a;
        oya oyaVar = pyaVar.I;
        if (oyaVar != null) {
            oyaVar.e = true;
            oyaVar.l = false;
            oyaVar.a.I = null;
            pyaVar.I = null;
        }
        ValueAnimator valueAnimator = pyaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            pyaVar.H = null;
        }
        pyaVar.G = -1;
        pyaVar.F = 0.0f;
        pyaVar.w.clear();
        pyaVar.x.clear();
        pyaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            pyaVar.E[i3] = 0.0f;
        }
        pyaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            pyaVar.addView(viewArr[i4], uxe.e(108, 108, 17));
        }
        Matrix.setIdentityM(pyaVar.c, 0);
        pyaVar.e = 0.0f;
        pyaVar.d = 0.0f;
        pyaVar.f = true;
        tya tyaVar2 = new tya(getContext());
        tyaVarArr[0] = tyaVar2;
        addView(tyaVar2, uxe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        tya tyaVar3 = new tya(getContext());
        tyaVarArr[1] = tyaVar3;
        addView(tyaVar3, uxe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        tya tyaVar4 = new tya(getContext());
        tyaVarArr[2] = tyaVar4;
        addView(tyaVar4, uxe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        tya tyaVar5 = new tya(getContext());
        tyaVarArr[3] = tyaVar5;
        addView(tyaVar5, uxe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < tyaVarArr.length; i5++) {
            f4f.a(tyaVarArr[i5]);
            tyaVarArr[i5].setClickable(true);
            tyaVarArr[i5].setOnClickListener(new kya(this, (byte) 5));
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
        rya ryaVar = this.f;
        ryaVar.setVisibility(8);
        ryaVar.setAlpha(0.0f);
        String M0 = ve6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        dy4.c(i).j(j, new gn1(this, j, j, (byte) 2));
    }

    public final void b(lya lyaVar) {
        if (lyaVar.d != null) {
            c(lyaVar, gl.T2(ve6.G(Math.round(lyaVar.f * 100.0f), "GiftCraftBackdropChance", lyaVar.d.name)));
        } else if (lyaVar.e != null) {
            c(lyaVar, gl.T2(ve6.G(Math.round(lyaVar.f * 100.0f), "GiftCraftSymbolChance", lyaVar.e.name)));
        }
    }

    public final void c(lya lyaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        lj5 lj5Var = this.U;
        View view = null;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (lyaVar.getParent() instanceof View) {
                view = (View) lyaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = lyaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = lyaVar.getY() + f2;
            lj5 lj5Var2 = new lj5(getContext(), 3);
            this.U = lj5Var2;
            lj5Var2.q(true);
            this.U.u(spannableStringBuilder);
            lj5 lj5Var3 = this.U;
            lj5Var3.h = lj5.a(lj5Var3.getText(), this.U.getTextPaint());
            lj5 lj5Var4 = this.U;
            lj5Var4.L = Layout.Alignment.ALIGN_CENTER;
            lj5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
            addView(this.U, uxe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - gl.M(100.0f));
            this.U.p(0.0f, ((lyaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vya.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            tya[] tyaVarArr = this.n;
            if (i >= tyaVarArr.length) {
                return null;
            }
            tya tyaVar = tyaVarArr[i];
            if (tyaVar != null) {
                TL_stars.StarGift starGift2 = tyaVar.h;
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
            tya[] tyaVarArr = this.n;
            if (i < tyaVarArr.length) {
                tya tyaVar = tyaVarArr[i];
                if (tyaVar != null) {
                    TL_stars.StarGift starGift = tyaVar.h;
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
            tya[] tyaVarArr = this.n;
            if (i < tyaVarArr.length) {
                tya tyaVar = tyaVarArr[i];
                if (tyaVar != null) {
                    TL_stars.StarGift starGift2 = tyaVar.h;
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

    public void setOnAddGift(lhc lhcVar) {
        this.g0 = lhcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(nhc nhcVar) {
        this.f0 = nhcVar;
    }
}
