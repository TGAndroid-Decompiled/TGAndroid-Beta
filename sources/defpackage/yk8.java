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
public final class yk8 extends e implements a38 {
    public final bb5 H;
    public final go0 I;
    public final bb5 J;
    public final go0 K;
    public e L;
    public zt1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public gm4 Q;
    public i5b R;
    public FrameLayout S;
    public FrameLayout T;
    public z71 U;
    public rk8 V;
    public boolean W;
    public qj9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final jgb b;
    public ek1 b0;
    public final jgb c;
    public float c0;
    public af6 d;
    public ValueAnimator d0;
    public bk8 e;
    public boolean e0;
    public final int f;
    public t26 f0;
    public final bq9 g0;
    public rk8 h;
    public final bq9 h0;
    public rk8 n;
    public boolean r;
    public krd s;
    public final SparseIntArray w;
    public final vg7 x;
    public final vg7 y;

    public yk8() {
        super(null);
        this.f = an.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = ord.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = t26.e;
        bq9 bq9Var = new bq9(0, false);
        this.g0 = bq9Var;
        bq9 bq9Var2 = new bq9(0, false);
        this.h0 = bq9Var2;
        bb5 bb5Var = new bb5();
        this.H = bb5Var;
        go0 go0Var = new go0(bb5Var, bb5Var, bb5Var);
        this.I = go0Var;
        bb5 bb5Var2 = new bb5();
        this.J = bb5Var2;
        go0 go0Var2 = new go0(bb5Var2, bb5Var2, bb5Var2);
        this.K = go0Var2;
        go0Var.g = bq9Var;
        go0Var.f = bq9Var2;
        go0Var2.g = bq9Var;
        go0Var2.f = bq9Var2;
        this.a = false;
        sgb.v(this.currentAccount, false).U();
        jgb jgbVar = new jgb(this.currentAccount, 0L, false);
        this.b = jgbVar;
        jgbVar.g(8, false);
        jgbVar.a();
        jgb jgbVar2 = new jgb(this.currentAccount, 0L, false);
        this.c = jgbVar2;
        jgbVar2.g(8, false);
        jgbVar2.f = true;
        jgbVar2.a();
        this.resourceProvider = new ze(this, (byte) 3);
        this.x = new vg7(0, false, false, this.resourceProvider);
        this.y = new vg7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        boolean z;
        float f;
        if (an.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return ord.a(0.5f, f, i);
    }

    public static boolean M0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk8.I0():void");
    }

