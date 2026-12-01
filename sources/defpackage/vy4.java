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
public final class vy4 extends yx0 {
    public uy4 A1;
    public boolean B1;
    public final wza h1;
    public final o0d i1;
    public final h25 j1;
    public final wl0 k1;
    public final bb2 l1;
    public final l8d m1;
    public final ry4 n1;
    public final FrameLayout o1;
    public final qh2 p1;
    public final TextView q1;
    public final hn r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final ty4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public vy4(Context context, vsb vsbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((vsb) null, context, true, true);
        boolean z;
        ov1 ov1Var;
        this.i1 = new o0d();
        l8d l8dVar = new l8d(new oy4(this, (byte) 0));
        this.m1 = l8dVar;
        gl.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = fg7.s1(this.a).l4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        wl0 wl0Var = new wl0(obj, obj, obj);
        this.k1 = wl0Var;
        qy4 qy4Var = new qy4(this, context);
        this.b = qy4Var;
        int i = this.s0;
        qy4Var.setPadding(i, 0, i, 0);
        xnc xncVar = new xnc(this.b);
        ViewGroup viewGroup = this.b;
        wl0Var.h = xncVar;
        wl0Var.i = viewGroup;
        z6d z6dVar = new z6d(this.c);
        ViewGroup viewGroup2 = this.b;
        l8dVar.E = z6dVar;
        l8dVar.F = viewGroup2;
        z6dVar.d.add(l8dVar);
        Drawable d = ar8.d(null, this.a, j, zsb.I.o());
        this.t1 = d;
        qy4Var.U(d);
        wza wzaVar = new wza(this.a, vsbVar, context);
        this.h1 = wzaVar;
        wzaVar.a(tL_starGiftUnique, yfc.h(this.a).e(), null, ue6.M0(2131749682, null), false);
        wzaVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        wzaVar.setLayoutBackground(new az9(wzaVar, this.b, gl.M(18.0f), z0("paintChatActionBackground")));
        qy4Var.addView(wzaVar, rxe.e(-2, -2, 48));
        bb2 bb2Var = new bb2(context);
        this.l1 = bb2Var;
        bb2Var.setClipChildren(false);
        bb2Var.setWindowInsetsProvider(l8dVar);
        bb2Var.setInputIslandBubbleDrawable(wl0Var.c(bb2Var, ezd.b(vsbVar), false));
        bb2Var.setUnderKeyboardBackgroundDrawable(wl0Var.c(bb2Var, ezd.b(vsbVar), false));
        FrameLayout inputIslandBubbleContainer = bb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = bb2Var.getInAppKeyboardBubbleContainer();
        ry4 ry4Var = new ry4(this, gl.v0(), qy4Var);
        this.n1 = ry4Var;
        ry4Var.setInAppInsetsController(l8dVar);
        ry4Var.setOverrideHint(ue6.M0(2131749687, null));
        ry4Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ry4Var.h6 = false;
        if (!gl.E && ((ov1Var = ry4Var.E3) == null || !ov1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        ry4Var.X2 = z;
        ry4Var.G1(false, false, false);
        ry4Var.R1(true, false);
        ry4Var.o2.setPadding(0, gl.M(1.0f), gl.M(20.0f), 0);
        ry4Var.getSendButton().setAlpha(0.0f);
        ry4Var.getEditField().setMaxLines(3);
        ry4Var.setCustomWindowView(this.c);
        ry4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(ry4Var, rxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(bb2Var.getFadeView(), rxe.c(-1.0f, -1));
        this.b.addView(bb2Var, rxe.c(-1.0f, -1));
        ry4Var.setDelegate(new sy4(this, tL_starGiftUnique));
        iy1 iy1Var = ry4Var.F0;
        ow1 ow1Var = new ow1((byte) 0);
        InputFilter[] filters = iy1Var.getFilters();
        if (filters == null) {
            iy1Var.setFilters(new InputFilter[]{ow1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = ow1Var;
            iy1Var.setFilters(inputFilterArr);
        }
        hn hnVar = new hn(context, false, false, false);
        this.r1 = hnVar;
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        hnVar.setVisibility(8);
        hnVar.setTextSize(gl.M(15.0f));
        xtb.U(hnVar, zsb.y6, vsbVar);
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(17);
        this.b.addView(hnVar, rxe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? pz1Var = new pz1(2131232713, vsbVar, context, false);
        this.x1 = pz1Var;
        int M = gl.M(38.0f);
        int M2 = gl.M(38.0f);
        pz1Var.L = M;
        pz1Var.M = M2;
        pz1Var.P = gl.M(6.0f);
        pz1Var.Q = gl.M(8.0f);
        pz1Var.t0 = true;
        this.b.addView((View) pz1Var, rxe.e(110, 50, 85));
        pz1Var.setScrimViewBackgroundColor(zsb.v0(zsb.d6, this.H0));
        pz1Var.setOnClickListener(new View.OnClickListener(this) {
            public final vy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vy4 vy4Var = this.b;
                switch (b) {
                    case 0:
                        if (vy4Var.u1 - vy4Var.v1 < 0) {
                            gl.A3(vy4Var.r1);
                            return;
                        }
                        uy4 uy4Var = vy4Var.A1;
                        if (uy4Var != null) {
                            uy4Var.b(vy4Var.n1.getTextWithEntities(), vy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = vy4Var.w1;
                        vy4Var.w1 = !z2;
                        vy4Var.p1.a(z2, true);
                        return;
                    default:
                        vy4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = zsb.Zc;
        nf4.x(textView, i2, vsbVar, 1, 14.0f);
        textView.setText(ue6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setBackground(new az9(textView, this.b, gl.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, rxe.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        xtb.X(textView2, i2, vsbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ue6.M0(2131749684, null));
        frameLayout.addView(textView2, rxe.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        qh2 qh2Var = new qh2(18, vsbVar, context);
        this.p1 = qh2Var;
        qh2Var.getCheckBoxBase().j(true);
        qh2Var.getCheckBoxBase().e = 0.9f;
        qh2Var.b(i2, i2, zsb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(!this.w1, false);
        wzaVar.getLayout().V = new oy4(this, (byte) 1);
        wzaVar.getLayout().U = new oy4(this, (byte) 2);
        qh2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(qh2Var, rxe.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new az9(frameLayout, this.b, gl.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final vy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vy4 vy4Var = this.b;
                switch (b) {
                    case 0:
                        if (vy4Var.u1 - vy4Var.v1 < 0) {
                            gl.A3(vy4Var.r1);
                            return;
                        }
                        uy4 uy4Var = vy4Var.A1;
                        if (uy4Var != null) {
                            uy4Var.b(vy4Var.n1.getTextWithEntities(), vy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = vy4Var.w1;
                        vy4Var.w1 = !z2;
                        vy4Var.p1.a(z2, true);
                        return;
                    default:
                        vy4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, rxe.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        az9 az9Var = new az9(imageView, this.b, gl.M(16.0f), z0("paintChatActionBackground"));
        int M3 = gl.M(32.0f);
        int M4 = gl.M(32.0f);
        Matrix matrix = fl0.a;
        imageView.setBackground(new el0(M3, M4, az9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final vy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vy4 vy4Var = this.b;
                switch (b) {
                    case 0:
                        if (vy4Var.u1 - vy4Var.v1 < 0) {
                            gl.A3(vy4Var.r1);
                            return;
                        }
                        uy4 uy4Var = vy4Var.A1;
                        if (uy4Var != null) {
                            uy4Var.b(vy4Var.n1.getTextWithEntities(), vy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = vy4Var.w1;
                        vy4Var.w1 = !z2;
                        vy4Var.p1.a(z2, true);
                        return;
                    default:
                        vy4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, rxe.e(56, 56, 53));
        c4f.b(frameLayout, 0.05f, 1.2f);
        c4f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ov3 ov3Var = new ov3(this, (byte) 27);
        WeakHashMap weakHashMap = imc.a;
        amc.i(viewGroup3, ov3Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override
    public final void F() {
        super.F();
        this.n1.g1();
    }

    @Override
    public final void i0() {
        n0(false);
        fy fyVar = new fy(this, (byte) 10);
        px0 px0Var = this.c;
        h31.a(px0Var, fyVar);
        mj5 mj5Var = mj5.s;
        if (mj5Var.c()) {
            mj5Var.b();
            TLObject b2 = fg7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new p31(px0Var, this.H0).V(Arrays.asList(b2), ue6.M0(2131749686, null), gl.T2(ue6.a0(null, null, 2131749688, bh3.t(b2), rw6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            ty4 ty4Var = this.x1;
            if (ty4Var != null) {
                ty4Var.setScrimViewBackgroundColor(zsb.v0(zsb.d6, this.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        ry4 ry4Var = this.n1;
        if (ry4Var != null && ry4Var.U0()) {
            ry4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        l8d l8dVar = this.m1;
        int i = l8dVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + l8dVar.d() + gl.M(9.0f);
        int height = this.b.getHeight();
        wza wzaVar = this.h1;
        float M = (((gl.M(36.0f) + i) - (gl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - wzaVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - gl.M(14.0f);
        FrameLayout frameLayout = this.o1;
        wzaVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - gl.M(10.0f)) - wzaVar.getHeight()));
        wzaVar.invalidate();
        float y = wzaVar.getY() - gl.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + gl.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint z0(String str) {
        Paint paint;
        vsb vsbVar = this.H0;
        if (vsbVar != null) {
            paint = vsbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return zsb.T0("paintChatActionBackground");
    }
}
