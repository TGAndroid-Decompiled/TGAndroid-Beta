package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class yc8 extends e implements ov7 {
    public final j55 E;
    public final tm0 F;
    public final j55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public uh4 N;
    public wva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public rc8 S;
    public boolean T;
    public eb9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final v6b b;
    public boolean b0;
    public final v6b c;
    public vw5 c0;
    public t86 d;
    public final rh9 d0;
    public ac8 e;
    public final rh9 e0;
    public final int f;
    public rc8 h;
    public rc8 n;
    public boolean r;
    public ayb s;
    public final SparseIntArray w;
    public final aa7 x;
    public final aa7 y;

    public yc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = eyb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = vw5.e;
        rh9 rh9Var = new rh9(0, false);
        this.d0 = rh9Var;
        rh9 rh9Var2 = new rh9(0, false);
        this.e0 = rh9Var2;
        j55 j55Var = new j55();
        this.E = j55Var;
        tm0 tm0Var = new tm0(j55Var, j55Var, j55Var);
        this.F = tm0Var;
        j55 j55Var2 = new j55();
        this.G = j55Var2;
        tm0 tm0Var2 = new tm0(j55Var2, j55Var2, j55Var2);
        this.H = tm0Var2;
        tm0Var.g = rh9Var;
        tm0Var.f = rh9Var2;
        tm0Var2.g = rh9Var;
        tm0Var2.f = rh9Var2;
        this.a = false;
        e7b.v(this.currentAccount, false).U();
        v6b v6bVar = new v6b(this.currentAccount, 0L, false);
        this.b = v6bVar;
        v6bVar.g(8, false);
        v6bVar.a();
        v6b v6bVar2 = new v6b(this.currentAccount, 0L, false);
        this.c = v6bVar2;
        v6bVar2.g(8, false);
        v6bVar2.f = true;
        v6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new aa7(0, false, false, this.resourceProvider);
        this.y = new aa7(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        boolean z;
        float f;
        if (bm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return eyb.a(0.5f, f, i);
    }

    public static boolean F0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        boolean z;
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        if (tL_emojiStatusCollectible != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        if (z == z2 && tL_emojiStatusCollectible != null && z2 && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id) {
            return true;
        }
        return false;
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.B0():void");
    }

    public final void C0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new st8((e) this, 23, true));
            return;
        }
        rc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        rc8 rc8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == rc8Var) {
                rc8Var = this.n;
            }
            rc8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            vb8 vb8Var = new vb8(this, (byte) 1);
            long e = glc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            e7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new xb8(this, jkVar, tL_starGiftUnique2, e, vb8Var));
            return;
        }
        if (G0 == rc8Var) {
            rc8Var = this.n;
        }
        if (rc8Var.J != null) {
            rc8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(eyb.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((rm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int themedColor;
        if (bm.B(getThemedColor(eyb.X5)) > 0.72d) {
            themedColor = hp2.f(0.085f, getThemedColor(eyb.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(eyb.U6);
        }
        this.d.setBackgroundColor(themedColor);
        j55 j55Var = this.G;
        if (j55Var.b != themedColor) {
            j55Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((rm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final rc8 G0() {
        rs1 rs1Var = this.J;
        if (rs1Var != null && rs1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, vb8 vb8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        v3b v3bVar = new v3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        x3b x3bVar = new x3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, v3bVar, this.currentAccount, j, e37.m(tL_starGiftUnique.num, ',', sb), false, new yb8(this, zArr, tL_starGiftUnique, j, vb8Var, (byte) 0));
        x3bVar.h.setOnDismissListener(new bg(zArr, vb8Var, (byte) 13));
        x3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, vb8 vb8Var, v3b v3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        e7b.u(this.currentAccount, v3bVar.a).f(v3bVar.b, tL_starGiftUnique, j, null, true, new ch7(u11Var, vb8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.J0():void");
    }

    public final void K0() {
        wva wvaVar = this.O;
        if (wvaVar != null) {
            wvaVar.setTextColor(getThemedColor(eyb.u8));
        }
        this.h.g();
        this.n.g();
        ac8 ac8Var = this.e;
        if (ac8Var != null) {
            ac8Var.a = eyb.u0(eyb.U6, ac8Var.b);
            ac8Var.a();
            ac8Var.invalidate();
        }
        L0();
        D0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void L0() {
        float positionAnimated;
        if (this.e != null) {
            E0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                rs1 rs1Var = this.J;
                if (rs1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = rs1Var.getPositionAnimated();
                }
                float a = o4f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                uh4 uh4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(eyb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(eyb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(eyb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(eyb.A6));
                uh4Var.a.setColor(f);
                uh4Var.b.setColor(f2);
                uh4Var.d = f3;
                uh4Var.e = f4;
                uh4Var.invalidate();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        t86 t86Var = new t86((byte) 6, context, this);
        this.d = t86Var;
        this.fragmentView = t86Var;
        this.h = new rc8(this, context, 1);
        this.n = new rc8(this, context, 0);
        ac8 ac8Var = new ac8(this, context, this.resourceProvider);
        this.e = ac8Var;
        ac8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, j3f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        t86Var.addView(this.J, j3f.e(-1, -1, 119));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final yc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yc8 yc8Var = this.b;
                switch (b) {
                    case 0:
                        yc8Var.C0();
                        return;
                    case 1:
                        if (yc8Var.onBackPressed(true)) {
                            yc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yc8 yc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) yc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        yc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(yc8Var2, yc8Var2.getParentActivity(), canvas, (yc8Var2.L.getMeasuredWidth() / 2.0f) + f, (yc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        yc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(yc8Var2, (byte) 1));
                        yc8Var2.a0.addListener(new c48(yc8Var2, (byte) 5));
                        yc8Var2.a0.setDuration(400L);
                        yc8Var2.a0.setInterpolator(ew3.e);
                        yc8Var2.a0.start();
                        frameLayout2.addView(yc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j38(yc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, j3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        rm0 c = this.F.c(frameLayout2, null, false);
        c.q(s4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        t9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, j3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = 220;
        this.Q.setBackground(an0Var);
        rc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            rq4 rq4Var = G0.e;
            o61Var2.i((CharSequence) rq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) rq4Var.c, false);
        }
        t86Var.addView(this.Q, j3f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        t86Var.addView(frameLayout4, j3f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            uh4 uh4Var = new uh4(context);
            this.N = uh4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743304;
            }
            String M0 = ii6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743305;
            }
            uh4Var.setTabs(M0, ii6.M0(i2, null));
            this.N.r = new vb8(this, (byte) 0);
            L0();
            this.M.addView(this.N, j3f.e(-1, 40, 17));
        } else {
            wva wvaVar = new wva(context);
            this.O = wvaVar;
            wvaVar.l(ii6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            gzb.W(this.O, eyb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, j3f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        ac8 ac8Var2 = this.e;
        if (ac8Var2 != null) {
            ac8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = eyb.o8;
        gzb.R(imageView2, eyb.c0(getThemedColor(i3), 1, -1), null, gzb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final yc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yc8 yc8Var = this.b;
                switch (b) {
                    case 0:
                        yc8Var.C0();
                        return;
                    case 1:
                        if (yc8Var.onBackPressed(true)) {
                            yc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yc8 yc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(yc8Var2, yc8Var2.getParentActivity(), canvas, (yc8Var2.L.getMeasuredWidth() / 2.0f) + f, (yc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        yc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(yc8Var2, (byte) 1));
                        yc8Var2.a0.addListener(new c48(yc8Var2, (byte) 5));
                        yc8Var2.a0.setDuration(400L);
                        yc8Var2.a0.setInterpolator(ew3.e);
                        yc8Var2.a0.start();
                        frameLayout22.addView(yc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j38(yc8Var2, (byte) 13));
                        return;
                }
            }
        });
        t9f.a(this.K);
        this.M.addView(this.K, j3f.e(54, 54, 19));
        eb9 eb9Var = new eb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = eb9Var;
        eb9Var.h = true;
        if (!this.T) {
            eb9Var.L(0);
            this.U.I(0);
        } else {
            eb9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int v0 = eyb.v0(null, eyb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        gzb.R(this.L, eyb.c0(getThemedColor(i3), 1, -1), null, gzb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final yc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yc8 yc8Var = this.b;
                switch (b) {
                    case 0:
                        yc8Var.C0();
                        return;
                    case 1:
                        if (yc8Var.onBackPressed(true)) {
                            yc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yc8 yc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(yc8Var2, yc8Var2.getParentActivity(), canvas, (yc8Var2.L.getMeasuredWidth() / 2.0f) + f, (yc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        yc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(yc8Var2, (byte) 1));
                        yc8Var2.a0.addListener(new c48(yc8Var2, (byte) 5));
                        yc8Var2.a0.setDuration(400L);
                        yc8Var2.a0.setInterpolator(ew3.e);
                        yc8Var2.a0.start();
                        frameLayout22.addView(yc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j38(yc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.M.addView(this.L, j3f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        ac8 ac8Var3 = this.e;
        ac8Var3.getClass();
        ac8Var3.a = eyb.u0(eyb.U6, ac8Var3.b);
        ac8Var3.a();
        ac8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        zb8 zb8Var = new zb8(this, (byte) 0);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(view, zb8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == sv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == sv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == sv7.I3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return laf.a(new b20(this, (byte) 12), eyb.X5, eyb.A6, eyb.t6, eyb.c6, eyb.U6, eyb.v6, eyb.j7, eyb.Z5, eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        ac8 ac8Var = this.e;
        if (ac8Var == null) {
            return super.isLightStatusBar();
        }
        if (hp2.h(ac8Var.getColor()) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.a && ((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        int i;
        int i2;
        boolean z2 = this.a;
        if (!z2 && ((this.h.a() || this.n.a()) && getUserConfig().p())) {
            if (z && getVisibleDialog() == null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                if (z2) {
                    i = 2131752394;
                } else {
                    i = 2131743303;
                }
                String M0 = ii6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743302;
                }
                deVar.U = ii6.M0(i2, null);
                alertDialog$Builder.g(ii6.M0(2131751328, null), new zb8(this, (byte) 1));
                alertDialog$Builder.j(ii6.M0(2131754201, null), new zb8(this, (byte) 2));
                showDialog(deVar);
                gzb.X((TextView) deVar.d(-2), eyb.k7, getResourceProvider());
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, sv7.k5);
        getNotificationCenter().n(this, sv7.J3);
        getNotificationCenter().n(this, sv7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                K0();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(ayb aybVar) {
        this.s = aybVar;
    }
}
