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
public abstract class xa8 extends vra implements jr7 {
    public static final int U3 = 0;
    public final ga8 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final k98 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final m30 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final on D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final wa8 E1;
    public final lm E2;
    public final d98 E3;
    public final x98 F0;
    public final dp F1;
    public final lm F2;
    public int F3;
    public gn G0;
    public sa8 G1;
    public float G2;
    public final d98 G3;
    public gn H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public lm I0;
    public dbb I1;
    public boolean I2;
    public final ArrayList I3;
    public lm J0;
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
    public final g87 L3;
    public long M0;
    public x98 M1;
    public mj5 M2;
    public final lm M3;
    public long N0;
    public fo2 N1;
    public final ri8 N2;
    public final lm N3;
    public boolean O0;
    public iz7 O1;
    public boolean O2;
    public final lm O3;
    public boolean P0;
    public jz7 P1;
    public v98 P2;
    public float P3;
    public boolean Q0;
    public fn7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public p98 R1;
    public wb R2;
    public boolean R3;
    public final ca8 S0;
    public j02 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public lj5 T1;
    public r98 T2;
    public float T3;
    public final ml U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public y89 V1;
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
    public final aa8 Z0;
    public ddb Z1;
    public boolean Z2;
    public final dx3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public b8a b1;
    public final ul0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final ul0 c2;
    public xl c3;
    public final bc0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final ua8 e1;
    public int e2;
    public vl e3;
    public final edb f1;
    public ValueAnimator f2;
    public boolean f3;
    public pqf g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public y89 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public ra8 j1;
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
    public final va8 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final vr9 o1;
    public int o2;
    public int o3;
    public final u69 p0;
    public ArrayList p1;
    public final int p2;
    public d98 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final d73 r0;
    public long r1;
    public a02 r2;
    public boolean r3;
    public final zeb s0;
    public boolean s1;
    public int s2;
    public v07 s3;
    public final x98 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public hbb u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public lj5 v0;
    public boolean v1;
    public m81 v2;
    public final wl0 v3;
    public lj5 w0;
    public boolean w1;
    public boolean w2;
    public final h25 w3;
    public lj5 x0;
    public long x1;
    public float x2;
    public final nl0 x3;
    public int y0;
    public final float y1;
    public r41 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final nhb z0;
    public int z1;
    public r z2;
    public kh1 z3;

