package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class w22 extends xy implements nt7, gy0, sa4 {
    public final vn A0;
    public d52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final vn B0;
    public j92 B1;
    public final q12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public p52 C1;
    public final r12 C2;
    public int C3;
    public p1 C4;
    public final pc D0;
    public boolean D1;
    public final g96 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final p22 E2;
    public RecyclerView E3;
    public qd E4;
    public final pc F0;
    public final k22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public mc1 G4;
    public boolean H0;
    public k22 H1;
    public boolean H2;
    public int H3;
    public final b25 H4;
    public boolean I0;
    public k22 I1;
    public final vn I2;
    public int I3;
    public final f35 I4;
    public int J0;
    public final hm0 J1;
    public float J2;
    public RecyclerView J3;
    public final h35 J4;
    public c K0;
    public final hm0 K1;
    public int K2;
    public final y K3;
    public final jm0 K4;
    public int L0;
    public final s12 L1;
    public e97 L2;
    public boolean L3;
    public final ks0 L4;
    public int M0;
    public final q12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final t12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final ql1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final q12 Q1;
    public boolean Q2;
    public final c22 Q3;
    public zr5 R0;
    public final y12 R1;
    public boolean R2;
    public axa R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final n58 T0;
    public final RectF T1;
    public boolean T2;
    public no1 T3;
    public k92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public bs5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final p12 X1;
    public boolean X2;
    public boolean X3;
    public s42 Y0;
    public final w12 Y1;
    public boolean Y2;
    public int Y3;
    public d32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public wg0 a2;
    public float a3;
    public final et1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final my b4;
    public final t25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final t25 d1;
    public boolean d2;
    public q22 d3;
    public final Paint d4;
    public final o12 e1;
    public final float e2;
    public c82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final yy f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final nsa h2;
    public final boolean h3;
    public final dn0 h4;
    public float i1;
    public final q52 i2;
    public boolean i3;
    public boolean i4;
    public final c22 j1;
    public boolean j2;
    public final ArrayList j3;
    public k22 j4;
    public final e k1;
    public wsa k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final usa l2;
    public boolean l3;
    public Runnable l4;
    public qy1 m1;
    public final usa m2;
    public int m3;
    public byte m4;
    public ly0 n1;
    public final usa n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final usa o2;
    public final s22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public j42 q1;
    public final s7 q2;
    public boolean q3;
    public boolean q4;
    public g32 r1;
    public final am7 r2;
    public boolean r3;
    public float r4;
    public final dn0 s0;
    public o82 s1;
    public final s7 s2;
    public boolean s3;
    public boolean s4;
    public final dn0 t0;
    public o82 t1;
    public ok5 t2;
    public final tr0 t3;
    public boolean t4;
    public final dn0 u0;
    public c62 u1;
    public final s7 u2;
    public k22 u3;
    public boolean u4;
    public final dn0 v0;
    public c52 v1;
    public final dy0 v2;
    public boolean v3;
    public a62 v4;
    public final dn0 w0;
    public p72 w1;
    public final s7 w2;
    public int w3;
    public boolean w4;
    public final dn0 x0;
    public u32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final mh9 y0;
    public t82 y1;
    public final f22 y2;
    public boolean y3;
    public File y4;
    public zv1 z0;
    public d52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public w22(Context context, e eVar, boolean z, boolean z2, boolean z3, final hvb hvbVar) {
        super(context, hvbVar);
        f35 f35Var;
        jm0 jm0Var;
        jm0 jm0Var2;
        k35 k35Var;
        k35 k35Var2;
        b25 b25Var;
        boolean z4;
        int i;
        int i2;
        vq vqVar;
        int M;
        j63 j63Var = j63.h;
        this.s0 = new dn0(0, this, j63Var, 380L, false);
        this.t0 = new dn0(1, this, j63Var, 380L, false);
        this.u0 = new dn0(2, this, j63Var, 380L, false);
        this.v0 = new dn0(3, this, j63Var, 380L, false);
        this.w0 = new dn0(4, this, j63Var, 380L, true);
        this.x0 = new dn0(5, this, j63Var, 320L, false);
        mh9 mh9Var = new mh9(new y02(this, (byte) 1), j63Var, 380L);
        this.y0 = mh9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new c22(this, (byte) 0);
        this.o1 = false;
        k22[] k22VarArr = new k22[14];
        this.F1 = k22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        qt9 qt9Var = new qt9(this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = nic.t0;
        this.N2 = i3;
        this.O2 = true;
        this.P2 = true;
        this.Q2 = true;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.W2 = -1;
        this.X2 = true;
        this.c3 = pl.M(85.0f);
        this.f3 = new yy();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new tr0(this, (byte) 4);
        this.z3 = 1.0f;
        ghd ghdVar = new ghd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new ql1(this, (byte) 3);
        this.Q3 = new c22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new et1(this, (byte) 1);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new dn0(6, this, j63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        h35 h35Var = new h35();
        this.J4 = h35Var;
        h35Var.a(lvb.v0(lvb.d6, this.a));
        this.e.G.add(new l25(h35Var, new y02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && tla.f()) {
            b25 b25Var2 = new b25();
            this.H4 = b25Var2;
            k35 k35Var3 = new k35(h35Var);
            k35Var3.f = h35Var;
            k35Var3.h = b25Var2.d(2);
            k35Var = new k35(null);
            k35Var.f = h35Var;
            k35Var.h = b25Var2.d(3);
            f35Var = b25Var2.d(1);
            this.I4 = f35Var;
            jm0Var = new jm0(k35Var3, k35Var, h35Var);
            this.K4 = jm0Var;
            jm0Var.k = true;
            if (rc6.e(262144)) {
                M = pl.M(8.0f);
            } else {
                M = pl.M(48.0f);
            }
            int i4 = M;
            jm0Var.d = i4;
            jm0Var.e = i4;
            jm0 jm0Var3 = new jm0(k35Var, k35Var, h35Var);
            b25Var = b25Var2;
            jm0Var3.k = true;
            int M2 = pl.M(48.0f);
            jm0Var3.d = M2;
            jm0Var3.e = M2;
            jm0Var2 = jm0Var3;
            k35Var2 = k35Var3;
        } else {
            this.H4 = null;
            f35Var = j35.a;
            this.I4 = f35Var;
            jm0Var = new jm0(h35Var, h35Var, h35Var);
            this.K4 = jm0Var;
            jm0Var2 = new jm0(h35Var, h35Var, h35Var);
            k35Var = null;
            k35Var2 = null;
            b25Var = null;
        }
        f35 f35Var2 = f35Var;
        this.L4 = new ks0(this, (byte) 3);
        this.b4 = new my(this.s, this.r);
        this.f4 = lvb.v0(lvb.h5, this.a);
        this.h3 = z;
        if ((eVar instanceof bw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        rt7.f(i3).b(this, rt7.V0);
        rt7.f(i3).b(this, rt7.b5);
        rt7.f(i3).b(this, rt7.k5);
        rt7.f(i3).b(this, rt7.H1);
        arrayList.add(rect);
        f22 f22Var = new f22(this, context);
        this.y2 = f22Var;
        f22Var.setDelegate(new g22(this));
        this.d = f22Var;
        f22Var.addOnAttachStateChangeListener(new fd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        f22 f22Var2 = this.d;
        int i5 = this.w;
        f22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, hvbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(pl.M(46.0f));
        aVar.setBackButtonDrawable(new ee0(false));
        int i6 = lvb.j5;
        jwb.l(aVar, 1, i6, hvbVar);
        jm0 jm0Var4 = jm0Var2;
        int i7 = lvb.I5;
        jwb.l(aVar, 3, i7, hvbVar);
        jwb.l(aVar, 5, i6, hvbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h22(this, (byte) 0));
        nsa nsaVar = new nsa(context, hvbVar);
        this.h2 = nsaVar;
        jm0 jm0Var5 = jm0Var;
        nsaVar.setBackButtonDrawable(new ee0(false));
        nsaVar.setTitleGlass(true);
        nsaVar.setAlpha(0.0f);
        nsaVar.setVisibility(4);
        nsaVar.setMenuOverlayProvider(new wg0(this, (byte) 1));
        this.i2 = new q52(aVar, nsaVar, qt9Var);
        nsaVar.setActionBarMenuOnItemClick(new h22(this, (byte) 1));
        usa a = nsaVar.D().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(ag6.M0(2131754834, null));
        a.Y(false, false);
        tsa menu = nsaVar.getMenu();
        am7 am7Var = new am7();
        this.r2 = am7Var;
        menu.getClass();
        usa b = menu.b(-101, 0, null, am7Var, pl.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(ag6.M0(2131754834, null));
        b.Y(false, false);
        usa a2 = nsaVar.getMenu().a(-102, 2131232510);
        this.n2 = a2;
        a2.setContentDescription(ag6.M0(2131745508, null));
        a2.Y(false, false);
        usa a3 = nsaVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(ag6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        k35 k35Var4 = k35Var;
        s7 s7Var = new s7(context, null, 0, lvb.v0(i6, this.a), false, hvbVar);
        this.q2 = s7Var;
        s7Var.setLongClickEnabled(false);
        s7Var.setIcon(2131231250);
        s7Var.setContentDescription(ag6.M0(2131754834, null));
        s7Var.setVisibility(4);
        s7Var.setAlpha(0.0f);
        s7Var.setScaleX(0.6f);
        s7Var.setScaleY(0.6f);
        s7Var.setSubMenuOpenSide(2);
        s7Var.setDelegate(new y02(this, (byte) 11));
        s7Var.setAdditionalYOffset(pl.M(72.0f));
        s7Var.setTranslationX(pl.M(1.0f));
        fg0 f0 = lvb.f0(lvb.v0(i7, this.a), 6, -1);
        fwb M3 = jwb.M(i7);
        s7Var.setBackground(f0);
        jwb.j(s7Var, f0, null, M3, hvbVar);
        s7 s7Var2 = new s7(context, null, 0, lvb.v0(i6, this.a), false, hvbVar);
        this.s2 = s7Var2;
        s7Var2.setLongClickEnabled(false);
        s7Var2.setIcon(new am7());
        s7Var2.setContentDescription(ag6.M0(2131754834, null));
        s7Var2.setVisibility(8);
        s7Var2.setAlpha(0.0f);
        s7Var2.setScaleX(0.6f);
        s7Var2.setScaleY(0.6f);
        s7Var2.setAdditionalYOffset(pl.M(72.0f));
        s7Var2.setTranslationX(-pl.M(3.0f));
        fg0 f02 = lvb.f0(lvb.v0(i7, this.a), 6, -1);
        fwb M4 = jwb.M(i7);
        s7Var2.setBackground(f02);
        jwb.j(s7Var2, f02, null, M4, hvbVar);
        s7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i8;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = w22Var.h1;
                        if (!z5) {
                            w22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = w22Var.h1;
                        if (z6) {
                            w22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        w22Var.H0();
                        return;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            if (!h0) {
                                i8 = 2131748575;
                            } else {
                                i8 = 2131748576;
                            }
                            ok5Var2.u(pl.U2(ag6.M0(i8, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            s7 s7Var3 = new s7(context, null, 0, lvb.v0(i6, this.a), false, hvbVar);
            this.u2 = s7Var3;
            s7Var3.setLongClickEnabled(false);
            s7Var3.setIcon(2131232510);
            s7Var3.setContentDescription(ag6.M0(2131745508, null));
            s7Var3.setVisibility(4);
            s7Var3.setAlpha(0.0f);
            s7Var3.setTranslationX(-pl.M(42.0f));
            fg0 f03 = lvb.f0(lvb.v0(i7, this.a), 6, -1);
            fwb M5 = jwb.M(i7);
            s7Var3.setBackground(f03);
            jwb.j(s7Var3, f03, null, M5, hvbVar);
            s7Var3.setOnClickListener(new w6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        s7 s7Var4 = new s7(context, null, 0, lvb.v0(i, this.a), false, hvbVar);
        this.w2 = s7Var4;
        s7Var4.setLongClickEnabled(false);
        s7Var4.setIcon(2131231250);
        s7Var4.setContentDescription(ag6.M0(2131754834, null));
        s7Var4.setVisibility(8);
        fg0 f04 = lvb.f0(lvb.v0(i7, this.a), 3, -1);
        fwb M6 = jwb.M(i7);
        s7Var4.setBackground(f04);
        jwb.j(s7Var4, f04, null, M6, hvbVar);
        s7Var4.e(1, 2131232052, ag6.M0(2131744475, null)).setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i9 = point.x;
                        int i10 = point.y;
                        if (i9 > 1080 || i10 > 1080) {
                            float min = Math.min(i9, i10) / 1080.0f;
                            i9 = (int) (i9 * min);
                            i10 = (int) (i10 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ws6Var);
                        if (eVar2 instanceof bw1) {
                            bw1Var = (bw1) eVar2;
                        } else {
                            bw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, n12Var, bw1Var);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var.getText());
                            b1Var.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var = w22Var2.Y1;
                                            w12Var.setText(charSequence);
                                            w12Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = w22Var.a1;
                            if (w22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new f12(w22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var.getText());
                            b1Var2.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = w22Var.a1;
                            if (w22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new f12(w22Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        s7Var4.setMenuYOffset(pl.M(-12.0f));
        s7Var4.setAdditionalXOffset(pl.M(12.0f));
        dy0 dy0Var = new dy0((byte) 2, context, this);
        this.v2 = dy0Var;
        dy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, hvbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        k22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, j0f.c(-1.0f, -1));
        o12 o12Var = new o12(this, context, (byte) 0);
        this.e1 = o12Var;
        this.d.addView(o12Var, j0f.g());
        p12 p12Var = new p12(context);
        this.X1 = p12Var;
        this.d.addView(p12Var, j0f.e(-1, -2, 55));
        this.d.addView(aVar, j0f.c(-2.0f, -1));
        this.d.addView(nsaVar, j0f.c(-2.0f, -1));
        q12 q12Var = new q12(this, context, (byte) 0);
        this.B2 = q12Var;
        r12 r12Var = new r12(this, context);
        this.C2 = r12Var;
        r12Var.setClipChildren(true);
        r12Var.setClipToPadding(false);
        p22 p22Var = new p22(this, context);
        this.E2 = p22Var;
        r12Var.setAdapter(p22Var);
        g96 g96Var = new g96(0, false);
        this.D2 = g96Var;
        r12Var.setLayoutManager(g96Var);
        r12Var.setVerticalScrollBarEnabled(false);
        r12Var.setHorizontalScrollBarEnabled(false);
        r12Var.setItemAnimator(null);
        r12Var.setLayoutAnimation(null);
        jwb.l(r12Var, 21, lvb.A5, hvbVar);
        r12Var.z2 = true;
        r12Var.setOverScrollMode(2);
        n25 n25Var = this.e;
        jm0Var5.j = n25Var;
        jm0Var4.j = n25Var;
        k35 k35Var5 = k35Var2;
        t25 a4 = dh0.a(n25Var, f35Var2, h35Var, o12Var);
        this.c1 = a4;
        t25 c = dh0.c(this.e, f35Var2, h35Var, o12Var, pl.M(72.0f), pl.M(96.0f), pl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        hm0 c2 = jm0Var5.c(q12Var, x1e.g(hvbVar), false);
        c2.s(pl.M(28.0f));
        c2.r(pl.M(7.0f));
        q12Var.setBackground(c2);
        r12Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        r12Var.setClipToOutline(true);
        gj gjVar = ppc.a;
        r12Var.setOutlineProvider(new npc(pl.M(11.0f), pl.M(28.0f)));
        r12Var.setImportantForAccessibility(1);
        q12Var.addView(r12Var, j0f.g());
        this.d.addView(q12Var, j0f.e(-1, 70, 81));
        r12Var.setOnItemClickListener(new l0(this, hvbVar, (byte) 8));
        r12Var.setOnItemLongClickListener(new y02(this, (byte) 2));
        vn vnVar = new vn(context, true, false, true);
        this.I2 = vnVar;
        vnVar.setVisibility(8);
        vnVar.setAlpha(0.0f);
        vnVar.setGravity(17);
        vnVar.setTypeface(pl.o());
        int M7 = pl.M(16.0f);
        vnVar.setPadding(M7, 0, M7, 0);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i8;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = w22Var.h1;
                        if (!z5) {
                            w22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = w22Var.h1;
                        if (z6) {
                            w22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        w22Var.H0();
                        return;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            if (!h0) {
                                i8 = 2131748575;
                            } else {
                                i8 = 2131748576;
                            }
                            ok5Var2.u(pl.U2(ag6.M0(i8, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(vnVar, j0f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, j0f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = lvb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView, i8, hvbVar, mode);
        imageView.setImageResource(2131231845);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i82;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = w22Var.h1;
                        if (!z5) {
                            w22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = w22Var.h1;
                        if (z6) {
                            w22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        w22Var.H0();
                        return;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            ok5Var2.u(pl.U2(ag6.M0(i82, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        q12 q12Var2 = new q12(this, context, (byte) 1);
        this.M1 = q12Var2;
        s12 s12Var = new s12(this, context);
        this.L1 = s12Var;
        q12Var2.addView(s12Var, j0f.e(-1, -1, 119));
        hm0 c3 = jm0Var4.c(f22Var, x1e.n(hvbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c3.v(pl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        hm0 c4 = jm0Var5.c(s12Var, x1e.n(hvbVar), false);
        this.K1 = c4;
        c4.s(pl.M(22.0f));
        c4.r(pl.M(7.0f));
        s12Var.setPadding(pl.M(7.0f), pl.M(5.0f), pl.M(7.0f), pl.M(5.0f));
        q12Var2.setWillNotDraw(false);
        q12Var2.setVisibility(4);
        q12Var2.setAlpha(0.0f);
        this.d.addView(q12Var2, j0f.e(-1, -2, 83));
        q12Var2.setOnTouchListener(new d12((byte) 0));
        vn vnVar2 = new vn(context, false, false, false);
        this.A0 = vnVar2;
        vnVar2.setAllowCancel(true);
        vnVar2.setScaleProperty(0.6f);
        vnVar2.setVisibility(8);
        vnVar2.setTextSize(pl.M(15.0f));
        int i9 = lvb.y6;
        jwb.U(vnVar2, i9, hvbVar);
        vnVar2.setTypeface(pl.o());
        vnVar2.setGravity(17);
        s12Var.addView(vnVar2, j0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        pc pcVar = new pc(context);
        this.D0 = pcVar;
        imageView2.setImageDrawable(pcVar);
        imageView2.setScaleType(scaleType);
        int i10 = lvb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView2, i10, hvbVar, mode2);
        int i11 = lvb.i6;
        fg0 f05 = lvb.f0(lvb.v0(i11, this.a), 1, pl.M(16.0f));
        fwb M8 = jwb.M(i11);
        imageView2.setBackground(f05);
        jwb.j(imageView2, f05, null, M8, hvbVar);
        s12Var.addView(imageView2, j0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i92 = point.x;
                        int i102 = point.y;
                        if (i92 > 1080 || i102 > 1080) {
                            float min = Math.min(i92, i102) / 1080.0f;
                            i92 = (int) (i92 * min);
                            i102 = (int) (i102 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i92, i102, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ws6Var);
                        if (eVar2 instanceof bw1) {
                            bw1Var = (bw1) eVar2;
                        } else {
                            bw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, n12Var, bw1Var);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var.getText());
                            b1Var.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = w22Var.a1;
                            if (w22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new f12(w22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var.getText());
                            b1Var2.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = w22Var.a1;
                            if (w22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new f12(w22Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.L0 = kh7.s1(nic.t0).H0();
        t12 t12Var = new t12(this, context, f22Var, hvbVar);
        this.N1 = t12Var;
        t12Var.K = true;
        t12Var.setKeyboardHost(ghdVar);
        t12Var.setHint(ag6.M0(2131754447, "AddCaption"));
        t12Var.v();
        t12Var.getEditText().setLayoutParams(j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        t12Var.getEditText().addTextChangedListener(new u12(this, (byte) 0));
        s12Var.addView(t12Var, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        s12Var.setClipChildren(false);
        q12Var2.setClipChildren(false);
        t12Var.setClipChildren(false);
        p12Var.setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(10.0f), pl.M(10.0f));
        p12Var.setWillNotDraw(false);
        w12 w12Var = new w12(this, context, f22Var, hvbVar);
        this.Y1 = w12Var;
        w12Var.K = true;
        w12Var.setKeyboardHost(ghdVar);
        w12Var.getEditText().addTextChangedListener(new x12(this, eVar));
        w12Var.getEditText().setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        w12Var.getEditText().setLayoutParams(j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w12Var.getEditText().setTextSize(1, 17.0f);
        w12Var.getEmojiButton().setLayoutParams(j0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w12Var.setHint(ag6.M0(2131754447, "AddCaption"));
        p12Var.addView(w12Var, j0f.e(-1, -2, 119));
        p12Var.setAlpha(0.0f);
        p12Var.setVisibility(8);
        t12Var.addView(imageView, j0f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        hm0 c5 = jm0Var5.c(p12Var, x1e.n(hvbVar), false);
        c5.s(pl.M(22.0f));
        c5.r(pl.M(7.0f));
        p12Var.setBackground(c5);
        p12Var.setPadding(pl.M(11.0f), pl.M(9.0f), pl.M(11.0f), pl.M(9.0f));
        vn vnVar3 = new vn(context, false, false, false);
        this.B0 = vnVar3;
        vnVar3.setScaleProperty(0.6f);
        vnVar3.setVisibility(8);
        vnVar3.setTextSize(pl.M(15.0f));
        jwb.U(vnVar3, i9, hvbVar);
        vnVar3.setTypeface(pl.o());
        vnVar3.setGravity(17);
        vnVar3.setAllowCancel(true);
        p12Var.addView(vnVar3, j0f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231846);
        jwb.s(imageView3, lvb.Oe, hvbVar, mode);
        w12Var.addView(imageView3, j0f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i82;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = w22Var.h1;
                        if (!z5) {
                            w22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = w22Var.h1;
                        if (z6) {
                            w22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        w22Var.H0();
                        return;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            ok5Var2.u(pl.U2(ag6.M0(i82, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        pc pcVar2 = new pc(context);
        this.F0 = pcVar2;
        imageView4.setImageDrawable(pcVar2);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i10, hvbVar, mode2);
        fg0 f06 = lvb.f0(lvb.v0(i11, this.a), 1, pl.M(16.0f));
        fwb M9 = jwb.M(i11);
        imageView4.setBackground(f06);
        jwb.j(imageView4, f06, null, M9, hvbVar);
        p12Var.addView(imageView4, j0f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                hvb hvbVar2 = hvbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, hvbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = lfb.w(w22Var.N2, "webp");
                        Point point = pl.q;
                        int i92 = point.x;
                        int i102 = point.y;
                        if (i92 > 1080 || i102 > 1080) {
                            float min = Math.min(i92, i102) / 1080.0f;
                            i92 = (int) (i92 * min);
                            i102 = (int) (i102 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i92, i102, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ws6 ws6Var = new ws6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ws6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ws6Var);
                        if (eVar2 instanceof bw1) {
                            bw1Var = (bw1) eVar2;
                        } else {
                            bw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, n12Var, bw1Var);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        t12 t12Var2 = w22Var.N1;
                        if (t12Var2 != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), hvbVar2);
                            b1Var.k1(t12Var2.getText());
                            b1Var.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = w22Var.a1;
                            if (w22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new f12(w22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        w12 w12Var2 = w22Var.Y1;
                        if (w12Var2 != null) {
                            kh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), hvbVar2);
                            b1Var2.k1(w12Var2.getText());
                            b1Var2.a2 = new fkc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            w12 w12Var22 = w22Var2.Y1;
                                            w12Var22.setText(charSequence);
                                            w12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = w22Var.a1;
                            if (w22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new f12(w22Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        q12 q12Var3 = new q12(this, context, (byte) 2);
        this.Q1 = q12Var3;
        q12Var3.setFocusable(true);
        q12Var3.setFocusableInTouchMode(true);
        q12Var3.setVisibility(4);
        q12Var3.setScaleX(0.2f);
        q12Var3.setScaleY(0.2f);
        q12Var3.setAlpha(0.0f);
        q12Var3.setClipChildren(false);
        q12Var3.setClipToPadding(false);
        this.d.addView(q12Var3, j0f.e(110, 50, 85));
        y12 y12Var = new y12(this, hvbVar, context);
        this.R1 = y12Var;
        y12Var.setImportantForAccessibility(2);
        q12Var3.addView(y12Var, j0f.e(-1, -1, 119));
        y12Var.setTranslationX(this.w);
        int M10 = pl.M(52.0f);
        int M11 = pl.M(38.0f);
        y12Var.L = M10;
        y12Var.M = M11;
        y12Var.P = pl.M(7.0f);
        y12Var.Q = pl.M(6.0f);
        y12Var.t0 = true;
        y12Var.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i82;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = w22Var.h1;
                        if (!z5) {
                            w22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = w22Var.h1;
                        if (z6) {
                            w22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        w22Var.H0();
                        return;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ws6) {
                                        ws6 ws6Var = (ws6) entry.getValue();
                                        if (ws6Var.d()) {
                                            ws6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof le8) {
                                                    le8 le8Var = (le8) childAt;
                                                    if (le8Var.getPhotoEntry() == ws6Var) {
                                                        le8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                tla.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            w22Var.r1(true);
                            usa usaVar = w22Var.m2;
                            nsa nsaVar2 = w22Var.h2;
                            ok5 ok5Var = w22Var.t2;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            ok5 ok5Var2 = new ok5(w22Var.getContext(), 1);
                            w22Var.t2 = ok5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            ok5Var2.u(pl.U2(ag6.M0(i82, null)));
                            w22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((usaVar.getWidth() / 2.0f) + (usaVar.getX() + (nsaVar2.getMenu().getTranslationX() + nsaVar2.getMenu().getX())))) - pl.M(14.0f)));
                            w22Var.t2.setTranslationY(((nsaVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - pl.M(54.0f));
                            ok5 ok5Var3 = w22Var.t2;
                            ok5Var3.r0 = new fz1(w22Var, ok5Var2, (byte) 4);
                            w22Var.d.addView(ok5Var3, j0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        y12Var.setOnLongClickListener(new bn1(this, context, hvbVar, eVar, (byte) 1));
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        o12 o12Var2 = new o12(this, context, (byte) 1);
        o12Var2.setAlpha(0.0f);
        o12Var2.setScaleX(0.2f);
        o12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        n58 n58Var = new n58(context);
        this.T0 = n58Var;
        this.d.addView(n58Var, j0f.c(-1.0f, -1));
        mm0 mm0Var = new mm0(hvbVar);
        mm0Var.e = new y02(this, (byte) 4);
        mm0Var.c = new y02(this, (byte) 5);
        mm0Var.d = new y02(this, (byte) 6);
        mm0Var.b = new y02(this, (byte) 7);
        float O = pl.O(3.3333333f);
        float O2 = pl.O(0.6666667f);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(1.0f);
        float O4 = pl.O(0.6666667f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        aVar.T(jm0Var5, mm0Var, false);
        nsaVar.a0 = jm0Var5;
        nsaVar.b0 = mm0Var;
        nsaVar.B();
        nsaVar.setMenuGlassColorProvider(x1e.l(hvbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(jm0Var5, mm0Var);
        if (k35Var5 != null && k35Var4 != null) {
            i35 i35Var = new i35(k35Var5, k35Var4);
            jm0 jm0Var6 = new jm0(i35Var, k35Var4, h35Var);
            jm0Var6.k = true;
            int M12 = pl.M(48.0f);
            jm0Var6.d = M12;
            jm0Var6.e = M12;
            jm0Var6.j = this.e;
            nsaVar.B0 = jm0Var6;
            nsaVar.C0 = i35Var;
        }
        mh9Var.h(1L, false);
        this.e.i(this.d);
        n25 n25Var2 = this.e;
        n25Var2.a = new y02(this, (byte) 8);
        if (b25Var != null) {
            n25Var2.p = new y02(this, (byte) 9);
            vq vqVar2 = n25Var2.q;
            if (vqVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                n25Var2.q = obj;
                vqVar = obj;
            } else {
                i2 = -1;
                vqVar = vqVar2;
            }
            vqVar.b = i2;
        }
    }

    public static boolean I(k22 k22Var) {
        if (k22Var != null && k22Var.getImeMode() == 0 && k22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(k22 k22Var) {
        if (k22Var != null) {
            int i = jwb.b;
            Object tag = k22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                jwb.c0(k22Var, true);
                k22Var.i();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public static float j1(k22 k22Var) {
        if (k22Var != null && !k22Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static void z(yy yyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = yyVar.A.isEmpty();
            RectF rectF = yyVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            yyVar.B = Math.max(yyVar.B, f2);
        }
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !bjc.D(user) && !bjc.v(user) && !bjc.z(user) && !bjc.C(user.id) && !bjc.B(user) && !bjc.u(user) && user.id != 489000 && !kh7.K2(user)) {
            return true;
        }
        return false;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            R();
        } else if (i == 3) {
            Q();
        } else if (i == 4) {
            Q();
        } else if (i == 5) {
            Q();
            y12 y12Var = this.R1;
            if (y12Var != null) {
                y12Var.setEphemeralFactor(f);
                y12Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.g4 = f;
            q52 q52Var = this.i2;
            if (q52Var != null && q52Var.e != f) {
                q52Var.e = f;
                q52Var.a();
            }
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.invalidate();
            }
        }
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        q22 q22Var = this.d3;
        if (q22Var != null && !this.A2) {
            boolean x = q22Var.x();
            this.A2 = true;
            re7 re7Var = new re7(this, editTextBoldCursor, z, (byte) 11);
            if (x) {
                j = 200;
            } else {
                j = 0;
            }
            pl.f3(re7Var, j);
        }
    }

    public final void B(k22 k22Var) {
        float j1 = j1(k22Var);
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        float f = this.z3;
        if (f == j1) {
            return;
        }
        if (this.o3.a == 0) {
            this.z3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new z02(this, (byte) 2));
        ofFloat.addListener(new ry(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            lvb.A1(p0, drawable);
            this.f4 = p0;
            N(p0);
            E(true);
            this.d.invalidate();
        }
    }

    public final void C() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.v();
            }
            i++;
        }
        int i2 = this.N2;
        rt7.f(i2).n(this, rt7.V0);
        rt7.f(i2).n(this, rt7.b5);
        rt7.f(i2).n(this, rt7.k5);
        rt7.f(i2).n(this, rt7.H1);
        this.W0 = true;
        t12 t12Var = this.N1;
        if (t12Var != null) {
            t12Var.q();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.q();
        }
    }

    public final void D(yy yyVar) {
        int i;
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.setTranslationY(yyVar.D - yyVar.f);
            View backButton = nsaVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = yyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (yyVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (yyVar.l < 0.5f) {
                z = true;
            }
            nsaVar.setForceSkipTouches(z);
            if (nsaVar.getDoneButton() != null) {
                nsaVar.a0(1.0f - yyVar.l, m0() - pl.M(7.0f), pl.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (!this.N && this.d != null && this.H1 != null) {
            M0();
        }
    }

    public final void E(boolean z) {
        k22 k22Var;
        k22 k22Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        p72 p72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            msa msaVar = nsaVar.c;
            q52 q52Var = this.i2;
            if (q52Var != null && (k22Var = this.H1) != null) {
                k22 k22Var3 = this.I1;
                if (k22Var3 != null && q52Var.d == 0.0f) {
                    k22Var2 = k22Var3;
                } else {
                    k22Var2 = k22Var;
                }
                r22 headerSpec = k22Var2.getHeaderSpec();
                k22 k22Var4 = this.j4;
                boolean z5 = true;
                if (k22Var2 != k22Var4 && (k22Var4 == null || (p72Var = this.w1) == null || ((k22Var2 != (chatAttachAlertPhotoLayout = this.p1) || k22Var4 != p72Var) && (k22Var2 != p72Var || k22Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (q52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !k22Var2.a0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                k22 k22Var5 = this.j4;
                if (k22Var5 != k22Var2) {
                    this.j4 = k22Var2;
                    if (k22Var5 != null) {
                        k22Var5.z(false);
                    }
                    k22Var2.z(true);
                }
                if (q52Var.d >= 0.5f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 || (charSequence = headerSpec.c) == null) {
                    charSequence = headerSpec.a;
                }
                if (!z3 && headerSpec.c != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    runnable = headerSpec.d;
                } else {
                    runnable = headerSpec.b;
                }
                Runnable runnable2 = runnable;
                if (runnable2 == null) {
                    b = 0;
                } else if (z4) {
                    b = headerSpec.e;
                } else {
                    b = 1;
                }
                if (!TextUtils.equals(charSequence, this.k4)) {
                    this.k4 = charSequence;
                    if (z && nsaVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!nsaVar.N()) {
                            nsaVar.setTitle(charSequence);
                            nsaVar.e0(b, msaVar.f);
                        } else {
                            msaVar.h = b;
                            msaVar.e(charSequence, z6, 150L, j63.h);
                            msaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        nsaVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    nsaVar.e0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        nsaVar.setBackButtonImageAnimated(i);
                    } else {
                        nsaVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (nsaVar.getDoneButton() == null) {
                        nsaVar.C(40, ag6.M0(2131751710, null), psa.b, osa.b);
                        nsaVar.a0(1.0f - this.f3.l, m0() - pl.M(7.0f), pl.M(7.0f));
                    }
                    nsaVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    qsa qsaVar = nsaVar.n;
                    if (qsaVar != null) {
                        nsaVar.removeView(qsaVar);
                        nsaVar.n = null;
                        nsaVar.r();
                        nsaVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !k22Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = bjc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = ag6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ag6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = ag6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(ag6.M0(2131747505, "OK"), new qe(this, tL_attachMenuBot, user, (byte) 20));
        xq8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(int i) {
        int i2;
        int i3;
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            s22 s22Var = this.o3;
            if (i == s22Var.a && round == s22Var.b) {
                return;
            }
            for (View view : g0) {
                q12 q12Var = this.B2;
                if (view == q12Var) {
                    i2 = s22Var.b;
                } else {
                    i2 = s22Var.a;
                }
                if (view == q12Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            s22Var.a = i;
            s22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i < k22VarArr.length) {
                k22 k22Var = k22VarArr[i];
                if (k22Var != null) {
                    k22Var.L();
                }
                i++;
            } else {
                this.g3 = true;
                return;
            }
        }
    }

    public final void G() {
        boolean z = false;
        pl.q3(this, 0, false, null);
        if (pl.B(p0()) > 0.721d) {
            z = true;
        }
        pl.k3(this, z);
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        p22 p22Var = this.E2;
        if (p22Var != null) {
            p22Var.f();
        }
    }

    public final void H() {
        k22 k22Var;
        t25 t25Var;
        s62 s62Var;
        int i;
        yy yyVar = this.f3;
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.setRowHeight(yyVar.C);
        }
        o12 o12Var = this.e1;
        if (o12Var != null && (t25Var = this.c1) != null) {
            int left = o12Var.getLeft();
            int top = o12Var.getTop();
            Rect rect = this.f1;
            rect.set(yyVar.h, (int) Math.max(yyVar.u, 0.0f), yyVar.i, (int) Math.ceil(yyVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            t25Var.setBounds(rect);
            t25Var.setAlpha((int) (yyVar.F * 255.0f));
            rect.set(yyVar.h, (int) Math.floor(yyVar.G), yyVar.i, yyVar.e);
            rect.offset(i2, i3);
            t25 t25Var2 = this.d1;
            t25Var2.setBounds(rect);
            t25Var2.setAlpha((int) (yyVar.H * 255.0f));
            o12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (s62Var = chatAttachAlertPhotoLayout.Q) != null && s62Var.getFastScroll() != null && s62Var.getFastScroll().i0 != (i = ((int) (yyVar.E - yyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                s62Var.getFastScroll().i0 = i;
                if (s62Var.e1 != null && s62Var.getMeasuredHeight() != 0) {
                    s62Var.p1();
                    s62Var.o1(s62Var.getTop());
                    s62Var.e1.invalidate();
                }
            }
        }
        D(yyVar);
        p12 p12Var = this.X1;
        if (p12Var != null && p12Var.getVisibility() == 0) {
            u1();
        }
        if (yyVar.m && this.I1 != null) {
            k22 k22Var2 = this.H1;
            float f = yyVar.u - yyVar.q;
            if (k22Var2.getTranslationY() != f) {
                k22Var2.setTranslationY(f);
                k22Var2.t();
            }
            k22 k22Var3 = this.I1;
            float f2 = yyVar.u - yyVar.k[1];
            if (k22Var3.getTranslationY() != f2) {
                k22Var3.setTranslationY(f2);
                k22Var3.t();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                k22Var = this.H1;
            } else {
                k22Var = this.I1;
            }
            if (k22Var != null) {
                k22Var.R(yyVar);
            }
        }
        this.d.invalidate();
    }

    public final void H0() {
        ly0 ly0Var;
        e97 e97Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (e97Var != null && e97Var.q5() && !ne2.z(i, 24, e97.B0(this.L2.k)) && (eVar instanceof bw1)) {
            bw1 bw1Var = (bw1) eVar;
            qb7 qb7Var = bw1Var.y5;
            if (qb7Var == null) {
                qb7Var = qb7.b(this.L2.k.suggested_post);
            }
            if (!o4b.R(i, qb7Var.a)) {
                bw1Var.wc(qb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            pl.B3(this.A0);
            pl.B3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!kh7.s1(i).N3() && kh7.s1(i).n4.s1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof bw1)) {
            bw1 bw1Var2 = (bw1) eVar;
            if (bw1Var2.W7()) {
                ghd I = rj.I(getContext(), bw1Var2.a(), new y02(this, (byte) 13), this.a);
                if (I != null) {
                    ly0Var = (ly0) I.a;
                } else {
                    ly0Var = null;
                }
                this.n1 = ly0Var;
                return;
            }
        }
        k22 k22Var = this.H1;
        if (k22Var != this.p1 && k22Var != this.w1) {
            if (!k22Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    public final void I0(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !L()) {
                if (eVar != null) {
                    activity = eVar.getParentActivity();
                } else {
                    activity = null;
                }
                if (activity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
            }
        } else if (i == 6 && pl.J1(eVar)) {
            if (this.u1 == null) {
                c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = c62Var;
                this.F1[5] = c62Var;
                a62 a62Var = this.v4;
                if (a62Var != null) {
                    c62Var.setDelegate(a62Var);
                } else if (eVar instanceof bw1) {
                    c62Var.setDelegate(new y02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    @Override
    public final void J(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        hvb hvbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(3, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            g32 g32Var = new g32(this, hvbVar, getContext());
            this.r1 = g32Var;
            this.F1[3] = g32Var;
            g32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new y02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            g32 g32Var2 = this.r1;
            if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            g32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final void K() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.U2;
        hvb hvbVar = this.a;
        if (!z2) {
            k92 k92Var = new k92(5, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        if (this.q1 == null) {
            j42 j42Var = new j42(this, hvbVar, getContext());
            this.q1 = j42Var;
            this.F1[2] = j42Var;
            j42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new d22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            j42 j42Var2 = this.q1;
            if (chat != null && !ne2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            j42Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        if ((eVar instanceof bw1) && ((bw1) eVar).V4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        hvb hvbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(4, this, hvbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            c52 c52Var = new c52(i, this, hvbVar, getContext());
            this.v1 = c52Var;
            this.F1[4] = c52Var;
            c52Var.setDelegate(new e22(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof bw1) {
                TLRPC.Chat chat = ((bw1) eVar).e;
                c52 c52Var2 = this.v1;
                if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i2 = -1;
                }
                c52Var2.setMaxSelectedFiles(i2);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                c52 c52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                c52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        c52 c52Var4 = this.v1;
        c52Var4.r0 = this.O0;
        if (z) {
            d1(c52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            return ChatActivityEnterView.O(this.N2, ((bw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && I(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, j63.h);
            }
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            k22 k22Var = this.I1;
            if (k22Var == null) {
                k22Var = this.H1;
            }
            if ((k22Var instanceof r32) && (customActionBarColorKey = ((r32) k22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = lvb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        h35 h35Var = this.J4;
        if (h35Var.b != i) {
            h35Var.a(i);
            o1();
            o12 o12Var = this.e1;
            if (o12Var != null) {
                o12Var.invalidate();
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = pl.M(configuration.screenWidthDp);
            i2 = pl.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= pl.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return pl.M(f);
    }

    public final void O() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        r12 r12Var = this.C2;
        if (r12Var == null) {
            return;
        }
        int childCount = r12Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            r12Var.getChildAt(i9);
        }
        boolean z2 = this.h3;
        if (z2) {
            i = lvb.Yg;
        } else {
            i = lvb.j5;
        }
        dy0 dy0Var = this.v2;
        hvb hvbVar = this.a;
        jwb.X(dy0Var, i, hvbVar);
        if (z2) {
            i2 = lvb.Yg;
        } else {
            i2 = lvb.j5;
        }
        int v0 = lvb.v0(i2, hvbVar);
        if (this.X3 && v0 == this.W3) {
            z = false;
        } else {
            z = true;
        }
        this.X3 = true;
        this.W3 = v0;
        s7 s7Var = this.q2;
        if (z) {
            s7Var.setIconColor(v0);
        }
        Drawable background = s7Var.getBackground();
        if (z2) {
            i3 = lvb.Zg;
        } else {
            i3 = lvb.I5;
        }
        lvb.A1(lvb.v0(i3, hvbVar), background);
        int i10 = lvb.E8;
        s7Var.O(lvb.v0(i10, hvbVar), false);
        s7Var.O(lvb.v0(i10, hvbVar), true);
        s7Var.I(lvb.v0(lvb.G8, hvbVar));
        s7 s7Var2 = this.s2;
        if (s7Var2 != null && z) {
            s7Var2.setIconColor(v0);
        }
        s7 s7Var3 = this.u2;
        if (s7Var3 != null) {
            if (z) {
                s7Var3.setIconColor(v0);
            }
            Drawable background2 = s7Var3.getBackground();
            if (z2) {
                i7 = lvb.Zg;
            } else {
                i7 = lvb.I5;
            }
            lvb.A1(lvb.v0(i7, hvbVar), background2);
        }
        t12 t12Var = this.N1;
        hvb hvbVar2 = t12Var.M;
        iw3 iw3Var = t12Var.a;
        int i11 = t12Var.L;
        if (i11 == 0) {
            iw3Var.setHintTextColor(lvb.v0(lvb.H6, hvbVar2));
            int i12 = lvb.G6;
            iw3Var.setCursorColor(lvb.v0(i12, hvbVar2));
            iw3Var.setTextColor(lvb.v0(i12, hvbVar2));
        } else if (i11 != 2 && i11 != 3) {
            iw3Var.setHintTextColor(lvb.v0(lvb.t5, hvbVar2));
            iw3Var.setTextColor(lvb.v0(lvb.j5, hvbVar2));
        } else {
            iw3Var.setHintTextColor(-1929379841);
            iw3Var.setTextColor(-1);
            iw3Var.setCursorColor(-1);
            iw3Var.setHandlesColor(-1);
            iw3Var.setHighlightColor(822083583);
            iw3Var.E = -1;
        }
        t12Var.c.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.Oe, hvbVar2), PorterDuff.Mode.MULTIPLY));
        jw3 jw3Var = t12Var.d;
        if (jw3Var != null) {
            jw3Var.updateColors();
        }
        jwb.l(r12Var, 21, lvb.A5, hvbVar);
        if (z2) {
            i4 = lvb.Yg;
        } else {
            i4 = lvb.j5;
        }
        a aVar = this.g2;
        jwb.l(aVar, 1, i4, hvbVar);
        if (z2) {
            i5 = lvb.Zg;
        } else {
            i5 = lvb.I5;
        }
        jwb.l(aVar, 3, i5, hvbVar);
        if (z2) {
            i6 = lvb.Yg;
        } else {
            i6 = lvb.j5;
        }
        jwb.l(aVar, 5, i6, hvbVar);
        v1();
        int p0 = p0();
        lvb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i8 < k22VarArr.length) {
                k22 k22Var = k22VarArr[i8];
                if (k22Var != null) {
                    k22Var.i();
                }
                i8++;
            } else {
                G();
                return;
            }
        }
    }

    public final void P(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.P(boolean):void");
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        f22 f22Var = this.d;
        if (f22Var != null) {
            f22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof axa) {
                ((axa) obj).d();
            }
        }
        K();
        k22 k22Var = this.j4;
        this.j4 = null;
        if (k22Var != null) {
            k22Var.z(false);
        }
        S();
        nsa nsaVar = this.h2;
        if (nsaVar != null) {
            nsaVar.v(false);
        }
        this.q1 = null;
        this.y1 = null;
        this.r1 = null;
        this.s1 = null;
        this.t1 = null;
        this.u1 = null;
        this.v1 = null;
        this.C1 = null;
        this.A1 = null;
        this.z1 = null;
        this.B1 = null;
        this.x1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.G1;
            if (i >= longSparseArray.size()) {
                break;
            }
            r32 r32Var = (r32) longSparseArray.valueAt(i);
            if (r32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(r32Var)) {
                    arrayList.add(r32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i2 >= k22VarArr.length) {
                break;
            }
            k22 k22Var2 = k22VarArr[i2];
            if (k22Var2 != null) {
                k22Var2.v();
                this.d.removeView(k22VarArr[i2]);
                k22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.D1) {
            this.D1 = false;
            this.E1 = 0.0f;
            e eVar = this.k1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = zoc.a;
                poc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = kte.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        at4.d(this.O1, wub.C(f2, f3, a, f));
    }

    public final void Q0() {
        f22 f22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        s22 s22Var = this.o3;
        s22Var.a = 0;
        s22Var.b = 0;
        s22Var.c = 0;
        s22Var.d = 0;
        s22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.G();
        }
        this.v3 = false;
        k22 k22Var2 = this.H1;
        if (k22Var2 != null) {
            k22Var2.E();
        }
        k22 k22Var3 = this.I1;
        if (k22Var3 != null && k22Var3 != this.H1) {
            k22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (f22Var = this.d) != null) {
            f22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        t12 t12Var = this.N1;
        if (t12Var != null && this.G4 != null) {
            l1();
        }
        if (t12Var != null) {
            t12Var.s(false);
            t12Var.e();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.s(false);
            w12Var.e();
        }
    }

    public final void R() {
        y12 y12Var = this.R1;
        q12 q12Var = this.Q1;
        p12 p12Var = this.X1;
        if (p12Var != null && p12Var.getVisibility() == 0 && p12Var.getAlpha() != 0.0f) {
            float f = this.s0.e;
            float abs = Math.abs(pl.T1(-1.0f, 1.0f, f));
            y12Var.setAlpha(abs * abs * abs * abs);
            q12Var.setTranslationY(pl.T1(0.0f, ((p12Var.getTranslationY() + p12Var.getTop()) - q12Var.getTop()) + pl.M(8.0f), j63.j.getInterpolation(f)));
            return;
        }
        q12Var.setTranslationY(0.0f);
        y12Var.setAlpha(1.0f);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            bw1 bw1Var = (bw1) eVar;
            TLRPC.Chat chat = bw1Var.e;
            if (bw1Var.h() != null || ((ne2.T(chat) && chat.megagroup) || !ne2.T(chat))) {
                SharedPreferences.Editor edit = kh7.s1(this.N2).Z3.edit();
                edit.putBoolean("silent_" + bw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.u0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        k22 k22Var = this.H1;
        if (k22Var != null) {
            i3 = k22Var.getSelectedItemsCount();
        }
        return rj.Y(this.N2, k0, f0() + i3, new fkc() {
            @Override
            public final void a(Object obj) {
                w22 w22Var = w22.this;
                w22Var.M2 = true;
                w22Var.d3.u0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        nsa nsaVar = this.h2;
        if (nsaVar != null && nsaVar.N) {
            nsaVar.w(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        ql1 ql1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(ql1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(ql1Var);
        }
    }

    public final void T() {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        boolean z2;
        int i2;
        ?? r17;
        float f4;
        p12 p12Var;
        ?? r5;
        float f5;
        float f6;
        float M;
        float f7;
        float f8;
        boolean z3;
        float f9;
        float f10;
        float f11;
        s12 s12Var;
        if (this.d != null && this.H1 != null && !this.c4) {
            yy yyVar = this.f3;
            yyVar.K = 0;
            RectF rectF = yyVar.A;
            RectF rectF2 = yyVar.y;
            int[] iArr = yyVar.b;
            float[] fArr = yyVar.k;
            yyVar.C = N0();
            uy uyVar = this.b;
            yyVar.a(uyVar.getWidth());
            yyVar.c = uyVar.getHeight();
            yyVar.d = this.d.getWidth();
            yyVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            yyVar.f = i;
            yyVar.g = this.T.e;
            int i3 = this.w;
            yyVar.h = i3;
            yyVar.i = this.d.getWidth() - i3;
            yyVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (yyVar.f + iArr[i4]) - yyVar.j;
            }
            k22 k22Var = this.I1;
            if (k22Var != null && ((this.H1 instanceof p72) || (k22Var instanceof p72))) {
                z = true;
            } else {
                z = false;
            }
            yyVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            yyVar.s = f;
            q52 q52Var = this.i2;
            if (q52Var != null) {
                f2 = q52Var.d;
            } else {
                f2 = 0.0f;
            }
            yyVar.l = f2;
            yyVar.a(this.g4);
            if (yyVar.m) {
                float f13 = yyVar.p;
                f3 = (pl.M(78.0f) * yyVar.o) + tg4.A(fArr[1], f13, yyVar.n, f13);
            } else if (yyVar.r) {
                float f14 = fArr[0];
                f3 = tg4.A(fArr[1], f14, yyVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = yyVar.l;
            yyVar.u = tg4.A(0.0f, max, f15, max) - yyVar.t;
            yyVar.v = 1.0f - f15;
            int i5 = this.f4;
            yyVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            yyVar.x = z2;
            int M2 = pl.M(7.0f);
            rectF2.setEmpty();
            yyVar.z = 0.0f;
            p12 p12Var2 = this.X1;
            if (p12Var2 != null && p12Var2.getVisibility() == 0 && p12Var2.getAlpha() > 0.0f) {
                float s0 = s0(yyVar) + p12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(p12Var2.getX() + f16, s0 + f16, (p12Var2.getX() + p12Var2.getWidth()) - f16, (s0 + p12Var2.getHeight()) - f16);
                yyVar.z = p12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            yyVar.B = 0.0f;
            q12 q12Var = this.B2;
            if (q12Var != null) {
                p12Var = p12Var2;
                z(yyVar, q12Var, q12Var.getY(), M2, M2, q12Var.getAlpha());
            } else {
                p12Var = p12Var2;
            }
            q12 q12Var2 = this.M1;
            if (q12Var2 != null && (s12Var = this.L1) != null && s12Var.getAlpha() > 0.0f) {
                z(yyVar, q12Var2, q12Var2.getY(), M2 + s12Var.getTop() + ((int) this.Z2), 0, q12Var2.getAlpha() * s12Var.getAlpha());
            }
            q12 q12Var3 = this.Q1;
            if (q12Var3 != null) {
                if (p12Var != null && p12Var.getVisibility() == 0 && p12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    z(yyVar, q12Var3, q12Var3.getTop(), 0, 0, (f4 - f11) * q12Var3.getAlpha());
                }
            }
            vn vnVar = this.I2;
            if (vnVar != null) {
                int i6 = i2;
                z(yyVar, vnVar, vnVar.getY(), i6 == 1 ? 1 : 0, i2, vnVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            yyVar.a((int) this.a0);
            yyVar.D = Math.max(yyVar.f, yyVar.u - pl.M(f4));
            k22 k22Var2 = this.I1;
            if (k22Var2 == null || q52Var == null || q52Var.d != 0.0f) {
                k22Var2 = this.H1;
            }
            if (this.H1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            k22 k22Var3 = this.I1;
            if (k22Var3 != null) {
                if (yyVar.m) {
                    f9 = yyVar.n;
                } else if (yyVar.r) {
                    f9 = yyVar.s;
                } else {
                    f9 = f4;
                }
                if (k22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = tg4.A(f10, f5, f9, f5);
            }
            float M3 = pl.M(6.0f) + N0() + yyVar.f;
            if (!rectF2.isEmpty()) {
                M3 = tg4.A(rectF2.bottom + pl.M(5.33f), M3, yyVar.z, M3);
            }
            yyVar.E = M3;
            if (!k22Var2.l() && q52Var != null && q52Var.h && q52Var.g) {
                f6 = q52Var.d;
            } else {
                f6 = 0.0f;
            }
            yyVar.F = f6;
            if (rectF.isEmpty()) {
                M = yyVar.e;
            } else {
                M = rectF.top - pl.M(9.0f);
            }
            yyVar.G = M;
            yyVar.H = yyVar.B * f5;
            k22 k22Var4 = this.H1;
            k22 k22Var5 = this.I1;
            yyVar.a(iArr[r5]);
            yyVar.a(iArr[r17]);
            yyVar.a(yyVar.c);
            yyVar.a(yyVar.d);
            yyVar.a(yyVar.e);
            yyVar.a(yyVar.f);
            yyVar.a(yyVar.g);
            yyVar.a(yyVar.h);
            yyVar.a(yyVar.i);
            yyVar.a(yyVar.j);
            yyVar.a(fArr[r5]);
            yyVar.a(fArr[r17]);
            yyVar.a(yyVar.l);
            if (yyVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            yyVar.a(f7);
            yyVar.a(yyVar.n);
            yyVar.a(yyVar.o);
            yyVar.a(yyVar.p);
            yyVar.a(yyVar.q);
            if (yyVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            yyVar.a(f8);
            yyVar.a(yyVar.s);
            yyVar.a(yyVar.t);
            yyVar.a(yyVar.u);
            yyVar.a(yyVar.v);
            yyVar.a(yyVar.w >>> 16);
            yyVar.a(yyVar.w & 65535);
            if (yyVar.x) {
                f12 = f4;
            }
            yyVar.a(f12);
            yyVar.a(rectF2.left);
            yyVar.a(rectF2.top);
            yyVar.a(rectF2.right);
            yyVar.a(rectF2.bottom);
            yyVar.a(yyVar.z);
            yyVar.a(rectF.left);
            yyVar.a(rectF.top);
            yyVar.a(rectF.right);
            yyVar.a(rectF.bottom);
            yyVar.a(yyVar.B);
            yyVar.a(yyVar.C);
            yyVar.a(yyVar.D);
            yyVar.a(yyVar.E);
            yyVar.a(yyVar.F);
            yyVar.a(yyVar.G);
            yyVar.a(yyVar.H);
            if (k22Var4 == yyVar.M && k22Var5 == yyVar.N && yyVar.K == yyVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= yyVar.K) {
                        break;
                    } else if (Float.compare(yyVar.I[i7], yyVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = yyVar.J;
            yyVar.J = yyVar.I;
            yyVar.I = fArr2;
            yyVar.L = yyVar.K;
            yyVar.M = k22Var4;
            yyVar.N = k22Var5;
            if (z3) {
                yyVar.a++;
                this.c4 = r17;
                try {
                    H();
                } finally {
                    this.c4 = r5;
                }
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.s0.a(z, z2);
        pw3 j0 = j0();
        this.h1 = z;
        pw3 j02 = j0();
        int i2 = 0;
        if (this.M1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        k22 k22Var = this.H1;
        if (k22Var != this.p1 && k22Var != this.w1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.h1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        p12 p12Var = this.X1;
        float f3 = 1.0f;
        s12 s12Var = this.L1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            p12Var.setVisibility(i3);
            ViewPropertyAnimator animate = p12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setUpdateListener(new z02(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final w22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    w22 w22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                w22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            return;
                    }
                }
            }).start();
            s12Var.setVisibility(0);
            ViewPropertyAnimator animate2 = s12Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = s12Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(j63Var).setUpdateListener(new z02(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final w22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    w22 w22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                w22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            return;
                    }
                }
            }).start();
        } else {
            if (z5 && z3) {
                i = 0;
            } else {
                i = 8;
            }
            p12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            p12Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            s12Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = s12Var.getMeasuredHeight();
            }
            s12Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            s12Var.setVisibility(i2);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(pm.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        pl.e3(new tr0(this, (byte) 1));
    }

    public final void U() {
        mc1 mc1Var = new mc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = mc1Var;
        mc1Var.p(new p35(this));
        f22 f22Var = this.d;
        f22Var.addView(this.G4, f22Var.indexOfChild(this.M1), j0f.e(-1, -1, 83));
        mc1 mc1Var2 = this.G4;
        mc1Var2.getAdapter().c = false;
        mc1Var2.getAdapter().d = false;
        mc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof bw1) {
            mc1Var2.getAdapter().n0 = false;
            bw1 bw1Var = (bw1) eVar;
            a67 adapter = mc1Var2.getAdapter();
            bw1Var.h();
            TLRPC.Chat chat = bw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            mc1Var2.getAdapter().V(bw1Var.s8);
            a67 adapter2 = mc1Var2.getAdapter();
            if (bw1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            mc1Var2.getAdapter().n0 = true;
            mc1Var2.getAdapter().V(null);
            mc1Var2.getAdapter().f0 = false;
        }
        mc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, e97 e97Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (e97Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == e97Var && this.K2 == i) {
            return;
        }
        this.L2 = e97Var;
        if (e97Var != null && e97Var.A2()) {
            if (this.L2.J3()) {
                i = 2;
            } else if (this.L2.V2()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.K2 = i;
        if (this.L2 != null) {
            this.W2 = 1;
            this.X2 = false;
        } else {
            this.W2 = -1;
            this.X2 = true;
        }
        this.E2.f();
        m1(0);
    }

    public final void V() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r32 r32Var = (r32) arrayList.get(size);
            if ((r32Var != this.H1 || this.N) && r32Var != this.I1) {
                arrayList.remove(size);
                r32Var.v();
                ViewParent parent = r32Var.getParent();
                f22 f22Var = this.d;
                if (parent == f22Var) {
                    f22Var.removeView(r32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        p52 p52Var = this.C1;
        if (p52Var != null) {
            p52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        boolean z3;
        f22 f22Var;
        float f;
        dn0 dn0Var = this.h4;
        if (dn0Var.f == z) {
            ta4 ta4Var = dn0Var.h;
            if (ta4Var != null && ta4Var.h) {
                return;
            }
            float f2 = dn0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (f22Var = this.d) != null && f22Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i4 = !z3;
        try {
            dn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        qd qdVar = this.E4;
        if (qdVar != null) {
            this.E4 = null;
            qdVar.dismiss();
        }
        o82 o82Var = this.s1;
        if (o82Var != null) {
            qd qdVar2 = o82Var.x1;
            if (qdVar2 != null) {
                o82Var.x1 = null;
                qdVar2.dismiss();
            }
            e51 e51Var = o82Var.w1;
            if (e51Var != null && e51Var.isShowing()) {
                e51Var.X();
                e51Var.C0();
            }
        }
        o82 o82Var2 = this.t1;
        if (o82Var2 != null) {
            qd qdVar3 = o82Var2.x1;
            if (qdVar3 != null) {
                o82Var2.x1 = null;
                qdVar3.dismiss();
            }
            e51 e51Var2 = o82Var2.w1;
            if (e51Var2 != null && e51Var2.isShowing()) {
                e51Var2.X();
                e51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        qy1 qy1Var = this.m1;
        if (qy1Var != null) {
            this.m1 = null;
            qy1Var.f(false);
        }
        ly0 ly0Var = this.n1;
        if (ly0Var != null) {
            this.n1 = null;
            if (ly0Var.isShowing()) {
                ly0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        t12 t12Var = this.N1;
        if (t12Var != null) {
            pl.v1(t12Var.getEditText());
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            pl.v1(w12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                pl.r(p1Var);
                this.O = null;
            }
            this.P = false;
            c();
            if (!this.N) {
                this.N = true;
                DialogInterface.OnDismissListener onDismissListener = this.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.B4 = true;
            try {
                d();
            } finally {
                this.B4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.v0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(int i) {
        int i2;
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            f22 f22Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (f22Var != null) {
                i2 = f22Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(f22Var, property, pl.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, go.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(j63.g);
            this.y.addListener(new ry(this, (byte) 0));
            rt7.e().k(rt7.l1, 512);
            this.y.start();
        }
        this.H1.x(i);
    }

    public final void Y0(String str) {
        boolean z = true;
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.b2 = false;
        this.Q2 = false;
        this.B2.setVisibility(8);
        this.v2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            w22 w22Var = chatAttachAlertPhotoLayout.d;
            if (w22Var.Z1 == 0 || w22Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.v1 = z;
        }
    }

    public final void Z(k22 k22Var) {
        p72 p72Var = this.w1;
        if (k22Var == p72Var) {
            p72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = p72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                p72Var.d0 = null;
            }
            p72Var.O.setAlpha(0.0f);
            p72Var.V = null;
            o72 o72Var = p72Var.M;
            ArrayList arrayList = o72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    m72 m72Var = (m72) arrayList2.get(i2);
                    rwa rwaVar = m72Var.s;
                    if (rwaVar != null) {
                        rwaVar.b(m72Var.O.z);
                        m72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            o72Var.c.clear();
            o72Var.h = new ArrayList();
            o72Var.d = new HashMap();
            o72Var.requestLayout();
            p72Var.f0();
        }
        k22Var.setVisibility(8);
        if (k22Var != this.p1) {
            ViewParent parent = k22Var.getParent();
            f22 f22Var = this.d;
            if (parent == f22Var) {
                f22Var.removeView(k22Var);
            }
        }
        k22Var.B();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        pl.i2(ag6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.Q2 && !this.P2) {
            L();
        }
    }

    public final void a0(int i) {
        this.b2 = true;
        this.B2.setVisibility(0);
        this.I0 = true;
        this.J0 = i;
        this.Z1 = (byte) 0;
        this.G0 = false;
        this.H0 = false;
        this.K0 = null;
        s7 s7Var = this.w2;
        if (s7Var != null) {
            this.v2.setTranslationY(0.0f);
            s7Var.setVisibility(8);
        }
    }

    public final void a1(long r20, java.lang.String r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = ag6.M0(2131752079, null);
        dy0 dy0Var = this.v2;
        dy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        s7 s7Var = this.w2;
        if (s7Var != null) {
            dy0Var.setTranslationY(-pl.M(8.0f));
            s7Var.setVisibility(0);
            s7Var.setClickable(true);
            s7Var.setAlpha(1.0f);
            s7Var.setScaleX(1.0f);
            s7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof bw1) && ne2.V(((bw1) eVar).e)) {
            new c41(this.y2, this.a).f(kh7.s1(this.N2).n4.s1.f(), new fz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            axa axaVar = this.R3;
            if (axaVar != null) {
                axaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(r22 r22Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (this.Z1 == 0 && !this.c2 && !this.G0 && !this.O0) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        if (z) {
            r22Var.c = ag6.M0(2131753943, null);
            r22Var.d = new tr0(this, (byte) 2);
            r22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            dy0 dy0Var = this.v2;
            if (dy0Var != null) {
                charSequence = dy0Var.getText();
            }
            r22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                r22Var.d = new tr0(this, (byte) 3);
                r22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (!z && chatAttachAlertPhotoLayout != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((z3 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z3 && !this.G0 && !this.c2 && ((this.Z1 != 0 || !this.x2) && (this.P2 || this.Q2)))) {
            z4 = true;
        } else {
            z4 = false;
        }
        r22Var.g = z4;
        if (z3 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z5 = true;
                r22Var.h = z5;
                if (z3 || !this.H0 || this.w2 == null) {
                    z6 = false;
                }
                r22Var.i = z6;
            }
        }
        z5 = false;
        r22Var.h = z5;
        if (z3) {
        }
        z6 = false;
        r22Var.i = z6;
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        t12 t12Var;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        k22 k22Var;
        float f10;
        float M;
        long M1;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float M2;
        this.t0.a(z, true);
        q12 q12Var = this.M1;
        if (q12Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        q12Var.setTag(num);
        t12 t12Var2 = this.N1;
        if (t12Var2.getEditText().isFocused()) {
            j(t12Var2.getEditText());
        }
        t12Var2.m(true);
        this.Y1.m(true);
        q52 q52Var = this.i2;
        q12 q12Var2 = this.B2;
        q12 q12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                q12Var.setVisibility(0);
            }
            q12Var3.setVisibility(0);
        } else if (this.b2 && !q52Var.f) {
            q12Var2.setVisibility(0);
        }
        k22 k22Var2 = this.H1;
        if ((k22Var2 == this.p1 || k22Var2 == this.w1) && this.h1) {
            z4 = true;
        } else {
            z4 = false;
        }
        p12 p12Var = this.X1;
        s12 s12Var = this.L1;
        y12 y12Var = this.R1;
        float f20 = 1.0f;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z4) {
                p12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(s12Var, property, f12));
            if (z && !z4) {
                s12Var.setVisibility(0);
                t12Var = t12Var2;
                arrayList.add(ObjectAnimator.ofFloat(s12Var, View.TRANSLATION_Y, 0.0f));
            } else {
                t12Var = t12Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(y12Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(y12Var, property3, f18));
            if (q52Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = pl.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(q12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = pl.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new z02(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z4, (byte) 3));
            this.V1.start();
            i = 0;
        } else {
            t12Var = t12Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            s12Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                s12Var.setVisibility(0);
                f3 = 0.0f;
                s12Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            q12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            q12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            q12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            p12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            p12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            y12Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            y12Var.setScaleY(f9);
            if (q52Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = pl.M(48.0f);
                }
                q12Var.setTranslationY(M);
            } else if (this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                if (z) {
                    f10 = pl.M(84.0f);
                } else {
                    f10 = f3;
                }
                q12Var2.setTranslationY(f10);
            }
            if (!z) {
                q12Var.setVisibility(4);
                q12Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        y12Var.g(i, z2);
        if (this.L2 != null) {
            M1 = 0;
        } else {
            M1 = kh7.s1(this.N2).M1(k0());
        }
        y12Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
        int max = Math.max(pl.M(48.0f), y12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            t12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        q22 q22Var = this.d3;
        if (q22Var != null && !this.B4) {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            q22Var.o(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        k22 k22Var;
        if (this.E == 1) {
            yy yyVar = this.f3;
            float f = yyVar.t;
            axa axaVar = this.R3;
            if (axaVar != null) {
                this.R3 = null;
                axaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            c22 c22Var = this.Q3;
            c22Var.getClass();
            c22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            no1 no1Var = this.T3;
            this.T3 = null;
            if (no1Var != null) {
                no1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (k22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new tk(this, k22Var, (byte) 7));
                ofFloat.addListener(new v5(this, k22Var, (byte) 14));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(j63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            yyVar.t = 0.0f;
            k22 k22Var2 = this.H1;
            if (k22Var2 != null) {
                k22Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(k22 k22Var) {
        long j = this.f2;
        k92 k92Var = this.U0;
        if (k22Var == k92Var) {
            j = k92Var.L;
        } else if (k22Var == this.p1) {
            j = 1;
        } else if (k22Var == this.r1) {
            j = 3;
        } else if (k22Var == this.v1) {
            j = 4;
        } else if (k22Var == this.q1) {
            j = 5;
        } else if (k22Var == this.u1) {
            j = 6;
        } else if (k22Var == this.s1) {
            j = 9;
        } else if (k22Var == this.x1) {
            j = 10;
        } else if (k22Var == this.y1) {
            j = 11;
        } else if (k22Var == this.t1) {
            j = 12;
        } else if (k22Var == this.z1) {
            j = 14;
        } else if (k22Var == this.A1) {
            j = 13;
        } else if (k22Var == this.B1) {
            j = 16;
        } else if (k22Var == this.C1) {
            j = 17;
        }
        e1(k22Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.V0 && i != rt7.b5 && i != rt7.H1) {
            if (i == rt7.k5) {
                this.L0 = kh7.s1(nic.t0).H0();
                return;
            }
            return;
        }
        p22 p22Var = this.E2;
        if (p22Var != null) {
            p22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        w12 w12Var;
        t12 t12Var;
        if (!this.H1.w() && !this.N) {
            k22 k22Var = this.H1;
            p52 p52Var = this.C1;
            if (k22Var == p52Var && p52Var != null && !p52Var.W && p52Var.a1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.D1 = z;
            if (!z && (t12Var = this.N1) != null) {
                j(t12Var.getEditText());
            }
            if (!this.D1 && (w12Var = this.Y1) != null) {
                j(w12Var.getEditText());
            }
            e eVar = this.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.F4;
            hvb hvbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, eVar.getParentActivity());
                    String M0 = ag6.M0(2131751356, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131751357, null);
                    alertDialog$Builder.j(ag6.M0(2131751363, null), new y02(this, (byte) 0));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), new y02(this, (byte) 3));
                    qdVar.setOnCancelListener(new bt0(this, (byte) 3));
                    qdVar.O = new o1(this, (byte) 14);
                    this.E4 = qdVar;
                    qdVar.show();
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.q7, hvbVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                k22[] k22VarArr = this.F1;
                if (i >= k22VarArr.length) {
                    break;
                }
                k22 k22Var2 = k22VarArr[i];
                if (k22Var2 != null && this.H1 != k22Var2) {
                    k22Var2.w();
                }
                i++;
            }
            pl.q3(this, mo2.o(lvb.v0(lvb.a7, hvbVar), 0), true, new y02(this, (byte) 14));
            if (eVar != null) {
                pl.n3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.N) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                u(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    pl.e3(new fz1(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                pl.f3(new qt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(k22 k22Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        c72 c72Var;
        c72 c72Var2;
        r32 r32Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        w22 w22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (w22Var.z2 == null && w22Var.I1 == null && w22Var.V1 == null) {
            k22 k22Var2 = w22Var.H1;
            if (k22Var2 == k22Var) {
                k22Var2.V();
                return;
            }
            o82 o82Var = w22Var.t1;
            e eVar = w22Var.k1;
            if (k22Var == o82Var && !nic.h(w22Var.N2).p()) {
                new mr8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            w22Var.w0.a(z2, z);
            w22Var.y0.h(Long.valueOf(j), z);
            w22Var.H2 = false;
            w22Var.F2 = false;
            w22Var.J2 = 0.0f;
            w22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = w22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            q12 q12Var = w22Var.B2;
            q12Var.setAlpha(1.0f);
            q12Var.setTranslationY(w22Var.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = w22Var.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((r32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            w22Var.f2 = j;
            r12 r12Var = w22Var.C2;
            int childCount = r12Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = r12Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof m22) {
                    ((m22) childAt).b(true);
                } else if (childAt instanceof l22) {
                    ((l22) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            w22Var.I1 = k22Var;
            nsa nsaVar = w22Var.h2;
            if (nsaVar != null) {
                nsaVar.v(false);
            }
            q52 q52Var = w22Var.i2;
            if (q52Var.d == f3) {
                w22Var.p1(w22Var.I1);
            }
            if (w22Var.I1.q() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (q52Var.g != z3) {
                q52Var.g = z3;
                q52Var.a();
            }
            w22Var.S();
            w22Var.H1.C();
            k22 k22Var3 = w22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
            if (k22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            w22Var.I1.T(w22Var.H1);
            w22Var.I1.setVisibility(0);
            w22Var.B(w22Var.I1);
            w22Var.K();
            if (k22Var.getParent() != null) {
                w22Var.d.removeView(w22Var.I1);
            }
            int indexOfChild = w22Var.d.indexOfChild(w22Var.H1);
            if (w22Var.I1.getParent() != w22Var.d) {
                O0(w22Var.I1);
                f22 f22Var = w22Var.d;
                k22 k22Var4 = w22Var.I1;
                if (k22Var4 != w22Var.u1) {
                    indexOfChild++;
                }
                f22Var.addView(k22Var4, indexOfChild, j0f.c(-1.0f, -1));
            }
            tr0 tr0Var = new tr0(w22Var, (byte) 7);
            k22 k22Var5 = w22Var.H1;
            boolean z4 = k22Var5 instanceof p72;
            c22 c22Var = w22Var.j1;
            if (!z4 && !(w22Var.I1 instanceof p72)) {
                if (z) {
                    AnimatorSet animatorSet = w22Var.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        w22Var.p2 = null;
                    }
                    w22Var.S0 = false;
                    if (q52Var.f) {
                        q52Var.f = false;
                        w22Var.u0.a(false, true);
                        if (w22Var.b2 && w22Var.M1.getTag() == null) {
                            q12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            pl.n3(w22Var, eVar.isLightStatusBar());
                        }
                    }
                    w22Var.T();
                    yy yyVar = w22Var.f3;
                    yyVar.p = Math.max(yyVar.k[0], f3);
                    yyVar.q = yyVar.u;
                    yyVar.n = f3;
                    yyVar.o = f3;
                    yyVar.m = true;
                    w22Var.I1.setAlpha(f3);
                    k22 k22Var6 = w22Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(w22Var.H1, c22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(q52Var, q52.i, q52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(j63.f);
                    w22Var = this;
                    animatorSet2.addListener(new b22(w22Var, yyVar, tr0Var, k22Var6, (byte) 0));
                    w22Var.z2 = animatorSet2;
                    k22 k22Var7 = w22Var.H1;
                    c22Var.getClass();
                    c22Var.a(k22Var7, valueOf);
                    animatorSet2.start();
                } else {
                    k22Var5.setAlpha(f3);
                    tr0Var.run();
                    w22Var.u1();
                    w22Var.d.invalidate();
                }
            } else {
                int max = Math.max(w22Var.I1.getWidth(), w22Var.H1.getWidth());
                k22 k22Var8 = w22Var.I1;
                if (k22Var8 instanceof p72) {
                    k22Var8.setTranslationX(max);
                    k22 k22Var9 = w22Var.H1;
                    if ((k22Var9 instanceof ChatAttachAlertPhotoLayout) && (c72Var2 = ((ChatAttachAlertPhotoLayout) k22Var9).e0) != null) {
                        c72Var2.setVisibility(4);
                    }
                } else {
                    w22Var.H1.setTranslationX(-max);
                    k22 k22Var10 = w22Var.I1;
                    if (k22Var10 == chatAttachAlertPhotoLayout && (c72Var = ((ChatAttachAlertPhotoLayout) k22Var10).e0) != null) {
                        c72Var.setVisibility(0);
                    }
                }
                w22Var.I1.setAlpha(1.0f);
                w22Var.H1.setAlpha(1.0f);
                k22 k22Var11 = w22Var.H1;
                if (z) {
                    c22Var.getClass();
                    c22Var.a(k22Var11, valueOf);
                    w22Var.d.getViewTreeObserver().addOnPreDrawListener(new tg1(w22Var, k22Var, tr0Var, (byte) 1));
                } else {
                    k22Var11.D(1.0f);
                    w22Var.I1.D(1.0f);
                    w22Var.H1.t();
                    w22Var.I1.t();
                    w22Var.d.invalidate();
                    k22 k22Var12 = w22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    c22Var.getClass();
                    c22Var.a(k22Var12, valueOf2);
                    tr0Var.run();
                }
            }
            a aVar = w22Var.g2;
            if (aVar != null) {
                boolean z5 = k22Var instanceof r32;
                if (z5) {
                    r32Var = (r32) k22Var;
                } else {
                    r32Var = null;
                }
                if (r32Var != null && r32Var.i0) {
                    int customActionBarColorKey = r32Var.getCustomActionBarColorKey();
                    hvb hvbVar = w22Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = lvb.v0(customActionBarColorKey, hvbVar);
                    } else {
                        customActionBarBackground = r32Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = r32Var.l0;
                    w22Var.b1 = z6;
                    w22Var.m3 = i7;
                    w22Var.l3 = true;
                    qw0 qw0Var = new qw0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    qw0Var.c(qw0Var.a, i2, hvbVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    qw0Var.c(qw0Var.b, i3, hvbVar);
                    aVar.updateColors();
                    qw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (nsaVar != null) {
                        int a = qw0Var.a(lvb.G6);
                        nsaVar.setTitleColor(a);
                        i = 0;
                        nsaVar.c0(a, false);
                        nsaVar.b0(qw0Var.a(lvb.u8), false);
                        nsaVar.g0();
                    } else {
                        i = 0;
                    }
                    w22Var.N(i7);
                } else {
                    i = 0;
                    if (w22Var.l3) {
                        w22Var.l3 = false;
                        w22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        w22Var.v1();
                        w22Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = pl.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = pl.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        i97 i97Var;
        g97 g97Var;
        e eVar = this.k1;
        if (!(eVar instanceof bw1) || (i97Var = ((bw1) eVar).x5) == null || (g97Var = i97Var.b) == null) {
            return 0;
        }
        return g97Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        w22 w22Var;
        if (this.s1 == null) {
            w22Var = this;
            o82 o82Var = new o82(w22Var, getContext(), false, this.a, bool);
            w22Var.s1 = o82Var;
            w22Var.F1[1] = o82Var;
            o82Var.setDelegate(new y02(w22Var, (byte) 18));
        } else {
            w22Var = this;
        }
        w22Var.e1(w22Var.s1, 9L, z);
    }

    @Override
    public final boolean g(Rect rect) {
        View view;
        e eVar = this.k1;
        if (eVar != null) {
            view = eVar.getFragmentView();
        } else {
            view = null;
        }
        if (view == null || !view.isAttachedToWindow() || view.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.M3;
        view.getLocationOnScreen(iArr);
        View view2 = this.b;
        if (view2.getWidth() <= 0) {
            view2 = view.getRootView();
        }
        int[] iArr2 = this.N3;
        view2.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, view.getWidth() + i, view2.getHeight());
        return true;
    }

    public final View[] g0() {
        q12 q12Var;
        q12 q12Var2;
        q12 q12Var3;
        vn vnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (q12Var = this.M1) != null && (q12Var2 = this.Q1) != null && (q12Var3 = this.B2) != null && (vnVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {q12Var, q12Var2, q12Var3, vnVar, radialProgressView};
            this.p3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        s22 s22Var = this.o3;
        int i3 = s22Var.c - i;
        if (i3 > 0) {
            k22 k22Var = this.H1;
            if (k22Var != null) {
                recyclerView = k22Var.getKeyboardList();
            } else {
                recyclerView = null;
            }
            if (recyclerView != null && recyclerView.isShown() && recyclerView.getLayoutManager() != null) {
                if (recyclerView.canScrollVertically(1)) {
                    i2 = (recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollOffset()) - recyclerView.computeVerticalScrollExtent();
                } else {
                    i2 = 0;
                }
                i3 = Math.min(i3, Math.max(0, i2));
            }
            if (i3 > 0) {
                s22Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<lwb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i < k22VarArr.length) {
                k22 k22Var = k22VarArr[i];
                if (k22Var != null && (themeDescriptions = k22Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new lwb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).e;
        }
        return kh7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.G();
        }
        k22 k22Var2 = this.H1;
        if (k22Var2 == null) {
            return;
        }
        this.u3 = k22Var2;
        s22 s22Var = this.o3;
        int i2 = s22Var.a;
        int i3 = this.b0;
        if (i3 < 0) {
            i3 = this.T.g;
        }
        this.w3 = Math.max(i2, Math.max(0, i3 - this.T.e));
        this.x3 = s22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof r32) && !this.H2) {
            if (z) {
                i = 8;
            }
            this.B2.setVisibility(i);
        }
        this.u3.H(z);
    }

    public final float i0() {
        q12 q12Var = this.M1;
        float alpha = 1.0f - q12Var.getAlpha();
        return q12Var.getMeasuredHeight() - (alpha * (q12Var.getMeasuredHeight() - pl.M(84.0f)));
    }

    public final void i1() {
        k22 k22Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (k22Var = this.H1) != null) {
            boolean z = true;
            if (k22Var.getOwnEmojiPanelView() != null) {
                if (this.H1.p()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                pw3 j0 = j0();
                if (j0.e) {
                    i = j0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (j0.N) {
                    this.q3 = true;
                }
                i2 = i;
            }
            py pyVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (pyVar.w != i2 || pyVar.s == 1 || this.r3) {
                    this.r3 = false;
                    pyVar.g(i2);
                    t0(r0());
                }
            } else if (pyVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                pyVar.i(z);
            }
        }
    }

    public final pw3 j0() {
        k22 k22Var;
        if (this.h1 && ((k22Var = this.H1) == this.p1 || k22Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).a();
        }
        return this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        k22 k22Var;
        float f;
        int i;
        boolean z3;
        this.u0.a(z, z2);
        q52 q52Var = this.i2;
        if (z != q52Var.f) {
            q52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            q12 q12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                q12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    if (this.h3) {
                        i = lvb.kh;
                    } else {
                        i = lvb.h5;
                    }
                    if (mo2.h(lvb.v0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pl.n3(this, z3);
                } else {
                    pl.n3(this, eVar.isLightStatusBar());
                }
            }
            float f2 = 0.0f;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.p2 = animatorSet2;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                animatorSet2.setDuration(Math.abs(f - q52Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                dn dnVar = q52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q52Var, dnVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new z7((byte) 15, this, z));
                this.p2.setInterpolator(j63.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                q12Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            q52Var.b(f2);
        }
    }

    public final int l0() {
        p12 p12Var;
        int N0 = N0() + pl.M(7.0f);
        if (this.h1 && (p12Var = this.X1) != null && p12Var.getVisibility() == 0 && p12Var.getAlpha() > 0.0f) {
            return pl.W1(p12Var.getAlpha(), N0, p12Var.getMeasuredHeight() + pl.M(11.0f) + pl.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        t12 t12Var = this.N1;
        t12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            k22 k22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((k22Var == chatAttachAlertPhotoLayout || k22Var == this.w1) && this.h1) {
                p12 p12Var = this.X1;
                alpha = (p12Var.getAlpha() * p12Var.getMeasuredHeight()) + (p12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-t12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (pl.M(6.0f) + (pl.M(23.0f) + ((N0() / 2) - pl.M(1.0f)))) - pl.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.m1(int):void");
    }

    public final wsa n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            wsa wsaVar = new wsa(getContext());
            this.k2 = wsaVar;
            this.d.addView(wsaVar, j0f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        pw3 pw3Var;
        s44 s44Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                pw3Var = this.N1;
            } else {
                pw3Var = this.Y1;
            }
            if (pw3Var != null) {
                s44Var = pw3Var.getEmojiView();
            } else {
                s44Var = null;
            }
            if (s44Var != null && s44Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - s44Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - s44Var.getTop());
                }
                if (s44Var.getTranslationY() != max) {
                    s44Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(k22 k22Var) {
        int q0 = (q0() + k22Var.getButtonsHideOffset()) - pl.M(13.0f);
        if (k22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        t25 t25Var = this.d1;
        if (t25Var != null) {
            t25Var.updateColors();
            t25Var.invalidateSelf();
        }
        t25 t25Var2 = this.c1;
        if (t25Var2 != null) {
            t25Var2.updateColors();
            t25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((t25) arrayList.get(i)).updateColors();
                ((t25) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        nsa nsaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (nsaVar = this.h2) == null || !nsaVar.R()) {
            a aVar = this.g2;
            if (aVar.o0) {
                aVar.r(true);
            } else if (this.H1.r()) {
            } else {
                if (j0() != null && j0().e) {
                    j0().m(true);
                } else {
                    super.onBackPressed();
                }
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            pl.n3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.H1.Q(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.T0);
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
            ((LaunchActivity) context).A0.remove(this.T0);
        }
    }

    public final int p0() {
        boolean o;
        int i;
        boolean z = this.h3;
        hvb hvbVar = this.a;
        if (z) {
            return lvb.v0(lvb.kh, hvbVar);
        }
        if (hvbVar != null) {
            o = hvbVar.b();
        } else {
            o = lvb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            long longValue = ((Long) hb6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += hb6Var.c();
            }
        }
        float a = p1f.a(f, 0.0f, 1.0f);
        int v0 = lvb.v0(lvb.h5, hvbVar);
        if (o) {
            i = lvb.a7;
        } else {
            i = lvb.i5;
        }
        return mo2.f(a, v0, lvb.v0(i, hvbVar));
    }

    public final void p1(k22 k22Var) {
        boolean z;
        nsa nsaVar;
        if (k22Var != null && !k22Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        q52 q52Var = this.i2;
        if (q52Var != null && q52Var.h != z) {
            q52Var.h = z;
            q52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (nsaVar = this.h2) != null) {
                nsaVar.v(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.q():void");
    }

    public final int q0() {
        int i;
        p12 p12Var = this.X1;
        if (p12Var != null) {
            i = (int) (p12Var.getAlpha() * p12Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(k22 k22Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        k22 k22Var2;
        if (k22Var != null && (currentItemTop = k22Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (k22Var == this.H1) {
                this.Y3 = currentItemTop;
                RecyclerView recyclerView2 = this.E3;
                if (recyclerView2 != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView2.getScrollState() == 0))) {
                    this.E3 = null;
                    this.D3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k22Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int A = a10.A(11.0f, i2, currentItemTop);
            k22 k22Var3 = this.H1;
            if (k22Var3 == k22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((k22Var3 instanceof p72) || (this.I1 instanceof p72)) {
                Object obj = this.z2;
                if ((obj instanceof axa) && ((axa) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != A || z) {
                iArr[c] = A;
                this.d.invalidate();
            }
            if (i != 0 && k22Var == (k22Var2 = this.H1)) {
                if (k22Var2 != null) {
                    recyclerView = k22Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.o3.c > r0()) {
                    g1(r0());
                }
            }
        }
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        am7 am7Var;
        if (this.p1 != null && (am7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            am7Var.e = z2;
            if (!z) {
                am7Var.f.a(z2);
            }
            am7Var.invalidateSelf();
            E(true);
        }
    }

    public final float s0(yy yyVar) {
        int N0 = N0();
        float M = N0 - ((N0 - pl.M(46.0f)) / 2.0f);
        return Math.max(M, (yyVar.u - this.X1.getTop()) + pl.T1(pl.W1(this.g4, pl.M(13.0f), m0()) + pl.M(9.0f), M - pl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        k22 k22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                hvb hvbVar = this.z0;
                if (hvbVar == null) {
                    hvbVar = this.a;
                }
                ?? k22Var2 = new k22(this, hvbVar, context);
                k22Var2.P = 0.0f;
                k22Var2.Q = 0.0f;
                k22Var2.R = 0.0f;
                k22Var2.S = 0.0f;
                k22Var2.T = 0.0f;
                k22Var2.U = 0.0f;
                k22Var2.V = null;
                k22Var2.W = false;
                k22Var2.b0 = 0.0f;
                k22Var2.f0 = false;
                k22Var2.h0 = Integer.MIN_VALUE;
                k22Var2.i0 = false;
                w22 w22Var = k22Var2.d;
                k22Var2.j0 = !w22Var.o();
                k22Var2.J = hvbVar;
                k22Var2.n = true;
                k22Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                k22Var2.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = lvb.j5;
                hvb hvbVar2 = k22Var2.c;
                jwb.X(textView, i, hvbVar2);
                textView.setText(ag6.M0(2131753943, null));
                textView.setTypeface(pl.o());
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setPadding(0, 0, pl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                su suVar = new su(k22Var2, context, hvbVar2, (byte) 10);
                k22Var2.K = suVar;
                suVar.setAdapter(new wr(k22Var2, (byte) 3));
                g96 g96Var = new g96(1, false);
                k22Var2.L = g96Var;
                suVar.setLayoutManager(g96Var);
                suVar.setClipChildren(false);
                suVar.setClipToPadding(false);
                suVar.setOverScrollMode(2);
                suVar.setVerticalScrollBarEnabled(false);
                o72 o72Var = new o72(k22Var2, context);
                k22Var2.M = o72Var;
                o72Var.setClipToPadding(true);
                o72Var.setClipChildren(true);
                k22Var2.addView(suVar, j0f.c(-1.0f, -1));
                k22Var2.setBlur3Capture(suVar);
                k22Var2.e0 = w22Var.p1;
                o72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = k22Var2.e0;
                o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                o72Var.c();
                UndoView undoView = new UndoView(context, null, false, w22Var.z0);
                k22Var2.N = undoView;
                undoView.setEnterOffsetMargin(pl.M(32.0f));
                k22Var2.addView(undoView, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                k22Var2.c0 = context.getResources().getDrawable(2131232573);
                this.w1 = k22Var2;
                k22Var2.bringToFront();
            }
            k22 k22Var3 = this.H1;
            p72 p72Var = this.w1;
            if (k22Var3 != p72Var) {
                k22Var = p72Var;
            }
            d1(k22Var);
            return;
        }
        d1(k22Var);
    }

    @Override
    public final void show() {
        super.show();
        this.M2 = false;
        E(true);
        G();
        if (this.l3) {
            this.l3 = false;
            this.b1 = false;
            a aVar = this.g2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0(int i) {
        s22 s22Var = this.o3;
        if (i > s22Var.c) {
            s22Var.c = i;
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        k22 k22Var = this.H1;
        if (k22Var != null && this.i2 != null && this.Y3 != Integer.MAX_VALUE && !this.f3.m) {
            k22 k22Var2 = this.I1;
            if (k22Var2 == null || (!(k22Var instanceof p72) && !(k22Var2 instanceof p72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (io9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
                        z = false;
                        this.S0 = z;
                        k1(z, true);
                    }
                }
                z = true;
                this.S0 = z;
                k1(z, true);
            }
        }
    }

    public final void u0() {
        View view;
        pw3 j0;
        this.L3 = true;
        K();
        f22 f22Var = this.d;
        if (f22Var != null) {
            view = f22Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.G) {
            j(view);
        }
        k22 k22Var = this.H1;
        if ((k22Var == null || !k22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        p12 p12Var = this.X1;
        if (p12Var == null) {
            return;
        }
        p12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        nsa nsaVar = this.h2;
        if (nsaVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = lvb.Yg;
        } else {
            i = lvb.j5;
        }
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        nsaVar.setTitleColor(v0);
        nsaVar.c0(v0, false);
        if (z) {
            i2 = lvb.Zg;
        } else {
            i2 = lvb.I5;
        }
        nsaVar.b0(lvb.v0(i2, hvbVar), false);
        nsaVar.updateColors();
    }

    public final boolean w0() {
        if (this.h1) {
            k22 k22Var = this.H1;
            if (k22Var == this.p1 || k22Var == this.w1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.k0();
        }
        l1();
        R();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        if (i > pl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        k22 k22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && I(k22Var) && k22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public w22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
