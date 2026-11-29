package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class x88 extends rpa implements kp7 {
    public static final int U3 = 0;
    public final h88 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final k78 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final c40 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final qo D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final w88 E1;
    public final mn E2;
    public final c78 E3;
    public final x78 F0;
    public final eq F1;
    public final mn F2;
    public int F3;
    public io G0;
    public s88 G1;
    public float G2;
    public final c78 G3;
    public io H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public mn I0;
    public z8b I1;
    public boolean I2;
    public final ArrayList I3;
    public mn J0;
    public boolean J1;
    public boolean J2;
    public boolean J3;
    public boolean K0;
    public boolean K1;
    public boolean K2;
    public boolean K3;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final pk7 L3;
    public long M0;
    public x78 M1;
    public fi5 M2;
    public final mn M3;
    public long N0;
    public jo2 N1;
    public final og8 N2;
    public final mn N3;
    public boolean O0;
    public ix7 O1;
    public boolean O2;
    public final mn O3;
    public boolean P0;
    public jx7 P1;
    public v78 P2;
    public float P3;
    public boolean Q0;
    public yl7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public p78 R1;
    public xb R2;
    public boolean R3;
    public final c88 S0;
    public u02 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public ei5 T1;
    public r78 T2;
    public float T3;
    public final nm U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public x69 V1;
    public boolean V2;
    public final ImageReceiver W0;
    public LinearLayout W1;
    public boolean W2;
    public final ArrayList X0;
    public TextView X1;
    public boolean X2;
    public Runnable Y0;
    public TextView Y1;
    public boolean Y2;
    public final a88 Z0;
    public abb Z1;
    public boolean Z2;
    public final yw3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public y5a b1;
    public final jm0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final jm0 c2;
    public ym c3;
    public final rc0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final u88 e1;
    public int e2;
    public wm e3;
    public final bbb f1;
    public ValueAnimator f2;
    public boolean f3;
    public hof g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public x69 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public r88 j1;
    public int j2;
    public float j3;
    public TL_stories.PeerStories k1;
    public boolean k2;
    public boolean k3;
    public final ArrayList l1;
    public boolean l2;
    public float l3;
    public final ImageView m0;
    public final ArrayList m1;
    public boolean m2;
    public int m3;
    public final ImageView n0;
    public final v88 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final vp9 o1;
    public int o2;
    public int o3;
    public final t49 p0;
    public ArrayList p1;
    public final int p2;
    public c78 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final f73 r0;
    public long r1;
    public l02 r2;
    public boolean r3;
    public final xcb s0;
    public boolean s1;
    public int s2;
    public oz6 s3;
    public final x78 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public e9b u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public ei5 v0;
    public boolean v1;
    public b91 v2;
    public final lm0 v3;
    public ei5 w0;
    public boolean w1;
    public boolean w2;
    public final k15 w3;
    public ei5 x0;
    public long x1;
    public float x2;
    public final cm0 x3;
    public int y0;
    public final float y1;
    public f51 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final lfb z0;
    public int z1;
    public r z2;
    public wh1 z3;

    public x88(Context context, final lfb lfbVar, v88 v88Var, f73 f73Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        w88 w88Var = new w88(this);
        this.E1 = w88Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new mn(this);
        this.F2 = new mn(this);
        og8 og8Var = new og8();
        this.N2 = og8Var;
        this.U2 = 1.0f;
        this.E3 = new c78(this, (byte) 0);
        this.G3 = new c78(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new pk7(this, (byte) 6);
        this.M3 = new mn(this);
        this.N3 = new mn(this);
        this.O3 = new mn(this);
        this.Q3 = new Path();
        og8Var.E = new ci4(this, (byte) 22);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.C2 = obj;
        this.D2 = new qo((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        nm nmVar = new nm(this, (byte) 5);
        this.U0 = nmVar;
        nmVar.B0 = false;
        nmVar.A1 = true;
        nmVar.y = true;
        nmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.d3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.V0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.W0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        nmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new rc0((wqb) null);
        this.z0 = lfbVar;
        this.n1 = v88Var;
        this.F1 = v88Var.g;
        this.I1 = ye7.t1(aec.t0).P1();
        v88Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = f73Var;
        setClipChildren(false);
        a88 a88Var = new a88(this, context, this.S0, f73Var, lfbVar);
        this.Z0 = a88Var;
        cm0 cm0Var = new cm0(f73Var, brb.Je, 0.8f);
        this.x3 = cm0Var;
        h15 h15Var = new h15();
        h15Var.a(co2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && rha.e()) {
            k15 k15Var = new k15(h15Var);
            this.w3 = k15Var;
            k15Var.l(hm.L(8.0f));
            h15Var = k15Var;
        } else {
            this.w3 = null;
        }
        amc amcVar = new amc(this);
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        lm0Var.h = amcVar;
        lm0Var.i = this;
        this.v3 = lm0Var;
        this.b2 = lm0Var.c(this, cm0Var, false);
        jm0 c = lm0Var.c(this, cm0Var, false);
        this.c2 = c;
        c.v(hm.L(32.0f));
        c88 c88Var = new c88(this, context, v88Var, lfbVar);
        this.S0 = c88Var;
        c88Var.setClipChildren(false);
        this.a1 = new yw3(this.s2, c88Var);
        c88Var.addView(a88Var, dve.c(-1.0f, -1));
        h88 h88Var = new h88(this, getContext(), lfbVar.E, lfbVar, f73Var);
        this.A0 = h88Var;
        h88Var.b0.setOnClickListener(new d78(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(v88Var.m);
        int L = hm.L(8.0f);
        imageView.setPadding(L, L, L, L);
        imageView.setOnClickListener(new d78(this, (byte) 2));
        imageView.setContentDescription(nd6.M0(2131745155, null));
        s1f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(v88Var.n);
        imageView2.setPadding(L, L, L, L);
        x78 x78Var = new x78(this, getContext(), (byte) 1);
        this.F0 = x78Var;
        io ioVar = this.H0;
        if (ioVar != null) {
            ioVar.setCallback(x78Var);
        }
        x78Var.setWillNotDraw(false);
        x78Var.setOnClickListener(new d78(this, (byte) 3));
        x78 x78Var2 = new x78(this, getContext(), (byte) 2);
        this.t0 = x78Var2;
        io ioVar2 = this.G0;
        if (ioVar2 != null) {
            ioVar2.setCallback(x78Var2);
        }
        x78Var2.setWillNotDraw(false);
        x78Var2.setOnClickListener(new d78(this, (byte) 4));
        x78Var2.setOnLongClickListener(new v0(this, lfbVar, (byte) 3));
        e9b e9bVar = new e9b(context, v88Var);
        this.u0 = e9bVar;
        e9bVar.setPadding(L, L, L, L);
        x78Var2.addView(this.u0, dve.e(40, 40, 3));
        x78Var.addView(imageView2, dve.e(40, 40, 3));
        s1f.b(x78Var2, 0.3f, 5.0f);
        s1f.b(x78Var, 0.3f, 5.0f);
        nmVar.A1 = true;
        nmVar.p0(c88Var);
        vp9 vp9Var = new vp9(10);
        this.o1 = vp9Var;
        c88Var.setOutlineProvider(vp9Var);
        c88Var.setClipToOutline(true);
        addView(c88Var);
        u88 u88Var = new u88(context, w88Var);
        this.e1 = u88Var;
        u88Var.setOnClickListener(new View.OnClickListener(this) {
            public final x88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lfb lfbVar2 = lfbVar;
                x88 x88Var = this.b;
                switch (b) {
                    case 0:
                        if (x88Var.E1.h()) {
                            lfbVar2.T();
                            if (!lfb.D1) {
                                ye7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = x88Var.o0;
                            if (!lfb.D1) {
                                i = 2131748036;
                            } else {
                                i = 2131743472;
                            }
                            b6Var.setContentDescription(nd6.M0(i, null));
                            return;
                        }
                        x88Var.X0(true);
                        return;
                    default:
                        long j = aec.h(x88Var.s2).n;
                        long j2 = x88Var.r1;
                        if (j == j2) {
                            Bundle j3 = ow6.j(1, "type");
                            j3.putLong("dialog_id", x88Var.r1);
                            lfbVar2.L(new co6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            lfbVar2.L(ProfileActivity.S2(j2));
                            return;
                        } else {
                            lfbVar2.L(zv1.ha(j2));
                            return;
                        }
                }
            }
        });
        c88Var.addView(u88Var, dve.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.E0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, dve.r(40, 40, 5));
        linearLayout.addView(x78Var, dve.r(40, 40, 5));
        linearLayout.addView(x78Var2, dve.r(40, 40, 5));
        addView(linearLayout, dve.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(v88Var.q);
        imageView3.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        imageView3.setBackground(brb.f0(-1, 1, -1));
        imageView3.setContentDescription(nd6.M0(2131754834, null));
        c88Var.addView(imageView3, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(v88Var.r);
        imageView4.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        imageView4.setBackground(brb.f0(-1, 1, -1));
        imageView4.setContentDescription(nd6.M0(2131754803, null));
        c88Var.addView(imageView4, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new b97(lfbVar, (byte) 10));
        imageView3.setOnClickListener(new ni(this, f73Var, lfbVar, context, v88Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        c88Var.addView(b6Var, dve.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.p0 = imageView5;
        imageView5.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.q0 = imageView6;
        imageView6.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        imageView6.setImageDrawable(v88Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        xcb xcbVar = new xcb(context);
        this.s0 = xcbVar;
        xcbVar.setOnClickListener(new d78(this, (byte) 0));
        c88Var.addView(xcbVar, dve.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final x88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lfb lfbVar2 = lfbVar;
                x88 x88Var = this.b;
                switch (b) {
                    case 0:
                        if (x88Var.E1.h()) {
                            lfbVar2.T();
                            if (!lfb.D1) {
                                ye7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = x88Var.o0;
                            if (!lfb.D1) {
                                i = 2131748036;
                            } else {
                                i = 2131743472;
                            }
                            b6Var2.setContentDescription(nd6.M0(i, null));
                            return;
                        }
                        x88Var.X0(true);
                        return;
                    default:
                        long j = aec.h(x88Var.s2).n;
                        long j2 = x88Var.r1;
                        if (j == j2) {
                            Bundle j3 = ow6.j(1, "type");
                            j3.putLong("dialog_id", x88Var.r1);
                            lfbVar2.L(new co6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            lfbVar2.L(ProfileActivity.S2(j2));
                            return;
                        } else {
                            lfbVar2.L(zv1.ha(j2));
                            return;
                        }
                }
            }
        });
        this.f1 = new bbb(this, v88Var);
        c88Var.addView(h88Var, dve.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        k78 k78Var = new k78(this, context, lfbVar, lfbVar.w, view, frameLayout, lfbVar);
        this.B0 = k78Var;
        c88Var.addView(view, dve.e(-1, 200, 87));
        c88Var.addView(k78Var, dve.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        c88Var.addView(frameLayout, dve.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int L2 = hm.L(20.0f);
        int p = co2.p(-1, 100);
        b6Var.setBackground(brb.i0(L2, L2, L2, L2, 0, p, p));
        int L3 = hm.L(20.0f);
        int p2 = co2.p(-1, 100);
        imageView3.setBackground(brb.i0(L3, L3, L3, L3, 0, p2, p2));
        int L4 = hm.L(20.0f);
        int p3 = co2.p(-1, 100);
        imageView4.setBackground(brb.i0(L4, L4, L4, L4, 0, p3, p3));
        int L5 = hm.L(20.0f);
        int p4 = co2.p(-1, 100);
        imageView.setBackground(brb.i0(L5, L5, L5, L5, 0, p4, p4));
        int L6 = hm.L(20.0f);
        int p5 = co2.p(-1, 100);
        x78Var2.setBackground(brb.i0(L6, L6, L6, L6, 0, p5, p5));
        int L7 = hm.L(20.0f);
        int p6 = co2.p(-1, 100);
        x78Var.setBackground(brb.i0(L7, L7, L7, L7, 0, p6, p6));
        lpb lpbVar = h88Var.W;
        View m = lpbVar.m(context);
        hm.B2(m);
        addView(m);
        lpbVar.D = new us1(this, (byte) 2);
        lpbVar.Q(this);
    }

    public static void Q0(y8b y8bVar, ImageReceiver imageReceiver, String str) {
        if (y8bVar.s) {
            imageReceiver.Y(null, null, ep5.g(y8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(ep5.g(y8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.E2.c;
        y6a y6aVar = this.z0.x;
        if (y6aVar == null) {
            f = 0.0f;
        } else {
            f = y6aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        lfb lfbVar;
        if (!this.E1.f || (lfbVar = this.z0) == null || lfbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return lfbVar.B0.m();
    }

    public final boolean A0() {
        s8b s8bVar;
        lfb lfbVar = this.z0;
        if (lfbVar != null && (s8bVar = lfbVar.O0) != null && s8bVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean B0() {
        TLRPC.User Y1;
        if (A0() && (Y1 = ye7.t1(this.s2).Y1(Long.valueOf(this.z0.O0.d))) != null && Y1.bot && Y1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        float f;
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-hm.L(8.0f)) * this.T3;
        u88 u88Var = this.e1;
        u88Var.setTranslationY(f2);
        u88Var.setAlpha(1.0f - this.T3);
        float f3 = (-hm.L(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.T3);
        float f4 = (-hm.L(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.T3);
        float f5 = (-hm.L(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        x78 x78Var = this.M1;
        if (x78Var != null) {
            x78Var.setTranslationY(hm.L(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        xcb xcbVar = this.s0;
        if (xcbVar != null) {
            xcbVar.setTranslationY((-hm.L(8.0f)) * this.T3);
            xcbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        s88 s88Var = this.G1;
        if (s88Var == null) {
            f = 0.0f;
        } else {
            f = ((cfb) s88Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        x78 x78Var2 = this.t0;
        if (x78Var2 != null) {
            x78Var2.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        x78 x78Var3 = this.F0;
        if (x78Var3 != null) {
            x78Var3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(l79 l79Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && l79Var == null) {
            b0();
            this.I1.i0(this.r1, w88Var.a, null);
        } else if (l79Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = h79.a();
                ep5 b = ep5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, w88Var.a, l79.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, w88Var.a, l79Var);
        }
        TL_stories.StoryItem storyItem2 = w88Var.a;
        x78 x78Var = this.t0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.u0.setReaction(l79.d(reaction));
            x78Var.setContentDescription(nd6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.u0.setReaction(null);
            x78Var.setContentDescription(nd6.M0(2131754846, null));
            z2 = false;
        }
        if (this.t1 && z) {
            TL_stories.StoryItem storyItem3 = w88Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = w88Var.a.views;
            int i2 = storyViews.reactions_count;
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int i3 = i2 + i;
            storyViews.reactions_count = i3;
            if (i3 < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = w88Var.a;
        o79.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        wb6 wb6Var;
        boolean z;
        if (this.D3 == null) {
            lfb lfbVar = this.z0;
            if (lfbVar != null && (wb6Var = lfbVar.B0) != null) {
                TLRPC.GroupCall groupCall = wb6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers M1 = ye7.t1(this.s2).M1(this.r1, true);
            this.D3 = M1;
            p78 p78Var = this.R1;
            if (p78Var != null && M1 != null) {
                p78Var.M2(true);
            }
        }
    }

    public final boolean G0() {
        p78 p78Var = this.R1;
        if (p78Var == null) {
            return false;
        }
        boolean z = p78Var.o3;
        if (z) {
            p78Var.j2();
        }
        hm.d3(new c78(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        j78 j78Var;
        my0 my0Var;
        int i;
        long j2;
        ye7.f1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = aec.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = fh3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = fh3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.A3;
        j78 j78Var2 = new j78(this, (byte) 0);
        f73 f73Var = new f73();
        my0 my0Var2 = new my0(1, (wqb) f73Var, context, false);
        my0Var2.J();
        my0Var2.w0 = false;
        LinearLayout j4 = mk9.j(context, 1);
        my0Var2.O = j4;
        int[] iArr = ye7.t1(i2).U3;
        CharSequence j0 = s67.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            j78Var = j78Var2;
            my0Var = my0Var2;
            i = ((hn[]) spannable.getSpans(0, j0.length(), hn.class)).length + ((rw3[]) spannable.getSpans(0, j0.length(), rw3.class)).length;
        } else {
            j = j3;
            j78Var = j78Var2;
            my0Var = my0Var2;
            i = 0;
        }
        if (j <= 0) {
            j2 = 100;
        } else {
            j2 = j;
        }
        int max = (int) Math.max(messageMinPrice, j2);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i3 = length * 7;
            int i4 = iArr[i3];
            int[] iArr2 = iArr;
            int i5 = iArr2[i3 + 2];
            if (i <= iArr2[i3 + 3] && j0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        c61 c61Var = new c61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        hb6 hb6Var = new hb6(i2, context, true);
        LinearLayout j5 = mk9.j(context, 0);
        zd zdVar = new zd(context, nd6.M0(2131748536, null), f73Var);
        j5.addView(zdVar, dve.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        zd zdVar2 = new zd(context, nd6.M0(2131748537, null), f73Var);
        j5.addView(zdVar2, dve.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        zd zdVar3 = new zd(context, nd6.M0(2131748538, null), f73Var);
        j5.addView(zdVar3, dve.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        wh5 wh5Var = new wh5(context, f73Var, r6);
        j78 j78Var3 = j78Var;
        rfc[] rfcVarArr = {new vh5(jArr, c61Var, new do2[1], (mb6) obj, hb6Var, i2, zdVar, zdVar2, zdVar3, wh5Var, new boolean[]{true})};
        hb6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ye7.t1(i2).m4.T2.f();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i7] >= messageMinPrice) {
                if (i7 > 0 && arrayList.isEmpty() && iArr4[i7] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i8 = iArr4[i7];
                if (i8 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                }
                arrayList.add(Integer.valueOf(i8));
                if (iArr4[i7] == f) {
                    break;
                }
            }
            i7++;
            iArr3 = iArr4;
            i6 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) b10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        wh5Var.f0 = iArr5;
        wh5Var.setValue((int) jArr[0]);
        j4.addView(wh5Var, dve.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        rfcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, dve.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = brb.j5;
        TextView b = k3f.b(context, 20.0f, i10, true, f73Var);
        mk9.q(b, 17, null, 2131748533);
        j4.addView(b, dve.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = k3f.b(context, 14.0f, i10, false, f73Var);
        b2.setGravity(17);
        mk9.r(null, null, 2131748534, new Object[]{r}, b2);
        j4.addView(b2, dve.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(hb6Var, dve.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(c61Var, dve.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        my0Var.show();
        c61Var.setOnClickListener(new ey4(j78Var3, jArr, my0Var, (byte) 4));
    }

    public final void I0() {
        w88 w88Var = this.E1;
        if (w88Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = w88Var.a.id;
        tL_stories_exportStoryLink.peer = ye7.t1(this.s2).k1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.y2.u1(-1, true);
        f51 f51Var = this.y2;
        f51Var.T1 = this.r1;
        f51Var.a1();
        this.y2.V0().setText(this.R1.getFieldText());
        ((cfb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog T0 = ye7.t1(this.s2).T0(this.r1);
        if (T0 != null) {
            bundle.putInt("message_id", T0.top_message);
        }
        this.z0.L(new zv1(bundle));
    }

    public final void L0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.L0(long):void");
    }

    public final void M0() {
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if ((storyItem == null && w88Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = w88Var.f();
        boolean z = w88Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
            return;
        }
        V0();
    }

    public final void N0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.N0(android.net.Uri):void");
    }

    public final void O0(long j, boolean z) {
        int i;
        int i2;
        w88 w88Var;
        if (this.A1 != z) {
            this.A1 = z;
            t49 t49Var = this.p0;
            int i3 = 0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    lfb lfbVar = ((cfb) this.G1).d;
                    lfbVar.l1 = true;
                    lfbVar.U();
                    pk7 pk7Var = this.L3;
                    hm.r(pk7Var);
                    hm.d3(pk7Var, 100L);
                }
                L0(j);
                d1();
                t49Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                if (this.E1.a != null) {
                    fd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + w88Var.a.id + " " + w88Var.d());
                }
            } else {
                f0();
                t49Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                lfb lfbVar2 = ((cfb) this.G1).d;
                lfbVar2.I0 = false;
                lfbVar2.U();
            }
            if (this.A1) {
                i = 3;
            } else {
                i = 2;
            }
            this.U0.T(i);
            if (this.A1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.V0.T(i2);
            if (this.A1) {
                i3 = 2;
            }
            this.W0.T(i3);
            if (this.s1 || this.t1) {
                z8b z8bVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                zj6 zj6Var = z8bVar.m;
                jmc jmcVar = (jmc) zj6Var.f(j2);
                if (jmcVar == null) {
                    jmcVar = new jmc(z8bVar.a, j2, z8bVar);
                    zj6Var.k(j2, jmcVar);
                }
                jmcVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            w88 w88Var = this.E1;
            w88Var.b = null;
            w88Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        z8b z8bVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            z8bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = z8bVar.x(j);
        if (x == null) {
            x = z8bVar.y(j);
        } else {
            z = false;
        }
        z8bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        u88 u88Var = this.e1;
        if (i >= 0) {
            if (this.s1 && !z2) {
                u88Var.b.l(nd6.M0(2131745337, null), false);
                u88Var.b.i(null);
                return;
            }
            TLRPC.User Y1 = ye7.t1(this.s2).Y1(Long.valueOf(j));
            if (Y1 != null && Y1.verified) {
                Drawable mutate = getContext().getDrawable(2131232818).mutate();
                mutate.setAlpha(255);
                go2 go2Var = new go2(mutate, null);
                go2Var.x = true;
                int L = hm.L(16.0f);
                int L2 = hm.L(16.0f);
                go2Var.h = L;
                go2Var.n = L2;
                u88Var.b.i(go2Var);
            } else {
                u88Var.b.i(null);
            }
            if (Y1 != null) {
                u88Var.b.l(uw3.m(hm.A2(rw2.p(Y1)), u88Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            u88Var.b.l(null, false);
            return;
        }
        TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-j));
        fg0 fg0Var = u88Var.b;
        fg0 fg0Var2 = u88Var.b;
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        fg0Var.l(hm.A2(str), false);
        if (N0 != null && N0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232818).mutate();
            mutate2.setAlpha(255);
            go2 go2Var2 = new go2(mutate2, null);
            go2Var2.x = true;
            int L3 = hm.L(16.0f);
            int L4 = hm.L(16.0f);
            go2Var2.h = L3;
            go2Var2.n = L4;
            fg0Var2.i(go2Var2);
            return;
        }
        fg0Var2.i(null);
    }

    public final void S0(float f, float f2, y5a y5aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != y5aVar) {
            this.b1 = y5aVar;
            if (y5aVar != null) {
                ImageReceiver imageReceiver = y5aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    nm nmVar = this.U0;
                    nmVar.d0 = null;
                    nmVar.a1.setShader(null);
                    nmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        boolean z2;
        w88 w88Var = this.E1;
        if (w88Var.a != null) {
            lfb lfbVar = this.z0;
            if (lfbVar.f != null) {
                String b = w88Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    pv0 pv0Var = new pv0(this.r0, (byte) 5);
                    if (this.t1) {
                        chat = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                    }
                    if (ye7.t1(this.s2).l5() && ((!this.t1 && !nec.C(this.r1)) || de2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v78 v78Var = new v78(this, lfbVar.f.getContext(), b, b, z2, pv0Var);
                    this.P2 = v78Var;
                    v78Var.d2 = true;
                    TL_stories.StoryItem storyItem = w88Var.a;
                    storyItem.dialogId = this.r1;
                    v78Var.A2 = storyItem;
                    v78Var.n2 = new dj4(this, (byte) 24);
                    ((cfb) this.G1).h(v78Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131744471, null)), 500);
            }
        }
    }

    public final void U0() {
        c88 c88Var = this.S0;
        f73 f73Var = this.r0;
        new d41(c88Var, f73Var).t(nd6.M0(2131743456, null), f73Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        ieVar.U = nd6.M0(2131746913, null);
        ((cfb) this.G1).h(ieVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            w88 w88Var = this.E1;
            if (w88Var.a != null) {
                this.i3 = z;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(w88Var.a);
                lfb lfbVar = ((cfb) this.G1).d;
                lfbVar.p1 = z;
                lfbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.j3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.h3.setTransitionProgress(this.j3);
                    ofFloat.addUpdateListener(new g78(this, (byte) 1));
                    ofFloat.addListener(new m78(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(r53.g);
                    ofFloat.start();
                    return;
                }
                if (this.h3.getReactionsWindow() != null) {
                    this.h3.getReactionsWindow().e();
                }
                this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new n78(this, (byte) 0)).start();
            }
        }
    }

    public final void X0(boolean z) {
        int i;
        if (this.w0 == null) {
            ei5 ei5Var = new ei5(getContext(), 1);
            ei5Var.o(1.0f, -56.0f);
            this.w0 = ei5Var;
            ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
            this.S0.addView(this.w0, dve.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ei5 ei5Var2 = this.w0;
        if (z) {
            i = 2131744229;
        } else {
            i = 2131744079;
        }
        ei5Var2.u(nd6.M0(i, null));
        this.w0.w();
    }

    public final void Y0() {
        String str;
        v31 K;
        if (this.w1) {
            return;
        }
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                j66.o1(new qv0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            lfb lfbVar = this.z0;
            if (lfbVar != null) {
                lfbVar.k1 = true;
                lfbVar.U();
            }
            ye7.t1(this.s2).H0().a(this.r1, new j78(this, (byte) 1));
            return;
        }
        p78 p78Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        hm.A3(i, p78Var, null);
        xx0.APP_ERROR.a();
        if (this.r1 >= 0) {
            str = nec.r(ye7.t1(this.s2).Y1(Long.valueOf(this.r1)));
        } else {
            str = "";
        }
        boolean N3 = ye7.t1(this.s2).N3();
        f73 f73Var = this.r0;
        c88 c88Var = this.S0;
        if (N3) {
            K = new d41(c88Var, f73Var).Q(2131624211, 36, hm.S2(nd6.a0(null, null, 2131743381, str)));
        } else {
            K = new d41(c88Var, f73Var).K(2131624211, hm.S2(nd6.a0(null, null, 2131743381, str)), nd6.M0(2131743382, null), new c78(this, (byte) 11));
        }
        K.j();
    }

    public final boolean Z0(boolean z) {
        if (this.z0.R0) {
            z = !z;
        }
        int i = this.z1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.z1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.z1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        x88 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        lfb lfbVar = this.z0;
        lfbVar.getClass();
        if (j != 0 && storyItem != null) {
            lfb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        bfb bfbVar = lfbVar.o0;
        if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            v31 J = new d41(this.S0, this.r0).J(2131624029, nd6.M0(2131748205, null), nd6.M0(2131743172, null), 5000, false, new c78(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ye7.t1(this.s2).r0(this.r1, 0, null);
    }

    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.s2;
        if (i > 0) {
            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
            str = Y1.first_name;
            z = Y1.stories_hidden;
            user = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
            str = N0.title;
            z = N0.stories_hidden;
            user = N0;
        }
        hm.d3(new vt0(this, ye7.t1(this.s2), j, !z, str, user), 200L);
    }

    public final void b0() {
        e9b e9bVar = this.u0;
        e9bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new vl(e9bVar, (byte) 1)).setDuration(150L).start();
        int L = hm.L(8.0f);
        e9b e9bVar2 = new e9b(getContext(), this.n1);
        this.u0 = e9bVar2;
        e9bVar2.setPadding(L, L, L, L);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, dve.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (!ye7.t1(this.s2).l5()) {
            return;
        }
        File f = this.E1.f();
        if (f != null && f.exists()) {
            v78 v78Var = this.P2;
            if (v78Var != null) {
                v78Var.dismiss();
            }
            hm.d3(new c78(this, (byte) 8), 120L);
            return;
        }
        V0();
    }

    public final void c0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.S3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.T3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.S3 = ofFloat;
        ofFloat.addUpdateListener(new g78(this, (byte) 2));
        this.S3.addListener(new m78(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(r53.h);
        this.S3.start();
    }

    public final void c1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.c1(boolean):void");
    }

    public final void d0(Runnable runnable) {
        if (ye7.t1(this.s2).y2()) {
            i5.b(this.s2);
            return;
        }
        int i = rha.b0;
        if (i > 0 && this.a3) {
            int i2 = i - 1;
            rha.b0 = i2;
            rha.Q(i2);
            ie ieVar = new ie(0, this.r0, getContext());
            ieVar.setTitle(nd6.M0(2131744510, null));
            ieVar.m(nd6.M0(2131744511, null));
            String M0 = nd6.M0(2131746440, null);
            te teVar = new te(runnable, (byte) 15);
            ieVar.m0 = M0;
            ieVar.n0 = teVar;
            String M02 = nd6.M0(2131752538, null);
            pw7 pw7Var = new pw7((byte) 23);
            ieVar.o0 = M02;
            ieVar.p0 = pw7Var;
            ieVar.show();
            return;
        }
        runnable.run();
    }

    public final void d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.d1():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        wb6 wb6Var;
        boolean z;
        int i3 = op7.y5;
        long j = 0;
        lfb lfbVar = this.z0;
        boolean z2 = false;
        if (i != i3 && (i != op7.A5 || lfbVar.O0 != objArr[0])) {
            if (i == op7.n3) {
                c1(false);
                return;
            } else if (i == op7.l4) {
                this.A0.b0.invalidate();
                return;
            } else if (i == op7.G5) {
                h0(true);
                return;
            } else if (i == op7.c3) {
                xy n = ye7.t1(this.s2).P1().n();
                if (n != null && n.a(this.s2, 1) && this.G1 != null) {
                    qv0 qv0Var = new qv0(this, (byte) 9);
                    Context W = hm.W(getContext());
                    if (W == null) {
                        W = LaunchActivity.H1;
                    }
                    ((cfb) this.G1).h(new j66(n.b(), this.s2, null, W, qv0Var));
                    return;
                }
                return;
            } else if (i == op7.j3) {
                TL_account.RequirementToContact Q2 = ye7.t1(this.s2).Q2(this.r1);
                if (this.r1 >= 0 && !aec.h(this.s2).p() && (Q2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.v1 != z || this.x1 != fh3.j(Q2)) {
                    this.v1 = z;
                    this.x1 = fh3.j(Q2);
                    c1(false);
                    h0(true);
                    return;
                }
                return;
            } else if (i == op7.T) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                    c1(false);
                    return;
                }
                return;
            } else if (i == op7.F2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (lfbVar != null && (wb6Var = lfbVar.B0) != null && wb6Var.j() == longValue) {
                    c1(false);
                    p78 p78Var = this.R1;
                    if (p78Var != null) {
                        p78Var.P(true);
                        this.R1.M2(true);
                        h0(true);
                    }
                    k78 k78Var = this.B0;
                    if (k78Var != null) {
                        wb6 wb6Var2 = k78Var.Q;
                        if (wb6Var2 != null) {
                            j = wb6Var2.m();
                        }
                        if (k78Var.I != j) {
                            k78Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == op7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            } else {
                return;
            }
        }
        s88 s88Var = this.G1;
        if (s88Var == null || !((cfb) s88Var).d.H0) {
            if (this.A1) {
                h1();
                if (this.q1 == 0) {
                    if (!this.u2) {
                        this.u2 = true;
                        ((cfb) this.G1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.z1;
                ArrayList arrayList = this.l1;
                int size = arrayList.size();
                ArrayList arrayList2 = this.m1;
                if (i4 >= arrayList2.size() + size) {
                    this.z1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                c1(false);
                if (this.s1 || this.t1) {
                    i1(true);
                }
            }
            TL_stories.PeerStories peerStories = lfbVar.Q0;
            if (peerStories != null) {
                this.I1.U(peerStories, true);
            } else {
                long j2 = this.r1;
                if (j2 != 0) {
                    z8b z8bVar = this.I1;
                    TL_stories.PeerStories x = z8bVar.x(j2);
                    if (x == null) {
                        x = z8bVar.y(j2);
                        z2 = true;
                    }
                    z8bVar.U(x, z2);
                }
            }
            a8 a8Var = this.i1;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.I1.L(this.r1) && this.E1.e && !rha.b()) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                animate.alpha(f).start();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sx1 sx1Var;
        Canvas canvas2;
        io ioVar;
        io ioVar2;
        j1();
        if (this.t1 && (ioVar2 = this.G0) != null) {
            ioVar2.setBounds(0, 0, getMeasuredWidth(), hm.L(40.0f));
        }
        if (this.t1 && (ioVar = this.H0) != null) {
            ioVar.setBounds(0, 0, getMeasuredWidth(), hm.L(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        x78 x78Var = this.t0;
        if (z) {
            float measuredWidth = (x78Var.getMeasuredWidth() / 2.0f) + x78Var.getX() + linearLayout.getX();
            float measuredHeight = (x78Var.getMeasuredHeight() / 2.0f) + x78Var.getY() + linearLayout.getY();
            int L = hm.L(24.0f);
            float f = L / 2.0f;
            float R1 = hm.R1(this.m3, measuredWidth - f, r53.g.getInterpolation(this.l3));
            float R12 = hm.R1(this.n3, measuredHeight - f, this.l3);
            int U1 = hm.U1(this.l3, this.o3, L);
            if (this.f3) {
                wm wmVar = this.e3;
                if (wmVar != null) {
                    float f2 = U1;
                    wmVar.setBounds((int) R1, (int) R12, (int) (R1 + f2), (int) (R12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = U1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(R1, R12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (x78Var.getMeasuredWidth() / 2.0f) + x78Var.getX() + linearLayout.getX();
            float measuredHeight2 = (x78Var.getMeasuredHeight() / 2.0f) + x78Var.getY() + linearLayout.getY();
            int L2 = hm.L(120.0f);
            if (!this.f3) {
                float f4 = L2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.b3;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.g3 = false;
                }
            } else {
                ym ymVar = this.c3;
                if (ymVar != null) {
                    float f8 = L2 / 2.0f;
                    ymVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.c3.b(canvas);
                    if (this.c3.c()) {
                        this.c3.d(this);
                        this.c3 = null;
                        this.g3 = false;
                    }
                } else {
                    this.g3 = false;
                }
            }
        }
        p78 p78Var = this.R1;
        if (p78Var != null) {
            sx1 sx1Var2 = p78Var.n2;
            sx1 sx1Var3 = p78Var.o2;
            if (p78Var.getAlpha() != 0.0f && (sx1Var = p78Var.f1) != null && sx1Var.getParent() != null && p78Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(p78Var.f1.getX() + sx1Var2.getX() + sx1Var3.getX() + p78Var.getX(), p78Var.f1.getY() + sx1Var2.getY() + sx1Var3.getY() + p78Var.getY());
                if (p78Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, p78Var.getMeasuredWidth(), p78Var.getMeasuredHeight(), (int) (p78Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                p78Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x69 x69Var;
        x69 x69Var2;
        k15 k15Var;
        float L;
        float f;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        p78 p78Var = this.R1;
        Paint paint = this.d2;
        x78 x78Var = this.t0;
        v88 v88Var = this.n1;
        if (view == p78Var) {
            float f2 = this.g2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            w88 w88Var = this.E1;
            if (i > 0 && !w88Var.f) {
                v88Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v88Var.l);
            }
            RectF rectF = v88Var.h;
            RectF rectF2 = v88Var.i;
            RectF rectF3 = v88Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + hm.L(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float L2 = hm.L(40.0f);
            if (!w88Var.f) {
                if (this.I2) {
                    L2 += hm.L(46.0f);
                }
                if (this.J2 && this.t1) {
                    L2 += hm.L(46.0f);
                }
                if (x78Var != null && x78Var.getVisibility() == 0) {
                    L2 = (L2 - hm.L(40.0f)) + x78Var.getLayoutParams().width;
                }
                L = 0.0f;
            } else {
                L = hm.L(46.0f);
                L2 = hm.L(46.0f);
                yl7 yl7Var = this.Q1;
                if (yl7Var != null && yl7Var.getVisibility() == 0) {
                    L2 += hm.L(46.0f);
                }
            }
            rectF2.set(hm.L(10.0f) + L, ((this.R1.getY() + this.R1.getMeasuredHeight()) - hm.L(5.0f)) - hm.L(38.0f), (getMeasuredWidth() - hm.L(10.0f)) - L2, (this.R1.getY() + this.R1.getMeasuredHeight()) - hm.L(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * L);
            if (this.R1.getMeasuredHeight() > hm.L(50.0f)) {
                f = ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - hm.L(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.R1.getEditField().setTranslationY(te4.A(1.0f, this.g2, -hm.L(2.0f), f));
            float L3 = hm.L(50.0f) / 2.0f;
            hm.X1(rectF2, v88Var.h, this.g2, rectF3);
            jm0 jm0Var = this.b2;
            if (jm0Var != null) {
                jm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jm0Var.s(L3);
                jm0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                jm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, L3, L3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (p78Var != null && p78Var.W0(view)) {
            float L4 = hm.L(30.0f);
            RectF rectF4 = v88Var.k;
            RectF rectF5 = v88Var.k;
            rectF4.set(0.0f, view.getY() + hm.L(1.0f), getWidth(), hm.L(20.0f) + getHeight());
            this.Q3.rewind();
            this.Q3.addRoundRect(rectF5, L4, L4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q3);
            jm0 jm0Var2 = this.c2;
            if (jm0Var2 != null) {
                jm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                jm0Var2.t(L4, L4, L4, L4);
                jm0Var2.setAlpha(255);
                jm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, L4, L4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.V1 && this.R1 != null) {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-x69Var.getMeasuredHeight())) - hm.L(18.0f));
            } else {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (x78Var.getY() + (-(x69Var2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - hm.L(18.0f));
                } else {
                    c88 c88Var = this.S0;
                    if (view == c88Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k15Var = this.w3) != null && !k15Var.r) {
                        RecordingCanvas i2 = k15Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(co2.f(0.2f, -16777216, -1));
                        i2.translate(c88Var.getX(), c88Var.getY());
                        view.draw(i2);
                        k15Var.j();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.u2 = false;
        this.L2 = true;
        this.r3 = false;
        this.t1 = false;
        this.u1 = false;
        long j = this.r1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        u88 u88Var = this.e1;
        rc0 rc0Var = this.d1;
        if (i4 >= 0) {
            if (j == aec.h(this.s2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.s1 = z5;
            TLRPC.User Y1 = ye7.t1(this.s2).Y1(Long.valueOf(this.r1));
            TL_account.RequirementToContact Q2 = ye7.t1(this.s2).Q2(this.r1);
            if (!aec.h(this.s2).p() && (Q2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.v1 = z6;
            this.x1 = fh3.j(Q2);
            rc0Var.q(Y1);
            u88Var.a.getImageReceiver().U(Y1, rc0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (!this.I1.g(j)) {
                boolean z7 = f21.a;
            } else {
                this.r3 = true;
            }
            TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
            boolean V = de2.V(N0);
            this.u1 = !V;
            if (!V && ye7.t1(this.s2).O0(-this.r1) == null) {
                nh7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.u1 && !de2.q(N0)) {
                z = true;
            } else {
                z = false;
            }
            this.v1 = z;
            this.x1 = ye7.t1(this.s2).N1(this.r1);
            rc0Var.p(N0);
            u88Var.a.getImageReceiver().U(N0, rc0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            z8b z8bVar = this.I1;
            long j2 = this.r1;
            zj6 zj6Var = z8bVar.m;
            jmc jmcVar = (jmc) zj6Var.f(j2);
            if (jmcVar == null) {
                jmcVar = new jmc(z8bVar.a, j2, z8bVar);
                zj6Var.k(j2, jmcVar);
            }
            jmcVar.b(true);
        }
        h1();
        this.z1 = i;
        if (i < 0) {
            this.z1 = 0;
        }
        this.M0 = 0L;
        this.O0 = false;
        this.y3 = null;
        this.z3 = null;
        boolean z8 = this.t1;
        c88 c88Var = this.S0;
        lfb lfbVar = this.z0;
        int i5 = 8;
        w88 w88Var = this.E1;
        if (z8) {
            r0();
            if (this.R1 == null && (this.u1 || w88Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat N02 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                p78 p78Var = this.R1;
                if (w88Var.f || (!A0() && this.u1 && (de2.q(N02) || de2.s0(N02)))) {
                    i5 = 0;
                }
                p78Var.setVisibility(i5);
                p78 p78Var2 = this.R1;
                boolean z9 = w88Var.f;
                v0(true);
                p78Var2.W1(z9);
                p78 p78Var3 = this.R1;
                if (w88Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                p78Var3.d2(z4, true);
                gv3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = w88Var.a;
                lfbVar.getClass();
                editField.setText(lfb.x(j3, storyItem));
                this.R1.O1(this.s2, this.r1);
                this.R1.G2(N02, null);
            }
            io ioVar = this.G0;
            f73 f73Var = this.r0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.G0 = ioVar2;
                x78 x78Var = this.t0;
                ioVar2.setCallback(x78Var);
                this.G0.u(f73Var.h(brb.G6));
                this.G0.w(hm.L(14.0f));
                this.I0 = new mn(x78Var);
            }
            x78 x78Var2 = this.F0;
            if (x78Var2 != null && this.H0 == null) {
                io ioVar3 = new io(false, false, false);
                this.H0 = ioVar3;
                ioVar3.setCallback(x78Var2);
                this.H0.u(f73Var.h(brb.G6));
                this.H0.w(hm.L(14.0f));
                this.J0 = new mn(x78Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            c88Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z10 = w88Var.f;
            x78 x78Var3 = this.M1;
            if (z10) {
                x78Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                x78Var3.setVisibility(0);
                p78 p78Var4 = this.R1;
                if (p78Var4 != null) {
                    p78Var4.setVisibility(8);
                }
            }
            p78 p78Var5 = this.R1;
            if (p78Var5 != null) {
                boolean z11 = w88Var.f;
                v0(true);
                p78Var5.W1(z11);
                p78 p78Var6 = this.R1;
                if (w88Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p78Var6.d2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lfbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (lfbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lfbVar.P0 < ((Integer) b10.g(1, this.p1)).intValue()) {
                            indexOf = this.p1.size() - 1;
                        }
                    }
                    this.z1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.m1.isEmpty();
                    ArrayList arrayList2 = this.l1;
                    if (!isEmpty) {
                        this.z1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.I1.f.get(this.r1)) {
                                this.z1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            c1(false);
            c88Var.invalidate();
            invalidate();
        } else {
            if (this.R1 == null) {
                l0();
            }
            if (this.v1 && this.W1 == null) {
                p0();
            }
            if (this.W1 != null) {
                if (this.v1 || this.w1) {
                    e1();
                }
                LinearLayout linearLayout = this.W1;
                if ((this.v1 && !w88Var.f) || this.w1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            abb abbVar = this.Z1;
            if (abbVar != null) {
                abbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            p78 p78Var7 = this.R1;
            if (p78Var7 != null) {
                if (!A0() && !nec.C(this.r1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                p78Var7.setVisibility(i2);
                p78 p78Var8 = this.R1;
                boolean z12 = w88Var.f;
                v0(true);
                p78Var8.W1(z12);
                p78 p78Var9 = this.R1;
                if (w88Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p78Var9.d2(z2, true);
                gv3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = w88Var.a;
                lfbVar.getClass();
                editField2.setText(lfb.x(j4, storyItem2));
                this.R1.O1(this.s2, this.r1);
                TLRPC.UserFull Z1 = ye7.t1(this.s2).Z1(this.r1);
                if (Z1 != null) {
                    this.R1.G2(null, Z1);
                } else {
                    ye7.t1(this.s2).g3(ye7.t1(this.s2).Y1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            x78 x78Var4 = this.M1;
            if (x78Var4 != null) {
                x78Var4.setVisibility(8);
            }
            c88Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        int i;
        boolean z = this.w1;
        TextView textView = this.X1;
        if (z) {
            if (textView != null) {
                textView.setText(nd6.M0(2131748545, null));
            }
            TextView textView2 = this.Y1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.u1) {
                i = 2131744287;
            } else {
                i = 2131744115;
            }
            textView.setText(nd6.M0(i, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(nd6.M0(2131744114, null));
        }
    }

    public final void f0() {
        h88 h88Var = this.A0;
        if (h88Var.W.w()) {
            h88Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        lfb lfbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((y8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lfbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(lfbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (lfbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lfbVar.P0 < ((Integer) b10.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = lfbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !lfbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.l1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.k1.max_read_id) {
                        this.z1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.z1 == -1) {
            this.z1 = 0;
        }
    }

    public final void g0() {
        if (this.A1) {
            ((cfb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var != null && this.s3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(lfb.B1 - 0.2f) < 0.05f) {
                    this.t3.setSubtext(nd6.M0(2131743194, null));
                } else if (Math.abs(lfb.B1 - 0.5f) < 0.05f) {
                    this.t3.setSubtext(nd6.M0(2131743196, null));
                } else if (Math.abs(lfb.B1 - 1.0f) < 0.05f) {
                    this.t3.setSubtext(nd6.M0(2131743197, null));
                } else if (Math.abs(lfb.B1 - 1.5f) < 0.05f) {
                    this.t3.setSubtext(nd6.M0(2131743198, null));
                } else {
                    int i = (Math.abs(lfb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(lfb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.t3;
                    if (i < 0) {
                        a8Var2.setSubtext(nd6.M0(2131743195, null));
                    } else {
                        a8Var2.setSubtext(nd6.a0(null, null, 2131743199, ura.a(lfb.B1).concat("x")));
                    }
                }
            }
            this.s3.A0(z, lfb.B1);
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.p1;
    }

    public long getCurrentPeer() {
        return this.r1;
    }

    public int getListPosition() {
        return this.B1;
    }

    public Bitmap getPlayingBitmap() {
        c88 c88Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(c88Var.getWidth(), c88Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public z8b getStoriesController() {
        return ye7.t1(this.s2).P1();
    }

    public int getStoriesCount() {
        return Math.max(this.t2, this.l1.size()) + this.m1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.l1;
    }

    public final void h0(boolean z) {
        int i;
        if (this.R1 != null && this.V2 && this.Q0) {
            c78 c78Var = this.E3;
            hm.r(c78Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.P(true);
            boolean z2 = this.v1;
            w88 w88Var = this.E1;
            if ((z2 && !w88Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.Y1(" ", z);
            } else if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.Y1(h2b.T0(nd6.a0(null, null, 2131743549, nd6.E(this.x1, ','))), z);
            } else {
                if (!w88Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.a3 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = nd6.a0(null, null, 2131744513, String.format(locale, "%02d:%02d", 99, 99));
                        this.R1.setEnabled(true);
                        int i5 = ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.R1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.R1.getEditField().getMeasuredWidth() ? 0 : -1));
                        p78 p78Var = this.R1;
                        if (i5 >= 0) {
                            String a02 = nd6.a0(null, null, 2131744513, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            p78Var.e = a02;
                            p78Var.f = format;
                            p78Var.C2(z);
                        } else {
                            p78Var.Y1(nd6.a0(null, null, 2131744514, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        hm.d3(c78Var, 1000L);
                        return;
                    }
                }
                this.a3 = false;
                this.R1.setEnabled(true);
                boolean z3 = w88Var.f;
                p78 p78Var2 = this.R1;
                if (z3) {
                    long starsPrice = p78Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    p78 p78Var3 = this.R1;
                    if (i6 > 0) {
                        p78Var3.Y1(h2b.Z0(false, nd6.a0(null, null, 2131751937, nd6.E((int) starsPrice, ',')), this.R1.r7), z);
                        do2 do2Var = this.R1.r7[0];
                        if (do2Var != null) {
                            do2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    p78Var3.Y1(nd6.M0(2131751938, null), z);
                    return;
                }
                if (this.u1) {
                    i = 2131745945;
                } else {
                    i = 2131745950;
                }
                p78Var2.Y1(nd6.M0(i, null), z);
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        s8b s8bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        lfb lfbVar = this.z0;
        if (lfbVar.N0) {
            if (!lfbVar.S0) {
                arrayList.add(lfbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (s8bVar = lfbVar.O0) != null) {
                if (s8bVar instanceof m8b) {
                    arrayList3.clear();
                    ArrayList E = ye7.t1(this.s2).P1().E(this.r1);
                    String str = ((m8b) lfbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            y8b y8bVar = (y8b) E.get(i2);
                            zab zabVar = y8bVar.c;
                            if (zabVar != null && !zabVar.g && TextUtils.equals(zabVar.K0, str)) {
                                arrayList3.add(y8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    s67 f = lfbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lfbVar.O0 != null) {
                while (i < lfbVar.O0.i.size()) {
                    arrayList.add(((s67) lfbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = lfbVar.Q0;
                if (peerStories != null && fh3.n(peerStories.peer) == this.r1) {
                    x = lfbVar.Q0;
                    this.k1 = x;
                } else {
                    x = this.I1.x(this.r1);
                    this.k1 = x;
                    if (x == null) {
                        x = this.I1.y(this.r1);
                        this.k1 = x;
                    }
                }
                this.t2 = 0;
                if (x != null) {
                    this.t2 = x.stories.size();
                    arrayList.addAll(this.k1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.I1.E(this.r1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.q1 = getStoriesCount();
    }

    public final boolean i0() {
        if (this.i3) {
            if (this.h3.getReactionsWindow() != null) {
                int i = this.o2;
                x69 x69Var = this.h3;
                if (i > 0) {
                    hm.t1(x69Var.getReactionsWindow().c);
                    return true;
                }
                x69Var.getReactionsWindow().d();
                return true;
            }
            W0(false);
            return true;
        }
        a88 a88Var = this.Z0;
        if (a88Var != null) {
            ei5 ei5Var = a88Var.c;
            if (ei5Var != null) {
                ei5Var.f(true);
                a88Var.c = null;
            }
            a88Var.b = null;
            a88Var.invalidate();
            a88Var.b(false);
        }
        h88 h88Var = this.A0;
        if (h88Var.W.w()) {
            h88Var.W.e(false);
            return true;
        }
        ei5 ei5Var2 = this.v0;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        ei5 ei5Var3 = this.w0;
        if (ei5Var3 != null) {
            ei5Var3.f(true);
        }
        fi5 fi5Var = this.M2;
        if (fi5Var != null) {
            fi5Var.a();
        }
        r88 r88Var = this.j1;
        if (r88Var != null && r88Var.a) {
            r88Var.a();
            return true;
        }
        p78 p78Var = this.R1;
        if (p78Var != null && p78Var.X0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            ie ieVar = alertDialog$Builder.a;
            if (z) {
                ieVar.S = nd6.M0(2131751328, null);
                ieVar.U = nd6.M0(2131751329, null);
            } else {
                ieVar.S = nd6.M0(2131751325, null);
                ieVar.U = nd6.M0(2131751326, null);
            }
            alertDialog$Builder.j(nd6.M0(2131751327, null), new a78(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131751704, null), null);
            ((cfb) this.G1).h(ieVar);
            return true;
        }
        x69 x69Var2 = this.V1;
        if (x69Var2 != null && x69Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        p78 p78Var2 = this.R1;
        if (p78Var2 != null && p78Var2.V0()) {
            int i2 = this.o2;
            p78 p78Var3 = this.R1;
            if (i2 > 0) {
                hm.t1(p78Var3.getEmojiView());
                return true;
            }
            p78Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= hm.L(20.0f)) {
            p78 p78Var4 = this.R1;
            if (p78Var4 != null) {
                long j = this.r1;
                TL_stories.StoryItem storyItem = this.E1.a;
                Editable editText = p78Var4.getEditText();
                this.z0.getClass();
                lfb.N(j, storyItem, editText);
            }
            hm.t1(this.R1);
            return true;
        } else if (h88Var.getVisibility() != 0 || h88Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            h88Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
    }

    public final void i1(boolean z) {
        String M0;
        int i;
        l02 l02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        w88 w88Var = this.E1;
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem == null) {
            storyItem = w88Var.c;
        }
        boolean z5 = this.t1;
        if (z5 || this.s1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                lfb lfbVar = this.z0;
                x78 x78Var = this.t0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    io ioVar = this.H0;
                    if (ioVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.L0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ioVar.t(num, z4, true);
                        this.L0 = true;
                    } else {
                        this.L0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        io ioVar2 = this.G0;
                        String num2 = Integer.toString(i3);
                        if (z && this.K0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ioVar2.t(num2, z3, true);
                        this.K0 = true;
                        z2 = true;
                    } else {
                        this.K0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        mn mnVar = this.I0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        mnVar.e(true, f2);
                        mn mnVar2 = this.J0;
                        if (mnVar2 != null) {
                            if (this.L0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            mnVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                    if ((!this.u1 || (!de2.q(N0) && !de2.s0(N0))) && storyItem.views.views_count > 0) {
                        TextView textView = this.q2;
                        if (lfbVar.O0 == null) {
                            M02 = nd6.M0(2131747822, null);
                        } else {
                            M02 = nd6.M0(2131747821, null);
                        }
                        textView.setText(M02);
                        this.q2.setTranslationX(hm.L(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new do2(2131231188, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) hm.o0(storyItem.views.views_count, 0));
                        this.q2.setText(spannableStringBuilder);
                    } else {
                        this.q2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = x78Var.getLayoutParams();
                    float L = hm.L(40.0f);
                    if (this.K0) {
                        f = this.G0.d + hm.L(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (L + f);
                    ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = hm.L(40.0f) + x78Var.getLayoutParams().width;
                    x78 x78Var2 = this.F0;
                    if (x78Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = x78Var2.getLayoutParams();
                        float L2 = hm.L(40.0f);
                        if (this.L0) {
                            f4 = this.H0.d + hm.L(4.0f);
                        }
                        layoutParams2.width = (int) (L2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += x78Var2.getLayoutParams().width;
                        x78Var2.requestLayout();
                    }
                    this.M1.requestLayout();
                    x78Var.requestLayout();
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = w88Var.a;
                    a88 a88Var = this.Z0;
                    if (storyItem2 == null) {
                        a88Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < a88Var.getChildCount(); i4++) {
                        if (a88Var.getChildAt(i4) instanceof adb) {
                            ((adb) a88Var.getChildAt(i4)).c(storyItem2.views, z);
                        }
                    }
                    return;
                }
                int i5 = 3;
                if (storyViews != null && storyViews.views_count > 0) {
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < storyItem.views.recent_viewers.size()) {
                            TLObject c2 = ye7.t1(this.s2).c2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (c2 != null) {
                                this.r2.b(i7, this.s2, c2);
                                i7++;
                            }
                            i = i5;
                            if (i7 >= i) {
                                break;
                            }
                            i6++;
                            i5 = i;
                        } else {
                            i = i5;
                            break;
                        }
                    }
                    int i8 = i7;
                    while (true) {
                        l02Var = this.r2;
                        if (i8 >= i) {
                            break;
                        }
                        l02Var.b(i8, this.s2, null);
                        i8++;
                    }
                    l02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        do2 do2Var = new do2(2131231985, 0);
                        do2Var.y = -53704;
                        do2Var.n = hm.L(0.2f);
                        spannableStringBuilder2.setSpan(do2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        do2 do2Var2 = new do2(2131231976, 0);
                        do2Var2.y = -14161823;
                        do2Var2.n = hm.L(0.2f);
                        spannableStringBuilder2.setSpan(do2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder2);
                    l02 l02Var2 = this.r2;
                    if (i7 == 0) {
                        l02Var2.setVisibility(8);
                        this.q2.setTranslationX(hm.L(16.0f));
                    } else {
                        l02Var2.setVisibility(0);
                        this.q2.setTranslationX(hm.L(10.0f) + bq1.h(i7, 1, hm.L(20.0f), hm.L(24.0f) + hm.L(13.0f)));
                    }
                    this.v2.setVisibility(0);
                } else {
                    TextView textView2 = this.q2;
                    if (lfbVar.O0 == null) {
                        M0 = nd6.M0(2131747822, null);
                    } else {
                        M0 = nd6.M0(2131747821, null);
                    }
                    textView2.setText(M0);
                    this.q2.setTranslationX(hm.L(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                }
                x78Var.getLayoutParams().width = hm.L(40.0f);
                this.E0.requestLayout();
                return;
            }
            this.q2.setText("");
            this.v2.setVisibility(8);
            this.r2.setVisibility(8);
        }
    }

    public final void j0() {
        if (this.y2 == null) {
            f51 f51Var = new f51(this, getContext(), this.r0);
            this.y2 = f51Var;
            f51Var.W3 = new t78(this);
            f51Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            f51 f51Var2 = this.y2;
            f51Var2.Q1 = true;
            f51Var2.a1();
            f51 f51Var3 = this.y2;
            f51Var3.R1 = new u78(this);
            f51Var3.V0().setText(this.R1.getFieldText());
        }
    }

    public final void j1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        p78 p78Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float L;
        int i;
        float f9;
        float f10;
        int i2;
        x78 x78Var;
        ImageView imageView;
        h88 h88Var;
        x78 x78Var2;
        boolean z2;
        float f11;
        x69 x69Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((cfb) this.G1).d.W;
        if (this.B2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mn mnVar = this.E2;
        mnVar.e(false, f);
        int i4 = this.j2;
        if (i4 != 0 && this.k2) {
            f2 = owe.a(this.x2 / i4, 0.0f, 1.0f);
        } else if (this.l2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        mn mnVar2 = this.M3;
        float f16 = mnVar2.c;
        mn mnVar3 = this.N3;
        float f17 = mnVar3.c;
        mn mnVar4 = this.O3;
        float f18 = mnVar4.c;
        if (this.w2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        mnVar2.e(false, f3);
        if (!this.Y2) {
            p78 p78Var2 = this.R1;
            if (p78Var2 != null && !TextUtils.isEmpty(p78Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            mnVar3.e(false, f14);
        }
        p78 p78Var3 = this.R1;
        if (p78Var3 != null && p78Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        mnVar4.e(false, f4);
        final p78 p78Var4 = this.R1;
        if (p78Var4 != null) {
            x88 x88Var = p78Var4.k8;
            f5 = 1.0f;
            int backgroundTop = p78Var4.getBackgroundTop();
            int i5 = p78Var4.h8;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (p78Var4.I2 + i5) - backgroundTop;
                p78Var4.setAnimatedTop(i6);
                x88Var.L2 = true;
                ValueAnimator valueAnimator = x88Var.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    x88Var.U1.cancel();
                }
                View view = p78Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    p78Var4.v2.setTranslationY(((1.0f - p78Var4.getTopViewEnterProgress()) * p78Var4.v2.getLayoutParams().height) + p78Var4.I2);
                }
                x88Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                x88Var.U1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        p78 p78Var5 = p78Var4;
                        switch (b) {
                            case 0:
                                p78Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                x88 x88Var2 = p78Var5.k8;
                                x88Var2.L2 = true;
                                x88Var2.invalidate();
                                p78Var5.invalidate();
                                return;
                            default:
                                p78Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                x88Var.U1.addListener(new zb5(p78Var4, (byte) 29));
                x88Var.U1.setDuration(250L);
                x88Var.U1.setInterpolator(fc2.V);
                x88Var.U1.start();
                p78Var4.h8 = 0;
            }
            if (p78Var4.c4) {
                float scrollY = (p78Var4.j8 - p78Var4.F0.getScrollY()) + (p78Var4.i8 - p78Var4.F0.getMeasuredHeight());
                ty1 ty1Var = p78Var4.F0;
                ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(p78Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        p78 p78Var5 = p78Var4;
                        switch (b) {
                            case 0:
                                p78Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                x88 x88Var2 = p78Var5.k8;
                                x88Var2.L2 = true;
                                x88Var2.invalidate();
                                p78Var5.invalidate();
                                return;
                            default:
                                p78Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = p78Var4.g8;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                p78Var4.g8 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(fc2.V);
                ofFloat2.start();
                p78Var4.c4 = false;
                x88Var.j1();
            }
            p78Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        p78 p78Var5 = this.R1;
        if (p78Var5 != null && p78Var5.V0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.n2;
        Paint paint = this.d2;
        if (z3) {
            paint.setColor(co2.f(this.g2, -14933463, brb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.T3) * te4.z(f19, this.h2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(co2.p(-16777216, (int) ((f5 - this.T3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.L2;
        lfb lfbVar = this.z0;
        if (z4 || this.P3 != lfbVar.e0 || mnVar.c != this.G2 || this.i2 != this.x2 || f2 != this.g2 || f15 != this.h2 || f16 != mnVar2.c || z || f18 != mnVar4.c || f17 != mnVar3.c) {
            this.L2 = false;
            this.i2 = this.x2;
            int i7 = (mnVar.c > this.G2 ? 1 : (mnVar.c == this.G2 ? 0 : -1));
            c88 c88Var = this.S0;
            if (i7 != 0) {
                c88Var.invalidate();
            }
            if (f15 != 0.0f) {
                c88Var.setLayerType(2, null);
            } else {
                c88Var.setLayerType(0, null);
            }
            this.G2 = mnVar.c;
            this.h2 = f15;
            this.g2 = f2;
            this.P3 = lfbVar.e0;
            float height = this.x2 - (getHeight() - c88Var.getBottom());
            if (this.R1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = p78Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.e2 - (getHeight() - c88Var.getBottom());
            p78 p78Var6 = this.R1;
            if (p78Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = p78Var6.getHeightWithTopView();
                if (this.l2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            p78 p78Var7 = this.R1;
            if (p78Var7 != null) {
                if (this.T1 != null) {
                    ImageView suggestButton = p78Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.T1.p(1.0f, -(hm.L(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.T1.setTranslationY(-((getHeight() - this.R1.getY()) + hm.L(6.0f)));
                }
                gv3 editField = this.R1.getEditField();
                vaa senderSelectView = this.R1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float R1 = hm.R1(0.88f, 1.0f, f2);
                    editField.setScaleX(R1);
                    editField.setScaleY(R1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float R12 = hm.R1(0.8f, f13, f2);
                    senderSelectView.setScaleX(R12);
                    senderSelectView.setScaleY(R12);
                    senderSelectView.setTranslationY(hm.U1(f2, -hm.L(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.n2) {
                L = 0.0f;
            } else {
                L = hm.L(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, L + max);
            if (!this.n2 && !this.l2) {
                i = hm.L(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float L2 = (hm.L(f8) * f2) + max3;
            k78 k78Var = this.B0;
            fv fvVar = k78Var.c;
            k78Var.L = L2;
            if (Math.abs(k78Var.M - max4) > 0.1f) {
                k78Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                fvVar.setPadding(hm.L(8.0f), Math.max(0, ((int) max4) - fvVar.getTop()) + hm.L(7.5f), hm.L(8.0f), hm.L(7.5f));
                if (!fvVar.canScrollVertically(1)) {
                    k78Var.d.g1(0, hm.L(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            k78Var.setTranslationY(-k78Var.L);
            k78Var.invalidate();
            xb6 xb6Var = lfbVar.E0;
            if (xb6Var != null) {
                xb6Var.setKeyboardOffset(max);
            }
            x69 x69Var2 = this.V1;
            w88 w88Var = this.E1;
            if (x69Var2 != null) {
                if (this.g2 > 0.0f && (w88Var == null || !w88Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                x69Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                x78Var = this.F0;
                imageView = this.D0;
                h88Var = this.A0;
                x78Var2 = this.t0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.M1 && childAt.getTag(2131296593) == null && childAt != h88Var.W.m(getContext())) {
                    p78 p78Var8 = this.R1;
                    if (p78Var8 != null && childAt == p78Var8.getEmojiView()) {
                        childAt.setTranslationY(this.R1.getEmojiView().getMeasuredHeight() - this.x2);
                    } else if (childAt instanceof fi5) {
                        fi5 fi5Var = (fi5) childAt;
                        View view2 = fi5Var.c;
                        if (view2 != null) {
                            fi5Var.d(view2);
                        }
                    } else if (childAt != this.z2 && childAt != c88Var && childAt != imageView && childAt != this.E0 && childAt != x78Var && childAt != this.M2 && childAt != this.T1 && childAt != x78Var2 && ((x69Var = this.h3) == null || x69Var.getReactionsWindow() == null || childAt != this.h3.getReactionsWindow().c)) {
                        float f20 = this.g2;
                        f20 = (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float L3 = (((((-this.A2) * f21) - (hm.L(7.0f) * f20)) - this.x2) - (hm.L(f10) * f21)) - (hm.L(20.0f) * lfbVar.e0);
                        if (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) {
                            L3 += this.x2;
                        }
                        if (this.n2) {
                            f12 = (1.0f - this.h2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.R2) {
                            L3 = lfbVar.e0 * (-hm.L(20.0f));
                        }
                        if (childAt == this.T2) {
                            L3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 = this.g2;
                            childAt.invalidate();
                        }
                        if (childAt == this.S1) {
                            L3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 *= this.g2;
                        }
                        if (childAt == this.V1) {
                            float f22 = (1.0f - mnVar3.c) * (1.0f - f18) * (1.0f - mnVar2.c) * this.g2;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.V1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(L3);
                            p78 p78Var9 = this.R1;
                            if (p78Var9 == null || childAt != p78Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.M1) {
                    if (this.n2) {
                        childAt.setAlpha((1.0f - this.T3) * (1.0f - this.h2) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.T3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.T3) * f26);
            x78Var2.setAlpha((1.0f - this.T3) * f26);
            if (x78Var != null) {
                x78Var.setAlpha((1.0f - this.T3) * f26);
            }
            for (int i9 = 0; i9 < c88Var.getChildCount(); i9++) {
                View childAt2 = c88Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.C0) {
                    u88 u88Var = this.e1;
                    b6 b6Var = this.o0;
                    if (childAt2 != u88Var && childAt2 != this.m0 && childAt2 != this.n0 && childAt2 != b6Var && childAt2 != this.M1 && childAt2 != h88Var && childAt2 != this.s0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.U2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.T3;
                        if (childAt2 == h88Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.R1 != null) {
                float L4 = hm.L(40.0f);
                if (!w88Var.f) {
                    if (this.I2) {
                        L4 += hm.L(46.0f);
                    }
                    if (this.J2 && this.t1) {
                        L4 += hm.L(46.0f);
                    }
                    if (x78Var2.getVisibility() == 0) {
                        L4 = (L4 - hm.L(40.0f)) + x78Var2.getLayoutParams().width;
                    }
                } else {
                    float L5 = hm.L(46.0f);
                    L4 = hm.L(46.0f);
                    yl7 yl7Var = this.Q1;
                    if (yl7Var != null && yl7Var.getVisibility() == 0) {
                        L4 += hm.L(46.0f);
                    }
                    f25 = L5;
                }
                p78 p78Var10 = this.R1;
                float f28 = -hm.L(10.0f);
                float f29 = -(hm.L(10.0f) + L4 + f25);
                float f30 = this.g2;
                if ((this.I2 || this.u1) && !w88Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p78Var10.U1(f28, f29, f30, z2);
                if (this.R1.getEmojiView() != null) {
                    this.R1.getEmojiView().setAlpha(this.g2);
                }
            }
        }
    }

    public final void k0() {
        if (this.N1 == null && getContext() != null) {
            jo2 jo2Var = new jo2(getContext(), this.x3);
            this.N1 = jo2Var;
            jo2Var.setOnClickListener(new d78(this, (byte) 5));
            addView(this.N1, dve.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void l0() {
        f73 f73Var = this.r0;
        p78 p78Var = new p78(this, hm.W(getContext()), this, new pv0(f73Var, (byte) 4));
        this.R1 = p78Var;
        gv3 editField = p78Var.getEditField();
        editField.getClass();
        yu3 yu3Var = new yu3(editField, (byte) 0);
        editField.u0 = yu3Var;
        yu3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        yu3 yu3Var2 = new yu3(editField, (byte) 1);
        editField.v0 = yu3Var2;
        yu3Var2.b = 5;
        yu3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new q78(this));
        setDelegate(this.R1);
        p78 p78Var2 = this.R1;
        p78Var2.i6 = false;
        p78Var2.j6 = true;
        if (this.E1.f) {
            p78Var2.I1(false, false, false);
        } else {
            p78Var2.I1(true, true, false);
        }
        this.R1.updateColors();
        p78 p78Var3 = this.R1;
        p78Var3.k6 = true;
        addView(p78Var3, dve.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.M2(false);
        }
        this.R1.v3 = this.p2;
        c40 c40Var = this.C2;
        ((ArrayList) c40Var.g).add(this.S0);
        ((ArrayList) c40Var.g).add(this);
        if (this.Q0) {
            this.R1.l1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        u02 u02Var = new u02(getContext(), f73Var, this.x3, this.v3);
        this.S1 = u02Var;
        u02Var.setOnClickListener(new a78(this, (byte) 2));
        addView(this.S1, dve.e(57, 300, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        abb abbVar = new abb(getContext(), this.r0);
        this.Z1 = abbVar;
        abbVar.setOnClickListener(new d78(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        boolean z;
        if (this.Q1 == null && getContext() != null) {
            yl7 yl7Var = new yl7(getContext(), this.x3);
            this.Q1 = yl7Var;
            yl7Var.setOnClickListener(new d78(this, (byte) 9));
            yl7 yl7Var2 = this.Q1;
            wb6 wb6Var = wb6.N;
            boolean z2 = true;
            if (wb6Var != null && wb6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            yl7Var2.b(z, false);
            yl7 yl7Var3 = this.Q1;
            wb6 wb6Var2 = wb6.N;
            if (wb6Var2 != null && !wb6Var2.G) {
                z2 = false;
            }
            yl7Var3.a(z2, false);
            addView(this.Q1, dve.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void o0() {
        if (this.P1 == null && getContext() != null) {
            this.O1 = new ix7(getContext(), this.s2);
            jx7 jx7Var = new jx7(getContext(), this.O1, this.x3);
            this.P1 = jx7Var;
            jx7Var.setOnClickListener(new d78(this, (byte) 10));
            this.P1.setOnLongClickListener(new f78(this, (byte) 1));
            addView(this.P1, dve.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.O1, dve.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q0 = true;
        this.U0.I();
        this.W0.I();
        this.V0.I();
        this.b3.I();
        this.d3.I();
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.l1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((f69) arrayList.get(i)).b(true);
                i++;
            } else {
                op7.f(this.s2).b(this, op7.T);
                op7.f(this.s2).b(this, op7.F2);
                op7.f(this.s2).b(this, op7.y5);
                op7.f(this.s2).b(this, op7.n3);
                op7.f(this.s2).b(this, op7.A5);
                op7.f(this.s2).b(this, op7.G5);
                op7.f(this.s2).b(this, op7.c3);
                op7.f(this.s2).b(this, op7.j3);
                op7.f(this.s2).b(this, op7.E);
                op7.e().b(this, op7.l4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q0 = false;
        this.U0.K();
        this.W0.K();
        this.V0.K();
        this.b3.K();
        this.d3.K();
        p78 p78Var = this.R1;
        if (p78Var != null) {
            p78Var.k1();
        }
        wm wmVar = this.e3;
        if (wmVar != null) {
            wmVar.o(this);
            this.e3 = null;
        }
        ym ymVar = this.c3;
        if (ymVar != null) {
            ymVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((f69) arrayList.get(i)).b(false);
                i++;
            } else {
                op7.f(this.s2).n(this, op7.T);
                op7.f(this.s2).n(this, op7.F2);
                op7.f(this.s2).n(this, op7.y5);
                op7.f(this.s2).n(this, op7.n3);
                op7.f(this.s2).n(this, op7.A5);
                op7.f(this.s2).n(this, op7.G5);
                op7.f(this.s2).n(this, op7.c3);
                op7.f(this.s2).n(this, op7.j3);
                op7.f(this.s2).n(this, op7.E);
                op7.e().n(this, op7.l4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), hm.L(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.g2 = -1.0f;
        this.L2 = true;
        invalidate();
    }

    public final void p0() {
        int i;
        if (this.W1 != null) {
            return;
        }
        if (this.R1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.W1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231981);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextColor(-8026747);
        this.X1.setTextSize(1, 16.0f);
        TextView textView2 = this.X1;
        if (this.u1) {
            i = 2131744287;
        } else {
            i = 2131744115;
        }
        textView2.setText(nd6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.Y1 = textView3;
        textView3.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView4 = this.Y1;
        int L = hm.L(40.0f);
        textView4.setBackground(brb.i0(L, L, L, L, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        s1f.a(this.Y1);
        this.Y1.setText(nd6.M0(2131744114, null));
        this.Y1.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
        this.W1.addView(imageView, dve.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, dve.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, dve.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, dve.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.R2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(co2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(nd6.M0(2131744113, null));
        addView(this.R2, dve.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        x78 x78Var = new x78(this, getContext(), (byte) 0);
        this.M1 = x78Var;
        x78Var.setClickable(true);
        addView(this.M1, dve.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b91 b91Var = new b91(this, getContext());
        this.v2 = b91Var;
        b91Var.setOnClickListener(new d78(this, (byte) 8));
        this.M1.addView(this.v2, dve.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        l02 l02Var = new l02((byte) 1, getContext(), false);
        this.r2 = l02Var;
        l02Var.setAvatarsTextSize(hm.L(18.0f));
        this.M1.addView(this.r2, dve.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, dve.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        b91 b91Var2 = this.v2;
        int L = hm.L(15.0f);
        int p = co2.p(-1, 120);
        b91Var2.setBackground(brb.i0(L, L, L, L, 0, p, p));
        imageView.setBackground(brb.N(co2.p(-1, 120), -hm.L(2.0f), -hm.L(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!A0() && !this.E1.f) {
            boolean p = aec.h(this.s2).p();
            f73 f73Var = this.r0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232399, nd6.M0(2131744512, null), false, f73Var).setOnClickListener(new d78(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232175);
            drawable.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            l78 l78Var = new l78(getContext().getDrawable(2131232387), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232399, nd6.M0(2131744512, null), false, f73Var);
            c.setOnClickListener(new d78(this, (byte) 13));
            c.setIcon(l78Var);
        }
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = ye7.t1(i).e0;
        this.a1.b = i;
        x69 x69Var = this.V1;
        if (x69Var != null) {
            x69Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        x69 x69Var2 = this.h3;
        if (x69Var2 != null) {
            x69Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(s88 s88Var) {
        this.G1 = s88Var;
    }

    public void setIsVisible(boolean z) {
        if (this.V2 != z) {
            this.V2 = z;
            if (z) {
                this.U0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.A1) {
            this.B2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.R0 != z) {
            this.R0 = z;
            this.S0.invalidate();
            if (this.A1 && this.z0.a && Build.VERSION.SDK_INT < 33) {
                pk7 pk7Var = this.L3;
                if (z) {
                    hm.r(pk7Var);
                    hm.d3(pk7Var, 250L);
                    return;
                }
                hm.r(pk7Var);
                lfb lfbVar = ((cfb) this.G1).d;
                lfbVar.l1 = true;
                lfbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            nm nmVar = this.U0;
            if (z) {
                nmVar.x0();
                nmVar.u0 = false;
            } else {
                nmVar.w0(false);
                nmVar.u0 = true;
            }
            this.N0 = 0L;
            this.S0.invalidate();
        }
    }

    public final void t0() {
        if (this.Q2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131744075, null));
        int i = brb.G6;
        f73 f73Var = this.r0;
        asb.X(textView, i, f73Var);
        TextView textView2 = new TextView(getContext());
        s1f.a(textView2);
        textView2.setText(nd6.M0(2131754191, null));
        int i2 = brb.Ji;
        asb.X(textView2, i2, f73Var);
        textView2.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 15.0f);
        int L = hm.L(8.0f);
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, f73Var);
        int p = co2.p(brb.v0(i2, f73Var), 30);
        hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
        wrb M = asb.M(i3);
        wrb g = asb.g(i2, 30);
        textView2.setBackground(i0);
        asb.j(textView2, i0, M, g, f73Var);
        textView2.setOnClickListener(new d78(this, (byte) 6));
        linearLayout.addView(textView, dve.o(-1, -2));
        linearLayout.addView(textView2, dve.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, dve.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        if (A0()) {
            i = 2131751497;
        } else {
            i = 2131751420;
        }
        String M0 = nd6.M0(i, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        if (A0()) {
            i2 = 2131751498;
        } else {
            i2 = 2131751421;
        }
        ieVar.U = nd6.M0(i2, null);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new a78(this, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new pw7((byte) 22));
        ((cfb) this.G1).h(ieVar);
        ieVar.h();
    }

    public final boolean v0(boolean z) {
        wb6 wb6Var;
        TLRPC.Peer l;
        long e = aec.h(this.s2).e();
        int i = (this.r1 > 0L ? 1 : (this.r1 == 0L ? 0 : -1));
        lfb lfbVar = this.z0;
        if (i < 0) {
            wb6 wb6Var2 = lfbVar.B0;
            if (wb6Var2 != null && z) {
                TLRPC.Peer l2 = wb6Var2.l();
                TLRPC.Chat N0 = ye7.t1(this.s2).N0(Long.valueOf(-this.r1));
                if (lfbVar.B0.o() || de2.w(14, N0)) {
                    if (l2 == null || this.r1 == fh3.n(l2) || fh3.n(l2) == aec.h(this.s2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (lfbVar != null && (wb6Var = lfbVar.B0) != null && wb6Var.o()) {
            if (!z || (l = lfbVar.B0.l()) == null || this.r1 == fh3.n(l) || fh3.n(l) == e || this.r1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c40 c40Var = this.C2;
        if (((jy) c40Var.e) != null) {
            if (((SurfaceView) c40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    hm.y0((SurfaceView) c40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) c40Var.f;
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap(i, i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
        }
        canvas.save();
        c88 c88Var = this.S0;
        canvas.scale(i / c88Var.getMeasuredWidth(), i2 / c88Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(ucb ucbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        s88 s88Var = this.G1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        wcb wcbVar = new wcb(context, i, this.r0);
        wcbVar.S0(ucbVar);
        is1 is1Var = wcbVar.l1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof rcb) {
                    ((rcb) view).f(false);
                }
            }
        }
        wcbVar.M0(true);
        wcbVar.N1 = new qo6(this, storyItem, (byte) 27);
        ((cfb) s88Var).h(wcbVar);
    }

    public final boolean y0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.y0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        c88 c88Var = this.S0;
        float x2 = view.getX() + c88Var.getX() + x;
        float y = view.getY() + c88Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }
}
