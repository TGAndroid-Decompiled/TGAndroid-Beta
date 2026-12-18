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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class xl8 extends l4b implements r18 {
    public static final int I3 = 0;
    public long A0;
    public zk8 A1;
    public qr5 A2;
    public final hn A3;
    public long B0;
    public sq2 B1;
    public final qt8 B2;
    public final hn B3;
    public boolean C0;
    public da8 C1;
    public boolean C2;
    public final hn C3;
    public boolean D0;
    public ea8 D1;
    public xk8 D2;
    public float D3;
    public boolean E0;
    public hw7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public rk8 F1;
    public ac F2;
    public boolean F3;
    public final el8 G0;
    public e22 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public pr5 H1;
    public tk8 H2;
    public float H3;
    public final im I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public hk9 J1;
    public boolean J2;
    public final ImageReceiver K0;
    public LinearLayout K1;
    public boolean K2;
    public final ArrayList L0;
    public TextView L1;
    public boolean L2;
    public Runnable M0;
    public TextView M1;
    public boolean M2;
    public final cl8 N0;
    public bqb N1;
    public boolean N2;
    public final q14 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public aka P0;
    public final hn0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final hn0 Q1;
    public tm Q2;
    public final ld0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ul8 S0;
    public int S1;
    public rm S2;
    public final cqb T0;
    public ValueAnimator T1;
    public boolean T2;
    public i6g U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public hk9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public sl8 X0;
    public int X1;
    public float X2;
    public TL_stories.PeerStories Y0;
    public boolean Y1;
    public boolean Y2;
    public final ArrayList Z0;
    public boolean Z1;
    public float Z2;
    public final ImageView a0;
    public final ArrayList a1;
    public boolean a2;
    public int a3;
    public final ImageView b0;
    public final vl8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final a3a c1;
    public int c2;
    public int c3;
    public final ei9 d0;
    public ArrayList d1;
    public final int d2;
    public dk8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final y93 f0;
    public long f1;
    public v12 f2;
    public boolean f3;
    public final vrb g0;
    public boolean g1;
    public int g2;
    public p97 g3;
    public final zk8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public znb i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public pr5 j0;
    public boolean j1;
    public ea1 j2;
    public final jn0 j3;
    public pr5 k0;
    public boolean k1;
    public boolean k2;
    public final ca5 k3;
    public pr5 l0;
    public long l1;
    public float l2;
    public final an0 l3;
    public int m0;
    public final float m1;
    public f61 m2;
    public TL_stories.TL_premium_boostsStatus m3;
    public final kub n0;
    public int n1;
    public s n2;
    public cj1 n3;
    public final il8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final mk8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final u40 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final ro r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final wl8 s1;
    public final hn s2;
    public final dk8 s3;
    public final zk8 t0;
    public final fq t1;
    public final hn t2;
    public int t3;
    public jo u0;
    public tl8 u1;
    public float u2;
    public final dk8 u3;
    public jo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public hn w0;
    public vnb w1;
    public boolean w2;
    public final ArrayList w3;
    public hn x0;
    public boolean x1;
    public boolean x2;
    public boolean x3;
    public boolean y0;
    public boolean y1;
    public boolean y2;
    public boolean y3;
    public boolean z0;
    public boolean z1;
    public boolean z2;
    public final zi7 z3;

    public xl8(Context context, final kub kubVar, vl8 vl8Var, y93 y93Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        wl8 wl8Var = new wl8(this);
        this.s1 = wl8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new hn(this);
        this.t2 = new hn(this);
        qt8 qt8Var = new qt8();
        this.B2 = qt8Var;
        this.I2 = 1.0f;
        this.s3 = new dk8(this, (byte) 0);
        this.u3 = new dk8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new zi7(this, (byte) 7);
        this.A3 = new hn(this);
        this.B3 = new hn(this);
        this.C3 = new hn(this);
        this.E3 = new Path();
        qt8Var.E = new kn4(this);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.q2 = obj;
        this.r2 = new ro((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        im imVar = new im(this, (byte) 5);
        this.I0 = imVar;
        imVar.E0 = false;
        imVar.C1 = true;
        imVar.y = true;
        imVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.P2 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.R2 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.J0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.K0 = imageReceiver4;
        imageReceiver4.C1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        imVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new ld0((f6c) null);
        this.n0 = kubVar;
        this.b1 = vl8Var;
        this.t1 = vl8Var.g;
        this.w1 = ep7.s1(ztc.w0).O1();
        vl8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = y93Var;
        setClipChildren(false);
        cl8 cl8Var = new cl8(this, context, this.G0, y93Var, kubVar);
        this.N0 = cl8Var;
        an0 an0Var = new an0(0.8f, j6c.De, y93Var);
        this.l3 = an0Var;
        y95 y95Var = new y95();
        y95Var.a(lq2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && hwa.e()) {
            ca5 ca5Var = new ca5(y95Var);
            this.k3 = ca5Var;
            ca5Var.k(cm.M(8.0f));
            y95Var = ca5Var;
        } else {
            this.k3 = null;
        }
        s3d s3dVar = new s3d(this);
        jn0 jn0Var = new jn0(y95Var, y95Var, y95Var);
        jn0Var.h = s3dVar;
        jn0Var.i = this;
        this.j3 = jn0Var;
        this.P1 = jn0Var.c(this, an0Var, false);
        hn0 c = jn0Var.c(this, an0Var, false);
        this.Q1 = c;
        c.v(cm.M(32.0f));
        el8 el8Var = new el8(this, context, vl8Var, kubVar);
        this.G0 = el8Var;
        el8Var.setClipChildren(false);
        this.O0 = new q14(this.g2, el8Var);
        el8Var.addView(cl8Var, zdf.c(-1.0f, -1));
        il8 il8Var = new il8(this, getContext(), kubVar.H, kubVar, y93Var);
        this.o0 = il8Var;
        il8Var.e0.setOnClickListener(new ek8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(vl8Var.m);
        int M = cm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new ek8(this, (byte) 2));
        imageView.setContentDescription(on6.M0(2131745057, null));
        nkf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(vl8Var.n);
        imageView2.setPadding(M, M, M, M);
        zk8 zk8Var = new zk8(this, getContext(), (byte) 1);
        this.t0 = zk8Var;
        jo joVar = this.v0;
        if (joVar != null) {
            joVar.setCallback(zk8Var);
        }
        zk8Var.setWillNotDraw(false);
        zk8Var.setOnClickListener(new ek8(this, (byte) 3));
        zk8 zk8Var2 = new zk8(this, getContext(), (byte) 2);
        this.h0 = zk8Var2;
        jo joVar2 = this.u0;
        if (joVar2 != null) {
            joVar2.setCallback(zk8Var2);
        }
        zk8Var2.setWillNotDraw(false);
        zk8Var2.setOnClickListener(new ek8(this, (byte) 4));
        zk8Var2.setOnLongClickListener(new u0(this, kubVar, (byte) 6));
        znb znbVar = new znb(context, vl8Var);
        this.i0 = znbVar;
        znbVar.setPadding(M, M, M, M);
        zk8Var2.addView(this.i0, zdf.e(40, 40, 3));
        zk8Var.addView(imageView2, zdf.e(40, 40, 3));
        nkf.b(zk8Var2, 0.3f, 5.0f);
        nkf.b(zk8Var, 0.3f, 5.0f);
        imVar.C1 = true;
        imVar.o0(el8Var);
        a3a a3aVar = new a3a(10);
        this.c1 = a3aVar;
        el8Var.setOutlineProvider(a3aVar);
        el8Var.setClipToOutline(true);
        addView(el8Var);
        ul8 ul8Var = new ul8(context, wl8Var);
        this.S0 = ul8Var;
        ul8Var.setOnClickListener(new View.OnClickListener(this) {
            public final xl8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                kub kubVar2 = kubVar;
                xl8 xl8Var = this.b;
                switch (b) {
                    case 0:
                        if (xl8Var.s1.h()) {
                            kubVar2.T();
                            if (!kub.G1) {
                                ep7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = xl8Var.c0;
                            if (!kub.G1) {
                                i = 2131747989;
                            } else {
                                i = 2131743371;
                            }
                            b6Var.setContentDescription(on6.M0(i, null));
                            return;
                        }
                        xl8Var.R0(true);
                        return;
                    default:
                        long j = ztc.h(xl8Var.g2).n;
                        long j2 = xl8Var.f1;
                        if (j == j2) {
                            Bundle j3 = le9.j(1, "type");
                            j3.putLong("dialog_id", xl8Var.f1);
                            kubVar2.L(new uy6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            kubVar2.L(ProfileActivity.i3(j2));
                            return;
                        } else {
                            kubVar2.L(zw1.ka(j2));
                            return;
                        }
                }
            }
        });
        el8Var.addView(ul8Var, zdf.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.H0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.s0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, zdf.r(40, 40, 5));
        linearLayout.addView(zk8Var, zdf.r(40, 40, 5));
        linearLayout.addView(zk8Var2, zdf.r(40, 40, 5));
        addView(linearLayout, zdf.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(vl8Var.q);
        imageView3.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        imageView3.setBackground(j6c.c0(-1, 1, -1));
        imageView3.setContentDescription(on6.M0(2131754834, null));
        el8Var.addView(imageView3, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(vl8Var.r);
        imageView4.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        imageView4.setBackground(j6c.c0(-1, 1, -1));
        imageView4.setContentDescription(on6.M0(2131754803, null));
        el8Var.addView(imageView4, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new k67(kubVar, (byte) 13));
        imageView3.setOnClickListener(new ii(this, y93Var, kubVar, context, vl8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.c0 = b6Var;
        el8Var.addView(b6Var, zdf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        imageView6.setImageDrawable(vl8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        vrb vrbVar = new vrb(context);
        this.g0 = vrbVar;
        vrbVar.setOnClickListener(new ek8(this, (byte) 0));
        el8Var.addView(vrbVar, zdf.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final xl8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                kub kubVar2 = kubVar;
                xl8 xl8Var = this.b;
                switch (b) {
                    case 0:
                        if (xl8Var.s1.h()) {
                            kubVar2.T();
                            if (!kub.G1) {
                                ep7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = xl8Var.c0;
                            if (!kub.G1) {
                                i = 2131747989;
                            } else {
                                i = 2131743371;
                            }
                            b6Var2.setContentDescription(on6.M0(i, null));
                            return;
                        }
                        xl8Var.R0(true);
                        return;
                    default:
                        long j = ztc.h(xl8Var.g2).n;
                        long j2 = xl8Var.f1;
                        if (j == j2) {
                            Bundle j3 = le9.j(1, "type");
                            j3.putLong("dialog_id", xl8Var.f1);
                            kubVar2.L(new uy6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            kubVar2.L(ProfileActivity.i3(j2));
                            return;
                        } else {
                            kubVar2.L(zw1.ka(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new cqb(this, vl8Var);
        el8Var.addView(il8Var, zdf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        mk8 mk8Var = new mk8(this, context, kubVar, kubVar.w, view, frameLayout, kubVar);
        this.p0 = mk8Var;
        el8Var.addView(view, zdf.e(-1, 200, 87));
        el8Var.addView(mk8Var, zdf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        el8Var.addView(frameLayout, zdf.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = cm.M(20.0f);
        int o = lq2.o(-1, 100);
        b6Var.setBackground(j6c.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = cm.M(20.0f);
        int o2 = lq2.o(-1, 100);
        imageView3.setBackground(j6c.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = cm.M(20.0f);
        int o3 = lq2.o(-1, 100);
        imageView4.setBackground(j6c.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = cm.M(20.0f);
        int o4 = lq2.o(-1, 100);
        imageView.setBackground(j6c.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = cm.M(20.0f);
        int o5 = lq2.o(-1, 100);
        zk8Var2.setBackground(j6c.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = cm.M(20.0f);
        int o6 = lq2.o(-1, 100);
        zk8Var.setBackground(j6c.g0(M7, M7, M7, M7, 0, o6, o6));
        t4c t4cVar = il8Var.c0;
        View m = t4cVar.m(context);
        cm.E2(m);
        addView(m);
        t4cVar.D = new vt1(this, (byte) 2);
        t4cVar.Q(this);
    }

    public static void K0(unb unbVar, ImageReceiver imageReceiver, String str) {
        if (unbVar.s) {
            imageReceiver.X(null, null, qy5.g(unbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(qy5.g(unbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        bla blaVar = this.n0.x;
        if (blaVar == null) {
            f = 0.0f;
        } else {
            f = blaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        kub kubVar;
        if (!this.s1.f || (kubVar = this.n0) == null || kubVar.E0 == null || p0(true)) {
            return 0L;
        }
        return kubVar.E0.m();
    }

    public final boolean A0() {
        rk8 rk8Var = this.F1;
        if (rk8Var == null) {
            return false;
        }
        boolean z = rk8Var.r3;
        if (z) {
            rk8Var.j2();
        }
        cm.g3(new dk8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        lk8 lk8Var;
        jz0 jz0Var;
        int i;
        long j2;
        ep7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = ztc.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = gl3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = gl3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        lk8 lk8Var2 = new lk8(this, (byte) 0);
        y93 y93Var = new y93();
        jz0 jz0Var2 = new jz0(1, (f6c) y93Var, context, false);
        jz0Var2.D();
        jz0Var2.x0 = false;
        LinearLayout k = le9.k(context, 1);
        jz0Var2.Q = k;
        int[] iArr = ep7.s1(i2).Z3;
        CharSequence j0 = ug7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            lk8Var = lk8Var2;
            jz0Var = jz0Var2;
            i = ((cn[]) spannable.getSpans(0, j0.length(), cn.class)).length + ((j14[]) spannable.getSpans(0, j0.length(), j14.class)).length;
        } else {
            j = j3;
            lk8Var = lk8Var2;
            jz0Var = jz0Var2;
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
        View f71Var = new f71(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        hl6 hl6Var = new hl6(i2, context, true);
        LinearLayout k2 = le9.k(context, 0);
        ld ldVar = new ld(context, on6.M0(2131748496, null), y93Var);
        k2.addView(ldVar, zdf.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        ld ldVar2 = new ld(context, on6.M0(2131748497, null), y93Var);
        k2.addView(ldVar2, zdf.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        ld ldVar3 = new ld(context, on6.M0(2131748498, null), y93Var);
        k2.addView(ldVar3, zdf.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        hr5 hr5Var = new hr5(context, y93Var, r6);
        lk8 lk8Var3 = lk8Var;
        yvc[] yvcVarArr = {new gr5(jArr, f71Var, new mq2[1], obj, hl6Var, i2, ldVar, ldVar2, ldVar3, hr5Var, new boolean[]{true}, (byte) 0)};
        hl6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ep7.s1(i2).q4.V2.f();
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
        if (arrayList.isEmpty() || ((Integer) y40.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        hr5Var.i0 = iArr5;
        hr5Var.setValue((int) jArr[0]);
        k.addView(hr5Var, zdf.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        yvcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        k.addView(k2, zdf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = j6c.d5;
        TextView b = ymf.b(context, 20.0f, i10, true, y93Var);
        le9.q(b, 17, null, 2131748493);
        k.addView(b, zdf.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = ymf.b(context, 14.0f, i10, false, y93Var);
        b2.setGravity(17);
        le9.r(null, null, 2131748494, new Object[]{r}, b2);
        k.addView(b2, zdf.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        k.addView(hl6Var, zdf.t(-2, -2, 17, 42, 22, 42, 20));
        k.addView(f71Var, zdf.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        jz0Var.show();
        f71Var.setOnClickListener(new i65(lk8Var3, jArr, jz0Var, (byte) 4));
    }

    public final void C0() {
        wl8 wl8Var = this.s1;
        if (wl8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = wl8Var.a.id;
        tL_stories_exportStoryLink.peer = ep7.s1(this.g2).j1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        f61 f61Var = this.m2;
        f61Var.d1 = this.f1;
        f61Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((bub) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ep7.s1(this.g2).S0(this.f1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.n0.L(new zw1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.F0(long):void");
    }

    public final void G0() {
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if ((storyItem == null && wl8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = wl8Var.f();
        boolean z = wl8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        wl8 wl8Var;
        if (this.o1 != z) {
            this.o1 = z;
            ei9 ei9Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    kub kubVar = ((bub) this.u1).d;
                    kubVar.o1 = true;
                    kubVar.U();
                    zi7 zi7Var = this.z3;
                    cm.r(zi7Var);
                    cm.g3(zi7Var, 100L);
                }
                F0(j);
                X0();
                ei9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                if (this.s1.a != null) {
                    pj4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + wl8Var.a.id + " " + wl8Var.d());
                }
            } else {
                Z();
                ei9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.e(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                kub kubVar2 = ((bub) this.u1).d;
                kubVar2.L0 = false;
                kubVar2.U();
            }
            if (this.o1) {
                i = 3;
            } else {
                i = 2;
            }
            this.I0.R(i);
            if (this.o1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.J0.R(i2);
            if (this.o1) {
                i3 = 2;
            }
            this.K0.R(i3);
            if (this.g1 || this.h1) {
                vnb vnbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                cu6 cu6Var = vnbVar.m;
                b4d b4dVar = (b4d) cu6Var.f(j2);
                if (b4dVar == null) {
                    b4dVar = new b4d(vnbVar.a, j2, vnbVar);
                    cu6Var.k(j2, b4dVar);
                }
                b4dVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            wl8 wl8Var = this.s1;
            wl8Var.b = null;
            wl8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        vnb vnbVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            vnbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = vnbVar.x(j);
        if (x == null) {
            x = vnbVar.y(j);
        } else {
            z = false;
        }
        vnbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ul8 ul8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                ul8Var.b.l(on6.M0(2131745239, null), false);
                ul8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = ep7.s1(this.g2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232832).mutate();
                mutate.setAlpha(255);
                pq2 pq2Var = new pq2(mutate, null);
                pq2Var.x = true;
                int M = cm.M(16.0f);
                int M2 = cm.M(16.0f);
                pq2Var.h = M;
                pq2Var.n = M2;
                ul8Var.b.i(pq2Var);
            } else {
                ul8Var.b.i(null);
            }
            if (X1 != null) {
                ul8Var.b.l(m14.m(cm.D2(gz2.p(X1)), ul8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ul8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-j));
        zg0 zg0Var = ul8Var.b;
        zg0 zg0Var2 = ul8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        zg0Var.l(cm.D2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232832).mutate();
            mutate2.setAlpha(255);
            pq2 pq2Var2 = new pq2(mutate2, null);
            pq2Var2.x = true;
            int M3 = cm.M(16.0f);
            int M4 = cm.M(16.0f);
            pq2Var2.h = M3;
            pq2Var2.n = M4;
            zg0Var2.i(pq2Var2);
            return;
        }
        zg0Var2.i(null);
    }

    public final void M0(float f, float f2, aka akaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != akaVar) {
            this.P0 = akaVar;
            if (akaVar != null) {
                ImageReceiver imageReceiver = akaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    im imVar = this.I0;
                    imVar.g0 = null;
                    imVar.d1.setShader(null);
                    imVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        wl8 wl8Var = this.s1;
        if (wl8Var.a != null) {
            kub kubVar = this.n0;
            if (kubVar.f != null) {
                String b = wl8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    mw0 mw0Var = new mw0(this.f0, (byte) 5);
                    if (this.h1) {
                        chat = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                    }
                    if (ep7.s1(this.g2).l5() && ((!this.h1 && !muc.C(this.f1)) || dg2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xk8 xk8Var = new xk8(this, kubVar.f.getContext(), b, b, z2, mw0Var);
                    this.D2 = xk8Var;
                    xk8Var.c2 = true;
                    TL_stories.StoryItem storyItem = wl8Var.a;
                    storyItem.dialogId = this.f1;
                    xk8Var.z2 = storyItem;
                    xk8Var.m2 = new kf8(this, (byte) 1);
                    ((bub) this.u1).h(xk8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.L1.startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
            }
        }
    }

    public final void O0() {
        el8 el8Var = this.G0;
        y93 y93Var = this.f0;
        new d51(el8Var, y93Var).t(on6.M0(2131743355, null), y93Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        eeVar.X = on6.M0(2131746824, null);
        ((bub) this.u1).h(eeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            wl8 wl8Var = this.s1;
            if (wl8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(wl8Var.a);
                kub kubVar = ((bub) this.u1).d;
                kubVar.s1 = z;
                kubVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new hk8(this, (byte) 1));
                    ofFloat.addListener(new ok8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i83.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new pk8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            pr5 pr5Var = new pr5(getContext(), 1);
            pr5Var.p(1.0f, -56.0f);
            this.k0 = pr5Var;
            pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
            this.G0.addView(this.k0, zdf.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        pr5 pr5Var2 = this.k0;
        if (z) {
            i = 2131744128;
        } else {
            i = 2131743978;
        }
        pr5Var2.v(on6.M0(i, null));
        this.k0.x();
    }

    public final void S0() {
        String str;
        w41 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                ig6.i1(new nw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            kub kubVar = this.n0;
            if (kubVar != null) {
                kubVar.n1 = true;
                kubVar.U();
            }
            ep7.s1(this.g2).G0().a(this.f1, new lk8(this, (byte) 1));
            return;
        }
        rk8 rk8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        cm.D3(i, rk8Var, null);
        uy0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = muc.r(ep7.s1(this.g2).X1(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean N3 = ep7.s1(this.g2).N3();
        y93 y93Var = this.f0;
        el8 el8Var = this.G0;
        if (N3) {
            K = new d51(el8Var, y93Var).Q(2131624227, 36, cm.V2(on6.a0(null, null, 2131743280, str)));
        } else {
            K = new d51(el8Var, y93Var).K(2131624227, cm.V2(on6.a0(null, null, 2131743280, str)), on6.M0(2131743281, null), new dk8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean T0(boolean z) {
        if (this.n0.U0) {
            z = !z;
        }
        int i = this.n1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.n1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.n1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        xl8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        kub kubVar = this.n0;
        kubVar.getClass();
        if (j != 0 && storyItem != null) {
            kub.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        aub aubVar = kubVar.r0;
        if (aubVar != null && (currentPeerView = aubVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            w41 J = new d51(this.G0, this.f0).J(2131624029, on6.M0(2131748165, null), on6.M0(2131743071, null), 5000, false, new dk8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ep7.s1(this.g2).r0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        cm.g3(new ru0(this, ep7.s1(this.g2), j, !z, str, user), 200L);
    }

    public final void V() {
        znb znbVar = this.i0;
        znbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ql(znbVar, (byte) 1)).setDuration(150L).start();
        int M = cm.M(8.0f);
        znb znbVar2 = new znb(getContext(), this.b1);
        this.i0 = znbVar2;
        znbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, zdf.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!ep7.s1(this.g2).l5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            xk8 xk8Var = this.D2;
            if (xk8Var != null) {
                xk8Var.dismiss();
            }
            cm.g3(new dk8(this, (byte) 8), 120L);
            return;
        }
        P0();
    }

    public final void W(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.H3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new hk8(this, (byte) 2));
        this.G3.addListener(new ok8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(i83.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (ep7.s1(this.g2).x2()) {
            i5.b(this.g2);
            return;
        }
        int i = hwa.a0;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            hwa.a0 = i2;
            hwa.P(i2);
            ee eeVar = new ee(0, this.f0, getContext());
            eeVar.setTitle(on6.M0(2131744409, null));
            eeVar.n(on6.M0(2131744410, null));
            String M0 = on6.M0(2131746351, null);
            pe peVar = new pe(runnable, (byte) 15);
            eeVar.p0 = M0;
            eeVar.q0 = peVar;
            String M02 = on6.M0(2131752564, null);
            ce8 ce8Var = new ce8((byte) 8);
            eeVar.r0 = M02;
            eeVar.s0 = ce8Var;
            eeVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.X0():void");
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
        this.i2 = false;
        this.z2 = true;
        this.f3 = false;
        this.h1 = false;
        this.i1 = false;
        long j = this.f1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ul8 ul8Var = this.S0;
        ld0 ld0Var = this.R0;
        if (i4 >= 0) {
            if (j == ztc.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            TLRPC.User X1 = ep7.s1(this.g2).X1(Long.valueOf(this.f1));
            TL_account.RequirementToContact P2 = ep7.s1(this.g2).P2(this.f1);
            if (!ztc.h(this.g2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = gl3.j(P2);
            ld0Var.q(X1);
            ul8Var.a.getImageReceiver().T(X1, ld0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = g31.a;
            } else {
                this.f3 = true;
            }
            TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
            boolean V = dg2.V(M0);
            this.i1 = !V;
            if (!V && ep7.s1(this.g2).N0(-this.f1) == null) {
                sr7.a0(this.g2).H0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !dg2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = ep7.s1(this.g2).M1(this.f1);
            ld0Var.p(M0);
            ul8Var.a.getImageReceiver().T(M0, ld0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            vnb vnbVar = this.w1;
            long j2 = this.f1;
            cu6 cu6Var = vnbVar.m;
            b4d b4dVar = (b4d) cu6Var.f(j2);
            if (b4dVar == null) {
                b4dVar = new b4d(vnbVar.a, j2, vnbVar);
                cu6Var.k(j2, b4dVar);
            }
            b4dVar.b(true);
        }
        b1();
        this.n1 = i;
        if (i < 0) {
            this.n1 = 0;
        }
        this.A0 = 0L;
        this.C0 = false;
        this.m3 = null;
        this.n3 = null;
        boolean z8 = this.h1;
        el8 el8Var = this.G0;
        kub kubVar = this.n0;
        int i5 = 8;
        wl8 wl8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || wl8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat M02 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                rk8 rk8Var = this.F1;
                if (wl8Var.f || (!u0() && this.i1 && (dg2.q(M02) || dg2.s0(M02)))) {
                    i5 = 0;
                }
                rk8Var.setVisibility(i5);
                rk8 rk8Var2 = this.F1;
                boolean z9 = wl8Var.f;
                p0(true);
                rk8Var2.W1(z9);
                rk8 rk8Var3 = this.F1;
                if (wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                rk8Var3.d2(z4, true);
                lz3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = wl8Var.a;
                kubVar.getClass();
                editField.setText(kub.y(j3, storyItem));
                this.F1.O1(this.g2, this.f1);
                this.F1.D2(M02, null);
            }
            jo joVar = this.u0;
            y93 y93Var = this.f0;
            if (joVar == null) {
                jo joVar2 = new jo(false, false, false);
                this.u0 = joVar2;
                zk8 zk8Var = this.h0;
                joVar2.setCallback(zk8Var);
                this.u0.u(y93Var.i(j6c.A6));
                this.u0.w(cm.M(14.0f));
                this.w0 = new hn(zk8Var);
            }
            zk8 zk8Var2 = this.t0;
            if (zk8Var2 != null && this.v0 == null) {
                jo joVar3 = new jo(false, false, false);
                this.v0 = joVar3;
                joVar3.setCallback(zk8Var2);
                this.v0.u(y93Var.i(j6c.A6));
                this.v0.w(cm.M(14.0f));
                this.x0 = new hn(zk8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            el8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = wl8Var.f;
            zk8 zk8Var3 = this.A1;
            if (z10) {
                zk8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                zk8Var3.setVisibility(0);
                rk8 rk8Var4 = this.F1;
                if (rk8Var4 != null) {
                    rk8Var4.setVisibility(8);
                }
            }
            rk8 rk8Var5 = this.F1;
            if (rk8Var5 != null) {
                boolean z11 = wl8Var.f;
                p0(true);
                rk8Var5.W1(z11);
                rk8 rk8Var6 = this.F1;
                if (wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                rk8Var6.d2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(kubVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (kubVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (kubVar.S0 < ((Integer) y40.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (!isEmpty) {
                        this.n1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.w1.f.get(this.f1)) {
                                this.n1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            el8Var.invalidate();
            invalidate();
        } else {
            if (this.F1 == null) {
                f0();
            }
            if (this.j1 && this.K1 == null) {
                j0();
            }
            if (this.K1 != null) {
                if (this.j1 || this.k1) {
                    Y0();
                }
                LinearLayout linearLayout = this.K1;
                if ((this.j1 && !wl8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            bqb bqbVar = this.N1;
            if (bqbVar != null) {
                bqbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            rk8 rk8Var7 = this.F1;
            if (rk8Var7 != null) {
                if (!u0() && !muc.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                rk8Var7.setVisibility(i2);
                rk8 rk8Var8 = this.F1;
                boolean z12 = wl8Var.f;
                p0(true);
                rk8Var8.W1(z12);
                rk8 rk8Var9 = this.F1;
                if (wl8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rk8Var9.d2(z2, true);
                lz3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                kubVar.getClass();
                editField2.setText(kub.y(j4, storyItem2));
                this.F1.O1(this.g2, this.f1);
                TLRPC.UserFull Y1 = ep7.s1(this.g2).Y1(this.f1);
                if (Y1 != null) {
                    this.F1.D2(null, Y1);
                } else {
                    ep7.s1(this.g2).f3(ep7.s1(this.g2).X1(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            zk8 zk8Var4 = this.A1;
            if (zk8Var4 != null) {
                zk8Var4.setVisibility(8);
            }
            el8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        int i;
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(on6.M0(2131748505, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.i1) {
                i = 2131744186;
            } else {
                i = 2131744014;
            }
            textView.setText(on6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(on6.M0(2131744013, null));
        }
    }

    public final void Z() {
        il8 il8Var = this.o0;
        if (il8Var.c0.w()) {
            il8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        kub kubVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((unb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == kubVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(kubVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (kubVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (kubVar.S0 < ((Integer) y40.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = kubVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !kubVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.Y0.max_read_id) {
                        this.n1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.n1 == -1) {
            this.n1 = 0;
        }
    }

    public final void a0() {
        if (this.o1) {
            ((bub) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var != null && this.g3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(kub.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(on6.M0(2131743093, null));
                } else if (Math.abs(kub.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(on6.M0(2131743095, null));
                } else if (Math.abs(kub.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(on6.M0(2131743096, null));
                } else if (Math.abs(kub.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(on6.M0(2131743097, null));
                } else {
                    int i = (Math.abs(kub.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(kub.E1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.h3;
                    if (i < 0) {
                        c8Var2.setSubtext(on6.M0(2131743094, null));
                    } else {
                        c8Var2.setSubtext(on6.a0(null, null, 2131743098, n6b.a(kub.E1).concat("x")));
                    }
                }
            }
            this.g3.F0(z, kub.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            dk8 dk8Var = this.s3;
            cm.r(dk8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.P(true);
            boolean z2 = this.j1;
            wl8 wl8Var = this.s1;
            if ((z2 && !wl8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.Y1(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.Y1(fhb.b1(on6.a0(null, null, 2131743448, on6.E(this.l1, ','))), z);
            } else {
                if (!wl8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = on6.a0(null, null, 2131744412, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        rk8 rk8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = on6.a0(null, null, 2131744412, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            rk8Var.e = a02;
                            rk8Var.f = format;
                            rk8Var.z2(z);
                        } else {
                            rk8Var.Y1(on6.a0(null, null, 2131744413, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        cm.g3(dk8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = wl8Var.f;
                rk8 rk8Var2 = this.F1;
                if (z3) {
                    long starsPrice = rk8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    rk8 rk8Var3 = this.F1;
                    if (i6 > 0) {
                        rk8Var3.Y1(fhb.h1(false, on6.a0(null, null, 2131751963, on6.E((int) starsPrice, ',')), this.F1.j7), z);
                        mq2 mq2Var = this.F1.j7[0];
                        if (mq2Var != null) {
                            mq2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    rk8Var3.Y1(on6.M0(2131751964, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745854;
                } else {
                    i = 2131745859;
                }
                rk8Var2.Y1(on6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        onb onbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        kub kubVar = this.n0;
        if (kubVar.Q0) {
            if (!kubVar.V0) {
                arrayList.add(kubVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (onbVar = kubVar.R0) != null) {
                if (onbVar instanceof inb) {
                    arrayList3.clear();
                    ArrayList E = ep7.s1(this.g2).O1().E(this.f1);
                    String str = ((inb) kubVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            unb unbVar = (unb) E.get(i2);
                            aqb aqbVar = unbVar.c;
                            if (aqbVar != null && !aqbVar.g && TextUtils.equals(aqbVar.K0, str)) {
                                arrayList3.add(unbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    ug7 f = kubVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (kubVar.R0 != null) {
                while (i < kubVar.R0.i.size()) {
                    arrayList.add(((ug7) kubVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = kubVar.T0;
                if (peerStories != null && gl3.n(peerStories.peer) == this.f1) {
                    x = kubVar.T0;
                    this.Y0 = x;
                } else {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                }
                this.h2 = 0;
                if (x != null) {
                    this.h2 = x.stories.size();
                    arrayList.addAll(this.Y0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.w1.E(this.f1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.e1 = getStoriesCount();
    }

    public final boolean c0() {
        if (this.W2) {
            if (this.V2.getReactionsWindow() != null) {
                int i = this.c2;
                hk9 hk9Var = this.V2;
                if (i > 0) {
                    cm.w1(hk9Var.getReactionsWindow().c);
                    return true;
                }
                hk9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        cl8 cl8Var = this.N0;
        if (cl8Var != null) {
            pr5 pr5Var = cl8Var.c;
            if (pr5Var != null) {
                pr5Var.f(true);
                cl8Var.c = null;
            }
            cl8Var.b = null;
            cl8Var.invalidate();
            cl8Var.b(false);
        }
        il8 il8Var = this.o0;
        if (il8Var.c0.w()) {
            il8Var.c0.e(false);
            return true;
        }
        pr5 pr5Var2 = this.j0;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
        pr5 pr5Var3 = this.k0;
        if (pr5Var3 != null) {
            pr5Var3.f(true);
        }
        qr5 qr5Var = this.A2;
        if (qr5Var != null) {
            qr5Var.a();
        }
        sl8 sl8Var = this.X0;
        if (sl8Var != null && sl8Var.a) {
            sl8Var.a();
            return true;
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null && rk8Var.Y0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ee eeVar = alertDialog$Builder.a;
            if (z) {
                eeVar.V = on6.M0(2131751354, null);
                eeVar.X = on6.M0(2131751355, null);
            } else {
                eeVar.V = on6.M0(2131751351, null);
                eeVar.X = on6.M0(2131751352, null);
            }
            alertDialog$Builder.j(on6.M0(2131751353, null), new bk8(this, (byte) 1));
            alertDialog$Builder.g(on6.M0(2131751730, null), null);
            ((bub) this.u1).h(eeVar);
            return true;
        }
        hk9 hk9Var2 = this.J1;
        if (hk9Var2 != null && hk9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        rk8 rk8Var2 = this.F1;
        if (rk8Var2 != null && rk8Var2.W0()) {
            int i2 = this.c2;
            rk8 rk8Var3 = this.F1;
            if (i2 > 0) {
                cm.w1(rk8Var3.getEmojiView());
                return true;
            }
            rk8Var3.Q0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= cm.M(20.0f)) {
            rk8 rk8Var4 = this.F1;
            if (rk8Var4 != null) {
                long j = this.f1;
                TL_stories.StoryItem storyItem = this.s1.a;
                Editable editText = rk8Var4.getEditText();
                this.n0.getClass();
                kub.N(j, storyItem, editText);
            }
            cm.w1(this.F1);
            return true;
        } else if (il8Var.getVisibility() != 0 || il8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            il8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        v12 v12Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem == null) {
            storyItem = wl8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                kub kubVar = this.n0;
                zk8 zk8Var = this.h0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    jo joVar = this.v0;
                    if (joVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.z0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        joVar.t(num, z4, true);
                        this.z0 = true;
                    } else {
                        this.z0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        jo joVar2 = this.u0;
                        String num2 = Integer.toString(i3);
                        if (z && this.y0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        joVar2.t(num2, z3, true);
                        this.y0 = true;
                        z2 = true;
                    } else {
                        this.y0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        hn hnVar = this.w0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        hnVar.e(true, f2);
                        hn hnVar2 = this.x0;
                        if (hnVar2 != null) {
                            if (this.z0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            hnVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!dg2.q(M03) && !dg2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (kubVar.R0 == null) {
                            M02 = on6.M0(2131747733, null);
                        } else {
                            M02 = on6.M0(2131747732, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(cm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new mq2(2131231191, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) cm.p0(storyItem.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = zk8Var.getLayoutParams();
                    float M = cm.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + cm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = cm.M(40.0f) + zk8Var.getLayoutParams().width;
                    zk8 zk8Var2 = this.t0;
                    if (zk8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = zk8Var2.getLayoutParams();
                        float M2 = cm.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + cm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += zk8Var2.getLayoutParams().width;
                        zk8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    zk8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = wl8Var.a;
                    cl8 cl8Var = this.N0;
                    if (storyItem2 == null) {
                        cl8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < cl8Var.getChildCount(); i4++) {
                        if (cl8Var.getChildAt(i4) instanceof yrb) {
                            ((yrb) cl8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = ep7.s1(this.g2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.f2.b(i7, this.g2, b2);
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
                        v12Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        v12Var.b(i8, this.g2, null);
                        i8++;
                    }
                    v12Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        mq2 mq2Var = new mq2(2131231993, 0);
                        mq2Var.y = -53704;
                        mq2Var.n = cm.M(0.2f);
                        spannableStringBuilder2.setSpan(mq2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        mq2 mq2Var2 = new mq2(2131231984, 0);
                        mq2Var2.y = -14161823;
                        mq2Var2.n = cm.M(0.2f);
                        spannableStringBuilder2.setSpan(mq2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    v12 v12Var2 = this.f2;
                    if (i7 == 0) {
                        v12Var2.setVisibility(8);
                        this.e2.setTranslationX(cm.M(16.0f));
                    } else {
                        v12Var2.setVisibility(0);
                        this.e2.setTranslationX(cm.M(10.0f) + fr1.i(i7, 1, cm.M(20.0f), cm.M(24.0f) + cm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (kubVar.R0 == null) {
                        M0 = on6.M0(2131747733, null);
                    } else {
                        M0 = on6.M0(2131747732, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(cm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                zk8Var.getLayoutParams().width = cm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            this.e2.setText("");
            this.j2.setVisibility(8);
            this.f2.setVisibility(8);
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            f61 f61Var = new f61(this, getContext(), this.f0);
            this.m2 = f61Var;
            f61Var.g3 = new vk8(this);
            f61Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            f61 f61Var2 = this.m2;
            f61Var2.a1 = true;
            f61Var2.u0();
            f61 f61Var3 = this.m2;
            f61Var3.b1 = new wk8(this);
            f61Var3.i0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        rk8 rk8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        zk8 zk8Var;
        ImageView imageView;
        il8 il8Var;
        zk8 zk8Var2;
        boolean z2;
        float f11;
        hk9 hk9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((bub) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hn hnVar = this.s2;
        hnVar.e(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = dff.a(this.l2 / i4, 0.0f, 1.0f);
        } else if (this.Z1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        hn hnVar2 = this.A3;
        float f16 = hnVar2.c;
        hn hnVar3 = this.B3;
        float f17 = hnVar3.c;
        hn hnVar4 = this.C3;
        float f18 = hnVar4.c;
        if (this.k2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        hnVar2.e(false, f3);
        if (!this.M2) {
            rk8 rk8Var2 = this.F1;
            if (rk8Var2 != null && !TextUtils.isEmpty(rk8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            hnVar3.e(false, f14);
        }
        rk8 rk8Var3 = this.F1;
        if (rk8Var3 != null && rk8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        hnVar4.e(false, f4);
        final rk8 rk8Var4 = this.F1;
        if (rk8Var4 != null) {
            xl8 xl8Var = rk8Var4.v9;
            f5 = 1.0f;
            int backgroundTop = rk8Var4.getBackgroundTop();
            int i5 = rk8Var4.s9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (rk8Var4.L2 + i5) - backgroundTop;
                rk8Var4.setAnimatedTop(i6);
                xl8Var.z2 = true;
                ValueAnimator valueAnimator = xl8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xl8Var.I1.cancel();
                }
                View view = rk8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    rk8Var4.y2.setTranslationY(((1.0f - rk8Var4.getTopViewEnterProgress()) * rk8Var4.y2.getLayoutParams().height) + rk8Var4.L2);
                }
                xl8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                xl8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        rk8 rk8Var5 = rk8Var4;
                        switch (b) {
                            case 0:
                                rk8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xl8 xl8Var2 = rk8Var5.v9;
                                xl8Var2.z2 = true;
                                xl8Var2.invalidate();
                                rk8Var5.invalidate();
                                return;
                            default:
                                rk8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                xl8Var.I1.addListener(new ra8(rk8Var4, (byte) 6));
                xl8Var.I1.setDuration(250L);
                xl8Var.I1.setInterpolator(fe2.V);
                xl8Var.I1.start();
                rk8Var4.s9 = 0;
            }
            if (rk8Var4.f4) {
                float scrollY = (rk8Var4.u9 - rk8Var4.I0.getScrollY()) + (rk8Var4.t9 - rk8Var4.I0.getMeasuredHeight());
                yz1 yz1Var = rk8Var4.I0;
                yz1Var.setOffsetY(yz1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(rk8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        rk8 rk8Var5 = rk8Var4;
                        switch (b) {
                            case 0:
                                rk8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xl8 xl8Var2 = rk8Var5.v9;
                                xl8Var2.z2 = true;
                                xl8Var2.invalidate();
                                rk8Var5.invalidate();
                                return;
                            default:
                                rk8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = rk8Var4.r9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                rk8Var4.r9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(fe2.V);
                ofFloat2.start();
                rk8Var4.f4 = false;
                xl8Var.d1();
            }
            rk8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        rk8 rk8Var5 = this.F1;
        if (rk8Var5 != null && rk8Var5.W0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(lq2.f(this.U1, -14933463, j6c.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.H3) * nk4.h(f19, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(lq2.o(-16777216, (int) ((f5 - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        kub kubVar = this.n0;
        if (z4 || this.D3 != kubVar.h0 || hnVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f15 != this.V1 || f16 != hnVar2.c || z || f18 != hnVar4.c || f17 != hnVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (hnVar.c > this.u2 ? 1 : (hnVar.c == this.u2 ? 0 : -1));
            el8 el8Var = this.G0;
            if (i7 != 0) {
                el8Var.invalidate();
            }
            if (f15 != 0.0f) {
                el8Var.setLayerType(2, null);
            } else {
                el8Var.setLayerType(0, null);
            }
            this.u2 = hnVar.c;
            this.V1 = f15;
            this.U1 = f2;
            this.D3 = kubVar.h0;
            float height = this.l2 - (getHeight() - el8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = rk8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - el8Var.getBottom());
            rk8 rk8Var6 = this.F1;
            if (rk8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = rk8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            rk8 rk8Var7 = this.F1;
            if (rk8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = rk8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(cm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + cm.M(6.0f)));
                }
                lz3 editField = this.F1.getEditField();
                zoa senderSelectView = this.F1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float U1 = cm.U1(0.88f, 1.0f, f2);
                    editField.setScaleX(U1);
                    editField.setScaleY(U1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float U12 = cm.U1(0.8f, f13, f2);
                    senderSelectView.setScaleX(U12);
                    senderSelectView.setScaleY(U12);
                    senderSelectView.setTranslationY(cm.X1(f2, -cm.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.b2) {
                M = 0.0f;
            } else {
                M = cm.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.b2 && !this.Z1) {
                i = cm.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (cm.M(f8) * f2) + max3;
            mk8 mk8Var = this.p0;
            ev evVar = mk8Var.c;
            mk8Var.O = M2;
            if (Math.abs(mk8Var.P - max4) > 0.1f) {
                mk8Var.P = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                evVar.setPadding(cm.M(8.0f), Math.max(0, ((int) max4) - evVar.getTop()) + cm.M(7.5f), cm.M(8.0f), cm.M(7.5f));
                if (!evVar.canScrollVertically(1)) {
                    mk8Var.d.g1(0, cm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            mk8Var.setTranslationY(-mk8Var.O);
            mk8Var.invalidate();
            xl6 xl6Var = kubVar.H0;
            if (xl6Var != null) {
                xl6Var.setKeyboardOffset(max);
            }
            hk9 hk9Var2 = this.J1;
            wl8 wl8Var = this.s1;
            if (hk9Var2 != null) {
                if (this.U1 > 0.0f && (wl8Var == null || !wl8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                hk9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                zk8Var = this.t0;
                imageView = this.r0;
                il8Var = this.o0;
                zk8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != il8Var.c0.m(getContext())) {
                    rk8 rk8Var8 = this.F1;
                    if (rk8Var8 != null && childAt == rk8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof qr5) {
                        qr5 qr5Var = (qr5) childAt;
                        View view2 = qr5Var.c;
                        if (view2 != null) {
                            qr5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != el8Var && childAt != imageView && childAt != this.s0 && childAt != zk8Var && childAt != this.A2 && childAt != this.H1 && childAt != zk8Var2 && ((hk9Var = this.V2) == null || hk9Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f20 = this.U1;
                        f20 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.o2) * f21) - (cm.M(7.0f) * f20)) - this.l2) - (cm.M(f10) * f21)) - (cm.M(20.0f) * kubVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f12 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = kubVar.h0 * (-cm.M(20.0f));
                        }
                        if (childAt == this.H2) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f12 = this.U1;
                            childAt.invalidate();
                        }
                        if (childAt == this.G1) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f12 *= this.U1;
                        }
                        if (childAt == this.J1) {
                            float f22 = (1.0f - hnVar3.c) * (1.0f - f18) * (1.0f - hnVar2.c) * this.U1;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.J1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            rk8 rk8Var9 = this.F1;
                            if (rk8Var9 == null || childAt != rk8Var9.G2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.A1) {
                    if (this.b2) {
                        childAt.setAlpha((1.0f - this.H3) * (1.0f - this.V1) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.H3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.H3) * f26);
            zk8Var2.setAlpha((1.0f - this.H3) * f26);
            if (zk8Var != null) {
                zk8Var.setAlpha((1.0f - this.H3) * f26);
            }
            for (int i9 = 0; i9 < el8Var.getChildCount(); i9++) {
                View childAt2 = el8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    ul8 ul8Var = this.S0;
                    b6 b6Var = this.c0;
                    if (childAt2 != ul8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != b6Var && childAt2 != this.A1 && childAt2 != il8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.I2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.H3;
                        if (childAt2 == il8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = cm.M(40.0f);
                if (!wl8Var.f) {
                    if (this.w2) {
                        M4 += cm.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += cm.M(46.0f);
                    }
                    if (zk8Var2.getVisibility() == 0) {
                        M4 = (M4 - cm.M(40.0f)) + zk8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = cm.M(46.0f);
                    M4 = cm.M(46.0f);
                    hw7 hw7Var = this.E1;
                    if (hw7Var != null && hw7Var.getVisibility() == 0) {
                        M4 += cm.M(46.0f);
                    }
                    f25 = M5;
                }
                rk8 rk8Var10 = this.F1;
                float f28 = -cm.M(10.0f);
                float f29 = -(cm.M(10.0f) + M4 + f25);
                float f30 = this.U1;
                if ((this.w2 || this.i1) && !wl8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rk8Var10.U1(f28, f29, f30, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        wl6 wl6Var;
        boolean z;
        int i3 = v18.A5;
        long j = 0;
        kub kubVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != v18.C5 || kubVar.R0 != objArr[0])) {
            if (i == v18.p3) {
                W0(false);
                return;
            } else if (i == v18.n4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == v18.I5) {
                b0(true);
                return;
            } else if (i == v18.e3) {
                zy n = ep7.s1(this.g2).O1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    nw0 nw0Var = new nw0(this, (byte) 9);
                    Context X = cm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.L1;
                    }
                    ((bub) this.u1).h(new ig6(n.b(), this.g2, null, X, nw0Var));
                    return;
                }
                return;
            } else if (i == v18.l3) {
                TL_account.RequirementToContact P2 = ep7.s1(this.g2).P2(this.f1);
                if (this.f1 >= 0 && !ztc.h(this.g2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != gl3.j(P2)) {
                    this.j1 = z;
                    this.l1 = gl3.j(P2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == v18.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == v18.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (kubVar != null && (wl6Var = kubVar.E0) != null && wl6Var.j() == longValue) {
                    W0(false);
                    rk8 rk8Var = this.F1;
                    if (rk8Var != null) {
                        rk8Var.P(true);
                        this.F1.I2(true);
                        b0(true);
                    }
                    mk8 mk8Var = this.p0;
                    if (mk8Var != null) {
                        wl6 wl6Var2 = mk8Var.T;
                        if (wl6Var2 != null) {
                            j = wl6Var2.m();
                        }
                        if (mk8Var.L != j) {
                            mk8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == v18.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        tl8 tl8Var = this.u1;
        if (tl8Var == null || !((bub) tl8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((bub) this.u1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.n1;
                ArrayList arrayList = this.Z0;
                int size = arrayList.size();
                ArrayList arrayList2 = this.a1;
                if (i4 >= arrayList2.size() + size) {
                    this.n1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                W0(false);
                if (this.g1 || this.h1) {
                    c1(true);
                }
            }
            TL_stories.PeerStories peerStories = kubVar.T0;
            if (peerStories != null) {
                this.w1.U(peerStories, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    vnb vnbVar = this.w1;
                    TL_stories.PeerStories x = vnbVar.x(j2);
                    if (x == null) {
                        x = vnbVar.y(j2);
                        z2 = true;
                    }
                    vnbVar.U(x, z2);
                }
            }
            c8 c8Var = this.W0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !hwa.b()) {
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
        vy1 vy1Var;
        Canvas canvas2;
        jo joVar;
        jo joVar2;
        d1();
        if (this.h1 && (joVar2 = this.u0) != null) {
            joVar2.setBounds(0, 0, getMeasuredWidth(), cm.M(40.0f));
        }
        if (this.h1 && (joVar = this.v0) != null) {
            joVar.setBounds(0, 0, getMeasuredWidth(), cm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        zk8 zk8Var = this.h0;
        if (z) {
            float measuredWidth = (zk8Var.getMeasuredWidth() / 2.0f) + zk8Var.getX() + linearLayout.getX();
            float measuredHeight = (zk8Var.getMeasuredHeight() / 2.0f) + zk8Var.getY() + linearLayout.getY();
            int M = cm.M(24.0f);
            float f = M / 2.0f;
            float U1 = cm.U1(this.a3, measuredWidth - f, i83.g.getInterpolation(this.Z2));
            float U12 = cm.U1(this.b3, measuredHeight - f, this.Z2);
            int X1 = cm.X1(this.Z2, this.c3, M);
            if (this.T2) {
                rm rmVar = this.S2;
                if (rmVar != null) {
                    float f2 = X1;
                    rmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.h0(U1, U12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (zk8Var.getMeasuredWidth() / 2.0f) + zk8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (zk8Var.getMeasuredHeight() / 2.0f) + zk8Var.getY() + linearLayout.getY();
            int M2 = cm.M(120.0f);
            if (!this.T2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.h0(f6, f7, f4, f4);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            } else {
                tm tmVar = this.Q2;
                if (tmVar != null) {
                    float f8 = M2 / 2.0f;
                    tmVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.Q2.b(canvas);
                    if (this.Q2.c()) {
                        this.Q2.d(this);
                        this.Q2 = null;
                        this.U2 = false;
                    }
                } else {
                    this.U2 = false;
                }
            }
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            vy1 vy1Var2 = rk8Var.q2;
            vy1 vy1Var3 = rk8Var.r2;
            if (rk8Var.getAlpha() != 0.0f && (vy1Var = rk8Var.i1) != null && vy1Var.getParent() != null && rk8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(rk8Var.i1.getX() + vy1Var2.getX() + vy1Var3.getX() + rk8Var.getX(), rk8Var.i1.getY() + vy1Var2.getY() + vy1Var3.getY() + rk8Var.getY());
                if (rk8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rk8Var.getMeasuredWidth(), rk8Var.getMeasuredHeight(), (int) (rk8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                rk8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hk9 hk9Var;
        hk9 hk9Var2;
        ca5 ca5Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        rk8 rk8Var = this.F1;
        Paint paint = this.R1;
        zk8 zk8Var = this.h0;
        vl8 vl8Var = this.b1;
        if (view == rk8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            wl8 wl8Var = this.s1;
            if (i > 0 && !wl8Var.f) {
                vl8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vl8Var.l);
            }
            RectF rectF = vl8Var.h;
            RectF rectF2 = vl8Var.i;
            RectF rectF3 = vl8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + cm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = cm.M(40.0f);
            if (!wl8Var.f) {
                if (this.w2) {
                    M2 += cm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += cm.M(46.0f);
                }
                if (zk8Var != null && zk8Var.getVisibility() == 0) {
                    M2 = (M2 - cm.M(40.0f)) + zk8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = cm.M(46.0f);
                M2 = cm.M(46.0f);
                hw7 hw7Var = this.E1;
                if (hw7Var != null && hw7Var.getVisibility() == 0) {
                    M2 += cm.M(46.0f);
                }
            }
            rectF2.set(cm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - cm.M(5.0f)) - cm.M(38.0f), (getMeasuredWidth() - cm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - cm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            if (this.F1.getMeasuredHeight() > cm.M(50.0f)) {
                f = ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - cm.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.F1.getEditField().setTranslationY(nk4.z(1.0f, this.U1, -cm.M(2.0f), f));
            float M3 = cm.M(50.0f) / 2.0f;
            cm.Y1(this.U1, rectF2, vl8Var.h, rectF3);
            hn0 hn0Var = this.P1;
            if (hn0Var != null) {
                hn0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                hn0Var.s(M3);
                hn0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                hn0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.U1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (rk8Var != null && rk8Var.X0(view)) {
            float M4 = cm.M(30.0f);
            RectF rectF4 = vl8Var.k;
            RectF rectF5 = vl8Var.k;
            rectF4.set(0.0f, view.getY() + cm.M(1.0f), getWidth(), cm.M(20.0f) + getHeight());
            this.E3.rewind();
            this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.E3);
            hn0 hn0Var2 = this.Q1;
            if (hn0Var2 != null) {
                hn0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                hn0Var2.t(M4, M4, M4, M4);
                hn0Var2.setAlpha(255);
                hn0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.J1 && this.F1 != null) {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-hk9Var.getMeasuredHeight())) - cm.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (zk8Var.getY() + (-(hk9Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - cm.M(18.0f));
                } else {
                    el8 el8Var = this.G0;
                    if (view == el8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (ca5Var = this.k3) != null && !ca5Var.r) {
                        RecordingCanvas h = ca5Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(lq2.f(0.2f, -16777216, -1));
                        h.translate(el8Var.getX(), el8Var.getY());
                        view.draw(h);
                        ca5Var.i();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            sq2 sq2Var = new sq2(getContext(), this.l3);
            this.B1 = sq2Var;
            sq2Var.setOnClickListener(new ek8(this, (byte) 5));
            addView(this.B1, zdf.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        y93 y93Var = this.f0;
        rk8 rk8Var = new rk8(this, cm.X(getContext()), this, new mw0(y93Var, (byte) 4));
        this.F1 = rk8Var;
        lz3 editField = rk8Var.getEditField();
        editField.getClass();
        dz3 dz3Var = new dz3(editField, (byte) 0);
        editField.x0 = dz3Var;
        dz3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        dz3 dz3Var2 = new dz3(editField, (byte) 1);
        editField.y0 = dz3Var2;
        dz3Var2.b = 5;
        dz3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new sk8(this));
        setDelegate(this.F1);
        rk8 rk8Var2 = this.F1;
        rk8Var2.l6 = false;
        rk8Var2.m6 = true;
        if (this.s1.f) {
            rk8Var2.I1(false, false, false);
        } else {
            rk8Var2.I1(true, true, false);
        }
        this.F1.updateColors();
        rk8 rk8Var3 = this.F1;
        rk8Var3.n6 = true;
        addView(rk8Var3, zdf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.I2(false);
        }
        this.F1.y3 = this.d2;
        u40 u40Var = this.q2;
        ((ArrayList) u40Var.g).add(this.G0);
        ((ArrayList) u40Var.g).add(this);
        if (this.E0) {
            this.F1.l1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        e22 e22Var = new e22(getContext(), y93Var, this.l3, this.j3);
        this.G1 = e22Var;
        e22Var.setOnClickListener(new bk8(this, (byte) 2));
        addView(this.G1, zdf.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        bqb bqbVar = new bqb(getContext(), this.f0);
        this.N1 = bqbVar;
        bqbVar.setOnClickListener(new ek8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.d1;
    }

    public long getCurrentPeer() {
        return this.f1;
    }

    public int getListPosition() {
        return this.p1;
    }

    public Bitmap getPlayingBitmap() {
        el8 el8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(el8Var.getWidth(), el8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public vnb getStoriesController() {
        return ep7.s1(this.g2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        boolean z;
        if (this.E1 == null && getContext() != null) {
            hw7 hw7Var = new hw7(getContext(), this.l3);
            this.E1 = hw7Var;
            hw7Var.setOnClickListener(new ek8(this, (byte) 9));
            hw7 hw7Var2 = this.E1;
            wl6 wl6Var = wl6.Q;
            boolean z2 = true;
            if (wl6Var != null && wl6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            hw7Var2.b(z, false);
            hw7 hw7Var3 = this.E1;
            wl6 wl6Var2 = wl6.Q;
            if (wl6Var2 != null && !wl6Var2.J) {
                z2 = false;
            }
            hw7Var3.a(z2, false);
            addView(this.E1, zdf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new da8(getContext(), this.g2);
            ea8 ea8Var = new ea8(getContext(), this.C1, this.l3);
            this.D1 = ea8Var;
            ea8Var.setOnClickListener(new ek8(this, (byte) 10));
            this.D1.setOnLongClickListener(new gk8(this, (byte) 1));
            addView(this.D1, zdf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, zdf.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void j0() {
        int i;
        if (this.K1 != null) {
            return;
        }
        if (this.F1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.K1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231989);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.L1 = textView;
        textView.setTextColor(-8026747);
        this.L1.setTextSize(1, 16.0f);
        TextView textView2 = this.L1;
        if (this.i1) {
            i = 2131744186;
        } else {
            i = 2131744014;
        }
        textView2.setText(on6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = cm.M(40.0f);
        textView4.setBackground(j6c.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        nkf.a(this.M1);
        this.M1.setText(on6.M0(2131744013, null));
        this.M1.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
        this.K1.addView(imageView, zdf.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, zdf.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, zdf.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, zdf.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(lq2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(on6.M0(2131744012, null));
        addView(this.F2, zdf.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        zk8 zk8Var = new zk8(this, getContext(), (byte) 0);
        this.A1 = zk8Var;
        zk8Var.setClickable(true);
        addView(this.A1, zdf.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        ea1 ea1Var = new ea1(this, getContext());
        this.j2 = ea1Var;
        ea1Var.setOnClickListener(new ek8(this, (byte) 8));
        this.A1.addView(this.j2, zdf.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        v12 v12Var = new v12((byte) 1, getContext(), false);
        this.f2 = v12Var;
        v12Var.setAvatarsTextSize(cm.M(18.0f));
        this.A1.addView(this.f2, zdf.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, zdf.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        ea1 ea1Var2 = this.j2;
        int M = cm.M(15.0f);
        int o = lq2.o(-1, 120);
        ea1Var2.setBackground(j6c.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(j6c.K(lq2.o(-1, 120), -cm.M(2.0f), -cm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = ztc.h(this.g2).p();
            y93 y93Var = this.f0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232407, on6.M0(2131744411, null), false, y93Var).setOnClickListener(new ek8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232183);
            drawable.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            nk8 nk8Var = new nk8(getContext().getDrawable(2131232395), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232407, on6.M0(2131744411, null), false, y93Var);
            c.setOnClickListener(new ek8(this, (byte) 13));
            c.setIcon(nk8Var);
        }
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131743974, null));
        int i = j6c.A6;
        y93 y93Var = this.f0;
        m7c.X(textView, i, y93Var);
        TextView textView2 = new TextView(getContext());
        nkf.a(textView2);
        textView2.setText(on6.M0(2131754215, null));
        int i2 = j6c.Bi;
        m7c.X(textView2, i2, y93Var);
        textView2.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 15.0f);
        int M = cm.M(8.0f);
        int i3 = j6c.xi;
        int u0 = j6c.u0(i3, y93Var);
        int o = lq2.o(j6c.u0(i2, y93Var), 30);
        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
        i7c M2 = m7c.M(i3);
        i7c g = m7c.g(i2, 30);
        textView2.setBackground(g0);
        m7c.j(textView2, g0, M2, g, y93Var);
        textView2.setOnClickListener(new ek8(this, (byte) 6));
        linearLayout.addView(textView, zdf.o(-1, -2));
        linearLayout.addView(textView2, zdf.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        if (u0()) {
            i = 2131751523;
        } else {
            i = 2131751446;
        }
        String M0 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        if (u0()) {
            i2 = 2131751524;
        } else {
            i2 = 2131751447;
        }
        eeVar.X = on6.M0(i2, null);
        alertDialog$Builder.j(on6.M0(2131751557, null), new bk8(this, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752564, null), new ce8((byte) 7));
        ((bub) this.u1).h(eeVar);
        eeVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.l1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((qj9) arrayList.get(i)).b(true);
                i++;
            } else {
                v18.f(this.g2).b(this, v18.V);
                v18.f(this.g2).b(this, v18.H2);
                v18.f(this.g2).b(this, v18.A5);
                v18.f(this.g2).b(this, v18.p3);
                v18.f(this.g2).b(this, v18.C5);
                v18.f(this.g2).b(this, v18.I5);
                v18.f(this.g2).b(this, v18.e3);
                v18.f(this.g2).b(this, v18.l3);
                v18.f(this.g2).b(this, v18.E);
                v18.e().b(this, v18.n4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.k1();
        }
        rm rmVar = this.S2;
        if (rmVar != null) {
            rmVar.o(this);
            this.S2 = null;
        }
        tm tmVar = this.Q2;
        if (tmVar != null) {
            tmVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((qj9) arrayList.get(i)).b(false);
                i++;
            } else {
                v18.f(this.g2).n(this, v18.V);
                v18.f(this.g2).n(this, v18.H2);
                v18.f(this.g2).n(this, v18.A5);
                v18.f(this.g2).n(this, v18.p3);
                v18.f(this.g2).n(this, v18.C5);
                v18.f(this.g2).n(this, v18.I5);
                v18.f(this.g2).n(this, v18.e3);
                v18.f(this.g2).n(this, v18.l3);
                v18.f(this.g2).n(this, v18.E);
                v18.e().n(this, v18.n4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), cm.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        wl6 wl6Var;
        TLRPC.Peer l;
        long e = ztc.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        kub kubVar = this.n0;
        if (i < 0) {
            wl6 wl6Var2 = kubVar.E0;
            if (wl6Var2 != null && z) {
                TLRPC.Peer l2 = wl6Var2.l();
                TLRPC.Chat M0 = ep7.s1(this.g2).M0(Long.valueOf(-this.f1));
                if (kubVar.E0.o() || dg2.w(14, M0)) {
                    if (l2 == null || this.f1 == gl3.n(l2) || gl3.n(l2) == ztc.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (kubVar != null && (wl6Var = kubVar.E0) != null && wl6Var.o()) {
            if (!z || (l = kubVar.E0.l()) == null || this.f1 == gl3.n(l) || gl3.n(l) == e || this.f1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        u40 u40Var = this.q2;
        if (((iy) u40Var.e) != null) {
            if (((SurfaceView) u40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    cm.z0((SurfaceView) u40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) u40Var.f;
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
        el8 el8Var = this.G0;
        canvas.scale(i / el8Var.getMeasuredWidth(), i2 / el8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(srb srbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        tl8 tl8Var = this.u1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        urb urbVar = new urb(context, i, this.f0);
        urbVar.M0(srbVar);
        jt1 jt1Var = urbVar.k1;
        if (jt1Var != null) {
            for (View view : jt1Var.getViewPages()) {
                if (view instanceof prb) {
                    ((prb) view).f(false);
                }
            }
        }
        urbVar.G0(true);
        urbVar.M1 = new kk8(this, storyItem, (byte) 0);
        ((bub) tl8Var).h(urbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = ep7.s1(i).j0;
        this.O0.b = i;
        hk9 hk9Var = this.J1;
        if (hk9Var != null) {
            hk9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        hk9 hk9Var2 = this.V2;
        if (hk9Var2 != null) {
            hk9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(tl8 tl8Var) {
        this.u1 = tl8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.J2 != z) {
            this.J2 = z;
            if (z) {
                this.I0.l1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.o1) {
            this.p2 = z;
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
        if (this.F0 != z) {
            this.F0 = z;
            this.G0.invalidate();
            if (this.o1 && this.n0.a && Build.VERSION.SDK_INT < 33) {
                zi7 zi7Var = this.z3;
                if (z) {
                    cm.r(zi7Var);
                    cm.g3(zi7Var, 250L);
                    return;
                }
                cm.r(zi7Var);
                kub kubVar = ((bub) this.u1).d;
                kubVar.o1 = true;
                kubVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            im imVar = this.I0;
            if (z) {
                imVar.w0();
                imVar.x0 = false;
            } else {
                imVar.v0(false);
                imVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        el8 el8Var = this.G0;
        float x2 = view.getX() + el8Var.getX() + x;
        float y = view.getY() + el8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        onb onbVar;
        kub kubVar = this.n0;
        if (kubVar != null && (onbVar = kubVar.R0) != null && onbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User X1;
        if (u0() && (X1 = ep7.s1(this.g2).X1(Long.valueOf(this.n0.R0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-cm.M(8.0f)) * this.H3;
        ul8 ul8Var = this.S0;
        ul8Var.setTranslationY(f2);
        ul8Var.setAlpha(1.0f - this.H3);
        float f3 = (-cm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.H3);
        float f4 = (-cm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.H3);
        float f5 = (-cm.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        zk8 zk8Var = this.A1;
        if (zk8Var != null) {
            zk8Var.setTranslationY(cm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        vrb vrbVar = this.g0;
        if (vrbVar != null) {
            vrbVar.setTranslationY((-cm.M(8.0f)) * this.H3);
            vrbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        tl8 tl8Var = this.u1;
        if (tl8Var == null) {
            f = 0.0f;
        } else {
            f = ((bub) tl8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        zk8 zk8Var2 = this.h0;
        if (zk8Var2 != null) {
            zk8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        zk8 zk8Var3 = this.t0;
        if (zk8Var3 != null) {
            zk8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        rk8 rk8Var = this.F1;
        if (rk8Var != null) {
            rk8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(vk9 vk9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        wl8 wl8Var = this.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && vk9Var == null) {
            V();
            this.w1.i0(this.f1, wl8Var.a, null);
        } else if (vk9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = rk9.a();
                qy5 b = qy5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, wl8Var.a, vk9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, wl8Var.a, vk9Var);
        }
        TL_stories.StoryItem storyItem2 = wl8Var.a;
        zk8 zk8Var = this.h0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(vk9.d(reaction));
            zk8Var.setContentDescription(on6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            zk8Var.setContentDescription(on6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            TL_stories.StoryItem storyItem3 = wl8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = wl8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = wl8Var.a;
        yk9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        wl6 wl6Var;
        boolean z;
        if (this.r3 == null) {
            kub kubVar = this.n0;
            if (kubVar != null && (wl6Var = kubVar.E0) != null) {
                TLRPC.GroupCall groupCall = wl6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ep7.s1(this.g2).L1(this.f1, true);
            this.r3 = L1;
            rk8 rk8Var = this.F1;
            if (rk8Var != null && L1 != null) {
                rk8Var.I2(true);
            }
        }
    }
}
