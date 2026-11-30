package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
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
public final class zx4 extends nx0 {
    public boolean A1;
    public final xx4 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public yx4 E1;
    public boolean F1;
    public final vya l1;
    public final ozc m1;
    public final k15 n1;
    public final ll0 o1;
    public final ha2 p1;
    public final k7d q1;
    public final vx4 r1;
    public final FrameLayout s1;
    public final yg2 t1;
    public final TextView u1;
    public final in v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public zx4(Context context, trb trbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((trb) null, context, true, true);
        boolean z;
        cv1 cv1Var;
        this.m1 = new ozc();
        k7d k7dVar = new k7d(new sx4(this, (byte) 0));
        this.q1 = k7dVar;
        hl.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = ef7.s1(this.a).l4.N1.f();
        ?? obj = new Object();
        this.n1 = obj;
        ll0 ll0Var = new ll0(obj, obj, obj);
        this.o1 = ll0Var;
        ux4 ux4Var = new ux4(this, context);
        this.b = ux4Var;
        int i = this.u0;
        ux4Var.setPadding(i, 0, i, 0);
        xmc xmcVar = new xmc(this.b);
        ViewGroup viewGroup = this.b;
        ll0Var.h = xmcVar;
        ll0Var.i = viewGroup;
        y5d y5dVar = new y5d(this.c);
        ViewGroup viewGroup2 = this.b;
        k7dVar.E = y5dVar;
        k7dVar.F = viewGroup2;
        y5dVar.d.add(k7dVar);
        Drawable d = zp8.d(null, this.a, j, xrb.I.o());
        this.x1 = d;
        ux4Var.U(d);
        vya vyaVar = new vya(this.a, trbVar, context);
        this.l1 = vyaVar;
        vyaVar.a(tL_starGiftUnique, wec.h(this.a).e(), null, xd6.M0(2131749682, null), false);
        vyaVar.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
        vyaVar.setLayoutBackground(new by9(vyaVar, this.b, hl.M(18.0f), F0("paintChatActionBackground")));
        ux4Var.addView(vyaVar, rwe.e(-2, -2, 48));
        ha2 ha2Var = new ha2(context);
        this.p1 = ha2Var;
        ha2Var.setClipChildren(false);
        ha2Var.setWindowInsetsProvider(k7dVar);
        ha2Var.setInputIslandBubbleDrawable(ll0Var.c(ha2Var, cyd.b(trbVar), false));
        ha2Var.setUnderKeyboardBackgroundDrawable(ll0Var.c(ha2Var, cyd.b(trbVar), false));
        FrameLayout inputIslandBubbleContainer = ha2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ha2Var.getInAppKeyboardBubbleContainer();
        vx4 vx4Var = new vx4(this, hl.v0(), ux4Var);
        this.r1 = vx4Var;
        vx4Var.setInAppInsetsController(k7dVar);
        vx4Var.setOverrideHint(xd6.M0(2131749687, null));
        vx4Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        vx4Var.h6 = false;
        if (!hl.E && ((cv1Var = vx4Var.E3) == null || !cv1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        vx4Var.X2 = z;
        vx4Var.G1(false, false, false);
        vx4Var.R1(true, false);
        vx4Var.o2.setPadding(0, hl.M(1.0f), hl.M(20.0f), 0);
        vx4Var.getSendButton().setAlpha(0.0f);
        vx4Var.getEditField().setMaxLines(3);
        vx4Var.setCustomWindowView(this.c);
        vx4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(vx4Var, rwe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ha2Var.getFadeView(), rwe.c(-1.0f, -1));
        this.b.addView(ha2Var, rwe.c(-1.0f, -1));
        vx4Var.setDelegate(new wx4(this, tL_starGiftUnique));
        wx1 wx1Var = vx4Var.F0;
        cw1 cw1Var = new cw1((byte) 0);
        InputFilter[] filters = wx1Var.getFilters();
        if (filters == null) {
            wx1Var.setFilters(new InputFilter[]{cw1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = cw1Var;
            wx1Var.setFilters(inputFilterArr);
        }
        in inVar = new in(context, false, false, false);
        this.v1 = inVar;
        inVar.setAllowCancel(true);
        inVar.setScaleProperty(0.6f);
        inVar.setVisibility(8);
        inVar.setTextSize(hl.M(15.0f));
        vsb.U(inVar, xrb.y6, trbVar);
        inVar.setTypeface(hl.o());
        inVar.setGravity(17);
        this.b.addView(inVar, rwe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? ez1Var = new ez1(2131232713, trbVar, context, false);
        this.B1 = ez1Var;
        int M = hl.M(38.0f);
        int M2 = hl.M(38.0f);
        ez1Var.L = M;
        ez1Var.M = M2;
        ez1Var.P = hl.M(6.0f);
        ez1Var.Q = hl.M(8.0f);
        ez1Var.t0 = true;
        this.b.addView((View) ez1Var, rwe.e(110, 50, 85));
        ez1Var.setScrimViewBackgroundColor(xrb.v0(xrb.d6, this.J0));
        ez1Var.setOnClickListener(new View.OnClickListener(this) {
            public final zx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zx4 zx4Var = this.b;
                switch (b) {
                    case 0:
                        if (zx4Var.y1 - zx4Var.z1 < 0) {
                            hl.A3(zx4Var.v1);
                            return;
                        }
                        yx4 yx4Var = zx4Var.E1;
                        if (yx4Var != null) {
                            yx4Var.b(zx4Var.r1.getTextWithEntities(), zx4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = zx4Var.A1;
                        zx4Var.A1 = !z2;
                        zx4Var.t1.a(z2, true);
                        return;
                    default:
                        zx4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = xrb.Zc;
        se4.x(textView, i2, trbVar, 1, 14.0f);
        textView.setText(xd6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView.setBackground(new by9(textView, this.b, hl.M(23.0f) / 2, F0("paintChatActionBackground")));
        this.b.addView(textView, rwe.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        vsb.X(textView2, i2, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(xd6.M0(2131749684, null));
        frameLayout.addView(textView2, rwe.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yg2 yg2Var = new yg2(18, trbVar, context);
        this.t1 = yg2Var;
        yg2Var.getCheckBoxBase().j(true);
        yg2Var.getCheckBoxBase().e = 0.9f;
        yg2Var.b(i2, i2, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(!this.A1, false);
        vyaVar.getLayout().V = new sx4(this, (byte) 1);
        vyaVar.getLayout().U = new sx4(this, (byte) 2);
        yg2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yg2Var, rwe.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new by9(frameLayout, this.b, hl.M(16.0f), F0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final zx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zx4 zx4Var = this.b;
                switch (b) {
                    case 0:
                        if (zx4Var.y1 - zx4Var.z1 < 0) {
                            hl.A3(zx4Var.v1);
                            return;
                        }
                        yx4 yx4Var = zx4Var.E1;
                        if (yx4Var != null) {
                            yx4Var.b(zx4Var.r1.getTextWithEntities(), zx4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = zx4Var.A1;
                        zx4Var.A1 = !z2;
                        zx4Var.t1.a(z2, true);
                        return;
                    default:
                        zx4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, rwe.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        by9 by9Var = new by9(imageView, this.b, hl.M(16.0f), F0("paintChatActionBackground"));
        int M3 = hl.M(32.0f);
        int M4 = hl.M(32.0f);
        Matrix matrix = uk0.a;
        imageView.setBackground(new tk0(M3, M4, by9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final zx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zx4 zx4Var = this.b;
                switch (b) {
                    case 0:
                        if (zx4Var.y1 - zx4Var.z1 < 0) {
                            hl.A3(zx4Var.v1);
                            return;
                        }
                        yx4 yx4Var = zx4Var.E1;
                        if (yx4Var != null) {
                            yx4Var.b(zx4Var.r1.getTextWithEntities(), zx4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = zx4Var.A1;
                        zx4Var.A1 = !z2;
                        zx4Var.t1.a(z2, true);
                        return;
                    default:
                        zx4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, rwe.e(56, 56, 53));
        c3f.b(frameLayout, 0.05f, 1.2f);
        c3f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        yu3 yu3Var = new yu3(this, (byte) 26);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(viewGroup3, yu3Var);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        k7d k7dVar = this.q1;
        int i = k7dVar.f(647).b;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + k7dVar.d() + hl.M(9.0f);
        int height = this.b.getHeight();
        vya vyaVar = this.l1;
        float M = (((hl.M(36.0f) + i) - (hl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - vyaVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - hl.M(14.0f);
        FrameLayout frameLayout = this.s1;
        vyaVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - hl.M(10.0f)) - vyaVar.getHeight()));
        vyaVar.invalidate();
        float y = vyaVar.getY() - hl.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + hl.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint F0(String str) {
        Paint paint;
        trb trbVar = this.J0;
        if (trbVar != null) {
            paint = trbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return xrb.T0("paintChatActionBackground");
    }

    public final void G0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override
    public final void H() {
        super.H();
        this.r1.g1();
    }

    @Override
    public final void onBackPressed() {
        vx4 vx4Var = this.r1;
        if (vx4Var != null && vx4Var.U0()) {
            vx4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            xx4 xx4Var = this.B1;
            if (xx4Var != null) {
                xx4Var.setScrimViewBackgroundColor(xrb.v0(xrb.d6, this.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void w() {
        s0(false);
        s10 s10Var = new s10(this, (byte) 10);
        ex0 ex0Var = this.c;
        w21.a(ex0Var, s10Var);
        pi5 pi5Var = pi5.s;
        if (pi5Var.c()) {
            pi5Var.b();
            TLObject b2 = ef7.s1(this.a).b2(this.D1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.C1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new e31(ex0Var, this.J0).V(Arrays.asList(b2), xd6.M0(2131749686, null), hl.T2(xd6.a0(null, null, 2131749688, ig3.t(b2), uv6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }
}
