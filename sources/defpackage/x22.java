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
public class x22 extends xy implements as7, gy0, ta4 {
    public final vn A0;
    public e52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final vn B0;
    public k92 B1;
    public final r12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public q52 C1;
    public final s12 C2;
    public int C3;
    public p1 C4;
    public final pc D0;
    public boolean D1;
    public final w86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final q22 E2;
    public RecyclerView E3;
    public qd E4;
    public final pc F0;
    public final l22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public mc1 G4;
    public boolean H0;
    public l22 H1;
    public boolean H2;
    public int H3;
    public final t15 H4;
    public boolean I0;
    public l22 I1;
    public final vn I2;
    public int I3;
    public final x25 I4;
    public int J0;
    public final hm0 J1;
    public float J2;
    public RecyclerView J3;
    public final z25 J4;
    public c K0;
    public final hm0 K1;
    public int K2;
    public final y K3;
    public final jm0 K4;
    public int L0;
    public final t12 L1;
    public u87 L2;
    public boolean L3;
    public final ks0 L4;
    public int M0;
    public final r12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final u12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final rl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final r12 Q1;
    public boolean Q2;
    public final d22 Q3;
    public sr5 R0;
    public final z12 R1;
    public boolean R2;
    public nva R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final e48 T0;
    public final RectF T1;
    public boolean T2;
    public ko1 T3;
    public l92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public ur5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final q12 X1;
    public boolean X2;
    public boolean X3;
    public t42 Y0;
    public final x12 Y1;
    public boolean Y2;
    public int Y3;
    public e32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public wg0 a2;
    public float a3;
    public final ft1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final my b4;
    public final l25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final l25 d1;
    public boolean d2;
    public r22 d3;
    public final Paint d4;
    public final p12 e1;
    public final float e2;
    public d82 e3;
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
    public final bra h2;
    public final boolean h3;
    public final dn0 h4;
    public float i1;
    public final r52 i2;
    public boolean i3;
    public boolean i4;
    public final d22 j1;
    public boolean j2;
    public final ArrayList j3;
    public l22 j4;
    public final e k1;
    public kra k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final ira l2;
    public boolean l3;
    public Runnable l4;
    public ry1 m1;
    public final ira m2;
    public int m3;
    public byte m4;
    public ly0 n1;
    public final ira n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final ira o2;
    public final t22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public k42 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public h32 r1;
    public final pl7 r2;
    public boolean r3;
    public float r4;
    public final dn0 s0;
    public p82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final dn0 t0;
    public p82 t1;
    public gk5 t2;
    public final tr0 t3;
    public boolean t4;
    public final dn0 u0;
    public d62 u1;
    public final r7 u2;
    public l22 u3;
    public boolean u4;
    public final dn0 v0;
    public d52 v1;
    public final dy0 v2;
    public boolean v3;
    public b62 v4;
    public final dn0 w0;
    public q72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final dn0 x0;
    public v32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final hg9 y0;
    public u82 y1;
    public final g22 y2;
    public boolean y3;
    public File y4;
    public aw1 z0;
    public e52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public x22(Context context, e eVar, boolean z, boolean z2, boolean z3, final stb stbVar) {
        super(context, stbVar);
        x25 x25Var;
        jm0 jm0Var;
        jm0 jm0Var2;
        c35 c35Var;
        c35 c35Var2;
        t15 t15Var;
        boolean z4;
        int i;
        int i2;
        vq vqVar;
        int M;
        k63 k63Var = k63.h;
        this.s0 = new dn0(0, this, k63Var, 380L, false);
        this.t0 = new dn0(1, this, k63Var, 380L, false);
        this.u0 = new dn0(2, this, k63Var, 380L, false);
        this.v0 = new dn0(3, this, k63Var, 380L, false);
        this.w0 = new dn0(4, this, k63Var, 380L, true);
        this.x0 = new dn0(5, this, k63Var, 320L, false);
        hg9 hg9Var = new hg9(new z02(this, (byte) 1), k63Var, 380L);
        this.y0 = hg9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new d22(this, (byte) 0);
        this.o1 = false;
        l22[] l22VarArr = new l22[14];
        this.F1 = l22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        ls9 ls9Var = new ls9(this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = ygc.t0;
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
        rfd rfdVar = new rfd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new rl1(this, (byte) 3);
        this.Q3 = new d22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new ft1(this, (byte) 1);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new dn0(6, this, k63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        z25 z25Var = new z25();
        this.J4 = z25Var;
        z25Var.a(wtb.v0(wtb.d6, this.a));
        this.e.G.add(new d25(z25Var, new z02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && mka.f()) {
            t15 t15Var2 = new t15();
            this.H4 = t15Var2;
            c35 c35Var3 = new c35(z25Var);
            c35Var3.f = z25Var;
            c35Var3.h = t15Var2.d(2);
            c35Var = new c35(null);
            c35Var.f = z25Var;
            c35Var.h = t15Var2.d(3);
            x25Var = t15Var2.d(1);
            this.I4 = x25Var;
            jm0Var = new jm0(c35Var3, c35Var, z25Var);
            this.K4 = jm0Var;
            jm0Var.k = true;
            if (hc6.e(262144)) {
                M = pl.M(8.0f);
            } else {
                M = pl.M(48.0f);
            }
            int i4 = M;
            jm0Var.d = i4;
            jm0Var.e = i4;
            jm0 jm0Var3 = new jm0(c35Var, c35Var, z25Var);
            t15Var = t15Var2;
            jm0Var3.k = true;
            int M2 = pl.M(48.0f);
            jm0Var3.d = M2;
            jm0Var3.e = M2;
            jm0Var2 = jm0Var3;
            c35Var2 = c35Var3;
        } else {
            this.H4 = null;
            x25Var = b35.a;
            this.I4 = x25Var;
            jm0Var = new jm0(z25Var, z25Var, z25Var);
            this.K4 = jm0Var;
            jm0Var2 = new jm0(z25Var, z25Var, z25Var);
            c35Var = null;
            c35Var2 = null;
            t15Var = null;
        }
        x25 x25Var2 = x25Var;
        this.L4 = new ks0(this, (byte) 3);
        this.b4 = new my(this.s, this.r);
        this.f4 = wtb.v0(wtb.h5, this.a);
        this.h3 = z;
        if ((eVar instanceof cw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        es7.f(i3).b(this, es7.T0);
        es7.f(i3).b(this, es7.Z4);
        es7.f(i3).b(this, es7.i5);
        es7.f(i3).b(this, es7.F1);
        arrayList.add(rect);
        g22 g22Var = new g22(this, context);
        this.y2 = g22Var;
        g22Var.setDelegate(new h22(this));
        this.d = g22Var;
        g22Var.addOnAttachStateChangeListener(new fd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        g22 g22Var2 = this.d;
        int i5 = this.w;
        g22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, stbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(pl.M(46.0f));
        aVar.setBackButtonDrawable(new ee0(false));
        int i6 = wtb.j5;
        uub.l(aVar, 1, i6, stbVar);
        jm0 jm0Var4 = jm0Var2;
        int i7 = wtb.I5;
        uub.l(aVar, 3, i7, stbVar);
        uub.l(aVar, 5, i6, stbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new i22(this, (byte) 0));
        bra braVar = new bra(context, stbVar);
        this.h2 = braVar;
        jm0 jm0Var5 = jm0Var;
        braVar.setBackButtonDrawable(new ee0(false));
        braVar.setTitleGlass(true);
        braVar.setAlpha(0.0f);
        braVar.setVisibility(4);
        braVar.setMenuOverlayProvider(new wg0(this, (byte) 1));
        this.i2 = new r52(aVar, braVar, ls9Var);
        braVar.setActionBarMenuOnItemClick(new i22(this, (byte) 1));
        ira a = braVar.C().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(qf6.M0(2131754834, null));
        a.Y(false, false);
        hra menu = braVar.getMenu();
        pl7 pl7Var = new pl7();
        this.r2 = pl7Var;
        menu.getClass();
        ira b = menu.b(-101, 0, null, pl7Var, pl.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(qf6.M0(2131754834, null));
        b.Y(false, false);
        ira a2 = braVar.getMenu().a(-102, 2131232506);
        this.n2 = a2;
        a2.setContentDescription(qf6.M0(2131745549, null));
        a2.Y(false, false);
        ira a3 = braVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(qf6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        c35 c35Var4 = c35Var;
        r7 r7Var = new r7(context, null, 0, wtb.v0(i6, this.a), false, stbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(qf6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new z02(this, (byte) 11));
        r7Var.setAdditionalYOffset(pl.M(72.0f));
        r7Var.setTranslationX(pl.M(1.0f));
        fg0 f0 = wtb.f0(wtb.v0(i7, this.a), 6, -1);
        qub M3 = uub.M(i7);
        r7Var.setBackground(f0);
        uub.j(r7Var, f0, null, M3, stbVar);
        r7 r7Var2 = new r7(context, null, 0, wtb.v0(i6, this.a), false, stbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new pl7());
        r7Var2.setContentDescription(qf6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(pl.M(72.0f));
        r7Var2.setTranslationX(-pl.M(3.0f));
        fg0 f02 = wtb.f0(wtb.v0(i7, this.a), 6, -1);
        qub M4 = uub.M(i7);
        r7Var2.setBackground(f02);
        uub.j(r7Var2, f02, null, M4, stbVar);
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s32 s32Var;
                int i8;
                byte b2 = r2;
                x22 x22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = x22Var.h1;
                        if (!z5) {
                            x22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = x22Var.h1;
                        if (z6) {
                            x22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        x22Var.H0();
                        return;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            if (!h0) {
                                i8 = 2131748575;
                            } else {
                                i8 = 2131748576;
                            }
                            gk5Var2.u(pl.U2(qf6.M0(i8, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            r7 r7Var3 = new r7(context, null, 0, wtb.v0(i6, this.a), false, stbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(2131232506);
            r7Var3.setContentDescription(qf6.M0(2131745549, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-pl.M(42.0f));
            fg0 f03 = wtb.f0(wtb.v0(i7, this.a), 6, -1);
            qub M5 = uub.M(i7);
            r7Var3.setBackground(f03);
            uub.j(r7Var3, f03, null, M5, stbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        r7 r7Var4 = new r7(context, null, 0, wtb.v0(i, this.a), false, stbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(2131231250);
        r7Var4.setContentDescription(qf6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        fg0 f04 = wtb.f0(wtb.v0(i7, this.a), 3, -1);
        qub M6 = uub.M(i7);
        r7Var4.setBackground(f04);
        uub.j(r7Var4, f04, null, M6, stbVar);
        r7Var4.e(1, 2131232052, qf6.M0(2131744518, null)).setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cw1 cw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = x22Var.W2;
                        boolean z7 = x22Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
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
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        o12 o12Var = new o12(x22Var, ms6Var);
                        if (eVar2 instanceof cw1) {
                            cw1Var = (cw1) eVar2;
                        } else {
                            cw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, o12Var, cw1Var);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        u12 u12Var = x22Var.N1;
                        if (u12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var.getText());
                            b1Var.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var = x22Var2.Y1;
                                            x12Var.setText(charSequence);
                                            x12Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = x22Var.a1;
                            if (x22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new g12(x22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        x12 x12Var = x22Var.Y1;
                        if (x12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var.getText());
                            b1Var2.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = x22Var.a1;
                            if (x22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new g12(x22Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        r7Var4.setMenuYOffset(pl.M(-12.0f));
        r7Var4.setAdditionalXOffset(pl.M(12.0f));
        dy0 dy0Var = new dy0((byte) 2, context, this);
        this.v2 = dy0Var;
        dy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, stbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        l22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, sye.c(-1.0f, -1));
        p12 p12Var = new p12(this, context, (byte) 0);
        this.e1 = p12Var;
        this.d.addView(p12Var, sye.g());
        q12 q12Var = new q12(context);
        this.X1 = q12Var;
        this.d.addView(q12Var, sye.e(-1, -2, 55));
        this.d.addView(aVar, sye.c(-2.0f, -1));
        this.d.addView(braVar, sye.c(-2.0f, -1));
        r12 r12Var = new r12(this, context, (byte) 0);
        this.B2 = r12Var;
        s12 s12Var = new s12(this, context);
        this.C2 = s12Var;
        s12Var.setClipChildren(true);
        s12Var.setClipToPadding(false);
        q22 q22Var = new q22(this, context);
        this.E2 = q22Var;
        s12Var.setAdapter(q22Var);
        w86 w86Var = new w86(0, false);
        this.D2 = w86Var;
        s12Var.setLayoutManager(w86Var);
        s12Var.setVerticalScrollBarEnabled(false);
        s12Var.setHorizontalScrollBarEnabled(false);
        s12Var.setItemAnimator(null);
        s12Var.setLayoutAnimation(null);
        uub.l(s12Var, 21, wtb.A5, stbVar);
        s12Var.z2 = true;
        s12Var.setOverScrollMode(2);
        f25 f25Var = this.e;
        jm0Var5.j = f25Var;
        jm0Var4.j = f25Var;
        c35 c35Var5 = c35Var2;
        l25 a4 = dh0.a(f25Var, x25Var2, z25Var, p12Var);
        this.c1 = a4;
        l25 c = dh0.c(this.e, x25Var2, z25Var, p12Var, pl.M(72.0f), pl.M(96.0f), pl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        hm0 c2 = jm0Var5.c(r12Var, h0e.g(stbVar), false);
        c2.s(pl.M(28.0f));
        c2.r(pl.M(7.0f));
        r12Var.setBackground(c2);
        s12Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        s12Var.setClipToOutline(true);
        gj gjVar = aoc.a;
        s12Var.setOutlineProvider(new ync(pl.M(11.0f), pl.M(28.0f)));
        s12Var.setImportantForAccessibility(1);
        r12Var.addView(s12Var, sye.g());
        this.d.addView(r12Var, sye.e(-1, 70, 81));
        s12Var.setOnItemClickListener(new l0(this, stbVar, (byte) 8));
        s12Var.setOnItemLongClickListener(new z02(this, (byte) 2));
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
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s32 s32Var;
                int i8;
                byte b2 = r2;
                x22 x22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = x22Var.h1;
                        if (!z5) {
                            x22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = x22Var.h1;
                        if (z6) {
                            x22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        x22Var.H0();
                        return;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            if (!h0) {
                                i8 = 2131748575;
                            } else {
                                i8 = 2131748576;
                            }
                            gk5Var2.u(pl.U2(qf6.M0(i8, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(vnVar, sye.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, sye.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = wtb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i8, stbVar, mode);
        imageView.setImageResource(2131231845);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s32 s32Var;
                int i82;
                byte b2 = r2;
                x22 x22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = x22Var.h1;
                        if (!z5) {
                            x22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = x22Var.h1;
                        if (z6) {
                            x22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        x22Var.H0();
                        return;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            gk5Var2.u(pl.U2(qf6.M0(i82, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        r12 r12Var2 = new r12(this, context, (byte) 1);
        this.M1 = r12Var2;
        t12 t12Var = new t12(this, context);
        this.L1 = t12Var;
        r12Var2.addView(t12Var, sye.e(-1, -1, 119));
        hm0 c3 = jm0Var4.c(g22Var, h0e.n(stbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c3.v(pl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        hm0 c4 = jm0Var5.c(t12Var, h0e.n(stbVar), false);
        this.K1 = c4;
        c4.s(pl.M(22.0f));
        c4.r(pl.M(7.0f));
        t12Var.setPadding(pl.M(7.0f), pl.M(5.0f), pl.M(7.0f), pl.M(5.0f));
        r12Var2.setWillNotDraw(false);
        r12Var2.setVisibility(4);
        r12Var2.setAlpha(0.0f);
        this.d.addView(r12Var2, sye.e(-1, -2, 83));
        r12Var2.setOnTouchListener(new e12((byte) 0));
        vn vnVar2 = new vn(context, false, false, false);
        this.A0 = vnVar2;
        vnVar2.setAllowCancel(true);
        vnVar2.setScaleProperty(0.6f);
        vnVar2.setVisibility(8);
        vnVar2.setTextSize(pl.M(15.0f));
        int i9 = wtb.y6;
        uub.U(vnVar2, i9, stbVar);
        vnVar2.setTypeface(pl.o());
        vnVar2.setGravity(17);
        t12Var.addView(vnVar2, sye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        pc pcVar = new pc(context);
        this.D0 = pcVar;
        imageView2.setImageDrawable(pcVar);
        imageView2.setScaleType(scaleType);
        int i10 = wtb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView2, i10, stbVar, mode2);
        int i11 = wtb.i6;
        fg0 f05 = wtb.f0(wtb.v0(i11, this.a), 1, pl.M(16.0f));
        qub M8 = uub.M(i11);
        imageView2.setBackground(f05);
        uub.j(imageView2, f05, null, M8, stbVar);
        t12Var.addView(imageView2, sye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cw1 cw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = x22Var.W2;
                        boolean z7 = x22Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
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
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        o12 o12Var = new o12(x22Var, ms6Var);
                        if (eVar2 instanceof cw1) {
                            cw1Var = (cw1) eVar2;
                        } else {
                            cw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, o12Var, cw1Var);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        u12 u12Var = x22Var.N1;
                        if (u12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var.getText());
                            b1Var.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = x22Var.a1;
                            if (x22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new g12(x22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        x12 x12Var = x22Var.Y1;
                        if (x12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var.getText());
                            b1Var2.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = x22Var.a1;
                            if (x22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new g12(x22Var, (byte) 0));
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
        this.L0 = ah7.s1(ygc.t0).H0();
        u12 u12Var = new u12(this, context, g22Var, stbVar);
        this.N1 = u12Var;
        u12Var.K = true;
        u12Var.setKeyboardHost(rfdVar);
        u12Var.setHint(qf6.M0(2131754447, "AddCaption"));
        u12Var.v();
        u12Var.getEditText().setLayoutParams(sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        u12Var.getEditText().addTextChangedListener(new v12(this, (byte) 0));
        t12Var.addView(u12Var, sye.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        t12Var.setClipChildren(false);
        r12Var2.setClipChildren(false);
        u12Var.setClipChildren(false);
        q12Var.setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(10.0f), pl.M(10.0f));
        q12Var.setWillNotDraw(false);
        x12 x12Var = new x12(this, context, g22Var, stbVar);
        this.Y1 = x12Var;
        x12Var.K = true;
        x12Var.setKeyboardHost(rfdVar);
        x12Var.getEditText().addTextChangedListener(new y12(this, eVar));
        x12Var.getEditText().setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        x12Var.getEditText().setLayoutParams(sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        x12Var.getEditText().setTextSize(1, 17.0f);
        x12Var.getEmojiButton().setLayoutParams(sye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        x12Var.setHint(qf6.M0(2131754447, "AddCaption"));
        q12Var.addView(x12Var, sye.e(-1, -2, 119));
        q12Var.setAlpha(0.0f);
        q12Var.setVisibility(8);
        u12Var.addView(imageView, sye.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        hm0 c5 = jm0Var5.c(q12Var, h0e.n(stbVar), false);
        c5.s(pl.M(22.0f));
        c5.r(pl.M(7.0f));
        q12Var.setBackground(c5);
        q12Var.setPadding(pl.M(11.0f), pl.M(9.0f), pl.M(11.0f), pl.M(9.0f));
        vn vnVar3 = new vn(context, false, false, false);
        this.B0 = vnVar3;
        vnVar3.setScaleProperty(0.6f);
        vnVar3.setVisibility(8);
        vnVar3.setTextSize(pl.M(15.0f));
        uub.U(vnVar3, i9, stbVar);
        vnVar3.setTypeface(pl.o());
        vnVar3.setGravity(17);
        vnVar3.setAllowCancel(true);
        q12Var.addView(vnVar3, sye.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231846);
        uub.s(imageView3, wtb.Oe, stbVar, mode);
        x12Var.addView(imageView3, sye.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s32 s32Var;
                int i82;
                byte b2 = r2;
                x22 x22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = x22Var.h1;
                        if (!z5) {
                            x22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = x22Var.h1;
                        if (z6) {
                            x22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        x22Var.H0();
                        return;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            gk5Var2.u(pl.U2(qf6.M0(i82, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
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
        uub.s(imageView4, i10, stbVar, mode2);
        fg0 f06 = wtb.f0(wtb.v0(i11, this.a), 1, pl.M(16.0f));
        qub M9 = uub.M(i11);
        imageView4.setBackground(f06);
        uub.j(imageView4, f06, null, M9, stbVar);
        q12Var.addView(imageView4, sye.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cw1 cw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = x22Var.W2;
                        boolean z7 = x22Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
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
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        o12 o12Var = new o12(x22Var, ms6Var);
                        if (eVar2 instanceof cw1) {
                            cw1Var = (cw1) eVar2;
                        } else {
                            cw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, o12Var, cw1Var);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        u12 u12Var2 = x22Var.N1;
                        if (u12Var2 != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var2.getText());
                            b1Var.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var22 = x22Var2.N1;
                                            u12Var22.setText(charSequence);
                                            u12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = x22Var.a1;
                            if (x22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new g12(x22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        x12 x12Var2 = x22Var.Y1;
                        if (x12Var2 != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var2.getText());
                            b1Var2.a2 = new qic() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            x12 x12Var22 = x22Var2.Y1;
                                            x12Var22.setText(charSequence);
                                            x12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            u12 u12Var22 = x22Var2.N1;
                                            u12Var22.setText(charSequence);
                                            u12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = x22Var.a1;
                            if (x22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new g12(x22Var, (byte) 0));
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
        r12 r12Var3 = new r12(this, context, (byte) 2);
        this.Q1 = r12Var3;
        r12Var3.setFocusable(true);
        r12Var3.setFocusableInTouchMode(true);
        r12Var3.setVisibility(4);
        r12Var3.setScaleX(0.2f);
        r12Var3.setScaleY(0.2f);
        r12Var3.setAlpha(0.0f);
        r12Var3.setClipChildren(false);
        r12Var3.setClipToPadding(false);
        this.d.addView(r12Var3, sye.e(110, 50, 85));
        z12 z12Var = new z12(this, stbVar, context);
        this.R1 = z12Var;
        z12Var.setImportantForAccessibility(2);
        r12Var3.addView(z12Var, sye.e(-1, -1, 119));
        z12Var.setTranslationX(this.w);
        int M10 = pl.M(52.0f);
        int M11 = pl.M(38.0f);
        z12Var.L = M10;
        z12Var.M = M11;
        z12Var.P = pl.M(7.0f);
        z12Var.Q = pl.M(6.0f);
        z12Var.t0 = true;
        z12Var.setOnClickListener(new View.OnClickListener(this) {
            public final x22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s32 s32Var;
                int i82;
                byte b2 = r2;
                x22 x22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = x22Var.h1;
                        if (!z5) {
                            x22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = x22Var.h1;
                        if (z6) {
                            x22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        x22Var.H0();
                        return;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            if (!h0) {
                                i82 = 2131748575;
                            } else {
                                i82 = 2131748576;
                            }
                            gk5Var2.u(pl.U2(qf6.M0(i82, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        z12Var.setOnLongClickListener(new cn1(this, context, stbVar, eVar, (byte) 1));
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        p12 p12Var2 = new p12(this, context, (byte) 1);
        p12Var2.setAlpha(0.0f);
        p12Var2.setScaleX(0.2f);
        p12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        e48 e48Var = new e48(context);
        this.T0 = e48Var;
        this.d.addView(e48Var, sye.c(-1.0f, -1));
        mm0 mm0Var = new mm0(stbVar);
        mm0Var.e = new z02(this, (byte) 4);
        mm0Var.c = new z02(this, (byte) 5);
        mm0Var.d = new z02(this, (byte) 6);
        mm0Var.b = new z02(this, (byte) 7);
        float O = pl.O(3.3333333f);
        float O2 = pl.O(0.6666667f);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(1.0f);
        float O4 = pl.O(0.6666667f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        aVar.T(jm0Var5, mm0Var, false);
        braVar.a0 = jm0Var5;
        braVar.b0 = mm0Var;
        braVar.A();
        braVar.setMenuGlassColorProvider(h0e.l(stbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(jm0Var5, mm0Var);
        if (c35Var5 != null && c35Var4 != null) {
            a35 a35Var = new a35(c35Var5, c35Var4);
            jm0 jm0Var6 = new jm0(a35Var, c35Var4, z25Var);
            jm0Var6.k = true;
            int M12 = pl.M(48.0f);
            jm0Var6.d = M12;
            jm0Var6.e = M12;
            jm0Var6.j = this.e;
            braVar.B0 = jm0Var6;
            braVar.C0 = a35Var;
        }
        hg9Var.h(1L, false);
        this.e.i(this.d);
        f25 f25Var2 = this.e;
        f25Var2.a = new z02(this, (byte) 8);
        if (t15Var != null) {
            f25Var2.p = new z02(this, (byte) 9);
            vq vqVar2 = f25Var2.q;
            if (vqVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                f25Var2.q = obj;
                vqVar = obj;
            } else {
                i2 = -1;
                vqVar = vqVar2;
            }
            vqVar.b = i2;
        }
    }

    public static boolean J(l22 l22Var) {
        if (l22Var != null && l22Var.getImeMode() == 0 && l22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(l22 l22Var) {
        if (l22Var != null) {
            int i = uub.b;
            Object tag = l22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            l22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                uub.c0(l22Var, true);
                l22Var.i();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static float j1(l22 l22Var) {
        if (l22Var != null && !l22Var.Z()) {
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
        if (user != null && !mhc.D(user) && !mhc.v(user) && !mhc.z(user) && !mhc.C(user.id) && !mhc.B(user) && !mhc.u(user) && user.id != 489000 && !ah7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A(l22 l22Var) {
        float j1 = j1(l22Var);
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
        ofFloat.addUpdateListener(new a12(this, (byte) 2));
        ofFloat.addListener(new ry(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        r22 r22Var = this.d3;
        if (r22Var != null && !this.A2) {
            boolean x = r22Var.x();
            this.A2 = true;
            ie7 ie7Var = new ie7(this, editTextBoldCursor, z, (byte) 11);
            if (x) {
                j = 200;
            } else {
                j = 0;
            }
            pl.f3(ie7Var, j);
        }
    }

    public final void B() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            wtb.A1(p0, drawable);
            this.f4 = p0;
            N(p0);
            E(true);
            this.d.invalidate();
        }
    }

    public final void C(yy yyVar) {
        int i;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setTranslationY(yyVar.D - yyVar.f);
            View backButton = braVar.getBackButton();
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
            braVar.setForceSkipTouches(z);
            if (braVar.getDoneButton() != null) {
                braVar.a0(1.0f - yyVar.l, m0() - pl.M(7.0f), pl.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                break;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.v();
            }
            i++;
        }
        int i2 = this.N2;
        es7.f(i2).n(this, es7.T0);
        es7.f(i2).n(this, es7.Z4);
        es7.f(i2).n(this, es7.i5);
        es7.f(i2).n(this, es7.F1);
        this.W0 = true;
        u12 u12Var = this.N1;
        if (u12Var != null) {
            u12Var.q();
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            x12Var.q();
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            R();
        } else if (i == 3) {
            Q();
        } else if (i == 4) {
            Q();
        } else if (i == 5) {
            Q();
            z12 z12Var = this.R1;
            if (z12Var != null) {
                z12Var.setEphemeralFactor(f);
                z12Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.g4 = f;
            r52 r52Var = this.i2;
            if (r52Var != null && r52Var.e != f) {
                r52Var.e = f;
                r52Var.a();
            }
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.invalidate();
            }
        }
    }

    public final void D0() {
        if (!this.N && this.d != null && this.H1 != null) {
            M0();
        }
    }

    public final void E(boolean z) {
        l22 l22Var;
        l22 l22Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        q72 q72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        bra braVar = this.h2;
        if (braVar != null) {
            ara araVar = braVar.c;
            r52 r52Var = this.i2;
            if (r52Var != null && (l22Var = this.H1) != null) {
                l22 l22Var3 = this.I1;
                if (l22Var3 != null && r52Var.d == 0.0f) {
                    l22Var2 = l22Var3;
                } else {
                    l22Var2 = l22Var;
                }
                s22 headerSpec = l22Var2.getHeaderSpec();
                l22 l22Var4 = this.j4;
                boolean z5 = true;
                if (l22Var2 != l22Var4 && (l22Var4 == null || (q72Var = this.w1) == null || ((l22Var2 != (chatAttachAlertPhotoLayout = this.p1) || l22Var4 != q72Var) && (l22Var2 != q72Var || l22Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (r52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !l22Var2.a0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                l22 l22Var5 = this.j4;
                if (l22Var5 != l22Var2) {
                    this.j4 = l22Var2;
                    if (l22Var5 != null) {
                        l22Var5.z(false);
                    }
                    l22Var2.z(true);
                }
                if (r52Var.d >= 0.5f) {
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
                    if (z && braVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!braVar.N()) {
                            braVar.setTitle(charSequence);
                            braVar.e0(b, araVar.f);
                        } else {
                            araVar.h = b;
                            araVar.e(charSequence, z6, 150L, k63.h);
                            araVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        braVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    braVar.e0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        braVar.setBackButtonImageAnimated(i);
                    } else {
                        braVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (braVar.getDoneButton() == null) {
                        braVar.B(40, qf6.M0(2131751710, null), dra.b, cra.b);
                        braVar.a0(1.0f - this.f3.l, m0() - pl.M(7.0f), pl.M(7.0f));
                    }
                    braVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    era eraVar = braVar.n;
                    if (eraVar != null) {
                        braVar.removeView(eraVar);
                        braVar.n = null;
                        braVar.r();
                        braVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !l22Var2.a0()) {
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
            r = mhc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = qf6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qf6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = qf6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(qf6.M0(2131747545, "OK"), new qe(this, tL_attachMenuBot, user, (byte) 20));
        op8.y("Cancel", 2131752562, alertDialog$Builder, null);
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
            t22 t22Var = this.o3;
            if (i == t22Var.a && round == t22Var.b) {
                return;
            }
            for (View view : g0) {
                r12 r12Var = this.B2;
                if (view == r12Var) {
                    i2 = t22Var.b;
                } else {
                    i2 = t22Var.a;
                }
                if (view == r12Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            t22Var.a = i;
            t22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i < l22VarArr.length) {
                l22 l22Var = l22VarArr[i];
                if (l22Var != null) {
                    l22Var.L();
                }
                i++;
            } else {
                this.g3 = true;
                return;
            }
        }
    }

    @Override
    public final void G(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                break;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        q22 q22Var = this.E2;
        if (q22Var != null) {
            q22Var.f();
        }
    }

    public final void H() {
        boolean z = false;
        pl.q3(this, 0, false, null);
        if (pl.B(p0()) > 0.721d) {
            z = true;
        }
        pl.k3(this, z);
    }

    public final void H0() {
        ly0 ly0Var;
        u87 u87Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (u87Var != null && u87Var.q5() && !oe2.z(i, 24, u87.B0(this.L2.k)) && (eVar instanceof cw1)) {
            cw1 cw1Var = (cw1) eVar;
            fb7 fb7Var = cw1Var.y5;
            if (fb7Var == null) {
                fb7Var = fb7.b(this.L2.k.suggested_post);
            }
            if (!c3b.R(i, fb7Var.a)) {
                cw1Var.vc(fb7Var);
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
            if (!ah7.s1(i).N3() && ah7.s1(i).n4.r1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof cw1)) {
            cw1 cw1Var2 = (cw1) eVar;
            if (cw1Var2.W7()) {
                rfd I = rj.I(getContext(), cw1Var2.a(), new z02(this, (byte) 13), this.a);
                if (I != null) {
                    ly0Var = (ly0) I.a;
                } else {
                    ly0Var = null;
                }
                this.n1 = ly0Var;
                return;
            }
        }
        l22 l22Var = this.H1;
        if (l22Var != this.p1 && l22Var != this.w1) {
            if (!l22Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    public final void I() {
        l22 l22Var;
        l25 l25Var;
        t62 t62Var;
        int i;
        yy yyVar = this.f3;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setRowHeight(yyVar.C);
        }
        p12 p12Var = this.e1;
        if (p12Var != null && (l25Var = this.c1) != null) {
            int left = p12Var.getLeft();
            int top = p12Var.getTop();
            Rect rect = this.f1;
            rect.set(yyVar.h, (int) Math.max(yyVar.u, 0.0f), yyVar.i, (int) Math.ceil(yyVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            l25Var.setBounds(rect);
            l25Var.setAlpha((int) (yyVar.F * 255.0f));
            rect.set(yyVar.h, (int) Math.floor(yyVar.G), yyVar.i, yyVar.e);
            rect.offset(i2, i3);
            l25 l25Var2 = this.d1;
            l25Var2.setBounds(rect);
            l25Var2.setAlpha((int) (yyVar.H * 255.0f));
            p12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.getFastScroll() != null && t62Var.getFastScroll().i0 != (i = ((int) (yyVar.E - yyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                t62Var.getFastScroll().i0 = i;
                if (t62Var.e1 != null && t62Var.getMeasuredHeight() != 0) {
                    t62Var.q1();
                    t62Var.p1(t62Var.getTop());
                    t62Var.e1.invalidate();
                }
            }
        }
        C(yyVar);
        q12 q12Var = this.X1;
        if (q12Var != null && q12Var.getVisibility() == 0) {
            u1();
        }
        if (yyVar.m && this.I1 != null) {
            l22 l22Var2 = this.H1;
            float f = yyVar.u - yyVar.q;
            if (l22Var2.getTranslationY() != f) {
                l22Var2.setTranslationY(f);
                l22Var2.t();
            }
            l22 l22Var3 = this.I1;
            float f2 = yyVar.u - yyVar.k[1];
            if (l22Var3.getTranslationY() != f2) {
                l22Var3.setTranslationY(f2);
                l22Var3.t();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                l22Var = this.H1;
            } else {
                l22Var = this.I1;
            }
            if (l22Var != null) {
                l22Var.R(yyVar);
            }
        }
        this.d.invalidate();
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
                d62 d62Var = new d62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = d62Var;
                this.F1[5] = d62Var;
                b62 b62Var = this.v4;
                if (b62Var != null) {
                    d62Var.setDelegate(b62Var);
                } else if (eVar instanceof cw1) {
                    d62Var.setDelegate(new z02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        stb stbVar = this.a;
        if (!z2 && z) {
            l92 l92Var = new l92(3, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            h32 h32Var = new h32(this, stbVar, getContext());
            this.r1 = h32Var;
            this.F1[3] = h32Var;
            h32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new z02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            TLRPC.Chat chat = ((cw1) eVar).e;
            h32 h32Var2 = this.r1;
            if ((chat == null || oe2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            h32Var2.setMaxSelectedFiles(i);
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
        stb stbVar = this.a;
        if (!z2) {
            l92 l92Var = new l92(5, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        if (this.q1 == null) {
            k42 k42Var = new k42(this, stbVar, getContext());
            this.q1 = k42Var;
            this.F1[2] = k42Var;
            k42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new e22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            TLRPC.Chat chat = ((cw1) eVar).e;
            k42 k42Var2 = this.q1;
            if (chat != null && !oe2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            k42Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        if ((eVar instanceof cw1) && ((cw1) eVar).V4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        stb stbVar = this.a;
        if (!z2 && z) {
            l92 l92Var = new l92(4, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            d52 d52Var = new d52(i, this, stbVar, getContext());
            this.v1 = d52Var;
            this.F1[4] = d52Var;
            d52Var.setDelegate(new f22(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof cw1) {
                TLRPC.Chat chat = ((cw1) eVar).e;
                d52 d52Var2 = this.v1;
                if ((chat == null || oe2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i2 = -1;
                }
                d52Var2.setMaxSelectedFiles(i2);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                d52 d52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                d52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        d52 d52Var4 = this.v1;
        d52Var4.r0 = this.O0;
        if (z) {
            d1(d52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            return ChatActivityEnterView.O(this.N2, ((cw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, k63.h);
            }
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            l22 l22Var = this.I1;
            if (l22Var == null) {
                l22Var = this.H1;
            }
            if ((l22Var instanceof s32) && (customActionBarColorKey = ((s32) l22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = wtb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        z25 z25Var = this.J4;
        if (z25Var.b != i) {
            z25Var.a(i);
            o1();
            p12 p12Var = this.e1;
            if (p12Var != null) {
                p12Var.invalidate();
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
        s12 s12Var = this.C2;
        if (s12Var == null) {
            return;
        }
        int childCount = s12Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            s12Var.getChildAt(i9);
        }
        boolean z2 = this.h3;
        if (z2) {
            i = wtb.Yg;
        } else {
            i = wtb.j5;
        }
        dy0 dy0Var = this.v2;
        stb stbVar = this.a;
        uub.X(dy0Var, i, stbVar);
        if (z2) {
            i2 = wtb.Yg;
        } else {
            i2 = wtb.j5;
        }
        int v0 = wtb.v0(i2, stbVar);
        if (this.X3 && v0 == this.W3) {
            z = false;
        } else {
            z = true;
        }
        this.X3 = true;
        this.W3 = v0;
        r7 r7Var = this.q2;
        if (z) {
            r7Var.setIconColor(v0);
        }
        Drawable background = r7Var.getBackground();
        if (z2) {
            i3 = wtb.Zg;
        } else {
            i3 = wtb.I5;
        }
        wtb.A1(wtb.v0(i3, stbVar), background);
        int i10 = wtb.E8;
        r7Var.O(wtb.v0(i10, stbVar), false);
        r7Var.O(wtb.v0(i10, stbVar), true);
        r7Var.I(wtb.v0(wtb.G8, stbVar));
        r7 r7Var2 = this.s2;
        if (r7Var2 != null && z) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.u2;
        if (r7Var3 != null) {
            if (z) {
                r7Var3.setIconColor(v0);
            }
            Drawable background2 = r7Var3.getBackground();
            if (z2) {
                i7 = wtb.Zg;
            } else {
                i7 = wtb.I5;
            }
            wtb.A1(wtb.v0(i7, stbVar), background2);
        }
        u12 u12Var = this.N1;
        stb stbVar2 = u12Var.M;
        hw3 hw3Var = u12Var.a;
        int i11 = u12Var.L;
        if (i11 == 0) {
            hw3Var.setHintTextColor(wtb.v0(wtb.H6, stbVar2));
            int i12 = wtb.G6;
            hw3Var.setCursorColor(wtb.v0(i12, stbVar2));
            hw3Var.setTextColor(wtb.v0(i12, stbVar2));
        } else if (i11 != 2 && i11 != 3) {
            hw3Var.setHintTextColor(wtb.v0(wtb.t5, stbVar2));
            hw3Var.setTextColor(wtb.v0(wtb.j5, stbVar2));
        } else {
            hw3Var.setHintTextColor(-1929379841);
            hw3Var.setTextColor(-1);
            hw3Var.setCursorColor(-1);
            hw3Var.setHandlesColor(-1);
            hw3Var.setHighlightColor(822083583);
            hw3Var.E = -1;
        }
        u12Var.c.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.Oe, stbVar2), PorterDuff.Mode.MULTIPLY));
        iw3 iw3Var = u12Var.d;
        if (iw3Var != null) {
            iw3Var.updateColors();
        }
        uub.l(s12Var, 21, wtb.A5, stbVar);
        if (z2) {
            i4 = wtb.Yg;
        } else {
            i4 = wtb.j5;
        }
        a aVar = this.g2;
        uub.l(aVar, 1, i4, stbVar);
        if (z2) {
            i5 = wtb.Zg;
        } else {
            i5 = wtb.I5;
        }
        uub.l(aVar, 3, i5, stbVar);
        if (z2) {
            i6 = wtb.Yg;
        } else {
            i6 = wtb.j5;
        }
        uub.l(aVar, 5, i6, stbVar);
        v1();
        int p0 = p0();
        wtb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i8 < l22VarArr.length) {
                l22 l22Var = l22VarArr[i8];
                if (l22Var != null) {
                    l22Var.i();
                }
                i8++;
            } else {
                H();
                return;
            }
        }
    }

    public final void P(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.P(boolean):void");
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        g22 g22Var = this.d;
        if (g22Var != null) {
            g22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof nva) {
                ((nva) obj).d();
            }
        }
        K();
        l22 l22Var = this.j4;
        this.j4 = null;
        if (l22Var != null) {
            l22Var.z(false);
        }
        S();
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.v(false);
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
            s32 s32Var = (s32) longSparseArray.valueAt(i);
            if (s32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(s32Var)) {
                    arrayList.add(s32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i2 >= l22VarArr.length) {
                break;
            }
            l22 l22Var2 = l22VarArr[i2];
            if (l22Var2 != null) {
                l22Var2.v();
                this.d.removeView(l22VarArr[i2]);
                l22VarArr[i2] = null;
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
                WeakHashMap weakHashMap = knc.a;
                anc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = ure.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ss4.d(this.O1, zzb.B(f2, f3, a, f));
    }

    public final void Q0() {
        g22 g22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        t22 t22Var = this.o3;
        t22Var.a = 0;
        t22Var.b = 0;
        t22Var.c = 0;
        t22Var.d = 0;
        t22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        l22 l22Var = this.u3;
        if (l22Var != null) {
            this.u3 = null;
            l22Var.H();
        }
        this.v3 = false;
        l22 l22Var2 = this.H1;
        if (l22Var2 != null) {
            l22Var2.E();
        }
        l22 l22Var3 = this.I1;
        if (l22Var3 != null && l22Var3 != this.H1) {
            l22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (g22Var = this.d) != null) {
            g22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        u12 u12Var = this.N1;
        if (u12Var != null && this.G4 != null) {
            l1();
        }
        if (u12Var != null) {
            u12Var.s(false);
            u12Var.e();
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            x12Var.s(false);
            x12Var.e();
        }
    }

    public final void R() {
        z12 z12Var = this.R1;
        r12 r12Var = this.Q1;
        q12 q12Var = this.X1;
        if (q12Var != null && q12Var.getVisibility() == 0 && q12Var.getAlpha() != 0.0f) {
            float f = this.s0.e;
            float abs = Math.abs(pl.T1(-1.0f, 1.0f, f));
            z12Var.setAlpha(abs * abs * abs * abs);
            r12Var.setTranslationY(pl.T1(0.0f, ((q12Var.getTranslationY() + q12Var.getTop()) - r12Var.getTop()) + pl.M(8.0f), k63.j.getInterpolation(f)));
            return;
        }
        r12Var.setTranslationY(0.0f);
        z12Var.setAlpha(1.0f);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            cw1 cw1Var = (cw1) eVar;
            TLRPC.Chat chat = cw1Var.e;
            if (cw1Var.i() != null || ((oe2.T(chat) && chat.megagroup) || !oe2.T(chat))) {
                SharedPreferences.Editor edit = ah7.s1(this.N2).Z3.edit();
                edit.putBoolean("silent_" + cw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        B();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.t0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        l22 l22Var = this.H1;
        if (l22Var != null) {
            i3 = l22Var.getSelectedItemsCount();
        }
        return rj.Y(this.N2, k0, f0() + i3, new qic() {
            @Override
            public final void a(Object obj) {
                x22 x22Var = x22.this;
                x22Var.M2 = true;
                x22Var.d3.t0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        bra braVar = this.h2;
        if (braVar != null && braVar.N) {
            braVar.w(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        rl1 rl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(rl1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(rl1Var);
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
        q12 q12Var;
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
        t12 t12Var;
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
            l22 l22Var = this.I1;
            if (l22Var != null && ((this.H1 instanceof q72) || (l22Var instanceof q72))) {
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
            r52 r52Var = this.i2;
            if (r52Var != null) {
                f2 = r52Var.d;
            } else {
                f2 = 0.0f;
            }
            yyVar.l = f2;
            yyVar.a(this.g4);
            if (yyVar.m) {
                float f13 = yyVar.p;
                f3 = (pl.M(78.0f) * yyVar.o) + en4.z(fArr[1], f13, yyVar.n, f13);
            } else if (yyVar.r) {
                float f14 = fArr[0];
                f3 = en4.z(fArr[1], f14, yyVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = yyVar.l;
            yyVar.u = en4.z(0.0f, max, f15, max) - yyVar.t;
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
            q12 q12Var2 = this.X1;
            if (q12Var2 != null && q12Var2.getVisibility() == 0 && q12Var2.getAlpha() > 0.0f) {
                float s0 = s0(yyVar) + q12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(q12Var2.getX() + f16, s0 + f16, (q12Var2.getX() + q12Var2.getWidth()) - f16, (s0 + q12Var2.getHeight()) - f16);
                yyVar.z = q12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            yyVar.B = 0.0f;
            r12 r12Var = this.B2;
            if (r12Var != null) {
                q12Var = q12Var2;
                z(yyVar, r12Var, r12Var.getY(), M2, M2, r12Var.getAlpha());
            } else {
                q12Var = q12Var2;
            }
            r12 r12Var2 = this.M1;
            if (r12Var2 != null && (t12Var = this.L1) != null && t12Var.getAlpha() > 0.0f) {
                z(yyVar, r12Var2, r12Var2.getY(), M2 + t12Var.getTop() + ((int) this.Z2), 0, r12Var2.getAlpha() * t12Var.getAlpha());
            }
            r12 r12Var3 = this.Q1;
            if (r12Var3 != null) {
                if (q12Var != null && q12Var.getVisibility() == 0 && q12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    z(yyVar, r12Var3, r12Var3.getTop(), 0, 0, (f4 - f11) * r12Var3.getAlpha());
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
            l22 l22Var2 = this.I1;
            if (l22Var2 == null || r52Var == null || r52Var.d != 0.0f) {
                l22Var2 = this.H1;
            }
            if (this.H1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            l22 l22Var3 = this.I1;
            if (l22Var3 != null) {
                if (yyVar.m) {
                    f9 = yyVar.n;
                } else if (yyVar.r) {
                    f9 = yyVar.s;
                } else {
                    f9 = f4;
                }
                if (l22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = en4.z(f10, f5, f9, f5);
            }
            float M3 = pl.M(6.0f) + N0() + yyVar.f;
            if (!rectF2.isEmpty()) {
                M3 = en4.z(rectF2.bottom + pl.M(5.33f), M3, yyVar.z, M3);
            }
            yyVar.E = M3;
            if (!l22Var2.l() && r52Var != null && r52Var.h && r52Var.g) {
                f6 = r52Var.d;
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
            l22 l22Var4 = this.H1;
            l22 l22Var5 = this.I1;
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
            if (l22Var4 == yyVar.M && l22Var5 == yyVar.N && yyVar.K == yyVar.L) {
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
            yyVar.M = l22Var4;
            yyVar.N = l22Var5;
            if (z3) {
                yyVar.a++;
                this.c4 = r17;
                try {
                    I();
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
        ow3 j0 = j0();
        this.h1 = z;
        ow3 j02 = j0();
        int i2 = 0;
        if (this.M1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        l22 l22Var = this.H1;
        if (l22Var != this.p1 && l22Var != this.w1) {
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
        q12 q12Var = this.X1;
        float f3 = 1.0f;
        t12 t12Var = this.L1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            q12Var.setVisibility(i3);
            ViewPropertyAnimator animate = q12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).setUpdateListener(new a12(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final x22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    x22 x22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                x22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                x22Var.X1.setVisibility(8);
                            }
                            x22Var.w1();
                            return;
                    }
                }
            }).start();
            t12Var.setVisibility(0);
            ViewPropertyAnimator animate2 = t12Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = t12Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(k63Var).setUpdateListener(new a12(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final x22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    x22 x22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                x22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                x22Var.X1.setVisibility(8);
                            }
                            x22Var.w1();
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
            q12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q12Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            t12Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = t12Var.getMeasuredHeight();
            }
            t12Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            t12Var.setVisibility(i2);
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
        mc1Var.p(new vu2(this));
        g22 g22Var = this.d;
        g22Var.addView(this.G4, g22Var.indexOfChild(this.M1), sye.e(-1, -1, 83));
        mc1 mc1Var2 = this.G4;
        mc1Var2.getAdapter().c = false;
        mc1Var2.getAdapter().d = false;
        mc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof cw1) {
            mc1Var2.getAdapter().n0 = false;
            cw1 cw1Var = (cw1) eVar;
            q57 adapter = mc1Var2.getAdapter();
            cw1Var.i();
            TLRPC.Chat chat = cw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            mc1Var2.getAdapter().V(cw1Var.s8);
            q57 adapter2 = mc1Var2.getAdapter();
            if (cw1Var.e == null) {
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

    public final void U0(int i, u87 u87Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (u87Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == u87Var && this.K2 == i) {
            return;
        }
        this.L2 = u87Var;
        if (u87Var != null && u87Var.A2()) {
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
            s32 s32Var = (s32) arrayList.get(size);
            if ((s32Var != this.H1 || this.N) && s32Var != this.I1) {
                arrayList.remove(size);
                s32Var.v();
                ViewParent parent = s32Var.getParent();
                g22 g22Var = this.d;
                if (parent == g22Var) {
                    g22Var.removeView(s32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        q52 q52Var = this.C1;
        if (q52Var != null) {
            q52Var.setSendTransitionProgress(f);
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
        g22 g22Var;
        float f;
        dn0 dn0Var = this.h4;
        if (dn0Var.f == z) {
            ua4 ua4Var = dn0Var.h;
            if (ua4Var != null && ua4Var.h) {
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
        if (z2 && (g22Var = this.d) != null && g22Var.isAttachedToWindow()) {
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
        p82 p82Var = this.s1;
        if (p82Var != null) {
            qd qdVar2 = p82Var.x1;
            if (qdVar2 != null) {
                p82Var.x1 = null;
                qdVar2.dismiss();
            }
            e51 e51Var = p82Var.w1;
            if (e51Var != null && e51Var.isShowing()) {
                e51Var.X();
                e51Var.C0();
            }
        }
        p82 p82Var2 = this.t1;
        if (p82Var2 != null) {
            qd qdVar3 = p82Var2.x1;
            if (qdVar3 != null) {
                p82Var2.x1 = null;
                qdVar3.dismiss();
            }
            e51 e51Var2 = p82Var2.w1;
            if (e51Var2 != null && e51Var2.isShowing()) {
                e51Var2.X();
                e51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().z(false, true);
        }
        ry1 ry1Var = this.m1;
        if (ry1Var != null) {
            this.m1 = null;
            ry1Var.f(false);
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
        u12 u12Var = this.N1;
        if (u12Var != null) {
            pl.v1(u12Var.getEditText());
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            pl.v1(x12Var.getEditText());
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
            g22 g22Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (g22Var != null) {
                i2 = g22Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(g22Var, property, pl.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, go.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(k63.g);
            this.y.addListener(new ry(this, (byte) 0));
            es7.e().k(es7.j1, 512);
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
            x22 x22Var = chatAttachAlertPhotoLayout.d;
            if (x22Var.Z1 == 0 || x22Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.v1 = z;
        }
    }

    public final void Z(l22 l22Var) {
        q72 q72Var = this.w1;
        if (l22Var == q72Var) {
            q72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = q72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                q72Var.d0 = null;
            }
            q72Var.O.setAlpha(0.0f);
            q72Var.V = null;
            p72 p72Var = q72Var.M;
            ArrayList arrayList = p72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((o72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    n72 n72Var = (n72) arrayList2.get(i2);
                    eva evaVar = n72Var.s;
                    if (evaVar != null) {
                        evaVar.b(n72Var.O.z);
                        n72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            p72Var.c.clear();
            p72Var.h = new ArrayList();
            p72Var.d = new HashMap();
            p72Var.requestLayout();
            q72Var.f0();
        }
        l22Var.setVisibility(8);
        if (l22Var != this.p1) {
            ViewParent parent = l22Var.getParent();
            g22 g22Var = this.d;
            if (parent == g22Var) {
                g22Var.removeView(l22Var);
            }
        }
        l22Var.A();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        pl.i2(qf6.M0(2131754917, "AccDescrAttachButton"));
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
        r7 r7Var = this.w2;
        if (r7Var != null) {
            this.v2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    public final void a1(long r20, java.lang.String r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = qf6.M0(2131752079, null);
        dy0 dy0Var = this.v2;
        dy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            dy0Var.setTranslationY(-pl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof cw1) && oe2.V(((cw1) eVar).e)) {
            new c41(this.y2, this.a).f(ah7.s1(this.N2).n4.r1.f(), new gz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            nva nvaVar = this.R3;
            if (nvaVar != null) {
                nvaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(s22 s22Var, boolean z) {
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
            s22Var.c = qf6.M0(2131753943, null);
            s22Var.d = new tr0(this, (byte) 2);
            s22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            dy0 dy0Var = this.v2;
            if (dy0Var != null) {
                charSequence = dy0Var.getText();
            }
            s22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                s22Var.d = new tr0(this, (byte) 3);
                s22Var.e = (byte) 2;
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
        s22Var.g = z4;
        if (z3 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z5 = true;
                s22Var.h = z5;
                if (z3 || !this.H0 || this.w2 == null) {
                    z6 = false;
                }
                s22Var.i = z6;
            }
        }
        z5 = false;
        s22Var.h = z5;
        if (z3) {
        }
        z6 = false;
        s22Var.i = z6;
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        u12 u12Var;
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
        l22 l22Var;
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
        r12 r12Var = this.M1;
        if (r12Var.getTag() != null) {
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
        r12Var.setTag(num);
        u12 u12Var2 = this.N1;
        if (u12Var2.getEditText().isFocused()) {
            j(u12Var2.getEditText());
        }
        u12Var2.m(true);
        this.Y1.m(true);
        r52 r52Var = this.i2;
        r12 r12Var2 = this.B2;
        r12 r12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                r12Var.setVisibility(0);
            }
            r12Var3.setVisibility(0);
        } else if (this.b2 && !r52Var.f) {
            r12Var2.setVisibility(0);
        }
        l22 l22Var2 = this.H1;
        if ((l22Var2 == this.p1 || l22Var2 == this.w1) && this.h1) {
            z4 = true;
        } else {
            z4 = false;
        }
        q12 q12Var = this.X1;
        t12 t12Var = this.L1;
        z12 z12Var = this.R1;
        float f20 = 1.0f;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z4) {
                q12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(r12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(t12Var, property, f12));
            if (z && !z4) {
                t12Var.setVisibility(0);
                u12Var = u12Var2;
                arrayList.add(ObjectAnimator.ofFloat(t12Var, View.TRANSLATION_Y, 0.0f));
            } else {
                u12Var = u12Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var, property3, f18));
            if (r52Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = pl.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(r12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = pl.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new a12(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z4, (byte) 3));
            this.V1.start();
            i = 0;
        } else {
            u12Var = u12Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            r12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            t12Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                t12Var.setVisibility(0);
                f3 = 0.0f;
                t12Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            r12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            r12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            r12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            q12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            q12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            z12Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            z12Var.setScaleY(f9);
            if (r52Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = pl.M(48.0f);
                }
                r12Var.setTranslationY(M);
            } else if (this.b2 && ((l22Var = this.H1) == null || l22Var.X())) {
                if (z) {
                    f10 = pl.M(84.0f);
                } else {
                    f10 = f3;
                }
                r12Var2.setTranslationY(f10);
            }
            if (!z) {
                r12Var.setVisibility(4);
                r12Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        z12Var.g(i, z2);
        if (this.L2 != null) {
            M1 = 0;
        } else {
            M1 = ah7.s1(this.N2).M1(k0());
        }
        z12Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u12Var.getLayoutParams();
        int max = Math.max(pl.M(48.0f), z12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            u12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        r22 r22Var = this.d3;
        if (r22Var != null && !this.B4) {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            r22Var.n(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        l22 l22Var;
        if (this.E == 1) {
            yy yyVar = this.f3;
            float f = yyVar.t;
            nva nvaVar = this.R3;
            if (nvaVar != null) {
                this.R3 = null;
                nvaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            d22 d22Var = this.Q3;
            d22Var.getClass();
            d22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            ko1 ko1Var = this.T3;
            this.T3 = null;
            if (ko1Var != null) {
                ko1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (l22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new tk(this, l22Var, (byte) 7));
                ofFloat.addListener(new v5(this, l22Var, (byte) 14));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(k63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            yyVar.t = 0.0f;
            l22 l22Var2 = this.H1;
            if (l22Var2 != null) {
                l22Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(l22 l22Var) {
        long j = this.f2;
        l92 l92Var = this.U0;
        if (l22Var == l92Var) {
            j = l92Var.L;
        } else if (l22Var == this.p1) {
            j = 1;
        } else if (l22Var == this.r1) {
            j = 3;
        } else if (l22Var == this.v1) {
            j = 4;
        } else if (l22Var == this.q1) {
            j = 5;
        } else if (l22Var == this.u1) {
            j = 6;
        } else if (l22Var == this.s1) {
            j = 9;
        } else if (l22Var == this.x1) {
            j = 10;
        } else if (l22Var == this.y1) {
            j = 11;
        } else if (l22Var == this.t1) {
            j = 12;
        } else if (l22Var == this.z1) {
            j = 14;
        } else if (l22Var == this.A1) {
            j = 13;
        } else if (l22Var == this.B1) {
            j = 16;
        } else if (l22Var == this.C1) {
            j = 17;
        }
        e1(l22Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.T0 && i != es7.Z4 && i != es7.F1) {
            if (i == es7.i5) {
                this.L0 = ah7.s1(ygc.t0).H0();
                return;
            }
            return;
        }
        q22 q22Var = this.E2;
        if (q22Var != null) {
            q22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        x12 x12Var;
        u12 u12Var;
        if (!this.H1.w() && !this.N) {
            l22 l22Var = this.H1;
            q52 q52Var = this.C1;
            if (l22Var == q52Var && q52Var != null && !q52Var.W && q52Var.a1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.D1 = z;
            if (!z && (u12Var = this.N1) != null) {
                j(u12Var.getEditText());
            }
            if (!this.D1 && (x12Var = this.Y1) != null) {
                j(x12Var.getEditText());
            }
            e eVar = this.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.F4;
            stb stbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
                    String M0 = qf6.M0(2131751356, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131751357, null);
                    alertDialog$Builder.j(qf6.M0(2131751363, null), new z02(this, (byte) 0));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), new z02(this, (byte) 3));
                    qdVar.setOnCancelListener(new bt0(this, (byte) 3));
                    qdVar.O = new o1(this, (byte) 14);
                    this.E4 = qdVar;
                    qdVar.show();
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, stbVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                l22[] l22VarArr = this.F1;
                if (i >= l22VarArr.length) {
                    break;
                }
                l22 l22Var2 = l22VarArr[i];
                if (l22Var2 != null && this.H1 != l22Var2) {
                    l22Var2.w();
                }
                i++;
            }
            pl.q3(this, mo2.o(wtb.v0(wtb.a7, stbVar), 0), true, new z02(this, (byte) 14));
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
                    pl.e3(new gz1(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                pl.f3(new rt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(l22 l22Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        d72 d72Var;
        d72 d72Var2;
        s32 s32Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        x22 x22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (x22Var.z2 == null && x22Var.I1 == null && x22Var.V1 == null) {
            l22 l22Var2 = x22Var.H1;
            if (l22Var2 == l22Var) {
                l22Var2.V();
                return;
            }
            p82 p82Var = x22Var.t1;
            e eVar = x22Var.k1;
            if (l22Var == p82Var && !ygc.h(x22Var.N2).p()) {
                new dq8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            x22Var.w0.a(z2, z);
            x22Var.y0.h(Long.valueOf(j), z);
            x22Var.H2 = false;
            x22Var.F2 = false;
            x22Var.J2 = 0.0f;
            x22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = x22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            r12 r12Var = x22Var.B2;
            r12Var.setAlpha(1.0f);
            r12Var.setTranslationY(x22Var.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = x22Var.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((s32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            x22Var.f2 = j;
            s12 s12Var = x22Var.C2;
            int childCount = s12Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = s12Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof n22) {
                    ((n22) childAt).b(true);
                } else if (childAt instanceof m22) {
                    ((m22) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            x22Var.I1 = l22Var;
            bra braVar = x22Var.h2;
            if (braVar != null) {
                braVar.v(false);
            }
            r52 r52Var = x22Var.i2;
            if (r52Var.d == f3) {
                x22Var.p1(x22Var.I1);
            }
            if (x22Var.I1.q() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (r52Var.g != z3) {
                r52Var.g = z3;
                r52Var.a();
            }
            x22Var.S();
            x22Var.H1.B();
            l22 l22Var3 = x22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
            if (l22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            x22Var.I1.T(x22Var.H1);
            x22Var.I1.setVisibility(0);
            x22Var.A(x22Var.I1);
            x22Var.K();
            if (l22Var.getParent() != null) {
                x22Var.d.removeView(x22Var.I1);
            }
            int indexOfChild = x22Var.d.indexOfChild(x22Var.H1);
            if (x22Var.I1.getParent() != x22Var.d) {
                O0(x22Var.I1);
                g22 g22Var = x22Var.d;
                l22 l22Var4 = x22Var.I1;
                if (l22Var4 != x22Var.u1) {
                    indexOfChild++;
                }
                g22Var.addView(l22Var4, indexOfChild, sye.c(-1.0f, -1));
            }
            tr0 tr0Var = new tr0(x22Var, (byte) 7);
            l22 l22Var5 = x22Var.H1;
            boolean z4 = l22Var5 instanceof q72;
            d22 d22Var = x22Var.j1;
            if (!z4 && !(x22Var.I1 instanceof q72)) {
                if (z) {
                    AnimatorSet animatorSet = x22Var.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        x22Var.p2 = null;
                    }
                    x22Var.S0 = false;
                    if (r52Var.f) {
                        r52Var.f = false;
                        x22Var.u0.a(false, true);
                        if (x22Var.b2 && x22Var.M1.getTag() == null) {
                            r12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            pl.n3(x22Var, eVar.isLightStatusBar());
                        }
                    }
                    x22Var.T();
                    yy yyVar = x22Var.f3;
                    yyVar.p = Math.max(yyVar.k[0], f3);
                    yyVar.q = yyVar.u;
                    yyVar.n = f3;
                    yyVar.o = f3;
                    yyVar.m = true;
                    x22Var.I1.setAlpha(f3);
                    l22 l22Var6 = x22Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x22Var.H1, d22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(r52Var, r52.i, r52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(k63.f);
                    x22Var = this;
                    animatorSet2.addListener(new c22(x22Var, yyVar, tr0Var, l22Var6, (byte) 0));
                    x22Var.z2 = animatorSet2;
                    l22 l22Var7 = x22Var.H1;
                    d22Var.getClass();
                    d22Var.a(l22Var7, valueOf);
                    animatorSet2.start();
                } else {
                    l22Var5.setAlpha(f3);
                    tr0Var.run();
                    x22Var.u1();
                    x22Var.d.invalidate();
                }
            } else {
                int max = Math.max(x22Var.I1.getWidth(), x22Var.H1.getWidth());
                l22 l22Var8 = x22Var.I1;
                if (l22Var8 instanceof q72) {
                    l22Var8.setTranslationX(max);
                    l22 l22Var9 = x22Var.H1;
                    if ((l22Var9 instanceof ChatAttachAlertPhotoLayout) && (d72Var2 = ((ChatAttachAlertPhotoLayout) l22Var9).e0) != null) {
                        d72Var2.setVisibility(4);
                    }
                } else {
                    x22Var.H1.setTranslationX(-max);
                    l22 l22Var10 = x22Var.I1;
                    if (l22Var10 == chatAttachAlertPhotoLayout && (d72Var = ((ChatAttachAlertPhotoLayout) l22Var10).e0) != null) {
                        d72Var.setVisibility(0);
                    }
                }
                x22Var.I1.setAlpha(1.0f);
                x22Var.H1.setAlpha(1.0f);
                l22 l22Var11 = x22Var.H1;
                if (z) {
                    d22Var.getClass();
                    d22Var.a(l22Var11, valueOf);
                    x22Var.d.getViewTreeObserver().addOnPreDrawListener(new ug1(x22Var, l22Var, tr0Var, (byte) 1));
                } else {
                    l22Var11.C(1.0f);
                    x22Var.I1.C(1.0f);
                    x22Var.H1.t();
                    x22Var.I1.t();
                    x22Var.d.invalidate();
                    l22 l22Var12 = x22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    d22Var.getClass();
                    d22Var.a(l22Var12, valueOf2);
                    tr0Var.run();
                }
            }
            a aVar = x22Var.g2;
            if (aVar != null) {
                boolean z5 = l22Var instanceof s32;
                if (z5) {
                    s32Var = (s32) l22Var;
                } else {
                    s32Var = null;
                }
                if (s32Var != null && s32Var.i0) {
                    int customActionBarColorKey = s32Var.getCustomActionBarColorKey();
                    stb stbVar = x22Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = wtb.v0(customActionBarColorKey, stbVar);
                    } else {
                        customActionBarBackground = s32Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = s32Var.l0;
                    x22Var.b1 = z6;
                    x22Var.m3 = i7;
                    x22Var.l3 = true;
                    qw0 qw0Var = new qw0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    qw0Var.c(qw0Var.a, i2, stbVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    qw0Var.c(qw0Var.b, i3, stbVar);
                    aVar.updateColors();
                    qw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (braVar != null) {
                        int a = qw0Var.a(wtb.G6);
                        braVar.setTitleColor(a);
                        i = 0;
                        braVar.c0(a, false);
                        braVar.b0(qw0Var.a(wtb.u8), false);
                        braVar.g0();
                    } else {
                        i = 0;
                    }
                    x22Var.N(i7);
                } else {
                    i = 0;
                    if (x22Var.l3) {
                        x22Var.l3 = false;
                        x22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        x22Var.v1();
                        x22Var.B0();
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
        y87 y87Var;
        w87 w87Var;
        e eVar = this.k1;
        if (!(eVar instanceof cw1) || (y87Var = ((cw1) eVar).x5) == null || (w87Var = y87Var.b) == null) {
            return 0;
        }
        return w87Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        x22 x22Var;
        if (this.s1 == null) {
            x22Var = this;
            p82 p82Var = new p82(x22Var, getContext(), false, this.a, bool);
            x22Var.s1 = p82Var;
            x22Var.F1[1] = p82Var;
            p82Var.setDelegate(new z02(x22Var, (byte) 18));
        } else {
            x22Var = this;
        }
        x22Var.e1(x22Var.s1, 9L, z);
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
        r12 r12Var;
        r12 r12Var2;
        r12 r12Var3;
        vn vnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (r12Var = this.M1) != null && (r12Var2 = this.Q1) != null && (r12Var3 = this.B2) != null && (vnVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {r12Var, r12Var2, r12Var3, vnVar, radialProgressView};
            this.p3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        t22 t22Var = this.o3;
        int i3 = t22Var.c - i;
        if (i3 > 0) {
            l22 l22Var = this.H1;
            if (l22Var != null) {
                recyclerView = l22Var.getKeyboardList();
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
                t22Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<wub> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i < l22VarArr.length) {
                l22 l22Var = l22VarArr[i];
                if (l22Var != null && (themeDescriptions = l22Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            return ((cw1) eVar).e;
        }
        return ah7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        l22 l22Var = this.u3;
        if (l22Var != null) {
            this.u3 = null;
            l22Var.H();
        }
        l22 l22Var2 = this.H1;
        if (l22Var2 == null) {
            return;
        }
        this.u3 = l22Var2;
        t22 t22Var = this.o3;
        int i2 = t22Var.a;
        int i3 = this.b0;
        if (i3 < 0) {
            i3 = this.T.g;
        }
        this.w3 = Math.max(i2, Math.max(0, i3 - this.T.e));
        this.x3 = t22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof s32) && !this.H2) {
            if (z) {
                i = 8;
            }
            this.B2.setVisibility(i);
        }
        this.u3.I(z);
    }

    public final float i0() {
        r12 r12Var = this.M1;
        float alpha = 1.0f - r12Var.getAlpha();
        return r12Var.getMeasuredHeight() - (alpha * (r12Var.getMeasuredHeight() - pl.M(84.0f)));
    }

    public final void i1() {
        l22 l22Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (l22Var = this.H1) != null) {
            boolean z = true;
            if (l22Var.getOwnEmojiPanelView() != null) {
                if (this.H1.p()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                ow3 j0 = j0();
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

    public final ow3 j0() {
        l22 l22Var;
        if (this.h1 && ((l22Var = this.H1) == this.p1 || l22Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            return ((cw1) eVar).a();
        }
        return this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        l22 l22Var;
        float f;
        int i;
        boolean z3;
        this.u0.a(z, z2);
        r52 r52Var = this.i2;
        if (z != r52Var.f) {
            r52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            r12 r12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                r12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    if (this.h3) {
                        i = wtb.kh;
                    } else {
                        i = wtb.h5;
                    }
                    if (mo2.h(wtb.v0(i, this.a)) > 0.699999988079071d) {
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
                animatorSet2.setDuration(Math.abs(f - r52Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                dn dnVar = r52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r52Var, dnVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new y7((byte) 15, this, z));
                this.p2.setInterpolator(k63.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((l22Var = this.H1) == null || l22Var.X())) {
                r12Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            r52Var.b(f2);
        }
    }

    public final int l0() {
        q12 q12Var;
        int N0 = N0() + pl.M(7.0f);
        if (this.h1 && (q12Var = this.X1) != null && q12Var.getVisibility() == 0 && q12Var.getAlpha() > 0.0f) {
            return pl.W1(q12Var.getAlpha(), N0, q12Var.getMeasuredHeight() + pl.M(11.0f) + pl.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        u12 u12Var = this.N1;
        u12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            l22 l22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((l22Var == chatAttachAlertPhotoLayout || l22Var == this.w1) && this.h1) {
                q12 q12Var = this.X1;
                alpha = (q12Var.getAlpha() * q12Var.getMeasuredHeight()) + (q12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-u12Var.getHeight()) - this.o3.a;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.m1(int):void");
    }

    public final kra n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            kra kraVar = new kra(getContext());
            this.k2 = kraVar;
            this.d.addView(kraVar, sye.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        ow3 ow3Var;
        s44 s44Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ow3Var = this.N1;
            } else {
                ow3Var = this.Y1;
            }
            if (ow3Var != null) {
                s44Var = ow3Var.getEmojiView();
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

    public final int o0(l22 l22Var) {
        int q0 = (q0() + l22Var.getButtonsHideOffset()) - pl.M(13.0f);
        if (l22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        l25 l25Var = this.d1;
        if (l25Var != null) {
            l25Var.updateColors();
            l25Var.invalidateSelf();
        }
        l25 l25Var2 = this.c1;
        if (l25Var2 != null) {
            l25Var2.updateColors();
            l25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((l25) arrayList.get(i)).updateColors();
                ((l25) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        bra braVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (braVar = this.h2) == null || !braVar.R()) {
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
        stb stbVar = this.a;
        if (z) {
            return wtb.v0(wtb.kh, stbVar);
        }
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = wtb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            long longValue = ((Long) xa6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += xa6Var.c();
            }
        }
        float a = yze.a(f, 0.0f, 1.0f);
        int v0 = wtb.v0(wtb.h5, stbVar);
        if (o) {
            i = wtb.a7;
        } else {
            i = wtb.i5;
        }
        return mo2.f(a, v0, wtb.v0(i, stbVar));
    }

    public final void p1(l22 l22Var) {
        boolean z;
        bra braVar;
        if (l22Var != null && !l22Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        r52 r52Var = this.i2;
        if (r52Var != null && r52Var.h != z) {
            r52Var.h = z;
            r52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (braVar = this.h2) != null) {
                braVar.v(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.q():void");
    }

    public final int q0() {
        int i;
        q12 q12Var = this.X1;
        if (q12Var != null) {
            i = (int) (q12Var.getAlpha() * q12Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(l22 l22Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        l22 l22Var2;
        if (l22Var != null && (currentItemTop = l22Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (l22Var == this.H1) {
                this.Y3 = currentItemTop;
                RecyclerView recyclerView2 = this.E3;
                if (recyclerView2 != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView2.getScrollState() == 0))) {
                    this.E3 = null;
                    this.D3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l22Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int A = a10.A(11.0f, i2, currentItemTop);
            l22 l22Var3 = this.H1;
            if (l22Var3 == l22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((l22Var3 instanceof q72) || (this.I1 instanceof q72)) {
                Object obj = this.z2;
                if ((obj instanceof nva) && ((nva) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != A || z) {
                iArr[c] = A;
                this.d.invalidate();
            }
            if (i != 0 && l22Var == (l22Var2 = this.H1)) {
                if (l22Var2 != null) {
                    recyclerView = l22Var2.getKeyboardList();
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
        pl7 pl7Var;
        if (this.p1 != null && (pl7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            pl7Var.e = z2;
            if (!z) {
                pl7Var.f.a(z2);
            }
            pl7Var.invalidateSelf();
            E(true);
        }
    }

    public final float s0(yy yyVar) {
        int N0 = N0();
        float M = N0 - ((N0 - pl.M(46.0f)) / 2.0f);
        return Math.max(M, (yyVar.u - this.X1.getTop()) + pl.T1(pl.W1(this.g4, pl.M(13.0f), m0()) + pl.M(9.0f), M - pl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        l22 l22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                stb stbVar = this.z0;
                if (stbVar == null) {
                    stbVar = this.a;
                }
                ?? l22Var2 = new l22(this, stbVar, context);
                l22Var2.P = 0.0f;
                l22Var2.Q = 0.0f;
                l22Var2.R = 0.0f;
                l22Var2.S = 0.0f;
                l22Var2.T = 0.0f;
                l22Var2.U = 0.0f;
                l22Var2.V = null;
                l22Var2.W = false;
                l22Var2.b0 = 0.0f;
                l22Var2.f0 = false;
                l22Var2.h0 = Integer.MIN_VALUE;
                l22Var2.i0 = false;
                x22 x22Var = l22Var2.d;
                l22Var2.j0 = !x22Var.o();
                l22Var2.J = stbVar;
                l22Var2.n = true;
                l22Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                l22Var2.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = wtb.j5;
                stb stbVar2 = l22Var2.c;
                uub.X(textView, i, stbVar2);
                textView.setText(qf6.M0(2131753943, null));
                textView.setTypeface(pl.o());
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setPadding(0, 0, pl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                su suVar = new su(l22Var2, context, stbVar2, (byte) 10);
                l22Var2.K = suVar;
                suVar.setAdapter(new wr(l22Var2, (byte) 3));
                w86 w86Var = new w86(1, false);
                l22Var2.L = w86Var;
                suVar.setLayoutManager(w86Var);
                suVar.setClipChildren(false);
                suVar.setClipToPadding(false);
                suVar.setOverScrollMode(2);
                suVar.setVerticalScrollBarEnabled(false);
                p72 p72Var = new p72(l22Var2, context);
                l22Var2.M = p72Var;
                p72Var.setClipToPadding(true);
                p72Var.setClipChildren(true);
                l22Var2.addView(suVar, sye.c(-1.0f, -1));
                l22Var2.setBlur3Capture(suVar);
                l22Var2.e0 = x22Var.p1;
                p72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l22Var2.e0;
                p72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                p72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                p72Var.c();
                UndoView undoView = new UndoView(context, null, false, x22Var.z0);
                l22Var2.N = undoView;
                undoView.setEnterOffsetMargin(pl.M(32.0f));
                l22Var2.addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                l22Var2.c0 = context.getResources().getDrawable(2131232569);
                this.w1 = l22Var2;
                l22Var2.bringToFront();
            }
            l22 l22Var3 = this.H1;
            q72 q72Var = this.w1;
            if (l22Var3 != q72Var) {
                l22Var = q72Var;
            }
            d1(l22Var);
            return;
        }
        d1(l22Var);
    }

    @Override
    public final void show() {
        super.show();
        this.M2 = false;
        E(true);
        H();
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
        t22 t22Var = this.o3;
        if (i > t22Var.c) {
            t22Var.c = i;
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        l22 l22Var = this.H1;
        if (l22Var != null && this.i2 != null && this.Y3 != Integer.MAX_VALUE && !this.f3.m) {
            l22 l22Var2 = this.I1;
            if (l22Var2 == null || (!(l22Var instanceof q72) && !(l22Var2 instanceof q72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (ep9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        ow3 j0;
        this.L3 = true;
        K();
        g22 g22Var = this.d;
        if (g22Var != null) {
            view = g22Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.G) {
            j(view);
        }
        l22 l22Var = this.H1;
        if ((l22Var == null || !l22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        q12 q12Var = this.X1;
        if (q12Var == null) {
            return;
        }
        q12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        bra braVar = this.h2;
        if (braVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = wtb.Yg;
        } else {
            i = wtb.j5;
        }
        stb stbVar = this.a;
        int v0 = wtb.v0(i, stbVar);
        braVar.setTitleColor(v0);
        braVar.c0(v0, false);
        if (z) {
            i2 = wtb.Zg;
        } else {
            i2 = wtb.I5;
        }
        braVar.b0(wtb.v0(i2, stbVar), false);
        braVar.updateColors();
    }

    public final boolean w0() {
        if (this.h1) {
            l22 l22Var = this.H1;
            if (l22Var == this.p1 || l22Var == this.w1) {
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
        l22 l22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && J(l22Var) && l22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public x22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
