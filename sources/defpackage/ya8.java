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
public abstract class ya8 extends wra implements kr7 {
    public static final int U3 = 0;
    public final ha8 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final l98 B0;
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
    public final xa8 E1;
    public final lm E2;
    public final e98 E3;
    public final y98 F0;
    public final dp F1;
    public final lm F2;
    public int F3;
    public gn G0;
    public ta8 G1;
    public float G2;
    public final e98 G3;
    public gn H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public lm I0;
    public ebb I1;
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
    public final f87 L3;
    public long M0;
    public y98 M1;
    public lj5 M2;
    public final lm M3;
    public long N0;
    public fo2 N1;
    public final si8 N2;
    public final lm N3;
    public boolean O0;
    public jz7 O1;
    public boolean O2;
    public final lm O3;
    public boolean P0;
    public kz7 P1;
    public w98 P2;
    public float P3;
    public boolean Q0;
    public fn7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public q98 R1;
    public wb R2;
    public boolean R3;
    public final da8 S0;
    public j02 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public kj5 T1;
    public s98 T2;
    public float T3;
    public final ml U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public a99 V1;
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
    public final ba8 Z0;
    public edb Z1;
    public boolean Z2;
    public final dx3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public c8a b1;
    public final ul0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final ul0 c2;
    public xl c3;
    public final bc0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final va8 e1;
    public int e2;
    public vl e3;
    public final fdb f1;
    public ValueAnimator f2;
    public boolean f3;
    public qqf g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public a99 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public sa8 j1;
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
    public final wa8 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final xr9 o1;
    public int o2;
    public int o3;
    public final w69 p0;
    public ArrayList p1;
    public final int p2;
    public e98 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final d73 r0;
    public long r1;
    public a02 r2;
    public boolean r3;
    public final afb s0;
    public boolean s1;
    public int s2;
    public u07 s3;
    public final y98 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public ibb u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public kj5 v0;
    public boolean v1;
    public m81 v2;
    public final wl0 v3;
    public kj5 w0;
    public boolean w1;
    public boolean w2;
    public final g25 w3;
    public kj5 x0;
    public long x1;
    public float x2;
    public final nl0 x3;
    public int y0;
    public final float y1;
    public r41 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final ohb z0;
    public int z1;
    public r z2;
    public kh1 z3;

