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
public abstract class zd8 extends bva implements nu7 {
    public static final int E3 = 0;
    public boolean A0;
    public gp7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public sc8 B1;
    public zb B2;
    public boolean B3;
    public final fd8 C0;
    public c12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public xl5 D1;
    public uc8 D2;
    public float D3;
    public final gm E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public ec9 F1;
    public boolean F2;
    public final ImageReceiver G0;
    public LinearLayout G1;
    public boolean G2;
    public final ArrayList H0;
    public TextView H1;
    public boolean H2;
    public Runnable I0;
    public TextView I1;
    public boolean I2;
    public final dd8 J0;
    public lgb J1;
    public boolean J2;
    public final ey3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public xaa L0;
    public final rm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final rm0 M1;
    public rm M2;
    public final zc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final wd8 O0;
    public int O1;
    public pm O2;
    public final mgb P0;
    public ValueAnimator P1;
    public boolean P2;
    public vtf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public ec9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public ud8 T0;
    public int T1;
    public float T2;
    public final ImageView U;
    public TL_stories.PeerStories U0;
    public boolean U1;
    public boolean U2;
    public final b6 V;
    public final ArrayList V0;
    public boolean V1;
    public float V2;
    public final ca9 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final xd8 X0;
    public boolean X1;
    public int X2;
    public final qu9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public gc8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final e83 b0;
    public long b1;
    public t02 b2;
    public boolean b3;
    public final fib c0;
    public boolean c1;
    public int c2;
    public x27 c3;
    public final ad8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public qeb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public xl5 f0;
    public boolean f1;
    public k91 f2;
    public final tm0 f3;
    public xl5 g0;
    public boolean g1;
    public boolean g2;
    public final v45 g3;
    public xl5 h0;
    public long h1;
    public float h2;
    public final km0 h3;
    public int i0;
    public final float i1;
    public o51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final ukb j0;
    public int j1;
    public r j2;
    public fi1 j3;
    public final jd8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final nc8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final k40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final po n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final yd8 o1;
    public final fn o2;
    public final gc8 o3;
    public final ad8 p0;
    public final dq p1;
    public final fn p2;
    public int p3;
    public ho q0;
    public vd8 q1;
    public float q2;
    public final gc8 q3;
    public ho r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public fn s0;
    public meb s1;
    public boolean s2;
    public final ArrayList s3;
    public fn t0;
    public boolean t1;
    public boolean t2;
    public boolean t3;
    public boolean u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public final ic7 v3;
    public long w0;
    public ad8 w1;
    public yl5 w2;
    public final fn w3;
    public long x0;
    public cp2 x1;
    public final ul8 x2;
    public final fn x3;
    public boolean y0;
    public h28 y1;
    public boolean y2;
    public final fn y3;
    public boolean z0;
    public i28 z1;
    public yc8 z2;
    public float z3;

