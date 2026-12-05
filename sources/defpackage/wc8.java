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
public abstract class wc8 extends bua implements nt7 {
    public static final int Y3 = 0;
    public ok5 A0;
    public boolean A1;
    public boolean A2;
    public final k35 A3;
    public ok5 B0;
    public long B1;
    public float B2;
    public final am0 B3;
    public int C0;
    public final float C1;
    public e51 C2;
    public TL_stories.TL_premium_boostsStatus C3;
    public final ujb D0;
    public int D1;
    public r D2;
    public xh1 D3;
    public final hc8 E0;
    public boolean E1;
    public int E2;
    public long E3;
    public final kb8 F0;
    public int F1;
    public boolean F2;
    public long F3;
    public final View G0;
    public int G1;
    public final a40 G2;
    public boolean G3;
    public final ImageView H0;
    public int H1;
    public final co H2;
    public TLRPC.TL_channels_sendAsPeers H3;
    public final LinearLayout I0;
    public final vc8 I1;
    public final um I2;
    public final db8 I3;
    public final xb8 J0;
    public final rp J1;
    public final um J2;
    public int J3;
    public un K0;
    public sc8 K1;
    public float K2;
    public final db8 K3;
    public un L0;
    public boolean L1;
    public long L2;
    public final ArrayList L3;
    public um M0;
    public mdb M1;
    public boolean M2;
    public final ArrayList M3;
    public um N0;
    public boolean N1;
    public boolean N2;
    public boolean N3;
    public boolean O0;
    public boolean O1;
    public boolean O2;
    public boolean O3;
    public boolean P0;
    public boolean P1;
    public boolean P2;
    public final k97 P3;
    public long Q0;
    public xb8 Q1;
    public pk5 Q2;
    public final um Q3;
    public long R0;
    public to2 R1;
    public final qk8 R2;
    public final um R3;
    public boolean S0;
    public g18 S1;
    public boolean S2;
    public final um S3;
    public boolean T0;
    public h18 T1;
    public vb8 T2;
    public float T3;
    public boolean U0;
    public go7 U1;
    public FrameLayout U2;
    private final Path U3;
    public boolean V0;
    public pb8 V1;
    public xb V2;
    public boolean V3;
    public final dc8 W0;
    public w02 W1;
    public boolean W2;
    public ValueAnimator W3;
    public final FrameLayout X0;
    public ok5 X1;
    public rb8 X2;
    public float X3;
    public final vl Y0;
    public ValueAnimator Y1;
    public float Y2;
    public final ImageReceiver Z0;
    public za9 Z1;
    public boolean Z2;
    public final ImageReceiver a1;
    public LinearLayout a2;
    public boolean a3;
    public final ArrayList b1;
    public TextView b2;
    public boolean b3;
    public Runnable c1;
    public TextView c2;
    public boolean c3;
    public final ac8 d1;
    public mfb d2;
    public boolean d3;
    public final yx3 e1;
    public ViewPropertyAnimator e2;
    public boolean e3;
    public y9a f1;
    public final hm0 f2;
    public final ImageReceiver f3;
    public float g1;
    public final hm0 g2;
    public gm g3;
    public final pc0 h1;
    public final Paint h2;
    public final ImageReceiver h3;
    public final tc8 i1;
    public int i2;
    public em i3;
    public final nfb j1;
    public ValueAnimator j2;
    public boolean j3;
    public etf k1;
    public float k2;
    public boolean k3;
    public int l1;
    public float l2;
    public za9 l3;
    public b8 m1;
    public float m2;
    public boolean m3;
    public rc8 n1;
    public int n2;
    public float n3;
    public TL_stories.PeerStories o1;
    public boolean o2;
    public boolean o3;
    public final ArrayList p1;
    public boolean p2;
    public float p3;
    public final ImageView q0;
    public final ArrayList q1;
    public boolean q2;
    public int q3;
    public final ImageView r0;
    public final uc8 r1;
    public boolean r2;
    public int r3;
    public final b6 s0;
    public final st9 s1;
    public int s2;
    public int s3;
    public final x89 t0;
    public ArrayList t1;
    public final int t2;
    public db8 t3;
    public final ImageView u0;
    public int u1;
    public TextView u2;
    public float u3;
    public final w73 v0;
    public long v1;
    public n02 v2;
    public boolean v3;
    public final ghb w0;
    public boolean w1;
    public int w2;
    public z17 w3;
    public final xb8 x0;
    public boolean x1;
    public int x2;
    public b8 x3;
    public qdb y0;
    public boolean y1;
    public boolean y2;
    public b8 y3;
    public ok5 z0;
    public boolean z1;
    public z81 z2;
    public final jm0 z3;

