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
public final class wa8 extends e implements ut7 {
    public final n35 E;
    public final nm0 F;
    public final n35 G;
    public final nm0 H;
    public e I;
    public os1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public bh4 N;
    public tta O;
    public FrameLayout P;
    public FrameLayout Q;
    public g61 R;
    public pa8 S;
    public boolean T;
    public d99 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ni1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final o4b b;
    public boolean b0;
    public final o4b c;
    public uu5 c0;
    public p66 d;
    public final qf9 d0;
    public y98 e;
    public final qf9 e0;
    public final int f;
    public pa8 h;
    public pa8 n;
    public boolean r;
    public nvb s;
    public final SparseIntArray w;
    public final j87 x;
    public final j87 y;

    public wa8() {
        super(null);
        this.f = ul.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = svb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = uu5.e;
        qf9 qf9Var = new qf9(0, false);
        this.d0 = qf9Var;
        qf9 qf9Var2 = new qf9(0, false);
        this.e0 = qf9Var2;
        n35 n35Var = new n35();
        this.E = n35Var;
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        this.F = nm0Var;
        n35 n35Var2 = new n35();
        this.G = n35Var2;
        nm0 nm0Var2 = new nm0(n35Var2, n35Var2, n35Var2);
        this.H = nm0Var2;
        nm0Var.g = qf9Var;
        nm0Var.f = qf9Var2;
        nm0Var2.g = qf9Var;
        nm0Var2.f = qf9Var2;
        this.a = false;
        x4b.v(this.currentAccount, false).U();
        o4b o4bVar = new o4b(this.currentAccount, 0L, false);
        this.b = o4bVar;
        o4bVar.g(8, false);
        o4bVar.a();
        o4b o4bVar2 = new o4b(this.currentAccount, 0L, false);
        this.c = o4bVar2;
        o4bVar2.g(8, false);
        o4bVar2.f = true;
        o4bVar2.a();
        this.resourceProvider = new ud(this, (byte) 3);
        this.x = new j87(0, false, false, this.resourceProvider);
        this.y = new j87(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public static int z0(int i) {
        boolean z;
        float f;
        if (ul.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return svb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.A0():void");
    }

    public final void B0() {
        dk dkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new tr8((e) this, 23, true));
            return;
        }
        pa8 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        pa8 pa8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == pa8Var) {
                pa8Var = this.n;
            }
            pa8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            t98 t98Var = new t98(this, (byte) 1);
            long e = uic.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                dkVar = dk.b;
            } else {
                dkVar = dk.a;
            }
            x4b.u(this.currentAccount, dkVar).E(tL_starGiftUnique2, e, null, true, new v98(this, dkVar, tL_starGiftUnique2, e, t98Var));
            return;
        }
        if (F0 == pa8Var) {
            pa8Var = this.n;
        }
        if (pa8Var.J != null) {
            pa8Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(svb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((lm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((lm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (ul.B(getThemedColor(svb.d6)) > 0.72d) {
            themedColor = qo2.f(0.085f, getThemedColor(svb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(svb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        n35 n35Var = this.G;
        if (n35Var.b != themedColor) {
            n35Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((lm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final pa8 F0() {
        os1 os1Var = this.J;
        if (os1Var != null && os1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(dk dkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, t98 t98Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        p1b p1bVar = new p1b(dkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        r1b r1bVar = new r1b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, p1bVar, this.currentAccount, j, ez6.m(tL_starGiftUnique.num, ',', sb), false, new w98(this, zArr, tL_starGiftUnique, j, t98Var, (byte) 0));
        r1bVar.h.setOnDismissListener(new vf(zArr, t98Var, (byte) 13));
        r1bVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, t98 t98Var, p1b p1bVar, p11 p11Var) {
        zArr[0] = true;
        p11Var.d();
        x4b.u(this.currentAccount, p1bVar.a).f(p1bVar.b, tL_starGiftUnique, j, null, true, new ff7(p11Var, t98Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.I0():void");
    }

    public final void J0() {
        tta ttaVar = this.O;
        if (ttaVar != null) {
            ttaVar.setTextColor(getThemedColor(svb.A8));
        }
        this.h.g();
        this.n.g();
        y98 y98Var = this.e;
        if (y98Var != null) {
            y98Var.a = svb.w0(svb.a7, y98Var.b);
            y98Var.a();
            y98Var.invalidate();
        }
        K0();
        C0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void K0() {
        float positionAnimated;
        if (this.e != null) {
            D0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                os1 os1Var = this.J;
                if (os1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = os1Var.getPositionAnimated();
                }
                float a = t1f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                bh4 bh4Var = this.N;
                int f = qo2.f(a, tabsViewBackgroundColor, getThemedColor(svb.d6));
                int f2 = qo2.f(a, -1, getThemedColor(svb.a7));
                int f3 = qo2.f(a, -1, getThemedColor(svb.z6));
                int f4 = qo2.f(a, tabsViewBackgroundColor, getThemedColor(svb.G6));
                bh4Var.a.setColor(f);
                bh4Var.b.setColor(f2);
                bh4Var.d = f3;
                bh4Var.e = f4;
                bh4Var.invalidate();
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
        p66 p66Var = new p66((byte) 6, context, this);
        this.d = p66Var;
        this.fragmentView = p66Var;
        this.h = new pa8(this, context, 1);
        this.n = new pa8(this, context, 0);
        y98 y98Var = new y98(this, context, this.resourceProvider);
        this.e = y98Var;
        y98Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, n0f.e(-1, -2, 55));
        os1 os1Var = new os1((byte) 5, context, this);
        this.J = os1Var;
        os1Var.setAdapter(new ho2(this, (byte) 4));
        p66Var.addView(this.J, n0f.e(-1, -1, 119));
        g61 g61Var = new g61(getResourceProvider(), context, true);
        this.R = g61Var;
        g61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final wa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wa8 wa8Var = this.b;
                switch (b) {
                    case 0:
                        wa8Var.B0();
                        return;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, (byte) 1));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout2.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        return;
                }
            }
        });
        this.P.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.P.addView(this.R, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        lm0 c = this.F.c(frameLayout2, null, false);
        c.q(c2e.j(this.resourceProvider));
        c.s(ul.M(28.0f));
        c.r(ul.M(5.0f));
        frameLayout2.setBackground(c);
        b7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, n0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        um0 um0Var = new um0(this.H.c(this.Q, null, false));
        um0Var.b(ul.M(40.0f), true);
        um0Var.H = 220;
        this.Q.setBackground(um0Var);
        pa8 F0 = F0();
        g61 g61Var2 = this.R;
        if (g61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            xp4 xp4Var = F0.e;
            g61Var2.i((CharSequence) xp4Var.b, false, true);
            this.R.g((SpannableStringBuilder) xp4Var.c, false);
        }
        p66Var.addView(this.Q, n0f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        p66Var.addView(frameLayout4, n0f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            bh4 bh4Var = new bh4(context);
            this.N = bh4Var;
            if (z) {
                i = 2131752395;
            } else {
                i = 2131743343;
            }
            String M0 = fg6.M0(i, null);
            if (z) {
                i2 = 2131752396;
            } else {
                i2 = 2131743344;
            }
            bh4Var.setTabs(M0, fg6.M0(i2, null));
            this.N.r = new t98(this, (byte) 0);
            K0();
            this.M.addView(this.N, n0f.e(-1, 40, 17));
        } else {
            tta ttaVar = new tta(context);
            this.O = ttaVar;
            ttaVar.l(fg6.M0(2131752394, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            qwb.W(this.O, svb.A8, getResourceProvider());
            this.O.setTypeface(ul.o());
            this.M.addView(this.O, n0f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        y98 y98Var2 = this.e;
        if (y98Var2 != null) {
            y98Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                ul.m3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = svb.u8;
        qwb.R(imageView2, svb.f0(getThemedColor(i3), 1, -1), null, qwb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final wa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wa8 wa8Var = this.b;
                switch (b) {
                    case 0:
                        wa8Var.B0();
                        return;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, (byte) 1));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout22.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        return;
                }
            }
        });
        b7f.a(this.K);
        this.M.addView(this.K, n0f.e(54, 54, 19));
        d99 d99Var = new d99(2131624238, ul.M(28.0f), ul.M(28.0f), true, null);
        this.U = d99Var;
        d99Var.h = true;
        if (!this.T) {
            d99Var.L(0);
            this.U.I(0);
        } else {
            d99Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int x0 = svb.x0(null, svb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        qwb.R(this.L, svb.f0(getThemedColor(i3), 1, -1), null, qwb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final wa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wa8 wa8Var = this.b;
                switch (b) {
                    case 0:
                        wa8Var.B0();
                        return;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, (byte) 1));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout22.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        return;
                }
            }
        });
        this.M.addView(this.L, n0f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        y98 y98Var3 = this.e;
        y98Var3.getClass();
        y98Var3.a = svb.w0(svb.a7, y98Var3.b);
        y98Var3.a();
        y98Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        x98 x98Var = new x98(this, (byte) 0);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view, x98Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yt7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == yt7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == yt7.I3) {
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
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 12), svb.d6, svb.G6, svb.z6, svb.i6, svb.a7, svb.B6, svb.p7, svb.f6, svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        y98 y98Var = this.e;
        if (y98Var == null) {
            return super.isLightStatusBar();
        }
        if (qo2.h(y98Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752393;
                } else {
                    i = 2131743342;
                }
                String M0 = fg6.M0(i, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                if (z2) {
                    i2 = 2131752392;
                } else {
                    i2 = 2131743341;
                }
                wdVar.U = fg6.M0(i2, null);
                alertDialog$Builder.g(fg6.M0(2131751327, null), new x98(this, (byte) 1));
                alertDialog$Builder.j(fg6.M0(2131754201, null), new x98(this, (byte) 2));
                showDialog(wdVar);
                qwb.X((TextView) wdVar.f(-2), svb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.J3);
        getNotificationCenter().n(this, yt7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(nvb nvbVar) {
        this.s = nvbVar;
    }
}