    public final void J0() {
        il ilVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new w19((e) this, 23, true));
            return;
        }
        rk8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        rk8 rk8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == rk8Var) {
                rk8Var = this.n;
            }
            rk8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            wj8 wj8Var = new wj8(this, (byte) 1);
            long e = mfe.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                ilVar = il.b;
            } else {
                ilVar = il.a;
            }
            sgb.u(this.currentAccount, ilVar).E(tL_starGiftUnique2, e, null, true, new yj8(this, ilVar, tL_starGiftUnique2, e, wj8Var));
            return;
        }
        if (N0 == rk8Var) {
            rk8Var = this.n;
        }
        if (rk8Var.M != null) {
            rk8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(ord.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((eo0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((eo0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (an.B(getThemedColor(ord.X5)) > 0.72d) {
            themedColor = gr2.f(0.085f, getThemedColor(ord.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(ord.U6);
        }
        this.d.setBackgroundColor(themedColor);
        bb5 bb5Var = this.J;
        if (bb5Var.b != themedColor) {
            bb5Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((eo0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final rk8 N0() {
        zt1 zt1Var = this.M;
        if (zt1Var != null && zt1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wj8 wj8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        jdb jdbVar = new jdb(ilVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        ldb ldbVar = new ldb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, jdbVar, this.currentAccount, j, qz6.l(tL_starGiftUnique.num, ',', sb), false, new zj8(this, zArr, tL_starGiftUnique, j, wj8Var, (byte) 0));
        ldbVar.h.setOnDismissListener(new bh(zArr, wj8Var, (byte) 13));
        ldbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wj8 wj8Var, jdb jdbVar, f31 f31Var) {
        zArr[0] = true;
        f31Var.d();
        sgb.u(this.currentAccount, jdbVar.a).f(jdbVar.b, tL_starGiftUnique, j, null, true, new en7(f31Var, wj8Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk8.Q0():void");
    }

    public final void R0() {
        i5b i5bVar = this.R;
        if (i5bVar != null) {
            i5bVar.setTextColor(getThemedColor(ord.u8));
        }
        this.h.g();
        this.n.g();
        bk8 bk8Var = this.e;
        if (bk8Var != null) {
            bk8Var.a = ord.u0(ord.U6, bk8Var.b);
            bk8Var.a();
            bk8Var.invalidate();
        }
        S0();
        K0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void S0() {
        float positionAnimated;
        if (this.e != null) {
            L0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.Q != null) {
                zt1 zt1Var = this.M;
                if (zt1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = zt1Var.getPositionAnimated();
                }
                float a = x0h.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                gm4 gm4Var = this.Q;
                int f = gr2.f(a, tabsViewBackgroundColor, getThemedColor(ord.X5));
                int f2 = gr2.f(a, -1, getThemedColor(ord.U6));
                int f3 = gr2.f(a, -1, getThemedColor(ord.t6));
                int f4 = gr2.f(a, tabsViewBackgroundColor, getThemedColor(ord.A6));
                gm4Var.a.setColor(f);
                gm4Var.b.setColor(f2);
                gm4Var.d = f3;
                gm4Var.e = f4;
                gm4Var.invalidate();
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
        af6 af6Var = new af6((byte) 6, context, this);
        this.d = af6Var;
        this.fragmentView = af6Var;
        this.h = new rk8(this, context, 1);
        this.n = new rk8(this, context, 0);
        bk8 bk8Var = new bk8(this, context, this.resourceProvider);
        this.e = bk8Var;
        bk8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, tzg.e(-1, -2, 55));
        zt1 zt1Var = new zt1((byte) 5, context, this);
        this.M = zt1Var;
        zt1Var.setAdapter(new xq2(this, (byte) 4));
        af6Var.addView(this.M, tzg.e(-1, -1, 119));
        z71 z71Var = new z71(getResourceProvider(), context, true);
        this.U = z71Var;
        z71Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final yk8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yk8 yk8Var = this.b;
                switch (b) {
                    case 0:
                        yk8Var.J0();
                        return;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, (byte) 1));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout2.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        return;
                }
            }
        });
        this.S.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.S.addView(this.U, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        eo0 c = this.I.c(frameLayout2, null, false);
        c.q(r1g.j(this.resourceProvider));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        frameLayout2.setBackground(c);
        m6h.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, tzg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(this.K.c(this.T, null, false));
        no0Var.b(an.M(40.0f), true);
        no0Var.K = 220;
        this.T.setBackground(no0Var);
        rk8 N0 = N0();
        z71 z71Var2 = this.U;
        if (z71Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            ti4 ti4Var = N0.e;
            z71Var2.i((CharSequence) ti4Var.b, false, true);
            this.U.g((SpannableStringBuilder) ti4Var.c, false);
        }
        af6Var.addView(this.T, tzg.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        af6Var.addView(frameLayout4, tzg.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            gm4 gm4Var = new gm4(context);
            this.Q = gm4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743195;
            }
            String M0 = qo6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743196;
            }
            gm4Var.setTabs(M0, qo6.M0(i2, null));
            this.Q.r = new wj8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, tzg.e(-1, 40, 17));
        } else {
            i5b i5bVar = new i5b(context);
            this.R = i5bVar;
            i5bVar.l(qo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            qsd.W(this.R, ord.u8, getResourceProvider());
            this.R.setTypeface(an.o());
            this.P.addView(this.R, tzg.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        bk8 bk8Var2 = this.e;
        if (bk8Var2 != null) {
            bk8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                an.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = ord.o8;
        qsd.R(imageView2, ord.d0(getThemedColor(i3), 1, -1), null, qsd.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final yk8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yk8 yk8Var = this.b;
                switch (b) {
                    case 0:
                        yk8Var.J0();
                        return;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, (byte) 1));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout22.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        return;
                }
            }
        });
        m6h.a(this.N);
        this.P.addView(this.N, tzg.e(54, 54, 19));
        qj9 qj9Var = new qj9(2131624252, an.M(28.0f), an.M(28.0f), true, null);
        this.X = qj9Var;
        qj9Var.h = true;
        if (!this.W) {
            qj9Var.L(0);
            this.X.I(0);
        } else {
            qj9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = ord.v0(null, ord.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        qsd.R(this.O, ord.d0(getThemedColor(i3), 1, -1), null, qsd.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final yk8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yk8 yk8Var = this.b;
                switch (b) {
                    case 0:
                        yk8Var.J0();
                        return;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, (byte) 1));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout22.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        return;
                }
            }
        });
        this.P.addView(this.O, tzg.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        bk8 bk8Var3 = this.e;
        bk8Var3.getClass();
        bk8Var3.a = ord.u0(ord.U6, bk8Var3.b);
        bk8Var3.a();
        bk8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        ak8 ak8Var = new ak8(this, (byte) 0);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view, ak8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == e38.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == e38.M3) {
                this.h.d();
                this.n.d();
            } else if (i == e38.L3) {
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
    public final zz3 getEdgeToEdgeSupportMode() {
        return zz3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 12), ord.X5, ord.A6, ord.t6, ord.c6, ord.U6, ord.v6, ord.j7, ord.Z5, ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        bk8 bk8Var = this.e;
        if (bk8Var == null) {
            return super.isLightStatusBar();
        }
        if (gr2.h(bk8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752359;
                } else {
                    i = 2131743194;
                }
                String M0 = qo6.M0(i, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743193;
                }
                dfVar.X = qo6.M0(i2, null);
                alertDialog$Builder.g(qo6.M0(2131751292, null), new ak8(this, (byte) 1));
                alertDialog$Builder.j(qo6.M0(2131754169, null), new ak8(this, (byte) 2));
                showDialog(dfVar);
                qsd.X((TextView) dfVar.d(-2), ord.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.o5);
        getNotificationCenter().n(this, e38.M3);
        getNotificationCenter().n(this, e38.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(krd krdVar) {
        this.s = krdVar;
    }
}
