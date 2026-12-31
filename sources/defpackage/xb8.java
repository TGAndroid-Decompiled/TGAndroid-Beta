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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class xb8 extends cqa implements ss7 {
    public static final int I3 = 0;
    public long A0;
    public za8 A1;
    public xj5 A2;
    public final un A3;
    public long B0;
    public ln2 B1;
    public final mj8 B2;
    public final un B3;
    public boolean C0;
    public e18 C1;
    public boolean C2;
    public final un C3;
    public boolean D0;
    public f18 D1;
    public v D2;
    public float D3;
    public boolean E0;
    public kn7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public wa8 F1;
    public s47 F2;
    public boolean F3;
    public final eb8 G0;
    public wz1 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public wj5 H1;
    public xa8 H2;
    public float H3;
    public final vm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public c99 J1;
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
    public final cb8 N0;
    public cbb N1;
    public boolean N2;
    public final by3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public d7a P0;
    public final cn0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final cn0 Q1;
    public gn Q2;
    public final nd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ub8 S0;
    public int S1;
    public en S2;
    public final dbb T0;
    public ValueAnimator T1;
    public boolean T2;
    public nti U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public c99 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public sb8 X0;
    public int X1;
    public float X2;
    public qnc Y0;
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
    public final vb8 b1;
    public boolean b2;
    public int b3;
    public final c6 c0;
    public final vq9 c1;
    public int c2;
    public int c3;
    public final d79 d0;
    public ArrayList d1;
    public final int d2;
    public ka8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final j63 f0;
    public long f1;
    public nz1 f2;
    public boolean f3;
    public final ucb g0;
    public boolean g1;
    public int g2;
    public oh2 g3;
    public final za8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public x8b i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public wj5 j0;
    public boolean j1;
    public i91 j2;
    public final en0 j3;
    public wj5 k0;
    public boolean k1;
    public boolean k2;
    public final k45 k3;
    public wj5 l0;
    public long l1;
    public float l2;
    public final vm0 l3;
    public int m0;
    public final float m1;
    public l51 m2;
    public osd m3;
    public final efb n0;
    public int n1;
    public s n2;
    public vh1 n3;
    public final ib8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final ra8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final y40 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final ep r2;
    public khd r3;
    public final LinearLayout s0;
    public final wb8 s1;
    public final un s2;
    public final ka8 s3;
    public final za8 t0;
    public final sq t1;
    public final un t2;
    public int t3;
    public wo u0;
    public tb8 u1;
    public float u2;
    public final ka8 u3;
    public wo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public un w0;
    public t8b w1;
    public boolean w2;
    public final ArrayList w3;
    public un x0;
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
    public final js6 z3;

    public xb8(Context context, final efb efbVar, vb8 vb8Var, j63 j63Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        wb8 wb8Var = new wb8(this);
        this.s1 = wb8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new un(this);
        this.t2 = new un(this);
        mj8 mj8Var = new mj8();
        this.B2 = mj8Var;
        this.I2 = 1.0f;
        this.s3 = new ka8(this, (byte) 0);
        this.u3 = new ka8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new js6(this, (byte) 11);
        this.A3 = new un(this);
        this.B3 = new un(this);
        this.C3 = new un(this);
        this.E3 = new Path();
        mj8Var.E = new g88(this, (byte) 1);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.q2 = obj;
        this.r2 = new ep((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        vm vmVar = new vm(this, (byte) 4);
        this.I0 = vmVar;
        vmVar.E0 = false;
        vmVar.C1 = true;
        vmVar.y = true;
        vmVar.R(0);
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
        vmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new nd0((wue) null);
        this.n0 = efbVar;
        this.b1 = vb8Var;
        this.t1 = vb8Var.g;
        this.w1 = gg7.w1(zhf.w0).S1();
        vb8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = j63Var;
        setClipChildren(false);
        cb8 cb8Var = new cb8(this, context, this.G0, j63Var, efbVar);
        this.N0 = cb8Var;
        vm0 vm0Var = new vm0(0.8f, ave.De, j63Var);
        this.l3 = vm0Var;
        g45 g45Var = new g45();
        g45Var.a(en2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && oia.e()) {
            k45 k45Var = new k45(g45Var);
            this.k3 = k45Var;
            k45Var.m(pm.M(8.0f));
            g45Var = k45Var;
        } else {
            this.k3 = null;
        }
        xrf xrfVar = new xrf(this);
        en0 en0Var = new en0(g45Var, g45Var, g45Var);
        en0Var.h = xrfVar;
        en0Var.i = this;
        this.j3 = en0Var;
        this.P1 = en0Var.c(this, vm0Var, false);
        cn0 c = en0Var.c(this, vm0Var, false);
        this.Q1 = c;
        c.v(pm.M(32.0f));
        eb8 eb8Var = new eb8(this, context, vb8Var, efbVar);
        this.G0 = eb8Var;
        eb8Var.setClipChildren(false);
        this.O0 = new by3(this.g2, eb8Var);
        eb8Var.addView(cb8Var, g2i.c(-1.0f, -1));
        ib8 ib8Var = new ib8(this, getContext(), efbVar.H, efbVar, j63Var);
        this.o0 = ib8Var;
        ib8Var.e0.setOnClickListener(new la8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(vb8Var.m);
        int M = pm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new la8(this, (byte) 2));
        imageView.setContentDescription(rf6.M0(2131744982, null));
        u8i.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(vb8Var.n);
        imageView2.setPadding(M, M, M, M);
        za8 za8Var = new za8(this, getContext(), (byte) 1);
        this.t0 = za8Var;
        wo woVar = this.v0;
        if (woVar != null) {
            woVar.setCallback(za8Var);
        }
        za8Var.setWillNotDraw(false);
        za8Var.setOnClickListener(new la8(this, (byte) 3));
        za8 za8Var2 = new za8(this, getContext(), (byte) 2);
        this.h0 = za8Var2;
        wo woVar2 = this.u0;
        if (woVar2 != null) {
            woVar2.setCallback(za8Var2);
        }
        za8Var2.setWillNotDraw(false);
        za8Var2.setOnClickListener(new la8(this, (byte) 4));
        za8Var2.setOnLongClickListener(new u0(this, efbVar, (byte) 6));
        x8b x8bVar = new x8b(context, vb8Var);
        this.i0 = x8bVar;
        x8bVar.setPadding(M, M, M, M);
        za8Var2.addView(this.i0, g2i.e(40, 40, 3));
        za8Var.addView(imageView2, g2i.e(40, 40, 3));
        u8i.b(za8Var2, 0.3f, 5.0f);
        u8i.b(za8Var, 0.3f, 5.0f);
        vmVar.C1 = true;
        vmVar.n0(eb8Var);
        vq9 vq9Var = new vq9(10);
        this.c1 = vq9Var;
        eb8Var.setOutlineProvider(vq9Var);
        eb8Var.setClipToOutline(true);
        addView(eb8Var);
        ub8 ub8Var = new ub8(context, wb8Var);
        this.S0 = ub8Var;
        ub8Var.setOnClickListener(new View.OnClickListener(this) {
            public final xb8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                efb efbVar2 = efbVar;
                xb8 xb8Var = this.b;
                switch (b) {
                    case 0:
                        if (xb8Var.s1.h()) {
                            efbVar2.T();
                            if (!efb.G1) {
                                gg7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            c6 c6Var = xb8Var.c0;
                            if (!efb.G1) {
                                i = 2131747915;
                            } else {
                                i = 2131743262;
                            }
                            c6Var.setContentDescription(rf6.M0(i, null));
                            return;
                        }
                        xb8Var.R0(true);
                        return;
                    default:
                        long j = zhf.h(xb8Var.g2).n;
                        long j2 = xb8Var.f1;
                        if (j == j2) {
                            Bundle h = dd8.h(1, "type");
                            h.putLong("dialog_id", xb8Var.f1);
                            efbVar2.L(new jq6(h, null));
                            return;
                        } else if (j2 > 0) {
                            efbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            efbVar2.L(wu1.ra(j2));
                            return;
                        }
                }
            }
        });
        eb8Var.addView(ub8Var, g2i.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, g2i.r(40, 40, 5));
        linearLayout.addView(za8Var, g2i.r(40, 40, 5));
        linearLayout.addView(za8Var2, g2i.r(40, 40, 5));
        addView(linearLayout, g2i.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(vb8Var.q);
        imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView3.setBackground(ave.d0(-1, 1, -1));
        imageView3.setContentDescription(rf6.M0(2131754834, null));
        eb8Var.addView(imageView3, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(vb8Var.r);
        imageView4.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView4.setBackground(ave.d0(-1, 1, -1));
        imageView4.setContentDescription(rf6.M0(2131754803, null));
        eb8Var.addView(imageView4, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ln6(efbVar, (byte) 15));
        imageView3.setOnClickListener(new bj(this, j63Var, efbVar, context, vb8Var, (byte) 11));
        c6 c6Var = new c6(context, (byte) 27);
        this.c0 = c6Var;
        eb8Var.addView(c6Var, g2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        c6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        imageView6.setImageDrawable(vb8Var.t);
        c6Var.addView(imageView6);
        imageView6.setVisibility(8);
        ucb ucbVar = new ucb(context);
        this.g0 = ucbVar;
        ucbVar.setOnClickListener(new la8(this, (byte) 0));
        eb8Var.addView(ucbVar, g2i.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        c6Var.setOnClickListener(new View.OnClickListener(this) {
            public final xb8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                efb efbVar2 = efbVar;
                xb8 xb8Var = this.b;
                switch (b) {
                    case 0:
                        if (xb8Var.s1.h()) {
                            efbVar2.T();
                            if (!efb.G1) {
                                gg7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            c6 c6Var2 = xb8Var.c0;
                            if (!efb.G1) {
                                i = 2131747915;
                            } else {
                                i = 2131743262;
                            }
                            c6Var2.setContentDescription(rf6.M0(i, null));
                            return;
                        }
                        xb8Var.R0(true);
                        return;
                    default:
                        long j = zhf.h(xb8Var.g2).n;
                        long j2 = xb8Var.f1;
                        if (j == j2) {
                            Bundle h = dd8.h(1, "type");
                            h.putLong("dialog_id", xb8Var.f1);
                            efbVar2.L(new jq6(h, null));
                            return;
                        } else if (j2 > 0) {
                            efbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            efbVar2.L(wu1.ra(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new dbb(this, vb8Var);
        eb8Var.addView(ib8Var, g2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        ra8 ra8Var = new ra8(this, context, efbVar, efbVar.w, view, frameLayout, efbVar);
        this.p0 = ra8Var;
        eb8Var.addView(view, g2i.e(-1, 200, 87));
        eb8Var.addView(ra8Var, g2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        eb8Var.addView(frameLayout, g2i.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = pm.M(20.0f);
        int p = en2.p(-1, 100);
        c6Var.setBackground(ave.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = pm.M(20.0f);
        int p2 = en2.p(-1, 100);
        imageView3.setBackground(ave.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = pm.M(20.0f);
        int p3 = en2.p(-1, 100);
        imageView4.setBackground(ave.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = pm.M(20.0f);
        int p4 = en2.p(-1, 100);
        imageView.setBackground(ave.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = pm.M(20.0f);
        int p5 = en2.p(-1, 100);
        za8Var2.setBackground(ave.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = pm.M(20.0f);
        int p6 = en2.p(-1, 100);
        za8Var.setBackground(ave.h0(M7, M7, M7, M7, 0, p6, p6));
        jte jteVar = ib8Var.c0;
        View m = jteVar.m(context);
        pm.F2(m);
        addView(m);
        jteVar.D = new ds1(this, (byte) 2);
        jteVar.Q(this);
    }

    public static void K0(s8b s8bVar, ImageReceiver imageReceiver, String str) {
        if (s8bVar.s) {
            imageReceiver.W(null, null, tq5.g(s8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(tq5.g(s8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public l5 getAccountInstance() {
        return l5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        b8a b8aVar = this.n0.x;
        if (b8aVar == null) {
            f = 0.0f;
        } else {
            f = b8aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        efb efbVar;
        if (!this.s1.f || (efbVar = this.n0) == null || efbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return efbVar.E0.m();
    }

    public final boolean A0() {
        wa8 wa8Var = this.F1;
        if (wa8Var == null) {
            return false;
        }
        boolean z = wa8Var.r3;
        if (z) {
            wa8Var.o2();
        }
        pm.i3(new ka8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        qa8 qa8Var;
        sy0 sy0Var;
        int i;
        long j2;
        gg7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = zhf.h(this.g2).e();
        bnc l = this.n0.E0.l();
        if (l != null) {
            e = nth.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = nth.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        qa8 qa8Var2 = new qa8(this, (byte) 0);
        j63 j63Var = new j63();
        sy0 sy0Var2 = new sy0(1, (wue) j63Var, context, false);
        sy0Var2.D();
        sy0Var2.x0 = false;
        LinearLayout j4 = dd8.j(context, 1);
        sy0Var2.Q = j4;
        int[] iArr = gg7.w1(i2).Z3;
        CharSequence k0 = z77.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            qa8Var = qa8Var2;
            sy0Var = sy0Var2;
            i = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((tx3[]) spannable.getSpans(0, k0.length(), tx3.class)).length;
        } else {
            j = j3;
            qa8Var = qa8Var2;
            sy0Var = sy0Var2;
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
            if (i <= iArr2[i3 + 3] && k0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View k61Var = new k61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        tc6 tc6Var = new tc6(i2, context, true);
        LinearLayout j5 = dd8.j(context, 0);
        ke keVar = new ke(context, rf6.M0(2131748450, null), j63Var);
        j5.addView(keVar, g2i.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        ke keVar2 = new ke(context, rf6.M0(2131748451, null), j63Var);
        j5.addView(keVar2, g2i.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        ke keVar3 = new ke(context, rf6.M0(2131748452, null), j63Var);
        j5.addView(keVar3, g2i.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        oj5 oj5Var = new oj5(context, j63Var, r6);
        qa8 qa8Var3 = qa8Var;
        yjf[] yjfVarArr = {new nj5(jArr, k61Var, new fn2[1], obj, tc6Var, i2, keVar, keVar2, keVar3, oj5Var, new boolean[]{true}, (byte) 0)};
        tc6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = gg7.w1(i2).r4.d3.f();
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
        if (arrayList.isEmpty() || ((Integer) c50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        oj5Var.i0 = iArr5;
        oj5Var.setValue((int) jArr[0]);
        j4.addView(oj5Var, g2i.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        yjfVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, g2i.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = ave.d5;
        TextView b = nci.b(context, 20.0f, i10, true, j63Var);
        dd8.o(b, 17, null, 2131748447);
        j4.addView(b, g2i.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = nci.b(context, 14.0f, i10, false, j63Var);
        b2.setGravity(17);
        dd8.p(null, null, 2131748448, new Object[]{r}, b2);
        j4.addView(b2, g2i.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(tc6Var, g2i.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(k61Var, g2i.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        sy0Var.show();
        k61Var.setOnClickListener(new v05(qa8Var3, jArr, sy0Var, (byte) 4));
    }

    public final void C0() {
        wb8 wb8Var = this.s1;
        if (wb8Var.a == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = wb8Var.a.id;
        tLMethod.peer = gg7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tLMethod, new r80((byte) 1));
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        this.m2.X0(-1, true);
        l51 l51Var = this.m2;
        l51Var.d1 = this.f1;
        l51Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((web) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        qub U0 = gg7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new wu1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.F0(long):void");
    }

    public final void G0() {
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if ((e0dVar == null && wb8Var.b == null) || (e0dVar instanceof h0d)) {
            return;
        }
        File f = wb8Var.f();
        boolean z = wb8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va(this, z, (byte) 4));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        wb8 wb8Var;
        if (this.o1 != z) {
            this.o1 = z;
            d79 d79Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    efb efbVar = ((web) this.u1).d;
                    efbVar.o1 = true;
                    efbVar.U();
                    js6 js6Var = this.z3;
                    pm.r(js6Var);
                    pm.i3(js6Var, 100L);
                }
                F0(j);
                X0();
                d79Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                if (this.s1.a != null) {
                    qe4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + wb8Var.a.id + " " + wb8Var.d());
                }
            } else {
                Z();
                d79Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                efb efbVar2 = ((web) this.u1).d;
                efbVar2.L0 = false;
                efbVar2.U();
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
                t8b t8bVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                bm6 bm6Var = t8bVar.m;
                gsf gsfVar = (gsf) bm6Var.f(j2);
                if (gsfVar == null) {
                    gsfVar = new gsf(t8bVar.a, j2, t8bVar);
                    bm6Var.k(j2, gsfVar);
                }
                gsfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            wb8 wb8Var = this.s1;
            wb8Var.b = null;
            wb8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        qnc qncVar = this.n0.T0;
        t8b t8bVar = this.w1;
        boolean z = true;
        if (qncVar != null) {
            t8bVar.U(qncVar, true);
            return;
        }
        qnc x = t8bVar.x(j);
        if (x == null) {
            x = t8bVar.y(j);
        } else {
            z = false;
        }
        t8bVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ub8 ub8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                ub8Var.b.l(rf6.M0(2131745164, null), false);
                ub8Var.b.i(null);
                return;
            }
            s8d b2 = gg7.w1(this.g2).b2(Long.valueOf(j));
            if (b2 != null && b2.verified) {
                Drawable mutate = getContext().getDrawable(2131232833).mutate();
                mutate.setAlpha(255);
                in2 in2Var = new in2(mutate, null);
                in2Var.x = true;
                int M = pm.M(16.0f);
                int M2 = pm.M(16.0f);
                in2Var.h = M;
                in2Var.n = M2;
                ub8Var.b.i(in2Var);
            } else {
                ub8Var.b.i(null);
            }
            if (b2 != null) {
                ub8Var.b.l(wx3.m(pm.E2(uv2.n(b2)), ub8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ub8Var.b.l(null, false);
            return;
        }
        iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-j));
        yg0 yg0Var = ub8Var.b;
        yg0 yg0Var2 = ub8Var.b;
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        yg0Var.l(pm.E2(str), false);
        if (O0 != null && O0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232833).mutate();
            mutate2.setAlpha(255);
            in2 in2Var2 = new in2(mutate2, null);
            in2Var2.x = true;
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            in2Var2.h = M3;
            in2Var2.n = M4;
            yg0Var2.i(in2Var2);
            return;
        }
        yg0Var2.i(null);
    }

    public final void M0(float f, float f2, d7a d7aVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != d7aVar) {
            this.P0 = d7aVar;
            if (d7aVar != null) {
                ImageReceiver imageReceiver = d7aVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    vm vmVar = this.I0;
                    vmVar.g0 = null;
                    vmVar.d1.setShader(null);
                    vmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        wb8 wb8Var = this.s1;
        if (wb8Var.a != null) {
            efb efbVar = this.n0;
            if (efbVar.f != null) {
                String b = wb8Var.b();
                iqb iqbVar = null;
                if (z) {
                    vv0 vv0Var = new vv0(this.f0, (byte) 5);
                    if (this.h1) {
                        iqbVar = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    }
                    if (gg7.w1(this.g2).p5() && ((!this.h1 && !iif.C(this.f1)) || gd2.t0(iqbVar))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v vVar = new v(this, efbVar.f.getContext(), b, b, z2, vv0Var);
                    this.D2 = vVar;
                    vVar.c2 = true;
                    e0d e0dVar = wb8Var.a;
                    e0dVar.dialogId = this.f1;
                    vVar.z2 = e0dVar;
                    vVar.m2 = new bn3(this, (byte) 29);
                    ((web) this.u1).h(vVar);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
            }
        }
    }

    public final void O0() {
        eb8 eb8Var = this.G0;
        j63 j63Var = this.f0;
        new j41(eb8Var, j63Var).t(rf6.M0(2131743246, null), j63Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bfVar.X = rf6.M0(2131746749, null);
        ((web) this.u1).h(bfVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            wb8 wb8Var = this.s1;
            if (wb8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(wb8Var.a);
                efb efbVar = ((web) this.u1).d;
                efbVar.s1 = z;
                efbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new oa8(this, (byte) 1));
                    ofFloat.addListener(new ta8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new ua8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            wj5 wj5Var = new wj5(getContext(), 1);
            wj5Var.p(1.0f, -56.0f);
            this.k0 = wj5Var;
            wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.G0.addView(this.k0, g2i.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        wj5 wj5Var2 = this.k0;
        if (z) {
            i = 2131744021;
        } else {
            i = 2131743871;
        }
        wj5Var2.v(rf6.M0(i, null));
        this.k0.y();
    }

    public final void S0() {
        String str;
        c41 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                z76.j1(new wv0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            efb efbVar = this.n0;
            if (efbVar != null) {
                efbVar.n1 = true;
                efbVar.U();
            }
            gg7.w1(this.g2).I0().j(this.f1, new qa8(this, (byte) 1));
            return;
        }
        wa8 wa8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        pm.F3(i, wa8Var, null);
        dy0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = iif.r(gg7.w1(this.g2).b2(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean R3 = gg7.w1(this.g2).R3();
        j63 j63Var = this.f0;
        eb8 eb8Var = this.G0;
        if (R3) {
            K = new j41(eb8Var, j63Var).Q(2131624228, 36, pm.X2(rf6.a0(null, null, 2131743171, str)));
        } else {
            K = new j41(eb8Var, j63Var).K(2131624228, pm.X2(rf6.a0(null, null, 2131743171, str)), rf6.M0(2131743172, null), new ka8(this, (byte) 11));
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
        xb8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        e0d e0dVar = this.s1.a;
        efb efbVar = this.n0;
        efbVar.getClass();
        if (j != 0 && e0dVar != null) {
            efb.H1.remove(j + (j >> 16) + (e0dVar.id << 16));
        }
        this.M2 = true;
        veb vebVar = efbVar.r0;
        if (vebVar != null && (currentPeerView = vebVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            c41 J = new j41(this.G0, this.f0).J(2131624029, rf6.M0(2131748089, null), rf6.M0(2131742961, null), 5000, false, new ka8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        gg7.w1(this.g2).s0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        s8d s8dVar;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            s8dVar = b2;
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            s8dVar = O0;
        }
        pm.i3(new bu0(this, gg7.w1(this.g2), j, !z, str, s8dVar), 200L);
    }

    public final void V() {
        x8b x8bVar = this.i0;
        x8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dm(x8bVar, (byte) 1)).setDuration(150L).start();
        int M = pm.M(8.0f);
        x8b x8bVar2 = new x8b(getContext(), this.b1);
        this.i0 = x8bVar2;
        x8bVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, g2i.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!gg7.w1(this.g2).p5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            v vVar = this.D2;
            if (vVar != null) {
                vVar.dismiss();
            }
            pm.i3(new ka8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new oa8(this, (byte) 2));
        this.G3.addListener(new ta8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(t43.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (gg7.w1(this.g2).B2()) {
            rzg.b(this.g2);
            return;
        }
        int i = oia.Z;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            oia.Z = i2;
            oia.R(i2);
            bf bfVar = new bf(0, this.f0, getContext());
            bfVar.setTitle(rf6.M0(2131744303, null));
            bfVar.n(rf6.M0(2131744304, null));
            String M0 = rf6.M0(2131746276, null);
            eg egVar = new eg(runnable, (byte) 15);
            bfVar.p0 = M0;
            bfVar.q0 = egVar;
            String M02 = rf6.M0(2131752532, null);
            h58 h58Var = new h58((byte) 7);
            bfVar.r0 = M02;
            bfVar.s0 = h58Var;
            bfVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.X0():void");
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
        ub8 ub8Var = this.S0;
        nd0 nd0Var = this.R0;
        if (i4 >= 0) {
            if (j == zhf.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            s8d b2 = gg7.w1(this.g2).b2(Long.valueOf(this.f1));
            nrc R2 = gg7.w1(this.g2).R2(this.f1);
            if (!zhf.h(this.g2).p() && (R2 instanceof qrc)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = nth.j(R2);
            nd0Var.p(b2);
            ub8Var.a.getImageReceiver().S(b2, nd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = n21.a;
            } else {
                this.f3 = true;
            }
            iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = gd2.V(O0);
            this.i1 = !V;
            if (!V && gg7.w1(this.g2).P0(-this.f1) == null) {
                wi7.c0(this.g2).J0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !gd2.q(O0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = gg7.w1(this.g2).Q1(this.f1);
            nd0Var.o(O0);
            ub8Var.a.getImageReceiver().S(O0, nd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            t8b t8bVar = this.w1;
            long j2 = this.f1;
            bm6 bm6Var = t8bVar.m;
            gsf gsfVar = (gsf) bm6Var.f(j2);
            if (gsfVar == null) {
                gsfVar = new gsf(t8bVar.a, j2, t8bVar);
                bm6Var.k(j2, gsfVar);
            }
            gsfVar.b(true);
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
        eb8 eb8Var = this.G0;
        efb efbVar = this.n0;
        int i5 = 8;
        wb8 wb8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || wb8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                iqb O02 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                wa8 wa8Var = this.F1;
                if (wb8Var.f || (!u0() && this.i1 && (gd2.q(O02) || gd2.s0(O02)))) {
                    i5 = 0;
                }
                wa8Var.setVisibility(i5);
                wa8 wa8Var2 = this.F1;
                boolean z9 = wb8Var.f;
                p0(true);
                wa8Var2.b2(z9);
                wa8 wa8Var3 = this.F1;
                if (wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                wa8Var3.i2(z4, true);
                xv3 editField = this.F1.getEditField();
                long j3 = this.f1;
                e0d e0dVar = wb8Var.a;
                efbVar.getClass();
                editField.setText(efb.y(j3, e0dVar));
                this.F1.T1(this.g2, this.f1);
                this.F1.K2(O02, null);
            }
            wo woVar = this.u0;
            j63 j63Var = this.f0;
            if (woVar == null) {
                wo woVar2 = new wo(false, false, false);
                this.u0 = woVar2;
                za8 za8Var = this.h0;
                woVar2.setCallback(za8Var);
                this.u0.u(j63Var.h(ave.A6));
                this.u0.w(pm.M(14.0f));
                this.w0 = new un(za8Var);
            }
            za8 za8Var2 = this.t0;
            if (za8Var2 != null && this.v0 == null) {
                wo woVar3 = new wo(false, false, false);
                this.v0 = woVar3;
                woVar3.setCallback(za8Var2);
                this.v0.u(j63Var.h(ave.A6));
                this.v0.w(pm.M(14.0f));
                this.x0 = new un(za8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            eb8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = wb8Var.f;
            za8 za8Var3 = this.A1;
            if (z10) {
                za8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                za8Var3.setVisibility(0);
                wa8 wa8Var4 = this.F1;
                if (wa8Var4 != null) {
                    wa8Var4.setVisibility(8);
                }
            }
            wa8 wa8Var5 = this.F1;
            if (wa8Var5 != null) {
                boolean z11 = wb8Var.f;
                p0(true);
                wa8Var5.b2(z11);
                wa8 wa8Var6 = this.F1;
                if (wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wa8Var6.i2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(efbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (efbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (efbVar.S0 < ((Integer) c50.g(1, this.d1)).intValue()) {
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
                            if (((e0d) arrayList2.get(i6)).justUploaded || ((e0d) arrayList2.get(i6)).id > this.w1.f.get(this.f1)) {
                                this.n1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            eb8Var.invalidate();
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
                if ((this.j1 && !wb8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            cbb cbbVar = this.N1;
            if (cbbVar != null) {
                cbbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            wa8 wa8Var7 = this.F1;
            if (wa8Var7 != null) {
                if (!u0() && !iif.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                wa8Var7.setVisibility(i2);
                wa8 wa8Var8 = this.F1;
                boolean z12 = wb8Var.f;
                p0(true);
                wa8Var8.b2(z12);
                wa8 wa8Var9 = this.F1;
                if (wb8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wa8Var9.i2(z2, true);
                xv3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                e0d e0dVar2 = wb8Var.a;
                efbVar.getClass();
                editField2.setText(efb.y(j4, e0dVar2));
                this.F1.T1(this.g2, this.f1);
                t8d c2 = gg7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.K2(null, c2);
                } else {
                    gg7.w1(this.g2).i3(gg7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            za8 za8Var4 = this.A1;
            if (za8Var4 != null) {
                za8Var4.setVisibility(8);
            }
            eb8Var.invalidate();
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
                textView.setText(rf6.M0(2131748459, null));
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
                i = 2131744079;
            } else {
                i = 2131743907;
            }
            textView.setText(rf6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(rf6.M0(2131743906, null));
        }
    }

    public final void Z() {
        ib8 ib8Var = this.o0;
        if (ib8Var.c0.w()) {
            ib8Var.c0.e(false);
        }
    }

    public final void Z0() {
        qnc qncVar;
        int i;
        ArrayList arrayList = this.d1;
        efb efbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((s8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == efbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(efbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (efbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (efbVar.S0 < ((Integer) c50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = efbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !efbVar.Q0 && (qncVar = this.Y0) != null && qncVar.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((e0d) arrayList3.get(i4)).id > this.Y0.max_read_id) {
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
            ((web) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var != null && this.g3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(efb.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(rf6.M0(2131742983, null));
                } else if (Math.abs(efb.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(rf6.M0(2131742985, null));
                } else if (Math.abs(efb.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(rf6.M0(2131742986, null));
                } else if (Math.abs(efb.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(rf6.M0(2131742987, null));
                } else {
                    int i = (Math.abs(efb.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(efb.E1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.h3;
                    if (i < 0) {
                        c8Var2.setSubtext(rf6.M0(2131742984, null));
                    } else {
                        c8Var2.setSubtext(rf6.a0(null, null, 2131742988, dsa.a(efb.E1).concat("x")));
                    }
                }
            }
            this.g3.N(z, efb.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            ka8 ka8Var = this.s3;
            pm.r(ka8Var);
            b0d b0dVar = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            wb8 wb8Var = this.s1;
            if ((z2 && !wb8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.d2(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.d2(n2b.c1(rf6.a0(null, null, 2131743339, rf6.E(this.l1, ','))), z);
            } else {
                if (!wb8Var.f && b0dVar != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = b0dVar.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = rf6.a0(null, null, 2131744306, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        wa8 wa8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = rf6.a0(null, null, 2131744306, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            wa8Var.e = a02;
                            wa8Var.f = format;
                            wa8Var.G2(z);
                        } else {
                            wa8Var.d2(rf6.a0(null, null, 2131744307, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        pm.i3(ka8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = wb8Var.f;
                wa8 wa8Var2 = this.F1;
                if (z3) {
                    long starsPrice = wa8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    wa8 wa8Var3 = this.F1;
                    if (i6 > 0) {
                        wa8Var3.d2(n2b.h1(false, rf6.a0(null, null, 2131751927, rf6.E((int) starsPrice, ',')), this.F1.r7), z);
                        fn2 fn2Var = this.F1.r7[0];
                        if (fn2Var != null) {
                            fn2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    wa8Var3.d2(rf6.M0(2131751928, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745779;
                } else {
                    i = 2131745784;
                }
                wa8Var2.d2(rf6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        qnc x;
        l8b l8bVar;
        e0d e0dVar;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        efb efbVar = this.n0;
        if (efbVar.Q0) {
            if (!efbVar.V0) {
                arrayList.add(efbVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (l8bVar = efbVar.R0) != null) {
                if (l8bVar instanceof f8b) {
                    arrayList3.clear();
                    ArrayList E = gg7.w1(this.g2).S1().E(this.f1);
                    String str = ((f8b) efbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            s8b s8bVar = (s8b) E.get(i2);
                            bbb bbbVar = s8bVar.c;
                            if (bbbVar != null && !bbbVar.g && TextUtils.equals(bbbVar.K0, str)) {
                                arrayList3.add(s8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    z77 f = efbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (e0dVar = f.l) != null) {
                        arrayList.add(e0dVar);
                    }
                }
            } else if (efbVar.R0 != null) {
                while (i < efbVar.R0.i.size()) {
                    arrayList.add(((z77) efbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                qnc qncVar = efbVar.T0;
                if (qncVar != null && nth.n(qncVar.peer) == this.f1) {
                    x = efbVar.T0;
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
                c99 c99Var = this.V2;
                if (i > 0) {
                    pm.x1(c99Var.getReactionsWindow().c);
                    return true;
                }
                c99Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        cb8 cb8Var = this.N0;
        if (cb8Var != null) {
            wj5 wj5Var = cb8Var.c;
            if (wj5Var != null) {
                wj5Var.f(true);
                cb8Var.c = null;
            }
            cb8Var.b = null;
            cb8Var.invalidate();
            cb8Var.b(false);
        }
        ib8 ib8Var = this.o0;
        if (ib8Var.c0.w()) {
            ib8Var.c0.e(false);
            return true;
        }
        wj5 wj5Var2 = this.j0;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        wj5 wj5Var3 = this.k0;
        if (wj5Var3 != null) {
            wj5Var3.f(true);
        }
        xj5 xj5Var = this.A2;
        if (xj5Var != null) {
            xj5Var.a();
        }
        sb8 sb8Var = this.X0;
        if (sb8Var != null && sb8Var.a) {
            sb8Var.a();
            return true;
        }
        wa8 wa8Var = this.F1;
        if (wa8Var != null && wa8Var.c1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.V = rf6.M0(2131751318, null);
                bfVar.X = rf6.M0(2131751319, null);
            } else {
                bfVar.V = rf6.M0(2131751315, null);
                bfVar.X = rf6.M0(2131751316, null);
            }
            alertDialog$Builder.j(rf6.M0(2131751317, null), new ia8(this, (byte) 1));
            alertDialog$Builder.g(rf6.M0(2131751694, null), null);
            ((web) this.u1).h(bfVar);
            return true;
        }
        c99 c99Var2 = this.J1;
        if (c99Var2 != null && c99Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        wa8 wa8Var2 = this.F1;
        if (wa8Var2 != null && wa8Var2.a1()) {
            int i2 = this.c2;
            wa8 wa8Var3 = this.F1;
            if (i2 > 0) {
                pm.x1(wa8Var3.getEmojiView());
                return true;
            }
            wa8Var3.Q0();
            return true;
        } else if (getKeyboardHeight() >= pm.M(20.0f)) {
            wa8 wa8Var4 = this.F1;
            if (wa8Var4 != null) {
                long j = this.f1;
                e0d e0dVar = this.s1.a;
                Editable editText = wa8Var4.getEditText();
                this.n0.getClass();
                efb.N(j, e0dVar, editText);
            }
            pm.x1(this.F1);
            return true;
        } else if (ib8Var.getVisibility() != 0 || ib8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            ib8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        nz1 nz1Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if (e0dVar == null) {
            e0dVar = wb8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (e0dVar != null) {
                x0d x0dVar = e0dVar.views;
                efb efbVar = this.n0;
                za8 za8Var = this.h0;
                if (z5) {
                    if (x0dVar == null) {
                        x0dVar = new x0d();
                        e0dVar.views = x0dVar;
                    }
                    if (x0dVar.views_count <= 0) {
                        x0dVar.views_count = 1;
                    }
                    wo woVar = this.v0;
                    if (woVar != null && (i2 = x0dVar.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.z0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        woVar.t(num, z4, true);
                        this.z0 = true;
                    } else {
                        this.z0 = false;
                    }
                    int i3 = e0dVar.views.reactions_count;
                    if (i3 > 0) {
                        wo woVar2 = this.u0;
                        String num2 = Integer.toString(i3);
                        if (z && this.y0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        woVar2.t(num2, z3, true);
                        this.y0 = true;
                        z2 = true;
                    } else {
                        this.y0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        un unVar = this.w0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        unVar.f(true, f2);
                        un unVar2 = this.x0;
                        if (unVar2 != null) {
                            if (this.z0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            unVar2.f(true, f3);
                        }
                    }
                    iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!gd2.q(O0) && !gd2.s0(O0))) && e0dVar.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (efbVar.R0 == null) {
                            M02 = rf6.M0(2131747659, null);
                        } else {
                            M02 = rf6.M0(2131747658, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(pm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new fn2(2131231192, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) pm.p0(e0dVar.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = za8Var.getLayoutParams();
                    float M = pm.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + pm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = pm.M(40.0f) + za8Var.getLayoutParams().width;
                    za8 za8Var2 = this.t0;
                    if (za8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = za8Var2.getLayoutParams();
                        float M2 = pm.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + pm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += za8Var2.getLayoutParams().width;
                        za8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    za8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    e0d e0dVar2 = wb8Var.a;
                    cb8 cb8Var = this.N0;
                    if (e0dVar2 == null) {
                        cb8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < cb8Var.getChildCount(); i4++) {
                        if (cb8Var.getChildAt(i4) instanceof wcb) {
                            ((wcb) cb8Var.getChildAt(i4)).c(e0dVar2.views, z);
                        }
                    }
                    return;
                }
                int i5 = 3;
                if (x0dVar != null && x0dVar.views_count > 0) {
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < e0dVar.views.recent_viewers.size()) {
                            TLObject f22 = gg7.w1(this.g2).f2(e0dVar.views.recent_viewers.get(i6).longValue());
                            if (f22 != null) {
                                this.f2.b(i7, this.g2, f22);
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
                        nz1Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        nz1Var.b(i8, this.g2, null);
                        i8++;
                    }
                    nz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.H(',', "Views", e0dVar.views.views_count));
                    if (e0dVar.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        fn2 fn2Var = new fn2(2131231994, 0);
                        fn2Var.y = -53704;
                        fn2Var.n = pm.M(0.2f);
                        spannableStringBuilder2.setSpan(fn2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(e0dVar.views.reactions_count));
                    }
                    if (e0dVar.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        fn2 fn2Var2 = new fn2(2131231985, 0);
                        fn2Var2.y = -14161823;
                        fn2Var2.n = pm.M(0.2f);
                        spannableStringBuilder2.setSpan(fn2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(e0dVar.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    nz1 nz1Var2 = this.f2;
                    if (i7 == 0) {
                        nz1Var2.setVisibility(8);
                        this.e2.setTranslationX(pm.M(16.0f));
                    } else {
                        nz1Var2.setVisibility(0);
                        this.e2.setTranslationX(pm.M(10.0f) + vp1.i(i7, 1, pm.M(20.0f), pm.M(24.0f) + pm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (efbVar.R0 == null) {
                        M0 = rf6.M0(2131747659, null);
                    } else {
                        M0 = rf6.M0(2131747658, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(pm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                za8Var.getLayoutParams().width = pm.M(40.0f);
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
            l51 l51Var = new l51(this, getContext(), this.f0);
            this.m2 = l51Var;
            l51Var.g3 = new ej4(this, (byte) 22);
            l51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.C0();
            l51 l51Var2 = this.m2;
            l51Var2.a1 = true;
            l51Var2.u0();
            l51 l51Var3 = this.m2;
            l51Var3.b1 = new b12(this, (byte) 1);
            l51Var3.i0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        wa8 wa8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        za8 za8Var;
        ImageView imageView;
        ib8 ib8Var;
        za8 za8Var2;
        boolean z2;
        float f11;
        c99 c99Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((web) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        un unVar = this.s2;
        unVar.f(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = o3i.a(this.l2 / i4, 0.0f, 1.0f);
        } else if (this.Z1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        un unVar2 = this.A3;
        float f16 = unVar2.c;
        un unVar3 = this.B3;
        float f17 = unVar3.c;
        un unVar4 = this.C3;
        float f18 = unVar4.c;
        if (this.k2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        unVar2.f(false, f3);
        if (!this.M2) {
            wa8 wa8Var2 = this.F1;
            if (wa8Var2 != null && !TextUtils.isEmpty(wa8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            unVar3.f(false, f14);
        }
        wa8 wa8Var3 = this.F1;
        if (wa8Var3 != null && wa8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        unVar4.f(false, f4);
        final wa8 wa8Var4 = this.F1;
        if (wa8Var4 != null) {
            xb8 xb8Var = wa8Var4.E9;
            f5 = 1.0f;
            int backgroundTop = wa8Var4.getBackgroundTop();
            int i5 = wa8Var4.B9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (wa8Var4.L2 + i5) - backgroundTop;
                wa8Var4.setAnimatedTop(i6);
                xb8Var.z2 = true;
                ValueAnimator valueAnimator = xb8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xb8Var.I1.cancel();
                }
                View view = wa8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    wa8Var4.y2.setTranslationY(((1.0f - wa8Var4.getTopViewEnterProgress()) * wa8Var4.y2.getLayoutParams().height) + wa8Var4.L2);
                }
                xb8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                xb8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        wa8 wa8Var5 = wa8Var4;
                        switch (b) {
                            case 0:
                                wa8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xb8 xb8Var2 = wa8Var5.E9;
                                xb8Var2.z2 = true;
                                xb8Var2.invalidate();
                                wa8Var5.invalidate();
                                return;
                            default:
                                wa8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                xb8Var.I1.addListener(new eu7(wa8Var4, (byte) 9));
                xb8Var.I1.setDuration(250L);
                xb8Var.I1.setInterpolator(jb2.V);
                xb8Var.I1.start();
                wa8Var4.B9 = 0;
            }
            if (wa8Var4.f4) {
                float scrollY = (wa8Var4.D9 - wa8Var4.I0.getScrollY()) + (wa8Var4.C9 - wa8Var4.I0.getMeasuredHeight());
                ux1 ux1Var = wa8Var4.I0;
                ux1Var.setOffsetY(ux1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(wa8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        wa8 wa8Var5 = wa8Var4;
                        switch (b) {
                            case 0:
                                wa8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                xb8 xb8Var2 = wa8Var5.E9;
                                xb8Var2.z2 = true;
                                xb8Var2.invalidate();
                                wa8Var5.invalidate();
                                return;
                            default:
                                wa8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = wa8Var4.A9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                wa8Var4.A9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(jb2.V);
                ofFloat2.start();
                wa8Var4.f4 = false;
                xb8Var.d1();
            }
            wa8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        wa8 wa8Var5 = this.F1;
        if (wa8Var5 != null && wa8Var5.a1()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(en2.f(this.U1, -14933463, ave.q1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.H3) * of4.g(f19, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(en2.p(-16777216, (int) ((f5 - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        efb efbVar = this.n0;
        if (z4 || this.D3 != efbVar.h0 || unVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f15 != this.V1 || f16 != unVar2.c || z || f18 != unVar4.c || f17 != unVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (unVar.c > this.u2 ? 1 : (unVar.c == this.u2 ? 0 : -1));
            eb8 eb8Var = this.G0;
            if (i7 != 0) {
                eb8Var.invalidate();
            }
            if (f15 != 0.0f) {
                eb8Var.setLayerType(2, null);
            } else {
                eb8Var.setLayerType(0, null);
            }
            this.u2 = unVar.c;
            this.V1 = f15;
            this.U1 = f2;
            this.D3 = efbVar.h0;
            float height = this.l2 - (getHeight() - eb8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = wa8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - eb8Var.getBottom());
            wa8 wa8Var6 = this.F1;
            if (wa8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = wa8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            wa8 wa8Var7 = this.F1;
            if (wa8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = wa8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(pm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + pm.M(6.0f)));
                }
                xv3 editField = this.F1.getEditField();
                sba senderSelectView = this.F1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float V1 = pm.V1(0.88f, 1.0f, f2);
                    editField.setScaleX(V1);
                    editField.setScaleY(V1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float V12 = pm.V1(0.8f, f13, f2);
                    senderSelectView.setScaleX(V12);
                    senderSelectView.setScaleY(V12);
                    senderSelectView.setTranslationY(pm.Y1(f2, -pm.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.b2) {
                M = 0.0f;
            } else {
                M = pm.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.b2 && !this.Z1) {
                i = pm.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (pm.M(f8) * f2) + max3;
            ra8 ra8Var = this.p0;
            pv pvVar = ra8Var.c;
            ra8Var.O = M2;
            if (Math.abs(ra8Var.P - max4) > 0.1f) {
                ra8Var.P = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                pvVar.setPadding(pm.M(8.0f), Math.max(0, ((int) max4) - pvVar.getTop()) + pm.M(7.5f), pm.M(8.0f), pm.M(7.5f));
                if (!pvVar.canScrollVertically(1)) {
                    ra8Var.d.g1(0, pm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            ra8Var.setTranslationY(-ra8Var.O);
            ra8Var.invalidate();
            jd6 jd6Var = efbVar.H0;
            if (jd6Var != null) {
                jd6Var.setKeyboardOffset(max);
            }
            c99 c99Var2 = this.J1;
            wb8 wb8Var = this.s1;
            if (c99Var2 != null) {
                if (this.U1 > 0.0f && (wb8Var == null || !wb8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                c99Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                za8Var = this.t0;
                imageView = this.r0;
                ib8Var = this.o0;
                za8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != ib8Var.c0.m(getContext())) {
                    wa8 wa8Var8 = this.F1;
                    if (wa8Var8 != null && childAt == wa8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof xj5) {
                        xj5 xj5Var = (xj5) childAt;
                        View view2 = xj5Var.c;
                        if (view2 != null) {
                            xj5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != eb8Var && childAt != imageView && childAt != this.s0 && childAt != za8Var && childAt != this.A2 && childAt != this.H1 && childAt != za8Var2 && ((c99Var = this.V2) == null || c99Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f20 = this.U1;
                        f20 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.o2) * f21) - (pm.M(7.0f) * f20)) - this.l2) - (pm.M(f10) * f21)) - (pm.M(20.0f) * efbVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f12 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = efbVar.h0 * (-pm.M(20.0f));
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
                            float f22 = (1.0f - unVar3.c) * (1.0f - f18) * (1.0f - unVar2.c) * this.U1;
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
                            wa8 wa8Var9 = this.F1;
                            if (wa8Var9 == null || childAt != wa8Var9.G2) {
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
            za8Var2.setAlpha((1.0f - this.H3) * f26);
            if (za8Var != null) {
                za8Var.setAlpha((1.0f - this.H3) * f26);
            }
            for (int i9 = 0; i9 < eb8Var.getChildCount(); i9++) {
                View childAt2 = eb8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    ub8 ub8Var = this.S0;
                    c6 c6Var = this.c0;
                    if (childAt2 != ub8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != c6Var && childAt2 != this.A1 && childAt2 != ib8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == c6Var) {
                            f11 = this.I2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.H3;
                        if (childAt2 == ib8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = pm.M(40.0f);
                if (!wb8Var.f) {
                    if (this.w2) {
                        M4 += pm.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += pm.M(46.0f);
                    }
                    if (za8Var2.getVisibility() == 0) {
                        M4 = (M4 - pm.M(40.0f)) + za8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = pm.M(46.0f);
                    M4 = pm.M(46.0f);
                    kn7 kn7Var = this.E1;
                    if (kn7Var != null && kn7Var.getVisibility() == 0) {
                        M4 += pm.M(46.0f);
                    }
                    f25 = M5;
                }
                wa8 wa8Var10 = this.F1;
                float f28 = -pm.M(10.0f);
                float f29 = -(pm.M(10.0f) + M4 + f25);
                float f30 = this.U1;
                if ((this.w2 || this.i1) && !wb8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wa8Var10.Z1(f28, f29, f30, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        id6 id6Var;
        boolean z;
        int i3 = ws7.E5;
        long j = 0;
        efb efbVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != ws7.G5 || efbVar.R0 != objArr[0])) {
            if (i == ws7.s3) {
                W0(false);
                return;
            } else if (i == ws7.r4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == ws7.M5) {
                b0(true);
                return;
            } else if (i == ws7.e3) {
                ez n = gg7.w1(this.g2).S1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    wv0 wv0Var = new wv0(this, (byte) 9);
                    Context X = pm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    ((web) this.u1).h(new z76(n.b(), this.g2, null, X, wv0Var));
                    return;
                }
                return;
            } else if (i == ws7.o3) {
                nrc R2 = gg7.w1(this.g2).R2(this.f1);
                if (this.f1 >= 0 && !zhf.h(this.g2).p() && (R2 instanceof qrc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != nth.j(R2)) {
                    this.j1 = z;
                    this.l1 = nth.j(R2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == ws7.V) {
                Object obj = objArr[0];
                if ((obj instanceof lqb) && this.f1 == (-((lqb) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == ws7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (efbVar != null && (id6Var = efbVar.E0) != null && id6Var.j() == longValue) {
                    W0(false);
                    wa8 wa8Var = this.F1;
                    if (wa8Var != null) {
                        wa8Var.R(true);
                        this.F1.Q2(true);
                        b0(true);
                    }
                    ra8 ra8Var = this.p0;
                    if (ra8Var != null) {
                        id6 id6Var2 = ra8Var.T;
                        if (id6Var2 != null) {
                            j = id6Var2.m();
                        }
                        if (ra8Var.L != j) {
                            ra8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ws7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        tb8 tb8Var = this.u1;
        if (tb8Var == null || !((web) tb8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((web) this.u1).j();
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
            qnc qncVar = efbVar.T0;
            if (qncVar != null) {
                this.w1.U(qncVar, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    t8b t8bVar = this.w1;
                    qnc x = t8bVar.x(j2);
                    if (x == null) {
                        x = t8bVar.y(j2);
                        z2 = true;
                    }
                    t8bVar.U(x, z2);
                }
            }
            c8 c8Var = this.W0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !oia.b()) {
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
        rw1 rw1Var;
        Canvas canvas2;
        wo woVar;
        wo woVar2;
        d1();
        if (this.h1 && (woVar2 = this.u0) != null) {
            woVar2.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        if (this.h1 && (woVar = this.v0) != null) {
            woVar.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        za8 za8Var = this.h0;
        if (z) {
            float measuredWidth = (za8Var.getMeasuredWidth() / 2.0f) + za8Var.getX() + linearLayout.getX();
            float measuredHeight = (za8Var.getMeasuredHeight() / 2.0f) + za8Var.getY() + linearLayout.getY();
            int M = pm.M(24.0f);
            float f = M / 2.0f;
            float V1 = pm.V1(this.a3, measuredWidth - f, t43.g.getInterpolation(this.Z2));
            float V12 = pm.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = pm.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                en enVar = this.S2;
                if (enVar != null) {
                    float f2 = Y1;
                    enVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (za8Var.getMeasuredWidth() / 2.0f) + za8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (za8Var.getMeasuredHeight() / 2.0f) + za8Var.getY() + linearLayout.getY();
            int M2 = pm.M(120.0f);
            if (!this.T2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.g0(f6, f7, f4, f4);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            } else {
                gn gnVar = this.Q2;
                if (gnVar != null) {
                    float f8 = M2 / 2.0f;
                    gnVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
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
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            rw1 rw1Var2 = wa8Var.q2;
            rw1 rw1Var3 = wa8Var.r2;
            if (wa8Var.getAlpha() != 0.0f && (rw1Var = wa8Var.i1) != null && rw1Var.getParent() != null && wa8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(wa8Var.i1.getX() + rw1Var2.getX() + rw1Var3.getX() + wa8Var.getX(), wa8Var.i1.getY() + rw1Var2.getY() + rw1Var3.getY() + wa8Var.getY());
                if (wa8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, wa8Var.getMeasuredWidth(), wa8Var.getMeasuredHeight(), (int) (wa8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                wa8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c99 c99Var;
        c99 c99Var2;
        k45 k45Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        wa8 wa8Var = this.F1;
        Paint paint = this.R1;
        za8 za8Var = this.h0;
        vb8 vb8Var = this.b1;
        if (view == wa8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            wb8 wb8Var = this.s1;
            if (i > 0 && !wb8Var.f) {
                vb8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vb8Var.l);
            }
            RectF rectF = vb8Var.h;
            RectF rectF2 = vb8Var.i;
            RectF rectF3 = vb8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + pm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = pm.M(40.0f);
            if (!wb8Var.f) {
                if (this.w2) {
                    M2 += pm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += pm.M(46.0f);
                }
                if (za8Var != null && za8Var.getVisibility() == 0) {
                    M2 = (M2 - pm.M(40.0f)) + za8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = pm.M(46.0f);
                M2 = pm.M(46.0f);
                kn7 kn7Var = this.E1;
                if (kn7Var != null && kn7Var.getVisibility() == 0) {
                    M2 += pm.M(46.0f);
                }
            }
            rectF2.set(pm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f)) - pm.M(38.0f), (getMeasuredWidth() - pm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            if (this.F1.getMeasuredHeight() > pm.M(50.0f)) {
                f = ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - pm.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.F1.getEditField().setTranslationY(of4.A(1.0f, this.U1, -pm.M(2.0f), f));
            float M3 = pm.M(50.0f) / 2.0f;
            pm.Z1(this.U1, rectF2, vb8Var.h, rectF3);
            cn0 cn0Var = this.P1;
            if (cn0Var != null) {
                cn0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                cn0Var.s(M3);
                cn0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                cn0Var.draw(canvas);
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
        } else if (wa8Var != null && wa8Var.b1(view)) {
            float M4 = pm.M(30.0f);
            RectF rectF4 = vb8Var.k;
            RectF rectF5 = vb8Var.k;
            rectF4.set(0.0f, view.getY() + pm.M(1.0f), getWidth(), pm.M(20.0f) + getHeight());
            this.E3.rewind();
            this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.E3);
            cn0 cn0Var2 = this.Q1;
            if (cn0Var2 != null) {
                cn0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                cn0Var2.t(M4, M4, M4, M4);
                cn0Var2.setAlpha(255);
                cn0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.J1 && this.F1 != null) {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-c99Var.getMeasuredHeight())) - pm.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (za8Var.getY() + (-(c99Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - pm.M(18.0f));
                } else {
                    eb8 eb8Var = this.G0;
                    if (view == eb8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k45Var = this.k3) != null && !k45Var.r) {
                        RecordingCanvas j2 = k45Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(en2.f(0.2f, -16777216, -1));
                        j2.translate(eb8Var.getX(), eb8Var.getY());
                        view.draw(j2);
                        k45Var.k();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            ln2 ln2Var = new ln2(getContext(), this.l3);
            this.B1 = ln2Var;
            ln2Var.setOnClickListener(new la8(this, (byte) 5));
            addView(this.B1, g2i.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        j63 j63Var = this.f0;
        wa8 wa8Var = new wa8(this, pm.X(getContext()), this, new vv0(j63Var, (byte) 4));
        this.F1 = wa8Var;
        xv3 editField = wa8Var.getEditField();
        editField.getClass();
        ov3 ov3Var = new ov3(editField, (byte) 0);
        editField.x0 = ov3Var;
        ov3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        ov3 ov3Var2 = new ov3(editField, (byte) 1);
        editField.y0 = ov3Var2;
        ov3Var2.b = 5;
        ov3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new fx6(this, (byte) 9));
        setDelegate(this.F1);
        wa8 wa8Var2 = this.F1;
        wa8Var2.l6 = false;
        wa8Var2.m6 = true;
        if (this.s1.f) {
            wa8Var2.N1(false, false, false);
        } else {
            wa8Var2.N1(true, true, false);
        }
        this.F1.updateColors();
        wa8 wa8Var3 = this.F1;
        wa8Var3.n6 = true;
        addView(wa8Var3, g2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.Q2(false);
        }
        this.F1.y3 = this.d2;
        y40 y40Var = this.q2;
        ((ArrayList) y40Var.g).add(this.G0);
        ((ArrayList) y40Var.g).add(this);
        if (this.E0) {
            this.F1.q1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        wz1 wz1Var = new wz1(getContext(), j63Var, this.l3, this.j3);
        this.G1 = wz1Var;
        wz1Var.setOnClickListener(new ia8(this, (byte) 2));
        addView(this.G1, g2i.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        cbb cbbVar = new cbb(getContext(), this.f0);
        this.N1 = cbbVar;
        cbbVar.setOnClickListener(new la8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        eb8 eb8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(eb8Var.getWidth(), eb8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public t8b getStoriesController() {
        return gg7.w1(this.g2).S1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<e0d> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        boolean z;
        if (this.E1 == null && getContext() != null) {
            kn7 kn7Var = new kn7(getContext(), this.l3);
            this.E1 = kn7Var;
            kn7Var.setOnClickListener(new la8(this, (byte) 9));
            kn7 kn7Var2 = this.E1;
            id6 id6Var = id6.Q;
            boolean z2 = true;
            if (id6Var != null && id6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            kn7Var2.b(z, false);
            kn7 kn7Var3 = this.E1;
            id6 id6Var2 = id6.Q;
            if (id6Var2 != null && !id6Var2.J) {
                z2 = false;
            }
            kn7Var3.a(z2, false);
            addView(this.E1, g2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new e18(getContext(), this.g2);
            f18 f18Var = new f18(getContext(), this.C1, this.l3);
            this.D1 = f18Var;
            f18Var.setOnClickListener(new la8(this, (byte) 10));
            this.D1.setOnLongClickListener(new na8(this, (byte) 1));
            addView(this.D1, g2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, g2i.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        imageView.setImageResource(2131231990);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.L1 = textView;
        textView.setTextColor(-8026747);
        this.L1.setTextSize(1, 16.0f);
        TextView textView2 = this.L1;
        if (this.i1) {
            i = 2131744079;
        } else {
            i = 2131743907;
        }
        textView2.setText(rf6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = pm.M(40.0f);
        textView4.setBackground(ave.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        u8i.a(this.M1);
        this.M1.setText(rf6.M0(2131743906, null));
        this.M1.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        this.K1.addView(imageView, g2i.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, g2i.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, g2i.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, g2i.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        s47 s47Var = new s47(getContext(), (byte) 3);
        this.F2 = s47Var;
        s47Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(en2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(rf6.M0(2131743905, null));
        addView(this.F2, g2i.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        za8 za8Var = new za8(this, getContext(), (byte) 0);
        this.A1 = za8Var;
        za8Var.setClickable(true);
        addView(this.A1, g2i.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        i91 i91Var = new i91(this, getContext());
        this.j2 = i91Var;
        i91Var.setOnClickListener(new la8(this, (byte) 8));
        this.A1.addView(this.j2, g2i.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        nz1 nz1Var = new nz1((byte) 1, getContext(), false);
        this.f2 = nz1Var;
        nz1Var.setAvatarsTextSize(pm.M(18.0f));
        this.A1.addView(this.f2, g2i.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, g2i.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        i91 i91Var2 = this.j2;
        int M = pm.M(15.0f);
        int p = en2.p(-1, 120);
        i91Var2.setBackground(ave.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(ave.L(en2.p(-1, 120), -pm.M(2.0f), -pm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = zhf.h(this.g2).p();
            j63 j63Var = this.f0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, rf6.M0(2131744305, null), false, j63Var).setOnClickListener(new la8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232184);
            drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            sa8 sa8Var = new sa8(getContext().getDrawable(2131232396), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, rf6.M0(2131744305, null), false, j63Var);
            c.setOnClickListener(new la8(this, (byte) 13));
            c.setIcon(sa8Var);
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
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131743867, null));
        int i = ave.A6;
        j63 j63Var = this.f0;
        bwe.X(textView, i, j63Var);
        TextView textView2 = new TextView(getContext());
        u8i.a(textView2);
        textView2.setText(rf6.M0(2131754183, null));
        int i2 = ave.Bi;
        bwe.X(textView2, i2, j63Var);
        textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 15.0f);
        int M = pm.M(8.0f);
        int i3 = ave.xi;
        int u0 = ave.u0(i3, j63Var);
        int p = en2.p(ave.u0(i2, j63Var), 30);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i3);
        xve g = bwe.g(i2, 30);
        textView2.setBackground(h0);
        bwe.j(textView2, h0, M2, g, j63Var);
        textView2.setOnClickListener(new la8(this, (byte) 6));
        linearLayout.addView(textView, g2i.o(-1, -2));
        linearLayout.addView(textView2, g2i.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        if (u0()) {
            i = 2131751487;
        } else {
            i = 2131751410;
        }
        String M0 = rf6.M0(i, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (u0()) {
            i2 = 2131751488;
        } else {
            i2 = 2131751411;
        }
        bfVar.X = rf6.M0(i2, null);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new ia8(this, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new h58((byte) 6));
        ((web) this.u1).h(bfVar);
        bfVar.i();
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
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.q1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((l89) arrayList.get(i)).b(true);
                i++;
            } else {
                ws7.f(this.g2).b(this, ws7.V);
                ws7.f(this.g2).b(this, ws7.H2);
                ws7.f(this.g2).b(this, ws7.E5);
                ws7.f(this.g2).b(this, ws7.s3);
                ws7.f(this.g2).b(this, ws7.G5);
                ws7.f(this.g2).b(this, ws7.M5);
                ws7.f(this.g2).b(this, ws7.e3);
                ws7.f(this.g2).b(this, ws7.o3);
                ws7.f(this.g2).b(this, ws7.E);
                ws7.e().b(this, ws7.r4);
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
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.p1();
        }
        en enVar = this.S2;
        if (enVar != null) {
            enVar.o(this);
            this.S2 = null;
        }
        gn gnVar = this.Q2;
        if (gnVar != null) {
            gnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((l89) arrayList.get(i)).b(false);
                i++;
            } else {
                ws7.f(this.g2).n(this, ws7.V);
                ws7.f(this.g2).n(this, ws7.H2);
                ws7.f(this.g2).n(this, ws7.E5);
                ws7.f(this.g2).n(this, ws7.s3);
                ws7.f(this.g2).n(this, ws7.G5);
                ws7.f(this.g2).n(this, ws7.M5);
                ws7.f(this.g2).n(this, ws7.e3);
                ws7.f(this.g2).n(this, ws7.o3);
                ws7.f(this.g2).n(this, ws7.E);
                ws7.e().n(this, ws7.r4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), pm.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        id6 id6Var;
        bnc l;
        long e = zhf.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        efb efbVar = this.n0;
        if (i < 0) {
            id6 id6Var2 = efbVar.E0;
            if (id6Var2 != null && z) {
                bnc l2 = id6Var2.l();
                iqb O0 = gg7.w1(this.g2).O0(Long.valueOf(-this.f1));
                if (efbVar.E0.o() || gd2.w(14, O0)) {
                    if (l2 == null || this.f1 == nth.n(l2) || nth.n(l2) == zhf.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (efbVar != null && (id6Var = efbVar.E0) != null && id6Var.o()) {
            if (!z || (l = efbVar.E0.l()) == null || this.f1 == nth.n(l) || nth.n(l) == e || this.f1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        y40 y40Var = this.q2;
        if (((ny) y40Var.e) != null) {
            if (((SurfaceView) y40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    pm.A0((SurfaceView) y40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) y40Var.f;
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
        eb8 eb8Var = this.G0;
        canvas.scale(i / eb8Var.getMeasuredWidth(), i2 / eb8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(rcb rcbVar, e0d e0dVar) {
        int i;
        View[] viewPages;
        tb8 tb8Var = this.u1;
        Context context = getContext();
        if (e0dVar.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = e0dVar.expire_date - e0dVar.date;
        }
        tcb tcbVar = new tcb(context, i, this.f0);
        tcbVar.N0(rcbVar);
        tr1 tr1Var = tcbVar.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ((ncb) view).f(false);
                }
            }
        }
        tcbVar.H0(true);
        tcbVar.M1 = new ga8(this, e0dVar, (byte) 2);
        ((web) tb8Var).h(tcbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = gg7.w1(i).j0;
        this.O0.b = i;
        c99 c99Var = this.J1;
        if (c99Var != null) {
            c99Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        c99 c99Var2 = this.V2;
        if (c99Var2 != null) {
            c99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(tb8 tb8Var) {
        this.u1 = tb8Var;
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
                js6 js6Var = this.z3;
                if (z) {
                    pm.r(js6Var);
                    pm.i3(js6Var, 250L);
                    return;
                }
                pm.r(js6Var);
                efb efbVar = ((web) this.u1).d;
                efbVar.o1 = true;
                efbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            vm vmVar = this.I0;
            if (z) {
                vmVar.v0();
                vmVar.x0 = false;
            } else {
                vmVar.u0(false);
                vmVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        eb8 eb8Var = this.G0;
        float x2 = view.getX() + eb8Var.getX() + x;
        float y = view.getY() + eb8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        l8b l8bVar;
        efb efbVar = this.n0;
        if (efbVar != null && (l8bVar = efbVar.R0) != null && l8bVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        s8d b2;
        if (u0() && (b2 = gg7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-pm.M(8.0f)) * this.H3;
        ub8 ub8Var = this.S0;
        ub8Var.setTranslationY(f2);
        ub8Var.setAlpha(1.0f - this.H3);
        float f3 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.H3);
        float f4 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.H3);
        float f5 = (-pm.M(8.0f)) * this.H3;
        c6 c6Var = this.c0;
        c6Var.setTranslationY(f5);
        c6Var.setAlpha((1.0f - this.H3) * this.I2);
        za8 za8Var = this.A1;
        if (za8Var != null) {
            za8Var.setTranslationY(pm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        ucb ucbVar = this.g0;
        if (ucbVar != null) {
            ucbVar.setTranslationY((-pm.M(8.0f)) * this.H3);
            ucbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        tb8 tb8Var = this.u1;
        if (tb8Var == null) {
            f = 0.0f;
        } else {
            f = ((web) tb8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        za8 za8Var2 = this.h0;
        if (za8Var2 != null) {
            za8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        za8 za8Var3 = this.t0;
        if (za8Var3 != null) {
            za8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        wa8 wa8Var = this.F1;
        if (wa8Var != null) {
            wa8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(p99 p99Var) {
        boolean z;
        boolean z2;
        int i;
        qqc qqcVar;
        wb8 wb8Var = this.s1;
        e0d e0dVar = wb8Var.a;
        if (e0dVar == null) {
            return;
        }
        qqc qqcVar2 = e0dVar.sent_reaction;
        if (qqcVar2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (qqcVar2 != null && p99Var == null) {
            V();
            this.w1.i0(this.f1, wb8Var.a, null);
        } else if (p99Var == null) {
            blb blbVar = (blb) cw6.e0(this.g2).r.get("❤");
            if (blbVar != null) {
                this.T2 = false;
                TLRPC.Document document = blbVar.around_animation;
                String a = l99.a();
                tq5 c = tq5.c(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(c, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, wb8Var.a, p99.b(blbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, wb8Var.a, p99Var);
        }
        e0d e0dVar2 = wb8Var.a;
        za8 za8Var = this.h0;
        if (e0dVar2 != null && (qqcVar = e0dVar2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(p99.e(qqcVar));
            za8Var.setContentDescription(rf6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            za8Var.setContentDescription(rf6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            e0d e0dVar3 = wb8Var.a;
            if (e0dVar3.views == null) {
                e0dVar3.views = new x0d();
            }
            x0d x0dVar = wb8Var.a.views;
            int i2 = x0dVar.reactions_count;
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int i3 = i2 + i;
            x0dVar.reactions_count = i3;
            if (i3 < 0) {
                x0dVar.reactions_count = 0;
            }
        }
        e0d e0dVar4 = wb8Var.a;
        s99.b(qqcVar2, e0dVar4.sent_reaction, e0dVar4.views);
        c1(true);
    }

    public final void z0() {
        id6 id6Var;
        boolean z;
        if (this.r3 == null) {
            efb efbVar = this.n0;
            if (efbVar != null && (id6Var = efbVar.E0) != null) {
                tyb tybVar = id6Var.s;
                if (tybVar == null) {
                    z = false;
                } else {
                    z = !tybVar.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            khd P1 = gg7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            wa8 wa8Var = this.F1;
            if (wa8Var != null && P1 != null) {
                wa8Var.Q2(true);
            }
        }
    }
}
