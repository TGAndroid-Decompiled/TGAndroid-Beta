package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vx0 extends Dialog implements nt7, cz0 {
    public static final HashSet b1 = new HashSet();
    public static final dta c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public vs0 D0;
    public final nx0 E;
    public boolean E0;
    public final tx0 F;
    public wy0 F0;
    public final hvb G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public int I;
    public float I0;
    public long J;
    public boolean J0;
    public long K;
    public boolean K0;
    public long L;
    public int L0;
    public int M;
    public svb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public ny5 P0;
    public final Paint Q;
    public jq0 Q0;
    public final Paint R;
    public boolean R0;
    public int S;
    public float S0;
    public int T;
    public ValueAnimator T0;
    public boolean U;
    public ValueAnimator U0;
    public final Paint V;
    public boolean V0;
    public boolean W;
    public ValueAnimator W0;
    public boolean X;
    public boolean X0;
    public final sx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public pw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public s7 b0;
    public float c;
    public vq0 c0;
    public axa d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ux0 f;
    public boolean f0;
    public boolean g0;
    public final Rect h;
    public float h0;
    public float i0;
    public boolean j0;
    public int k0;
    public int l0;
    public Activity m0;
    public final Rect n;
    public final rx0 n0;
    public final wq0 o0;
    public u31 p0;
    public iq0 q0;
    public int r;
    public final FrameLayout r0;
    public final xy0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final n58 u0;
    public final uw0 v0;
    public final ty0 w;
    public int w0;
    public final mx0 x;
    public m7d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        dta dtaVar = new dta(new pn0((byte) 8), new pn0((byte) 9));
        dtaVar.c = 100.0f;
        c1 = dtaVar;
        d1 = 0;
    }

    public vx0(Context context, hvb hvbVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        xy0 xy0Var;
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        this.r = 0;
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint();
        this.Q = paint2;
        this.R = new Paint(1);
        this.V = new Paint(1);
        this.v0 = new uw0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = hvbVar;
        int w0 = lvb.w0(null, lvb.zj, false);
        this.b = w0;
        this.a = w0;
        mx0 mx0Var = new mx0((byte) 0, context, this);
        this.x = mx0Var;
        mx0Var.setAllowFullSizeSwipe(true);
        mx0Var.setShouldWaitWebViewScroll(true);
        int i = lvb.d6;
        nx0 nx0Var = new nx0(this, context, hvbVar, lvb.v0(i, hvbVar), (byte) 0);
        this.E = nx0Var;
        nx0Var.setOnVerifiedAge(this.M0);
        nx0Var.setDelegate(new qx0(this, context, hvbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = lvb.v0(i, hvbVar);
        int v0 = lvb.v0(lvb.a7, hvbVar);
        this.T = v0;
        pl.q3(this, v0, false, null);
        ux0 ux0Var = new ux0(this, context);
        this.f = ux0Var;
        ux0Var.setDelegate(new ww0(this, (byte) 0));
        FrameLayout.LayoutParams e = j0f.e(-1, -1, 49);
        this.y = e;
        ux0Var.addView(mx0Var, e);
        rx0 rx0Var = new rx0(this, getContext(), hvbVar);
        this.n0 = rx0Var;
        rx0Var.setOnButtonClickListener(new xw0(this, (byte) 0));
        rx0Var.setOnResizeListener(new uw0(this, (byte) 3));
        ux0Var.addView(rx0Var, j0f.e(-1, -2, 81));
        wq0 wq0Var = new wq0(getContext());
        this.o0 = wq0Var;
        wq0Var.setAlpha(0.0f);
        wq0Var.setVisibility(8);
        if (!kh7.s1(this.I).n4.Q1.f && tla.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = mx0Var.getRenderNode();
        } else {
            obj = null;
        }
        wq0Var.setParentRenderNode(obj);
        ux0Var.addView(wq0Var, j0f.e(-1, -1, 119));
        wq0Var.setOnCloseClickListener(new uw0(this, (byte) 4));
        wq0Var.setOnCollapseClickListener(new uw0(this, (byte) 5));
        wq0Var.setOnMenuClickListener(new uw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = j0f.e(-1, 200, 55);
        this.s0 = e2;
        ux0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231243).mutate();
        ?? aVar = new a(context, hvbVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231275);
        F();
        aVar.setActionBarMenuOnItemClick(new fx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = j0f.e(-1, -2, 49);
        this.Z = e3;
        ux0Var.addView((View) aVar, e3);
        ?? l32Var = new l32(context, hvbVar);
        this.F = l32Var;
        ux0Var.addView((View) l32Var, j0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        nx0Var.setWebViewProgressListener(new tw(this, (byte) 1));
        mx0Var.addView(nx0Var, j0f.c(-1.0f, -1));
        mx0Var.setScrollListener(new uw0(this, (byte) 7));
        mx0Var.setScrollEndListener(new uw0(this, (byte) 8));
        mx0Var.setDelegate(new vw0(this));
        mx0Var.setIsKeyboardVisible(new vw0(this));
        n58 n58Var = new n58(context);
        this.u0 = n58Var;
        ux0Var.addView(n58Var, j0f.c(-1.0f, -1));
        setContentView(ux0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            xy0Var = launchActivity.O();
        } else {
            xy0Var = null;
        }
        this.s = xy0Var;
        if (xy0Var != null) {
            ts0 ts0Var = new ts0(ux0Var, (byte) 4);
            uw0 uw0Var = new uw0(this, (byte) 2);
            xy0Var.J.add(ts0Var);
            xy0Var.K.add(uw0Var);
            this.w = new ty0(xy0Var);
        }
    }

    public static void f(vx0 vx0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot3 = tL_attachMenuBot2;
                if (tL_attachMenuBot3.bot_id == j) {
                    tL_attachMenuBot = tL_attachMenuBot3;
                    break;
                }
            } else {
                tL_attachMenuBot = null;
                break;
            }
        }
        if (tL_attachMenuBot == null) {
            return;
        }
        String a0 = ag6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = ag6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(ag6.M0(2131747505, null), new of(i, j, tL_attachMenuBot, runnable));
        xq8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(hvb hvbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = lvb.v(-16777216, lvb.v0(lvb.h5, hvbVar));
            gkc gkcVar = new gkc() {
                @Override
                public final Object a(Object obj) {
                    int v2 = lvb.v(v, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(v2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", gkcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.d6, hvbVar))));
            int i = lvb.a7;
            jSONObject.put("secondary_bg_color", gkcVar.a(Integer.valueOf(lvb.v0(i, hvbVar))));
            jSONObject.put("text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.G6, hvbVar))));
            jSONObject.put("hint_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.H6, hvbVar))));
            jSONObject.put("link_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.J6, hvbVar))));
            jSONObject.put("button_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.Fi, hvbVar))));
            jSONObject.put("button_text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.Ji, hvbVar))));
            jSONObject.put("header_bg_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.s8, hvbVar))));
            jSONObject.put("accent_text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.q6, hvbVar))));
            jSONObject.put("section_header_text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.L6, hvbVar))));
            jSONObject.put("subtitle_text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.z6, hvbVar))));
            jSONObject.put("destructive_text_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.p7, hvbVar))));
            jSONObject.put("section_separator_color", gkcVar.a(Integer.valueOf(lvb.v0(lvb.d7, hvbVar))));
            jSONObject.put("bottom_bar_bg_color", gkcVar.a(Integer.valueOf(lvb.v0(i, hvbVar))));
            return jSONObject;
        } catch (Exception e) {
            ef4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.R;
        int color = paint.getColor();
        boolean z2 = true;
        this.X = true;
        ValueAnimator valueAnimator = this.U0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.U0 = duration;
            duration.setInterpolator(j63.f);
            this.U0.addUpdateListener(new sw0(this, color, i, (byte) 0));
            this.U0.addListener(new qn(this, i, (byte) 1));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        pw pwVar = this.Z0;
        if (pwVar != null) {
            if (pl.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            pwVar.b(z2, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            mx0 mx0Var = this.x;
            if (mx0Var != null) {
                mx0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        int currentActionBarHeight;
        float f5;
        Point point;
        Object obj;
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        int i = 0;
        if (z3 && !kh7.s1(this.I).n4.Q1.f && tla.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wq0 wq0Var = this.o0;
        if (wq0Var != null) {
            f00 f00Var = wq0Var.b0;
            pl.r(f00Var);
            wq0Var.N = z;
            if (!z2) {
                wq0Var.O.f(z, true);
            }
            wq0Var.invalidate();
            if (z) {
                pl.f3(f00Var, 2500L);
            }
            wq0 wq0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            wq0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (pl.Q1() && !pl.E && !pl.P1()) {
                int i2 = pl.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -pl.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -pl.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + pl.m) - pl.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + pl.m;
            mx0 mx0Var = this.x;
            axa axaVar = mx0Var.w;
            if (axaVar != null) {
                axaVar.d();
            }
            axa axaVar2 = mx0Var.H;
            if (axaVar2 != null) {
                axaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            mx0 mx0Var2 = this.x;
            if (z) {
                mx0Var2.setTopActionBarOffsetY(-pl.M(24.0f));
            } else {
                mx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - pl.M(24.0f));
            }
            this.x.c();
            this.x.invalidate();
            this.i0 = 0.0f;
            if (z) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            this.h0 = f5;
            this.Y.setAlpha(1.0f - f5);
            this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
            this.x.setTranslationY(pl.T1(f4, f6, this.i0));
            this.x.setTranslationX(pl.T1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(pl.T1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new ix0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new jx0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(j63.h);
            this.W0.start();
            return;
        }
        this.j0 = false;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.h0 = f;
        this.i0 = 0.0f;
        I();
        L();
        sx0 sx0Var = this.Y;
        if (z) {
            i = 8;
        }
        sx0Var.setVisibility(i);
        this.Y.setAlpha(1.0f - this.h0);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.n0.setTranslationX(0.0f);
        this.o0.setAlpha(this.h0);
        this.E.setViewPortHeightOffset(0.0f);
        this.E.l(true, true);
        H();
    }

    public final void D(int i, boolean z) {
        this.J0 = false;
        int i2 = this.T;
        rx0 rx0Var = this.n0;
        Paint paint = rx0Var.a;
        rx0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            rx0Var.d.a(i, true);
            this.T = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new sw0(this, i2, i, (byte) 1));
            duration.addListener(new kx0(this, i2, i, (byte) 0));
            duration.start();
        }
        pl.q3(this, this.T, false, null);
    }

    public final void E(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.S0;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (Math.abs(f2 - f) < 0.01f) {
            return;
        }
        float f4 = this.S0;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.T0 = ofFloat;
        ofFloat.addListener(new z7((byte) 8, this, z));
        this.T0.addUpdateListener(new tw0(this, (byte) 0));
        this.T0.setInterpolator(j63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = lvb.G6;
            hvb hvbVar = this.G;
            int v0 = lvb.v0(i, hvbVar);
            sx0 sx0Var = this.Y;
            sx0Var.setTitleColor(v0);
            sx0Var.L(lvb.v0(i, hvbVar), false);
            sx0Var.K(lvb.v0(lvb.u8, hvbVar), false);
            sx0Var.M(lvb.v0(lvb.G8, hvbVar), false);
            sx0Var.N(lvb.v0(lvb.E8, hvbVar), false, false);
            sx0Var.N(lvb.v0(lvb.F8, hvbVar), true, false);
            sx0Var.O(lvb.v0(lvb.I5, hvbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        u31 u31Var;
        boolean z;
        kq0 c = kq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        jq0 jq0Var = c.f;
        boolean z2 = true;
        if (jq0Var == null) {
            u31 u31Var2 = this.p0;
            if (u31Var2 != null) {
                u31Var2.b();
                this.p0 = null;
            }
        } else if ((jq0Var.c() && !jq0Var.l) || jq0Var.k) {
            if (this.Q0 != jq0Var && (u31Var = this.p0) != null) {
                u31Var.b();
                this.p0 = null;
            }
            u31 u31Var3 = this.p0;
            if (u31Var3 == null || !u31Var3.m) {
                this.Q0 = jq0Var;
                iq0 iq0Var = new iq0(getContext(), this.G);
                this.q0 = iq0Var;
                u31 f = u31.f(this.r0, iq0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(jq0Var)) {
                this.p0 = null;
            }
            jq0Var.k = false;
            jq0Var.l = true;
        } else {
            iq0 iq0Var2 = this.q0;
            if (iq0Var2 != null) {
                this.Q0 = jq0Var;
                if (iq0Var2.g(jq0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            b8 b8Var = (b8) entry.getValue();
            jq0 jq0Var2 = (jq0) entry.getKey();
            b8Var.setText(jq0Var2.c);
            if (!jq0Var2.c()) {
                b8Var.setSubtext(pl.j0(jq0Var2.g, false, false));
            } else {
                Pair b = jq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    b8Var.setSubtext(pl.j0(((Long) obj).longValue(), false, false) + " / " + pl.j0(((Long) b.second).longValue(), false, false));
                } else {
                    b8Var.setSubtext(pl.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (jq0Var2.c()) {
                b8Var.setRightIcon(2131232104);
                b8Var.b.setPadding(0, 0, pl.M(32.0f), 0);
            } else if (jq0Var2.i) {
                b8Var.setVisibility(8);
            } else {
                b8Var.setRightIcon(0);
                b8Var.b.setPadding(0, 0, 0, 0);
            }
            b8Var.setOnClickListener(new t(this, jq0Var2, (byte) 25));
        }
        vq0 vq0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((jq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (vq0Var.e != z) {
            vq0Var.e = z;
            vq0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((jq0) obj3).c()) {
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        iq0 iq0Var = this.q0;
        if (iq0Var == null) {
            return;
        }
        if (this.f0) {
            iq0Var.setArrow(pl.W1(this.h0, pl.M(24.0f), pl.M(26.0f)));
        } else if (this.c > 0.5f) {
            iq0Var.setArrow(pl.M(24.0f));
        } else {
            iq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        wq0 wq0Var = this.o0;
        Rect rect = this.n;
        wq0Var.setInsets(rect);
        boolean z = this.f0;
        nx0 nx0Var = this.E;
        ux0 ux0Var = this.f;
        rx0 rx0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (rx0Var != null && rx0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (rx0Var != null && rx0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = pl.M(46.0f);
            nx0Var.N(rect2, false);
            nx0Var.M(M, false);
            ux0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            nx0Var.N(new Rect(0, 0, 0, 0), false);
            nx0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            xy0 xy0Var = this.s;
            if (xy0Var != null) {
                i = xy0Var.I;
            } else {
                i = 0;
            }
            ux0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = pl.M(24.0f);
        boolean z2 = this.f0;
        if (!z2) {
            i2 = 0;
        } else {
            i2 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams = this.Z;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = 0;
        if (!z2) {
            i3 = 0;
        } else {
            i3 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams2 = this.s0;
        layoutParams2.leftMargin = i3;
        if (!z2) {
            i4 = 0;
        } else {
            i4 = rect.right;
        }
        layoutParams2.rightMargin = i4;
        boolean z3 = this.j0;
        mx0 mx0Var = this.x;
        if (!z3) {
            mx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                mx0Var.setTopActionBarOffsetY(-pl.M(24.0f));
            } else {
                mx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + pl.m) - pl.M(24.0f));
            }
            mx0Var.setSwipeOffsetAnimationDisallowed(false);
            mx0Var.c();
            mx0Var.invalidate();
            mx0Var.requestLayout();
        }
        if (mx0Var != null) {
            mx0Var.setFullSize(p());
        }
        rx0Var.requestLayout();
        ux0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        wq0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (pl.Q1() || mo2.h(lvb.w0(null, lvb.d6, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        ux0 ux0Var = this.f;
        int systemUiVisibility = ux0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        ux0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        lw0 webView;
        nx0 nx0Var = this.E;
        if (nx0Var == null || (webView = nx0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.R.getColor());
    }

    public final void L() {
        int i;
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT <= 28) {
                i = 1024;
            } else {
                i = 512;
            }
            boolean z = this.f0;
            ux0 ux0Var = this.f;
            if (z) {
                attributes.flags |= i;
                rx0 rx0Var = this.n0;
                if ((rx0Var == null || rx0Var.getTotalHeight() <= 0) && !ux0Var.r0) {
                    ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final wy0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        wy0 wy0Var = new wy0();
        wy0Var.q = this.S;
        wy0Var.p = this.w0;
        wy0Var.n = this.W;
        wy0Var.o = this.X;
        wy0Var.r = this.R.getColor();
        wy0Var.a = this.x0;
        boolean z4 = false;
        nx0 nx0Var = this.E;
        if (nx0Var != null && nx0Var.O) {
            z = true;
        } else {
            z = false;
        }
        wy0Var.t = z;
        wy0Var.D = lvb.I.o();
        lw0 lw0Var = null;
        if (nx0Var != null) {
            str = nx0Var.getUrlLoaded();
        } else {
            str = null;
        }
        wy0Var.x = str;
        if (nx0Var != null && nx0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wy0Var.e = z2;
        if (nx0Var != null) {
            str2 = nx0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        wy0Var.f = str2;
        mx0 mx0Var = this.x;
        if ((mx0Var == null || mx0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        wy0Var.j = z3;
        wy0Var.z = this.f0;
        wy0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        wy0Var.B = booleanValue;
        if (mx0Var != null) {
            f = mx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        wy0Var.k = f;
        wy0Var.C = this.C0;
        wy0Var.u = this.y0;
        wy0Var.y = this.t0;
        wy0Var.v = this.d0;
        if (mx0Var == null || mx0Var.N) {
            z4 = true;
        }
        wy0Var.l = z4;
        wy0Var.w = this.n0.e;
        wy0Var.s = this.T;
        vs0 vs0Var = this.D0;
        if (vs0Var != null) {
            vs0Var.b();
        }
        wy0Var.K = this.D0;
        if (nx0Var != null) {
            lw0Var = nx0Var.getWebView();
        }
        if (lw0Var != null) {
            nx0Var.J();
            wy0Var.b = lw0Var;
            wy0Var.d = nx0Var.getBotProxy();
            wy0Var.g = lw0Var.getWidth();
            wy0Var.h = lw0Var.getHeight();
            lw0Var.onPause();
        }
        boolean z5 = this.X0;
        wy0Var.G = z5;
        if (z5) {
            wy0Var.H = this.Y0;
        }
        wy0Var.L = this.E0;
        this.F0 = wy0Var;
        return wy0Var;
    }

    @Override
    public final dz0 mo10d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == rt7.s4) {
            this.f.invalidate();
            this.E.n.b(lvb.v0(lvb.d6, this.G), 153);
            F();
            J();
        } else if (i == rt7.N3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return mo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = lvb.I.o();
            int i6 = botappsettings.flags;
            if (o) {
                i = 4;
            } else {
                i = 2;
            }
            if ((i & i6) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (o) {
                i2 = 16;
            } else {
                i2 = 8;
            }
            if ((i6 & i2) != 0) {
                if (o) {
                    i5 = botappsettings.header_dark_color;
                } else {
                    i5 = botappsettings.header_color;
                }
                y(i5 | (-16777216), true, z);
            }
            if (z2) {
                if (o) {
                    i3 = botappsettings.background_dark_color;
                } else {
                    i3 = botappsettings.background_color;
                }
                A(i3 | (-16777216), z);
                if (o) {
                    i4 = botappsettings.background_dark_color;
                } else {
                    i4 = botappsettings.background_color;
                }
                D(i4 | (-16777216), z);
            }
        }
    }

    public final void h() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        ux0 ux0Var = this.f;
        if (ux0Var != null) {
            ux0Var.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.Z0 == null) {
            pw pwVar = new pw(getContext());
            this.Z0 = pwVar;
            this.x.addView(pwVar, j0f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new zw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            pl.V3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(ry0 ry0Var) {
        return false;
    }

    public final void m(boolean z) {
        int i;
        int i2;
        LaunchActivity launchActivity;
        if (this.e0) {
            return;
        }
        if (this.M0 != null) {
            z = false;
        }
        this.e0 = true;
        E(false);
        pl.r(this.v0);
        rt7.f(this.I).n(this, rt7.B1);
        rt7.f(this.I).n(this, rt7.N3);
        rt7.e().n(this, rt7.s4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            axa axaVar = this.d;
            if (axaVar != null) {
                axaVar.m.i = 0.0d;
                axaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            rx0 rx0Var = this.n0;
            if (rx0Var != null) {
                rx0Var.animate().translationY(rx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(j63.h).start();
            }
            this.E.f();
            mx0 mx0Var = this.x;
            int height = mx0Var.getHeight();
            if (rx0Var != null) {
                i = rx0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int R = this.f.R() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = pl.M(200.0f);
            } else {
                i2 = 0;
            }
            mx0Var.e(R + i2, true, new uw0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        if (ownerActivity == null) {
            return pl.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        m7d m7dVar = this.x0;
        if (m7dVar != null && m7dVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            axa axaVar = new axa(this, c1);
            bxa bxaVar = new bxa();
            bxaVar.b(1200.0f);
            bxaVar.a(1.0f);
            axaVar.m = bxaVar;
            this.d = axaVar;
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.u0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (this.E.A()) {
        } else {
            m(true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        rx0 rx0Var;
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(2131755178);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i2 = attributes.flags;
        int i3 = i2 & (-3);
        attributes.flags = i3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        boolean z = true;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ux0 ux0Var = this.f;
        ux0Var.setFitsSystemWindows(true);
        ux0Var.setSystemUiVisibility(1792);
        ux0Var.setOnApplyWindowInsetsListener(new cx0(this, (byte) 0));
        if (this.f0 && ((rx0Var = this.n0) == null || rx0Var.getTotalHeight() <= 0)) {
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() | 2);
        } else {
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (mo2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            pl.k3(this, z);
        }
        rt7.e().b(this, rt7.s4);
        rt7.f(this.I).b(this, rt7.N3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        axa axaVar = this.d;
        if (axaVar != null) {
            axaVar.d();
            this.d = null;
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.u0);
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.u0);
        }
    }

    public final boolean p() {
        if (!this.f0) {
            Boolean bool = this.B0;
            if (bool == null) {
                if (!this.A0) {
                    return false;
                }
                return true;
            } else if (!bool.booleanValue()) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final void q() {
        if (!this.R0) {
            super.dismiss();
            this.R0 = true;
        }
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        int i;
        WindowInsets windowInsets3;
        qad qadVar = tad.h(view, windowInsets).a;
        nu5 f = qadVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        nu5 f2 = qadVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = pl.X(getContext());
            if (X != null && X.getWindow() != null) {
                windowInsets3 = X.getWindow().getDecorView().getRootWindowInsets();
            } else {
                windowInsets3 = null;
            }
            if (windowInsets3 != null) {
                rect.set(Math.max(rect.left, windowInsets3.getStableInsetLeft()), Math.max(rect.top, windowInsets3.getStableInsetTop()), Math.max(rect.right, windowInsets3.getStableInsetRight()), Math.max(rect.bottom, windowInsets3.getStableInsetBottom()));
            }
        }
        if (i2 <= 29) {
            int i3 = rect.top;
            Context context = getContext();
            Typeface typeface = pl.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = qadVar.f(8).d;
        if (i4 > rect.bottom && i4 > pl.M(20.0f)) {
            this.r = i4;
        } else {
            this.r = 0;
        }
        I();
        if (i2 >= 30) {
            windowInsets2 = WindowInsets.CONSUMED;
            return windowInsets2;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    @Override
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        if (this.x0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.x0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.B0 = null;
            TLObject tLObject = this.x0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.L = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.B0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.G0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.g0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.G0) {
                sw6 d0 = sw6.d0(this.I);
                long j = this.x0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    if (d0.getUserConfig().H != 0) {
                        i = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().H);
                    } else {
                        i = 60;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= d0.m1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.m1.get(i2);
                        if (tL_topPeer2.peer.user_id == j) {
                            tL_topPeer = tL_topPeer2;
                            break;
                        }
                        i2++;
                    }
                    if (tL_topPeer == null) {
                        tL_topPeer = new TLRPC.TL_topPeer();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_topPeer.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        d0.m1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(i / d0.getMessagesController().U2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new nd6((byte) 5));
                    if (d0.m1.size() > 20) {
                        tg4.w(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new kv6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(rt7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            pl.f3(this.v0, max);
            mx0 mx0Var = this.x;
            if (mx0Var != null) {
                mx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        E(true);
        ux0 ux0Var = this.f;
        ux0Var.setAlpha(0.0f);
        ux0Var.addOnLayoutChangeListener(new hx0(this, (byte) 0));
        super.show();
        this.R0 = false;
        b1.add(this);
    }

    public final void t(boolean z) {
        if (this.E0 == z) {
            return;
        }
        this.E0 = z;
        if (this.a1) {
            int i = d1;
            if (z) {
                d1 = i + 1;
            } else {
                d1 = i - 1;
            }
        }
        if (d1 > 0) {
            pl.f2(n());
        } else {
            pl.M3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User X1 = kh7.s1(this.I).X1(Long.valueOf(this.J));
            if (X1 != null) {
                str = ix2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = str;
            qdVar.U = ag6.M0(2131752890, null);
            alertDialog$Builder.j(ag6.M0(2131752889, null), new vw0(this));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
            ((TextView) qdVar.c(-1)).setTextColor(lvb.v0(lvb.q7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx0.w():void");
    }

    public final void x(e eVar, m7d m7dVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        sx0 sx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.x0 = m7dVar;
        int i = m7dVar.a;
        this.I = i;
        this.K = m7dVar.b;
        this.J = m7dVar.c;
        this.M = m7dVar.h;
        this.N = m7dVar.i;
        String str = m7dVar.e;
        this.O = str;
        if (m7dVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = kh7.s1(i).X1(Long.valueOf(this.J));
            charSequence = bjc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pl.M(20.0f));
            charSequence = ux3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        sx0 sx0Var2 = this.Y;
        sx0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = kh7.s1(this.I).Y1(this.J);
        }
        hvb hvbVar = this.G;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232825).mutate();
            jwb.x(sx0Var2.getTitleTextView(), this.N0, lvb.Fi, hvbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            sx0Var2.getTitleTextView().setDrawablePadding(pl.M(2.0f));
            sx0Var2.getTitleTextView().i(new nk5(this, (byte) 2));
        }
        wq0 wq0Var = this.o0;
        if (wq0Var != null) {
            if (z) {
                r = m7dVar.e;
            } else {
                r = bjc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            wq0Var.U = new asb(r, 13.0f, pl.o());
            if (!z6) {
                wq0Var.V = null;
                wq0Var.W = null;
            } else {
                wq0Var.V = wq0Var.getContext().getResources().getDrawable(2131232823).mutate();
                wq0Var.W = wq0Var.getContext().getResources().getDrawable(2131232824).mutate();
            }
        } else {
            b = 2;
        }
        r6 w = sx0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                r6Var = w;
                sx0Var = sx0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                w = r6Var;
                sx0Var2 = sx0Var;
            } else {
                r6Var = w;
                sx0Var = sx0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.G0 && !z) {
            if (Y1 != null) {
                TL_bots.BotInfo botInfo = Y1.bot_info;
                if (botInfo != null && (botappsettings = botInfo.app_settings) != null) {
                    z4 = false;
                    g(botappsettings, false);
                } else {
                    z4 = false;
                }
                z5 = true;
            } else {
                z4 = false;
                z5 = true;
                kh7.s1(this.I).f3(X1, 0, true, new xw0(this, (byte) 1));
            }
            if (m7dVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(2131296494, 2131230874);
        } else {
            r6Var2 = r6Var;
        }
        vq0 vq0Var = new vq0(getContext());
        this.c0 = vq0Var;
        s7 d = r6Var2.d(0, vq0Var);
        this.b0 = d;
        d.setOnClickListener(new zw0(this, (byte) 1));
        sx0Var.setActionBarMenuOnItemClick(new fx0(this, (byte) 0));
        JSONObject u = u(hvbVar, false);
        nx0 nx0Var = this.E;
        nx0Var.setBotUser(X1);
        if (!z) {
            nx0Var.p(this.I, this.J);
            TLRPC.User user2 = m7dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                sw6.d0(this.I);
                if (!sw6.B0(sw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = kh7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        ze4.H(this.I);
                        if (!ze4.L(user2.photo.photo_small, null, true, true).exists()) {
                            sw6.d0(this.I).n1(lr5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (m7dVar.q != null) {
            s();
            return;
        }
        int i3 = m7dVar.g;
        int i4 = rt7.B1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = kh7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = kh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = m7dVar.o;
                tL_messages_requestWebView.fullscreen = m7dVar.p;
                String str2 = m7dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    kea.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = kh7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = kh7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new rw0(this, (byte) 4));
                rt7.f(this.I).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((m7dVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = kh7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((m7dVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = m7dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = m7dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(m7dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = m7dVar.f;
                }
                if (!TextUtils.isEmpty(m7dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = m7dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new rw0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = kh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = kh7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = m7dVar.o;
                tL_messages_requestWebView2.fullscreen = m7dVar.p;
                tL_messages_requestWebView2.url = m7dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new rw0(this, b));
                rt7.f(this.I).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = m7dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = m7dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    if (bw1Var.h() != null) {
                        n1 = kh7.n1(bw1Var.h());
                    } else {
                        n1 = kh7.l1(bw1Var.e);
                    }
                } else {
                    n1 = kh7.n1(m7dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = m7dVar.o;
                tL_messages_requestAppWebView.fullscreen = m7dVar.p;
                if (!TextUtils.isEmpty(m7dVar.l)) {
                    tL_messages_requestAppWebView.start_param = m7dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new rw0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = kh7.s1(this.I).o1(m7dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar;
                    if (bw1Var2.h() != null) {
                        j1 = kh7.n1(bw1Var2.h());
                    } else {
                        j1 = kh7.l1(bw1Var2.e);
                    }
                } else {
                    j1 = kh7.s1(this.I).j1(m7dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = m7dVar.o;
                tL_messages_requestMainWebView.fullscreen = m7dVar.p;
                if (!TextUtils.isEmpty(m7dVar.l)) {
                    tL_messages_requestMainWebView.start_param = m7dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new rw0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = m7dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new qc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    nx0Var.q(this.I, m7dVar.f, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        final int i3 = this.S;
        lvb.a(0.35f, -0.1f, i);
        final qw0 qw0Var = new qw0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = qw0Var.a;
        hvb hvbVar = this.G;
        qw0Var.c(sparseIntArray, i2, hvbVar);
        this.W = z;
        if (mo2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        qw0Var.c(qw0Var.b, i4, hvbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = mo2.f(floatValue, i3, i);
                    vx0 vx0Var = vx0.this;
                    vx0Var.S = f;
                    vx0Var.h();
                    ux0 ux0Var = vx0Var.f;
                    ux0Var.invalidate();
                    sx0 sx0Var = vx0Var.Y;
                    sx0Var.setBackgroundColor(vx0Var.S);
                    qw0 qw0Var2 = qw0Var;
                    qw0Var2.b(sx0Var, floatValue);
                    vx0Var.a = qw0Var2.a(lvb.zj);
                    ux0Var.invalidate();
                }
            });
            duration.addListener(new lx0(this, i3, i, qw0Var));
            duration.start();
        } else {
            this.S = i;
            h();
            ux0 ux0Var = this.f;
            ux0Var.invalidate();
            int i5 = this.S;
            sx0 sx0Var = this.Y;
            sx0Var.setBackgroundColor(i5);
            qw0Var.b(sx0Var, 1.0f);
            this.a = qw0Var.a(lvb.zj);
            ux0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.a1 == z) {
            return;
        }
        this.a1 = z;
        boolean z2 = this.E0;
        if (z) {
            if (z2) {
                d1++;
            }
        } else if (z2) {
            d1--;
        }
        if (d1 > 0) {
            pl.f2(n());
        } else {
            pl.M3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