    public wc8(Context context, final ujb ujbVar, uc8 uc8Var, w73 w73Var) {
        super(context, null);
        this.V0 = true;
        this.b1 = new ArrayList();
        this.l1 = -5;
        this.C1 = 1.0f;
        vc8 vc8Var = new vc8(this);
        this.I1 = vc8Var;
        this.k2 = -1.0f;
        this.l2 = -1.0f;
        this.m2 = -1.0f;
        this.t2 = ConnectionsManager.generateClassGuid();
        this.I2 = new um(this);
        this.J2 = new um(this);
        qk8 qk8Var = new qk8();
        this.R2 = qk8Var;
        this.Y2 = 1.0f;
        this.I3 = new db8(this, (byte) 0);
        this.K3 = new db8(this, (byte) 1);
        this.L3 = new ArrayList();
        this.M3 = new ArrayList();
        this.P3 = new k97(this, (byte) 8);
        this.Q3 = new um(this);
        this.R3 = new um(this);
        this.S3 = new um(this);
        this.U3 = new Path();
        qk8Var.E = new yi4(this, (byte) 25);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.G2 = obj;
        this.H2 = new co((int[]) null);
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        vl vlVar = new vl(this, (byte) 5);
        this.Y0 = vlVar;
        vlVar.B0 = false;
        vlVar.A1 = true;
        vlVar.y = true;
        vlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.f3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.h3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.Z0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.a1 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        vlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.h1 = new pc0((hvb) null);
        this.D0 = ujbVar;
        this.r1 = uc8Var;
        this.J1 = uc8Var.g;
        this.M1 = kh7.s1(nic.t0).O1();
        uc8Var.l.setColor(-16777216);
        this.h2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.v0 = w73Var;
        setClipChildren(false);
        ac8 ac8Var = new ac8(this, context, this.W0, w73Var, ujbVar);
        this.d1 = ac8Var;
        am0 am0Var = new am0(w73Var, lvb.Je, 0.8f);
        this.B3 = am0Var;
        h35 h35Var = new h35();
        h35Var.a(mo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && tla.e()) {
            k35 k35Var = new k35(h35Var);
            this.A3 = k35Var;
            k35Var.l(pl.M(8.0f));
            h35Var = k35Var;
        } else {
            this.A3 = null;
        }
        pqc pqcVar = new pqc(this);
        jm0 jm0Var = new jm0(h35Var, h35Var, h35Var);
        jm0Var.h = pqcVar;
        jm0Var.i = this;
        this.z3 = jm0Var;
        this.f2 = jm0Var.c(this, am0Var, false);
        hm0 c = jm0Var.c(this, am0Var, false);
        this.g2 = c;
        c.v(pl.M(32.0f));
        dc8 dc8Var = new dc8(this, context, uc8Var, ujbVar);
        this.W0 = dc8Var;
        dc8Var.setClipChildren(false);
        this.e1 = new yx3(this.w2, dc8Var);
        dc8Var.addView(ac8Var, j0f.c(-1.0f, -1));
        hc8 hc8Var = new hc8(this, getContext(), ujbVar.E, ujbVar, w73Var);
        this.E0 = hc8Var;
        hc8Var.b0.setOnClickListener(new eb8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.H0 = imageView;
        imageView.setImageDrawable(uc8Var.m);
        int M = pl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new eb8(this, (byte) 2));
        imageView.setContentDescription(ag6.M0(2131745131, null));
        x6f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(uc8Var.n);
        imageView2.setPadding(M, M, M, M);
        xb8 xb8Var = new xb8(this, getContext(), (byte) 1);
        this.J0 = xb8Var;
        un unVar = this.L0;
        if (unVar != null) {
            unVar.setCallback(xb8Var);
        }
        xb8Var.setWillNotDraw(false);
        xb8Var.setOnClickListener(new eb8(this, (byte) 3));
        xb8 xb8Var2 = new xb8(this, getContext(), (byte) 2);
        this.x0 = xb8Var2;
        un unVar2 = this.K0;
        if (unVar2 != null) {
            unVar2.setCallback(xb8Var2);
        }
        xb8Var2.setWillNotDraw(false);
        xb8Var2.setOnClickListener(new eb8(this, (byte) 4));
        xb8Var2.setOnLongClickListener(new v0(this, ujbVar, (byte) 4));
        qdb qdbVar = new qdb(context, uc8Var);
        this.y0 = qdbVar;
        qdbVar.setPadding(M, M, M, M);
        xb8Var2.addView(this.y0, j0f.e(40, 40, 3));
        xb8Var.addView(imageView2, j0f.e(40, 40, 3));
        x6f.b(xb8Var2, 0.3f, 5.0f);
        x6f.b(xb8Var, 0.3f, 5.0f);
        vlVar.A1 = true;
        vlVar.p0(dc8Var);
        st9 st9Var = new st9(10);
        this.s1 = st9Var;
        dc8Var.setOutlineProvider(st9Var);
        dc8Var.setClipToOutline(true);
        addView(dc8Var);
        tc8 tc8Var = new tc8(context, vc8Var);
        this.i1 = tc8Var;
        tc8Var.setOnClickListener(new View.OnClickListener(this) {
            public final wc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ujb ujbVar2 = ujbVar;
                wc8 wc8Var = this.b;
                switch (b) {
                    case 0:
                        if (wc8Var.I1.h()) {
                            ujbVar2.T();
                            if (!ujb.D1) {
                                kh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = wc8Var.s0;
                            if (!ujb.D1) {
                                i = 2131748057;
                            } else {
                                i = 2131743445;
                            }
                            b6Var.setContentDescription(ag6.M0(i, null));
                            return;
                        }
                        wc8Var.Z0(true);
                        return;
                    default:
                        long j = nic.h(wc8Var.w2).n;
                        long j2 = wc8Var.v1;
                        if (j == j2) {
                            Bundle j3 = wx6.j(1, "type");
                            j3.putLong("dialog_id", wc8Var.v1);
                            ujbVar2.L(new pq6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ujbVar2.L(ProfileActivity.Q2(j2));
                            return;
                        } else {
                            ujbVar2.L(bw1.ga(j2));
                            return;
                        }
                }
            }
        });
        dc8Var.addView(tc8Var, j0f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.I0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, j0f.r(40, 40, 5));
        linearLayout.addView(xb8Var, j0f.r(40, 40, 5));
        linearLayout.addView(xb8Var2, j0f.r(40, 40, 5));
        addView(linearLayout, j0f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.q0 = imageView3;
        imageView3.setImageDrawable(uc8Var.q);
        imageView3.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        imageView3.setBackground(lvb.f0(-1, 1, -1));
        imageView3.setContentDescription(ag6.M0(2131754834, null));
        dc8Var.addView(imageView3, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.r0 = imageView4;
        imageView4.setImageDrawable(uc8Var.r);
        imageView4.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        imageView4.setBackground(lvb.f0(-1, 1, -1));
        imageView4.setContentDescription(ag6.M0(2131754803, null));
        dc8Var.addView(imageView4, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new is7(ujbVar, (byte) 9));
        imageView3.setOnClickListener(new vh(this, w73Var, ujbVar, context, uc8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.s0 = b6Var;
        dc8Var.addView(b6Var, j0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.t0 = imageView5;
        imageView5.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.u0 = imageView6;
        imageView6.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        imageView6.setImageDrawable(uc8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        ghb ghbVar = new ghb(context);
        this.w0 = ghbVar;
        ghbVar.setOnClickListener(new eb8(this, (byte) 0));
        dc8Var.addView(ghbVar, j0f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final wc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ujb ujbVar2 = ujbVar;
                wc8 wc8Var = this.b;
                switch (b) {
                    case 0:
                        if (wc8Var.I1.h()) {
                            ujbVar2.T();
                            if (!ujb.D1) {
                                kh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = wc8Var.s0;
                            if (!ujb.D1) {
                                i = 2131748057;
                            } else {
                                i = 2131743445;
                            }
                            b6Var2.setContentDescription(ag6.M0(i, null));
                            return;
                        }
                        wc8Var.Z0(true);
                        return;
                    default:
                        long j = nic.h(wc8Var.w2).n;
                        long j2 = wc8Var.v1;
                        if (j == j2) {
                            Bundle j3 = wx6.j(1, "type");
                            j3.putLong("dialog_id", wc8Var.v1);
                            ujbVar2.L(new pq6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            ujbVar2.L(ProfileActivity.Q2(j2));
                            return;
                        } else {
                            ujbVar2.L(bw1.ga(j2));
                            return;
                        }
                }
            }
        });
        this.j1 = new nfb(this, uc8Var);
        dc8Var.addView(hc8Var, j0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.G0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        kb8 kb8Var = new kb8(this, context, ujbVar, ujbVar.w, view, frameLayout, ujbVar);
        this.F0 = kb8Var;
        dc8Var.addView(view, j0f.e(-1, 200, 87));
        dc8Var.addView(kb8Var, j0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        dc8Var.addView(frameLayout, j0f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = pl.M(20.0f);
        int o = mo2.o(-1, 100);
        b6Var.setBackground(lvb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = pl.M(20.0f);
        int o2 = mo2.o(-1, 100);
        imageView3.setBackground(lvb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = pl.M(20.0f);
        int o3 = mo2.o(-1, 100);
        imageView4.setBackground(lvb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = pl.M(20.0f);
        int o4 = mo2.o(-1, 100);
        imageView.setBackground(lvb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = pl.M(20.0f);
        int o5 = mo2.o(-1, 100);
        xb8Var2.setBackground(lvb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = pl.M(20.0f);
        int o6 = mo2.o(-1, 100);
        xb8Var.setBackground(lvb.i0(M7, M7, M7, M7, 0, o6, o6));
        vtb vtbVar = hc8Var.W;
        View m = vtbVar.m(context);
        pl.D2(m);
        addView(m);
        vtbVar.D = new us1(this, (byte) 2);
        vtbVar.Q(this);
    }

    public static void S0(ldb ldbVar, ImageReceiver imageReceiver, String str) {
        if (ldbVar.s) {
            imageReceiver.Y(null, null, lr5.g(ldbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(lr5.g(ldbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.w2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.I2.c;
        zaa zaaVar = this.D0.x;
        if (zaaVar == null) {
            f = 0.0f;
        } else {
            f = zaaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        ujb ujbVar;
        if (!this.I1.f || (ujbVar = this.D0) == null || ujbVar.B0 == null || x0(true)) {
            return 0L;
        }
        return ujbVar.B0.m();
    }

    public final boolean A0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.A0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean B0(View view, MotionEvent motionEvent) {
        float x = getX();
        dc8 dc8Var = this.W0;
        float x2 = view.getX() + dc8Var.getX() + x;
        float y = view.getY() + dc8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        fdb fdbVar;
        ujb ujbVar = this.D0;
        if (ujbVar != null && (fdbVar = ujbVar.O0) != null && fdbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        TLRPC.User X1;
        if (C0() && (X1 = kh7.s1(this.w2).X1(Long.valueOf(this.D0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean E0();

    public final void F0(ValueAnimator valueAnimator) {
        float f;
        this.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-pl.M(8.0f)) * this.X3;
        tc8 tc8Var = this.i1;
        tc8Var.setTranslationY(f2);
        tc8Var.setAlpha(1.0f - this.X3);
        float f3 = (-pl.M(8.0f)) * this.X3;
        ImageView imageView = this.q0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.X3);
        float f4 = (-pl.M(8.0f)) * this.X3;
        ImageView imageView2 = this.r0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.X3);
        float f5 = (-pl.M(8.0f)) * this.X3;
        b6 b6Var = this.s0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.X3) * this.Y2);
        xb8 xb8Var = this.Q1;
        if (xb8Var != null) {
            xb8Var.setTranslationY(pl.M(8.0f) * this.X3);
            this.Q1.setAlpha(1.0f - this.X3);
        }
        ghb ghbVar = this.w0;
        if (ghbVar != null) {
            ghbVar.setTranslationY((-pl.M(8.0f)) * this.X3);
            ghbVar.setAlpha(1.0f - this.X3);
        }
        this.E0.setAlpha(1.0f - this.X3);
        sc8 sc8Var = this.K1;
        if (sc8Var == null) {
            f = 0.0f;
        } else {
            f = ((ljb) sc8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        xb8 xb8Var2 = this.x0;
        if (xb8Var2 != null) {
            xb8Var2.setAlpha((1.0f - this.X3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.H0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.X3) * (1.0f - f) * hideInterfaceAlpha);
        }
        xb8 xb8Var3 = this.J0;
        if (xb8Var3 != null) {
            xb8Var3.setAlpha((1.0f - this.X3) * (1.0f - f) * hideInterfaceAlpha);
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.setAlpha(1.0f - this.X3);
            invalidate();
        }
        this.W0.invalidate();
    }

    public final void G0(nb9 nb9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && nb9Var == null) {
            d0();
            this.M1.i0(this.v1, vc8Var.a, null);
        } else if (nb9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(this.w2).r.get("❤");
            if (tL_availableReaction != null) {
                this.j3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = jb9.a();
                lr5 b = lr5.b(document);
                ImageReceiver imageReceiver = this.f3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.k3 = true;
                this.M1.i0(this.v1, vc8Var.a, nb9.c(tL_availableReaction));
            }
        } else {
            d0();
            this.M1.i0(this.v1, vc8Var.a, nb9Var);
        }
        TL_stories.StoryItem storyItem2 = vc8Var.a;
        xb8 xb8Var = this.x0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.y0.setReaction(nb9.d(reaction));
            xb8Var.setContentDescription(ag6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.y0.setReaction(null);
            xb8Var.setContentDescription(ag6.M0(2131754846, null));
            z2 = false;
        }
        if (this.x1 && z) {
            TL_stories.StoryItem storyItem3 = vc8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = vc8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = vc8Var.a;
        qb9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        k1(true);
    }

    public final void H0() {
        ie6 ie6Var;
        boolean z;
        if (this.H3 == null) {
            ujb ujbVar = this.D0;
            if (ujbVar != null && (ie6Var = ujbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ie6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = kh7.s1(this.w2).L1(this.v1, true);
            this.H3 = L1;
            pb8 pb8Var = this.V1;
            if (pb8Var != null && L1 != null) {
                pb8Var.F2(true);
            }
        }
    }

    public final boolean I0() {
        pb8 pb8Var = this.V1;
        if (pb8Var == null) {
            return false;
        }
        boolean z = pb8Var.o3;
        if (z) {
            pb8Var.g2();
        }
        pl.f3(new db8(this, (byte) 5), 300L);
        return z;
    }

    public final void J0() {
        long j;
        jb8 jb8Var;
        ly0 ly0Var;
        int i;
        long j2;
        kh7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.V1.getTextWithEntities();
        long e = nic.h(this.w2).e();
        TLRPC.Peer l = this.D0.B0.l();
        if (l != null) {
            e = uh3.n(l);
        }
        Context context = getContext();
        int i2 = this.w2;
        String r = uh3.r(i2, this.v1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.E3;
        jb8 jb8Var2 = new jb8(this, (byte) 0);
        w73 w73Var = new w73();
        ly0 ly0Var2 = new ly0(1, (hvb) w73Var, context, false);
        ly0Var2.F();
        ly0Var2.u0 = false;
        LinearLayout i3 = io9.i(context, 1);
        ly0Var2.N = i3;
        int[] iArr = kh7.s1(i2).W3;
        CharSequence j0 = e97.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            jb8Var = jb8Var2;
            ly0Var = ly0Var2;
            i = ((pm[]) spannable.getSpans(0, j0.length(), pm.class)).length + ((rx3[]) spannable.getSpans(0, j0.length(), rx3.class)).length;
        } else {
            j = j3;
            jb8Var = jb8Var2;
            ly0Var = ly0Var2;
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
        View b61Var = new b61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        td6 td6Var = new td6(i2, context, true);
        LinearLayout i7 = io9.i(context, 0);
        hd hdVar = new hd(context, ag6.M0(2131748557, null), w73Var);
        i7.addView(hdVar, j0f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        hd hdVar2 = new hd(context, ag6.M0(2131748558, null), w73Var);
        i7.addView(hdVar2, j0f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        hd hdVar3 = new hd(context, ag6.M0(2131748559, null), w73Var);
        i7.addView(hdVar3, j0f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        gk5 gk5Var = new gk5(context, w73Var, r6);
        jb8 jb8Var3 = jb8Var;
        fkc[] fkcVarArr = {new fk5(jArr, b61Var, new no2[1], obj, td6Var, i2, hdVar, hdVar2, hdVar3, gk5Var, new boolean[]{true}, (byte) 0)};
        td6Var.set(obj);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = kh7.s1(i2).n4.W2.f();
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
        if (arrayList.isEmpty() || ((Integer) a10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        gk5Var.f0 = iArr5;
        gk5Var.setValue((int) jArr[0]);
        i3.addView(gk5Var, j0f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        fkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, j0f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = lvb.j5;
        TextView b = n8f.b(context, 20.0f, i12, true, w73Var);
        io9.p(b, 17, null, 2131748554);
        i3.addView(b, j0f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = n8f.b(context, 14.0f, i12, false, w73Var);
        b2.setGravity(17);
        io9.q(null, null, 2131748555, new Object[]{r}, b2);
        i3.addView(b2, j0f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(td6Var, j0f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(b61Var, j0f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ly0Var.show();
        b61Var.setOnClickListener(new d05(jb8Var3, jArr, ly0Var, (byte) 4));
    }

    public final void K0() {
        vc8 vc8Var = this.I1;
        if (vc8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = vc8Var.a.id;
        tL_stories_exportStoryLink.peer = kh7.s1(this.w2).j1(this.v1);
        ConnectionsManager.getInstance(this.w2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void L0() {
        if (this.V1 == null) {
            return;
        }
        l0();
        this.C2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.C2.X0(-1, true);
        e51 e51Var = this.C2;
        e51Var.a1 = this.v1;
        e51Var.v0();
        this.C2.j0().setText(this.V1.getFieldText());
        ((ljb) this.K1).h(this.C2);
    }

    public final void M0() {
        Bundle bundle = new Bundle();
        long j = this.v1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = kh7.s1(this.w2).S0(this.v1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.D0.L(new bw1(bundle));
    }

    public final void N0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.N0(long):void");
    }

    public final void O0() {
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if ((storyItem == null && vc8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = vc8Var.f();
        boolean z = vc8Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
            return;
        }
        X0();
    }

    public final void P0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.P0(android.net.Uri):void");
    }

    public final void Q0(long j, boolean z) {
        int i;
        int i2;
        vc8 vc8Var;
        if (this.E1 != z) {
            this.E1 = z;
            x89 x89Var = this.t0;
            int i3 = 0;
            if (z) {
                if (this.D0.a && Build.VERSION.SDK_INT < 33) {
                    ujb ujbVar = ((ljb) this.K1).d;
                    ujbVar.l1 = true;
                    ujbVar.U();
                    k97 k97Var = this.P3;
                    pl.r(k97Var);
                    pl.f3(k97Var, 100L);
                }
                N0(j);
                f1();
                x89Var.setAnimation(this.r1.u);
                this.E1 = true;
                this.i1.a.getImageReceiver().v0(true, true);
                if (this.I1.a != null) {
                    ef4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + vc8Var.a.id + " " + vc8Var.d());
                }
            } else {
                h0();
                x89Var.a();
                this.f1 = null;
                this.F2 = false;
                this.I2.e(true, 0.0f);
                this.W0.invalidate();
                invalidate();
                i0();
                ujb ujbVar2 = ((ljb) this.K1).d;
                ujbVar2.I0 = false;
                ujbVar2.U();
            }
            if (this.E1) {
                i = 3;
            } else {
                i = 2;
            }
            this.Y0.T(i);
            if (this.E1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.Z0.T(i2);
            if (this.E1) {
                i3 = 2;
            }
            this.a1.T(i3);
            if (this.w1 || this.x1) {
                mdb mdbVar = this.M1;
                long j2 = this.v1;
                boolean z2 = this.E1;
                lm6 lm6Var = mdbVar.m;
                yqc yqcVar = (yqc) lm6Var.f(j2);
                if (yqcVar == null) {
                    yqcVar = new yqc(mdbVar.a, j2, mdbVar);
                    lm6Var.k(j2, yqcVar);
                }
                yqcVar.b(z2);
            }
        }
    }

    public final void R0(int i, long j) {
        if (this.v1 != j) {
            vc8 vc8Var = this.I1;
            vc8Var.b = null;
            vc8Var.a = null;
        }
        this.v1 = j;
        this.t1 = null;
        g0(i);
        TL_stories.PeerStories peerStories = this.D0.Q0;
        mdb mdbVar = this.M1;
        boolean z = true;
        if (peerStories != null) {
            mdbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = mdbVar.x(j);
        if (x == null) {
            x = mdbVar.y(j);
        } else {
            z = false;
        }
        mdbVar.U(x, z);
    }

    public final void T0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.F3 && this.G3 == z2) {
            return;
        }
        this.F3 = j;
        this.G3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tc8 tc8Var = this.i1;
        if (i >= 0) {
            if (this.w1 && !z2) {
                tc8Var.b.l(ag6.M0(2131745313, null), false);
                tc8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = kh7.s1(this.w2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232825).mutate();
                mutate.setAlpha(255);
                qo2 qo2Var = new qo2(mutate, null);
                qo2Var.x = true;
                int M = pl.M(16.0f);
                int M2 = pl.M(16.0f);
                qo2Var.h = M;
                qo2Var.n = M2;
                tc8Var.b.i(qo2Var);
            } else {
                tc8Var.b.i(null);
            }
            if (X1 != null) {
                tc8Var.b.l(ux3.m(pl.C2(ix2.p(X1)), tc8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            tc8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-j));
        dg0 dg0Var = tc8Var.b;
        dg0 dg0Var2 = tc8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        dg0Var.l(pl.C2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232825).mutate();
            mutate2.setAlpha(255);
            qo2 qo2Var2 = new qo2(mutate2, null);
            qo2Var2.x = true;
            int M3 = pl.M(16.0f);
            int M4 = pl.M(16.0f);
            qo2Var2.h = M3;
            qo2Var2.n = M4;
            dg0Var2.i(qo2Var2);
            return;
        }
        dg0Var2.i(null);
    }

    public final void U0(float f, float f2, y9a y9aVar) {
        this.g1 = f;
        this.u3 = 1.0f / f2;
        if (this.f1 != y9aVar) {
            this.f1 = y9aVar;
            if (y9aVar != null) {
                ImageReceiver imageReceiver = y9aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    vl vlVar = this.Y0;
                    vlVar.d0 = null;
                    vlVar.a1.setShader(null);
                    vlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        vc8 vc8Var = this.I1;
        if (vc8Var.a != null) {
            ujb ujbVar = this.D0;
            if (ujbVar.f != null) {
                String b = vc8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    ov0 ov0Var = new ov0(this.v0, (byte) 5);
                    if (this.x1) {
                        chat = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                    }
                    if (kh7.s1(this.w2).l5() && ((!this.x1 && !bjc.C(this.v1)) || ne2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vb8 vb8Var = new vb8(this, ujbVar.f.getContext(), b, b, z2, ov0Var);
                    this.T2 = vb8Var;
                    vb8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = vc8Var.a;
                    storyItem.dialogId = this.v1;
                    vb8Var.w2 = storyItem;
                    vb8Var.j2 = new qj4(this, (byte) 23);
                    ((ljb) this.K1).h(vb8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
            }
        }
    }

    public final void W0() {
        dc8 dc8Var = this.W0;
        w73 w73Var = this.v0;
        new c41(dc8Var, w73Var).t(ag6.M0(2131743429, null), w73Var).j();
    }

    public final void X0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = ag6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        qdVar.U = ag6.M0(2131746892, null);
        ((ljb) this.K1).h(qdVar);
    }

    public final void Y0(boolean z) {
        if (this.m3 != z) {
            vc8 vc8Var = this.I1;
            if (vc8Var.a != null) {
                this.m3 = z;
                if (z) {
                    this.l3.setVisibility(0);
                }
                this.l3.setStoryItem(vc8Var.a);
                ujb ujbVar = ((ljb) this.K1).d;
                ujbVar.p1 = z;
                ujbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.n3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.l3.setTransitionProgress(this.n3);
                    ofFloat.addUpdateListener(new hb8(this, (byte) 1));
                    ofFloat.addListener(new mb8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(j63.g);
                    ofFloat.start();
                    return;
                }
                if (this.l3.getReactionsWindow() != null) {
                    this.l3.getReactionsWindow().e();
                }
                this.l3.animate().alpha(0.0f).setDuration(150L).setListener(new nb8(this, (byte) 0)).start();
            }
        }
    }

    public final void Z0(boolean z) {
        int i;
        if (this.A0 == null) {
            ok5 ok5Var = new ok5(getContext(), 1);
            ok5Var.o(1.0f, -56.0f);
            this.A0 = ok5Var;
            ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
            this.W0.addView(this.A0, j0f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ok5 ok5Var2 = this.A0;
        if (z) {
            i = 2131744202;
        } else {
            i = 2131744052;
        }
        ok5Var2.u(ag6.M0(i, null));
        this.A0.w();
    }

    public final void a1() {
        String str;
        u31 K;
        if (this.A1) {
            return;
        }
        if (this.y1) {
            if (this.C3 != null && this.D3 != null) {
                u86.i1(new pv0(this, (byte) 9), this.C3, this.D3, this.v1, true);
                return;
            }
            ujb ujbVar = this.D0;
            if (ujbVar != null) {
                ujbVar.k1 = true;
                ujbVar.U();
            }
            kh7.s1(this.w2).G0().a(this.v1, new jb8(this, (byte) 1));
            return;
        }
        pb8 pb8Var = this.V1;
        int i = -this.l1;
        this.l1 = i;
        pl.C3(i, pb8Var, null);
        wx0.APP_ERROR.a();
        if (this.v1 >= 0) {
            str = bjc.r(kh7.s1(this.w2).X1(Long.valueOf(this.v1)));
        } else {
            str = "";
        }
        boolean N3 = kh7.s1(this.w2).N3();
        w73 w73Var = this.v0;
        dc8 dc8Var = this.W0;
        if (N3) {
            K = new c41(dc8Var, w73Var).Q(2131624213, 36, pl.U2(ag6.a0(null, null, 2131743354, str)));
        } else {
            K = new c41(dc8Var, w73Var).K(2131624213, pl.U2(ag6.a0(null, null, 2131743354, str)), ag6.M0(2131743355, null), new db8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean b1(boolean z) {
        if (this.D0.R0) {
            z = !z;
        }
        int i = this.D1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.D1++;
                e1(false);
                return true;
            }
        } else if (i > 0) {
            this.D1 = i - 1;
            e1(false);
            return true;
        }
        return false;
    }

    public final void c0(boolean z) {
        wc8 currentPeerView;
        r rVar = this.D2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.v1;
        TL_stories.StoryItem storyItem = this.I1.a;
        ujb ujbVar = this.D0;
        ujbVar.getClass();
        if (j != 0 && storyItem != null) {
            ujb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.c3 = true;
        kjb kjbVar = ujbVar.o0;
        if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
            currentPeerView.k0();
        }
        if (z) {
            u31 J = new c41(this.W0, this.v0).J(2131624029, ag6.M0(2131748226, null), ag6.M0(2131743145, null), 5000, false, new db8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        kh7.s1(this.w2).r0(this.v1, 0, null);
    }

    public final void c1(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.w2;
        if (i > 0) {
            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        pl.f3(new tt0(this, kh7.s1(this.w2), j, !z, str, user), 200L);
    }

    public final void d0() {
        qdb qdbVar = this.y0;
        qdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dl(qdbVar, (byte) 1)).setDuration(150L).start();
        int M = pl.M(8.0f);
        qdb qdbVar2 = new qdb(getContext(), this.r1);
        this.y0 = qdbVar2;
        qdbVar2.setPadding(M, M, M, M);
        this.y0.setAlpha(0.0f);
        this.y0.setScaleX(0.8f);
        this.y0.setScaleY(0.8f);
        this.y0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.x0.addView(this.y0, j0f.e(40, 40, 3));
        this.k3 = false;
    }

    public final void d1() {
        if (!kh7.s1(this.w2).l5()) {
            return;
        }
        File f = this.I1.f();
        if (f != null && f.exists()) {
            vb8 vb8Var = this.T2;
            if (vb8Var != null) {
                vb8Var.dismiss();
            }
            pl.f3(new db8(this, (byte) 8), 120L);
            return;
        }
        X0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        ie6 ie6Var;
        boolean z;
        int i3 = rt7.A5;
        long j = 0;
        ujb ujbVar = this.D0;
        boolean z2 = false;
        if (i != i3 && (i != rt7.C5 || ujbVar.O0 != objArr[0])) {
            if (i == rt7.p3) {
                e1(false);
                return;
            } else if (i == rt7.n4) {
                this.E0.b0.invalidate();
                return;
            } else if (i == rt7.I5) {
                j0(true);
                return;
            } else if (i == rt7.e3) {
                ky n = kh7.s1(this.w2).O1().n();
                if (n != null && n.a(this.w2, 1) && this.K1 != null) {
                    pv0 pv0Var = new pv0(this, (byte) 9);
                    Context X = pl.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((ljb) this.K1).h(new u86(n.b(), this.w2, null, X, pv0Var));
                    return;
                }
                return;
            } else if (i == rt7.l3) {
                TL_account.RequirementToContact P2 = kh7.s1(this.w2).P2(this.v1);
                if (this.v1 >= 0 && !nic.h(this.w2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.z1 != z || this.B1 != uh3.j(P2)) {
                    this.z1 = z;
                    this.B1 = uh3.j(P2);
                    e1(false);
                    j0(true);
                    return;
                }
                return;
            } else if (i == rt7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.v1 == (-((TLRPC.ChatFull) obj).id)) {
                    e1(false);
                    return;
                }
                return;
            } else if (i == rt7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (ujbVar != null && (ie6Var = ujbVar.B0) != null && ie6Var.j() == longValue) {
                    e1(false);
                    pb8 pb8Var = this.V1;
                    if (pb8Var != null) {
                        pb8Var.Q(true);
                        this.V1.F2(true);
                        j0(true);
                    }
                    kb8 kb8Var = this.F0;
                    if (kb8Var != null) {
                        ie6 ie6Var2 = kb8Var.Q;
                        if (ie6Var2 != null) {
                            j = ie6Var2.m();
                        }
                        if (kb8Var.I != j) {
                            kb8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == rt7.E && ((Boolean) objArr[2]).booleanValue()) {
                H0();
                return;
            } else {
                return;
            }
        }
        sc8 sc8Var = this.K1;
        if (sc8Var == null || !((ljb) sc8Var).d.H0) {
            if (this.E1) {
                j1();
                if (this.u1 == 0) {
                    if (!this.y2) {
                        this.y2 = true;
                        ((ljb) this.K1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.D1;
                ArrayList arrayList = this.p1;
                int size = arrayList.size();
                ArrayList arrayList2 = this.q1;
                if (i4 >= arrayList2.size() + size) {
                    this.D1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                e1(false);
                if (this.w1 || this.x1) {
                    k1(true);
                }
            }
            TL_stories.PeerStories peerStories = ujbVar.Q0;
            if (peerStories != null) {
                this.M1.U(peerStories, true);
            } else {
                long j2 = this.v1;
                if (j2 != 0) {
                    mdb mdbVar = this.M1;
                    TL_stories.PeerStories x = mdbVar.x(j2);
                    if (x == null) {
                        x = mdbVar.y(j2);
                        z2 = true;
                    }
                    mdbVar.U(x, z2);
                }
            }
            b8 b8Var = this.m1;
            if (b8Var != null) {
                ViewPropertyAnimator animate = b8Var.animate();
                if (this.M1.L(this.v1) && this.I1.e && !tla.b()) {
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
        tx1 tx1Var;
        Canvas canvas2;
        un unVar;
        un unVar2;
        l1();
        if (this.x1 && (unVar2 = this.K0) != null) {
            unVar2.setBounds(0, 0, getMeasuredWidth(), pl.M(40.0f));
        }
        if (this.x1 && (unVar = this.L0) != null) {
            unVar.setBounds(0, 0, getMeasuredWidth(), pl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.o3;
        LinearLayout linearLayout = this.I0;
        xb8 xb8Var = this.x0;
        if (z) {
            float measuredWidth = (xb8Var.getMeasuredWidth() / 2.0f) + xb8Var.getX() + linearLayout.getX();
            float measuredHeight = (xb8Var.getMeasuredHeight() / 2.0f) + xb8Var.getY() + linearLayout.getY();
            int M = pl.M(24.0f);
            float f = M / 2.0f;
            float T1 = pl.T1(this.q3, measuredWidth - f, j63.g.getInterpolation(this.p3));
            float T12 = pl.T1(this.r3, measuredHeight - f, this.p3);
            int W1 = pl.W1(this.p3, this.s3, M);
            if (this.j3) {
                em emVar = this.i3;
                if (emVar != null) {
                    float f2 = W1;
                    emVar.setBounds((int) T1, (int) T12, (int) (T1 + f2), (int) (T12 + f2));
                    this.i3.draw(canvas);
                }
            } else {
                float f3 = W1;
                ImageReceiver imageReceiver = this.h3;
                imageReceiver.i0(T1, T12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.k3) {
            float measuredWidth2 = (xb8Var.getMeasuredWidth() / 2.0f) + xb8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (xb8Var.getMeasuredHeight() / 2.0f) + xb8Var.getY() + linearLayout.getY();
            int M2 = pl.M(120.0f);
            if (!this.j3) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.f3;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.k3 = false;
                }
            } else {
                gm gmVar = this.g3;
                if (gmVar != null) {
                    float f8 = M2 / 2.0f;
                    gmVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.g3.b(canvas);
                    if (this.g3.c()) {
                        this.g3.d(this);
                        this.g3 = null;
                        this.k3 = false;
                    }
                } else {
                    this.k3 = false;
                }
            }
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            tx1 tx1Var2 = pb8Var.n2;
            tx1 tx1Var3 = pb8Var.o2;
            if (pb8Var.getAlpha() != 0.0f && (tx1Var = pb8Var.f1) != null && tx1Var.getParent() != null && pb8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(pb8Var.f1.getX() + tx1Var2.getX() + tx1Var3.getX() + pb8Var.getX(), pb8Var.f1.getY() + tx1Var2.getY() + tx1Var3.getY() + pb8Var.getY());
                if (pb8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, pb8Var.getMeasuredWidth(), pb8Var.getMeasuredHeight(), (int) (pb8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                pb8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        za9 za9Var;
        za9 za9Var2;
        k35 k35Var;
        float M;
        float f;
        if (view == this.X2) {
            canvas.save();
            canvas.clipRect(0.0f, this.X2.getY(), getMeasuredWidth(), this.X2.getY() + this.X2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        pb8 pb8Var = this.V1;
        Paint paint = this.h2;
        xb8 xb8Var = this.x0;
        uc8 uc8Var = this.r1;
        if (view == pb8Var) {
            float f2 = this.k2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            vc8 vc8Var = this.I1;
            if (i > 0 && !vc8Var.f) {
                uc8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uc8Var.l);
            }
            RectF rectF = uc8Var.h;
            RectF rectF2 = uc8Var.i;
            RectF rectF3 = uc8Var.j;
            rectF.set(this.V1.getX(), this.V1.getY() + this.V1.getAnimatedTop() + pl.M(1.33f), this.V1.getX() + this.V1.getMeasuredWidth(), this.V1.getY() + this.V1.getMeasuredHeight());
            float M2 = pl.M(40.0f);
            if (!vc8Var.f) {
                if (this.M2) {
                    M2 += pl.M(46.0f);
                }
                if (this.N2 && this.x1) {
                    M2 += pl.M(46.0f);
                }
                if (xb8Var != null && xb8Var.getVisibility() == 0) {
                    M2 = (M2 - pl.M(40.0f)) + xb8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = pl.M(46.0f);
                M2 = pl.M(46.0f);
                go7 go7Var = this.U1;
                if (go7Var != null && go7Var.getVisibility() == 0) {
                    M2 += pl.M(46.0f);
                }
            }
            rectF2.set(pl.M(10.0f) + M, ((this.V1.getY() + this.V1.getMeasuredHeight()) - pl.M(5.0f)) - pl.M(38.0f), (getMeasuredWidth() - pl.M(10.0f)) - M2, (this.V1.getY() + this.V1.getMeasuredHeight()) - pl.M(5.0f));
            this.V1.setTranslationX((1.0f - this.k2) * M);
            if (this.V1.getMeasuredHeight() > pl.M(50.0f)) {
                f = ((1.0f - this.k2) * (this.V1.getMeasuredHeight() - pl.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.V1.getEditField().setTranslationY(tg4.A(1.0f, this.k2, -pl.M(2.0f), f));
            float M3 = pl.M(50.0f) / 2.0f;
            pl.X1(this.k2, rectF2, uc8Var.h, rectF3);
            hm0 hm0Var = this.f2;
            if (hm0Var != null) {
                hm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                hm0Var.s(M3);
                hm0Var.setAlpha((int) ((1.0f - this.X3) * (1.0f - this.l2) * 255.0f * getHideInterfaceAlpha()));
                hm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.k2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (pb8Var != null && pb8Var.U0(view)) {
            float M4 = pl.M(30.0f);
            RectF rectF4 = uc8Var.k;
            RectF rectF5 = uc8Var.k;
            rectF4.set(0.0f, view.getY() + pl.M(1.0f), getWidth(), pl.M(20.0f) + getHeight());
            this.U3.rewind();
            this.U3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.U3);
            hm0 hm0Var2 = this.g2;
            if (hm0Var2 != null) {
                hm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                hm0Var2.t(M4, M4, M4, M4);
                hm0Var2.setAlpha(255);
                hm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.Z1 && this.V1 != null) {
                view.setTranslationY(((this.V1.getY() + this.V1.getAnimatedTop()) + (-za9Var.getMeasuredHeight())) - pl.M(18.0f));
            } else {
                if (view == this.l3) {
                    view.setTranslationY((this.I0.getY() + (xb8Var.getY() + (-(za9Var2.getMeasuredHeight() - this.l3.getPaddingBottom())))) - pl.M(18.0f));
                } else {
                    dc8 dc8Var = this.W0;
                    if (view == dc8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k35Var = this.A3) != null && !k35Var.r) {
                        RecordingCanvas i2 = k35Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(mo2.f(0.2f, -16777216, -1));
                        i2.translate(dc8Var.getX(), dc8Var.getY());
                        view.draw(i2);
                        k35Var.j();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.W3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.X3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.W3 = ofFloat;
        ofFloat.addUpdateListener(new hb8(this, (byte) 2));
        this.W3.addListener(new mb8(this, z, (byte) 1));
        this.W3.setDuration(420L);
        this.W3.setInterpolator(j63.h);
        this.W3.start();
    }

    public final void e1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.e1(boolean):void");
    }

    public final void f0(Runnable runnable) {
        if (kh7.s1(this.w2).x2()) {
            i5.b(this.w2);
            return;
        }
        int i = tla.a0;
        if (i > 0 && this.e3) {
            int i2 = i - 1;
            tla.a0 = i2;
            tla.Q(i2);
            qd qdVar = new qd(0, this.v0, getContext());
            qdVar.setTitle(ag6.M0(2131744483, null));
            qdVar.m(ag6.M0(2131744484, null));
            String M0 = ag6.M0(2131746419, null);
            be beVar = new be(runnable, (byte) 15);
            qdVar.m0 = M0;
            qdVar.n0 = beVar;
            String M02 = ag6.M0(2131752562, null);
            ab8 ab8Var = new ab8((byte) 2);
            qdVar.o0 = M02;
            qdVar.p0 = ab8Var;
            qdVar.show();
            return;
        }
        runnable.run();
    }

    public final void f1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.f1():void");
    }

    public final void g0(int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.y2 = false;
        this.P2 = true;
        this.v3 = false;
        this.x1 = false;
        this.y1 = false;
        long j = this.v1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tc8 tc8Var = this.i1;
        pc0 pc0Var = this.h1;
        if (i4 >= 0) {
            if (j == nic.h(this.w2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.w1 = z5;
            TLRPC.User X1 = kh7.s1(this.w2).X1(Long.valueOf(this.v1));
            TL_account.RequirementToContact P2 = kh7.s1(this.w2).P2(this.v1);
            if (!nic.h(this.w2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.z1 = z6;
            this.B1 = uh3.j(P2);
            pc0Var.q(X1);
            tc8Var.a.getImageReceiver().U(X1, pc0Var, null);
            T0(this.v1, true, false);
        } else {
            this.w1 = false;
            this.x1 = true;
            if (!this.M1.g(j)) {
                boolean z7 = e21.a;
            } else {
                this.v3 = true;
            }
            TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
            boolean V = ne2.V(M0);
            this.y1 = !V;
            if (!V && kh7.s1(this.w2).N0(-this.v1) == null) {
                ak7.a0(this.w2).F0(-this.v1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.y1 && !ne2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.z1 = z;
            this.B1 = kh7.s1(this.w2).M1(this.v1);
            pc0Var.p(M0);
            tc8Var.a.getImageReceiver().U(M0, pc0Var, null);
            T0(this.v1, true, false);
        }
        if (this.E1 && (this.w1 || this.x1)) {
            mdb mdbVar = this.M1;
            long j2 = this.v1;
            lm6 lm6Var = mdbVar.m;
            yqc yqcVar = (yqc) lm6Var.f(j2);
            if (yqcVar == null) {
                yqcVar = new yqc(mdbVar.a, j2, mdbVar);
                lm6Var.k(j2, yqcVar);
            }
            yqcVar.b(true);
        }
        j1();
        this.D1 = i;
        if (i < 0) {
            this.D1 = 0;
        }
        this.Q0 = 0L;
        this.S0 = false;
        this.C3 = null;
        this.D3 = null;
        boolean z8 = this.x1;
        dc8 dc8Var = this.W0;
        ujb ujbVar = this.D0;
        int i5 = 8;
        vc8 vc8Var = this.I1;
        if (z8) {
            t0();
            if (this.V1 == null && (this.y1 || vc8Var.f)) {
                n0();
            }
            if (this.V1 != null) {
                TLRPC.Chat M02 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                pb8 pb8Var = this.V1;
                if (vc8Var.f || (!C0() && this.y1 && (ne2.q(M02) || ne2.s0(M02)))) {
                    i5 = 0;
                }
                pb8Var.setVisibility(i5);
                pb8 pb8Var2 = this.V1;
                boolean z9 = vc8Var.f;
                x0(true);
                pb8Var2.T1(z9);
                pb8 pb8Var3 = this.V1;
                if (vc8Var.f && !x0(true) && (this.p2 || this.V1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pb8Var3.a2(z4, true);
                bw3 editField = this.V1.getEditField();
                long j3 = this.v1;
                TL_stories.StoryItem storyItem = vc8Var.a;
                ujbVar.getClass();
                editField.setText(ujb.y(j3, storyItem));
                this.V1.L1(this.w2, this.v1);
                this.V1.A2(M02, null);
            }
            un unVar = this.K0;
            w73 w73Var = this.v0;
            if (unVar == null) {
                un unVar2 = new un(false, false, false);
                this.K0 = unVar2;
                xb8 xb8Var = this.x0;
                unVar2.setCallback(xb8Var);
                this.K0.u(w73Var.i(lvb.G6));
                this.K0.w(pl.M(14.0f));
                this.M0 = new um(xb8Var);
            }
            xb8 xb8Var2 = this.J0;
            if (xb8Var2 != null && this.L0 == null) {
                un unVar3 = new un(false, false, false);
                this.L0 = unVar3;
                unVar3.setCallback(xb8Var2);
                this.L0.u(w73Var.i(lvb.G6));
                this.L0.w(pl.M(14.0f));
                this.N0 = new um(xb8Var2);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            this.u1 = getStoriesCount();
            dc8Var.invalidate();
            invalidate();
        } else if (this.w1) {
            t0();
            boolean z10 = vc8Var.f;
            xb8 xb8Var3 = this.Q1;
            if (z10) {
                xb8Var3.setVisibility(8);
                if (this.V1 == null) {
                    n0();
                }
                this.V1.setVisibility(0);
            } else {
                xb8Var3.setVisibility(0);
                pb8 pb8Var4 = this.V1;
                if (pb8Var4 != null) {
                    pb8Var4.setVisibility(8);
                }
            }
            pb8 pb8Var5 = this.V1;
            if (pb8Var5 != null) {
                boolean z11 = vc8Var.f;
                x0(true);
                pb8Var5.T1(z11);
                pb8 pb8Var6 = this.V1;
                if (vc8Var.f && !x0(true) && (this.p2 || this.V1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pb8Var6.a2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.t1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ujbVar.P0));
                    if (indexOf < 0 && !this.t1.isEmpty()) {
                        if (ujbVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ujbVar.P0 < ((Integer) a10.g(1, this.t1)).intValue()) {
                            indexOf = this.t1.size() - 1;
                        }
                    }
                    this.D1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.q1.isEmpty();
                    ArrayList arrayList2 = this.p1;
                    if (!isEmpty) {
                        this.D1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.M1.f.get(this.v1)) {
                                this.D1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            e1(false);
            dc8Var.invalidate();
            invalidate();
        } else {
            if (this.V1 == null) {
                n0();
            }
            if (this.z1 && this.a2 == null) {
                r0();
            }
            if (this.a2 != null) {
                if (this.z1 || this.A1) {
                    g1();
                }
                LinearLayout linearLayout = this.a2;
                if ((this.z1 && !vc8Var.f) || this.A1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            mfb mfbVar = this.d2;
            if (mfbVar != null) {
                mfbVar.setVisibility(8);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            pb8 pb8Var7 = this.V1;
            if (pb8Var7 != null) {
                if (!C0() && !bjc.C(this.v1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                pb8Var7.setVisibility(i2);
                pb8 pb8Var8 = this.V1;
                boolean z12 = vc8Var.f;
                x0(true);
                pb8Var8.T1(z12);
                pb8 pb8Var9 = this.V1;
                if (vc8Var.f && !x0(true) && (this.p2 || this.V1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pb8Var9.a2(z2, true);
                bw3 editField2 = this.V1.getEditField();
                long j4 = this.v1;
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                ujbVar.getClass();
                editField2.setText(ujb.y(j4, storyItem2));
                this.V1.L1(this.w2, this.v1);
                TLRPC.UserFull Y1 = kh7.s1(this.w2).Y1(this.v1);
                if (Y1 != null) {
                    this.V1.A2(null, Y1);
                } else {
                    kh7.s1(this.w2).f3(kh7.s1(this.w2).X1(Long.valueOf(this.v1)), this.t2, false, null);
                }
            }
            this.u1 = getStoriesCount();
            xb8 xb8Var4 = this.Q1;
            if (xb8Var4 != null) {
                xb8Var4.setVisibility(8);
            }
            dc8Var.invalidate();
            invalidate();
        }
        j0(false);
    }

    public final void g1() {
        int i;
        boolean z = this.A1;
        TextView textView = this.b2;
        if (z) {
            if (textView != null) {
                textView.setText(ag6.M0(2131748566, null));
            }
            TextView textView2 = this.c2;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.y1) {
                i = 2131744260;
            } else {
                i = 2131744088;
            }
            textView.setText(ag6.M0(i, null));
        }
        TextView textView3 = this.c2;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.c2.setText(ag6.M0(2131744087, null));
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.t1;
    }

    public long getCurrentPeer() {
        return this.v1;
    }

    public int getListPosition() {
        return this.F1;
    }

    public Bitmap getPlayingBitmap() {
        dc8 dc8Var = this.W0;
        Bitmap createBitmap = Bitmap.createBitmap(dc8Var.getWidth(), dc8Var.getHeight(), Bitmap.Config.ARGB_8888);
        y0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.D1;
    }

    public mdb getStoriesController() {
        return kh7.s1(this.w2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.x2, this.p1.size()) + this.q1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.p1;
    }

    public final void h0() {
        hc8 hc8Var = this.E0;
        if (hc8Var.W.w()) {
            hc8Var.W.e(false);
        }
    }

    public final void h1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.t1;
        ujb ujbVar = this.D0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.q1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((ldb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ujbVar.P0) {
                        this.D1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.t1.indexOf(Integer.valueOf(ujbVar.P0));
            if (indexOf < 0 && !this.t1.isEmpty()) {
                if (ujbVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ujbVar.P0 < ((Integer) a10.g(1, this.t1)).intValue()) {
                    indexOf = this.t1.size() - 1;
                }
            }
            this.D1 = i + indexOf;
        } else {
            int i3 = ujbVar.e1.get(this.v1, -1);
            this.D1 = i3;
            if (i3 == -1 && !ujbVar.N0 && (peerStories = this.o1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.p1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.o1.max_read_id) {
                        this.D1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.D1 == -1) {
            this.D1 = 0;
        }
    }

    public final void i0() {
        if (this.E1) {
            ((ljb) this.K1).d.U();
        }
    }

    public final void i1(boolean z) {
        b8 b8Var = this.x3;
        if (b8Var != null && this.w3 != null && b8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(ujb.B1 - 0.2f) < 0.05f) {
                    this.x3.setSubtext(ag6.M0(2131743167, null));
                } else if (Math.abs(ujb.B1 - 0.5f) < 0.05f) {
                    this.x3.setSubtext(ag6.M0(2131743169, null));
                } else if (Math.abs(ujb.B1 - 1.0f) < 0.05f) {
                    this.x3.setSubtext(ag6.M0(2131743170, null));
                } else if (Math.abs(ujb.B1 - 1.5f) < 0.05f) {
                    this.x3.setSubtext(ag6.M0(2131743171, null));
                } else {
                    int i = (Math.abs(ujb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(ujb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    b8 b8Var2 = this.x3;
                    if (i < 0) {
                        b8Var2.setSubtext(ag6.M0(2131743168, null));
                    } else {
                        b8Var2.setSubtext(ag6.a0(null, null, 2131743172, ewa.a(ujb.B1).concat("x")));
                    }
                }
            }
            this.w3.E0(z, ujb.B1);
        }
    }

    public final void j0(boolean z) {
        int i;
        if (this.V1 != null && this.Z2 && this.U0) {
            db8 db8Var = this.I3;
            pl.r(db8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.M1.B;
            this.V1.Q(true);
            boolean z2 = this.z1;
            vc8 vc8Var = this.I1;
            if ((z2 && !vc8Var.f) || this.A1) {
                this.e3 = false;
                this.V1.setEnabled(false);
                this.V1.V1(" ", z);
            } else if (this.B1 > 0) {
                this.e3 = false;
                this.V1.setEnabled(true);
                this.V1.V1(t6b.T0(ag6.a0(null, null, 2131743522, ag6.E(this.B1, ','))), z);
            } else {
                if (!vc8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.w2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.e3 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.w2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = ag6.a0(null, null, 2131744486, String.format(locale, "%02d:%02d", 99, 99));
                        this.V1.setEnabled(true);
                        int i5 = ((((int) this.V1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.V1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.V1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.V1.getEditField().getMeasuredWidth() ? 0 : -1));
                        pb8 pb8Var = this.V1;
                        if (i5 >= 0) {
                            String a02 = ag6.a0(null, null, 2131744486, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            pb8Var.e = a02;
                            pb8Var.f = format;
                            pb8Var.w2(z);
                        } else {
                            pb8Var.V1(ag6.a0(null, null, 2131744487, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        pl.f3(db8Var, 1000L);
                        return;
                    }
                }
                this.e3 = false;
                this.V1.setEnabled(true);
                boolean z3 = vc8Var.f;
                pb8 pb8Var2 = this.V1;
                if (z3) {
                    long starsPrice = pb8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    pb8 pb8Var3 = this.V1;
                    if (i6 > 0) {
                        pb8Var3.V1(t6b.Z0(false, ag6.a0(null, null, 2131751961, ag6.E((int) starsPrice, ',')), this.V1.k7), z);
                        no2 no2Var = this.V1.k7[0];
                        if (no2Var != null) {
                            no2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    pb8Var3.V1(ag6.M0(2131751962, null), z);
                    return;
                }
                if (this.y1) {
                    i = 2131745922;
                } else {
                    i = 2131745927;
                }
                pb8Var2.V1(ag6.M0(i, null), z);
            }
        }
    }

    public final void j1() {
        TL_stories.PeerStories x;
        fdb fdbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.p1;
        arrayList.clear();
        ujb ujbVar = this.D0;
        if (ujbVar.N0) {
            if (!ujbVar.S0) {
                arrayList.add(ujbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.t1;
            int i = 0;
            ArrayList arrayList3 = this.q1;
            if (arrayList2 != null && (fdbVar = ujbVar.O0) != null) {
                if (fdbVar instanceof zcb) {
                    arrayList3.clear();
                    ArrayList E = kh7.s1(this.w2).O1().E(this.v1);
                    String str = ((zcb) ujbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            ldb ldbVar = (ldb) E.get(i2);
                            lfb lfbVar = ldbVar.c;
                            if (lfbVar != null && !lfbVar.g && TextUtils.equals(lfbVar.K0, str)) {
                                arrayList3.add(ldbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.t1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    e97 f = ujbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ujbVar.O0 != null) {
                while (i < ujbVar.O0.i.size()) {
                    arrayList.add(((e97) ujbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ujbVar.Q0;
                if (peerStories != null && uh3.n(peerStories.peer) == this.v1) {
                    x = ujbVar.Q0;
                    this.o1 = x;
                } else {
                    x = this.M1.x(this.v1);
                    this.o1 = x;
                    if (x == null) {
                        x = this.M1.y(this.v1);
                        this.o1 = x;
                    }
                }
                this.x2 = 0;
                if (x != null) {
                    this.x2 = x.stories.size();
                    arrayList.addAll(this.o1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.M1.E(this.v1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.u1 = getStoriesCount();
    }

    public final boolean k0() {
        if (this.m3) {
            if (this.l3.getReactionsWindow() != null) {
                int i = this.s2;
                za9 za9Var = this.l3;
                if (i > 0) {
                    pl.v1(za9Var.getReactionsWindow().c);
                    return true;
                }
                za9Var.getReactionsWindow().d();
                return true;
            }
            Y0(false);
            return true;
        }
        ac8 ac8Var = this.d1;
        if (ac8Var != null) {
            ok5 ok5Var = ac8Var.c;
            if (ok5Var != null) {
                ok5Var.f(true);
                ac8Var.c = null;
            }
            ac8Var.b = null;
            ac8Var.invalidate();
            ac8Var.b(false);
        }
        hc8 hc8Var = this.E0;
        if (hc8Var.W.w()) {
            hc8Var.W.e(false);
            return true;
        }
        ok5 ok5Var2 = this.z0;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
        ok5 ok5Var3 = this.A0;
        if (ok5Var3 != null) {
            ok5Var3.f(true);
        }
        pk5 pk5Var = this.Q2;
        if (pk5Var != null) {
            pk5Var.a();
        }
        rc8 rc8Var = this.n1;
        if (rc8Var != null && rc8Var.a) {
            rc8Var.a();
            return true;
        }
        pb8 pb8Var = this.V1;
        if (pb8Var != null && pb8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
            boolean z = this.V1.d1;
            qd qdVar = alertDialog$Builder.a;
            if (z) {
                qdVar.S = ag6.M0(2131751352, null);
                qdVar.U = ag6.M0(2131751353, null);
            } else {
                qdVar.S = ag6.M0(2131751349, null);
                qdVar.U = ag6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ag6.M0(2131751351, null), new bb8(this, (byte) 1));
            alertDialog$Builder.g(ag6.M0(2131751728, null), null);
            ((ljb) this.K1).h(qdVar);
            return true;
        }
        za9 za9Var2 = this.Z1;
        if (za9Var2 != null && za9Var2.getReactionsWindow() != null && !this.Z1.getReactionsWindow().r) {
            this.Z1.getReactionsWindow().d();
            return true;
        }
        pb8 pb8Var2 = this.V1;
        if (pb8Var2 != null && pb8Var2.T0()) {
            int i2 = this.s2;
            pb8 pb8Var3 = this.V1;
            if (i2 > 0) {
                pl.v1(pb8Var3.getEmojiView());
                return true;
            }
            pb8Var3.N0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= pl.M(20.0f)) {
            pb8 pb8Var4 = this.V1;
            if (pb8Var4 != null) {
                long j = this.v1;
                TL_stories.StoryItem storyItem = this.I1.a;
                Editable editText = pb8Var4.getEditText();
                this.D0.getClass();
                ujb.N(j, storyItem, editText);
            }
            pl.v1(this.V1);
            return true;
        } else if (hc8Var.getVisibility() != 0 || hc8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            hc8Var.D();
            this.a3 = false;
            this.W0.invalidate();
            return true;
        }
    }

    public final void k1(boolean z) {
        String M0;
        int i;
        n02 n02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        vc8 vc8Var = this.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem == null) {
            storyItem = vc8Var.c;
        }
        boolean z5 = this.x1;
        if (z5 || this.w1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                ujb ujbVar = this.D0;
                xb8 xb8Var = this.x0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    un unVar = this.L0;
                    if (unVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.P0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        unVar.t(num, z4, true);
                        this.P0 = true;
                    } else {
                        this.P0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        un unVar2 = this.K0;
                        String num2 = Integer.toString(i3);
                        if (z && this.O0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        unVar2.t(num2, z3, true);
                        this.O0 = true;
                        z2 = true;
                    } else {
                        this.O0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        um umVar = this.M0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        umVar.e(true, f2);
                        um umVar2 = this.N0;
                        if (umVar2 != null) {
                            if (this.P0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            umVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                    if ((!this.y1 || (!ne2.q(M03) && !ne2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.u2;
                        if (ujbVar.O0 == null) {
                            M02 = ag6.M0(2131747801, null);
                        } else {
                            M02 = ag6.M0(2131747800, null);
                        }
                        textView.setText(M02);
                        this.u2.setTranslationX(pl.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new no2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) pl.p0(storyItem.views.views_count, 0));
                        this.u2.setText(spannableStringBuilder);
                    } else {
                        this.u2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = xb8Var.getLayoutParams();
                    float M = pl.M(40.0f);
                    if (this.O0) {
                        f = this.K0.d + pl.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin = pl.M(40.0f) + xb8Var.getLayoutParams().width;
                    xb8 xb8Var2 = this.J0;
                    if (xb8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = xb8Var2.getLayoutParams();
                        float M2 = pl.M(40.0f);
                        if (this.P0) {
                            f4 = this.L0.d + pl.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin += xb8Var2.getLayoutParams().width;
                        xb8Var2.requestLayout();
                    }
                    this.Q1.requestLayout();
                    xb8Var.requestLayout();
                    this.v2.setVisibility(8);
                    this.z2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = vc8Var.a;
                    ac8 ac8Var = this.d1;
                    if (storyItem2 == null) {
                        ac8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < ac8Var.getChildCount(); i4++) {
                        if (ac8Var.getChildAt(i4) instanceof jhb) {
                            ((jhb) ac8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = kh7.s1(this.w2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.v2.b(i7, this.w2, b2);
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
                        n02Var = this.v2;
                        if (i8 >= i) {
                            break;
                        }
                        n02Var.b(i8, this.w2, null);
                        i8++;
                    }
                    n02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        no2 no2Var = new no2(2131231987, 0);
                        no2Var.y = -53704;
                        no2Var.n = pl.M(0.2f);
                        spannableStringBuilder2.setSpan(no2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        no2 no2Var2 = new no2(2131231978, 0);
                        no2Var2.y = -14161823;
                        no2Var2.n = pl.M(0.2f);
                        spannableStringBuilder2.setSpan(no2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.u2.setText(spannableStringBuilder2);
                    n02 n02Var2 = this.v2;
                    if (i7 == 0) {
                        n02Var2.setVisibility(8);
                        this.u2.setTranslationX(pl.M(16.0f));
                    } else {
                        n02Var2.setVisibility(0);
                        this.u2.setTranslationX(pl.M(10.0f) + cq1.i(i7, 1, pl.M(20.0f), pl.M(24.0f) + pl.M(13.0f)));
                    }
                    this.z2.setVisibility(0);
                } else {
                    TextView textView2 = this.u2;
                    if (ujbVar.O0 == null) {
                        M0 = ag6.M0(2131747801, null);
                    } else {
                        M0 = ag6.M0(2131747800, null);
                    }
                    textView2.setText(M0);
                    this.u2.setTranslationX(pl.M(16.0f));
                    this.v2.setVisibility(8);
                    this.z2.setVisibility(8);
                }
                xb8Var.getLayoutParams().width = pl.M(40.0f);
                this.I0.requestLayout();
                return;
            }
            this.u2.setText("");
            this.z2.setVisibility(8);
            this.v2.setVisibility(8);
        }
    }

    public final void l0() {
        if (this.C2 == null) {
            e51 e51Var = new e51(this, getContext(), this.v0);
            this.C2 = e51Var;
            e51Var.d3 = new tb8(this);
            e51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            e51 e51Var2 = this.C2;
            e51Var2.X0 = true;
            e51Var2.v0();
            e51 e51Var3 = this.C2;
            e51Var3.Y0 = new ub8(this);
            e51Var3.j0().setText(this.V1.getFieldText());
        }
    }

    public final void l1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        pb8 pb8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        xb8 xb8Var;
        ImageView imageView;
        hc8 hc8Var;
        xb8 xb8Var2;
        boolean z2;
        float f11;
        za9 za9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((ljb) this.K1).d.W;
        if (this.F2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um umVar = this.I2;
        umVar.e(false, f);
        int i4 = this.n2;
        if (i4 != 0 && this.o2) {
            f2 = p1f.a(this.B2 / i4, 0.0f, 1.0f);
        } else if (this.p2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        um umVar2 = this.Q3;
        float f16 = umVar2.c;
        um umVar3 = this.R3;
        float f17 = umVar3.c;
        um umVar4 = this.S3;
        float f18 = umVar4.c;
        if (this.A2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        umVar2.e(false, f3);
        if (!this.c3) {
            pb8 pb8Var2 = this.V1;
            if (pb8Var2 != null && !TextUtils.isEmpty(pb8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            umVar3.e(false, f14);
        }
        pb8 pb8Var3 = this.V1;
        if (pb8Var3 != null && pb8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        umVar4.e(false, f4);
        final pb8 pb8Var4 = this.V1;
        if (pb8Var4 != null) {
            wc8 wc8Var = pb8Var4.d8;
            f5 = 1.0f;
            int backgroundTop = pb8Var4.getBackgroundTop();
            int i5 = pb8Var4.a8;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (pb8Var4.I2 + i5) - backgroundTop;
                pb8Var4.setAnimatedTop(i6);
                wc8Var.P2 = true;
                ValueAnimator valueAnimator = wc8Var.Y1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    wc8Var.Y1.cancel();
                }
                View view = pb8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    pb8Var4.v2.setTranslationY(((1.0f - pb8Var4.getTopViewEnterProgress()) * pb8Var4.v2.getLayoutParams().height) + pb8Var4.I2);
                }
                wc8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                wc8Var.Y1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        pb8 pb8Var5 = pb8Var4;
                        switch (b) {
                            case 0:
                                pb8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                wc8 wc8Var2 = pb8Var5.d8;
                                wc8Var2.P2 = true;
                                wc8Var2.invalidate();
                                pb8Var5.invalidate();
                                return;
                            default:
                                pb8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                wc8Var.Y1.addListener(new e58(pb8Var4, (byte) 3));
                wc8Var.Y1.setDuration(250L);
                wc8Var.Y1.setInterpolator(pc2.V);
                wc8Var.Y1.start();
                pb8Var4.a8 = 0;
            }
            if (pb8Var4.c4) {
                float scrollY = (pb8Var4.c8 - pb8Var4.F0.getScrollY()) + (pb8Var4.b8 - pb8Var4.F0.getMeasuredHeight());
                vy1 vy1Var = pb8Var4.F0;
                vy1Var.setOffsetY(vy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pb8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        pb8 pb8Var5 = pb8Var4;
                        switch (b) {
                            case 0:
                                pb8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                wc8 wc8Var2 = pb8Var5.d8;
                                wc8Var2.P2 = true;
                                wc8Var2.invalidate();
                                pb8Var5.invalidate();
                                return;
                            default:
                                pb8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = pb8Var4.Z7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                pb8Var4.Z7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(pc2.V);
                ofFloat2.start();
                pb8Var4.c4 = false;
                wc8Var.l1();
            }
            pb8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        pb8 pb8Var5 = this.V1;
        if (pb8Var5 != null && pb8Var5.T0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.r2;
        Paint paint = this.h2;
        if (z3) {
            paint.setColor(mo2.f(this.k2, -14933463, lvb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.X3) * tg4.z(f19, this.l2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(mo2.o(-16777216, (int) ((f5 - this.X3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.P2;
        ujb ujbVar = this.D0;
        if (z4 || this.T3 != ujbVar.e0 || umVar.c != this.K2 || this.m2 != this.B2 || f2 != this.k2 || f15 != this.l2 || f16 != umVar2.c || z || f18 != umVar4.c || f17 != umVar3.c) {
            this.P2 = false;
            this.m2 = this.B2;
            int i7 = (umVar.c > this.K2 ? 1 : (umVar.c == this.K2 ? 0 : -1));
            dc8 dc8Var = this.W0;
            if (i7 != 0) {
                dc8Var.invalidate();
            }
            if (f15 != 0.0f) {
                dc8Var.setLayerType(2, null);
            } else {
                dc8Var.setLayerType(0, null);
            }
            this.K2 = umVar.c;
            this.l2 = f15;
            this.k2 = f2;
            this.T3 = ujbVar.e0;
            float height = this.B2 - (getHeight() - dc8Var.getBottom());
            if (this.V1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = pb8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.i2 - (getHeight() - dc8Var.getBottom());
            pb8 pb8Var6 = this.V1;
            if (pb8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = pb8Var6.getHeightWithTopView();
                if (this.p2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            pb8 pb8Var7 = this.V1;
            if (pb8Var7 != null) {
                if (this.X1 != null) {
                    ImageView suggestButton = pb8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.X1.p(1.0f, -(pl.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.X1.setTranslationY(-((getHeight() - this.V1.getY()) + pl.M(6.0f)));
                }
                bw3 editField = this.V1.getEditField();
                wea senderSelectView = this.V1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float T1 = pl.T1(0.88f, 1.0f, f2);
                    editField.setScaleX(T1);
                    editField.setScaleY(T1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float T12 = pl.T1(0.8f, f13, f2);
                    senderSelectView.setScaleX(T12);
                    senderSelectView.setScaleY(T12);
                    senderSelectView.setTranslationY(pl.W1(f2, -pl.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.r2) {
                M = 0.0f;
            } else {
                M = pl.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.r2 && !this.p2) {
                i = pl.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (pl.M(f8) * f2) + max3;
            kb8 kb8Var = this.F0;
            su suVar = kb8Var.c;
            kb8Var.L = M2;
            if (Math.abs(kb8Var.M - max4) > 0.1f) {
                kb8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                suVar.setPadding(pl.M(8.0f), Math.max(0, ((int) max4) - suVar.getTop()) + pl.M(7.5f), pl.M(8.0f), pl.M(7.5f));
                if (!suVar.canScrollVertically(1)) {
                    kb8Var.d.g1(0, pl.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            kb8Var.setTranslationY(-kb8Var.L);
            kb8Var.invalidate();
            je6 je6Var = ujbVar.E0;
            if (je6Var != null) {
                je6Var.setKeyboardOffset(max);
            }
            za9 za9Var2 = this.Z1;
            vc8 vc8Var = this.I1;
            if (za9Var2 != null) {
                if (this.k2 > 0.0f && (vc8Var == null || !vc8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                za9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                xb8Var = this.J0;
                imageView = this.H0;
                hc8Var = this.E0;
                xb8Var2 = this.x0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.Q1 && childAt.getTag(2131296593) == null && childAt != hc8Var.W.m(getContext())) {
                    pb8 pb8Var8 = this.V1;
                    if (pb8Var8 != null && childAt == pb8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.V1.getEmojiView().getMeasuredHeight() - this.B2);
                    } else if (childAt instanceof pk5) {
                        pk5 pk5Var = (pk5) childAt;
                        View view2 = pk5Var.c;
                        if (view2 != null) {
                            pk5Var.d(view2);
                        }
                    } else if (childAt != this.D2 && childAt != dc8Var && childAt != imageView && childAt != this.I0 && childAt != xb8Var && childAt != this.Q2 && childAt != this.X1 && childAt != xb8Var2 && ((za9Var = this.l3) == null || za9Var.getReactionsWindow() == null || childAt != this.l3.getReactionsWindow().c)) {
                        float f20 = this.k2;
                        f20 = (childAt == this.R1 || childAt == this.T1 || childAt == this.U1 || childAt == this.S1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.E2) * f21) - (pl.M(7.0f) * f20)) - this.B2) - (pl.M(f10) * f21)) - (pl.M(20.0f) * ujbVar.e0);
                        if (childAt == this.R1 || childAt == this.T1 || childAt == this.U1 || childAt == this.S1) {
                            M3 += this.B2;
                        }
                        if (this.r2) {
                            f12 = (1.0f - this.l2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.V2) {
                            M3 = ujbVar.e0 * (-pl.M(20.0f));
                        }
                        if (childAt == this.X2) {
                            M3 -= this.V1.getMeasuredHeight() - this.V1.getAnimatedTop();
                            f12 = this.k2;
                            childAt.invalidate();
                        }
                        if (childAt == this.W1) {
                            M3 -= this.V1.getMeasuredHeight() - this.V1.getAnimatedTop();
                            f12 *= this.k2;
                        }
                        if (childAt == this.Z1) {
                            float f22 = (1.0f - umVar3.c) * (1.0f - f18) * (1.0f - umVar2.c) * this.k2;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.Z1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            pb8 pb8Var9 = this.V1;
                            if (pb8Var9 == null || childAt != pb8Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.Q1) {
                    if (this.r2) {
                        childAt.setAlpha((1.0f - this.X3) * (1.0f - this.l2) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.X3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.X3) * f26);
            xb8Var2.setAlpha((1.0f - this.X3) * f26);
            if (xb8Var != null) {
                xb8Var.setAlpha((1.0f - this.X3) * f26);
            }
            for (int i9 = 0; i9 < dc8Var.getChildCount(); i9++) {
                View childAt2 = dc8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.G0) {
                    tc8 tc8Var = this.i1;
                    b6 b6Var = this.s0;
                    if (childAt2 != tc8Var && childAt2 != this.q0 && childAt2 != this.r0 && childAt2 != b6Var && childAt2 != this.Q1 && childAt2 != hc8Var && childAt2 != this.w0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.Y2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.X3;
                        if (childAt2 == hc8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.V1 != null) {
                float M4 = pl.M(40.0f);
                if (!vc8Var.f) {
                    if (this.M2) {
                        M4 += pl.M(46.0f);
                    }
                    if (this.N2 && this.x1) {
                        M4 += pl.M(46.0f);
                    }
                    if (xb8Var2.getVisibility() == 0) {
                        M4 = (M4 - pl.M(40.0f)) + xb8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = pl.M(46.0f);
                    M4 = pl.M(46.0f);
                    go7 go7Var = this.U1;
                    if (go7Var != null && go7Var.getVisibility() == 0) {
                        M4 += pl.M(46.0f);
                    }
                    f25 = M5;
                }
                pb8 pb8Var10 = this.V1;
                float f28 = -pl.M(10.0f);
                float f29 = -(pl.M(10.0f) + M4 + f25);
                float f30 = this.k2;
                if ((this.M2 || this.y1) && !vc8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pb8Var10.R1(f28, f29, f30, z2);
                if (this.V1.getEmojiView() != null) {
                    this.V1.getEmojiView().setAlpha(this.k2);
                }
            }
        }
    }

    public final void m0() {
        if (this.R1 == null && getContext() != null) {
            to2 to2Var = new to2(getContext(), this.B3);
            this.R1 = to2Var;
            to2Var.setOnClickListener(new eb8(this, (byte) 5));
            addView(this.R1, j0f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void n0() {
        w73 w73Var = this.v0;
        pb8 pb8Var = new pb8(this, pl.X(getContext()), this, new ov0(w73Var, (byte) 4));
        this.V1 = pb8Var;
        bw3 editField = pb8Var.getEditField();
        editField.getClass();
        tv3 tv3Var = new tv3(editField, (byte) 0);
        editField.u0 = tv3Var;
        tv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        tv3 tv3Var2 = new tv3(editField, (byte) 1);
        editField.v0 = tv3Var2;
        tv3Var2.b = 5;
        tv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.V1.getEditField().setScaleX(0.0f);
        this.V1.setOverrideKeyboardAnimation(true);
        this.V1.setClipChildren(false);
        this.V1.setDelegate(new qb8(this));
        setDelegate(this.V1);
        pb8 pb8Var2 = this.V1;
        pb8Var2.j6 = false;
        pb8Var2.k6 = true;
        if (this.I1.f) {
            pb8Var2.F1(false, false, false);
        } else {
            pb8Var2.F1(true, true, false);
        }
        this.V1.updateColors();
        pb8 pb8Var3 = this.V1;
        pb8Var3.l6 = true;
        addView(pb8Var3, j0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.H3 != null) {
            this.V1.F2(false);
        }
        this.V1.v3 = this.t2;
        a40 a40Var = this.G2;
        ((ArrayList) a40Var.g).add(this.W0);
        ((ArrayList) a40Var.g).add(this);
        if (this.U0) {
            this.V1.i1();
        }
        j0(false);
        if (C0()) {
            this.V1.setVisibility(8);
        }
        w02 w02Var = new w02(getContext(), w73Var, this.B3, this.z3);
        this.W1 = w02Var;
        w02Var.setOnClickListener(new bb8(this, (byte) 2));
        addView(this.W1, j0f.e(57, 300, 85));
        this.W1.setVisibility(8);
        this.V1.setSideButtonsForAttach(this.W1);
        this.C0 = getChildCount();
    }

    public final void o0() {
        if (this.d2 != null) {
            return;
        }
        mfb mfbVar = new mfb(getContext(), this.v0);
        this.d2 = mfbVar;
        mfbVar.setOnClickListener(new eb8(this, (byte) 7));
        this.d2.setAlpha(0.0f);
        this.d2.setVisibility(8);
        addView(this.d2, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U0 = true;
        this.Y0.I();
        this.a1.I();
        this.Z0.I();
        this.f3.I();
        this.h3.I();
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i < arrayList.size()) {
                ((ha9) arrayList.get(i)).b(true);
                i++;
            } else {
                rt7.f(this.w2).b(this, rt7.V);
                rt7.f(this.w2).b(this, rt7.H2);
                rt7.f(this.w2).b(this, rt7.A5);
                rt7.f(this.w2).b(this, rt7.p3);
                rt7.f(this.w2).b(this, rt7.C5);
                rt7.f(this.w2).b(this, rt7.I5);
                rt7.f(this.w2).b(this, rt7.e3);
                rt7.f(this.w2).b(this, rt7.l3);
                rt7.f(this.w2).b(this, rt7.E);
                rt7.e().b(this, rt7.n4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U0 = false;
        this.Y0.K();
        this.a1.K();
        this.Z0.K();
        this.f3.K();
        this.h3.K();
        pb8 pb8Var = this.V1;
        if (pb8Var != null) {
            pb8Var.h1();
        }
        em emVar = this.i3;
        if (emVar != null) {
            emVar.o(this);
            this.i3 = null;
        }
        gm gmVar = this.g3;
        if (gmVar != null) {
            gmVar.d(this);
            this.g3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i < arrayList.size()) {
                ((ha9) arrayList.get(i)).b(false);
                i++;
            } else {
                rt7.f(this.w2).n(this, rt7.V);
                rt7.f(this.w2).n(this, rt7.H2);
                rt7.f(this.w2).n(this, rt7.A5);
                rt7.f(this.w2).n(this, rt7.p3);
                rt7.f(this.w2).n(this, rt7.C5);
                rt7.f(this.w2).n(this, rt7.I5);
                rt7.f(this.w2).n(this, rt7.e3);
                rt7.f(this.w2).n(this, rt7.l3);
                rt7.f(this.w2).n(this, rt7.E);
                rt7.e().n(this, rt7.n4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r1.d.setBounds(0, 0, getMeasuredWidth(), pl.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k2 = -1.0f;
        this.P2 = true;
        invalidate();
    }

    public final void p0() {
        boolean z;
        if (this.U1 == null && getContext() != null) {
            go7 go7Var = new go7(getContext(), this.B3);
            this.U1 = go7Var;
            go7Var.setOnClickListener(new eb8(this, (byte) 9));
            go7 go7Var2 = this.U1;
            ie6 ie6Var = ie6.N;
            boolean z2 = true;
            if (ie6Var != null && ie6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            go7Var2.b(z, false);
            go7 go7Var3 = this.U1;
            ie6 ie6Var2 = ie6.N;
            if (ie6Var2 != null && !ie6Var2.G) {
                z2 = false;
            }
            go7Var3.a(z2, false);
            addView(this.U1, j0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void q0() {
        if (this.T1 == null && getContext() != null) {
            this.S1 = new g18(getContext(), this.w2);
            h18 h18Var = new h18(getContext(), this.S1, this.B3);
            this.T1 = h18Var;
            h18Var.setOnClickListener(new eb8(this, (byte) 10));
            this.T1.setOnLongClickListener(new gb8(this, (byte) 1));
            addView(this.T1, j0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.S1, j0f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void r0() {
        int i;
        if (this.a2 != null) {
            return;
        }
        if (this.V1 == null) {
            n0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.a2 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231983);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextColor(-8026747);
        this.b2.setTextSize(1, 16.0f);
        TextView textView2 = this.b2;
        if (this.y1) {
            i = 2131744260;
        } else {
            i = 2131744088;
        }
        textView2.setText(ag6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.c2 = textView3;
        textView3.setTextColor(-1);
        this.c2.setTextSize(1, 12.0f);
        TextView textView4 = this.c2;
        int M = pl.M(40.0f);
        textView4.setBackground(lvb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.c2.setGravity(17);
        x6f.a(this.c2);
        this.c2.setText(ag6.M0(2131744087, null));
        this.c2.setPadding(pl.M(7.0f), 0, pl.M(7.0f), 0);
        this.a2.addView(imageView, j0f.t(22, 22, 16, 12, 1, 4, 0));
        this.a2.addView(this.b2, j0f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.a2.addView(this.c2, j0f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.V1.addView(this.a2, j0f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void s0() {
        if (this.V2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.V2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.V2.setTextColor(mo2.f(0.5f, -16777216, -1));
        this.V2.setGravity(19);
        this.V2.setText(ag6.M0(2131744086, null));
        addView(this.V2, j0f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public void setAccount(int i) {
        this.w2 = i;
        this.M1 = kh7.s1(i).g0;
        this.e1.b = i;
        za9 za9Var = this.Z1;
        if (za9Var != null) {
            za9Var.setCurrentAccount(i);
            this.Z1.m(null, null, true);
        }
        za9 za9Var2 = this.l3;
        if (za9Var2 != null) {
            za9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        Q0(0L, z);
    }

    public void setDelegate(sc8 sc8Var) {
        this.K1 = sc8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.Z2 != z) {
            this.Z2 = z;
            if (z) {
                this.Y0.i1 = 1.0f;
                j0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.E1) {
            this.F2 = z;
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
        if (this.V0 != z) {
            this.V0 = z;
            this.W0.invalidate();
            if (this.E1 && this.D0.a && Build.VERSION.SDK_INT < 33) {
                k97 k97Var = this.P3;
                if (z) {
                    pl.r(k97Var);
                    pl.f3(k97Var, 250L);
                    return;
                }
                pl.r(k97Var);
                ujb ujbVar = ((ljb) this.K1).d;
                ujbVar.l1 = true;
                ujbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.L1 != z) {
            this.L1 = z;
            vl vlVar = this.Y0;
            if (z) {
                vlVar.x0();
                vlVar.u0 = false;
            } else {
                vlVar.w0(false);
                vlVar.u0 = true;
            }
            this.R0 = 0L;
            this.W0.invalidate();
        }
    }

    public final void t0() {
        if (this.Q1 != null) {
            return;
        }
        xb8 xb8Var = new xb8(this, getContext(), (byte) 0);
        this.Q1 = xb8Var;
        xb8Var.setClickable(true);
        addView(this.Q1, j0f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        z81 z81Var = new z81(this, getContext());
        this.z2 = z81Var;
        z81Var.setOnClickListener(new eb8(this, (byte) 8));
        this.Q1.addView(this.z2, j0f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        n02 n02Var = new n02((byte) 1, getContext(), false);
        this.v2 = n02Var;
        n02Var.setAvatarsTextSize(pl.M(18.0f));
        this.Q1.addView(this.v2, j0f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.u2 = textView;
        textView.setTextSize(1, 14.0f);
        this.u2.setTextColor(-1);
        this.Q1.addView(this.u2, j0f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.r1.s);
        z81 z81Var2 = this.z2;
        int M = pl.M(15.0f);
        int o = mo2.o(-1, 120);
        z81Var2.setBackground(lvb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(lvb.N(mo2.o(-1, 120), -pl.M(2.0f), -pl.M(2.0f)));
    }

    public final void u0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!C0() && !this.I1.f) {
            boolean p = nic.h(this.w2).p();
            w73 w73Var = this.v0;
            if (p) {
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ag6.M0(2131744485, null), false, w73Var).setOnClickListener(new eb8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            lb8 lb8Var = new lb8(getContext().getDrawable(2131232389), drawable, (byte) 0);
            b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, ag6.M0(2131744485, null), false, w73Var);
            c.setOnClickListener(new eb8(this, (byte) 13));
            c.setIcon(lb8Var);
        }
    }

    public final void v0() {
        if (this.U2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131744048, null));
        int i = lvb.G6;
        w73 w73Var = this.v0;
        jwb.X(textView, i, w73Var);
        TextView textView2 = new TextView(getContext());
        x6f.a(textView2);
        textView2.setText(ag6.M0(2131754215, null));
        int i2 = lvb.Ji;
        jwb.X(textView2, i2, w73Var);
        textView2.setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), pl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 15.0f);
        int M = pl.M(8.0f);
        int i3 = lvb.Fi;
        int v0 = lvb.v0(i3, w73Var);
        int o = mo2.o(lvb.v0(i2, w73Var), 30);
        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
        fwb M2 = jwb.M(i3);
        fwb g = jwb.g(i2, 30);
        textView2.setBackground(i0);
        jwb.j(textView2, i0, M2, g, w73Var);
        textView2.setOnClickListener(new eb8(this, (byte) 6));
        linearLayout.addView(textView, j0f.o(-1, -2));
        linearLayout.addView(textView2, j0f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.W0.addView(frameLayout);
        this.U2 = frameLayout;
    }

    public final void w0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        if (C0()) {
            i = 2131751521;
        } else {
            i = 2131751444;
        }
        String M0 = ag6.M0(i, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (C0()) {
            i2 = 2131751522;
        } else {
            i2 = 2131751445;
        }
        qdVar.U = ag6.M0(i2, null);
        alertDialog$Builder.j(ag6.M0(2131751555, null), new bb8(this, (byte) 0));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8((byte) 1));
        ((ljb) this.K1).h(qdVar);
        qdVar.h();
    }

    public final boolean x0(boolean z) {
        ie6 ie6Var;
        TLRPC.Peer l;
        long e = nic.h(this.w2).e();
        int i = (this.v1 > 0L ? 1 : (this.v1 == 0L ? 0 : -1));
        ujb ujbVar = this.D0;
        if (i < 0) {
            ie6 ie6Var2 = ujbVar.B0;
            if (ie6Var2 != null && z) {
                TLRPC.Peer l2 = ie6Var2.l();
                TLRPC.Chat M0 = kh7.s1(this.w2).M0(Long.valueOf(-this.v1));
                if (ujbVar.B0.o() || ne2.w(14, M0)) {
                    if (l2 == null || this.v1 == uh3.n(l2) || uh3.n(l2) == nic.h(this.w2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (ujbVar != null && (ie6Var = ujbVar.B0) != null && ie6Var.o()) {
            if (!z || (l = ujbVar.B0.l()) == null || this.v1 == uh3.n(l) || uh3.n(l) == e || this.v1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void y0(Canvas canvas, int i, int i2) {
        a40 a40Var = this.G2;
        if (((vx) a40Var.e) != null) {
            if (((SurfaceView) a40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    pl.z0((SurfaceView) a40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) a40Var.f;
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
        dc8 dc8Var = this.W0;
        canvas.scale(i / dc8Var.getMeasuredWidth(), i2 / dc8Var.getMeasuredHeight());
        this.Y0.h(canvas, null);
        canvas.restore();
    }

    public final void z0(dhb dhbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        sc8 sc8Var = this.K1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        fhb fhbVar = new fhb(context, i, this.v0);
        fhbVar.M0(dhbVar);
        is1 is1Var = fhbVar.h1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof ahb) {
                    ((ahb) view).f(false);
                }
            }
        }
        fhbVar.G0(true);
        fhbVar.J1 = new cr6(this, storyItem, (byte) 27);
        ((ljb) sc8Var).h(fhbVar);
    }
}