    public zd8(Context context, final ukb ukbVar, xd8 xd8Var, e83 e83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        yd8 yd8Var = new yd8(this);
        this.o1 = yd8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new fn(this);
        this.p2 = new fn(this);
        ul8 ul8Var = new ul8();
        this.x2 = ul8Var;
        this.E2 = 1.0f;
        this.o3 = new gc8(this, (byte) 0);
        this.q3 = new gc8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new ic7(this, (byte) 7);
        this.w3 = new fn(this);
        this.x3 = new fn(this);
        this.y3 = new fn(this);
        this.A3 = new Path();
        ul8Var.E = new dd3(this, (byte) 29);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.m2 = obj;
        this.n2 = new po((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        gm gmVar = new gm(this, (byte) 5);
        this.E0 = gmVar;
        gmVar.B0 = false;
        gmVar.A1 = true;
        gmVar.y = true;
        gmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.L2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.F0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.G0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        gmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new zc0((ewb) null);
        this.j0 = ukbVar;
        this.X0 = xd8Var;
        this.p1 = xd8Var.g;
        this.s1 = li7.s1(djc.t0).O1();
        xd8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = e83Var;
        setClipChildren(false);
        dd8 dd8Var = new dd8(this, context, this.C0, e83Var, ukbVar);
        this.J0 = dd8Var;
        km0 km0Var = new km0(e83Var, jwb.Je, 0.8f);
        this.h3 = km0Var;
        s45 s45Var = new s45();
        s45Var.a(vo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && uma.e()) {
            v45 v45Var = new v45(s45Var);
            this.g3 = v45Var;
            v45Var.k(am.M(8.0f));
            s45Var = v45Var;
        } else {
            this.g3 = null;
        }
        frc frcVar = new frc(this);
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        tm0Var.h = frcVar;
        tm0Var.i = this;
        this.f3 = tm0Var;
        this.L1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.M1 = c;
        c.v(am.M(32.0f));
        fd8 fd8Var = new fd8(this, context, xd8Var, ukbVar);
        this.C0 = fd8Var;
        fd8Var.setClipChildren(false);
        this.K0 = new ey3(this.c2, fd8Var);
        fd8Var.addView(dd8Var, b1f.c(-1.0f, -1));
        jd8 jd8Var = new jd8(this, getContext(), ukbVar.E, ukbVar, e83Var);
        this.k0 = jd8Var;
        jd8Var.b0.setOnClickListener(new hc8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(xd8Var.m);
        int M = am.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new hc8(this, (byte) 2));
        imageView.setContentDescription(jh6.M0(2131745109, null));
        n7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(xd8Var.n);
        imageView2.setPadding(M, M, M, M);
        ad8 ad8Var = new ad8(this, getContext(), (byte) 1);
        this.p0 = ad8Var;
        ho hoVar = this.r0;
        if (hoVar != null) {
            hoVar.setCallback(ad8Var);
        }
        ad8Var.setWillNotDraw(false);
        ad8Var.setOnClickListener(new hc8(this, (byte) 3));
        ad8 ad8Var2 = new ad8(this, getContext(), (byte) 2);
        this.d0 = ad8Var2;
        ho hoVar2 = this.q0;
        if (hoVar2 != null) {
            hoVar2.setCallback(ad8Var2);
        }
        ad8Var2.setWillNotDraw(false);
        ad8Var2.setOnClickListener(new hc8(this, (byte) 4));
        ad8Var2.setOnLongClickListener(new v0(this, ukbVar, (byte) 6));
        qeb qebVar = new qeb(context, xd8Var);
        this.e0 = qebVar;
        qebVar.setPadding(M, M, M, M);
        ad8Var2.addView(this.e0, b1f.e(40, 40, 3));
        ad8Var.addView(imageView2, b1f.e(40, 40, 3));
        n7f.b(ad8Var2, 0.3f, 5.0f);
        n7f.b(ad8Var, 0.3f, 5.0f);
        gmVar.A1 = true;
        gmVar.p0(fd8Var);
        qu9 qu9Var = new qu9(10);
        this.Y0 = qu9Var;
        fd8Var.setOutlineProvider(qu9Var);
        fd8Var.setClipToOutline(true);
        addView(fd8Var);
        wd8 wd8Var = new wd8(context, yd8Var);
        this.O0 = wd8Var;
        wd8Var.setOnClickListener(new View.OnClickListener(this) {
            public final zd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ukb ukbVar2 = ukbVar;
                zd8 zd8Var = this.b;
                switch (b) {
                    case 0:
                        if (zd8Var.o1.h()) {
                            ukbVar2.T();
                            if (!ukb.D1) {
                                li7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = zd8Var.V;
                            if (!ukb.D1) {
                                i = 2131748041;
                            } else {
                                i = 2131743423;
                            }
                            b6Var.setContentDescription(jh6.M0(i, null));
                            return;
                        }
                        zd8Var.R0(true);
                        return;
                    default:
                        long j = djc.h(zd8Var.c2).n;
                        long j2 = zd8Var.b1;
                        if (j == j2) {
                            Bundle j3 = xz6.j(1, "type");
                            j3.putLong("dialog_id", zd8Var.b1);
                            ukbVar2.L(new zr6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ukbVar2.L(ProfileActivity.b3(j2));
                            return;
                        } else {
                            ukbVar2.L(hw1.ha(j2));
                            return;
                        }
                }
            }
        });
        fd8Var.addView(wd8Var, b1f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.D0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.o0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, b1f.r(40, 40, 5));
        linearLayout.addView(ad8Var, b1f.r(40, 40, 5));
        linearLayout.addView(ad8Var2, b1f.r(40, 40, 5));
        addView(linearLayout, b1f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(xd8Var.q);
        imageView3.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        imageView3.setBackground(jwb.f0(-1, 1, -1));
        imageView3.setContentDescription(jh6.M0(2131754834, null));
        fd8Var.addView(imageView3, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(xd8Var.r);
        imageView4.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        imageView4.setBackground(jwb.f0(-1, 1, -1));
        imageView4.setContentDescription(jh6.M0(2131754803, null));
        fd8Var.addView(imageView4, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new fb7(ukbVar, (byte) 12));
        imageView3.setOnClickListener(new gi(this, e83Var, ukbVar, context, xd8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        fd8Var.addView(b6Var, b1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        imageView6.setImageDrawable(xd8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        fib fibVar = new fib(context);
        this.c0 = fibVar;
        fibVar.setOnClickListener(new hc8(this, (byte) 0));
        fd8Var.addView(fibVar, b1f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final zd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ukb ukbVar2 = ukbVar;
                zd8 zd8Var = this.b;
                switch (b) {
                    case 0:
                        if (zd8Var.o1.h()) {
                            ukbVar2.T();
                            if (!ukb.D1) {
                                li7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = zd8Var.V;
                            if (!ukb.D1) {
                                i = 2131748041;
                            } else {
                                i = 2131743423;
                            }
                            b6Var2.setContentDescription(jh6.M0(i, null));
                            return;
                        }
                        zd8Var.R0(true);
                        return;
                    default:
                        long j = djc.h(zd8Var.c2).n;
                        long j2 = zd8Var.b1;
                        if (j == j2) {
                            Bundle j3 = xz6.j(1, "type");
                            j3.putLong("dialog_id", zd8Var.b1);
                            ukbVar2.L(new zr6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ukbVar2.L(ProfileActivity.b3(j2));
                            return;
                        } else {
                            ukbVar2.L(hw1.ha(j2));
                            return;
                        }
                }
            }
        });
        this.P0 = new mgb(this, xd8Var);
        fd8Var.addView(jd8Var, b1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        nc8 nc8Var = new nc8(this, context, ukbVar, ukbVar.w, view, frameLayout, ukbVar);
        this.l0 = nc8Var;
        fd8Var.addView(view, b1f.e(-1, 200, 87));
        fd8Var.addView(nc8Var, b1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        fd8Var.addView(frameLayout, b1f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = am.M(20.0f);
        int o = vo2.o(-1, 100);
        b6Var.setBackground(jwb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = am.M(20.0f);
        int o2 = vo2.o(-1, 100);
        imageView3.setBackground(jwb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = am.M(20.0f);
        int o3 = vo2.o(-1, 100);
        imageView4.setBackground(jwb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = am.M(20.0f);
        int o4 = vo2.o(-1, 100);
        imageView.setBackground(jwb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = am.M(20.0f);
        int o5 = vo2.o(-1, 100);
        ad8Var2.setBackground(jwb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = am.M(20.0f);
        int o6 = vo2.o(-1, 100);
        ad8Var.setBackground(jwb.i0(M7, M7, M7, M7, 0, o6, o6));
        uub uubVar = jd8Var.W;
        View m = uubVar.m(context);
        am.E2(m);
        addView(m);
        uubVar.D = new dt1(this, (byte) 2);
        uubVar.Q(this);
    }

    public static void K0(leb lebVar, ImageReceiver imageReceiver, String str) {
        if (lebVar.s) {
            imageReceiver.Y(null, null, vs5.g(lebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(vs5.g(lebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.o2.c;
        xba xbaVar = this.j0.x;
        if (xbaVar == null) {
            f = 0.0f;
        } else {
            f = xbaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        ukb ukbVar;
        if (!this.o1.f || (ukbVar = this.j0) == null || ukbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return ukbVar.B0.m();
    }

    public final boolean A0() {
        sc8 sc8Var = this.B1;
        if (sc8Var == null) {
            return false;
        }
        boolean z = sc8Var.o3;
        if (z) {
            sc8Var.g2();
        }
        am.g3(new gc8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        mc8 mc8Var;
        vy0 vy0Var;
        int i;
        long j2;
        li7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = djc.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = fi3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = fi3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.k3;
        mc8 mc8Var2 = new mc8(this, (byte) 0);
        e83 e83Var = new e83();
        vy0 vy0Var2 = new vy0(1, (ewb) e83Var, context, false);
        vy0Var2.F();
        vy0Var2.u0 = false;
        LinearLayout j4 = gp9.j(context, 1);
        vy0Var2.N = j4;
        int[] iArr = li7.s1(i2).W3;
        CharSequence j0 = ca7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            mc8Var = mc8Var2;
            vy0Var = vy0Var2;
            i = ((an[]) spannable.getSpans(0, j0.length(), an.class)).length + ((xx3[]) spannable.getSpans(0, j0.length(), xx3.class)).length;
        } else {
            j = j3;
            mc8Var = mc8Var2;
            vy0Var = vy0Var2;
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
        View l61Var = new l61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        cf6 cf6Var = new cf6(i2, context, true);
        LinearLayout j5 = gp9.j(context, 0);
        jd jdVar = new jd(context, jh6.M0(2131748541, null), e83Var);
        j5.addView(jdVar, b1f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        jd jdVar2 = new jd(context, jh6.M0(2131748542, null), e83Var);
        j5.addView(jdVar2, b1f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        jd jdVar3 = new jd(context, jh6.M0(2131748543, null), e83Var);
        j5.addView(jdVar3, b1f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        pl5 pl5Var = new pl5(context, e83Var, r6);
        mc8 mc8Var3 = mc8Var;
        xkc[] xkcVarArr = {new ol5(jArr, l61Var, new wo2[1], obj, cf6Var, i2, jdVar, jdVar2, jdVar3, pl5Var, new boolean[]{true}, (byte) 0)};
        cf6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = li7.s1(i2).n4.V2.f();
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
        if (arrayList.isEmpty() || ((Integer) j10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        pl5Var.f0 = iArr5;
        pl5Var.setValue((int) jArr[0]);
        j4.addView(pl5Var, b1f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        xkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, b1f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = jwb.j5;
        TextView b = e9f.b(context, 20.0f, i10, true, e83Var);
        gp9.q(b, 17, null, 2131748538);
        j4.addView(b, b1f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, i10, false, e83Var);
        b2.setGravity(17);
        gp9.r(null, null, 2131748539, new Object[]{r}, b2);
        j4.addView(b2, b1f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(cf6Var, b1f.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(l61Var, b1f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        l61Var.setOnClickListener(new n15(mc8Var3, jArr, vy0Var, (byte) 4));
    }

    public final void C0() {
        yd8 yd8Var = this.o1;
        if (yd8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = yd8Var.a.id;
        tL_stories_exportStoryLink.peer = li7.s1(this.c2).j1(this.b1);
        ConnectionsManager.getInstance(this.c2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.B1 == null) {
            return;
        }
        d0();
        this.i2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.i2.X0(-1, true);
        o51 o51Var = this.i2;
        o51Var.a1 = this.b1;
        o51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((lkb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = li7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new hw1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.F0(long):void");
    }

    public final void G0() {
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if ((storyItem == null && yd8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = yd8Var.f();
        boolean z = yd8Var.e;
        if (f != null && f.exists()) {
            MediaController.c0(f.toString(), getContext(), z ? 1 : 0, null, null, new ua((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        yd8 yd8Var;
        if (this.k1 != z) {
            this.k1 = z;
            ca9 ca9Var = this.W;
            int i3 = 0;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    ukb ukbVar = ((lkb) this.q1).d;
                    ukbVar.l1 = true;
                    ukbVar.U();
                    ic7 ic7Var = this.v3;
                    am.r(ic7Var);
                    am.g3(ic7Var, 100L);
                }
                F0(j);
                X0();
                ca9Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                if (this.o1.a != null) {
                    lf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + yd8Var.a.id + " " + yd8Var.d());
                }
            } else {
                Z();
                ca9Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                ukb ukbVar2 = ((lkb) this.q1).d;
                ukbVar2.I0 = false;
                ukbVar2.U();
            }
            if (this.k1) {
                i = 3;
            } else {
                i = 2;
            }
            this.E0.T(i);
            if (this.k1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.F0.T(i2);
            if (this.k1) {
                i3 = 2;
            }
            this.G0.T(i3);
            if (this.c1 || this.d1) {
                meb mebVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                vn6 vn6Var = mebVar.m;
                orc orcVar = (orc) vn6Var.f(j2);
                if (orcVar == null) {
                    orcVar = new orc(mebVar.a, j2, mebVar);
                    vn6Var.k(j2, orcVar);
                }
                orcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            yd8 yd8Var = this.o1;
            yd8Var.b = null;
            yd8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        meb mebVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            mebVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = mebVar.x(j);
        if (x == null) {
            x = mebVar.y(j);
        } else {
            z = false;
        }
        mebVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        wd8 wd8Var = this.O0;
        if (i >= 0) {
            if (this.c1 && !z2) {
                wd8Var.b.l(jh6.M0(2131745291, null), false);
                wd8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = li7.s1(this.c2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232828).mutate();
                mutate.setAlpha(255);
                zo2 zo2Var = new zo2(mutate, null);
                zo2Var.x = true;
                int M = am.M(16.0f);
                int M2 = am.M(16.0f);
                zo2Var.h = M;
                zo2Var.n = M2;
                wd8Var.b.i(zo2Var);
            } else {
                wd8Var.b.i(null);
            }
            if (X1 != null) {
                wd8Var.b.l(ay3.m(am.D2(px2.p(X1)), wd8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            wd8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-j));
        ng0 ng0Var = wd8Var.b;
        ng0 ng0Var2 = wd8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        ng0Var.l(am.D2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232828).mutate();
            mutate2.setAlpha(255);
            zo2 zo2Var2 = new zo2(mutate2, null);
            zo2Var2.x = true;
            int M3 = am.M(16.0f);
            int M4 = am.M(16.0f);
            zo2Var2.h = M3;
            zo2Var2.n = M4;
            ng0Var2.i(zo2Var2);
            return;
        }
        ng0Var2.i(null);
    }

    public final void M0(float f, float f2, xaa xaaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != xaaVar) {
            this.L0 = xaaVar;
            if (xaaVar != null) {
                ImageReceiver imageReceiver = xaaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    gm gmVar = this.E0;
                    gmVar.d0 = null;
                    gmVar.a1.setShader(null);
                    gmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        yd8 yd8Var = this.o1;
        if (yd8Var.a != null) {
            ukb ukbVar = this.j0;
            if (ukbVar.f != null) {
                String b = yd8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    yv0 yv0Var = new yv0(this.b0, (byte) 5);
                    if (this.d1) {
                        chat = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    }
                    if (li7.s1(this.c2).l5() && ((!this.d1 && !rjc.C(this.b1)) || ve2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yc8 yc8Var = new yc8(this, ukbVar.f.getContext(), b, b, z2, yv0Var);
                    this.z2 = yc8Var;
                    yc8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = yd8Var.a;
                    storyItem.dialogId = this.b1;
                    yc8Var.w2 = storyItem;
                    yc8Var.j2 = new fj4(this, (byte) 25);
                    ((lkb) this.q1).h(yc8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, jh6.M0(2131744422, null)), 500);
            }
        }
    }

    public final void O0() {
        fd8 fd8Var = this.C0;
        e83 e83Var = this.b0;
        new m41(fd8Var, e83Var).t(jh6.M0(2131743407, null), e83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = jh6.M0(2131689472, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        ceVar.U = jh6.M0(2131746876, null);
        ((lkb) this.q1).h(ceVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            yd8 yd8Var = this.o1;
            if (yd8Var.a != null) {
                this.S2 = z;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(yd8Var.a);
                ukb ukbVar = ((lkb) this.q1).d;
                ukbVar.p1 = z;
                ukbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.T2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.R2.setTransitionProgress(this.T2);
                    ofFloat.addUpdateListener(new kc8(this, (byte) 1));
                    ofFloat.addListener(new pc8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(r63.g);
                    ofFloat.start();
                    return;
                }
                if (this.R2.getReactionsWindow() != null) {
                    this.R2.getReactionsWindow().e();
                }
                this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new qc8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.g0 == null) {
            xl5 xl5Var = new xl5(getContext(), 1);
            xl5Var.o(1.0f, -56.0f);
            this.g0 = xl5Var;
            xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
            this.C0.addView(this.g0, b1f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        xl5 xl5Var2 = this.g0;
        if (z) {
            i = 2131744180;
        } else {
            i = 2131744030;
        }
        xl5Var2.u(jh6.M0(i, null));
        this.g0.w();
    }

    public final void S0() {
        String str;
        e41 K;
        if (this.g1) {
            return;
        }
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                da6.i1(new zv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            ukb ukbVar = this.j0;
            if (ukbVar != null) {
                ukbVar.k1 = true;
                ukbVar.U();
            }
            li7.s1(this.c2).G0().a(this.b1, new mc8(this, (byte) 1));
            return;
        }
        sc8 sc8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        am.D3(i, sc8Var, null);
        gy0.APP_ERROR.a();
        if (this.b1 >= 0) {
            str = rjc.r(li7.s1(this.c2).X1(Long.valueOf(this.b1)));
        } else {
            str = "";
        }
        boolean N3 = li7.s1(this.c2).N3();
        e83 e83Var = this.b0;
        fd8 fd8Var = this.C0;
        if (N3) {
            K = new m41(fd8Var, e83Var).Q(2131624214, 36, am.V2(jh6.a0(null, null, 2131743332, str)));
        } else {
            K = new m41(fd8Var, e83Var).K(2131624214, am.V2(jh6.a0(null, null, 2131743332, str)), jh6.M0(2131743333, null), new gc8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean T0(boolean z) {
        if (this.j0.R0) {
            z = !z;
        }
        int i = this.j1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.j1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.j1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        zd8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        ukb ukbVar = this.j0;
        ukbVar.getClass();
        if (j != 0 && storyItem != null) {
            ukb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        kkb kkbVar = ukbVar.o0;
        if (kkbVar != null && (currentPeerView = kkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.C0, this.b0).J(2131624029, jh6.M0(2131748210, null), jh6.M0(2131743123, null), 5000, false, new gc8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        li7.s1(this.c2).r0(this.b1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.c2;
        if (i > 0) {
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        am.g3(new du0(this, li7.s1(this.c2), j, !z, str, user), 200L);
    }

    public final void V() {
        qeb qebVar = this.e0;
        qebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ol(qebVar, (byte) 1)).setDuration(150L).start();
        int M = am.M(8.0f);
        qeb qebVar2 = new qeb(getContext(), this.X0);
        this.e0 = qebVar2;
        qebVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, b1f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (!li7.s1(this.c2).l5()) {
            return;
        }
        File f = this.o1.f();
        if (f != null && f.exists()) {
            yc8 yc8Var = this.z2;
            if (yc8Var != null) {
                yc8Var.dismiss();
            }
            am.g3(new gc8(this, (byte) 8), 120L);
            return;
        }
        P0();
    }

    public final void W(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.C3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.D3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.C3 = ofFloat;
        ofFloat.addUpdateListener(new kc8(this, (byte) 2));
        this.C3.addListener(new pc8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(r63.h);
        this.C3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (li7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = uma.a0;
        if (i > 0 && this.K2) {
            int i2 = i - 1;
            uma.a0 = i2;
            uma.P(i2);
            ce ceVar = new ce(0, this.b0, getContext());
            ceVar.setTitle(jh6.M0(2131744461, null));
            ceVar.n(jh6.M0(2131744462, null));
            String M0 = jh6.M0(2131746403, null);
            ne neVar = new ne(runnable, (byte) 15);
            ceVar.m0 = M0;
            ceVar.n0 = neVar;
            String M02 = jh6.M0(2131752564, null);
            dc8 dc8Var = new dc8((byte) 2);
            ceVar.o0 = M02;
            ceVar.p0 = dc8Var;
            ceVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.X0():void");
    }

    public final void Y(int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.e2 = false;
        this.v2 = true;
        this.b3 = false;
        this.d1 = false;
        this.e1 = false;
        long j = this.b1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        wd8 wd8Var = this.O0;
        zc0 zc0Var = this.N0;
        if (i4 >= 0) {
            if (j == djc.h(this.c2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.c1 = z5;
            TLRPC.User X1 = li7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = li7.s1(this.c2).P2(this.b1);
            if (!djc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f1 = z6;
            this.h1 = fi3.j(P2);
            zc0Var.q(X1);
            wd8Var.a.getImageReceiver().U(X1, zc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (!this.s1.g(j)) {
                boolean z7 = o21.a;
            } else {
                this.b3 = true;
            }
            TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = ve2.V(M0);
            this.e1 = !V;
            if (!V && li7.s1(this.c2).N0(-this.b1) == null) {
                zk7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.e1 && !ve2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.f1 = z;
            this.h1 = li7.s1(this.c2).M1(this.b1);
            zc0Var.p(M0);
            wd8Var.a.getImageReceiver().U(M0, zc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            meb mebVar = this.s1;
            long j2 = this.b1;
            vn6 vn6Var = mebVar.m;
            orc orcVar = (orc) vn6Var.f(j2);
            if (orcVar == null) {
                orcVar = new orc(mebVar.a, j2, mebVar);
                vn6Var.k(j2, orcVar);
            }
            orcVar.b(true);
        }
        b1();
        this.j1 = i;
        if (i < 0) {
            this.j1 = 0;
        }
        this.w0 = 0L;
        this.y0 = false;
        this.i3 = null;
        this.j3 = null;
        boolean z8 = this.d1;
        fd8 fd8Var = this.C0;
        ukb ukbVar = this.j0;
        int i5 = 8;
        yd8 yd8Var = this.o1;
        if (z8) {
            l0();
            if (this.B1 == null && (this.e1 || yd8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                sc8 sc8Var = this.B1;
                if (yd8Var.f || (!u0() && this.e1 && (ve2.q(M02) || ve2.s0(M02)))) {
                    i5 = 0;
                }
                sc8Var.setVisibility(i5);
                sc8 sc8Var2 = this.B1;
                boolean z9 = yd8Var.f;
                p0(true);
                sc8Var2.T1(z9);
                sc8 sc8Var3 = this.B1;
                if (yd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sc8Var3.a2(z4, true);
                hw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = yd8Var.a;
                ukbVar.getClass();
                editField.setText(ukb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            ho hoVar = this.q0;
            e83 e83Var = this.b0;
            if (hoVar == null) {
                ho hoVar2 = new ho(false, false, false);
                this.q0 = hoVar2;
                ad8 ad8Var = this.d0;
                hoVar2.setCallback(ad8Var);
                this.q0.u(e83Var.j(jwb.G6));
                this.q0.w(am.M(14.0f));
                this.s0 = new fn(ad8Var);
            }
            ad8 ad8Var2 = this.p0;
            if (ad8Var2 != null && this.r0 == null) {
                ho hoVar3 = new ho(false, false, false);
                this.r0 = hoVar3;
                hoVar3.setCallback(ad8Var2);
                this.r0.u(e83Var.j(jwb.G6));
                this.r0.w(am.M(14.0f));
                this.t0 = new fn(ad8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            fd8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z10 = yd8Var.f;
            ad8 ad8Var3 = this.w1;
            if (z10) {
                ad8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                ad8Var3.setVisibility(0);
                sc8 sc8Var4 = this.B1;
                if (sc8Var4 != null) {
                    sc8Var4.setVisibility(8);
                }
            }
            sc8 sc8Var5 = this.B1;
            if (sc8Var5 != null) {
                boolean z11 = yd8Var.f;
                p0(true);
                sc8Var5.T1(z11);
                sc8 sc8Var6 = this.B1;
                if (yd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sc8Var6.a2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ukbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (ukbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ukbVar.P0 < ((Integer) j10.g(1, this.Z0)).intValue()) {
                            indexOf = this.Z0.size() - 1;
                        }
                    }
                    this.j1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.W0.isEmpty();
                    ArrayList arrayList2 = this.V0;
                    if (!isEmpty) {
                        this.j1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.s1.f.get(this.b1)) {
                                this.j1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            fd8Var.invalidate();
            invalidate();
        } else {
            if (this.B1 == null) {
                f0();
            }
            if (this.f1 && this.G1 == null) {
                j0();
            }
            if (this.G1 != null) {
                if (this.f1 || this.g1) {
                    Y0();
                }
                LinearLayout linearLayout = this.G1;
                if ((this.f1 && !yd8Var.f) || this.g1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            lgb lgbVar = this.J1;
            if (lgbVar != null) {
                lgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            sc8 sc8Var7 = this.B1;
            if (sc8Var7 != null) {
                if (!u0() && !rjc.C(this.b1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                sc8Var7.setVisibility(i2);
                sc8 sc8Var8 = this.B1;
                boolean z12 = yd8Var.f;
                p0(true);
                sc8Var8.T1(z12);
                sc8 sc8Var9 = this.B1;
                if (yd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sc8Var9.a2(z2, true);
                hw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = yd8Var.a;
                ukbVar.getClass();
                editField2.setText(ukb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = li7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    li7.s1(this.c2).f3(li7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            ad8 ad8Var4 = this.w1;
            if (ad8Var4 != null) {
                ad8Var4.setVisibility(8);
            }
            fd8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        int i;
        boolean z = this.g1;
        TextView textView = this.H1;
        if (z) {
            if (textView != null) {
                textView.setText(jh6.M0(2131748550, null));
            }
            TextView textView2 = this.I1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.e1) {
                i = 2131744238;
            } else {
                i = 2131744066;
            }
            textView.setText(jh6.M0(i, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(jh6.M0(2131744065, null));
        }
    }

    public final void Z() {
        jd8 jd8Var = this.k0;
        if (jd8Var.W.w()) {
            jd8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        ukb ukbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((leb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ukbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(ukbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (ukbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ukbVar.P0 < ((Integer) j10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = ukbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !ukbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.V0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.U0.max_read_id) {
                        this.j1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.j1 == -1) {
            this.j1 = 0;
        }
    }

    public final void a0() {
        if (this.k1) {
            ((lkb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var != null && this.c3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(ukb.B1 - 0.2f) < 0.05f) {
                    this.d3.setSubtext(jh6.M0(2131743145, null));
                } else if (Math.abs(ukb.B1 - 0.5f) < 0.05f) {
                    this.d3.setSubtext(jh6.M0(2131743147, null));
                } else if (Math.abs(ukb.B1 - 1.0f) < 0.05f) {
                    this.d3.setSubtext(jh6.M0(2131743148, null));
                } else if (Math.abs(ukb.B1 - 1.5f) < 0.05f) {
                    this.d3.setSubtext(jh6.M0(2131743149, null));
                } else {
                    int i = (Math.abs(ukb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(ukb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.d3;
                    if (i < 0) {
                        c8Var2.setSubtext(jh6.M0(2131743146, null));
                    } else {
                        c8Var2.setSubtext(jh6.a0(null, null, 2131743150, cxa.a(ukb.B1).concat("x")));
                    }
                }
            }
            this.c3.C0(z, ukb.B1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.B1 != null && this.F2 && this.A0) {
            gc8 gc8Var = this.o3;
            am.r(gc8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            yd8 yd8Var = this.o1;
            if ((z2 && !yd8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
            } else if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(t7b.U0(jh6.a0(null, null, 2131743500, jh6.E(this.h1, ','))), z);
            } else {
                if (!yd8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.K2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = jh6.a0(null, null, 2131744464, String.format(locale, "%02d:%02d", 99, 99));
                        this.B1.setEnabled(true);
                        int i5 = ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.B1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.B1.getEditField().getMeasuredWidth() ? 0 : -1));
                        sc8 sc8Var = this.B1;
                        if (i5 >= 0) {
                            String a02 = jh6.a0(null, null, 2131744464, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            sc8Var.e = a02;
                            sc8Var.f = format;
                            sc8Var.w2(z);
                        } else {
                            sc8Var.V1(jh6.a0(null, null, 2131744465, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        am.g3(gc8Var, 1000L);
                        return;
                    }
                }
                this.K2 = false;
                this.B1.setEnabled(true);
                boolean z3 = yd8Var.f;
                sc8 sc8Var2 = this.B1;
                if (z3) {
                    long starsPrice = sc8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    sc8 sc8Var3 = this.B1;
                    if (i6 > 0) {
                        sc8Var3.V1(t7b.a1(false, jh6.a0(null, null, 2131751963, jh6.E((int) starsPrice, ',')), this.B1.i7), z);
                        wo2 wo2Var = this.B1.i7[0];
                        if (wo2Var != null) {
                            wo2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    sc8Var3.V1(jh6.M0(2131751964, null), z);
                    return;
                }
                if (this.e1) {
                    i = 2131745906;
                } else {
                    i = 2131745911;
                }
                sc8Var2.V1(jh6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        feb febVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        ukb ukbVar = this.j0;
        if (ukbVar.N0) {
            if (!ukbVar.S0) {
                arrayList.add(ukbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (febVar = ukbVar.O0) != null) {
                if (febVar instanceof zdb) {
                    arrayList3.clear();
                    ArrayList E = li7.s1(this.c2).O1().E(this.b1);
                    String str = ((zdb) ukbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            leb lebVar = (leb) E.get(i2);
                            kgb kgbVar = lebVar.c;
                            if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, str)) {
                                arrayList3.add(lebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    ca7 f = ukbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ukbVar.O0 != null) {
                while (i < ukbVar.O0.i.size()) {
                    arrayList.add(((ca7) ukbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ukbVar.Q0;
                if (peerStories != null && fi3.n(peerStories.peer) == this.b1) {
                    x = ukbVar.Q0;
                    this.U0 = x;
                } else {
                    x = this.s1.x(this.b1);
                    this.U0 = x;
                    if (x == null) {
                        x = this.s1.y(this.b1);
                        this.U0 = x;
                    }
                }
                this.d2 = 0;
                if (x != null) {
                    this.d2 = x.stories.size();
                    arrayList.addAll(this.U0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.s1.E(this.b1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.a1 = getStoriesCount();
    }

    public final boolean c0() {
        if (this.S2) {
            if (this.R2.getReactionsWindow() != null) {
                int i = this.Y1;
                ec9 ec9Var = this.R2;
                if (i > 0) {
                    am.w1(ec9Var.getReactionsWindow().c);
                    return true;
                }
                ec9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        dd8 dd8Var = this.J0;
        if (dd8Var != null) {
            xl5 xl5Var = dd8Var.c;
            if (xl5Var != null) {
                xl5Var.f(true);
                dd8Var.c = null;
            }
            dd8Var.b = null;
            dd8Var.invalidate();
            dd8Var.b(false);
        }
        jd8 jd8Var = this.k0;
        if (jd8Var.W.w()) {
            jd8Var.W.e(false);
            return true;
        }
        xl5 xl5Var2 = this.f0;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        xl5 xl5Var3 = this.g0;
        if (xl5Var3 != null) {
            xl5Var3.f(true);
        }
        yl5 yl5Var = this.w2;
        if (yl5Var != null) {
            yl5Var.a();
        }
        ud8 ud8Var = this.T0;
        if (ud8Var != null && ud8Var.a) {
            ud8Var.a();
            return true;
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null && sc8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            ce ceVar = alertDialog$Builder.a;
            if (z) {
                ceVar.S = jh6.M0(2131751354, null);
                ceVar.U = jh6.M0(2131751355, null);
            } else {
                ceVar.S = jh6.M0(2131751351, null);
                ceVar.U = jh6.M0(2131751352, null);
            }
            alertDialog$Builder.j(jh6.M0(2131751353, null), new ec8(this, (byte) 1));
            alertDialog$Builder.g(jh6.M0(2131751730, null), null);
            ((lkb) this.q1).h(ceVar);
            return true;
        }
        ec9 ec9Var2 = this.F1;
        if (ec9Var2 != null && ec9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        sc8 sc8Var2 = this.B1;
        if (sc8Var2 != null && sc8Var2.T0()) {
            int i2 = this.Y1;
            sc8 sc8Var3 = this.B1;
            if (i2 > 0) {
                am.w1(sc8Var3.getEmojiView());
                return true;
            }
            sc8Var3.N0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= am.M(20.0f)) {
            sc8 sc8Var4 = this.B1;
            if (sc8Var4 != null) {
                long j = this.b1;
                TL_stories.StoryItem storyItem = this.o1.a;
                Editable editText = sc8Var4.getEditText();
                this.j0.getClass();
                ukb.N(j, storyItem, editText);
            }
            am.w1(this.B1);
            return true;
        } else if (jd8Var.getVisibility() != 0 || jd8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            jd8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        t02 t02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem == null) {
            storyItem = yd8Var.c;
        }
        boolean z5 = this.d1;
        if (z5 || this.c1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                ukb ukbVar = this.j0;
                ad8 ad8Var = this.d0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    ho hoVar = this.r0;
                    if (hoVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.v0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        hoVar.t(num, z4, true);
                        this.v0 = true;
                    } else {
                        this.v0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        ho hoVar2 = this.q0;
                        String num2 = Integer.toString(i3);
                        if (z && this.u0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hoVar2.t(num2, z3, true);
                        this.u0 = true;
                        z2 = true;
                    } else {
                        this.u0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        fn fnVar = this.s0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        fnVar.e(true, f2);
                        fn fnVar2 = this.t0;
                        if (fnVar2 != null) {
                            if (this.v0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            fnVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    if ((!this.e1 || (!ve2.q(M03) && !ve2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.a2;
                        if (ukbVar.O0 == null) {
                            M02 = jh6.M0(2131747785, null);
                        } else {
                            M02 = jh6.M0(2131747784, null);
                        }
                        textView.setText(M02);
                        this.a2.setTranslationX(am.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new wo2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) am.p0(storyItem.views.views_count, 0));
                        this.a2.setText(spannableStringBuilder);
                    } else {
                        this.a2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = ad8Var.getLayoutParams();
                    float M = am.M(40.0f);
                    if (this.u0) {
                        f = this.q0.d + am.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = am.M(40.0f) + ad8Var.getLayoutParams().width;
                    ad8 ad8Var2 = this.p0;
                    if (ad8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = ad8Var2.getLayoutParams();
                        float M2 = am.M(40.0f);
                        if (this.v0) {
                            f4 = this.r0.d + am.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += ad8Var2.getLayoutParams().width;
                        ad8Var2.requestLayout();
                    }
                    this.w1.requestLayout();
                    ad8Var.requestLayout();
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = yd8Var.a;
                    dd8 dd8Var = this.J0;
                    if (storyItem2 == null) {
                        dd8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < dd8Var.getChildCount(); i4++) {
                        if (dd8Var.getChildAt(i4) instanceof iib) {
                            ((iib) dd8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = li7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.b2.b(i7, this.c2, b2);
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
                        t02Var = this.b2;
                        if (i8 >= i) {
                            break;
                        }
                        t02Var.b(i8, this.c2, null);
                        i8++;
                    }
                    t02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        wo2 wo2Var = new wo2(2131231989, 0);
                        wo2Var.y = -53704;
                        wo2Var.n = am.M(0.2f);
                        spannableStringBuilder2.setSpan(wo2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        wo2 wo2Var2 = new wo2(2131231980, 0);
                        wo2Var2.y = -14161823;
                        wo2Var2.n = am.M(0.2f);
                        spannableStringBuilder2.setSpan(wo2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder2);
                    t02 t02Var2 = this.b2;
                    if (i7 == 0) {
                        t02Var2.setVisibility(8);
                        this.a2.setTranslationX(am.M(16.0f));
                    } else {
                        t02Var2.setVisibility(0);
                        this.a2.setTranslationX(am.M(10.0f) + kq1.j(i7, 1, am.M(20.0f), am.M(24.0f) + am.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                } else {
                    TextView textView2 = this.a2;
                    if (ukbVar.O0 == null) {
                        M0 = jh6.M0(2131747785, null);
                    } else {
                        M0 = jh6.M0(2131747784, null);
                    }
                    textView2.setText(M0);
                    this.a2.setTranslationX(am.M(16.0f));
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                }
                ad8Var.getLayoutParams().width = am.M(40.0f);
                this.o0.requestLayout();
                return;
            }
            this.a2.setText("");
            this.f2.setVisibility(8);
            this.b2.setVisibility(8);
        }
    }

    public final void d0() {
        if (this.i2 == null) {
            o51 o51Var = new o51(this, getContext(), this.b0);
            this.i2 = o51Var;
            o51Var.d3 = new wc8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            o51 o51Var2 = this.i2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.i2;
            o51Var3.Y0 = new xc8(this);
            o51Var3.j0().setText(this.B1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        sc8 sc8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        ad8 ad8Var;
        ImageView imageView;
        jd8 jd8Var;
        ad8 ad8Var2;
        boolean z2;
        float f11;
        ec9 ec9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((lkb) this.q1).d.W;
        if (this.l2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fn fnVar = this.o2;
        fnVar.e(false, f);
        int i4 = this.T1;
        if (i4 != 0 && this.U1) {
            f2 = i2f.a(this.h2 / i4, 0.0f, 1.0f);
        } else if (this.V1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fn fnVar2 = this.w3;
        float f16 = fnVar2.c;
        fn fnVar3 = this.x3;
        float f17 = fnVar3.c;
        fn fnVar4 = this.y3;
        float f18 = fnVar4.c;
        if (this.g2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        fnVar2.e(false, f3);
        if (!this.I2) {
            sc8 sc8Var2 = this.B1;
            if (sc8Var2 != null && !TextUtils.isEmpty(sc8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            fnVar3.e(false, f14);
        }
        sc8 sc8Var3 = this.B1;
        if (sc8Var3 != null && sc8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        fnVar4.e(false, f4);
        final sc8 sc8Var4 = this.B1;
        if (sc8Var4 != null) {
            zd8 zd8Var = sc8Var4.b8;
            f5 = 1.0f;
            int backgroundTop = sc8Var4.getBackgroundTop();
            int i5 = sc8Var4.Y7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (sc8Var4.I2 + i5) - backgroundTop;
                sc8Var4.setAnimatedTop(i6);
                zd8Var.v2 = true;
                ValueAnimator valueAnimator = zd8Var.E1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zd8Var.E1.cancel();
                }
                View view = sc8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    sc8Var4.v2.setTranslationY(((1.0f - sc8Var4.getTopViewEnterProgress()) * sc8Var4.v2.getLayoutParams().height) + sc8Var4.I2);
                }
                zd8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                zd8Var.E1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        sc8 sc8Var5 = sc8Var4;
                        switch (b) {
                            case 0:
                                sc8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                zd8 zd8Var2 = sc8Var5.b8;
                                zd8Var2.v2 = true;
                                zd8Var2.invalidate();
                                sc8Var5.invalidate();
                                return;
                            default:
                                sc8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                zd8Var.E1.addListener(new j48(sc8Var4, (byte) 5));
                zd8Var.E1.setDuration(250L);
                zd8Var.E1.setInterpolator(xc2.V);
                zd8Var.E1.start();
                sc8Var4.Y7 = 0;
            }
            if (sc8Var4.c4) {
                float scrollY = (sc8Var4.a8 - sc8Var4.F0.getScrollY()) + (sc8Var4.Z7 - sc8Var4.F0.getMeasuredHeight());
                az1 az1Var = sc8Var4.F0;
                az1Var.setOffsetY(az1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sc8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        sc8 sc8Var5 = sc8Var4;
                        switch (b) {
                            case 0:
                                sc8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                zd8 zd8Var2 = sc8Var5.b8;
                                zd8Var2.v2 = true;
                                zd8Var2.invalidate();
                                sc8Var5.invalidate();
                                return;
                            default:
                                sc8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = sc8Var4.X7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                sc8Var4.X7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(xc2.V);
                ofFloat2.start();
                sc8Var4.c4 = false;
                zd8Var.d1();
            }
            sc8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        sc8 sc8Var5 = this.B1;
        if (sc8Var5 != null && sc8Var5.T0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.X1;
        Paint paint = this.N1;
        if (z3) {
            paint.setColor(vo2.f(this.Q1, -14933463, jwb.r1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.D3) * ah4.z(f19, this.R1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(vo2.o(-16777216, (int) ((f5 - this.D3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.v2;
        ukb ukbVar = this.j0;
        if (z4 || this.z3 != ukbVar.e0 || fnVar.c != this.q2 || this.S1 != this.h2 || f2 != this.Q1 || f15 != this.R1 || f16 != fnVar2.c || z || f18 != fnVar4.c || f17 != fnVar3.c) {
            this.v2 = false;
            this.S1 = this.h2;
            int i7 = (fnVar.c > this.q2 ? 1 : (fnVar.c == this.q2 ? 0 : -1));
            fd8 fd8Var = this.C0;
            if (i7 != 0) {
                fd8Var.invalidate();
            }
            if (f15 != 0.0f) {
                fd8Var.setLayerType(2, null);
            } else {
                fd8Var.setLayerType(0, null);
            }
            this.q2 = fnVar.c;
            this.R1 = f15;
            this.Q1 = f2;
            this.z3 = ukbVar.e0;
            float height = this.h2 - (getHeight() - fd8Var.getBottom());
            if (this.B1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = sc8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.O1 - (getHeight() - fd8Var.getBottom());
            sc8 sc8Var6 = this.B1;
            if (sc8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = sc8Var6.getHeightWithTopView();
                if (this.V1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            sc8 sc8Var7 = this.B1;
            if (sc8Var7 != null) {
                if (this.D1 != null) {
                    ImageView suggestButton = sc8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.D1.p(1.0f, -(am.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.D1.setTranslationY(-((getHeight() - this.B1.getY()) + am.M(6.0f)));
                }
                hw3 editField = this.B1.getEditField();
                ufa senderSelectView = this.B1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float U1 = am.U1(0.88f, 1.0f, f2);
                    editField.setScaleX(U1);
                    editField.setScaleY(U1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float U12 = am.U1(0.8f, f13, f2);
                    senderSelectView.setScaleX(U12);
                    senderSelectView.setScaleY(U12);
                    senderSelectView.setTranslationY(am.X1(f2, -am.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.X1) {
                M = 0.0f;
            } else {
                M = am.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.X1 && !this.V1) {
                i = am.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (am.M(f8) * f2) + max3;
            nc8 nc8Var = this.l0;
            bv bvVar = nc8Var.c;
            nc8Var.L = M2;
            if (Math.abs(nc8Var.M - max4) > 0.1f) {
                nc8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                bvVar.setPadding(am.M(8.0f), Math.max(0, ((int) max4) - bvVar.getTop()) + am.M(7.5f), am.M(8.0f), am.M(7.5f));
                if (!bvVar.canScrollVertically(1)) {
                    nc8Var.d.g1(0, am.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            nc8Var.setTranslationY(-nc8Var.L);
            nc8Var.invalidate();
            sf6 sf6Var = ukbVar.E0;
            if (sf6Var != null) {
                sf6Var.setKeyboardOffset(max);
            }
            ec9 ec9Var2 = this.F1;
            yd8 yd8Var = this.o1;
            if (ec9Var2 != null) {
                if (this.Q1 > 0.0f && (yd8Var == null || !yd8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                ec9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                ad8Var = this.p0;
                imageView = this.n0;
                jd8Var = this.k0;
                ad8Var2 = this.d0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.w1 && childAt.getTag(2131296593) == null && childAt != jd8Var.W.m(getContext())) {
                    sc8 sc8Var8 = this.B1;
                    if (sc8Var8 != null && childAt == sc8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.B1.getEmojiView().getMeasuredHeight() - this.h2);
                    } else if (childAt instanceof yl5) {
                        yl5 yl5Var = (yl5) childAt;
                        View view2 = yl5Var.c;
                        if (view2 != null) {
                            yl5Var.d(view2);
                        }
                    } else if (childAt != this.j2 && childAt != fd8Var && childAt != imageView && childAt != this.o0 && childAt != ad8Var && childAt != this.w2 && childAt != this.D1 && childAt != ad8Var2 && ((ec9Var = this.R2) == null || ec9Var.getReactionsWindow() == null || childAt != this.R2.getReactionsWindow().c)) {
                        float f20 = this.Q1;
                        f20 = (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.k2) * f21) - (am.M(7.0f) * f20)) - this.h2) - (am.M(f10) * f21)) - (am.M(20.0f) * ukbVar.e0);
                        if (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) {
                            M3 += this.h2;
                        }
                        if (this.X1) {
                            f12 = (1.0f - this.R1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.B2) {
                            M3 = ukbVar.e0 * (-am.M(20.0f));
                        }
                        if (childAt == this.D2) {
                            M3 -= this.B1.getMeasuredHeight() - this.B1.getAnimatedTop();
                            f12 = this.Q1;
                            childAt.invalidate();
                        }
                        if (childAt == this.C1) {
                            M3 -= this.B1.getMeasuredHeight() - this.B1.getAnimatedTop();
                            f12 *= this.Q1;
                        }
                        if (childAt == this.F1) {
                            float f22 = (1.0f - fnVar3.c) * (1.0f - f18) * (1.0f - fnVar2.c) * this.Q1;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.F1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            sc8 sc8Var9 = this.B1;
                            if (sc8Var9 == null || childAt != sc8Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.w1) {
                    if (this.X1) {
                        childAt.setAlpha((1.0f - this.D3) * (1.0f - this.R1) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.D3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.D3) * f26);
            ad8Var2.setAlpha((1.0f - this.D3) * f26);
            if (ad8Var != null) {
                ad8Var.setAlpha((1.0f - this.D3) * f26);
            }
            for (int i9 = 0; i9 < fd8Var.getChildCount(); i9++) {
                View childAt2 = fd8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.m0) {
                    wd8 wd8Var = this.O0;
                    b6 b6Var = this.V;
                    if (childAt2 != wd8Var && childAt2 != this.T && childAt2 != this.U && childAt2 != b6Var && childAt2 != this.w1 && childAt2 != jd8Var && childAt2 != this.c0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.E2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.D3;
                        if (childAt2 == jd8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.B1 != null) {
                float M4 = am.M(40.0f);
                if (!yd8Var.f) {
                    if (this.s2) {
                        M4 += am.M(46.0f);
                    }
                    if (this.t2 && this.d1) {
                        M4 += am.M(46.0f);
                    }
                    if (ad8Var2.getVisibility() == 0) {
                        M4 = (M4 - am.M(40.0f)) + ad8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = am.M(46.0f);
                    M4 = am.M(46.0f);
                    gp7 gp7Var = this.A1;
                    if (gp7Var != null && gp7Var.getVisibility() == 0) {
                        M4 += am.M(46.0f);
                    }
                    f25 = M5;
                }
                sc8 sc8Var10 = this.B1;
                float f28 = -am.M(10.0f);
                float f29 = -(am.M(10.0f) + M4 + f25);
                float f30 = this.Q1;
                if ((this.s2 || this.e1) && !yd8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sc8Var10.R1(f28, f29, f30, z2);
                if (this.B1.getEmojiView() != null) {
                    this.B1.getEmojiView().setAlpha(this.Q1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        rf6 rf6Var;
        boolean z;
        int i3 = ru7.A5;
        long j = 0;
        ukb ukbVar = this.j0;
        boolean z2 = false;
        if (i != i3 && (i != ru7.C5 || ukbVar.O0 != objArr[0])) {
            if (i == ru7.p3) {
                W0(false);
                return;
            } else if (i == ru7.n4) {
                this.k0.b0.invalidate();
                return;
            } else if (i == ru7.I5) {
                b0(true);
                return;
            } else if (i == ru7.e3) {
                ty n = li7.s1(this.c2).O1().n();
                if (n != null && n.a(this.c2, 1) && this.q1 != null) {
                    zv0 zv0Var = new zv0(this, (byte) 9);
                    Context X = am.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    ((lkb) this.q1).h(new da6(n.b(), this.c2, null, X, zv0Var));
                    return;
                }
                return;
            } else if (i == ru7.l3) {
                TL_account.RequirementToContact P2 = li7.s1(this.c2).P2(this.b1);
                if (this.b1 >= 0 && !djc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.f1 != z || this.h1 != fi3.j(P2)) {
                    this.f1 = z;
                    this.h1 = fi3.j(P2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == ru7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == ru7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (ukbVar != null && (rf6Var = ukbVar.B0) != null && rf6Var.j() == longValue) {
                    W0(false);
                    sc8 sc8Var = this.B1;
                    if (sc8Var != null) {
                        sc8Var.Q(true);
                        this.B1.G2(true);
                        b0(true);
                    }
                    nc8 nc8Var = this.l0;
                    if (nc8Var != null) {
                        rf6 rf6Var2 = nc8Var.Q;
                        if (rf6Var2 != null) {
                            j = rf6Var2.m();
                        }
                        if (nc8Var.I != j) {
                            nc8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ru7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        vd8 vd8Var = this.q1;
        if (vd8Var == null || !((lkb) vd8Var).d.H0) {
            if (this.k1) {
                b1();
                if (this.a1 == 0) {
                    if (!this.e2) {
                        this.e2 = true;
                        ((lkb) this.q1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.j1;
                ArrayList arrayList = this.V0;
                int size = arrayList.size();
                ArrayList arrayList2 = this.W0;
                if (i4 >= arrayList2.size() + size) {
                    this.j1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                W0(false);
                if (this.c1 || this.d1) {
                    c1(true);
                }
            }
            TL_stories.PeerStories peerStories = ukbVar.Q0;
            if (peerStories != null) {
                this.s1.U(peerStories, true);
            } else {
                long j2 = this.b1;
                if (j2 != 0) {
                    meb mebVar = this.s1;
                    TL_stories.PeerStories x = mebVar.x(j2);
                    if (x == null) {
                        x = mebVar.y(j2);
                        z2 = true;
                    }
                    mebVar.U(x, z2);
                }
            }
            c8 c8Var = this.S0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.s1.L(this.b1) && this.o1.e && !uma.b()) {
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
        zx1 zx1Var;
        Canvas canvas2;
        ho hoVar;
        ho hoVar2;
        d1();
        if (this.d1 && (hoVar2 = this.q0) != null) {
            hoVar2.setBounds(0, 0, getMeasuredWidth(), am.M(40.0f));
        }
        if (this.d1 && (hoVar = this.r0) != null) {
            hoVar.setBounds(0, 0, getMeasuredWidth(), am.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        ad8 ad8Var = this.d0;
        if (z) {
            float measuredWidth = (ad8Var.getMeasuredWidth() / 2.0f) + ad8Var.getX() + linearLayout.getX();
            float measuredHeight = (ad8Var.getMeasuredHeight() / 2.0f) + ad8Var.getY() + linearLayout.getY();
            int M = am.M(24.0f);
            float f = M / 2.0f;
            float U1 = am.U1(this.W2, measuredWidth - f, r63.g.getInterpolation(this.V2));
            float U12 = am.U1(this.X2, measuredHeight - f, this.V2);
            int X1 = am.X1(this.V2, this.Y2, M);
            if (this.P2) {
                pm pmVar = this.O2;
                if (pmVar != null) {
                    float f2 = X1;
                    pmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (ad8Var.getMeasuredWidth() / 2.0f) + ad8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ad8Var.getMeasuredHeight() / 2.0f) + ad8Var.getY() + linearLayout.getY();
            int M2 = am.M(120.0f);
            if (!this.P2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.L2;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.Q2 = false;
                }
            } else {
                rm rmVar = this.M2;
                if (rmVar != null) {
                    float f8 = M2 / 2.0f;
                    rmVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.M2.b(canvas);
                    if (this.M2.c()) {
                        this.M2.d(this);
                        this.M2 = null;
                        this.Q2 = false;
                    }
                } else {
                    this.Q2 = false;
                }
            }
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            zx1 zx1Var2 = sc8Var.n2;
            zx1 zx1Var3 = sc8Var.o2;
            if (sc8Var.getAlpha() != 0.0f && (zx1Var = sc8Var.f1) != null && zx1Var.getParent() != null && sc8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(sc8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + sc8Var.getX(), sc8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + sc8Var.getY());
                if (sc8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, sc8Var.getMeasuredWidth(), sc8Var.getMeasuredHeight(), (int) (sc8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                sc8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec9 ec9Var;
        ec9 ec9Var2;
        v45 v45Var;
        float M;
        float f;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        sc8 sc8Var = this.B1;
        Paint paint = this.N1;
        ad8 ad8Var = this.d0;
        xd8 xd8Var = this.X0;
        if (view == sc8Var) {
            float f2 = this.Q1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            yd8 yd8Var = this.o1;
            if (i > 0 && !yd8Var.f) {
                xd8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xd8Var.l);
            }
            RectF rectF = xd8Var.h;
            RectF rectF2 = xd8Var.i;
            RectF rectF3 = xd8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + am.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = am.M(40.0f);
            if (!yd8Var.f) {
                if (this.s2) {
                    M2 += am.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += am.M(46.0f);
                }
                if (ad8Var != null && ad8Var.getVisibility() == 0) {
                    M2 = (M2 - am.M(40.0f)) + ad8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = am.M(46.0f);
                M2 = am.M(46.0f);
                gp7 gp7Var = this.A1;
                if (gp7Var != null && gp7Var.getVisibility() == 0) {
                    M2 += am.M(46.0f);
                }
            }
            rectF2.set(am.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - am.M(5.0f)) - am.M(38.0f), (getMeasuredWidth() - am.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - am.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            if (this.B1.getMeasuredHeight() > am.M(50.0f)) {
                f = ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - am.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.B1.getEditField().setTranslationY(ah4.A(1.0f, this.Q1, -am.M(2.0f), f));
            float M3 = am.M(50.0f) / 2.0f;
            am.Y1(this.Q1, rectF2, xd8Var.h, rectF3);
            rm0 rm0Var = this.L1;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                rm0Var.s(M3);
                rm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                rm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.Q1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (sc8Var != null && sc8Var.U0(view)) {
            float M4 = am.M(30.0f);
            RectF rectF4 = xd8Var.k;
            RectF rectF5 = xd8Var.k;
            rectF4.set(0.0f, view.getY() + am.M(1.0f), getWidth(), am.M(20.0f) + getHeight());
            this.A3.rewind();
            this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.A3);
            rm0 rm0Var2 = this.M1;
            if (rm0Var2 != null) {
                rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                rm0Var2.t(M4, M4, M4, M4);
                rm0Var2.setAlpha(255);
                rm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.F1 && this.B1 != null) {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-ec9Var.getMeasuredHeight())) - am.M(18.0f));
            } else {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (ad8Var.getY() + (-(ec9Var2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - am.M(18.0f));
                } else {
                    fd8 fd8Var = this.C0;
                    if (view == fd8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (v45Var = this.g3) != null && !v45Var.r) {
                        RecordingCanvas h = v45Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(vo2.f(0.2f, -16777216, -1));
                        h.translate(fd8Var.getX(), fd8Var.getY());
                        view.draw(h);
                        v45Var.i();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 == null && getContext() != null) {
            cp2 cp2Var = new cp2(getContext(), this.h3);
            this.x1 = cp2Var;
            cp2Var.setOnClickListener(new hc8(this, (byte) 5));
            addView(this.x1, b1f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        e83 e83Var = this.b0;
        sc8 sc8Var = new sc8(this, am.X(getContext()), this, new yv0(e83Var, (byte) 4));
        this.B1 = sc8Var;
        hw3 editField = sc8Var.getEditField();
        editField.getClass();
        zv3 zv3Var = new zv3(editField, (byte) 0);
        editField.u0 = zv3Var;
        zv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        zv3 zv3Var2 = new zv3(editField, (byte) 1);
        editField.v0 = zv3Var2;
        zv3Var2.b = 5;
        zv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new tc8(this));
        setDelegate(this.B1);
        sc8 sc8Var2 = this.B1;
        sc8Var2.i6 = false;
        sc8Var2.j6 = true;
        if (this.o1.f) {
            sc8Var2.F1(false, false, false);
        } else {
            sc8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        sc8 sc8Var3 = this.B1;
        sc8Var3.k6 = true;
        addView(sc8Var3, b1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.G2(false);
        }
        this.B1.v3 = this.Z1;
        k40 k40Var = this.m2;
        ((ArrayList) k40Var.g).add(this.C0);
        ((ArrayList) k40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        c12 c12Var = new c12(getContext(), e83Var, this.h3, this.f3);
        this.C1 = c12Var;
        c12Var.setOnClickListener(new ec8(this, (byte) 2));
        addView(this.C1, b1f.e(57, 300, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        lgb lgbVar = new lgb(getContext(), this.b0);
        this.J1 = lgbVar;
        lgbVar.setOnClickListener(new hc8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, b1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.Z0;
    }

    public long getCurrentPeer() {
        return this.b1;
    }

    public int getListPosition() {
        return this.l1;
    }

    public Bitmap getPlayingBitmap() {
        fd8 fd8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(fd8Var.getWidth(), fd8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public meb getStoriesController() {
        return li7.s1(this.c2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.d2, this.V0.size()) + this.W0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.V0;
    }

    public final void h0() {
        boolean z;
        if (this.A1 == null && getContext() != null) {
            gp7 gp7Var = new gp7(getContext(), this.h3);
            this.A1 = gp7Var;
            gp7Var.setOnClickListener(new hc8(this, (byte) 9));
            gp7 gp7Var2 = this.A1;
            rf6 rf6Var = rf6.N;
            boolean z2 = true;
            if (rf6Var != null && rf6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            gp7Var2.b(z, false);
            gp7 gp7Var3 = this.A1;
            rf6 rf6Var2 = rf6.N;
            if (rf6Var2 != null && !rf6Var2.G) {
                z2 = false;
            }
            gp7Var3.a(z2, false);
            addView(this.A1, b1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.z1 == null && getContext() != null) {
            this.y1 = new h28(getContext(), this.c2);
            i28 i28Var = new i28(getContext(), this.y1, this.h3);
            this.z1 = i28Var;
            i28Var.setOnClickListener(new hc8(this, (byte) 10));
            this.z1.setOnLongClickListener(new jc8(this, (byte) 1));
            addView(this.z1, b1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.y1, b1f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void j0() {
        int i;
        if (this.G1 != null) {
            return;
        }
        if (this.B1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.G1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231985);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.H1 = textView;
        textView.setTextColor(-8026747);
        this.H1.setTextSize(1, 16.0f);
        TextView textView2 = this.H1;
        if (this.e1) {
            i = 2131744238;
        } else {
            i = 2131744066;
        }
        textView2.setText(jh6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.I1 = textView3;
        textView3.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView4 = this.I1;
        int M = am.M(40.0f);
        textView4.setBackground(jwb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        n7f.a(this.I1);
        this.I1.setText(jh6.M0(2131744065, null));
        this.I1.setPadding(am.M(7.0f), 0, am.M(7.0f), 0);
        this.G1.addView(imageView, b1f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, b1f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, b1f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, b1f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        zb zbVar = new zb(getContext(), (byte) 29);
        this.B2 = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(vo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(jh6.M0(2131744064, null));
        addView(this.B2, b1f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        ad8 ad8Var = new ad8(this, getContext(), (byte) 0);
        this.w1 = ad8Var;
        ad8Var.setClickable(true);
        addView(this.w1, b1f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.f2 = k91Var;
        k91Var.setOnClickListener(new hc8(this, (byte) 8));
        this.w1.addView(this.f2, b1f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), false);
        this.b2 = t02Var;
        t02Var.setAvatarsTextSize(am.M(18.0f));
        this.w1.addView(this.b2, b1f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, b1f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        k91 k91Var2 = this.f2;
        int M = am.M(15.0f);
        int o = vo2.o(-1, 120);
        k91Var2.setBackground(jwb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(jwb.N(vo2.o(-1, 120), -am.M(2.0f), -am.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.o1.f) {
            boolean p = djc.h(this.c2).p();
            e83 e83Var = this.b0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, jh6.M0(2131744463, null), false, e83Var).setOnClickListener(new hc8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232179);
            drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            oc8 oc8Var = new oc8(getContext().getDrawable(2131232391), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, jh6.M0(2131744463, null), false, e83Var);
            c.setOnClickListener(new hc8(this, (byte) 13));
            c.setIcon(oc8Var);
        }
    }

    public final void n0() {
        if (this.A2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(am.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131744026, null));
        int i = jwb.G6;
        e83 e83Var = this.b0;
        hxb.X(textView, i, e83Var);
        TextView textView2 = new TextView(getContext());
        n7f.a(textView2);
        textView2.setText(jh6.M0(2131754215, null));
        int i2 = jwb.Hi;
        hxb.X(textView2, i2, e83Var);
        textView2.setPadding(am.M(16.0f), am.M(12.0f), am.M(16.0f), am.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 15.0f);
        int M = am.M(8.0f);
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, e83Var);
        int o = vo2.o(jwb.w0(i2, e83Var), 30);
        pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
        dxb M2 = hxb.M(i3);
        dxb g = hxb.g(i2, 30);
        textView2.setBackground(i0);
        hxb.j(textView2, i0, M2, g, e83Var);
        textView2.setOnClickListener(new hc8(this, (byte) 6));
        linearLayout.addView(textView, b1f.o(-1, -2));
        linearLayout.addView(textView2, b1f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.C0.addView(frameLayout);
        this.A2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        if (u0()) {
            i = 2131751523;
        } else {
            i = 2131751446;
        }
        String M0 = jh6.M0(i, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        if (u0()) {
            i2 = 2131751524;
        } else {
            i2 = 2131751447;
        }
        ceVar.U = jh6.M0(i2, null);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new ec8(this, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new dc8((byte) 1));
        ((lkb) this.q1).h(ceVar);
        ceVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
        this.E0.I();
        this.G0.I();
        this.F0.I();
        this.L2.I();
        this.N2.I();
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((nb9) arrayList.get(i)).b(true);
                i++;
            } else {
                ru7.f(this.c2).b(this, ru7.V);
                ru7.f(this.c2).b(this, ru7.H2);
                ru7.f(this.c2).b(this, ru7.A5);
                ru7.f(this.c2).b(this, ru7.p3);
                ru7.f(this.c2).b(this, ru7.C5);
                ru7.f(this.c2).b(this, ru7.I5);
                ru7.f(this.c2).b(this, ru7.e3);
                ru7.f(this.c2).b(this, ru7.l3);
                ru7.f(this.c2).b(this, ru7.E);
                ru7.e().b(this, ru7.n4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.E0.K();
        this.G0.K();
        this.F0.K();
        this.L2.K();
        this.N2.K();
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.h1();
        }
        pm pmVar = this.O2;
        if (pmVar != null) {
            pmVar.o(this);
            this.O2 = null;
        }
        rm rmVar = this.M2;
        if (rmVar != null) {
            rmVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((nb9) arrayList.get(i)).b(false);
                i++;
            } else {
                ru7.f(this.c2).n(this, ru7.V);
                ru7.f(this.c2).n(this, ru7.H2);
                ru7.f(this.c2).n(this, ru7.A5);
                ru7.f(this.c2).n(this, ru7.p3);
                ru7.f(this.c2).n(this, ru7.C5);
                ru7.f(this.c2).n(this, ru7.I5);
                ru7.f(this.c2).n(this, ru7.e3);
                ru7.f(this.c2).n(this, ru7.l3);
                ru7.f(this.c2).n(this, ru7.E);
                ru7.e().n(this, ru7.n4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), am.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = -1.0f;
        this.v2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        rf6 rf6Var;
        TLRPC.Peer l;
        long e = djc.h(this.c2).e();
        int i = (this.b1 > 0L ? 1 : (this.b1 == 0L ? 0 : -1));
        ukb ukbVar = this.j0;
        if (i < 0) {
            rf6 rf6Var2 = ukbVar.B0;
            if (rf6Var2 != null && z) {
                TLRPC.Peer l2 = rf6Var2.l();
                TLRPC.Chat M0 = li7.s1(this.c2).M0(Long.valueOf(-this.b1));
                if (ukbVar.B0.o() || ve2.w(14, M0)) {
                    if (l2 == null || this.b1 == fi3.n(l2) || fi3.n(l2) == djc.h(this.c2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (ukbVar != null && (rf6Var = ukbVar.B0) != null && rf6Var.o()) {
            if (!z || (l = ukbVar.B0.l()) == null || this.b1 == fi3.n(l) || fi3.n(l) == e || this.b1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.m2;
        if (((fy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    am.z0((SurfaceView) k40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) k40Var.f;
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
        fd8 fd8Var = this.C0;
        canvas.scale(i / fd8Var.getMeasuredWidth(), i2 / fd8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(cib cibVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        vd8 vd8Var = this.q1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        eib eibVar = new eib(context, i, this.b0);
        eibVar.M0(cibVar);
        rs1 rs1Var = eibVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof zhb) {
                    ((zhb) view).f(false);
                }
            }
        }
        eibVar.G0(true);
        eibVar.J1 = new ms6(this, storyItem, (byte) 28);
        ((lkb) vd8Var).h(eibVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.c2 = i;
        this.s1 = li7.s1(i).g0;
        this.K0.b = i;
        ec9 ec9Var = this.F1;
        if (ec9Var != null) {
            ec9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        ec9 ec9Var2 = this.R2;
        if (ec9Var2 != null) {
            ec9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(vd8 vd8Var) {
        this.q1 = vd8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.F2 != z) {
            this.F2 = z;
            if (z) {
                this.E0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.k1) {
            this.l2 = z;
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
        if (this.B0 != z) {
            this.B0 = z;
            this.C0.invalidate();
            if (this.k1 && this.j0.a && Build.VERSION.SDK_INT < 33) {
                ic7 ic7Var = this.v3;
                if (z) {
                    am.r(ic7Var);
                    am.g3(ic7Var, 250L);
                    return;
                }
                am.r(ic7Var);
                ukb ukbVar = ((lkb) this.q1).d;
                ukbVar.l1 = true;
                ukbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            gm gmVar = this.E0;
            if (z) {
                gmVar.x0();
                gmVar.u0 = false;
            } else {
                gmVar.w0(false);
                gmVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        fd8 fd8Var = this.C0;
        float x2 = view.getX() + fd8Var.getX() + x;
        float y = view.getY() + fd8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        feb febVar;
        ukb ukbVar = this.j0;
        if (ukbVar != null && (febVar = ukbVar.O0) != null && febVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User X1;
        if (u0() && (X1 = li7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-am.M(8.0f)) * this.D3;
        wd8 wd8Var = this.O0;
        wd8Var.setTranslationY(f2);
        wd8Var.setAlpha(1.0f - this.D3);
        float f3 = (-am.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.D3);
        float f4 = (-am.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.D3);
        float f5 = (-am.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        ad8 ad8Var = this.w1;
        if (ad8Var != null) {
            ad8Var.setTranslationY(am.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        fib fibVar = this.c0;
        if (fibVar != null) {
            fibVar.setTranslationY((-am.M(8.0f)) * this.D3);
            fibVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        vd8 vd8Var = this.q1;
        if (vd8Var == null) {
            f = 0.0f;
        } else {
            f = ((lkb) vd8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ad8 ad8Var2 = this.d0;
        if (ad8Var2 != null) {
            ad8Var2.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ad8 ad8Var3 = this.p0;
        if (ad8Var3 != null) {
            ad8Var3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        sc8 sc8Var = this.B1;
        if (sc8Var != null) {
            sc8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(sc9 sc9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        yd8 yd8Var = this.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && sc9Var == null) {
            V();
            this.s1.i0(this.b1, yd8Var.a, null);
        } else if (sc9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = oc9.a();
                vs5 b = vs5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, yd8Var.a, sc9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, yd8Var.a, sc9Var);
        }
        TL_stories.StoryItem storyItem2 = yd8Var.a;
        ad8 ad8Var = this.d0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.e0.setReaction(sc9.d(reaction));
            ad8Var.setContentDescription(jh6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.e0.setReaction(null);
            ad8Var.setContentDescription(jh6.M0(2131754846, null));
            z2 = false;
        }
        if (this.d1 && z) {
            TL_stories.StoryItem storyItem3 = yd8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = yd8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = yd8Var.a;
        vc9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        rf6 rf6Var;
        boolean z;
        if (this.n3 == null) {
            ukb ukbVar = this.j0;
            if (ukbVar != null && (rf6Var = ukbVar.B0) != null) {
                TLRPC.GroupCall groupCall = rf6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = li7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            sc8 sc8Var = this.B1;
            if (sc8Var != null && L1 != null) {
                sc8Var.G2(true);
            }
        }
    }
}
