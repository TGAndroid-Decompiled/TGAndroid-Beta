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
public final class xc8 extends e implements nv7 {
    public final i55 E;
    public final tm0 F;
    public final i55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public th4 N;
    public vva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public qc8 S;
    public boolean T;
    public db9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final u6b b;
    public boolean b0;
    public final u6b c;
    public uw5 c0;
    public s86 d;
    public final qh9 d0;
    public zb8 e;
    public final qh9 e0;
    public final int f;
    public qc8 h;
    public qc8 n;
    public boolean r;
    public yxb s;
    public final SparseIntArray w;
    public final z97 x;
    public final z97 y;

    public xc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = cyb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = uw5.e;
        qh9 qh9Var = new qh9(0, false);
        this.d0 = qh9Var;
        qh9 qh9Var2 = new qh9(0, false);
        this.e0 = qh9Var2;
        i55 i55Var = new i55();
        this.E = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.F = tm0Var;
        i55 i55Var2 = new i55();
        this.G = i55Var2;
        tm0 tm0Var2 = new tm0(i55Var2, i55Var2, i55Var2);
        this.H = tm0Var2;
        tm0Var.g = qh9Var;
        tm0Var.f = qh9Var2;
        tm0Var2.g = qh9Var;
        tm0Var2.f = qh9Var2;
        this.a = false;
        d7b.v(this.currentAccount, false).U();
        u6b u6bVar = new u6b(this.currentAccount, 0L, false);
        this.b = u6bVar;
        u6bVar.g(8, false);
        u6bVar.a();
        u6b u6bVar2 = new u6b(this.currentAccount, 0L, false);
        this.c = u6bVar2;
        u6bVar2.g(8, false);
        u6bVar2.f = true;
        u6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new z97(0, false, false, this.resourceProvider);
        this.y = new z97(0, false, true, this.resourceProvider);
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
        return cyb.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc8.B0():void");
    }

    public final void C0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new rt8((e) this, 23, true));
            return;
        }
        qc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        qc8 qc8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == qc8Var) {
                qc8Var = this.n;
            }
            qc8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            ub8 ub8Var = new ub8(this, (byte) 1);
            long e = dlc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            d7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new wb8(this, jkVar, tL_starGiftUnique2, e, ub8Var));
            return;
        }
        if (G0 == qc8Var) {
            qc8Var = this.n;
        }
        if (qc8Var.J != null) {
            qc8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(cyb.X5));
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
        if (bm.B(getThemedColor(cyb.X5)) > 0.72d) {
            themedColor = hp2.f(0.085f, getThemedColor(cyb.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(cyb.U6);
        }
        this.d.setBackgroundColor(themedColor);
        i55 i55Var = this.G;
        if (i55Var.b != themedColor) {
            i55Var.a(themedColor);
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

    public final qc8 G0() {
        rs1 rs1Var = this.J;
        if (rs1Var != null && rs1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        u3b u3bVar = new u3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        w3b w3bVar = new w3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, u3bVar, this.currentAccount, j, d37.m(tL_starGiftUnique.num, ',', sb), false, new xb8(this, zArr, tL_starGiftUnique, j, ub8Var, (byte) 0));
        w3bVar.h.setOnDismissListener(new bg(zArr, ub8Var, (byte) 13));
        w3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var, u3b u3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        d7b.u(this.currentAccount, u3bVar.a).f(u3bVar.b, tL_starGiftUnique, j, null, true, new bh7(u11Var, ub8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc8.J0():void");
    }

    public final void K0() {
        vva vvaVar = this.O;
        if (vvaVar != null) {
            vvaVar.setTextColor(getThemedColor(cyb.u8));
        }
        this.h.g();
        this.n.g();
        zb8 zb8Var = this.e;
        if (zb8Var != null) {
            zb8Var.a = cyb.u0(cyb.U6, zb8Var.b);
            zb8Var.a();
            zb8Var.invalidate();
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
                float a = m4f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                th4 th4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(cyb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(cyb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(cyb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(cyb.A6));
                th4Var.a.setColor(f);
                th4Var.b.setColor(f2);
                th4Var.d = f3;
                th4Var.e = f4;
                th4Var.invalidate();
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
        s86 s86Var = new s86((byte) 6, context, this);
        this.d = s86Var;
        this.fragmentView = s86Var;
        this.h = new qc8(this, context, 1);
        this.n = new qc8(this, context, 0);
        zb8 zb8Var = new zb8(this, context, this.resourceProvider);
        this.e = zb8Var;
        zb8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, h3f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        s86Var.addView(this.J, h3f.e(-1, -1, 119));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.C0();
                        return;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, (byte) 1));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout2.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, h3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        rm0 c = this.F.c(frameLayout2, null, false);
        c.q(q4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        r9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, h3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = 220;
        this.Q.setBackground(an0Var);
        qc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            qq4 qq4Var = G0.e;
            o61Var2.i((CharSequence) qq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) qq4Var.c, false);
        }
        s86Var.addView(this.Q, h3f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        s86Var.addView(frameLayout4, h3f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            th4 th4Var = new th4(context);
            this.N = th4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743304;
            }
            String M0 = hi6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743305;
            }
            th4Var.setTabs(M0, hi6.M0(i2, null));
            this.N.r = new ub8(this, (byte) 0);
            L0();
            this.M.addView(this.N, h3f.e(-1, 40, 17));
        } else {
            vva vvaVar = new vva(context);
            this.O = vvaVar;
            vvaVar.l(hi6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            ezb.W(this.O, cyb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, h3f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        zb8 zb8Var2 = this.e;
        if (zb8Var2 != null) {
            zb8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = cyb.o8;
        ezb.R(imageView2, cyb.c0(getThemedColor(i3), 1, -1), null, ezb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.C0();
                        return;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, (byte) 1));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout22.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        return;
                }
            }
        });
        r9f.a(this.K);
        this.M.addView(this.K, h3f.e(54, 54, 19));
        db9 db9Var = new db9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = db9Var;
        db9Var.h = true;
        if (!this.T) {
            db9Var.L(0);
            this.U.I(0);
        } else {
            db9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int v0 = cyb.v0(null, cyb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        ezb.R(this.L, cyb.c0(getThemedColor(i3), 1, -1), null, ezb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final xc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xc8 xc8Var = this.b;
                switch (b) {
                    case 0:
                        xc8Var.C0();
                        return;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, (byte) 1));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout22.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.M.addView(this.L, h3f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        zb8 zb8Var3 = this.e;
        zb8Var3.getClass();
        zb8Var3.a = cyb.u0(cyb.U6, zb8Var3.b);
        zb8Var3.a();
        zb8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        yb8 yb8Var = new yb8(this, (byte) 0);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(view, yb8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == rv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == rv7.I3) {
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
    public final jw3 getEdgeToEdgeSupportMode() {
        return jw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 12), cyb.X5, cyb.A6, cyb.t6, cyb.c6, cyb.U6, cyb.v6, cyb.j7, cyb.Z5, cyb.a6, cyb.I6, cyb.J6, cyb.K6, cyb.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        zb8 zb8Var = this.e;
        if (zb8Var == null) {
            return super.isLightStatusBar();
        }
        if (hp2.h(zb8Var.getColor()) > 0.699999988079071d) {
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
                String M0 = hi6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743302;
                }
                deVar.U = hi6.M0(i2, null);
                alertDialog$Builder.g(hi6.M0(2131751328, null), new yb8(this, (byte) 1));
                alertDialog$Builder.j(hi6.M0(2131754201, null), new yb8(this, (byte) 2));
                showDialog(deVar);
                ezb.X((TextView) deVar.d(-2), cyb.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.k5);
        getNotificationCenter().n(this, rv7.J3);
        getNotificationCenter().n(this, rv7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                K0();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(yxb yxbVar) {
        this.s = yxbVar;
    }
}
