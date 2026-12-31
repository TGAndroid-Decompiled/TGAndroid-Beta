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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class w98 extends e implements ss7 {
    public final g45 H;
    public final en0 I;
    public final g45 J;
    public final en0 K;
    public e L;
    public tr1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public kg4 Q;
    public kpa R;
    public FrameLayout S;
    public FrameLayout T;
    public k61 U;
    public o98 V;
    public boolean W;
    public a79 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final c0b b;
    public ei1 b0;
    public final c0b c;
    public float c0;
    public ju5 d;
    public ValueAnimator d0;
    public a98 e;
    public boolean e0;
    public final int f;
    public ut5 f0;
    public final ed9 g0;
    public o98 h;
    public final ed9 h0;
    public o98 n;
    public boolean r;
    public wue s;
    public final SparseIntArray w;
    public final c77 x;
    public final c77 y;

    public w98() {
        super(null);
        this.f = pm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = ave.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = ut5.e;
        ed9 ed9Var = new ed9(0, false);
        this.g0 = ed9Var;
        ed9 ed9Var2 = new ed9(0, false);
        this.h0 = ed9Var2;
        g45 g45Var = new g45();
        this.H = g45Var;
        en0 en0Var = new en0(g45Var, g45Var, g45Var);
        this.I = en0Var;
        g45 g45Var2 = new g45();
        this.J = g45Var2;
        en0 en0Var2 = new en0(g45Var2, g45Var2, g45Var2);
        this.K = en0Var2;
        en0Var.g = ed9Var;
        en0Var.f = ed9Var2;
        en0Var2.g = ed9Var;
        en0Var2.f = ed9Var2;
        this.a = false;
        l0b.v(this.currentAccount, false).U();
        c0b c0bVar = new c0b(this.currentAccount, 0L, false);
        this.b = c0bVar;
        c0bVar.g(8, false);
        c0bVar.a();
        c0b c0bVar2 = new c0b(this.currentAccount, 0L, false);
        this.c = c0bVar2;
        c0bVar2.g(8, false);
        c0bVar2.f = true;
        c0bVar2.a();
        this.resourceProvider = new xe(this, (byte) 3);
        this.x = new c77(0, false, false, this.resourceProvider);
        this.y = new c77(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        boolean z;
        float f;
        if (pm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return ave.a(0.5f, f, i);
    }

    public static boolean M0(rwb rwbVar, twb twbVar) {
        boolean z;
        if (twbVar == rwbVar) {
            return true;
        }
        if (twbVar != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = rwbVar instanceof twb;
        if (z == z2 && twbVar != null && z2 && ((twb) rwbVar).collectible_id == twbVar.collectible_id) {
            return true;
        }
        return false;
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w98.I0():void");
    }

    public final void J0() {
        xk xkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new gq8((e) this, 23, true));
            return;
        }
        o98 N0 = N0();
        nxc nxcVar = N0.M;
        o98 o98Var = this.h;
        if (nxcVar != null) {
            if (N0 == o98Var) {
                o98Var = this.n;
            }
            o98Var.c();
            this.r = true;
            this.U.setLoading(true);
            nxc nxcVar2 = N0.M;
            v88 v88Var = new v88(this, (byte) 1);
            long e = zhf.h(this.currentAccount).e();
            if (nxcVar2.resale_ton_only) {
                xkVar = xk.b;
            } else {
                xkVar = xk.a;
            }
            l0b.u(this.currentAccount, xkVar).E(nxcVar2, e, null, true, new x88(this, xkVar, nxcVar2, e, v88Var));
            return;
        }
        if (N0 == o98Var) {
            o98Var = this.n;
        }
        if (o98Var.M != null) {
            o98Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(ave.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((cn0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((cn0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (pm.B(getThemedColor(ave.X5)) > 0.72d) {
            themedColor = en2.f(0.085f, getThemedColor(ave.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(ave.U6);
        }
        this.d.setBackgroundColor(themedColor);
        g45 g45Var = this.J;
        if (g45Var.b != themedColor) {
            g45Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((cn0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final o98 N0() {
        tr1 tr1Var = this.M;
        if (tr1Var != null && tr1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(xk xkVar, nxc nxcVar, long j, v88 v88Var, jqd jqdVar) {
        if (jqdVar == null) {
            return;
        }
        dxa dxaVar = new dxa(xkVar, jqdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(nxcVar.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        exa exaVar = new exa(getParentActivity(), this.resourceProvider, nxcVar, dxaVar, this.currentAccount, j, zo6.m(nxcVar.num, ',', sb), false, new y88(this, zArr, nxcVar, j, v88Var, (byte) 0));
        exaVar.h.setOnDismissListener(new ah(zArr, v88Var, (byte) 13));
        exaVar.b();
    }

    public final void P0(boolean[] zArr, nxc nxcVar, long j, v88 v88Var, dxa dxaVar, t11 t11Var) {
        zArr[0] = true;
        t11Var.d();
        l0b.u(this.currentAccount, dxaVar.a).f(dxaVar.b, nxcVar, j, null, true, new cd7(t11Var, v88Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w98.Q0():void");
    }

    public final void R0() {
        kpa kpaVar = this.R;
        if (kpaVar != null) {
            kpaVar.setTextColor(getThemedColor(ave.u8));
        }
        this.h.g();
        this.n.g();
        a98 a98Var = this.e;
        if (a98Var != null) {
            a98Var.a = ave.u0(ave.U6, a98Var.b);
            a98Var.a();
            a98Var.invalidate();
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
                tr1 tr1Var = this.M;
                if (tr1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = tr1Var.getPositionAnimated();
                }
                float a = o3i.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                kg4 kg4Var = this.Q;
                int f = en2.f(a, tabsViewBackgroundColor, getThemedColor(ave.X5));
                int f2 = en2.f(a, -1, getThemedColor(ave.U6));
                int f3 = en2.f(a, -1, getThemedColor(ave.t6));
                int f4 = en2.f(a, tabsViewBackgroundColor, getThemedColor(ave.A6));
                kg4Var.a.setColor(f);
                kg4Var.b.setColor(f2);
                kg4Var.d = f3;
                kg4Var.e = f4;
                kg4Var.invalidate();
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
        ju5 ju5Var = new ju5((byte) 9, context, this);
        this.d = ju5Var;
        this.fragmentView = ju5Var;
        this.h = new o98(this, context, 1);
        this.n = new o98(this, context, 0);
        a98 a98Var = new a98(this, context, this.resourceProvider);
        this.e = a98Var;
        a98Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, g2i.e(-1, -2, 55));
        tr1 tr1Var = new tr1((byte) 6, context, this);
        this.M = tr1Var;
        tr1Var.setAdapter(new vm2(this, (byte) 4));
        ju5Var.addView(this.M, g2i.e(-1, -1, 119));
        k61 k61Var = new k61(getResourceProvider(), context, true);
        this.U = k61Var;
        k61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final w98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w98 w98Var = this.b;
                switch (b) {
                    case 0:
                        w98Var.J0();
                        return;
                    case 1:
                        if (w98Var.onBackPressed(true)) {
                            w98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        w98 w98Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) w98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        w98Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        w98Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        w98Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ei1 ei1Var = new ei1(w98Var2, w98Var2.getParentActivity(), canvas, (w98Var2.O.getMeasuredWidth() / 2.0f) + f, (w98Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        w98Var2.b0 = ei1Var;
                        ei1Var.setOnTouchListener(new n42((byte) 13));
                        w98Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        w98Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fi1(w98Var2, (byte) 1));
                        w98Var2.d0.addListener(new eu7(w98Var2, (byte) 8));
                        w98Var2.d0.setDuration(400L);
                        w98Var2.d0.setInterpolator(dv3.e);
                        w98Var2.d0.start();
                        frameLayout2.addView(w98Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new sr7(w98Var2, (byte) 22));
                        return;
                }
            }
        });
        this.S.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.S.addView(this.U, g2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        cn0 c = this.I.c(frameLayout2, null, false);
        c.q(u3h.j(this.resourceProvider));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        frameLayout2.setBackground(c);
        u8i.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, g2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ln0 ln0Var = new ln0(this.K.c(this.T, null, false));
        ln0Var.b(pm.M(40.0f), true);
        ln0Var.K = 220;
        this.T.setBackground(ln0Var);
        o98 N0 = N0();
        k61 k61Var2 = this.U;
        if (k61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            nw3 nw3Var = N0.e;
            k61Var2.i((CharSequence) nw3Var.b, false, true);
            this.U.g((SpannableStringBuilder) nw3Var.c, false);
        }
        ju5Var.addView(this.T, g2i.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        ju5Var.addView(frameLayout4, g2i.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            kg4 kg4Var = new kg4(context);
            this.Q = kg4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743159;
            }
            String M0 = rf6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743160;
            }
            kg4Var.setTabs(M0, rf6.M0(i2, null));
            this.Q.r = new v88(this, (byte) 0);
            S0();
            this.P.addView(this.Q, g2i.e(-1, 40, 17));
        } else {
            kpa kpaVar = new kpa(context);
            this.R = kpaVar;
            kpaVar.l(rf6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            bwe.W(this.R, ave.u8, getResourceProvider());
            this.R.setTypeface(pm.o());
            this.P.addView(this.R, g2i.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        a98 a98Var2 = this.e;
        if (a98Var2 != null) {
            a98Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                pm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = ave.o8;
        bwe.R(imageView2, ave.d0(getThemedColor(i3), 1, -1), null, bwe.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final w98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w98 w98Var = this.b;
                switch (b) {
                    case 0:
                        w98Var.J0();
                        return;
                    case 1:
                        if (w98Var.onBackPressed(true)) {
                            w98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        w98 w98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) w98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        w98Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        w98Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        w98Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ei1 ei1Var = new ei1(w98Var2, w98Var2.getParentActivity(), canvas, (w98Var2.O.getMeasuredWidth() / 2.0f) + f, (w98Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        w98Var2.b0 = ei1Var;
                        ei1Var.setOnTouchListener(new n42((byte) 13));
                        w98Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        w98Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fi1(w98Var2, (byte) 1));
                        w98Var2.d0.addListener(new eu7(w98Var2, (byte) 8));
                        w98Var2.d0.setDuration(400L);
                        w98Var2.d0.setInterpolator(dv3.e);
                        w98Var2.d0.start();
                        frameLayout22.addView(w98Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new sr7(w98Var2, (byte) 22));
                        return;
                }
            }
        });
        u8i.a(this.N);
        this.P.addView(this.N, g2i.e(54, 54, 19));
        a79 a79Var = new a79(2131624252, pm.M(28.0f), pm.M(28.0f), true, null);
        this.X = a79Var;
        a79Var.h = true;
        if (!this.W) {
            a79Var.L(0);
            this.X.I(0);
        } else {
            a79Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = ave.v0(null, ave.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        bwe.R(this.O, ave.d0(getThemedColor(i3), 1, -1), null, bwe.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final w98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w98 w98Var = this.b;
                switch (b) {
                    case 0:
                        w98Var.J0();
                        return;
                    case 1:
                        if (w98Var.onBackPressed(true)) {
                            w98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        w98 w98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) w98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        w98Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        w98Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        w98Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ei1 ei1Var = new ei1(w98Var2, w98Var2.getParentActivity(), canvas, (w98Var2.O.getMeasuredWidth() / 2.0f) + f, (w98Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        w98Var2.b0 = ei1Var;
                        ei1Var.setOnTouchListener(new n42((byte) 13));
                        w98Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        w98Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fi1(w98Var2, (byte) 1));
                        w98Var2.d0.addListener(new eu7(w98Var2, (byte) 8));
                        w98Var2.d0.setDuration(400L);
                        w98Var2.d0.setInterpolator(dv3.e);
                        w98Var2.d0.start();
                        frameLayout22.addView(w98Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new sr7(w98Var2, (byte) 22));
                        return;
                }
            }
        });
        this.P.addView(this.O, g2i.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        a98 a98Var3 = this.e;
        a98Var3.getClass();
        a98Var3.a = ave.u0(ave.U6, a98Var3.b);
        a98Var3.a();
        a98Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        z88 z88Var = new z88(this, (byte) 0);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view, z88Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ws7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ws7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == ws7.L3) {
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
    public final jv3 getEdgeToEdgeSupportMode() {
        return jv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 12), ave.X5, ave.A6, ave.t6, ave.c6, ave.U6, ave.v6, ave.j7, ave.Z5, ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        a98 a98Var = this.e;
        if (a98Var == null) {
            return super.isLightStatusBar();
        }
        if (en2.h(a98Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743158;
                }
                String M0 = rf6.M0(i, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743157;
                }
                bfVar.X = rf6.M0(i2, null);
                alertDialog$Builder.g(rf6.M0(2131751292, null), new z88(this, (byte) 1));
                alertDialog$Builder.j(rf6.M0(2131754169, null), new z88(this, (byte) 2));
                showDialog(bfVar);
                bwe.X((TextView) bfVar.d(-2), ave.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w98.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.M3);
        getNotificationCenter().n(this, ws7.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(wue wueVar) {
        this.s = wueVar;
    }
}
