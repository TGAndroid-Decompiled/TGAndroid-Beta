package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class y15 extends vy0 {
    public x15 A1;
    public boolean B1;
    public final s4b h1;
    public final o5d i1;
    public final l55 j1;
    public final tm0 k1;
    public final ac2 l1;
    public final mdd m1;
    public final u15 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final w15 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public y15(Context context, rxb rxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((rxb) null, context, true, true);
        boolean z;
        gw1 gw1Var;
        this.i1 = new o5d();
        mdd mddVar = new mdd(new r15(this, (byte) 0));
        this.m1 = mddVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = ij7.s1(this.a).n4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.k1 = tm0Var;
        t15 t15Var = new t15(this, context);
        this.b = t15Var;
        int i = this.s0;
        t15Var.setPadding(i, 0, i, 0);
        ysc yscVar = new ysc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = yscVar;
        tm0Var.i = viewGroup;
        ccd ccdVar = new ccd(this.c);
        ViewGroup viewGroup2 = this.b;
        mddVar.E = ccdVar;
        mddVar.F = viewGroup2;
        ccdVar.d.add(mddVar);
        Drawable d = gv8.d(null, this.a, j, vxb.I.o());
        this.t1 = d;
        t15Var.P(d);
        s4b s4bVar = new s4b(this.a, rxbVar, context);
        this.h1 = s4bVar;
        s4bVar.a(tL_starGiftUnique, wkc.h(this.a).e(), null, fi6.M0(2131749660, null), false);
        s4bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        s4bVar.setLayoutBackground(vxb.e0(bm.M(18.0f), s4bVar, this.b, rxbVar));
        t15Var.addView(s4bVar, x2f.e(-2, -2, 48));
        ac2 ac2Var = new ac2(context);
        this.l1 = ac2Var;
        ac2Var.setClipChildren(false);
        ac2Var.setWindowInsetsProvider(mddVar);
        ac2Var.setInputIslandBubbleDrawable(tm0Var.c(ac2Var, g4e.b(rxbVar), false));
        ac2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(ac2Var, g4e.b(rxbVar), false));
        FrameLayout inputIslandBubbleContainer = ac2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ac2Var.getInAppKeyboardBubbleContainer();
        u15 u15Var = new u15(this, bm.v0(), t15Var);
        this.n1 = u15Var;
        u15Var.setInAppInsetsController(mddVar);
        u15Var.setOverrideHint(fi6.M0(2131749665, null));
        u15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!bm.E && ((gw1Var = u15Var.E3) == null || !gw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        u15Var.X2 = z;
        u15Var.F1(false, false, false);
        u15Var.Q1(true, false);
        u15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        u15Var.getSendButton().setAlpha(0.0f);
        u15Var.getEditField().setMaxLines(3);
        u15Var.setCustomWindowView(this.c);
        u15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(u15Var, x2f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ac2Var.getFadeView(), x2f.c(-1.0f, -1));
        this.b.addView(ac2Var, x2f.c(-1.0f, -1));
        u15Var.setDelegate(new v15(this, tL_starGiftUnique));
        az1 az1Var = u15Var.F0;
        gx1 gx1Var = new gx1((byte) 0);
        InputFilter[] filters = az1Var.getFilters();
        if (filters == null) {
            az1Var.setFilters(new InputFilter[]{gx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = gx1Var;
            az1Var.setFilters(inputFilterArr);
        }
        jo joVar = new jo(context, false, false, false);
        this.r1 = joVar;
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        joVar.setVisibility(8);
        joVar.setTextSize(bm.M(15.0f));
        xyb.U(joVar, vxb.s6, rxbVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, x2f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? i02Var = new i02(2131232720, rxbVar, context, false);
        this.x1 = i02Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        i02Var.L = M;
        i02Var.M = M2;
        i02Var.P = bm.M(6.0f);
        i02Var.Q = bm.M(8.0f);
        i02Var.t0 = true;
        this.b.addView((View) i02Var, x2f.e(110, 50, 85));
        i02Var.setScrimViewBackgroundColor(vxb.u0(vxb.X5, this.H0));
        i02Var.setOnClickListener(new View.OnClickListener(this) {
            public final y15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y15 y15Var = this.b;
                switch (b) {
                    case 0:
                        if (y15Var.u1 - y15Var.v1 < 0) {
                            bm.C3(y15Var.r1);
                            return;
                        }
                        x15 x15Var = y15Var.A1;
                        if (x15Var != null) {
                            x15Var.b(y15Var.n1.getTextWithEntities(), y15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = y15Var.w1;
                        y15Var.w1 = !z2;
                        y15Var.p1.a(z2, true);
                        return;
                    default:
                        y15Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = vxb.Tc;
        zu2.s(textView, i2, rxbVar, 1, 14.0f);
        textView.setText(fi6.M0(2131749661, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setBackground(vxb.e0(bm.M(23.0f) / 2, textView, this.b, rxbVar));
        this.b.addView(textView, x2f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        xyb.X(textView2, i2, rxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(fi6.M0(2131749662, null));
        frameLayout.addView(textView2, x2f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, rxbVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, vxb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        s4bVar.getLayout().V = new r15(this, (byte) 1);
        s4bVar.getLayout().U = new r15(this, (byte) 2);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, x2f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(vxb.e0(bm.M(16.0f), frameLayout, this.b, rxbVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final y15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y15 y15Var = this.b;
                switch (b) {
                    case 0:
                        if (y15Var.u1 - y15Var.v1 < 0) {
                            bm.C3(y15Var.r1);
                            return;
                        }
                        x15 x15Var = y15Var.A1;
                        if (x15Var != null) {
                            x15Var.b(y15Var.n1.getTextWithEntities(), y15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = y15Var.w1;
                        y15Var.w1 = !z2;
                        y15Var.p1.a(z2, true);
                        return;
                    default:
                        y15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, x2f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        e3a e0 = vxb.e0(bm.M(16.0f), imageView, this.b, rxbVar);
        int M3 = bm.M(32.0f);
        int M4 = bm.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M3, M4, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y15 y15Var = this.b;
                switch (b) {
                    case 0:
                        if (y15Var.u1 - y15Var.v1 < 0) {
                            bm.C3(y15Var.r1);
                            return;
                        }
                        x15 x15Var = y15Var.A1;
                        if (x15Var != null) {
                            x15Var.b(y15Var.n1.getTextWithEntities(), y15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = y15Var.w1;
                        y15Var.w1 = !z2;
                        y15Var.p1.a(z2, true);
                        return;
                    default:
                        y15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, x2f.e(56, 56, 53));
        h9f.b(frameLayout, 0.05f, 1.2f);
        h9f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ex3 ex3Var = new ex3(this, (byte) 27);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(viewGroup3, ex3Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E() {
        super.E();
        this.n1.f1();
    }

    @Override
    public final void i0() {
        n0(false);
        dz dzVar = new dz(this, (byte) 11);
        my0 my0Var = this.c;
        e41.a(my0Var, dzVar);
        um5 um5Var = um5.s;
        if (um5Var.c()) {
            um5Var.b();
            TLObject b2 = ij7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), fi6.M0(2131749664, null), bm.V2(fi6.a0(null, null, 2131749666, ri3.t(b2), a37.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            w15 w15Var = this.x1;
            if (w15Var != null) {
                w15Var.setScrimViewBackgroundColor(vxb.u0(vxb.X5, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        u15 u15Var = this.n1;
        if (u15Var != null && u15Var.T0()) {
            u15Var.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        mdd mddVar = this.m1;
        int i = mddVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + mddVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        s4b s4bVar = this.h1;
        float M = (((bm.M(36.0f) + i) - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - s4bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f);
        FrameLayout frameLayout = this.o1;
        s4bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - bm.M(10.0f)) - s4bVar.getHeight()));
        s4bVar.invalidate();
        float y = s4bVar.getY() - bm.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + bm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final void z0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }
}
