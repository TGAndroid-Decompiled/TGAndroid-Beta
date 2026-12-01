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
public final class wy4 extends yx0 {
    public vy4 A1;
    public boolean B1;
    public final zza h1;
    public final r0d i1;
    public final i25 j1;
    public final wl0 k1;
    public final bb2 l1;
    public final o8d m1;
    public final sy4 n1;
    public final FrameLayout o1;
    public final qh2 p1;
    public final TextView q1;
    public final hn r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final uy4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public wy4(Context context, ysb ysbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((ysb) null, context, true, true);
        boolean z;
        ov1 ov1Var;
        this.i1 = new r0d();
        o8d o8dVar = new o8d(new py4(this, (byte) 0));
        this.m1 = o8dVar;
        gl.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = fg7.s1(this.a).l4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        wl0 wl0Var = new wl0(obj, obj, obj);
        this.k1 = wl0Var;
        ry4 ry4Var = new ry4(this, context);
        this.b = ry4Var;
        int i = this.s0;
        ry4Var.setPadding(i, 0, i, 0);
        aoc aocVar = new aoc(this.b);
        ViewGroup viewGroup = this.b;
        wl0Var.h = aocVar;
        wl0Var.i = viewGroup;
        c7d c7dVar = new c7d(this.c);
        ViewGroup viewGroup2 = this.b;
        o8dVar.E = c7dVar;
        o8dVar.F = viewGroup2;
        c7dVar.d.add(o8dVar);
        Drawable d = dr8.d(null, this.a, j, ctb.I.o());
        this.t1 = d;
        ry4Var.U(d);
        zza zzaVar = new zza(this.a, ysbVar, context);
        this.h1 = zzaVar;
        zzaVar.a(tL_starGiftUnique, bgc.h(this.a).e(), null, ve6.M0(2131749682, null), false);
        zzaVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        zzaVar.setLayoutBackground(new dz9(zzaVar, this.b, gl.M(18.0f), z0("paintChatActionBackground")));
        ry4Var.addView(zzaVar, uxe.e(-2, -2, 48));
        bb2 bb2Var = new bb2(context);
        this.l1 = bb2Var;
        bb2Var.setClipChildren(false);
        bb2Var.setWindowInsetsProvider(o8dVar);
        bb2Var.setInputIslandBubbleDrawable(wl0Var.c(bb2Var, hzd.b(ysbVar), false));
        bb2Var.setUnderKeyboardBackgroundDrawable(wl0Var.c(bb2Var, hzd.b(ysbVar), false));
        FrameLayout inputIslandBubbleContainer = bb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = bb2Var.getInAppKeyboardBubbleContainer();
        sy4 sy4Var = new sy4(this, gl.v0(), ry4Var);
        this.n1 = sy4Var;
        sy4Var.setInAppInsetsController(o8dVar);
        sy4Var.setOverrideHint(ve6.M0(2131749687, null));
        sy4Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        sy4Var.h6 = false;
        if (!gl.E && ((ov1Var = sy4Var.E3) == null || !ov1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        sy4Var.X2 = z;
        sy4Var.G1(false, false, false);
        sy4Var.R1(true, false);
        sy4Var.o2.setPadding(0, gl.M(1.0f), gl.M(20.0f), 0);
        sy4Var.getSendButton().setAlpha(0.0f);
        sy4Var.getEditField().setMaxLines(3);
        sy4Var.setCustomWindowView(this.c);
        sy4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(sy4Var, uxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(bb2Var.getFadeView(), uxe.c(-1.0f, -1));
        this.b.addView(bb2Var, uxe.c(-1.0f, -1));
        sy4Var.setDelegate(new ty4(this, tL_starGiftUnique));
        iy1 iy1Var = sy4Var.F0;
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
        aub.U(hnVar, ctb.y6, ysbVar);
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(17);
        this.b.addView(hnVar, uxe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? pz1Var = new pz1(2131232713, ysbVar, context, false);
        this.x1 = pz1Var;
        int M = gl.M(38.0f);
        int M2 = gl.M(38.0f);
        pz1Var.L = M;
        pz1Var.M = M2;
        pz1Var.P = gl.M(6.0f);
        pz1Var.Q = gl.M(8.0f);
        pz1Var.t0 = true;
        this.b.addView((View) pz1Var, uxe.e(110, 50, 85));
        pz1Var.setScrimViewBackgroundColor(ctb.v0(ctb.d6, this.H0));
        pz1Var.setOnClickListener(new View.OnClickListener(this) {
            public final wy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy4 wy4Var = this.b;
                switch (b) {
                    case 0:
                        if (wy4Var.u1 - wy4Var.v1 < 0) {
                            gl.A3(wy4Var.r1);
                            return;
                        }
                        vy4 vy4Var = wy4Var.A1;
                        if (vy4Var != null) {
                            vy4Var.b(wy4Var.n1.getTextWithEntities(), wy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = wy4Var.w1;
                        wy4Var.w1 = !z2;
                        wy4Var.p1.a(z2, true);
                        return;
                    default:
                        wy4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = ctb.Zc;
        of4.x(textView, i2, ysbVar, 1, 14.0f);
        textView.setText(ve6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setBackground(new dz9(textView, this.b, gl.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, uxe.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        aub.X(textView2, i2, ysbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ve6.M0(2131749684, null));
        frameLayout.addView(textView2, uxe.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        qh2 qh2Var = new qh2(18, ysbVar, context);
        this.p1 = qh2Var;
        qh2Var.getCheckBoxBase().j(true);
        qh2Var.getCheckBoxBase().e = 0.9f;
        qh2Var.b(i2, i2, ctb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(!this.w1, false);
        zzaVar.getLayout().V = new py4(this, (byte) 1);
        zzaVar.getLayout().U = new py4(this, (byte) 2);
        qh2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(qh2Var, uxe.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new dz9(frameLayout, this.b, gl.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final wy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy4 wy4Var = this.b;
                switch (b) {
                    case 0:
                        if (wy4Var.u1 - wy4Var.v1 < 0) {
                            gl.A3(wy4Var.r1);
                            return;
                        }
                        vy4 vy4Var = wy4Var.A1;
                        if (vy4Var != null) {
                            vy4Var.b(wy4Var.n1.getTextWithEntities(), wy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = wy4Var.w1;
                        wy4Var.w1 = !z2;
                        wy4Var.p1.a(z2, true);
                        return;
                    default:
                        wy4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, uxe.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        dz9 dz9Var = new dz9(imageView, this.b, gl.M(16.0f), z0("paintChatActionBackground"));
        int M3 = gl.M(32.0f);
        int M4 = gl.M(32.0f);
        Matrix matrix = fl0.a;
        imageView.setBackground(new el0(M3, M4, dz9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final wy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy4 wy4Var = this.b;
                switch (b) {
                    case 0:
                        if (wy4Var.u1 - wy4Var.v1 < 0) {
                            gl.A3(wy4Var.r1);
                            return;
                        }
                        vy4 vy4Var = wy4Var.A1;
                        if (vy4Var != null) {
                            vy4Var.b(wy4Var.n1.getTextWithEntities(), wy4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = wy4Var.w1;
                        wy4Var.w1 = !z2;
                        wy4Var.p1.a(z2, true);
                        return;
                    default:
                        wy4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, uxe.e(56, 56, 53));
        f4f.b(frameLayout, 0.05f, 1.2f);
        f4f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        pv3 pv3Var = new pv3(this, (byte) 27);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(viewGroup3, pv3Var);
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
        nj5 nj5Var = nj5.s;
        if (nj5Var.c()) {
            nj5Var.b();
            TLObject b2 = fg7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new p31(px0Var, this.H0).V(Arrays.asList(b2), ve6.M0(2131749686, null), gl.T2(ve6.a0(null, null, 2131749688, bh3.t(b2), sw6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            uy4 uy4Var = this.x1;
            if (uy4Var != null) {
                uy4Var.setScrimViewBackgroundColor(ctb.v0(ctb.d6, this.H0));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        sy4 sy4Var = this.n1;
        if (sy4Var != null && sy4Var.U0()) {
            sy4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        o8d o8dVar = this.m1;
        int i = o8dVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + o8dVar.d() + gl.M(9.0f);
        int height = this.b.getHeight();
        zza zzaVar = this.h1;
        float M = (((gl.M(36.0f) + i) - (gl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - zzaVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - gl.M(14.0f);
        FrameLayout frameLayout = this.o1;
        zzaVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - gl.M(10.0f)) - zzaVar.getHeight()));
        zzaVar.invalidate();
        float y = zzaVar.getY() - gl.M(33.0f);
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
        ysb ysbVar = this.H0;
        if (ysbVar != null) {
            paint = ysbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return ctb.T0("paintChatActionBackground");
    }
}