    public xa8(Context context, final nhb nhbVar, va8 va8Var, d73 d73Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        wa8 wa8Var = new wa8(this);
        this.E1 = wa8Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new lm(this);
        this.F2 = new lm(this);
        ri8 ri8Var = new ri8();
        this.N2 = ri8Var;
        this.U2 = 1.0f;
        this.E3 = new d98(this, (byte) 0);
        this.G3 = new d98(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new g87(this, (byte) 8);
        this.M3 = new lm(this);
        this.N3 = new lm(this);
        this.O3 = new lm(this);
        this.Q3 = new Path();
        ri8Var.E = new tq3(this);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.C2 = obj;
        this.D2 = new on((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        ml mlVar = new ml(this, (byte) 5);
        this.U0 = mlVar;
        mlVar.B0 = false;
        mlVar.A1 = true;
        mlVar.y = true;
        mlVar.T(0);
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
        mlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new bc0((ysb) null);
        this.z0 = nhbVar;
        this.n1 = va8Var;
        this.F1 = va8Var.g;
        this.I1 = fg7.s1(bgc.t0).O1();
        va8Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = d73Var;
        setClipChildren(false);
        aa8 aa8Var = new aa8(this, context, this.S0, d73Var, nhbVar);
        this.Z0 = aa8Var;
        nl0 nl0Var = new nl0(d73Var, ctb.Je, 0.8f);
        this.x3 = nl0Var;
        e25 e25Var = new e25();
        e25Var.a(yn2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && vja.e()) {
            h25 h25Var = new h25(e25Var);
            this.w3 = h25Var;
            h25Var.l(gl.M(8.0f));
            e25Var = h25Var;
        } else {
            this.w3 = null;
        }
        aoc aocVar = new aoc(this);
        wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
        wl0Var.h = aocVar;
        wl0Var.i = this;
        this.v3 = wl0Var;
        this.b2 = wl0Var.c(this, nl0Var, false);
        ul0 c = wl0Var.c(this, nl0Var, false);
        this.c2 = c;
        c.v(gl.M(32.0f));
        ca8 ca8Var = new ca8(this, context, va8Var, nhbVar);
        this.S0 = ca8Var;
        ca8Var.setClipChildren(false);
        this.a1 = new dx3(this.s2, ca8Var);
        ca8Var.addView(aa8Var, uxe.c(-1.0f, -1));
        ga8 ga8Var = new ga8(this, getContext(), nhbVar.E, nhbVar, d73Var);
        this.A0 = ga8Var;
        ga8Var.b0.setOnClickListener(new e98(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(va8Var.m);
        int M = gl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new e98(this, (byte) 2));
        imageView.setContentDescription(ve6.M0(2131745179, null));
        f4f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(va8Var.n);
        imageView2.setPadding(M, M, M, M);
        x98 x98Var = new x98(this, getContext(), (byte) 1);
        this.F0 = x98Var;
        gn gnVar = this.H0;
        if (gnVar != null) {
            gnVar.setCallback(x98Var);
        }
        x98Var.setWillNotDraw(false);
        x98Var.setOnClickListener(new e98(this, (byte) 3));
        x98 x98Var2 = new x98(this, getContext(), (byte) 2);
        this.t0 = x98Var2;
        gn gnVar2 = this.G0;
        if (gnVar2 != null) {
            gnVar2.setCallback(x98Var2);
        }
        x98Var2.setWillNotDraw(false);
        x98Var2.setOnClickListener(new e98(this, (byte) 4));
        x98Var2.setOnLongClickListener(new v0(this, nhbVar, (byte) 4));
        hbb hbbVar = new hbb(context, va8Var);
        this.u0 = hbbVar;
        hbbVar.setPadding(M, M, M, M);
        x98Var2.addView(this.u0, uxe.e(40, 40, 3));
        x98Var.addView(imageView2, uxe.e(40, 40, 3));
        f4f.b(x98Var2, 0.3f, 5.0f);
        f4f.b(x98Var, 0.3f, 5.0f);
        mlVar.A1 = true;
        mlVar.p0(ca8Var);
        vr9 vr9Var = new vr9(10);
        this.o1 = vr9Var;
        ca8Var.setOutlineProvider(vr9Var);
        ca8Var.setClipToOutline(true);
        addView(ca8Var);
        ua8 ua8Var = new ua8(context, wa8Var);
        this.e1 = ua8Var;
        ua8Var.setOnClickListener(new View.OnClickListener(this) {
            public final xa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                nhb nhbVar2 = nhbVar;
                xa8 xa8Var = this.b;
                switch (b) {
                    case 0:
                        if (xa8Var.E1.h()) {
                            nhbVar2.T();
                            if (!nhb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = xa8Var.o0;
                            if (!nhb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var.setContentDescription(ve6.M0(i, null));
                            return;
                        }
                        xa8Var.X0(true);
                        return;
                    default:
                        long j = bgc.h(xa8Var.s2).n;
                        long j2 = xa8Var.r1;
                        if (j == j2) {
                            Bundle j3 = sw6.j(1, "type");
                            j3.putLong("dialog_id", xa8Var.r1);
                            nhbVar2.L(new kp6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            nhbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            nhbVar2.L(ov1.fa(j2));
                            return;
                        }
                }
            }
        });
        ca8Var.addView(ua8Var, uxe.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, uxe.r(40, 40, 5));
        linearLayout.addView(x98Var, uxe.r(40, 40, 5));
        linearLayout.addView(x98Var2, uxe.r(40, 40, 5));
        addView(linearLayout, uxe.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(va8Var.q);
        imageView3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView3.setBackground(ctb.f0(-1, 1, -1));
        imageView3.setContentDescription(ve6.M0(2131754834, null));
        ca8Var.addView(imageView3, uxe.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(va8Var.r);
        imageView4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView4.setBackground(ctb.f0(-1, 1, -1));
        imageView4.setContentDescription(ve6.M0(2131754803, null));
        ca8Var.addView(imageView4, uxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new xu7(nhbVar, (byte) 8));
        imageView3.setOnClickListener(new mh(this, d73Var, nhbVar, context, va8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        ca8Var.addView(b6Var, uxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.p0 = imageView5;
        imageView5.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.q0 = imageView6;
        imageView6.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        imageView6.setImageDrawable(va8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        zeb zebVar = new zeb(context);
        this.s0 = zebVar;
        zebVar.setOnClickListener(new e98(this, (byte) 0));
        ca8Var.addView(zebVar, uxe.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final xa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                nhb nhbVar2 = nhbVar;
                xa8 xa8Var = this.b;
                switch (b) {
                    case 0:
                        if (xa8Var.E1.h()) {
                            nhbVar2.T();
                            if (!nhb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = xa8Var.o0;
                            if (!nhb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var2.setContentDescription(ve6.M0(i, null));
                            return;
                        }
                        xa8Var.X0(true);
                        return;
                    default:
                        long j = bgc.h(xa8Var.s2).n;
                        long j2 = xa8Var.r1;
                        if (j == j2) {
                            Bundle j3 = sw6.j(1, "type");
                            j3.putLong("dialog_id", xa8Var.r1);
                            nhbVar2.L(new kp6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            nhbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            nhbVar2.L(ov1.fa(j2));
                            return;
                        }
                }
            }
        });
        this.f1 = new edb(this, va8Var);
        ca8Var.addView(ga8Var, uxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        k98 k98Var = new k98(this, context, nhbVar, nhbVar.w, view, frameLayout, nhbVar);
        this.B0 = k98Var;
        ca8Var.addView(view, uxe.e(-1, 200, 87));
        ca8Var.addView(k98Var, uxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ca8Var.addView(frameLayout, uxe.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = gl.M(20.0f);
        int o = yn2.o(-1, 100);
        b6Var.setBackground(ctb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(-1, 100);
        imageView3.setBackground(ctb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = gl.M(20.0f);
        int o3 = yn2.o(-1, 100);
        imageView4.setBackground(ctb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = gl.M(20.0f);
        int o4 = yn2.o(-1, 100);
        imageView.setBackground(ctb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = gl.M(20.0f);
        int o5 = yn2.o(-1, 100);
        x98Var2.setBackground(ctb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = gl.M(20.0f);
        int o6 = yn2.o(-1, 100);
        x98Var.setBackground(ctb.i0(M7, M7, M7, M7, 0, o6, o6));
        nrb nrbVar = ga8Var.W;
        View m = nrbVar.m(context);
        gl.C2(m);
        addView(m);
        nrbVar.D = new hs1(this, (byte) 2);
        nrbVar.Q(this);
    }

    public static void Q0(cbb cbbVar, ImageReceiver imageReceiver, String str) {
        if (cbbVar.s) {
            imageReceiver.Y(null, null, jq5.g(cbbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(jq5.g(cbbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.E2.c;
        b9a b9aVar = this.z0.x;
        if (b9aVar == null) {
            f = 0.0f;
        } else {
            f = b9aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        nhb nhbVar;
        if (!this.E1.f || (nhbVar = this.z0) == null || nhbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return nhbVar.B0.m();
    }

    public final boolean A0() {
        wab wabVar;
        nhb nhbVar = this.z0;
        if (nhbVar != null && (wabVar = nhbVar.O0) != null && wabVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean B0() {
        TLRPC.User X1;
        if (A0() && (X1 = fg7.s1(this.s2).X1(Long.valueOf(this.z0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        float f;
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-gl.M(8.0f)) * this.T3;
        ua8 ua8Var = this.e1;
        ua8Var.setTranslationY(f2);
        ua8Var.setAlpha(1.0f - this.T3);
        float f3 = (-gl.M(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.T3);
        float f4 = (-gl.M(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.T3);
        float f5 = (-gl.M(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        x98 x98Var = this.M1;
        if (x98Var != null) {
            x98Var.setTranslationY(gl.M(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        zeb zebVar = this.s0;
        if (zebVar != null) {
            zebVar.setTranslationY((-gl.M(8.0f)) * this.T3);
            zebVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        sa8 sa8Var = this.G1;
        if (sa8Var == null) {
            f = 0.0f;
        } else {
            f = ((ehb) sa8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        x98 x98Var2 = this.t0;
        if (x98Var2 != null) {
            x98Var2.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        x98 x98Var3 = this.F0;
        if (x98Var3 != null) {
            x98Var3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        p98 p98Var = this.R1;
        if (p98Var != null) {
            p98Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(m99 m99Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        wa8 wa8Var = this.E1;
        TL_stories.StoryItem storyItem = wa8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && m99Var == null) {
            b0();
            this.I1.i0(this.r1, wa8Var.a, null);
        } else if (m99Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = i99.a();
                jq5 b = jq5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, wa8Var.a, m99.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, wa8Var.a, m99Var);
        }
        TL_stories.StoryItem storyItem2 = wa8Var.a;
        x98 x98Var = this.t0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.u0.setReaction(m99.d(reaction));
            x98Var.setContentDescription(ve6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.u0.setReaction(null);
            x98Var.setContentDescription(ve6.M0(2131754846, null));
            z2 = false;
        }
        if (this.t1 && z) {
            TL_stories.StoryItem storyItem3 = wa8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = wa8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = wa8Var.a;
        p99.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        dd6 dd6Var;
        boolean z;
        if (this.D3 == null) {
            nhb nhbVar = this.z0;
            if (nhbVar != null && (dd6Var = nhbVar.B0) != null) {
                TLRPC.GroupCall groupCall = dd6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = fg7.s1(this.s2).L1(this.r1, true);
            this.D3 = L1;
            p98 p98Var = this.R1;
            if (p98Var != null && L1 != null) {
                p98Var.H2(true);
            }
        }
    }

    public final boolean G0() {
        p98 p98Var = this.R1;
        if (p98Var == null) {
            return false;
        }
        boolean z = p98Var.o3;
        if (z) {
            p98Var.h2();
        }
        gl.e3(new d98(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        j98 j98Var;
        yx0 yx0Var;
        int i;
        long j2;
        fg7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = bgc.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = bh3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = bh3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.A3;
        j98 j98Var2 = new j98(this, (byte) 0);
        d73 d73Var = new d73();
        yx0 yx0Var2 = new yx0(1, (ysb) d73Var, context, false);
        yx0Var2.G();
        yx0Var2.u0 = false;
        LinearLayout i3 = mm9.i(context, 1);
        yx0Var2.N = i3;
        int[] iArr = fg7.s1(i2).U3;
        CharSequence j0 = a87.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            j98Var = j98Var2;
            yx0Var = yx0Var2;
            i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((ww3[]) spannable.getSpans(0, j0.length(), ww3.class)).length;
        } else {
            j = j3;
            j98Var = j98Var2;
            yx0Var = yx0Var2;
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
            int i4 = length * 7;
            int i5 = iArr[i4];
            int[] iArr2 = iArr;
            int i6 = iArr2[i4 + 2];
            if (i <= iArr2[i4 + 3] && j0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View o51Var = new o51(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        oc6 oc6Var = new oc6(i2, context, true);
        LinearLayout i7 = mm9.i(context, 0);
        yc ycVar = new yc(context, ve6.M0(2131748560, null), d73Var);
        i7.addView(ycVar, uxe.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        yc ycVar2 = new yc(context, ve6.M0(2131748561, null), d73Var);
        i7.addView(ycVar2, uxe.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        yc ycVar3 = new yc(context, ve6.M0(2131748562, null), d73Var);
        i7.addView(ycVar3, uxe.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        dj5 dj5Var = new dj5(context, d73Var, r6);
        j98 j98Var3 = j98Var;
        shc[] shcVarArr = {new cj5(jArr, o51Var, new zn2[1], obj, oc6Var, i2, ycVar, ycVar2, ycVar3, dj5Var, new boolean[]{true}, (byte) 0)};
        oc6Var.set(obj);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = fg7.s1(i2).l4.U2.f();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i9] >= messageMinPrice) {
                if (i9 > 0 && arrayList.isEmpty() && iArr4[i9] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i10 = iArr4[i9];
                if (i10 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                }
                arrayList.add(Integer.valueOf(i10));
                if (iArr4[i9] == f) {
                    break;
                }
            }
            i9++;
            iArr3 = iArr4;
            i8 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) m00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        dj5Var.f0 = iArr5;
        dj5Var.setValue((int) jArr[0]);
        i3.addView(dj5Var, uxe.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        shcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, uxe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = ctb.j5;
        TextView b = u5f.b(context, 20.0f, i12, true, d73Var);
        mm9.p(b, 17, null, 2131748557);
        i3.addView(b, uxe.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = u5f.b(context, 14.0f, i12, false, d73Var);
        b2.setGravity(17);
        mm9.q(null, null, 2131748558, new Object[]{r}, b2);
        i3.addView(b2, uxe.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(oc6Var, uxe.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o51Var, uxe.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        yx0Var.show();
        o51Var.setOnClickListener(new az4(j98Var3, jArr, yx0Var, (byte) 4));
    }

    public final void I0() {
        wa8 wa8Var = this.E1;
        if (wa8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = wa8Var.a.id;
        tL_stories_exportStoryLink.peer = fg7.s1(this.s2).j1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.y2.X0(-1, true);
        r41 r41Var = this.y2;
        r41Var.a1 = this.r1;
        r41Var.v0();
        this.y2.j0().setText(this.R1.getFieldText());
        ((ehb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = fg7.s1(this.s2).S0(this.r1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.z0.L(new ov1(bundle));
    }

    public final void L0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.L0(long):void");
    }

    public final void M0() {
        wa8 wa8Var = this.E1;
        TL_stories.StoryItem storyItem = wa8Var.a;
        if ((storyItem == null && wa8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = wa8Var.f();
        boolean z = wa8Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new ra((byte) 4, this, z));
            return;
        }
        V0();
    }

    public final void N0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.N0(android.net.Uri):void");
    }

    public final void O0(long j, boolean z) {
        int i;
        int i2;
        wa8 wa8Var;
        if (this.A1 != z) {
            this.A1 = z;
            u69 u69Var = this.p0;
            int i3 = 0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    nhb nhbVar = ((ehb) this.G1).d;
                    nhbVar.l1 = true;
                    nhbVar.U();
                    g87 g87Var = this.L3;
                    gl.r(g87Var);
                    gl.e3(g87Var, 100L);
                }
                L0(j);
                d1();
                u69Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                if (this.E1.a != null) {
                    ae4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + wa8Var.a.id + " " + wa8Var.d());
                }
            } else {
                f0();
                u69Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                nhb nhbVar2 = ((ehb) this.G1).d;
                nhbVar2.I0 = false;
                nhbVar2.U();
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
                dbb dbbVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                gl6 gl6Var = dbbVar.m;
                koc kocVar = (koc) gl6Var.f(j2);
                if (kocVar == null) {
                    kocVar = new koc(dbbVar.a, j2, dbbVar);
                    gl6Var.k(j2, kocVar);
                }
                kocVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            wa8 wa8Var = this.E1;
            wa8Var.b = null;
            wa8Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        dbb dbbVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            dbbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = dbbVar.x(j);
        if (x == null) {
            x = dbbVar.y(j);
        } else {
            z = false;
        }
        dbbVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ua8 ua8Var = this.e1;
        if (i >= 0) {
            if (this.s1 && !z2) {
                ua8Var.b.l(ve6.M0(2131745361, null), false);
                ua8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232820).mutate();
                mutate.setAlpha(255);
                co2 co2Var = new co2(mutate, null);
                co2Var.x = true;
                int M = gl.M(16.0f);
                int M2 = gl.M(16.0f);
                co2Var.h = M;
                co2Var.n = M2;
                ua8Var.b.i(co2Var);
            } else {
                ua8Var.b.i(null);
            }
            if (X1 != null) {
                ua8Var.b.l(zw3.m(gl.B2(pw2.p(X1)), ua8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ua8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-j));
        pf0 pf0Var = ua8Var.b;
        pf0 pf0Var2 = ua8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        pf0Var.l(gl.B2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232820).mutate();
            mutate2.setAlpha(255);
            co2 co2Var2 = new co2(mutate2, null);
            co2Var2.x = true;
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            co2Var2.h = M3;
            co2Var2.n = M4;
            pf0Var2.i(co2Var2);
            return;
        }
        pf0Var2.i(null);
    }

    public final void S0(float f, float f2, b8a b8aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != b8aVar) {
            this.b1 = b8aVar;
            if (b8aVar != null) {
                ImageReceiver imageReceiver = b8aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    ml mlVar = this.U0;
                    mlVar.d0 = null;
                    mlVar.a1.setShader(null);
                    mlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        boolean z2;
        wa8 wa8Var = this.E1;
        if (wa8Var.a != null) {
            nhb nhbVar = this.z0;
            if (nhbVar.f != null) {
                String b = wa8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    bv0 bv0Var = new bv0(this.r0, (byte) 5);
                    if (this.t1) {
                        chat = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    }
                    if (fg7.s1(this.s2).k5() && ((!this.t1 && !ogc.C(this.r1)) || ae2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v98 v98Var = new v98(this, nhbVar.f.getContext(), b, b, z2, bv0Var);
                    this.P2 = v98Var;
                    v98Var.Z1 = true;
                    TL_stories.StoryItem storyItem = wa8Var.a;
                    storyItem.dialogId = this.r1;
                    v98Var.w2 = storyItem;
                    v98Var.j2 = new uh4(this, (byte) 26);
                    ((ehb) this.G1).h(v98Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
            }
        }
    }

    public final void U0() {
        ca8 ca8Var = this.S0;
        d73 d73Var = this.r0;
        new p31(ca8Var, d73Var).t(ve6.M0(2131743480, null), d73Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = ve6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        hdVar.U = ve6.M0(2131746937, null);
        ((ehb) this.G1).h(hdVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            wa8 wa8Var = this.E1;
            if (wa8Var.a != null) {
                this.i3 = z;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(wa8Var.a);
                nhb nhbVar = ((ehb) this.G1).d;
                nhbVar.p1 = z;
                nhbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.j3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.h3.setTransitionProgress(this.j3);
                    ofFloat.addUpdateListener(new h98(this, (byte) 1));
                    ofFloat.addListener(new m98(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q53.g);
                    ofFloat.start();
                    return;
                }
                if (this.h3.getReactionsWindow() != null) {
                    this.h3.getReactionsWindow().e();
                }
                this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new n98(this, (byte) 0)).start();
            }
        }
    }

    public final void X0(boolean z) {
        int i;
        if (this.w0 == null) {
            lj5 lj5Var = new lj5(getContext(), 1);
            lj5Var.o(1.0f, -56.0f);
            this.w0 = lj5Var;
            lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.S0.addView(this.w0, uxe.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        lj5 lj5Var2 = this.w0;
        if (z) {
            i = 2131744253;
        } else {
            i = 2131744103;
        }
        lj5Var2.u(ve6.M0(i, null));
        this.w0.w();
    }

    public final void Y0() {
        String str;
        h31 K;
        if (this.w1) {
            return;
        }
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                p76.i1(new cv0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            nhb nhbVar = this.z0;
            if (nhbVar != null) {
                nhbVar.k1 = true;
                nhbVar.U();
            }
            fg7.s1(this.s2).G0().a(this.r1, new j98(this, (byte) 1));
            return;
        }
        p98 p98Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        gl.B3(i, p98Var, null);
        jx0.APP_ERROR.a();
        if (this.r1 >= 0) {
            str = ogc.r(fg7.s1(this.s2).X1(Long.valueOf(this.r1)));
        } else {
            str = "";
        }
        boolean M3 = fg7.s1(this.s2).M3();
        d73 d73Var = this.r0;
        ca8 ca8Var = this.S0;
        if (M3) {
            K = new p31(ca8Var, d73Var).Q(2131624213, 36, gl.T2(ve6.a0(null, null, 2131743405, str)));
        } else {
            K = new p31(ca8Var, d73Var).K(2131624213, gl.T2(ve6.a0(null, null, 2131743405, str)), ve6.M0(2131743406, null), new d98(this, (byte) 11));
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
        xa8 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        nhb nhbVar = this.z0;
        nhbVar.getClass();
        if (j != 0 && storyItem != null) {
            nhb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        dhb dhbVar = nhbVar.o0;
        if (dhbVar != null && (currentPeerView = dhbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            h31 J = new p31(this.S0, this.r0).J(2131624029, ve6.M0(2131748229, null), ve6.M0(2131743196, null), 5000, false, new d98(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        fg7.s1(this.s2).r0(this.r1, 0, null);
    }

    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.s2;
        if (i > 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        gl.e3(new gt0(this, fg7.s1(this.s2), j, !z, str, user), 200L);
    }

    public final void b0() {
        hbb hbbVar = this.u0;
        hbbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(hbbVar, (byte) 1)).setDuration(150L).start();
        int M = gl.M(8.0f);
        hbb hbbVar2 = new hbb(getContext(), this.n1);
        this.u0 = hbbVar2;
        hbbVar2.setPadding(M, M, M, M);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, uxe.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (!fg7.s1(this.s2).k5()) {
            return;
        }
        File f = this.E1.f();
        if (f != null && f.exists()) {
            v98 v98Var = this.P2;
            if (v98Var != null) {
                v98Var.dismiss();
            }
            gl.e3(new d98(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new h98(this, (byte) 2));
        this.S3.addListener(new m98(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(q53.h);
        this.S3.start();
    }

    public final void c1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.c1(boolean):void");
    }

    public final void d0(Runnable runnable) {
        if (fg7.s1(this.s2).x2()) {
            i5.b(this.s2);
            return;
        }
        int i = vja.b0;
        if (i > 0 && this.a3) {
            int i2 = i - 1;
            vja.b0 = i2;
            vja.Q(i2);
            hd hdVar = new hd(0, this.r0, getContext());
            hdVar.setTitle(ve6.M0(2131744534, null));
            hdVar.m(ve6.M0(2131744535, null));
            String M0 = ve6.M0(2131746464, null);
            sd sdVar = new sd(runnable, (byte) 15);
            hdVar.m0 = M0;
            hdVar.n0 = sdVar;
            String M02 = ve6.M0(2131752562, null);
            at7 at7Var = new at7((byte) 28);
            hdVar.o0 = M02;
            hdVar.p0 = at7Var;
            hdVar.show();
            return;
        }
        runnable.run();
    }

    public final void d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.d1():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        dd6 dd6Var;
        boolean z;
        int i3 = nr7.y5;
        long j = 0;
        nhb nhbVar = this.z0;
        boolean z2 = false;
        if (i != i3 && (i != nr7.A5 || nhbVar.O0 != objArr[0])) {
            if (i == nr7.n3) {
                c1(false);
                return;
            } else if (i == nr7.l4) {
                this.A0.b0.invalidate();
                return;
            } else if (i == nr7.G5) {
                h0(true);
                return;
            } else if (i == nr7.c3) {
                vx n = fg7.s1(this.s2).O1().n();
                if (n != null && n.a(this.s2, 1) && this.G1 != null) {
                    cv0 cv0Var = new cv0(this, (byte) 9);
                    Context X = gl.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((ehb) this.G1).h(new p76(n.b(), this.s2, null, X, cv0Var));
                    return;
                }
                return;
            } else if (i == nr7.j3) {
                TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
                if (this.r1 >= 0 && !bgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.v1 != z || this.x1 != bh3.j(P2)) {
                    this.v1 = z;
                    this.x1 = bh3.j(P2);
                    c1(false);
                    h0(true);
                    return;
                }
                return;
            } else if (i == nr7.T) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                    c1(false);
                    return;
                }
                return;
            } else if (i == nr7.F2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (nhbVar != null && (dd6Var = nhbVar.B0) != null && dd6Var.j() == longValue) {
                    c1(false);
                    p98 p98Var = this.R1;
                    if (p98Var != null) {
                        p98Var.Q(true);
                        this.R1.H2(true);
                        h0(true);
                    }
                    k98 k98Var = this.B0;
                    if (k98Var != null) {
                        dd6 dd6Var2 = k98Var.Q;
                        if (dd6Var2 != null) {
                            j = dd6Var2.m();
                        }
                        if (k98Var.I != j) {
                            k98Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == nr7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            } else {
                return;
            }
        }
        sa8 sa8Var = this.G1;
        if (sa8Var == null || !((ehb) sa8Var).d.H0) {
            if (this.A1) {
                h1();
                if (this.q1 == 0) {
                    if (!this.u2) {
                        this.u2 = true;
                        ((ehb) this.G1).j();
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
            TL_stories.PeerStories peerStories = nhbVar.Q0;
            if (peerStories != null) {
                this.I1.U(peerStories, true);
            } else {
                long j2 = this.r1;
                if (j2 != 0) {
                    dbb dbbVar = this.I1;
                    TL_stories.PeerStories x = dbbVar.x(j2);
                    if (x == null) {
                        x = dbbVar.y(j2);
                        z2 = true;
                    }
                    dbbVar.U(x, z2);
                }
            }
            a8 a8Var = this.i1;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.I1.L(this.r1) && this.E1.e && !vja.b()) {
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
        gx1 gx1Var;
        Canvas canvas2;
        gn gnVar;
        gn gnVar2;
        j1();
        if (this.t1 && (gnVar2 = this.G0) != null) {
            gnVar2.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        if (this.t1 && (gnVar = this.H0) != null) {
            gnVar.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        x98 x98Var = this.t0;
        if (z) {
            float measuredWidth = (x98Var.getMeasuredWidth() / 2.0f) + x98Var.getX() + linearLayout.getX();
            float measuredHeight = (x98Var.getMeasuredHeight() / 2.0f) + x98Var.getY() + linearLayout.getY();
            int M = gl.M(24.0f);
            float f = M / 2.0f;
            float S1 = gl.S1(this.m3, measuredWidth - f, q53.g.getInterpolation(this.l3));
            float S12 = gl.S1(this.n3, measuredHeight - f, this.l3);
            int V1 = gl.V1(this.l3, this.o3, M);
            if (this.f3) {
                vl vlVar = this.e3;
                if (vlVar != null) {
                    float f2 = V1;
                    vlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (x98Var.getMeasuredWidth() / 2.0f) + x98Var.getX() + linearLayout.getX();
            float measuredHeight2 = (x98Var.getMeasuredHeight() / 2.0f) + x98Var.getY() + linearLayout.getY();
            int M2 = gl.M(120.0f);
            if (!this.f3) {
                float f4 = M2;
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
                xl xlVar = this.c3;
                if (xlVar != null) {
                    float f8 = M2 / 2.0f;
                    xlVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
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
        p98 p98Var = this.R1;
        if (p98Var != null) {
            gx1 gx1Var2 = p98Var.n2;
            gx1 gx1Var3 = p98Var.o2;
            if (p98Var.getAlpha() != 0.0f && (gx1Var = p98Var.f1) != null && gx1Var.getParent() != null && p98Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(p98Var.f1.getX() + gx1Var2.getX() + gx1Var3.getX() + p98Var.getX(), p98Var.f1.getY() + gx1Var2.getY() + gx1Var3.getY() + p98Var.getY());
                if (p98Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, p98Var.getMeasuredWidth(), p98Var.getMeasuredHeight(), (int) (p98Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                p98Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y89 y89Var;
        y89 y89Var2;
        h25 h25Var;
        float M;
        float f;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        p98 p98Var = this.R1;
        Paint paint = this.d2;
        x98 x98Var = this.t0;
        va8 va8Var = this.n1;
        if (view == p98Var) {
            float f2 = this.g2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            wa8 wa8Var = this.E1;
            if (i > 0 && !wa8Var.f) {
                va8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), va8Var.l);
            }
            RectF rectF = va8Var.h;
            RectF rectF2 = va8Var.i;
            RectF rectF3 = va8Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + gl.M(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float M2 = gl.M(40.0f);
            if (!wa8Var.f) {
                if (this.I2) {
                    M2 += gl.M(46.0f);
                }
                if (this.J2 && this.t1) {
                    M2 += gl.M(46.0f);
                }
                if (x98Var != null && x98Var.getVisibility() == 0) {
                    M2 = (M2 - gl.M(40.0f)) + x98Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = gl.M(46.0f);
                M2 = gl.M(46.0f);
                fn7 fn7Var = this.Q1;
                if (fn7Var != null && fn7Var.getVisibility() == 0) {
                    M2 += gl.M(46.0f);
                }
            }
            rectF2.set(gl.M(10.0f) + M, ((this.R1.getY() + this.R1.getMeasuredHeight()) - gl.M(5.0f)) - gl.M(38.0f), (getMeasuredWidth() - gl.M(10.0f)) - M2, (this.R1.getY() + this.R1.getMeasuredHeight()) - gl.M(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * M);
            if (this.R1.getMeasuredHeight() > gl.M(50.0f)) {
                f = ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - gl.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.R1.getEditField().setTranslationY(of4.A(1.0f, this.g2, -gl.M(2.0f), f));
            float M3 = gl.M(50.0f) / 2.0f;
            gl.W1(this.g2, rectF2, va8Var.h, rectF3);
            ul0 ul0Var = this.b2;
            if (ul0Var != null) {
                ul0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                ul0Var.s(M3);
                ul0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                ul0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (p98Var != null && p98Var.V0(view)) {
            float M4 = gl.M(30.0f);
            RectF rectF4 = va8Var.k;
            RectF rectF5 = va8Var.k;
            rectF4.set(0.0f, view.getY() + gl.M(1.0f), getWidth(), gl.M(20.0f) + getHeight());
            this.Q3.rewind();
            this.Q3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q3);
            ul0 ul0Var2 = this.c2;
            if (ul0Var2 != null) {
                ul0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                ul0Var2.t(M4, M4, M4, M4);
                ul0Var2.setAlpha(255);
                ul0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.V1 && this.R1 != null) {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-y89Var.getMeasuredHeight())) - gl.M(18.0f));
            } else {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (x98Var.getY() + (-(y89Var2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - gl.M(18.0f));
                } else {
                    ca8 ca8Var = this.S0;
                    if (view == ca8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (h25Var = this.w3) != null && !h25Var.r) {
                        RecordingCanvas i2 = h25Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(yn2.f(0.2f, -16777216, -1));
                        i2.translate(ca8Var.getX(), ca8Var.getY());
                        view.draw(i2);
                        h25Var.j();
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
        ua8 ua8Var = this.e1;
        bc0 bc0Var = this.d1;
        if (i4 >= 0) {
            if (j == bgc.h(this.s2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.s1 = z5;
            TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(this.r1));
            TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
            if (!bgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.v1 = z6;
            this.x1 = bh3.j(P2);
            bc0Var.q(X1);
            ua8Var.a.getImageReceiver().U(X1, bc0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (!this.I1.g(j)) {
                boolean z7 = r11.a;
            } else {
                this.r3 = true;
            }
            TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
            boolean V = ae2.V(M0);
            this.u1 = !V;
            if (!V && fg7.s1(this.s2).N0(-this.r1) == null) {
                vi7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.u1 && !ae2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.v1 = z;
            this.x1 = fg7.s1(this.s2).M1(this.r1);
            bc0Var.p(M0);
            ua8Var.a.getImageReceiver().U(M0, bc0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            dbb dbbVar = this.I1;
            long j2 = this.r1;
            gl6 gl6Var = dbbVar.m;
            koc kocVar = (koc) gl6Var.f(j2);
            if (kocVar == null) {
                kocVar = new koc(dbbVar.a, j2, dbbVar);
                gl6Var.k(j2, kocVar);
            }
            kocVar.b(true);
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
        ca8 ca8Var = this.S0;
        nhb nhbVar = this.z0;
        int i5 = 8;
        wa8 wa8Var = this.E1;
        if (z8) {
            r0();
            if (this.R1 == null && (this.u1 || wa8Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat M02 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                p98 p98Var = this.R1;
                if (wa8Var.f || (!A0() && this.u1 && (ae2.q(M02) || ae2.s0(M02)))) {
                    i5 = 0;
                }
                p98Var.setVisibility(i5);
                p98 p98Var2 = this.R1;
                boolean z9 = wa8Var.f;
                v0(true);
                p98Var2.U1(z9);
                p98 p98Var3 = this.R1;
                if (wa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                p98Var3.b2(z4, true);
                gv3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = wa8Var.a;
                nhbVar.getClass();
                editField.setText(nhb.y(j3, storyItem));
                this.R1.M1(this.s2, this.r1);
                this.R1.C2(M02, null);
            }
            gn gnVar = this.G0;
            d73 d73Var = this.r0;
            if (gnVar == null) {
                gn gnVar2 = new gn(false, false, false);
                this.G0 = gnVar2;
                x98 x98Var = this.t0;
                gnVar2.setCallback(x98Var);
                this.G0.u(d73Var.i(ctb.G6));
                this.G0.w(gl.M(14.0f));
                this.I0 = new lm(x98Var);
            }
            x98 x98Var2 = this.F0;
            if (x98Var2 != null && this.H0 == null) {
                gn gnVar3 = new gn(false, false, false);
                this.H0 = gnVar3;
                gnVar3.setCallback(x98Var2);
                this.H0.u(d73Var.i(ctb.G6));
                this.H0.w(gl.M(14.0f));
                this.J0 = new lm(x98Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            ca8Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z10 = wa8Var.f;
            x98 x98Var3 = this.M1;
            if (z10) {
                x98Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                x98Var3.setVisibility(0);
                p98 p98Var4 = this.R1;
                if (p98Var4 != null) {
                    p98Var4.setVisibility(8);
                }
            }
            p98 p98Var5 = this.R1;
            if (p98Var5 != null) {
                boolean z11 = wa8Var.f;
                v0(true);
                p98Var5.U1(z11);
                p98 p98Var6 = this.R1;
                if (wa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p98Var6.b2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(nhbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (nhbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (nhbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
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
            ca8Var.invalidate();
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
                if ((this.v1 && !wa8Var.f) || this.w1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            ddb ddbVar = this.Z1;
            if (ddbVar != null) {
                ddbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            p98 p98Var7 = this.R1;
            if (p98Var7 != null) {
                if (!A0() && !ogc.C(this.r1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                p98Var7.setVisibility(i2);
                p98 p98Var8 = this.R1;
                boolean z12 = wa8Var.f;
                v0(true);
                p98Var8.U1(z12);
                p98 p98Var9 = this.R1;
                if (wa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p98Var9.b2(z2, true);
                gv3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = wa8Var.a;
                nhbVar.getClass();
                editField2.setText(nhb.y(j4, storyItem2));
                this.R1.M1(this.s2, this.r1);
                TLRPC.UserFull Y1 = fg7.s1(this.s2).Y1(this.r1);
                if (Y1 != null) {
                    this.R1.C2(null, Y1);
                } else {
                    fg7.s1(this.s2).f3(fg7.s1(this.s2).X1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            x98 x98Var4 = this.M1;
            if (x98Var4 != null) {
                x98Var4.setVisibility(8);
            }
            ca8Var.invalidate();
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
                textView.setText(ve6.M0(2131748569, null));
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
                i = 2131744311;
            } else {
                i = 2131744139;
            }
            textView.setText(ve6.M0(i, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(ve6.M0(2131744138, null));
        }
    }

    public final void f0() {
        ga8 ga8Var = this.A0;
        if (ga8Var.W.w()) {
            ga8Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        nhb nhbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((cbb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == nhbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(nhbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (nhbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (nhbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = nhbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !nhbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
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
            ((ehb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var != null && this.s3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(nhb.B1 - 0.2f) < 0.05f) {
                    this.t3.setSubtext(ve6.M0(2131743218, null));
                } else if (Math.abs(nhb.B1 - 0.5f) < 0.05f) {
                    this.t3.setSubtext(ve6.M0(2131743220, null));
                } else if (Math.abs(nhb.B1 - 1.0f) < 0.05f) {
                    this.t3.setSubtext(ve6.M0(2131743221, null));
                } else if (Math.abs(nhb.B1 - 1.5f) < 0.05f) {
                    this.t3.setSubtext(ve6.M0(2131743222, null));
                } else {
                    int i = (Math.abs(nhb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(nhb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.t3;
                    if (i < 0) {
                        a8Var2.setSubtext(ve6.M0(2131743219, null));
                    } else {
                        a8Var2.setSubtext(ve6.a0(null, null, 2131743223, xta.a(nhb.B1).concat("x")));
                    }
                }
            }
            this.s3.E0(z, nhb.B1);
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
        ca8 ca8Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(ca8Var.getWidth(), ca8Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public dbb getStoriesController() {
        return fg7.s1(this.s2).O1();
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
            d98 d98Var = this.E3;
            gl.r(d98Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.Q(true);
            boolean z2 = this.v1;
            wa8 wa8Var = this.E1;
            if ((z2 && !wa8Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.W1(" ", z);
            } else if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.W1(l4b.S0(ve6.a0(null, null, 2131743573, ve6.E(this.x1, ','))), z);
            } else {
                if (!wa8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.a3 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = ve6.a0(null, null, 2131744537, String.format(locale, "%02d:%02d", 99, 99));
                        this.R1.setEnabled(true);
                        int i5 = ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.R1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.R1.getEditField().getMeasuredWidth() ? 0 : -1));
                        p98 p98Var = this.R1;
                        if (i5 >= 0) {
                            String a02 = ve6.a0(null, null, 2131744537, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            p98Var.e = a02;
                            p98Var.f = format;
                            p98Var.y2(z);
                        } else {
                            p98Var.W1(ve6.a0(null, null, 2131744538, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        gl.e3(d98Var, 1000L);
                        return;
                    }
                }
                this.a3 = false;
                this.R1.setEnabled(true);
                boolean z3 = wa8Var.f;
                p98 p98Var2 = this.R1;
                if (z3) {
                    long starsPrice = p98Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    p98 p98Var3 = this.R1;
                    if (i6 > 0) {
                        p98Var3.W1(l4b.Y0(false, ve6.a0(null, null, 2131751961, ve6.E((int) starsPrice, ',')), this.R1.j7), z);
                        zn2 zn2Var = this.R1.j7[0];
                        if (zn2Var != null) {
                            zn2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    p98Var3.W1(ve6.M0(2131751962, null), z);
                    return;
                }
                if (this.u1) {
                    i = 2131745969;
                } else {
                    i = 2131745974;
                }
                p98Var2.W1(ve6.M0(i, null), z);
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        wab wabVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        nhb nhbVar = this.z0;
        if (nhbVar.N0) {
            if (!nhbVar.S0) {
                arrayList.add(nhbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (wabVar = nhbVar.O0) != null) {
                if (wabVar instanceof qab) {
                    arrayList3.clear();
                    ArrayList E = fg7.s1(this.s2).O1().E(this.r1);
                    String str = ((qab) nhbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            cbb cbbVar = (cbb) E.get(i2);
                            cdb cdbVar = cbbVar.c;
                            if (cdbVar != null && !cdbVar.g && TextUtils.equals(cdbVar.K0, str)) {
                                arrayList3.add(cbbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    a87 f = nhbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (nhbVar.O0 != null) {
                while (i < nhbVar.O0.i.size()) {
                    arrayList.add(((a87) nhbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = nhbVar.Q0;
                if (peerStories != null && bh3.n(peerStories.peer) == this.r1) {
                    x = nhbVar.Q0;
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
                y89 y89Var = this.h3;
                if (i > 0) {
                    gl.u1(y89Var.getReactionsWindow().c);
                    return true;
                }
                y89Var.getReactionsWindow().d();
                return true;
            }
            W0(false);
            return true;
        }
        aa8 aa8Var = this.Z0;
        if (aa8Var != null) {
            lj5 lj5Var = aa8Var.c;
            if (lj5Var != null) {
                lj5Var.f(true);
                aa8Var.c = null;
            }
            aa8Var.b = null;
            aa8Var.invalidate();
            aa8Var.b(false);
        }
        ga8 ga8Var = this.A0;
        if (ga8Var.W.w()) {
            ga8Var.W.e(false);
            return true;
        }
        lj5 lj5Var2 = this.v0;
        if (lj5Var2 != null) {
            lj5Var2.f(true);
        }
        lj5 lj5Var3 = this.w0;
        if (lj5Var3 != null) {
            lj5Var3.f(true);
        }
        mj5 mj5Var = this.M2;
        if (mj5Var != null) {
            mj5Var.a();
        }
        ra8 ra8Var = this.j1;
        if (ra8Var != null && ra8Var.a) {
            ra8Var.a();
            return true;
        }
        p98 p98Var = this.R1;
        if (p98Var != null && p98Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = ve6.M0(2131751352, null);
                hdVar.U = ve6.M0(2131751353, null);
            } else {
                hdVar.S = ve6.M0(2131751349, null);
                hdVar.U = ve6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ve6.M0(2131751351, null), new b98(this, (byte) 1));
            alertDialog$Builder.g(ve6.M0(2131751728, null), null);
            ((ehb) this.G1).h(hdVar);
            return true;
        }
        y89 y89Var2 = this.V1;
        if (y89Var2 != null && y89Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        p98 p98Var2 = this.R1;
        if (p98Var2 != null && p98Var2.U0()) {
            int i2 = this.o2;
            p98 p98Var3 = this.R1;
            if (i2 > 0) {
                gl.u1(p98Var3.getEmojiView());
                return true;
            }
            p98Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= gl.M(20.0f)) {
            p98 p98Var4 = this.R1;
            if (p98Var4 != null) {
                long j = this.r1;
                TL_stories.StoryItem storyItem = this.E1.a;
                Editable editText = p98Var4.getEditText();
                this.z0.getClass();
                nhb.N(j, storyItem, editText);
            }
            gl.u1(this.R1);
            return true;
        } else if (ga8Var.getVisibility() != 0 || ga8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            ga8Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
    }

    public final void i1(boolean z) {
        String M0;
        int i;
        a02 a02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        wa8 wa8Var = this.E1;
        TL_stories.StoryItem storyItem = wa8Var.a;
        if (storyItem == null) {
            storyItem = wa8Var.c;
        }
        boolean z5 = this.t1;
        if (z5 || this.s1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                nhb nhbVar = this.z0;
                x98 x98Var = this.t0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    gn gnVar = this.H0;
                    if (gnVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.L0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        gnVar.t(num, z4, true);
                        this.L0 = true;
                    } else {
                        this.L0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        gn gnVar2 = this.G0;
                        String num2 = Integer.toString(i3);
                        if (z && this.K0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gnVar2.t(num2, z3, true);
                        this.K0 = true;
                        z2 = true;
                    } else {
                        this.K0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        lm lmVar = this.I0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        lmVar.e(true, f2);
                        lm lmVar2 = this.J0;
                        if (lmVar2 != null) {
                            if (this.L0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            lmVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    if ((!this.u1 || (!ae2.q(M03) && !ae2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.q2;
                        if (nhbVar.O0 == null) {
                            M02 = ve6.M0(2131747846, null);
                        } else {
                            M02 = ve6.M0(2131747845, null);
                        }
                        textView.setText(M02);
                        this.q2.setTranslationX(gl.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new zn2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) gl.p0(storyItem.views.views_count, 0));
                        this.q2.setText(spannableStringBuilder);
                    } else {
                        this.q2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = x98Var.getLayoutParams();
                    float M = gl.M(40.0f);
                    if (this.K0) {
                        f = this.G0.d + gl.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = gl.M(40.0f) + x98Var.getLayoutParams().width;
                    x98 x98Var2 = this.F0;
                    if (x98Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = x98Var2.getLayoutParams();
                        float M2 = gl.M(40.0f);
                        if (this.L0) {
                            f4 = this.H0.d + gl.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += x98Var2.getLayoutParams().width;
                        x98Var2.requestLayout();
                    }
                    this.M1.requestLayout();
                    x98Var.requestLayout();
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = wa8Var.a;
                    aa8 aa8Var = this.Z0;
                    if (storyItem2 == null) {
                        aa8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < aa8Var.getChildCount(); i4++) {
                        if (aa8Var.getChildAt(i4) instanceof cfb) {
                            ((cfb) aa8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = fg7.s1(this.s2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.r2.b(i7, this.s2, b2);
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
                        a02Var = this.r2;
                        if (i8 >= i) {
                            break;
                        }
                        a02Var.b(i8, this.s2, null);
                        i8++;
                    }
                    a02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        zn2 zn2Var = new zn2(2131231987, 0);
                        zn2Var.y = -53704;
                        zn2Var.n = gl.M(0.2f);
                        spannableStringBuilder2.setSpan(zn2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        zn2 zn2Var2 = new zn2(2131231978, 0);
                        zn2Var2.y = -14161823;
                        zn2Var2.n = gl.M(0.2f);
                        spannableStringBuilder2.setSpan(zn2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder2);
                    a02 a02Var2 = this.r2;
                    if (i7 == 0) {
                        a02Var2.setVisibility(8);
                        this.q2.setTranslationX(gl.M(16.0f));
                    } else {
                        a02Var2.setVisibility(0);
                        this.q2.setTranslationX(gl.M(10.0f) + pp1.h(i7, 1, gl.M(20.0f), gl.M(24.0f) + gl.M(13.0f)));
                    }
                    this.v2.setVisibility(0);
                } else {
                    TextView textView2 = this.q2;
                    if (nhbVar.O0 == null) {
                        M0 = ve6.M0(2131747846, null);
                    } else {
                        M0 = ve6.M0(2131747845, null);
                    }
                    textView2.setText(M0);
                    this.q2.setTranslationX(gl.M(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                }
                x98Var.getLayoutParams().width = gl.M(40.0f);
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
            r41 r41Var = new r41(this, getContext(), this.r0);
            this.y2 = r41Var;
            r41Var.d3 = new t98(this);
            r41Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            r41 r41Var2 = this.y2;
            r41Var2.X0 = true;
            r41Var2.v0();
            r41 r41Var3 = this.y2;
            r41Var3.Y0 = new u98(this);
            r41Var3.j0().setText(this.R1.getFieldText());
        }
    }

    public final void j1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        p98 p98Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        x98 x98Var;
        ImageView imageView;
        ga8 ga8Var;
        x98 x98Var2;
        boolean z2;
        float f11;
        y89 y89Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((ehb) this.G1).d.W;
        if (this.B2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lm lmVar = this.E2;
        lmVar.e(false, f);
        int i4 = this.j2;
        if (i4 != 0 && this.k2) {
            f2 = aze.a(this.x2 / i4, 0.0f, 1.0f);
        } else if (this.l2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        lm lmVar2 = this.M3;
        float f16 = lmVar2.c;
        lm lmVar3 = this.N3;
        float f17 = lmVar3.c;
        lm lmVar4 = this.O3;
        float f18 = lmVar4.c;
        if (this.w2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        lmVar2.e(false, f3);
        if (!this.Y2) {
            p98 p98Var2 = this.R1;
            if (p98Var2 != null && !TextUtils.isEmpty(p98Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            lmVar3.e(false, f14);
        }
        p98 p98Var3 = this.R1;
        if (p98Var3 != null && p98Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        lmVar4.e(false, f4);
        final p98 p98Var4 = this.R1;
        if (p98Var4 != null) {
            xa8 xa8Var = p98Var4.c8;
            f5 = 1.0f;
            int backgroundTop = p98Var4.getBackgroundTop();
            int i5 = p98Var4.Z7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (p98Var4.I2 + i5) - backgroundTop;
                p98Var4.setAnimatedTop(i6);
                xa8Var.L2 = true;
                ValueAnimator valueAnimator = xa8Var.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xa8Var.U1.cancel();
                }
                View view = p98Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    p98Var4.v2.setTranslationY(((1.0f - p98Var4.getTopViewEnterProgress()) * p98Var4.v2.getLayoutParams().height) + p98Var4.I2);
                }
                xa8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                xa8Var.U1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        p98 p98Var5 = p98Var4;
                        switch (b) {
                            case 0:
                                p98Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xa8 xa8Var2 = p98Var5.c8;
                                xa8Var2.L2 = true;
                                xa8Var2.invalidate();
                                p98Var5.invalidate();
                                return;
                            default:
                                p98Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                xa8Var.U1.addListener(new gd5(p98Var4, (byte) 29));
                xa8Var.U1.setDuration(250L);
                xa8Var.U1.setInterpolator(cc2.V);
                xa8Var.U1.start();
                p98Var4.Z7 = 0;
            }
            if (p98Var4.c4) {
                float scrollY = (p98Var4.b8 - p98Var4.F0.getScrollY()) + (p98Var4.a8 - p98Var4.F0.getMeasuredHeight());
                iy1 iy1Var = p98Var4.F0;
                iy1Var.setOffsetY(iy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(p98Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        p98 p98Var5 = p98Var4;
                        switch (b) {
                            case 0:
                                p98Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xa8 xa8Var2 = p98Var5.c8;
                                xa8Var2.L2 = true;
                                xa8Var2.invalidate();
                                p98Var5.invalidate();
                                return;
                            default:
                                p98Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = p98Var4.Y7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                p98Var4.Y7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(cc2.V);
                ofFloat2.start();
                p98Var4.c4 = false;
                xa8Var.j1();
            }
            p98Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        p98 p98Var5 = this.R1;
        if (p98Var5 != null && p98Var5.U0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.n2;
        Paint paint = this.d2;
        if (z3) {
            paint.setColor(yn2.f(this.g2, -14933463, ctb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.T3) * of4.z(f19, this.h2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(yn2.o(-16777216, (int) ((f5 - this.T3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.L2;
        nhb nhbVar = this.z0;
        if (z4 || this.P3 != nhbVar.e0 || lmVar.c != this.G2 || this.i2 != this.x2 || f2 != this.g2 || f15 != this.h2 || f16 != lmVar2.c || z || f18 != lmVar4.c || f17 != lmVar3.c) {
            this.L2 = false;
            this.i2 = this.x2;
            int i7 = (lmVar.c > this.G2 ? 1 : (lmVar.c == this.G2 ? 0 : -1));
            ca8 ca8Var = this.S0;
            if (i7 != 0) {
                ca8Var.invalidate();
            }
            if (f15 != 0.0f) {
                ca8Var.setLayerType(2, null);
            } else {
                ca8Var.setLayerType(0, null);
            }
            this.G2 = lmVar.c;
            this.h2 = f15;
            this.g2 = f2;
            this.P3 = nhbVar.e0;
            float height = this.x2 - (getHeight() - ca8Var.getBottom());
            if (this.R1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = p98Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.e2 - (getHeight() - ca8Var.getBottom());
            p98 p98Var6 = this.R1;
            if (p98Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = p98Var6.getHeightWithTopView();
                if (this.l2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            p98 p98Var7 = this.R1;
            if (p98Var7 != null) {
                if (this.T1 != null) {
                    ImageView suggestButton = p98Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.T1.p(1.0f, -(gl.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.T1.setTranslationY(-((getHeight() - this.R1.getY()) + gl.M(6.0f)));
                }
                gv3 editField = this.R1.getEditField();
                zca senderSelectView = this.R1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float S1 = gl.S1(0.88f, 1.0f, f2);
                    editField.setScaleX(S1);
                    editField.setScaleY(S1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float S12 = gl.S1(0.8f, f13, f2);
                    senderSelectView.setScaleX(S12);
                    senderSelectView.setScaleY(S12);
                    senderSelectView.setTranslationY(gl.V1(f2, -gl.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.n2) {
                M = 0.0f;
            } else {
                M = gl.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.n2 && !this.l2) {
                i = gl.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (gl.M(f8) * f2) + max3;
            k98 k98Var = this.B0;
            eu euVar = k98Var.c;
            k98Var.L = M2;
            if (Math.abs(k98Var.M - max4) > 0.1f) {
                k98Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                euVar.setPadding(gl.M(8.0f), Math.max(0, ((int) max4) - euVar.getTop()) + gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
                if (!euVar.canScrollVertically(1)) {
                    k98Var.d.g1(0, gl.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            k98Var.setTranslationY(-k98Var.L);
            k98Var.invalidate();
            ed6 ed6Var = nhbVar.E0;
            if (ed6Var != null) {
                ed6Var.setKeyboardOffset(max);
            }
            y89 y89Var2 = this.V1;
            wa8 wa8Var = this.E1;
            if (y89Var2 != null) {
                if (this.g2 > 0.0f && (wa8Var == null || !wa8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                y89Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                x98Var = this.F0;
                imageView = this.D0;
                ga8Var = this.A0;
                x98Var2 = this.t0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.M1 && childAt.getTag(2131296593) == null && childAt != ga8Var.W.m(getContext())) {
                    p98 p98Var8 = this.R1;
                    if (p98Var8 != null && childAt == p98Var8.getEmojiView()) {
                        childAt.setTranslationY(this.R1.getEmojiView().getMeasuredHeight() - this.x2);
                    } else if (childAt instanceof mj5) {
                        mj5 mj5Var = (mj5) childAt;
                        View view2 = mj5Var.c;
                        if (view2 != null) {
                            mj5Var.d(view2);
                        }
                    } else if (childAt != this.z2 && childAt != ca8Var && childAt != imageView && childAt != this.E0 && childAt != x98Var && childAt != this.M2 && childAt != this.T1 && childAt != x98Var2 && ((y89Var = this.h3) == null || y89Var.getReactionsWindow() == null || childAt != this.h3.getReactionsWindow().c)) {
                        float f20 = this.g2;
                        f20 = (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.A2) * f21) - (gl.M(7.0f) * f20)) - this.x2) - (gl.M(f10) * f21)) - (gl.M(20.0f) * nhbVar.e0);
                        if (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) {
                            M3 += this.x2;
                        }
                        if (this.n2) {
                            f12 = (1.0f - this.h2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.R2) {
                            M3 = nhbVar.e0 * (-gl.M(20.0f));
                        }
                        if (childAt == this.T2) {
                            M3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 = this.g2;
                            childAt.invalidate();
                        }
                        if (childAt == this.S1) {
                            M3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 *= this.g2;
                        }
                        if (childAt == this.V1) {
                            float f22 = (1.0f - lmVar3.c) * (1.0f - f18) * (1.0f - lmVar2.c) * this.g2;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.V1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            p98 p98Var9 = this.R1;
                            if (p98Var9 == null || childAt != p98Var9.D2) {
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
            x98Var2.setAlpha((1.0f - this.T3) * f26);
            if (x98Var != null) {
                x98Var.setAlpha((1.0f - this.T3) * f26);
            }
            for (int i9 = 0; i9 < ca8Var.getChildCount(); i9++) {
                View childAt2 = ca8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.C0) {
                    ua8 ua8Var = this.e1;
                    b6 b6Var = this.o0;
                    if (childAt2 != ua8Var && childAt2 != this.m0 && childAt2 != this.n0 && childAt2 != b6Var && childAt2 != this.M1 && childAt2 != ga8Var && childAt2 != this.s0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.U2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.T3;
                        if (childAt2 == ga8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.R1 != null) {
                float M4 = gl.M(40.0f);
                if (!wa8Var.f) {
                    if (this.I2) {
                        M4 += gl.M(46.0f);
                    }
                    if (this.J2 && this.t1) {
                        M4 += gl.M(46.0f);
                    }
                    if (x98Var2.getVisibility() == 0) {
                        M4 = (M4 - gl.M(40.0f)) + x98Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = gl.M(46.0f);
                    M4 = gl.M(46.0f);
                    fn7 fn7Var = this.Q1;
                    if (fn7Var != null && fn7Var.getVisibility() == 0) {
                        M4 += gl.M(46.0f);
                    }
                    f25 = M5;
                }
                p98 p98Var10 = this.R1;
                float f28 = -gl.M(10.0f);
                float f29 = -(gl.M(10.0f) + M4 + f25);
                float f30 = this.g2;
                if ((this.I2 || this.u1) && !wa8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p98Var10.S1(f28, f29, f30, z2);
                if (this.R1.getEmojiView() != null) {
                    this.R1.getEmojiView().setAlpha(this.g2);
                }
            }
        }
    }

    public final void k0() {
        if (this.N1 == null && getContext() != null) {
            fo2 fo2Var = new fo2(getContext(), this.x3);
            this.N1 = fo2Var;
            fo2Var.setOnClickListener(new e98(this, (byte) 5));
            addView(this.N1, uxe.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void l0() {
        d73 d73Var = this.r0;
        p98 p98Var = new p98(this, gl.X(getContext()), this, new bv0(d73Var, (byte) 4));
        this.R1 = p98Var;
        gv3 editField = p98Var.getEditField();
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
        this.R1.setDelegate(new q98(this));
        setDelegate(this.R1);
        p98 p98Var2 = this.R1;
        p98Var2.i6 = false;
        p98Var2.j6 = true;
        if (this.E1.f) {
            p98Var2.G1(false, false, false);
        } else {
            p98Var2.G1(true, true, false);
        }
        this.R1.updateColors();
        p98 p98Var3 = this.R1;
        p98Var3.k6 = true;
        addView(p98Var3, uxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.H2(false);
        }
        this.R1.v3 = this.p2;
        m30 m30Var = this.C2;
        ((ArrayList) m30Var.g).add(this.S0);
        ((ArrayList) m30Var.g).add(this);
        if (this.Q0) {
            this.R1.j1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        j02 j02Var = new j02(getContext(), d73Var, this.x3, this.v3);
        this.S1 = j02Var;
        j02Var.setOnClickListener(new b98(this, (byte) 2));
        addView(this.S1, uxe.e(57, 300, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        ddb ddbVar = new ddb(getContext(), this.r0);
        this.Z1 = ddbVar;
        ddbVar.setOnClickListener(new e98(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, uxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        boolean z;
        if (this.Q1 == null && getContext() != null) {
            fn7 fn7Var = new fn7(getContext(), this.x3);
            this.Q1 = fn7Var;
            fn7Var.setOnClickListener(new e98(this, (byte) 9));
            fn7 fn7Var2 = this.Q1;
            dd6 dd6Var = dd6.N;
            boolean z2 = true;
            if (dd6Var != null && dd6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            fn7Var2.b(z, false);
            fn7 fn7Var3 = this.Q1;
            dd6 dd6Var2 = dd6.N;
            if (dd6Var2 != null && !dd6Var2.G) {
                z2 = false;
            }
            fn7Var3.a(z2, false);
            addView(this.Q1, uxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void o0() {
        if (this.P1 == null && getContext() != null) {
            this.O1 = new iz7(getContext(), this.s2);
            jz7 jz7Var = new jz7(getContext(), this.O1, this.x3);
            this.P1 = jz7Var;
            jz7Var.setOnClickListener(new e98(this, (byte) 10));
            this.P1.setOnLongClickListener(new g98(this, (byte) 1));
            addView(this.P1, uxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.O1, uxe.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        p98 p98Var = this.R1;
        if (p98Var != null) {
            p98Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((g89) arrayList.get(i)).b(true);
                i++;
            } else {
                nr7.f(this.s2).b(this, nr7.T);
                nr7.f(this.s2).b(this, nr7.F2);
                nr7.f(this.s2).b(this, nr7.y5);
                nr7.f(this.s2).b(this, nr7.n3);
                nr7.f(this.s2).b(this, nr7.A5);
                nr7.f(this.s2).b(this, nr7.G5);
                nr7.f(this.s2).b(this, nr7.c3);
                nr7.f(this.s2).b(this, nr7.j3);
                nr7.f(this.s2).b(this, nr7.E);
                nr7.e().b(this, nr7.l4);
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
        p98 p98Var = this.R1;
        if (p98Var != null) {
            p98Var.i1();
        }
        vl vlVar = this.e3;
        if (vlVar != null) {
            vlVar.o(this);
            this.e3 = null;
        }
        xl xlVar = this.c3;
        if (xlVar != null) {
            xlVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((g89) arrayList.get(i)).b(false);
                i++;
            } else {
                nr7.f(this.s2).n(this, nr7.T);
                nr7.f(this.s2).n(this, nr7.F2);
                nr7.f(this.s2).n(this, nr7.y5);
                nr7.f(this.s2).n(this, nr7.n3);
                nr7.f(this.s2).n(this, nr7.A5);
                nr7.f(this.s2).n(this, nr7.G5);
                nr7.f(this.s2).n(this, nr7.c3);
                nr7.f(this.s2).n(this, nr7.j3);
                nr7.f(this.s2).n(this, nr7.E);
                nr7.e().n(this, nr7.l4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), gl.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.onMeasure(int, int):void");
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
        imageView.setImageResource(2131231983);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextColor(-8026747);
        this.X1.setTextSize(1, 16.0f);
        TextView textView2 = this.X1;
        if (this.u1) {
            i = 2131744311;
        } else {
            i = 2131744139;
        }
        textView2.setText(ve6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.Y1 = textView3;
        textView3.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView4 = this.Y1;
        int M = gl.M(40.0f);
        textView4.setBackground(ctb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        f4f.a(this.Y1);
        this.Y1.setText(ve6.M0(2131744138, null));
        this.Y1.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        this.W1.addView(imageView, uxe.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, uxe.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, uxe.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, uxe.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        wb wbVar = new wb(getContext(), (byte) 29);
        this.R2 = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(yn2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(ve6.M0(2131744137, null));
        addView(this.R2, uxe.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        x98 x98Var = new x98(this, getContext(), (byte) 0);
        this.M1 = x98Var;
        x98Var.setClickable(true);
        addView(this.M1, uxe.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        m81 m81Var = new m81(this, getContext());
        this.v2 = m81Var;
        m81Var.setOnClickListener(new e98(this, (byte) 8));
        this.M1.addView(this.v2, uxe.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        a02 a02Var = new a02((byte) 1, getContext(), false);
        this.r2 = a02Var;
        a02Var.setAvatarsTextSize(gl.M(18.0f));
        this.M1.addView(this.r2, uxe.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, uxe.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        m81 m81Var2 = this.v2;
        int M = gl.M(15.0f);
        int o = yn2.o(-1, 120);
        m81Var2.setBackground(ctb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(ctb.N(yn2.o(-1, 120), -gl.M(2.0f), -gl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!A0() && !this.E1.f) {
            boolean p = bgc.h(this.s2).p();
            d73 d73Var = this.r0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ve6.M0(2131744536, null), false, d73Var).setOnClickListener(new e98(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            l98 l98Var = new l98(getContext().getDrawable(2131232389), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ve6.M0(2131744536, null), false, d73Var);
            c.setOnClickListener(new e98(this, (byte) 13));
            c.setIcon(l98Var);
        }
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = fg7.s1(i).e0;
        this.a1.b = i;
        y89 y89Var = this.V1;
        if (y89Var != null) {
            y89Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        y89 y89Var2 = this.h3;
        if (y89Var2 != null) {
            y89Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(sa8 sa8Var) {
        this.G1 = sa8Var;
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
                g87 g87Var = this.L3;
                if (z) {
                    gl.r(g87Var);
                    gl.e3(g87Var, 250L);
                    return;
                }
                gl.r(g87Var);
                nhb nhbVar = ((ehb) this.G1).d;
                nhbVar.l1 = true;
                nhbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            ml mlVar = this.U0;
            if (z) {
                mlVar.x0();
                mlVar.u0 = false;
            } else {
                mlVar.w0(false);
                mlVar.u0 = true;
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
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0(2131744099, null));
        int i = ctb.G6;
        d73 d73Var = this.r0;
        aub.X(textView, i, d73Var);
        TextView textView2 = new TextView(getContext());
        f4f.a(textView2);
        textView2.setText(ve6.M0(2131754215, null));
        int i2 = ctb.Ji;
        aub.X(textView2, i2, d73Var);
        textView2.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 15.0f);
        int M = gl.M(8.0f);
        int i3 = ctb.Fi;
        int v0 = ctb.v0(i3, d73Var);
        int o = yn2.o(ctb.v0(i2, d73Var), 30);
        rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
        wtb M2 = aub.M(i3);
        wtb g = aub.g(i2, 30);
        textView2.setBackground(i0);
        aub.j(textView2, i0, M2, g, d73Var);
        textView2.setOnClickListener(new e98(this, (byte) 6));
        linearLayout.addView(textView, uxe.o(-1, -2));
        linearLayout.addView(textView2, uxe.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        if (A0()) {
            i = 2131751521;
        } else {
            i = 2131751444;
        }
        String M0 = ve6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (A0()) {
            i2 = 2131751522;
        } else {
            i2 = 2131751445;
        }
        hdVar.U = ve6.M0(i2, null);
        alertDialog$Builder.j(ve6.M0(2131751555, null), new b98(this, (byte) 0));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new at7((byte) 27));
        ((ehb) this.G1).h(hdVar);
        hdVar.h();
    }

    public final boolean v0(boolean z) {
        dd6 dd6Var;
        TLRPC.Peer l;
        long e = bgc.h(this.s2).e();
        int i = (this.r1 > 0L ? 1 : (this.r1 == 0L ? 0 : -1));
        nhb nhbVar = this.z0;
        if (i < 0) {
            dd6 dd6Var2 = nhbVar.B0;
            if (dd6Var2 != null && z) {
                TLRPC.Peer l2 = dd6Var2.l();
                TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                if (nhbVar.B0.o() || ae2.w(14, M0)) {
                    if (l2 == null || this.r1 == bh3.n(l2) || bh3.n(l2) == bgc.h(this.s2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (nhbVar != null && (dd6Var = nhbVar.B0) != null && dd6Var.o()) {
            if (!z || (l = nhbVar.B0.l()) == null || this.r1 == bh3.n(l) || bh3.n(l) == e || this.r1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void w0(Canvas canvas, int i, int i2) {
        m30 m30Var = this.C2;
        if (((hx) m30Var.e) != null) {
            if (((SurfaceView) m30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    gl.z0((SurfaceView) m30Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) m30Var.f;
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
        ca8 ca8Var = this.S0;
        canvas.scale(i / ca8Var.getMeasuredWidth(), i2 / ca8Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(web webVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        sa8 sa8Var = this.G1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        yeb yebVar = new yeb(context, i, this.r0);
        yebVar.M0(webVar);
        vr1 vr1Var = yebVar.h1;
        if (vr1Var != null) {
            for (View view : vr1Var.getViewPages()) {
                if (view instanceof teb) {
                    ((teb) view).f(false);
                }
            }
        }
        yebVar.G0(true);
        yebVar.J1 = new xp6(this, storyItem, (byte) 27);
        ((ehb) sa8Var).h(yebVar);
    }

    public final boolean y0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.y0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        ca8 ca8Var = this.S0;
        float x2 = view.getX() + ca8Var.getX() + x;
        float y = view.getY() + ca8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }
}