    public ya8(Context context, final ohb ohbVar, wa8 wa8Var, d73 d73Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        xa8 xa8Var = new xa8(this);
        this.E1 = xa8Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new lm(this);
        this.F2 = new lm(this);
        si8 si8Var = new si8();
        this.N2 = si8Var;
        this.U2 = 1.0f;
        this.E3 = new e98(this, (byte) 0);
        this.G3 = new e98(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new f87(this, (byte) 8);
        this.M3 = new lm(this);
        this.N3 = new lm(this);
        this.O3 = new lm(this);
        this.Q3 = new Path();
        si8Var.E = new sq3(this);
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
        this.d1 = new bc0((atb) null);
        this.z0 = ohbVar;
        this.n1 = wa8Var;
        this.F1 = wa8Var.g;
        this.I1 = fg7.s1(dgc.t0).O1();
        wa8Var.l.setColor(-16777216);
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
        ba8 ba8Var = new ba8(this, context, this.S0, d73Var, ohbVar);
        this.Z0 = ba8Var;
        nl0 nl0Var = new nl0(d73Var, etb.Je, 0.8f);
        this.x3 = nl0Var;
        d25 d25Var = new d25();
        d25Var.a(yn2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && wja.e()) {
            g25 g25Var = new g25(d25Var);
            this.w3 = g25Var;
            g25Var.l(gl.M(8.0f));
            d25Var = g25Var;
        } else {
            this.w3 = null;
        }
        eoc eocVar = new eoc(this);
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        wl0Var.h = eocVar;
        wl0Var.i = this;
        this.v3 = wl0Var;
        this.b2 = wl0Var.c(this, nl0Var, false);
        ul0 c = wl0Var.c(this, nl0Var, false);
        this.c2 = c;
        c.v(gl.M(32.0f));
        da8 da8Var = new da8(this, context, wa8Var, ohbVar);
        this.S0 = da8Var;
        da8Var.setClipChildren(false);
        this.a1 = new dx3(this.s2, da8Var);
        da8Var.addView(ba8Var, vxe.c(-1.0f, -1));
        ha8 ha8Var = new ha8(this, getContext(), ohbVar.E, ohbVar, d73Var);
        this.A0 = ha8Var;
        ha8Var.b0.setOnClickListener(new f98(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(wa8Var.m);
        int M = gl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new f98(this, (byte) 2));
        imageView.setContentDescription(ue6.M0(2131745177, null));
        g4f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(wa8Var.n);
        imageView2.setPadding(M, M, M, M);
        y98 y98Var = new y98(this, getContext(), (byte) 1);
        this.F0 = y98Var;
        gn gnVar = this.H0;
        if (gnVar != null) {
            gnVar.setCallback(y98Var);
        }
        y98Var.setWillNotDraw(false);
        y98Var.setOnClickListener(new f98(this, (byte) 3));
        y98 y98Var2 = new y98(this, getContext(), (byte) 2);
        this.t0 = y98Var2;
        gn gnVar2 = this.G0;
        if (gnVar2 != null) {
            gnVar2.setCallback(y98Var2);
        }
        y98Var2.setWillNotDraw(false);
        y98Var2.setOnClickListener(new f98(this, (byte) 4));
        y98Var2.setOnLongClickListener(new v0(this, ohbVar, (byte) 4));
        ibb ibbVar = new ibb(context, wa8Var);
        this.u0 = ibbVar;
        ibbVar.setPadding(M, M, M, M);
        y98Var2.addView(this.u0, vxe.e(40, 40, 3));
        y98Var.addView(imageView2, vxe.e(40, 40, 3));
        g4f.b(y98Var2, 0.3f, 5.0f);
        g4f.b(y98Var, 0.3f, 5.0f);
        mlVar.A1 = true;
        mlVar.p0(da8Var);
        xr9 xr9Var = new xr9(10);
        this.o1 = xr9Var;
        da8Var.setOutlineProvider(xr9Var);
        da8Var.setClipToOutline(true);
        addView(da8Var);
        va8 va8Var = new va8(context, xa8Var);
        this.e1 = va8Var;
        va8Var.setOnClickListener(new View.OnClickListener(this) {
            public final ya8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ohb ohbVar2 = ohbVar;
                ya8 ya8Var = this.b;
                switch (b) {
                    case 0:
                        if (ya8Var.E1.h()) {
                            ohbVar2.T();
                            if (!ohb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = ya8Var.o0;
                            if (!ohb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743494;
                            }
                            b6Var.setContentDescription(ue6.M0(i, null));
                            return;
                        }
                        ya8Var.X0(true);
                        return;
                    default:
                        long j = dgc.h(ya8Var.s2).n;
                        long j2 = ya8Var.r1;
                        if (j == j2) {
                            Bundle j3 = rw6.j(1, "type");
                            j3.putLong("dialog_id", ya8Var.r1);
                            ohbVar2.L(new jp6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ohbVar2.L(ProfileActivity.Q2(j2));
                            return;
                        } else {
                            ohbVar2.L(ov1.ga(j2));
                            return;
                        }
                }
            }
        });
        da8Var.addView(va8Var, vxe.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, vxe.r(40, 40, 5));
        linearLayout.addView(y98Var, vxe.r(40, 40, 5));
        linearLayout.addView(y98Var2, vxe.r(40, 40, 5));
        addView(linearLayout, vxe.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(wa8Var.q);
        imageView3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView3.setBackground(etb.f0(-1, 1, -1));
        imageView3.setContentDescription(ue6.M0(2131754834, null));
        da8Var.addView(imageView3, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(wa8Var.r);
        imageView4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView4.setBackground(etb.f0(-1, 1, -1));
        imageView4.setContentDescription(ue6.M0(2131754803, null));
        da8Var.addView(imageView4, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new yu7(ohbVar, (byte) 8));
        imageView3.setOnClickListener(new mh(this, d73Var, ohbVar, context, wa8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        da8Var.addView(b6Var, vxe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.p0 = imageView5;
        imageView5.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.q0 = imageView6;
        imageView6.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        imageView6.setImageDrawable(wa8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        afb afbVar = new afb(context);
        this.s0 = afbVar;
        afbVar.setOnClickListener(new f98(this, (byte) 0));
        da8Var.addView(afbVar, vxe.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final ya8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ohb ohbVar2 = ohbVar;
                ya8 ya8Var = this.b;
                switch (b) {
                    case 0:
                        if (ya8Var.E1.h()) {
                            ohbVar2.T();
                            if (!ohb.D1) {
                                fg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = ya8Var.o0;
                            if (!ohb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743494;
                            }
                            b6Var2.setContentDescription(ue6.M0(i, null));
                            return;
                        }
                        ya8Var.X0(true);
                        return;
                    default:
                        long j = dgc.h(ya8Var.s2).n;
                        long j2 = ya8Var.r1;
                        if (j == j2) {
                            Bundle j3 = rw6.j(1, "type");
                            j3.putLong("dialog_id", ya8Var.r1);
                            ohbVar2.L(new jp6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ohbVar2.L(ProfileActivity.Q2(j2));
                            return;
                        } else {
                            ohbVar2.L(ov1.ga(j2));
                            return;
                        }
                }
            }
        });
        this.f1 = new fdb(this, wa8Var);
        da8Var.addView(ha8Var, vxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        l98 l98Var = new l98(this, context, ohbVar, ohbVar.w, view, frameLayout, ohbVar);
        this.B0 = l98Var;
        da8Var.addView(view, vxe.e(-1, 200, 87));
        da8Var.addView(l98Var, vxe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        da8Var.addView(frameLayout, vxe.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = gl.M(20.0f);
        int o = yn2.o(-1, 100);
        b6Var.setBackground(etb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(-1, 100);
        imageView3.setBackground(etb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = gl.M(20.0f);
        int o3 = yn2.o(-1, 100);
        imageView4.setBackground(etb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = gl.M(20.0f);
        int o4 = yn2.o(-1, 100);
        imageView.setBackground(etb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = gl.M(20.0f);
        int o5 = yn2.o(-1, 100);
        y98Var2.setBackground(etb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = gl.M(20.0f);
        int o6 = yn2.o(-1, 100);
        y98Var.setBackground(etb.i0(M7, M7, M7, M7, 0, o6, o6));
        prb prbVar = ha8Var.W;
        View m = prbVar.m(context);
        gl.C2(m);
        addView(m);
        prbVar.D = new hs1(this, (byte) 2);
        prbVar.Q(this);
    }

    public static void Q0(dbb dbbVar, ImageReceiver imageReceiver, String str) {
        if (dbbVar.s) {
            imageReceiver.Y(null, null, iq5.g(dbbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(iq5.g(dbbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.E2.c;
        c9a c9aVar = this.z0.x;
        if (c9aVar == null) {
            f = 0.0f;
        } else {
            f = c9aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        ohb ohbVar;
        if (!this.E1.f || (ohbVar = this.z0) == null || ohbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return ohbVar.B0.m();
    }

    public final boolean A0() {
        xab xabVar;
        ohb ohbVar = this.z0;
        if (ohbVar != null && (xabVar = ohbVar.O0) != null && xabVar.e == 4) {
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
        va8 va8Var = this.e1;
        va8Var.setTranslationY(f2);
        va8Var.setAlpha(1.0f - this.T3);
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
        y98 y98Var = this.M1;
        if (y98Var != null) {
            y98Var.setTranslationY(gl.M(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        afb afbVar = this.s0;
        if (afbVar != null) {
            afbVar.setTranslationY((-gl.M(8.0f)) * this.T3);
            afbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        ta8 ta8Var = this.G1;
        if (ta8Var == null) {
            f = 0.0f;
        } else {
            f = ((fhb) ta8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        y98 y98Var2 = this.t0;
        if (y98Var2 != null) {
            y98Var2.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        y98 y98Var3 = this.F0;
        if (y98Var3 != null) {
            y98Var3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(o99 o99Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && o99Var == null) {
            b0();
            this.I1.i0(this.r1, xa8Var.a, null);
        } else if (o99Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = k99.a();
                iq5 b = iq5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, xa8Var.a, o99.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, xa8Var.a, o99Var);
        }
        TL_stories.StoryItem storyItem2 = xa8Var.a;
        y98 y98Var = this.t0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.u0.setReaction(o99.d(reaction));
            y98Var.setContentDescription(ue6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.u0.setReaction(null);
            y98Var.setContentDescription(ue6.M0(2131754846, null));
            z2 = false;
        }
        if (this.t1 && z) {
            TL_stories.StoryItem storyItem3 = xa8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = xa8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = xa8Var.a;
        r99.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        cd6 cd6Var;
        boolean z;
        if (this.D3 == null) {
            ohb ohbVar = this.z0;
            if (ohbVar != null && (cd6Var = ohbVar.B0) != null) {
                TLRPC.GroupCall groupCall = cd6Var.s;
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
            q98 q98Var = this.R1;
            if (q98Var != null && L1 != null) {
                q98Var.I2(true);
            }
        }
    }

    public final boolean G0() {
        q98 q98Var = this.R1;
        if (q98Var == null) {
            return false;
        }
        boolean z = q98Var.o3;
        if (z) {
            q98Var.i2();
        }
        gl.e3(new e98(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        k98 k98Var;
        yx0 yx0Var;
        int i;
        long j2;
        fg7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = dgc.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = bh3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = bh3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.A3;
        k98 k98Var2 = new k98(this, (byte) 0);
        d73 d73Var = new d73();
        yx0 yx0Var2 = new yx0(1, (atb) d73Var, context, false);
        yx0Var2.G();
        yx0Var2.u0 = false;
        LinearLayout i3 = nm9.i(context, 1);
        yx0Var2.N = i3;
        int[] iArr = fg7.s1(i2).U3;
        CharSequence j0 = z77.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            k98Var = k98Var2;
            yx0Var = yx0Var2;
            i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vw3[]) spannable.getSpans(0, j0.length(), vw3.class)).length;
        } else {
            j = j3;
            k98Var = k98Var2;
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
        nc6 nc6Var = new nc6(i2, context, true);
        LinearLayout i7 = nm9.i(context, 0);
        yc ycVar = new yc(context, ue6.M0(2131748560, null), d73Var);
        i7.addView(ycVar, vxe.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        yc ycVar2 = new yc(context, ue6.M0(2131748561, null), d73Var);
        i7.addView(ycVar2, vxe.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        yc ycVar3 = new yc(context, ue6.M0(2131748562, null), d73Var);
        i7.addView(ycVar3, vxe.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        cj5 cj5Var = new cj5(context, d73Var, r6);
        k98 k98Var3 = k98Var;
        vhc[] vhcVarArr = {new bj5(jArr, o51Var, new zn2[1], obj, nc6Var, i2, ycVar, ycVar2, ycVar3, cj5Var, new boolean[]{true}, (byte) 0)};
        nc6Var.set(obj);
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
        cj5Var.f0 = iArr5;
        cj5Var.setValue((int) jArr[0]);
        i3.addView(cj5Var, vxe.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        vhcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, vxe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = etb.j5;
        TextView b = v5f.b(context, 20.0f, i12, true, d73Var);
        nm9.p(b, 17, null, 2131748557);
        i3.addView(b, vxe.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = v5f.b(context, 14.0f, i12, false, d73Var);
        b2.setGravity(17);
        nm9.q(null, null, 2131748558, new Object[]{r}, b2);
        i3.addView(b2, vxe.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(nc6Var, vxe.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o51Var, vxe.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        yx0Var.show();
        o51Var.setOnClickListener(new zy4(k98Var3, jArr, yx0Var, (byte) 4));
    }

    public final void I0() {
        xa8 xa8Var = this.E1;
        if (xa8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = xa8Var.a.id;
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
        ((fhb) this.G1).h(this.y2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.L0(long):void");
    }

    public final void M0() {
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if ((storyItem == null && xa8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = xa8Var.f();
        boolean z = xa8Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new ra((byte) 4, this, z));
            return;
        }
        V0();
    }

    public final void N0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.N0(android.net.Uri):void");
    }

    public final void O0(long j, boolean z) {
        int i;
        int i2;
        xa8 xa8Var;
        if (this.A1 != z) {
            this.A1 = z;
            w69 w69Var = this.p0;
            int i3 = 0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    ohb ohbVar = ((fhb) this.G1).d;
                    ohbVar.l1 = true;
                    ohbVar.U();
                    f87 f87Var = this.L3;
                    gl.r(f87Var);
                    gl.e3(f87Var, 100L);
                }
                L0(j);
                d1();
                w69Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                if (this.E1.a != null) {
                    zd4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + xa8Var.a.id + " " + xa8Var.d());
                }
            } else {
                f0();
                w69Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                ohb ohbVar2 = ((fhb) this.G1).d;
                ohbVar2.I0 = false;
                ohbVar2.U();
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
                ebb ebbVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                fl6 fl6Var = ebbVar.m;
                ooc oocVar = (ooc) fl6Var.f(j2);
                if (oocVar == null) {
                    oocVar = new ooc(ebbVar.a, j2, ebbVar);
                    fl6Var.k(j2, oocVar);
                }
                oocVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            xa8 xa8Var = this.E1;
            xa8Var.b = null;
            xa8Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        ebb ebbVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            ebbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = ebbVar.x(j);
        if (x == null) {
            x = ebbVar.y(j);
        } else {
            z = false;
        }
        ebbVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        va8 va8Var = this.e1;
        if (i >= 0) {
            if (this.s1 && !z2) {
                va8Var.b.l(ue6.M0(2131745359, null), false);
                va8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232821).mutate();
                mutate.setAlpha(255);
                co2 co2Var = new co2(mutate, null);
                co2Var.x = true;
                int M = gl.M(16.0f);
                int M2 = gl.M(16.0f);
                co2Var.h = M;
                co2Var.n = M2;
                va8Var.b.i(co2Var);
            } else {
                va8Var.b.i(null);
            }
            if (X1 != null) {
                va8Var.b.l(yw3.m(gl.B2(pw2.p(X1)), va8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            va8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-j));
        pf0 pf0Var = va8Var.b;
        pf0 pf0Var2 = va8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        pf0Var.l(gl.B2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232821).mutate();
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

    public final void S0(float f, float f2, c8a c8aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != c8aVar) {
            this.b1 = c8aVar;
            if (c8aVar != null) {
                ImageReceiver imageReceiver = c8aVar.a;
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
        xa8 xa8Var = this.E1;
        if (xa8Var.a != null) {
            ohb ohbVar = this.z0;
            if (ohbVar.f != null) {
                String b = xa8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    bv0 bv0Var = new bv0(this.r0, (byte) 5);
                    if (this.t1) {
                        chat = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    }
                    if (fg7.s1(this.s2).k5() && ((!this.t1 && !rgc.C(this.r1)) || ae2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w98 w98Var = new w98(this, ohbVar.f.getContext(), b, b, z2, bv0Var);
                    this.P2 = w98Var;
                    w98Var.Z1 = true;
                    TL_stories.StoryItem storyItem = xa8Var.a;
                    storyItem.dialogId = this.r1;
                    w98Var.w2 = storyItem;
                    w98Var.j2 = new th4(this, (byte) 26);
                    ((fhb) this.G1).h(w98Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131744493, null)), 500);
            }
        }
    }

    public final void U0() {
        da8 da8Var = this.S0;
        d73 d73Var = this.r0;
        new p31(da8Var, d73Var).t(ue6.M0(2131743478, null), d73Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
        hdVar.U = ue6.M0(2131746935, null);
        ((fhb) this.G1).h(hdVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            xa8 xa8Var = this.E1;
            if (xa8Var.a != null) {
                this.i3 = z;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(xa8Var.a);
                ohb ohbVar = ((fhb) this.G1).d;
                ohbVar.p1 = z;
                ohbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.j3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.h3.setTransitionProgress(this.j3);
                    ofFloat.addUpdateListener(new i98(this, (byte) 1));
                    ofFloat.addListener(new n98(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q53.g);
                    ofFloat.start();
                    return;
                }
                if (this.h3.getReactionsWindow() != null) {
                    this.h3.getReactionsWindow().e();
                }
                this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new o98(this, (byte) 0)).start();
            }
        }
    }

    public final void X0(boolean z) {
        int i;
        if (this.w0 == null) {
            kj5 kj5Var = new kj5(getContext(), 1);
            kj5Var.o(1.0f, -56.0f);
            this.w0 = kj5Var;
            kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.S0.addView(this.w0, vxe.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        kj5 kj5Var2 = this.w0;
        if (z) {
            i = 2131744251;
        } else {
            i = 2131744101;
        }
        kj5Var2.u(ue6.M0(i, null));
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
                o76.i1(new cv0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            ohb ohbVar = this.z0;
            if (ohbVar != null) {
                ohbVar.k1 = true;
                ohbVar.U();
            }
            fg7.s1(this.s2).G0().a(this.r1, new k98(this, (byte) 1));
            return;
        }
        q98 q98Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        gl.B3(i, q98Var, null);
        jx0.APP_ERROR.a();
        if (this.r1 >= 0) {
            str = rgc.r(fg7.s1(this.s2).X1(Long.valueOf(this.r1)));
        } else {
            str = "";
        }
        boolean M3 = fg7.s1(this.s2).M3();
        d73 d73Var = this.r0;
        da8 da8Var = this.S0;
        if (M3) {
            K = new p31(da8Var, d73Var).Q(2131624213, 36, gl.T2(ue6.a0(null, null, 2131743403, str)));
        } else {
            K = new p31(da8Var, d73Var).K(2131624213, gl.T2(ue6.a0(null, null, 2131743403, str)), ue6.M0(2131743404, null), new e98(this, (byte) 11));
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
        ya8 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        ohb ohbVar = this.z0;
        ohbVar.getClass();
        if (j != 0 && storyItem != null) {
            ohb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        ehb ehbVar = ohbVar.o0;
        if (ehbVar != null && (currentPeerView = ehbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            h31 J = new p31(this.S0, this.r0).J(2131624029, ue6.M0(2131748229, null), ue6.M0(2131743194, null), 5000, false, new e98(this, (byte) 4));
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
        ibb ibbVar = this.u0;
        ibbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(ibbVar, (byte) 1)).setDuration(150L).start();
        int M = gl.M(8.0f);
        ibb ibbVar2 = new ibb(getContext(), this.n1);
        this.u0 = ibbVar2;
        ibbVar2.setPadding(M, M, M, M);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, vxe.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (!fg7.s1(this.s2).k5()) {
            return;
        }
        File f = this.E1.f();
        if (f != null && f.exists()) {
            w98 w98Var = this.P2;
            if (w98Var != null) {
                w98Var.dismiss();
            }
            gl.e3(new e98(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new i98(this, (byte) 2));
        this.S3.addListener(new n98(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(q53.h);
        this.S3.start();
    }

    public final void c1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.c1(boolean):void");
    }

    public final void d0(Runnable runnable) {
        if (fg7.s1(this.s2).x2()) {
            i5.b(this.s2);
            return;
        }
        int i = wja.b0;
        if (i > 0 && this.a3) {
            int i2 = i - 1;
            wja.b0 = i2;
            wja.Q(i2);
            hd hdVar = new hd(0, this.r0, getContext());
            hdVar.setTitle(ue6.M0(2131744532, null));
            hdVar.m(ue6.M0(2131744533, null));
            String M0 = ue6.M0(2131746462, null);
            sd sdVar = new sd(runnable, (byte) 15);
            hdVar.m0 = M0;
            hdVar.n0 = sdVar;
            String M02 = ue6.M0(2131752562, null);
            bt7 bt7Var = new bt7((byte) 28);
            hdVar.o0 = M02;
            hdVar.p0 = bt7Var;
            hdVar.show();
            return;
        }
        runnable.run();
    }

    public final void d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.d1():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        cd6 cd6Var;
        boolean z;
        int i3 = or7.y5;
        long j = 0;
        ohb ohbVar = this.z0;
        boolean z2 = false;
        if (i != i3 && (i != or7.A5 || ohbVar.O0 != objArr[0])) {
            if (i == or7.n3) {
                c1(false);
                return;
            } else if (i == or7.l4) {
                this.A0.b0.invalidate();
                return;
            } else if (i == or7.G5) {
                h0(true);
                return;
            } else if (i == or7.c3) {
                vx n = fg7.s1(this.s2).O1().n();
                if (n != null && n.a(this.s2, 1) && this.G1 != null) {
                    cv0 cv0Var = new cv0(this, (byte) 9);
                    Context X = gl.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((fhb) this.G1).h(new o76(n.b(), this.s2, null, X, cv0Var));
                    return;
                }
                return;
            } else if (i == or7.j3) {
                TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
                if (this.r1 >= 0 && !dgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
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
            } else if (i == or7.T) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                    c1(false);
                    return;
                }
                return;
            } else if (i == or7.F2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (ohbVar != null && (cd6Var = ohbVar.B0) != null && cd6Var.j() == longValue) {
                    c1(false);
                    q98 q98Var = this.R1;
                    if (q98Var != null) {
                        q98Var.Q(true);
                        this.R1.I2(true);
                        h0(true);
                    }
                    l98 l98Var = this.B0;
                    if (l98Var != null) {
                        cd6 cd6Var2 = l98Var.Q;
                        if (cd6Var2 != null) {
                            j = cd6Var2.m();
                        }
                        if (l98Var.I != j) {
                            l98Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == or7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            } else {
                return;
            }
        }
        ta8 ta8Var = this.G1;
        if (ta8Var == null || !((fhb) ta8Var).d.H0) {
            if (this.A1) {
                h1();
                if (this.q1 == 0) {
                    if (!this.u2) {
                        this.u2 = true;
                        ((fhb) this.G1).j();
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
            TL_stories.PeerStories peerStories = ohbVar.Q0;
            if (peerStories != null) {
                this.I1.U(peerStories, true);
            } else {
                long j2 = this.r1;
                if (j2 != 0) {
                    ebb ebbVar = this.I1;
                    TL_stories.PeerStories x = ebbVar.x(j2);
                    if (x == null) {
                        x = ebbVar.y(j2);
                        z2 = true;
                    }
                    ebbVar.U(x, z2);
                }
            }
            a8 a8Var = this.i1;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.I1.L(this.r1) && this.E1.e && !wja.b()) {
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
        y98 y98Var = this.t0;
        if (z) {
            float measuredWidth = (y98Var.getMeasuredWidth() / 2.0f) + y98Var.getX() + linearLayout.getX();
            float measuredHeight = (y98Var.getMeasuredHeight() / 2.0f) + y98Var.getY() + linearLayout.getY();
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
            float measuredWidth2 = (y98Var.getMeasuredWidth() / 2.0f) + y98Var.getX() + linearLayout.getX();
            float measuredHeight2 = (y98Var.getMeasuredHeight() / 2.0f) + y98Var.getY() + linearLayout.getY();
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
        q98 q98Var = this.R1;
        if (q98Var != null) {
            gx1 gx1Var2 = q98Var.n2;
            gx1 gx1Var3 = q98Var.o2;
            if (q98Var.getAlpha() != 0.0f && (gx1Var = q98Var.f1) != null && gx1Var.getParent() != null && q98Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(q98Var.f1.getX() + gx1Var2.getX() + gx1Var3.getX() + q98Var.getX(), q98Var.f1.getY() + gx1Var2.getY() + gx1Var3.getY() + q98Var.getY());
                if (q98Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, q98Var.getMeasuredWidth(), q98Var.getMeasuredHeight(), (int) (q98Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                q98Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a99 a99Var;
        a99 a99Var2;
        g25 g25Var;
        float M;
        float f;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        q98 q98Var = this.R1;
        Paint paint = this.d2;
        y98 y98Var = this.t0;
        wa8 wa8Var = this.n1;
        if (view == q98Var) {
            float f2 = this.g2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            xa8 xa8Var = this.E1;
            if (i > 0 && !xa8Var.f) {
                wa8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wa8Var.l);
            }
            RectF rectF = wa8Var.h;
            RectF rectF2 = wa8Var.i;
            RectF rectF3 = wa8Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + gl.M(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float M2 = gl.M(40.0f);
            if (!xa8Var.f) {
                if (this.I2) {
                    M2 += gl.M(46.0f);
                }
                if (this.J2 && this.t1) {
                    M2 += gl.M(46.0f);
                }
                if (y98Var != null && y98Var.getVisibility() == 0) {
                    M2 = (M2 - gl.M(40.0f)) + y98Var.getLayoutParams().width;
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
            this.R1.getEditField().setTranslationY(nf4.A(1.0f, this.g2, -gl.M(2.0f), f));
            float M3 = gl.M(50.0f) / 2.0f;
            gl.W1(this.g2, rectF2, wa8Var.h, rectF3);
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
        } else if (q98Var != null && q98Var.V0(view)) {
            float M4 = gl.M(30.0f);
            RectF rectF4 = wa8Var.k;
            RectF rectF5 = wa8Var.k;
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
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-a99Var.getMeasuredHeight())) - gl.M(18.0f));
            } else {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (y98Var.getY() + (-(a99Var2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - gl.M(18.0f));
                } else {
                    da8 da8Var = this.S0;
                    if (view == da8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (g25Var = this.w3) != null && !g25Var.r) {
                        RecordingCanvas i2 = g25Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(yn2.f(0.2f, -16777216, -1));
                        i2.translate(da8Var.getX(), da8Var.getY());
                        view.draw(i2);
                        g25Var.j();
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
        va8 va8Var = this.e1;
        bc0 bc0Var = this.d1;
        if (i4 >= 0) {
            if (j == dgc.h(this.s2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.s1 = z5;
            TLRPC.User X1 = fg7.s1(this.s2).X1(Long.valueOf(this.r1));
            TL_account.RequirementToContact P2 = fg7.s1(this.s2).P2(this.r1);
            if (!dgc.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.v1 = z6;
            this.x1 = bh3.j(P2);
            bc0Var.q(X1);
            va8Var.a.getImageReceiver().U(X1, bc0Var, null);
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
            va8Var.a.getImageReceiver().U(M0, bc0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            ebb ebbVar = this.I1;
            long j2 = this.r1;
            fl6 fl6Var = ebbVar.m;
            ooc oocVar = (ooc) fl6Var.f(j2);
            if (oocVar == null) {
                oocVar = new ooc(ebbVar.a, j2, ebbVar);
                fl6Var.k(j2, oocVar);
            }
            oocVar.b(true);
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
        da8 da8Var = this.S0;
        ohb ohbVar = this.z0;
        int i5 = 8;
        xa8 xa8Var = this.E1;
        if (z8) {
            r0();
            if (this.R1 == null && (this.u1 || xa8Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat M02 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                q98 q98Var = this.R1;
                if (xa8Var.f || (!A0() && this.u1 && (ae2.q(M02) || ae2.s0(M02)))) {
                    i5 = 0;
                }
                q98Var.setVisibility(i5);
                q98 q98Var2 = this.R1;
                boolean z9 = xa8Var.f;
                v0(true);
                q98Var2.U1(z9);
                q98 q98Var3 = this.R1;
                if (xa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                q98Var3.c2(z4, true);
                fv3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = xa8Var.a;
                ohbVar.getClass();
                editField.setText(ohb.y(j3, storyItem));
                this.R1.M1(this.s2, this.r1);
                this.R1.D2(M02, null);
            }
            gn gnVar = this.G0;
            d73 d73Var = this.r0;
            if (gnVar == null) {
                gn gnVar2 = new gn(false, false, false);
                this.G0 = gnVar2;
                y98 y98Var = this.t0;
                gnVar2.setCallback(y98Var);
                this.G0.u(d73Var.i(etb.G6));
                this.G0.w(gl.M(14.0f));
                this.I0 = new lm(y98Var);
            }
            y98 y98Var2 = this.F0;
            if (y98Var2 != null && this.H0 == null) {
                gn gnVar3 = new gn(false, false, false);
                this.H0 = gnVar3;
                gnVar3.setCallback(y98Var2);
                this.H0.u(d73Var.i(etb.G6));
                this.H0.w(gl.M(14.0f));
                this.J0 = new lm(y98Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            da8Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z10 = xa8Var.f;
            y98 y98Var3 = this.M1;
            if (z10) {
                y98Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                y98Var3.setVisibility(0);
                q98 q98Var4 = this.R1;
                if (q98Var4 != null) {
                    q98Var4.setVisibility(8);
                }
            }
            q98 q98Var5 = this.R1;
            if (q98Var5 != null) {
                boolean z11 = xa8Var.f;
                v0(true);
                q98Var5.U1(z11);
                q98 q98Var6 = this.R1;
                if (xa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                q98Var6.c2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ohbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (ohbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ohbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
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
            da8Var.invalidate();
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
                if ((this.v1 && !xa8Var.f) || this.w1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            edb edbVar = this.Z1;
            if (edbVar != null) {
                edbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            q98 q98Var7 = this.R1;
            if (q98Var7 != null) {
                if (!A0() && !rgc.C(this.r1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                q98Var7.setVisibility(i2);
                q98 q98Var8 = this.R1;
                boolean z12 = xa8Var.f;
                v0(true);
                q98Var8.U1(z12);
                q98 q98Var9 = this.R1;
                if (xa8Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q98Var9.c2(z2, true);
                fv3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                ohbVar.getClass();
                editField2.setText(ohb.y(j4, storyItem2));
                this.R1.M1(this.s2, this.r1);
                TLRPC.UserFull Y1 = fg7.s1(this.s2).Y1(this.r1);
                if (Y1 != null) {
                    this.R1.D2(null, Y1);
                } else {
                    fg7.s1(this.s2).f3(fg7.s1(this.s2).X1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            y98 y98Var4 = this.M1;
            if (y98Var4 != null) {
                y98Var4.setVisibility(8);
            }
            da8Var.invalidate();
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
                textView.setText(ue6.M0(2131748569, null));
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
                i = 2131744309;
            } else {
                i = 2131744137;
            }
            textView.setText(ue6.M0(i, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(ue6.M0(2131744136, null));
        }
    }

    public final void f0() {
        ha8 ha8Var = this.A0;
        if (ha8Var.W.w()) {
            ha8Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        ohb ohbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((dbb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ohbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(ohbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (ohbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ohbVar.P0 < ((Integer) m00.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = ohbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !ohbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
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
            ((fhb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var != null && this.s3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(ohb.B1 - 0.2f) < 0.05f) {
                    this.t3.setSubtext(ue6.M0(2131743216, null));
                } else if (Math.abs(ohb.B1 - 0.5f) < 0.05f) {
                    this.t3.setSubtext(ue6.M0(2131743218, null));
                } else if (Math.abs(ohb.B1 - 1.0f) < 0.05f) {
                    this.t3.setSubtext(ue6.M0(2131743219, null));
                } else if (Math.abs(ohb.B1 - 1.5f) < 0.05f) {
                    this.t3.setSubtext(ue6.M0(2131743220, null));
                } else {
                    int i = (Math.abs(ohb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(ohb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.t3;
                    if (i < 0) {
                        a8Var2.setSubtext(ue6.M0(2131743217, null));
                    } else {
                        a8Var2.setSubtext(ue6.a0(null, null, 2131743221, yta.a(ohb.B1).concat("x")));
                    }
                }
            }
            this.s3.E0(z, ohb.B1);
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
        da8 da8Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(da8Var.getWidth(), da8Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public ebb getStoriesController() {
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
            e98 e98Var = this.E3;
            gl.r(e98Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.Q(true);
            boolean z2 = this.v1;
            xa8 xa8Var = this.E1;
            if ((z2 && !xa8Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.W1(" ", z);
            } else if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.W1(m4b.T0(ue6.a0(null, null, 2131743571, ue6.E(this.x1, ','))), z);
            } else {
                if (!xa8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.a3 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = ue6.a0(null, null, 2131744535, String.format(locale, "%02d:%02d", 99, 99));
                        this.R1.setEnabled(true);
                        int i5 = ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.R1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.R1.getEditField().getMeasuredWidth() ? 0 : -1));
                        q98 q98Var = this.R1;
                        if (i5 >= 0) {
                            String a02 = ue6.a0(null, null, 2131744535, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            q98Var.e = a02;
                            q98Var.f = format;
                            q98Var.z2(z);
                        } else {
                            q98Var.W1(ue6.a0(null, null, 2131744536, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        gl.e3(e98Var, 1000L);
                        return;
                    }
                }
                this.a3 = false;
                this.R1.setEnabled(true);
                boolean z3 = xa8Var.f;
                q98 q98Var2 = this.R1;
                if (z3) {
                    long starsPrice = q98Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    q98 q98Var3 = this.R1;
                    if (i6 > 0) {
                        q98Var3.W1(m4b.Z0(false, ue6.a0(null, null, 2131751961, ue6.E((int) starsPrice, ',')), this.R1.j7), z);
                        zn2 zn2Var = this.R1.j7[0];
                        if (zn2Var != null) {
                            zn2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    q98Var3.W1(ue6.M0(2131751962, null), z);
                    return;
                }
                if (this.u1) {
                    i = 2131745967;
                } else {
                    i = 2131745972;
                }
                q98Var2.W1(ue6.M0(i, null), z);
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        xab xabVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        ohb ohbVar = this.z0;
        if (ohbVar.N0) {
            if (!ohbVar.S0) {
                arrayList.add(ohbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (xabVar = ohbVar.O0) != null) {
                if (xabVar instanceof rab) {
                    arrayList3.clear();
                    ArrayList E = fg7.s1(this.s2).O1().E(this.r1);
                    String str = ((rab) ohbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            dbb dbbVar = (dbb) E.get(i2);
                            ddb ddbVar = dbbVar.c;
                            if (ddbVar != null && !ddbVar.g && TextUtils.equals(ddbVar.K0, str)) {
                                arrayList3.add(dbbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    z77 f = ohbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ohbVar.O0 != null) {
                while (i < ohbVar.O0.i.size()) {
                    arrayList.add(((z77) ohbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ohbVar.Q0;
                if (peerStories != null && bh3.n(peerStories.peer) == this.r1) {
                    x = ohbVar.Q0;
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
                a99 a99Var = this.h3;
                if (i > 0) {
                    gl.u1(a99Var.getReactionsWindow().c);
                    return true;
                }
                a99Var.getReactionsWindow().d();
                return true;
            }
            W0(false);
            return true;
        }
        ba8 ba8Var = this.Z0;
        if (ba8Var != null) {
            kj5 kj5Var = ba8Var.c;
            if (kj5Var != null) {
                kj5Var.f(true);
                ba8Var.c = null;
            }
            ba8Var.b = null;
            ba8Var.invalidate();
            ba8Var.b(false);
        }
        ha8 ha8Var = this.A0;
        if (ha8Var.W.w()) {
            ha8Var.W.e(false);
            return true;
        }
        kj5 kj5Var2 = this.v0;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        kj5 kj5Var3 = this.w0;
        if (kj5Var3 != null) {
            kj5Var3.f(true);
        }
        lj5 lj5Var = this.M2;
        if (lj5Var != null) {
            lj5Var.a();
        }
        sa8 sa8Var = this.j1;
        if (sa8Var != null && sa8Var.a) {
            sa8Var.a();
            return true;
        }
        q98 q98Var = this.R1;
        if (q98Var != null && q98Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = ue6.M0(2131751352, null);
                hdVar.U = ue6.M0(2131751353, null);
            } else {
                hdVar.S = ue6.M0(2131751349, null);
                hdVar.U = ue6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ue6.M0(2131751351, null), new c98(this, (byte) 1));
            alertDialog$Builder.g(ue6.M0(2131751728, null), null);
            ((fhb) this.G1).h(hdVar);
            return true;
        }
        a99 a99Var2 = this.V1;
        if (a99Var2 != null && a99Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        q98 q98Var2 = this.R1;
        if (q98Var2 != null && q98Var2.U0()) {
            int i2 = this.o2;
            q98 q98Var3 = this.R1;
            if (i2 > 0) {
                gl.u1(q98Var3.getEmojiView());
                return true;
            }
            q98Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= gl.M(20.0f)) {
            q98 q98Var4 = this.R1;
            if (q98Var4 != null) {
                long j = this.r1;
                TL_stories.StoryItem storyItem = this.E1.a;
                Editable editText = q98Var4.getEditText();
                this.z0.getClass();
                ohb.N(j, storyItem, editText);
            }
            gl.u1(this.R1);
            return true;
        } else if (ha8Var.getVisibility() != 0 || ha8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            ha8Var.D();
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
        xa8 xa8Var = this.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem == null) {
            storyItem = xa8Var.c;
        }
        boolean z5 = this.t1;
        if (z5 || this.s1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                ohb ohbVar = this.z0;
                y98 y98Var = this.t0;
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
                        if (ohbVar.O0 == null) {
                            M02 = ue6.M0(2131747844, null);
                        } else {
                            M02 = ue6.M0(2131747843, null);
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
                    ViewGroup.LayoutParams layoutParams = y98Var.getLayoutParams();
                    float M = gl.M(40.0f);
                    if (this.K0) {
                        f = this.G0.d + gl.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = gl.M(40.0f) + y98Var.getLayoutParams().width;
                    y98 y98Var2 = this.F0;
                    if (y98Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = y98Var2.getLayoutParams();
                        float M2 = gl.M(40.0f);
                        if (this.L0) {
                            f4 = this.H0.d + gl.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += y98Var2.getLayoutParams().width;
                        y98Var2.requestLayout();
                    }
                    this.M1.requestLayout();
                    y98Var.requestLayout();
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = xa8Var.a;
                    ba8 ba8Var = this.Z0;
                    if (storyItem2 == null) {
                        ba8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < ba8Var.getChildCount(); i4++) {
                        if (ba8Var.getChildAt(i4) instanceof dfb) {
                            ((dfb) ba8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.H(',', "Views", storyItem.views.views_count));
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
                    if (ohbVar.O0 == null) {
                        M0 = ue6.M0(2131747844, null);
                    } else {
                        M0 = ue6.M0(2131747843, null);
                    }
                    textView2.setText(M0);
                    this.q2.setTranslationX(gl.M(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                }
                y98Var.getLayoutParams().width = gl.M(40.0f);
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
            r41Var.d3 = new u98(this);
            r41Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            r41 r41Var2 = this.y2;
            r41Var2.X0 = true;
            r41Var2.v0();
            r41 r41Var3 = this.y2;
            r41Var3.Y0 = new v98(this);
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
        q98 q98Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        y98 y98Var;
        ImageView imageView;
        ha8 ha8Var;
        y98 y98Var2;
        boolean z2;
        float f11;
        a99 a99Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((fhb) this.G1).d.W;
        if (this.B2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lm lmVar = this.E2;
        lmVar.e(false, f);
        int i4 = this.j2;
        if (i4 != 0 && this.k2) {
            f2 = bze.a(this.x2 / i4, 0.0f, 1.0f);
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
            q98 q98Var2 = this.R1;
            if (q98Var2 != null && !TextUtils.isEmpty(q98Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            lmVar3.e(false, f14);
        }
        q98 q98Var3 = this.R1;
        if (q98Var3 != null && q98Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        lmVar4.e(false, f4);
        final q98 q98Var4 = this.R1;
        if (q98Var4 != null) {
            ya8 ya8Var = q98Var4.c8;
            f5 = 1.0f;
            int backgroundTop = q98Var4.getBackgroundTop();
            int i5 = q98Var4.Z7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (q98Var4.I2 + i5) - backgroundTop;
                q98Var4.setAnimatedTop(i6);
                ya8Var.L2 = true;
                ValueAnimator valueAnimator = ya8Var.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ya8Var.U1.cancel();
                }
                View view = q98Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    q98Var4.v2.setTranslationY(((1.0f - q98Var4.getTopViewEnterProgress()) * q98Var4.v2.getLayoutParams().height) + q98Var4.I2);
                }
                ya8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                ya8Var.U1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        q98 q98Var5 = q98Var4;
                        switch (b) {
                            case 0:
                                q98Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                ya8 ya8Var2 = q98Var5.c8;
                                ya8Var2.L2 = true;
                                ya8Var2.invalidate();
                                q98Var5.invalidate();
                                return;
                            default:
                                q98Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ya8Var.U1.addListener(new fd5(q98Var4, (byte) 29));
                ya8Var.U1.setDuration(250L);
                ya8Var.U1.setInterpolator(cc2.V);
                ya8Var.U1.start();
                q98Var4.Z7 = 0;
            }
            if (q98Var4.c4) {
                float scrollY = (q98Var4.b8 - q98Var4.F0.getScrollY()) + (q98Var4.a8 - q98Var4.F0.getMeasuredHeight());
                iy1 iy1Var = q98Var4.F0;
                iy1Var.setOffsetY(iy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(q98Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        q98 q98Var5 = q98Var4;
                        switch (b) {
                            case 0:
                                q98Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                ya8 ya8Var2 = q98Var5.c8;
                                ya8Var2.L2 = true;
                                ya8Var2.invalidate();
                                q98Var5.invalidate();
                                return;
                            default:
                                q98Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = q98Var4.Y7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                q98Var4.Y7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(cc2.V);
                ofFloat2.start();
                q98Var4.c4 = false;
                ya8Var.j1();
            }
            q98Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        q98 q98Var5 = this.R1;
        if (q98Var5 != null && q98Var5.U0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.n2;
        Paint paint = this.d2;
        if (z3) {
            paint.setColor(yn2.f(this.g2, -14933463, etb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.T3) * nf4.z(f19, this.h2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(yn2.o(-16777216, (int) ((f5 - this.T3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.L2;
        ohb ohbVar = this.z0;
        if (z4 || this.P3 != ohbVar.e0 || lmVar.c != this.G2 || this.i2 != this.x2 || f2 != this.g2 || f15 != this.h2 || f16 != lmVar2.c || z || f18 != lmVar4.c || f17 != lmVar3.c) {
            this.L2 = false;
            this.i2 = this.x2;
            int i7 = (lmVar.c > this.G2 ? 1 : (lmVar.c == this.G2 ? 0 : -1));
            da8 da8Var = this.S0;
            if (i7 != 0) {
                da8Var.invalidate();
            }
            if (f15 != 0.0f) {
                da8Var.setLayerType(2, null);
            } else {
                da8Var.setLayerType(0, null);
            }
            this.G2 = lmVar.c;
            this.h2 = f15;
            this.g2 = f2;
            this.P3 = ohbVar.e0;
            float height = this.x2 - (getHeight() - da8Var.getBottom());
            if (this.R1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = q98Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.e2 - (getHeight() - da8Var.getBottom());
            q98 q98Var6 = this.R1;
            if (q98Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = q98Var6.getHeightWithTopView();
                if (this.l2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            q98 q98Var7 = this.R1;
            if (q98Var7 != null) {
                if (this.T1 != null) {
                    ImageView suggestButton = q98Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.T1.p(1.0f, -(gl.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.T1.setTranslationY(-((getHeight() - this.R1.getY()) + gl.M(6.0f)));
                }
                fv3 editField = this.R1.getEditField();
                ada senderSelectView = this.R1.getSenderSelectView();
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
            l98 l98Var = this.B0;
            eu euVar = l98Var.c;
            l98Var.L = M2;
            if (Math.abs(l98Var.M - max4) > 0.1f) {
                l98Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                euVar.setPadding(gl.M(8.0f), Math.max(0, ((int) max4) - euVar.getTop()) + gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
                if (!euVar.canScrollVertically(1)) {
                    l98Var.d.g1(0, gl.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            l98Var.setTranslationY(-l98Var.L);
            l98Var.invalidate();
            dd6 dd6Var = ohbVar.E0;
            if (dd6Var != null) {
                dd6Var.setKeyboardOffset(max);
            }
            a99 a99Var2 = this.V1;
            xa8 xa8Var = this.E1;
            if (a99Var2 != null) {
                if (this.g2 > 0.0f && (xa8Var == null || !xa8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                a99Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                y98Var = this.F0;
                imageView = this.D0;
                ha8Var = this.A0;
                y98Var2 = this.t0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.M1 && childAt.getTag(2131296593) == null && childAt != ha8Var.W.m(getContext())) {
                    q98 q98Var8 = this.R1;
                    if (q98Var8 != null && childAt == q98Var8.getEmojiView()) {
                        childAt.setTranslationY(this.R1.getEmojiView().getMeasuredHeight() - this.x2);
                    } else if (childAt instanceof lj5) {
                        lj5 lj5Var = (lj5) childAt;
                        View view2 = lj5Var.c;
                        if (view2 != null) {
                            lj5Var.d(view2);
                        }
                    } else if (childAt != this.z2 && childAt != da8Var && childAt != imageView && childAt != this.E0 && childAt != y98Var && childAt != this.M2 && childAt != this.T1 && childAt != y98Var2 && ((a99Var = this.h3) == null || a99Var.getReactionsWindow() == null || childAt != this.h3.getReactionsWindow().c)) {
                        float f20 = this.g2;
                        f20 = (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.A2) * f21) - (gl.M(7.0f) * f20)) - this.x2) - (gl.M(f10) * f21)) - (gl.M(20.0f) * ohbVar.e0);
                        if (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) {
                            M3 += this.x2;
                        }
                        if (this.n2) {
                            f12 = (1.0f - this.h2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.R2) {
                            M3 = ohbVar.e0 * (-gl.M(20.0f));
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
                            q98 q98Var9 = this.R1;
                            if (q98Var9 == null || childAt != q98Var9.D2) {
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
            y98Var2.setAlpha((1.0f - this.T3) * f26);
            if (y98Var != null) {
                y98Var.setAlpha((1.0f - this.T3) * f26);
            }
            for (int i9 = 0; i9 < da8Var.getChildCount(); i9++) {
                View childAt2 = da8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.C0) {
                    va8 va8Var = this.e1;
                    b6 b6Var = this.o0;
                    if (childAt2 != va8Var && childAt2 != this.m0 && childAt2 != this.n0 && childAt2 != b6Var && childAt2 != this.M1 && childAt2 != ha8Var && childAt2 != this.s0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.U2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.T3;
                        if (childAt2 == ha8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.R1 != null) {
                float M4 = gl.M(40.0f);
                if (!xa8Var.f) {
                    if (this.I2) {
                        M4 += gl.M(46.0f);
                    }
                    if (this.J2 && this.t1) {
                        M4 += gl.M(46.0f);
                    }
                    if (y98Var2.getVisibility() == 0) {
                        M4 = (M4 - gl.M(40.0f)) + y98Var2.getLayoutParams().width;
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
                q98 q98Var10 = this.R1;
                float f28 = -gl.M(10.0f);
                float f29 = -(gl.M(10.0f) + M4 + f25);
                float f30 = this.g2;
                if ((this.I2 || this.u1) && !xa8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q98Var10.S1(f28, f29, f30, z2);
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
            fo2Var.setOnClickListener(new f98(this, (byte) 5));
            addView(this.N1, vxe.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void l0() {
        d73 d73Var = this.r0;
        q98 q98Var = new q98(this, gl.X(getContext()), this, new bv0(d73Var, (byte) 4));
        this.R1 = q98Var;
        fv3 editField = q98Var.getEditField();
        editField.getClass();
        xu3 xu3Var = new xu3(editField, (byte) 0);
        editField.u0 = xu3Var;
        xu3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        xu3 xu3Var2 = new xu3(editField, (byte) 1);
        editField.v0 = xu3Var2;
        xu3Var2.b = 5;
        xu3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new r98(this));
        setDelegate(this.R1);
        q98 q98Var2 = this.R1;
        q98Var2.i6 = false;
        q98Var2.j6 = true;
        if (this.E1.f) {
            q98Var2.G1(false, false, false);
        } else {
            q98Var2.G1(true, true, false);
        }
        this.R1.updateColors();
        q98 q98Var3 = this.R1;
        q98Var3.k6 = true;
        addView(q98Var3, vxe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.I2(false);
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
        j02Var.setOnClickListener(new c98(this, (byte) 2));
        addView(this.S1, vxe.e(57, 300, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        edb edbVar = new edb(getContext(), this.r0);
        this.Z1 = edbVar;
        edbVar.setOnClickListener(new f98(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, vxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        boolean z;
        if (this.Q1 == null && getContext() != null) {
            fn7 fn7Var = new fn7(getContext(), this.x3);
            this.Q1 = fn7Var;
            fn7Var.setOnClickListener(new f98(this, (byte) 9));
            fn7 fn7Var2 = this.Q1;
            cd6 cd6Var = cd6.N;
            boolean z2 = true;
            if (cd6Var != null && cd6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            fn7Var2.b(z, false);
            fn7 fn7Var3 = this.Q1;
            cd6 cd6Var2 = cd6.N;
            if (cd6Var2 != null && !cd6Var2.G) {
                z2 = false;
            }
            fn7Var3.a(z2, false);
            addView(this.Q1, vxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void o0() {
        if (this.P1 == null && getContext() != null) {
            this.O1 = new jz7(getContext(), this.s2);
            kz7 kz7Var = new kz7(getContext(), this.O1, this.x3);
            this.P1 = kz7Var;
            kz7Var.setOnClickListener(new f98(this, (byte) 10));
            this.P1.setOnLongClickListener(new h98(this, (byte) 1));
            addView(this.P1, vxe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.O1, vxe.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((h89) arrayList.get(i)).b(true);
                i++;
            } else {
                or7.f(this.s2).b(this, or7.T);
                or7.f(this.s2).b(this, or7.F2);
                or7.f(this.s2).b(this, or7.y5);
                or7.f(this.s2).b(this, or7.n3);
                or7.f(this.s2).b(this, or7.A5);
                or7.f(this.s2).b(this, or7.G5);
                or7.f(this.s2).b(this, or7.c3);
                or7.f(this.s2).b(this, or7.j3);
                or7.f(this.s2).b(this, or7.E);
                or7.e().b(this, or7.l4);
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
        q98 q98Var = this.R1;
        if (q98Var != null) {
            q98Var.i1();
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
                ((h89) arrayList.get(i)).b(false);
                i++;
            } else {
                or7.f(this.s2).n(this, or7.T);
                or7.f(this.s2).n(this, or7.F2);
                or7.f(this.s2).n(this, or7.y5);
                or7.f(this.s2).n(this, or7.n3);
                or7.f(this.s2).n(this, or7.A5);
                or7.f(this.s2).n(this, or7.G5);
                or7.f(this.s2).n(this, or7.c3);
                or7.f(this.s2).n(this, or7.j3);
                or7.f(this.s2).n(this, or7.E);
                or7.e().n(this, or7.l4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.onMeasure(int, int):void");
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
            i = 2131744309;
        } else {
            i = 2131744137;
        }
        textView2.setText(ue6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.Y1 = textView3;
        textView3.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView4 = this.Y1;
        int M = gl.M(40.0f);
        textView4.setBackground(etb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        g4f.a(this.Y1);
        this.Y1.setText(ue6.M0(2131744136, null));
        this.Y1.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        this.W1.addView(imageView, vxe.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, vxe.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, vxe.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, vxe.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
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
        this.R2.setText(ue6.M0(2131744135, null));
        addView(this.R2, vxe.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        y98 y98Var = new y98(this, getContext(), (byte) 0);
        this.M1 = y98Var;
        y98Var.setClickable(true);
        addView(this.M1, vxe.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        m81 m81Var = new m81(this, getContext());
        this.v2 = m81Var;
        m81Var.setOnClickListener(new f98(this, (byte) 8));
        this.M1.addView(this.v2, vxe.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        a02 a02Var = new a02((byte) 1, getContext(), false);
        this.r2 = a02Var;
        a02Var.setAvatarsTextSize(gl.M(18.0f));
        this.M1.addView(this.r2, vxe.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, vxe.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        m81 m81Var2 = this.v2;
        int M = gl.M(15.0f);
        int o = yn2.o(-1, 120);
        m81Var2.setBackground(etb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(etb.N(yn2.o(-1, 120), -gl.M(2.0f), -gl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!A0() && !this.E1.f) {
            boolean p = dgc.h(this.s2).p();
            d73 d73Var = this.r0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ue6.M0(2131744534, null), false, d73Var).setOnClickListener(new f98(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            m98 m98Var = new m98(getContext().getDrawable(2131232389), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ue6.M0(2131744534, null), false, d73Var);
            c.setOnClickListener(new f98(this, (byte) 13));
            c.setIcon(m98Var);
        }
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = fg7.s1(i).e0;
        this.a1.b = i;
        a99 a99Var = this.V1;
        if (a99Var != null) {
            a99Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        a99 a99Var2 = this.h3;
        if (a99Var2 != null) {
            a99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(ta8 ta8Var) {
        this.G1 = ta8Var;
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
                f87 f87Var = this.L3;
                if (z) {
                    gl.r(f87Var);
                    gl.e3(f87Var, 250L);
                    return;
                }
                gl.r(f87Var);
                ohb ohbVar = ((fhb) this.G1).d;
                ohbVar.l1 = true;
                ohbVar.U();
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
        textView.setText(ue6.M0(2131744097, null));
        int i = etb.G6;
        d73 d73Var = this.r0;
        cub.X(textView, i, d73Var);
        TextView textView2 = new TextView(getContext());
        g4f.a(textView2);
        textView2.setText(ue6.M0(2131754215, null));
        int i2 = etb.Ji;
        cub.X(textView2, i2, d73Var);
        textView2.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 15.0f);
        int M = gl.M(8.0f);
        int i3 = etb.Fi;
        int v0 = etb.v0(i3, d73Var);
        int o = yn2.o(etb.v0(i2, d73Var), 30);
        rf0 i0 = etb.i0(M, M, M, M, v0, o, o);
        ytb M2 = cub.M(i3);
        ytb g = cub.g(i2, 30);
        textView2.setBackground(i0);
        cub.j(textView2, i0, M2, g, d73Var);
        textView2.setOnClickListener(new f98(this, (byte) 6));
        linearLayout.addView(textView, vxe.o(-1, -2));
        linearLayout.addView(textView2, vxe.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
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
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (A0()) {
            i2 = 2131751522;
        } else {
            i2 = 2131751445;
        }
        hdVar.U = ue6.M0(i2, null);
        alertDialog$Builder.j(ue6.M0(2131751555, null), new c98(this, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new bt7((byte) 27));
        ((fhb) this.G1).h(hdVar);
        hdVar.h();
    }

    public final boolean v0(boolean z) {
        cd6 cd6Var;
        TLRPC.Peer l;
        long e = dgc.h(this.s2).e();
        int i = (this.r1 > 0L ? 1 : (this.r1 == 0L ? 0 : -1));
        ohb ohbVar = this.z0;
        if (i < 0) {
            cd6 cd6Var2 = ohbVar.B0;
            if (cd6Var2 != null && z) {
                TLRPC.Peer l2 = cd6Var2.l();
                TLRPC.Chat M0 = fg7.s1(this.s2).M0(Long.valueOf(-this.r1));
                if (ohbVar.B0.o() || ae2.w(14, M0)) {
                    if (l2 == null || this.r1 == bh3.n(l2) || bh3.n(l2) == dgc.h(this.s2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (ohbVar != null && (cd6Var = ohbVar.B0) != null && cd6Var.o()) {
            if (!z || (l = ohbVar.B0.l()) == null || this.r1 == bh3.n(l) || bh3.n(l) == e || this.r1 == e) {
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
        da8 da8Var = this.S0;
        canvas.scale(i / da8Var.getMeasuredWidth(), i2 / da8Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(xeb xebVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        ta8 ta8Var = this.G1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        zeb zebVar = new zeb(context, i, this.r0);
        zebVar.M0(xebVar);
        vr1 vr1Var = zebVar.h1;
        if (vr1Var != null) {
            for (View view : vr1Var.getViewPages()) {
                if (view instanceof ueb) {
                    ((ueb) view).f(false);
                }
            }
        }
        zebVar.G0(true);
        zebVar.J1 = new wp6(this, storyItem, (byte) 27);
        ((fhb) ta8Var).h(zebVar);
    }

    public final boolean y0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.y0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        da8 da8Var = this.S0;
        float x2 = view.getX() + da8Var.getX() + x;
        float y = view.getY() + da8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }
}
