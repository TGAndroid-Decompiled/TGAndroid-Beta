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
public class w22 extends wy implements as7, fy0, ta4 {
    public final un A0;
    public d52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final un B0;
    public j92 B1;
    public final q12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public p52 C1;
    public final r12 C2;
    public int C3;
    public p1 C4;
    public final oc D0;
    public boolean D1;
    public final v86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final p22 E2;
    public RecyclerView E3;
    public pd E4;
    public final oc F0;
    public final k22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public lc1 G4;
    public boolean H0;
    public k22 H1;
    public boolean H2;
    public int H3;
    public final s15 H4;
    public boolean I0;
    public k22 I1;
    public final un I2;
    public int I3;
    public final w25 I4;
    public int J0;
    public final gm0 J1;
    public float J2;
    public RecyclerView J3;
    public final y25 J4;
    public c K0;
    public final gm0 K1;
    public int K2;
    public final y K3;
    public final im0 K4;
    public int L0;
    public final s12 L1;
    public t87 L2;
    public boolean L3;
    public final js0 L4;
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
    public rr5 R0;
    public final y12 R1;
    public boolean R2;
    public nva R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final e48 T0;
    public final RectF T1;
    public boolean T2;
    public po1 T3;
    public k92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public tr5 V0;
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
    public vg0 a2;
    public float a3;
    public final et1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final ly b4;
    public final k25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final k25 d1;
    public boolean d2;
    public q22 d3;
    public final Paint d4;
    public final o12 e1;
    public final float e2;
    public c82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final xy f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final bra h2;
    public final boolean h3;
    public final cn0 h4;
    public float i1;
    public final q52 i2;
    public boolean i3;
    public boolean i4;
    public final c22 j1;
    public boolean j2;
    public final ArrayList j3;
    public k22 j4;
    public final e k1;
    public kra k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final ira l2;
    public boolean l3;
    public Runnable l4;
    public qy1 m1;
    public final ira m2;
    public int m3;
    public byte m4;
    public ky0 n1;
    public final ira n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final ira o2;
    public final s22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public j42 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public g32 r1;
    public final pl7 r2;
    public boolean r3;
    public float r4;
    public final cn0 s0;
    public o82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final cn0 t0;
    public o82 t1;
    public fk5 t2;
    public final sr0 t3;
    public boolean t4;
    public final cn0 u0;
    public c62 u1;
    public final r7 u2;
    public k22 u3;
    public boolean u4;
    public final cn0 v0;
    public c52 v1;
    public final cy0 v2;
    public boolean v3;
    public a62 v4;
    public final cn0 w0;
    public p72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final cn0 x0;
    public u32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final hg9 y0;
    public t82 y1;
    public final f22 y2;
    public boolean y3;
    public File y4;
    public zv1 z0;
    public d52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public w22(Context context, e eVar, boolean z, boolean z2, boolean z3, final stb stbVar) {
        super(context, stbVar);
        w25 w25Var;
        im0 im0Var;
        im0 im0Var2;
        b35 b35Var;
        b35 b35Var2;
        s15 s15Var;
        boolean z4;
        int i;
        int i2;
        uq uqVar;
        int M;
        j63 j63Var = j63.h;
        this.s0 = new cn0(0, this, j63Var, 380L, false);
        this.t0 = new cn0(1, this, j63Var, 380L, false);
        this.u0 = new cn0(2, this, j63Var, 380L, false);
        this.v0 = new cn0(3, this, j63Var, 380L, false);
        this.w0 = new cn0(4, this, j63Var, 380L, true);
        this.x0 = new cn0(5, this, j63Var, 320L, false);
        hg9 hg9Var = new hg9(new y02(this, (byte) 1), j63Var, 380L);
        this.y0 = hg9Var;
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
        this.c3 = ol.M(85.0f);
        this.f3 = new xy();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new sr0(this, (byte) 4);
        this.z3 = 1.0f;
        sfd sfdVar = new sfd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new ql1(this, (byte) 2);
        this.Q3 = new c22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new et1(this, (byte) 1);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new cn0(6, this, j63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        y25 y25Var = new y25();
        this.J4 = y25Var;
        y25Var.a(xtb.v0(xtb.d6, this.a));
        this.e.G.add(new c25(y25Var, new y02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && mka.f()) {
            s15 s15Var2 = new s15();
            this.H4 = s15Var2;
            b35 b35Var3 = new b35(y25Var);
            b35Var3.f = y25Var;
            b35Var3.h = s15Var2.d(2);
            b35 b35Var4 = new b35(null);
            b35Var4.f = y25Var;
            b35Var4.h = s15Var2.d(3);
            w25Var = s15Var2.d(1);
            this.I4 = w25Var;
            im0Var = new im0(b35Var3, b35Var4, y25Var);
            this.K4 = im0Var;
            im0Var.k = true;
            if (gc6.e(262144)) {
                M = ol.M(8.0f);
            } else {
                M = ol.M(48.0f);
            }
            im0Var.d = M;
            im0Var.e = M;
            im0Var2 = new im0(b35Var4, b35Var4, y25Var);
            s15Var = s15Var2;
            im0Var2.k = true;
            int M2 = ol.M(48.0f);
            im0Var2.d = M2;
            im0Var2.e = M2;
            b35Var = b35Var4;
            b35Var2 = b35Var3;
        } else {
            this.H4 = null;
            w25Var = a35.a;
            this.I4 = w25Var;
            im0Var = new im0(y25Var, y25Var, y25Var);
            this.K4 = im0Var;
            im0Var2 = new im0(y25Var, y25Var, y25Var);
            b35Var = null;
            b35Var2 = null;
            s15Var = null;
        }
        w25 w25Var2 = w25Var;
        this.L4 = new js0(this, (byte) 3);
        this.b4 = new ly(this.s, this.r);
        this.f4 = xtb.v0(xtb.h5, this.a);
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
        es7.f(i3).b(this, es7.T0);
        es7.f(i3).b(this, es7.Z4);
        es7.f(i3).b(this, es7.i5);
        es7.f(i3).b(this, es7.F1);
        arrayList.add(rect);
        f22 f22Var = new f22(this, context);
        this.y2 = f22Var;
        f22Var.setDelegate(new g22(this));
        this.d = f22Var;
        f22Var.addOnAttachStateChangeListener(new ed(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        f22 f22Var2 = this.d;
        int i4 = this.w;
        f22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, stbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(ol.M(46.0f));
        aVar.setBackButtonDrawable(new de0(false));
        int i5 = xtb.j5;
        vub.l(aVar, 1, i5, stbVar);
        b35 b35Var5 = b35Var;
        int i6 = xtb.I5;
        vub.l(aVar, 3, i6, stbVar);
        vub.l(aVar, 5, i5, stbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h22(this, (byte) 0));
        bra braVar = new bra(context, stbVar);
        this.h2 = braVar;
        im0 im0Var3 = im0Var;
        braVar.setBackButtonDrawable(new de0(false));
        braVar.setTitleGlass(true);
        braVar.setAlpha(0.0f);
        braVar.setVisibility(4);
        braVar.setMenuOverlayProvider(new vg0(this, (byte) 1));
        this.i2 = new q52(aVar, braVar, ls9Var);
        braVar.setActionBarMenuOnItemClick(new h22(this, (byte) 1));
        ira a = braVar.E().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(pf6.M0(2131754834, null));
        a.Y(false, false);
        hra menu = braVar.getMenu();
        pl7 pl7Var = new pl7();
        this.r2 = pl7Var;
        menu.getClass();
        ira b = menu.b(-101, 0, null, pl7Var, ol.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(pf6.M0(2131754834, null));
        b.Y(false, false);
        ira a2 = braVar.getMenu().a(-102, 2131232506);
        this.n2 = a2;
        a2.setContentDescription(pf6.M0(2131745551, null));
        a2.Y(false, false);
        ira a3 = braVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(pf6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        im0 im0Var4 = im0Var2;
        r7 r7Var = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(pf6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new y02(this, (byte) 11));
        r7Var.setAdditionalYOffset(ol.M(72.0f));
        r7Var.setTranslationX(ol.M(1.0f));
        eg0 f0 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
        rub M3 = vub.M(i6);
        r7Var.setBackground(f0);
        vub.j(r7Var, f0, null, M3, stbVar);
        r7 r7Var2 = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new pl7());
        r7Var2.setContentDescription(pf6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(ol.M(72.0f));
        r7Var2.setTranslationX(-ol.M(3.0f));
        eg0 f02 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
        rub M4 = vub.M(i6);
        r7Var2.setBackground(f02);
        vub.j(r7Var2, f02, null, M4, stbVar);
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i7;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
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
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i8);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            if (!h0) {
                                i7 = 2131748575;
                            } else {
                                i7 = 2131748576;
                            }
                            fk5Var2.u(ol.T2(pf6.M0(i7, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            r7 r7Var3 = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(2131232506);
            r7Var3.setContentDescription(pf6.M0(2131745551, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-ol.M(42.0f));
            eg0 f03 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
            rub M5 = vub.M(i6);
            r7Var3.setBackground(f03);
            vub.j(r7Var3, f03, null, M5, stbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        r7 r7Var4 = new r7(context, null, 0, xtb.v0(i, this.a), false, stbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(2131231250);
        r7Var4.setContentDescription(pf6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        eg0 f04 = xtb.f0(xtb.v0(i6, this.a), 3, -1);
        rub M6 = vub.M(i6);
        r7Var4.setBackground(f04);
        vub.j(r7Var4, f04, null, M6, stbVar);
        r7Var4.e(1, 2131232052, pf6.M0(2131744520, null)).setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i7;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
                        int i8 = point.x;
                        int i9 = point.y;
                        if (i8 > 1080 || i9 > 1080) {
                            float min = Math.min(i8, i9) / 1080.0f;
                            i8 = (int) (i8 * min);
                            i9 = (int) (i9 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ls6Var);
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var.getText());
                            b1Var.a2 = new qic() {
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var.getText());
                            b1Var2.a2 = new qic() {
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
        r7Var4.setMenuYOffset(ol.M(-12.0f));
        r7Var4.setAdditionalXOffset(ol.M(12.0f));
        cy0 cy0Var = new cy0((byte) 2, context, this);
        this.v2 = cy0Var;
        cy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, stbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        k22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, tye.c(-1.0f, -1));
        o12 o12Var = new o12(this, context, (byte) 0);
        this.e1 = o12Var;
        this.d.addView(o12Var, tye.g());
        p12 p12Var = new p12(context);
        this.X1 = p12Var;
        this.d.addView(p12Var, tye.e(-1, -2, 55));
        this.d.addView(aVar, tye.c(-2.0f, -1));
        this.d.addView(braVar, tye.c(-2.0f, -1));
        q12 q12Var = new q12(this, context, (byte) 0);
        this.B2 = q12Var;
        r12 r12Var = new r12(this, context);
        this.C2 = r12Var;
        r12Var.setClipChildren(true);
        r12Var.setClipToPadding(false);
        p22 p22Var = new p22(this, context);
        this.E2 = p22Var;
        r12Var.setAdapter(p22Var);
        v86 v86Var = new v86(0, false);
        this.D2 = v86Var;
        r12Var.setLayoutManager(v86Var);
        r12Var.setVerticalScrollBarEnabled(false);
        r12Var.setHorizontalScrollBarEnabled(false);
        r12Var.setItemAnimator(null);
        r12Var.setLayoutAnimation(null);
        vub.l(r12Var, 21, xtb.A5, stbVar);
        r12Var.z2 = true;
        r12Var.setOverScrollMode(2);
        e25 e25Var = this.e;
        im0Var3.j = e25Var;
        im0Var4.j = e25Var;
        b35 b35Var6 = b35Var2;
        k25 a4 = ch0.a(e25Var, w25Var2, y25Var, o12Var);
        this.c1 = a4;
        k25 c = ch0.c(this.e, w25Var2, y25Var, o12Var, ol.M(72.0f), ol.M(96.0f), ol.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        gm0 c2 = im0Var3.c(q12Var, i0e.g(stbVar), false);
        c2.s(ol.M(28.0f));
        c2.r(ol.M(7.0f));
        q12Var.setBackground(c2);
        r12Var.setPadding(ol.M(11.0f), ol.M(11.0f), ol.M(11.0f), ol.M(11.0f));
        r12Var.setClipToOutline(true);
        fj fjVar = aoc.a;
        r12Var.setOutlineProvider(new ync(ol.M(11.0f), ol.M(28.0f)));
        r12Var.setImportantForAccessibility(1);
        q12Var.addView(r12Var, tye.g());
        this.d.addView(q12Var, tye.e(-1, 70, 81));
        r12Var.setOnItemClickListener(new l0(this, stbVar, (byte) 8));
        r12Var.setOnItemLongClickListener(new y02(this, (byte) 2));
        un unVar = new un(context, true, false, true);
        this.I2 = unVar;
        unVar.setVisibility(8);
        unVar.setAlpha(0.0f);
        unVar.setGravity(17);
        unVar.setTypeface(ol.o());
        int M7 = ol.M(16.0f);
        unVar.setPadding(M7, 0, M7, 0);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i7;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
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
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i8);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            if (!h0) {
                                i7 = 2131748575;
                            } else {
                                i7 = 2131748576;
                            }
                            fk5Var2.u(ol.T2(pf6.M0(i7, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(unVar, tye.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(ol.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, tye.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = xtb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView, i7, stbVar, mode);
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
                int i72;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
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
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i8);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            if (!h0) {
                                i72 = 2131748575;
                            } else {
                                i72 = 2131748576;
                            }
                            fk5Var2.u(ol.T2(pf6.M0(i72, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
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
        q12Var2.addView(s12Var, tye.e(-1, -1, 119));
        gm0 c3 = im0Var4.c(f22Var, i0e.n(stbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        c3.v(ol.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        gm0 c4 = im0Var3.c(s12Var, i0e.n(stbVar), false);
        this.K1 = c4;
        c4.s(ol.M(22.0f));
        c4.r(ol.M(7.0f));
        s12Var.setPadding(ol.M(7.0f), ol.M(5.0f), ol.M(7.0f), ol.M(5.0f));
        q12Var2.setWillNotDraw(false);
        q12Var2.setVisibility(4);
        q12Var2.setAlpha(0.0f);
        this.d.addView(q12Var2, tye.e(-1, -2, 83));
        q12Var2.setOnTouchListener(new d12((byte) 0));
        un unVar2 = new un(context, false, false, false);
        this.A0 = unVar2;
        unVar2.setAllowCancel(true);
        unVar2.setScaleProperty(0.6f);
        unVar2.setVisibility(8);
        unVar2.setTextSize(ol.M(15.0f));
        int i8 = xtb.y6;
        vub.U(unVar2, i8, stbVar);
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        s12Var.addView(unVar2, tye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        oc ocVar = new oc(context);
        this.D0 = ocVar;
        imageView2.setImageDrawable(ocVar);
        imageView2.setScaleType(scaleType);
        int i9 = xtb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView2, i9, stbVar, mode2);
        int i10 = xtb.i6;
        eg0 f05 = xtb.f0(xtb.v0(i10, this.a), 1, ol.M(16.0f));
        rub M8 = vub.M(i10);
        imageView2.setBackground(f05);
        vub.j(imageView2, f05, null, M8, stbVar);
        s12Var.addView(imageView2, tye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(pf6.M0(2131755003, null));
        e5f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ls6Var);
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var.getText());
                            b1Var.a2 = new qic() {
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var.getText());
                            b1Var2.a2 = new qic() {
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
        this.L0 = zg7.s1(ygc.t0).H0();
        t12 t12Var = new t12(this, context, f22Var, stbVar);
        this.N1 = t12Var;
        t12Var.K = true;
        t12Var.setKeyboardHost(sfdVar);
        t12Var.setHint(pf6.M0(2131754447, "AddCaption"));
        t12Var.v();
        t12Var.getEditText().setLayoutParams(tye.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        t12Var.getEditText().addTextChangedListener(new u12(this, (byte) 0));
        s12Var.addView(t12Var, tye.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        s12Var.setClipChildren(false);
        q12Var2.setClipChildren(false);
        t12Var.setClipChildren(false);
        p12Var.setPadding(ol.M(10.0f), ol.M(2.0f), ol.M(10.0f), ol.M(10.0f));
        p12Var.setWillNotDraw(false);
        w12 w12Var = new w12(this, context, f22Var, stbVar);
        this.Y1 = w12Var;
        w12Var.K = true;
        w12Var.setKeyboardHost(sfdVar);
        w12Var.getEditText().addTextChangedListener(new x12(this, eVar));
        w12Var.getEditText().setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
        w12Var.getEditText().setLayoutParams(tye.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w12Var.getEditText().setTextSize(1, 17.0f);
        w12Var.getEmojiButton().setLayoutParams(tye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w12Var.setHint(pf6.M0(2131754447, "AddCaption"));
        p12Var.addView(w12Var, tye.e(-1, -2, 119));
        p12Var.setAlpha(0.0f);
        p12Var.setVisibility(8);
        t12Var.addView(imageView, tye.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        gm0 c5 = im0Var3.c(p12Var, i0e.n(stbVar), false);
        c5.s(ol.M(22.0f));
        c5.r(ol.M(7.0f));
        p12Var.setBackground(c5);
        p12Var.setPadding(ol.M(11.0f), ol.M(9.0f), ol.M(11.0f), ol.M(9.0f));
        un unVar3 = new un(context, false, false, false);
        this.B0 = unVar3;
        unVar3.setScaleProperty(0.6f);
        unVar3.setVisibility(8);
        unVar3.setTextSize(ol.M(15.0f));
        vub.U(unVar3, i8, stbVar);
        unVar3.setTypeface(ol.o());
        unVar3.setGravity(17);
        unVar3.setAllowCancel(true);
        p12Var.addView(unVar3, tye.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231846);
        vub.s(imageView3, xtb.Oe, stbVar, mode);
        w12Var.addView(imageView3, tye.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i72;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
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
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i82 = 0; i82 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i82++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i82);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            if (!h0) {
                                i72 = 2131748575;
                            } else {
                                i72 = 2131748576;
                            }
                            fk5Var2.u(ol.T2(pf6.M0(i72, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        oc ocVar2 = new oc(context);
        this.F0 = ocVar2;
        imageView4.setImageDrawable(ocVar2);
        imageView4.setScaleType(scaleType);
        vub.s(imageView4, i9, stbVar, mode2);
        eg0 f06 = xtb.f0(xtb.v0(i10, this.a), 1, ol.M(16.0f));
        rub M9 = vub.M(i10);
        imageView4.setBackground(f06);
        vub.j(imageView4, f06, null, M9, stbVar);
        p12Var.addView(imageView4, tye.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(pf6.M0(2131755003, null));
        e5f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bw1 bw1Var;
                byte b2 = r3;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z7 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z7;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        n12 n12Var = new n12(w22Var, ls6Var);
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var2.getText());
                            b1Var.a2 = new qic() {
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
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var2.getText());
                            b1Var2.a2 = new qic() {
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
        this.d.addView(q12Var3, tye.e(110, 50, 85));
        y12 y12Var = new y12(this, stbVar, context);
        this.R1 = y12Var;
        y12Var.setImportantForAccessibility(2);
        q12Var3.addView(y12Var, tye.e(-1, -1, 119));
        y12Var.setTranslationX(this.w);
        int M10 = ol.M(52.0f);
        int M11 = ol.M(38.0f);
        y12Var.L = M10;
        y12Var.M = M11;
        y12Var.P = ol.M(7.0f);
        y12Var.Q = ol.M(6.0f);
        y12Var.t0 = true;
        y12Var.setOnClickListener(new View.OnClickListener(this) {
            public final w22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r32 r32Var;
                int i72;
                byte b2 = r2;
                w22 w22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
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
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i82 = 0; i82 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i82++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i82);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            if (!h0) {
                                i72 = 2131748575;
                            } else {
                                i72 = 2131748576;
                            }
                            fk5Var2.u(ol.T2(pf6.M0(i72, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        y12Var.setOnLongClickListener(new bn1(this, context, stbVar, eVar, (byte) 1));
        textPaint.setTextSize(ol.M(12.0f));
        textPaint.setTypeface(ol.o());
        o12 o12Var2 = new o12(this, context, (byte) 1);
        o12Var2.setAlpha(0.0f);
        o12Var2.setScaleX(0.2f);
        o12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        e48 e48Var = new e48(context);
        this.T0 = e48Var;
        this.d.addView(e48Var, tye.c(-1.0f, -1));
        lm0 lm0Var = new lm0(stbVar);
        lm0Var.e = new y02(this, (byte) 4);
        lm0Var.c = new y02(this, (byte) 5);
        lm0Var.d = new y02(this, (byte) 6);
        lm0Var.b = new y02(this, (byte) 7);
        float O = ol.O(3.3333333f);
        float O2 = ol.O(0.6666667f);
        lm0Var.n = O;
        lm0Var.r = O2;
        float O3 = ol.O(1.0f);
        float O4 = ol.O(0.6666667f);
        lm0Var.f = O3;
        lm0Var.h = O4;
        aVar.T(im0Var3, lm0Var, false);
        braVar.a0 = im0Var3;
        braVar.b0 = lm0Var;
        braVar.A();
        braVar.setMenuGlassColorProvider(i0e.l(stbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(im0Var3, lm0Var);
        if (b35Var6 != null && b35Var5 != null) {
            z25 z25Var = new z25(b35Var6, b35Var5);
            im0 im0Var5 = new im0(z25Var, b35Var5, y25Var);
            im0Var5.k = true;
            int M12 = ol.M(48.0f);
            im0Var5.d = M12;
            im0Var5.e = M12;
            im0Var5.j = this.e;
            braVar.B0 = im0Var5;
            braVar.C0 = z25Var;
        }
        hg9Var.h(1L, false);
        this.e.i(this.d);
        e25 e25Var2 = this.e;
        e25Var2.a = new y02(this, (byte) 8);
        if (s15Var != null) {
            e25Var2.p = new y02(this, (byte) 9);
            uq uqVar2 = e25Var2.q;
            if (uqVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                e25Var2.q = obj;
                uqVar = obj;
            } else {
                i2 = -1;
                uqVar = uqVar2;
            }
            uqVar.b = i2;
        }
    }

    public static boolean J(k22 k22Var) {
        if (k22Var != null && k22Var.getImeMode() == 0 && k22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(k22 k22Var) {
        if (k22Var != null) {
            int i = vub.b;
            Object tag = k22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                vub.c0(k22Var, true);
                k22Var.i();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static float j1(k22 k22Var) {
        if (k22Var != null && !k22Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static void z(xy xyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = xyVar.A.isEmpty();
            RectF rectF = xyVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            xyVar.B = Math.max(xyVar.B, f2);
        }
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !mhc.D(user) && !mhc.v(user) && !mhc.z(user) && !mhc.C(user.id) && !mhc.B(user) && !mhc.u(user) && user.id != 489000 && !zg7.J2(user)) {
            return true;
        }
        return false;
    }

    public final void A(k22 k22Var) {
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
        ofFloat.addListener(new qy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        q22 q22Var = this.d3;
        if (q22Var != null && !this.A2) {
            boolean x = q22Var.x();
            this.A2 = true;
            de7 de7Var = new de7(this, editTextBoldCursor, z, (byte) 11);
            if (x) {
                j = 200;
            } else {
                j = 0;
            }
            ol.e3(de7Var, j);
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
            xtb.A1(p0, drawable);
            this.f4 = p0;
            N(p0);
            E(true);
            this.d.invalidate();
        }
    }

    public final void C(xy xyVar) {
        int i;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setTranslationY(xyVar.D - xyVar.f);
            View backButton = braVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = xyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (xyVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (xyVar.l < 0.5f) {
                z = true;
            }
            braVar.setForceSkipTouches(z);
            if (braVar.getDoneButton() != null) {
                braVar.b0(1.0f - xyVar.l, m0() - ol.M(7.0f), ol.M(7.0f));
            }
        }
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
        es7.f(i2).n(this, es7.T0);
        es7.f(i2).n(this, es7.Z4);
        es7.f(i2).n(this, es7.i5);
        es7.f(i2).n(this, es7.F1);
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
        bra braVar = this.h2;
        if (braVar != null) {
            ara araVar = braVar.c;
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
                    if (z && braVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!braVar.O()) {
                            braVar.setTitle(charSequence);
                            braVar.f0(b, araVar.f);
                        } else {
                            araVar.h = b;
                            araVar.e(charSequence, z6, 150L, j63.h);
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
                    braVar.f0(b, runnable2);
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
                        braVar.B(40, pf6.M0(2131751710, null), dra.b, cra.b);
                        braVar.b0(1.0f - this.f3.l, m0() - ol.M(7.0f), ol.M(7.0f));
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
            r = mhc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = pf6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = pf6.M0(2131752974, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = pf6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        pdVar.U = ol.T2(a0);
        alertDialog$Builder.j(pf6.M0(2131747545, "OK"), new pe(this, tL_attachMenuBot, user, (byte) 20));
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
        boolean z = false;
        ol.p3(this, 0, false, null);
        if (ol.B(p0()) > 0.721d) {
            z = true;
        }
        ol.j3(this, z);
    }

    public final void H0() {
        ky0 ky0Var;
        t87 t87Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (t87Var != null && t87Var.p5() && !ne2.z(i, 24, t87.B0(this.L2.k)) && (eVar instanceof bw1)) {
            bw1 bw1Var = (bw1) eVar;
            eb7 eb7Var = bw1Var.y5;
            if (eb7Var == null) {
                eb7Var = eb7.b(this.L2.k.suggested_post);
            }
            if (!c3b.R(i, eb7Var.a)) {
                bw1Var.wc(eb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            ol.A3(this.A0);
            ol.A3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!zg7.s1(i).L3() && zg7.s1(i).l4.q1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof bw1)) {
            bw1 bw1Var2 = (bw1) eVar;
            if (bw1Var2.W7()) {
                sfd I = qj.I(getContext(), bw1Var2.a(), new y02(this, (byte) 13), this.a);
                if (I != null) {
                    ky0Var = (ky0) I.a;
                } else {
                    ky0Var = null;
                }
                this.n1 = ky0Var;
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

    public final void I() {
        k22 k22Var;
        k25 k25Var;
        s62 s62Var;
        int i;
        xy xyVar = this.f3;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setRowHeight(xyVar.C);
        }
        o12 o12Var = this.e1;
        if (o12Var != null && (k25Var = this.c1) != null) {
            int left = o12Var.getLeft();
            int top = o12Var.getTop();
            Rect rect = this.f1;
            rect.set(xyVar.h, (int) Math.max(xyVar.u, 0.0f), xyVar.i, (int) Math.ceil(xyVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            k25Var.setBounds(rect);
            k25Var.setAlpha((int) (xyVar.F * 255.0f));
            rect.set(xyVar.h, (int) Math.floor(xyVar.G), xyVar.i, xyVar.e);
            rect.offset(i2, i3);
            k25 k25Var2 = this.d1;
            k25Var2.setBounds(rect);
            k25Var2.setAlpha((int) (xyVar.H * 255.0f));
            o12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (s62Var = chatAttachAlertPhotoLayout.Q) != null && s62Var.getFastScroll() != null && s62Var.getFastScroll().i0 != (i = ((int) (xyVar.E - xyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                s62Var.getFastScroll().i0 = i;
                if (s62Var.e1 != null && s62Var.getMeasuredHeight() != 0) {
                    s62Var.q1();
                    s62Var.p1(s62Var.getTop());
                    s62Var.e1.invalidate();
                }
            }
        }
        C(xyVar);
        p12 p12Var = this.X1;
        if (p12Var != null && p12Var.getVisibility() == 0) {
            u1();
        }
        if (xyVar.m && this.I1 != null) {
            k22 k22Var2 = this.H1;
            float f = xyVar.u - xyVar.q;
            if (k22Var2.getTranslationY() != f) {
                k22Var2.setTranslationY(f);
                k22Var2.t();
            }
            k22 k22Var3 = this.I1;
            float f2 = xyVar.u - xyVar.k[1];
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
                k22Var.R(xyVar);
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
        } else if (i == 6 && ol.I1(eVar)) {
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

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        stb stbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(3, this, stbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            g32 g32Var = new g32(this, stbVar, getContext());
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
        stb stbVar = this.a;
        if (!z2) {
            k92 k92Var = new k92(5, this, stbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        if (this.q1 == null) {
            j42 j42Var = new j42(this, stbVar, getContext());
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
        stb stbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(4, this, stbVar, getContext());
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
            c52 c52Var = new c52(i, this, stbVar, getContext());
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
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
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
                this.m3 = xtb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        y25 y25Var = this.J4;
        if (y25Var.b != i) {
            y25Var.a(i);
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
            i = ol.M(configuration.screenWidthDp);
            i2 = ol.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= ol.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return ol.M(f);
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
            i = xtb.Yg;
        } else {
            i = xtb.j5;
        }
        cy0 cy0Var = this.v2;
        stb stbVar = this.a;
        vub.X(cy0Var, i, stbVar);
        if (z2) {
            i2 = xtb.Yg;
        } else {
            i2 = xtb.j5;
        }
        int v0 = xtb.v0(i2, stbVar);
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
            i3 = xtb.Zg;
        } else {
            i3 = xtb.I5;
        }
        xtb.A1(xtb.v0(i3, stbVar), background);
        int i10 = xtb.E8;
        r7Var.O(xtb.v0(i10, stbVar), false);
        r7Var.O(xtb.v0(i10, stbVar), true);
        r7Var.I(xtb.v0(xtb.G8, stbVar));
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
                i7 = xtb.Zg;
            } else {
                i7 = xtb.I5;
            }
            xtb.A1(xtb.v0(i7, stbVar), background2);
        }
        t12 t12Var = this.N1;
        stb stbVar2 = t12Var.M;
        gw3 gw3Var = t12Var.a;
        int i11 = t12Var.L;
        if (i11 == 0) {
            gw3Var.setHintTextColor(xtb.v0(xtb.H6, stbVar2));
            int i12 = xtb.G6;
            gw3Var.setCursorColor(xtb.v0(i12, stbVar2));
            gw3Var.setTextColor(xtb.v0(i12, stbVar2));
        } else if (i11 != 2 && i11 != 3) {
            gw3Var.setHintTextColor(xtb.v0(xtb.t5, stbVar2));
            gw3Var.setTextColor(xtb.v0(xtb.j5, stbVar2));
        } else {
            gw3Var.setHintTextColor(-1929379841);
            gw3Var.setTextColor(-1);
            gw3Var.setCursorColor(-1);
            gw3Var.setHandlesColor(-1);
            gw3Var.setHighlightColor(822083583);
            gw3Var.E = -1;
        }
        t12Var.c.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.Oe, stbVar2), PorterDuff.Mode.MULTIPLY));
        hw3 hw3Var = t12Var.d;
        if (hw3Var != null) {
            hw3Var.updateColors();
        }
        vub.l(r12Var, 21, xtb.A5, stbVar);
        if (z2) {
            i4 = xtb.Yg;
        } else {
            i4 = xtb.j5;
        }
        a aVar = this.g2;
        vub.l(aVar, 1, i4, stbVar);
        if (z2) {
            i5 = xtb.Zg;
        } else {
            i5 = xtb.I5;
        }
        vub.l(aVar, 3, i5, stbVar);
        if (z2) {
            i6 = xtb.Yg;
        } else {
            i6 = xtb.j5;
        }
        vub.l(aVar, 5, i6, stbVar);
        v1();
        int p0 = p0();
        xtb.A1(p0, this.r);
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
                H();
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
            } else if (obj instanceof nva) {
                ((nva) obj).d();
            }
        }
        K();
        k22 k22Var = this.j4;
        this.j4 = null;
        if (k22Var != null) {
            k22Var.z(false);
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
                WeakHashMap weakHashMap = knc.a;
                anc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = vre.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        rs4.d(this.O1, utb.C(f2, f3, a, f));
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
            k22Var.H();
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
            float abs = Math.abs(ol.S1(-1.0f, 1.0f, f));
            y12Var.setAlpha(abs * abs * abs * abs);
            q12Var.setTranslationY(ol.S1(0.0f, ((p12Var.getTranslationY() + p12Var.getTop()) - q12Var.getTop()) + ol.M(8.0f), j63.j.getInterpolation(f)));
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
            if (bw1Var.i() != null || ((ne2.T(chat) && chat.megagroup) || !ne2.T(chat))) {
                SharedPreferences.Editor edit = zg7.s1(this.N2).X3.edit();
                edit.putBoolean("silent_" + bw1Var.a(), !z).commit();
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
        k22 k22Var = this.H1;
        if (k22Var != null) {
            i3 = k22Var.getSelectedItemsCount();
        }
        return qj.Y(this.N2, k0, f0() + i3, new qic() {
            @Override
            public final void a(Object obj) {
                w22 w22Var = w22.this;
                w22Var.M2 = true;
                w22Var.d3.t0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
            xy xyVar = this.f3;
            xyVar.K = 0;
            RectF rectF = xyVar.A;
            RectF rectF2 = xyVar.y;
            int[] iArr = xyVar.b;
            float[] fArr = xyVar.k;
            xyVar.C = N0();
            ty tyVar = this.b;
            xyVar.a(tyVar.getWidth());
            xyVar.c = tyVar.getHeight();
            xyVar.d = this.d.getWidth();
            xyVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            xyVar.f = i;
            xyVar.g = this.T.e;
            int i3 = this.w;
            xyVar.h = i3;
            xyVar.i = this.d.getWidth() - i3;
            xyVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (xyVar.f + iArr[i4]) - xyVar.j;
            }
            k22 k22Var = this.I1;
            if (k22Var != null && ((this.H1 instanceof p72) || (k22Var instanceof p72))) {
                z = true;
            } else {
                z = false;
            }
            xyVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            xyVar.s = f;
            q52 q52Var = this.i2;
            if (q52Var != null) {
                f2 = q52Var.d;
            } else {
                f2 = 0.0f;
            }
            xyVar.l = f2;
            xyVar.a(this.g4);
            if (xyVar.m) {
                float f13 = xyVar.p;
                f3 = (ol.M(78.0f) * xyVar.o) + jg4.A(fArr[1], f13, xyVar.n, f13);
            } else if (xyVar.r) {
                float f14 = fArr[0];
                f3 = jg4.A(fArr[1], f14, xyVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = xyVar.l;
            xyVar.u = jg4.A(0.0f, max, f15, max) - xyVar.t;
            xyVar.v = 1.0f - f15;
            int i5 = this.f4;
            xyVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            xyVar.x = z2;
            int M2 = ol.M(7.0f);
            rectF2.setEmpty();
            xyVar.z = 0.0f;
            p12 p12Var2 = this.X1;
            if (p12Var2 != null && p12Var2.getVisibility() == 0 && p12Var2.getAlpha() > 0.0f) {
                float s0 = s0(xyVar) + p12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(p12Var2.getX() + f16, s0 + f16, (p12Var2.getX() + p12Var2.getWidth()) - f16, (s0 + p12Var2.getHeight()) - f16);
                xyVar.z = p12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            xyVar.B = 0.0f;
            q12 q12Var = this.B2;
            if (q12Var != null) {
                p12Var = p12Var2;
                z(xyVar, q12Var, q12Var.getY(), M2, M2, q12Var.getAlpha());
            } else {
                p12Var = p12Var2;
            }
            q12 q12Var2 = this.M1;
            if (q12Var2 != null && (s12Var = this.L1) != null && s12Var.getAlpha() > 0.0f) {
                z(xyVar, q12Var2, q12Var2.getY(), M2 + s12Var.getTop() + ((int) this.Z2), 0, q12Var2.getAlpha() * s12Var.getAlpha());
            }
            q12 q12Var3 = this.Q1;
            if (q12Var3 != null) {
                if (p12Var != null && p12Var.getVisibility() == 0 && p12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    z(xyVar, q12Var3, q12Var3.getTop(), 0, 0, (f4 - f11) * q12Var3.getAlpha());
                }
            }
            un unVar = this.I2;
            if (unVar != null) {
                int i6 = i2;
                z(xyVar, unVar, unVar.getY(), i6 == 1 ? 1 : 0, i2, unVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            xyVar.a((int) this.a0);
            xyVar.D = Math.max(xyVar.f, xyVar.u - ol.M(f4));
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
                if (xyVar.m) {
                    f9 = xyVar.n;
                } else if (xyVar.r) {
                    f9 = xyVar.s;
                } else {
                    f9 = f4;
                }
                if (k22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = jg4.A(f10, f5, f9, f5);
            }
            float M3 = ol.M(6.0f) + N0() + xyVar.f;
            if (!rectF2.isEmpty()) {
                M3 = jg4.A(rectF2.bottom + ol.M(5.33f), M3, xyVar.z, M3);
            }
            xyVar.E = M3;
            if (!k22Var2.l() && q52Var != null && q52Var.h && q52Var.g) {
                f6 = q52Var.d;
            } else {
                f6 = 0.0f;
            }
            xyVar.F = f6;
            if (rectF.isEmpty()) {
                M = xyVar.e;
            } else {
                M = rectF.top - ol.M(9.0f);
            }
            xyVar.G = M;
            xyVar.H = xyVar.B * f5;
            k22 k22Var4 = this.H1;
            k22 k22Var5 = this.I1;
            xyVar.a(iArr[r5]);
            xyVar.a(iArr[r17]);
            xyVar.a(xyVar.c);
            xyVar.a(xyVar.d);
            xyVar.a(xyVar.e);
            xyVar.a(xyVar.f);
            xyVar.a(xyVar.g);
            xyVar.a(xyVar.h);
            xyVar.a(xyVar.i);
            xyVar.a(xyVar.j);
            xyVar.a(fArr[r5]);
            xyVar.a(fArr[r17]);
            xyVar.a(xyVar.l);
            if (xyVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            xyVar.a(f7);
            xyVar.a(xyVar.n);
            xyVar.a(xyVar.o);
            xyVar.a(xyVar.p);
            xyVar.a(xyVar.q);
            if (xyVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            xyVar.a(f8);
            xyVar.a(xyVar.s);
            xyVar.a(xyVar.t);
            xyVar.a(xyVar.u);
            xyVar.a(xyVar.v);
            xyVar.a(xyVar.w >>> 16);
            xyVar.a(xyVar.w & 65535);
            if (xyVar.x) {
                f12 = f4;
            }
            xyVar.a(f12);
            xyVar.a(rectF2.left);
            xyVar.a(rectF2.top);
            xyVar.a(rectF2.right);
            xyVar.a(rectF2.bottom);
            xyVar.a(xyVar.z);
            xyVar.a(rectF.left);
            xyVar.a(rectF.top);
            xyVar.a(rectF.right);
            xyVar.a(rectF.bottom);
            xyVar.a(xyVar.B);
            xyVar.a(xyVar.C);
            xyVar.a(xyVar.D);
            xyVar.a(xyVar.E);
            xyVar.a(xyVar.F);
            xyVar.a(xyVar.G);
            xyVar.a(xyVar.H);
            if (k22Var4 == xyVar.M && k22Var5 == xyVar.N && xyVar.K == xyVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= xyVar.K) {
                        break;
                    } else if (Float.compare(xyVar.I[i7], xyVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = xyVar.J;
            xyVar.J = xyVar.I;
            xyVar.I = fArr2;
            xyVar.L = xyVar.K;
            xyVar.M = k22Var4;
            xyVar.N = k22Var5;
            if (z3) {
                xyVar.a++;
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
        nw3 j0 = j0();
        this.h1 = z;
        nw3 j02 = j0();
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
            j02.setText(om.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        ol.d3(new sr0(this, (byte) 1));
    }

    public final void U() {
        lc1 lc1Var = new lc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = lc1Var;
        lc1Var.p(new uu2(this));
        f22 f22Var = this.d;
        f22Var.addView(this.G4, f22Var.indexOfChild(this.M1), tye.e(-1, -1, 83));
        lc1 lc1Var2 = this.G4;
        lc1Var2.getAdapter().c = false;
        lc1Var2.getAdapter().d = false;
        lc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof bw1) {
            lc1Var2.getAdapter().n0 = false;
            bw1 bw1Var = (bw1) eVar;
            p57 adapter = lc1Var2.getAdapter();
            bw1Var.i();
            TLRPC.Chat chat = bw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            lc1Var2.getAdapter().V(bw1Var.s8);
            p57 adapter2 = lc1Var2.getAdapter();
            if (bw1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            lc1Var2.getAdapter().n0 = true;
            lc1Var2.getAdapter().V(null);
            lc1Var2.getAdapter().f0 = false;
        }
        lc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, t87 t87Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (t87Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == t87Var && this.K2 == i) {
            return;
        }
        this.L2 = t87Var;
        if (t87Var != null && t87Var.z2()) {
            if (this.L2.I3()) {
                i = 2;
            } else if (this.L2.U2()) {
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
        cn0 cn0Var = this.h4;
        if (cn0Var.f == z) {
            ua4 ua4Var = cn0Var.h;
            if (ua4Var != null && ua4Var.h) {
                return;
            }
            float f2 = cn0Var.e;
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
            cn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        pd pdVar = this.E4;
        if (pdVar != null) {
            this.E4 = null;
            pdVar.dismiss();
        }
        o82 o82Var = this.s1;
        if (o82Var != null) {
            pd pdVar2 = o82Var.x1;
            if (pdVar2 != null) {
                o82Var.x1 = null;
                pdVar2.dismiss();
            }
            d51 d51Var = o82Var.w1;
            if (d51Var != null && d51Var.isShowing()) {
                d51Var.X();
                d51Var.C0();
            }
        }
        o82 o82Var2 = this.t1;
        if (o82Var2 != null) {
            pd pdVar3 = o82Var2.x1;
            if (pdVar3 != null) {
                o82Var2.x1 = null;
                pdVar3.dismiss();
            }
            d51 d51Var2 = o82Var2.w1;
            if (d51Var2 != null && d51Var2.isShowing()) {
                d51Var2.X();
                d51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().z(false, true);
        }
        qy1 qy1Var = this.m1;
        if (qy1Var != null) {
            this.m1 = null;
            qy1Var.f(false);
        }
        ky0 ky0Var = this.n1;
        if (ky0Var != null) {
            this.n1 = null;
            if (ky0Var.isShowing()) {
                ky0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        t12 t12Var = this.N1;
        if (t12Var != null) {
            ol.u1(t12Var.getEditText());
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            ol.u1(w12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                ol.r(p1Var);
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
            animatorSet.playTogether(ObjectAnimator.ofFloat(f22Var, property, ol.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, fo.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(j63.g);
            this.y.addListener(new qy(this, (byte) 0));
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
                    eva evaVar = m72Var.s;
                    if (evaVar != null) {
                        evaVar.b(m72Var.O.z);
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
        k22Var.A();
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
        ol.h2(pf6.M0(2131754917, "AccDescrAttachButton"));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = pf6.M0(2131752079, null);
        cy0 cy0Var = this.v2;
        cy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            cy0Var.setTranslationY(-ol.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof bw1) && ne2.V(((bw1) eVar).e)) {
            new b41(this.y2, this.a).f(zg7.s1(this.N2).l4.q1.f(), new fz1(this, eVar, (byte) 5)).j();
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
            r22Var.c = pf6.M0(2131753943, null);
            r22Var.d = new sr0(this, (byte) 2);
            r22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            cy0 cy0Var = this.v2;
            if (cy0Var != null) {
                charSequence = cy0Var.getText();
            }
            r22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                r22Var.d = new sr0(this, (byte) 3);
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
                    M2 = ol.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(q12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = ol.M(36.0f);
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
                    M = ol.M(48.0f);
                }
                q12Var.setTranslationY(M);
            } else if (this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                if (z) {
                    f10 = ol.M(84.0f);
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
            M1 = zg7.s1(this.N2).M1(k0());
        }
        y12Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
        int max = Math.max(ol.M(48.0f), y12Var.l());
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
            q22Var.n(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        k22 k22Var;
        if (this.E == 1) {
            xy xyVar = this.f3;
            float f = xyVar.t;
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
            c22 c22Var = this.Q3;
            c22Var.getClass();
            c22Var.b(this, valueOf.floatValue());
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            po1 po1Var = this.T3;
            this.T3 = null;
            if (po1Var != null) {
                po1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (k22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new sk(this, k22Var, (byte) 7));
                ofFloat.addListener(new v5(this, k22Var, (byte) 14));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(j63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            xyVar.t = 0.0f;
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
        if (i != es7.T0 && i != es7.Z4 && i != es7.F1) {
            if (i == es7.i5) {
                this.L0 = zg7.s1(ygc.t0).H0();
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
            stb stbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
                    String M0 = pf6.M0(2131751356, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131751357, null);
                    alertDialog$Builder.j(pf6.M0(2131751363, null), new y02(this, (byte) 0));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), new y02(this, (byte) 3));
                    pdVar.setOnCancelListener(new at0(this, (byte) 3));
                    pdVar.O = new o1(this, (byte) 14);
                    this.E4 = pdVar;
                    pdVar.show();
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        vub.X(textView, xtb.q7, stbVar);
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
            ol.p3(this, lo2.o(xtb.v0(xtb.a7, stbVar), 0), true, new y02(this, (byte) 14));
            if (eVar != null) {
                ol.m3(this, eVar.isLightStatusBar());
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
                    ol.d3(new fz1(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                ol.e3(new qt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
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
        if (this.z2 == null && this.I1 == null && this.V1 == null) {
            k22 k22Var2 = this.H1;
            if (k22Var2 == k22Var) {
                k22Var2.V();
                return;
            }
            o82 o82Var = this.t1;
            e eVar = this.k1;
            if (k22Var == o82Var && !ygc.h(this.N2).p()) {
                new dq8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.w0.a(z2, z);
            this.y0.h(Long.valueOf(j), z);
            this.H2 = false;
            this.F2 = false;
            this.J2 = 0.0f;
            this.I2.setVisibility(8);
            RadialProgressView radialProgressView = this.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            q12 q12Var = this.B2;
            q12Var.setAlpha(1.0f);
            q12Var.setTranslationY(this.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((r32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            this.f2 = j;
            r12 r12Var = this.C2;
            int childCount = r12Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = r12Var.getChildAt(i6);
                if (childAt instanceof m22) {
                    ((m22) childAt).b(true);
                } else if (childAt instanceof l22) {
                    ((l22) childAt).a(true);
                }
            }
            this.I1 = k22Var;
            bra braVar = this.h2;
            if (braVar != null) {
                braVar.v(false);
            }
            q52 q52Var = this.i2;
            if (q52Var.d == 0.0f) {
                p1(this.I1);
            }
            if (this.I1.q() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (q52Var.g != z3) {
                q52Var.g = z3;
                q52Var.a();
            }
            S();
            this.H1.B();
            k22 k22Var3 = this.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (k22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.I1.T(this.H1);
            this.I1.setVisibility(0);
            A(this.I1);
            K();
            if (k22Var.getParent() != null) {
                this.d.removeView(this.I1);
            }
            int indexOfChild = this.d.indexOfChild(this.H1);
            if (this.I1.getParent() != this.d) {
                O0(this.I1);
                f22 f22Var = this.d;
                k22 k22Var4 = this.I1;
                if (k22Var4 != this.u1) {
                    indexOfChild++;
                }
                f22Var.addView(k22Var4, indexOfChild, tye.c(-1.0f, -1));
            }
            sr0 sr0Var = new sr0(this, (byte) 7);
            k22 k22Var5 = this.H1;
            boolean z4 = k22Var5 instanceof p72;
            c22 c22Var = this.j1;
            if (!z4 && !(this.I1 instanceof p72)) {
                if (z) {
                    AnimatorSet animatorSet = this.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.p2 = null;
                    }
                    this.S0 = false;
                    if (q52Var.f) {
                        q52Var.f = false;
                        this.u0.a(false, true);
                        if (this.b2 && this.M1.getTag() == null) {
                            q12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            ol.m3(this, eVar.isLightStatusBar());
                        }
                    }
                    T();
                    xy xyVar = this.f3;
                    xyVar.p = Math.max(xyVar.k[0], 0.0f);
                    xyVar.q = xyVar.u;
                    xyVar.n = 0.0f;
                    xyVar.o = 0.0f;
                    xyVar.m = true;
                    this.I1.setAlpha(0.0f);
                    k22 k22Var6 = this.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(this.H1, c22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(q52Var, q52.i, q52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(j63.f);
                    animatorSet2.addListener(new b22(this, xyVar, sr0Var, k22Var6, (byte) 0));
                    this.z2 = animatorSet2;
                    k22 k22Var7 = this.H1;
                    c22Var.getClass();
                    c22Var.b(k22Var7, 0.0f);
                    animatorSet2.start();
                } else {
                    k22Var5.setAlpha(0.0f);
                    sr0Var.run();
                    u1();
                    this.d.invalidate();
                }
            } else {
                int max = Math.max(this.I1.getWidth(), this.H1.getWidth());
                k22 k22Var8 = this.I1;
                if (k22Var8 instanceof p72) {
                    k22Var8.setTranslationX(max);
                    k22 k22Var9 = this.H1;
                    if ((k22Var9 instanceof ChatAttachAlertPhotoLayout) && (c72Var2 = ((ChatAttachAlertPhotoLayout) k22Var9).e0) != null) {
                        c72Var2.setVisibility(4);
                    }
                } else {
                    this.H1.setTranslationX(-max);
                    k22 k22Var10 = this.I1;
                    if (k22Var10 == chatAttachAlertPhotoLayout && (c72Var = ((ChatAttachAlertPhotoLayout) k22Var10).e0) != null) {
                        c72Var.setVisibility(0);
                    }
                }
                this.I1.setAlpha(1.0f);
                this.H1.setAlpha(1.0f);
                k22 k22Var11 = this.H1;
                if (z) {
                    c22Var.getClass();
                    c22Var.b(k22Var11, 0.0f);
                    this.d.getViewTreeObserver().addOnPreDrawListener(new tg1(this, k22Var, sr0Var, (byte) 1));
                } else {
                    k22Var11.C(1.0f);
                    this.I1.C(1.0f);
                    this.H1.t();
                    this.I1.t();
                    this.d.invalidate();
                    k22 k22Var12 = this.H1;
                    c22Var.getClass();
                    c22Var.b(k22Var12, 1.0f);
                    sr0Var.run();
                }
            }
            a aVar = this.g2;
            if (aVar != null) {
                boolean z5 = k22Var instanceof r32;
                if (z5) {
                    r32Var = (r32) k22Var;
                } else {
                    r32Var = null;
                }
                if (r32Var != null && r32Var.i0) {
                    int customActionBarColorKey = r32Var.getCustomActionBarColorKey();
                    stb stbVar = this.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = xtb.v0(customActionBarColorKey, stbVar);
                    } else {
                        customActionBarBackground = r32Var.getCustomActionBarBackground();
                    }
                    boolean z6 = r32Var.l0;
                    this.b1 = z6;
                    this.m3 = customActionBarBackground;
                    this.l3 = true;
                    pw0 pw0Var = new pw0();
                    if (z6) {
                        i2 = customActionBarBackground;
                    } else {
                        i2 = 0;
                    }
                    pw0Var.c(pw0Var.a, i2, stbVar);
                    if (z6) {
                        i3 = customActionBarBackground;
                    } else {
                        i3 = 0;
                    }
                    pw0Var.c(pw0Var.b, i3, stbVar);
                    aVar.updateColors();
                    pw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (braVar != null) {
                        int a = pw0Var.a(xtb.G6);
                        braVar.setTitleColor(a);
                        i = 0;
                        braVar.d0(a, false);
                        braVar.c0(pw0Var.a(xtb.u8), false);
                        braVar.h0();
                    } else {
                        i = 0;
                    }
                    N(customActionBarBackground);
                } else {
                    i = 0;
                    if (this.l3) {
                        this.l3 = false;
                        this.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v1();
                        B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = ol.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = ol.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        x87 x87Var;
        v87 v87Var;
        e eVar = this.k1;
        if (!(eVar instanceof bw1) || (x87Var = ((bw1) eVar).x5) == null || (v87Var = x87Var.b) == null) {
            return 0;
        }
        return v87Var.g.size();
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
        un unVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (q12Var = this.M1) != null && (q12Var2 = this.Q1) != null && (q12Var3 = this.B2) != null && (unVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {q12Var, q12Var2, q12Var3, unVar, radialProgressView};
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
        ArrayList<xub> themeDescriptions;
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
                arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).e;
        }
        return zg7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.H();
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
        this.u3.I(z);
    }

    public final float i0() {
        q12 q12Var = this.M1;
        float alpha = 1.0f - q12Var.getAlpha();
        return q12Var.getMeasuredHeight() - (alpha * (q12Var.getMeasuredHeight() - ol.M(84.0f)));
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
                nw3 j0 = j0();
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
            oy oyVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (oyVar.w != i2 || oyVar.s == 1 || this.r3) {
                    this.r3 = false;
                    oyVar.g(i2);
                    t0(r0());
                }
            } else if (oyVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                oyVar.i(z);
            }
        }
    }

    public final nw3 j0() {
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
                        i = xtb.kh;
                    } else {
                        i = xtb.h5;
                    }
                    if (lo2.h(xtb.v0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ol.m3(this, z3);
                } else {
                    ol.m3(this, eVar.isLightStatusBar());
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
                cn cnVar = q52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q52Var, cnVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new y7((byte) 15, this, z));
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
        int N0 = N0() + ol.M(7.0f);
        if (this.h1 && (p12Var = this.X1) != null && p12Var.getVisibility() == 0 && p12Var.getAlpha() > 0.0f) {
            return ol.V1(p12Var.getAlpha(), N0, p12Var.getMeasuredHeight() + ol.M(11.0f) + ol.M(1.0f) + m0());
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
        return (ol.M(6.0f) + (ol.M(23.0f) + ((N0() / 2) - ol.M(1.0f)))) - ol.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.m1(int):void");
    }

    public final kra n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            kra kraVar = new kra(getContext());
            this.k2 = kraVar;
            this.d.addView(kraVar, tye.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        nw3 nw3Var;
        r44 r44Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                nw3Var = this.N1;
            } else {
                nw3Var = this.Y1;
            }
            if (nw3Var != null) {
                r44Var = nw3Var.getEmojiView();
            } else {
                r44Var = null;
            }
            if (r44Var != null && r44Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - r44Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - r44Var.getTop());
                }
                if (r44Var.getTranslationY() != max) {
                    r44Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(k22 k22Var) {
        int q0 = (q0() + k22Var.getButtonsHideOffset()) - ol.M(13.0f);
        if (k22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        k25 k25Var = this.d1;
        if (k25Var != null) {
            k25Var.updateColors();
            k25Var.invalidateSelf();
        }
        k25 k25Var2 = this.c1;
        if (k25Var2 != null) {
            k25Var2.updateColors();
            k25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((k25) arrayList.get(i)).updateColors();
                ((k25) arrayList.get(i)).invalidateSelf();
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
        } else if (!this.j2 || (braVar = this.h2) == null || !braVar.S()) {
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
            ol.m3(this, eVar.isLightStatusBar());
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
            return xtb.v0(xtb.kh, stbVar);
        }
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            wa6 wa6Var = (wa6) it.next();
            long longValue = ((Long) wa6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += wa6Var.c();
            }
        }
        float a = zze.a(f, 0.0f, 1.0f);
        int v0 = xtb.v0(xtb.h5, stbVar);
        if (o) {
            i = xtb.a7;
        } else {
            i = xtb.i5;
        }
        return lo2.f(a, v0, xtb.v0(i, stbVar));
    }

    public final void p1(k22 k22Var) {
        boolean z;
        bra braVar;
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
            if (!z && (braVar = this.h2) != null) {
                braVar.v(false);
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
            int A = z00.A(11.0f, i2, currentItemTop);
            k22 k22Var3 = this.H1;
            if (k22Var3 == k22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((k22Var3 instanceof p72) || (this.I1 instanceof p72)) {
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

    public final float s0(xy xyVar) {
        int N0 = N0();
        float M = N0 - ((N0 - ol.M(46.0f)) / 2.0f);
        return Math.max(M, (xyVar.u - this.X1.getTop()) + ol.S1(ol.V1(this.g4, ol.M(13.0f), m0()) + ol.M(9.0f), M - ol.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        k22 k22Var = this.p1;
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
                ?? k22Var2 = new k22(this, stbVar, context);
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
                k22Var2.J = stbVar;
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
                int i = xtb.j5;
                stb stbVar2 = k22Var2.c;
                vub.X(textView, i, stbVar2);
                textView.setText(pf6.M0(2131753943, null));
                textView.setTypeface(ol.o());
                textView.setCompoundDrawablePadding(ol.M(4.0f));
                textView.setPadding(0, 0, ol.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ru ruVar = new ru(k22Var2, context, stbVar2, (byte) 10);
                k22Var2.K = ruVar;
                ruVar.setAdapter(new vr(k22Var2, (byte) 3));
                v86 v86Var = new v86(1, false);
                k22Var2.L = v86Var;
                ruVar.setLayoutManager(v86Var);
                ruVar.setClipChildren(false);
                ruVar.setClipToPadding(false);
                ruVar.setOverScrollMode(2);
                ruVar.setVerticalScrollBarEnabled(false);
                o72 o72Var = new o72(k22Var2, context);
                k22Var2.M = o72Var;
                o72Var.setClipToPadding(true);
                o72Var.setClipChildren(true);
                k22Var2.addView(ruVar, tye.c(-1.0f, -1));
                k22Var2.setBlur3Capture(ruVar);
                k22Var2.e0 = w22Var.p1;
                o72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = k22Var2.e0;
                o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                o72Var.c();
                UndoView undoView = new UndoView(context, null, false, w22Var.z0);
                k22Var2.N = undoView;
                undoView.setEnterOffsetMargin(ol.M(32.0f));
                k22Var2.addView(undoView, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                k22Var2.c0 = context.getResources().getDrawable(2131232569);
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
                    if (dn9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        nw3 j0;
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
        bra braVar = this.h2;
        if (braVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = xtb.Yg;
        } else {
            i = xtb.j5;
        }
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        braVar.setTitleColor(v0);
        braVar.d0(v0, false);
        if (z) {
            i2 = xtb.Zg;
        } else {
            i2 = xtb.I5;
        }
        braVar.c0(xtb.v0(i2, stbVar), false);
        braVar.updateColors();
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
        if (i > ol.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        k22 k22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && J(k22Var) && k22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public w22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
