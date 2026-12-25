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
public class y42 extends o00 implements r28, c01, fg4 {
    public final ep0 A0;
    public w52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final or9 B0;
    public ya2 B1;
    public final h42 B2;
    public boolean B3;
    public File B4;
    public ux1 C0;
    public f72 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final kp D0;
    public f72 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final kp E0;
    public ob2 E1;
    public final s32 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public r72 F1;
    public final t32 F2;
    public int F3;
    public o1 F4;
    public final ud G0;
    public boolean G1;
    public final bi6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final r42 H2;
    public RecyclerView H3;
    public ef H4;
    public final ud I0;
    public final m42[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public ne1 J4;
    public boolean K0;
    public m42 K1;
    public boolean K2;
    public int K3;
    public final x95 K4;
    public boolean L0;
    public m42 L1;
    public final kp L2;
    public int L3;
    public final ab5 L4;
    public int M0;
    public final ho0 M1;
    public float M2;
    public RecyclerView M3;
    public final fb5 M4;
    public c N0;
    public final ho0 N1;
    public int N2;
    public final x N3;
    public final jo0 N4;
    public int O0;
    public final u32 O1;
    public qh7 O2;
    public boolean O3;
    public final ud0 O4;
    public int P0;
    public final s32 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final v32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final tn1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final s32 T1;
    public boolean T2;
    public final e42 T3;
    public g06 U0;
    public final a42 U1;
    public boolean U2;
    public h8b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final af8 W0;
    public final RectF W1;
    public boolean W2;
    public hr1 W3;
    public pb2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public i06 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final r32 a2;
    public boolean a3;
    public boolean a4;
    public u62 b1;
    public final y32 b2;
    public boolean b3;
    public int b4;
    public f52 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public si0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final c00 e4;
    public final oa5 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final oa5 g1;
    public boolean g2;
    public s42 g3;
    public final Paint g4;
    public final q32 h1;
    public final float h2;
    public ga2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final p00 i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final v3b k2;
    public final boolean k3;
    public final ep0 k4;
    public float l1;
    public final s72 l2;
    public boolean l3;
    public boolean l4;
    public final e42 m1;
    public boolean m2;
    public final ArrayList m3;
    public m42 m4;
    public final e n1;
    public e4b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final c4b o2;
    public boolean o3;
    public Runnable o4;
    public r02 p1;
    public final c4b p2;
    public int p3;
    public byte p4;
    public h01 q1;
    public final c4b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final c4b r2;
    public final u42 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public l62 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public i52 u1;
    public final ru7 u2;
    public boolean u3;
    public float u4;
    public final ep0 v0;
    public ta2 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final ep0 w0;
    public ta2 w1;
    public ss5 w2;
    public final tt0 w3;
    public boolean w4;
    public final ep0 x0;
    public f82 x1;
    public final t7 x2;
    public m42 x3;
    public boolean x4;
    public final ep0 y0;
    public e72 y1;
    public final zz0 y2;
    public boolean y3;
    public d82 y4;
    public final ep0 z0;
    public t92 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public y42(Context context, e eVar, boolean z, boolean z2, boolean z3, final z6c z6cVar) {
        super(context, z6cVar);
        jo0 jo0Var;
        jo0 jo0Var2;
        w95 w95Var;
        jb5 jb5Var;
        jb5 jb5Var2;
        x95 x95Var;
        boolean z4;
        int i;
        js jsVar;
        int M;
        k93 k93Var = k93.h;
        this.v0 = new ep0(0, this, k93Var, 380L, false);
        this.w0 = new ep0(1, this, k93Var, 380L, false);
        this.x0 = new ep0(2, this, k93Var, 380L, false);
        this.y0 = new ep0(3, this, k93Var, 380L, false);
        this.z0 = new ep0(4, this, k93Var, 380L, true);
        this.A0 = new ep0(5, this, k93Var, 320L, false);
        or9 or9Var = new or9(new b32(this, (byte) 1), k93Var, 380L);
        this.B0 = or9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new e42(this, (byte) 0);
        this.r1 = false;
        m42[] m42VarArr = new m42[14];
        this.I1 = m42VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        m3a m3aVar = new m3a(this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = yuc.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = cn.M(85.0f);
        this.i3 = new p00();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new Object();
        this.w3 = new tt0(this, (byte) 4);
        this.C3 = 1.0f;
        wvd wvdVar = new wvd(this, (byte) 18);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new tn1(this, (byte) 3);
        this.T3 = new e42(this, (byte) 1);
        this.b4 = Integer.MAX_VALUE;
        this.c4 = Integer.MIN_VALUE;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new ep0(6, this, k93.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        fb5 fb5Var = new fb5();
        this.M4 = fb5Var;
        fb5Var.a(d7c.u0(d7c.X5, this.a));
        this.e.G.add(new ga5(fb5Var, new b32(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && xwa.f()) {
            x95 x95Var2 = new x95();
            this.K4 = x95Var2;
            jb5 jb5Var3 = new jb5(fb5Var);
            jb5Var3.f = fb5Var;
            jb5Var3.h = x95Var2.d(2);
            jb5Var = new jb5(null);
            jb5Var.f = fb5Var;
            jb5Var.h = x95Var2.d(3);
            w95 d = x95Var2.d(1);
            this.L4 = d;
            jo0Var = new jo0(jb5Var3, jb5Var, fb5Var);
            this.N4 = jo0Var;
            jo0Var.k = true;
            if (ml6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            jo0Var.d = M;
            jo0Var.e = M;
            jo0Var2 = new jo0(jb5Var, jb5Var, fb5Var);
            x95Var = x95Var2;
            jo0Var2.k = true;
            int M2 = cn.M(48.0f);
            jo0Var2.d = M2;
            jo0Var2.e = M2;
            w95Var = d;
            jb5Var2 = jb5Var3;
        } else {
            this.K4 = null;
            hb5 hb5Var = hb5.a;
            this.L4 = hb5Var;
            jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
            this.N4 = jo0Var;
            jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
            w95Var = hb5Var;
            jb5Var = null;
            jb5Var2 = null;
            x95Var = null;
        }
        this.O4 = new ud0(this, (byte) 4);
        this.e4 = new c00(this.s, this.r);
        this.i4 = d7c.u0(d7c.b5, this.a);
        this.k3 = z;
        if ((eVar instanceof wx1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.o1 = z4;
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        v28.f(i2).b(this, v28.V0);
        v28.f(i2).b(this, v28.f5);
        v28.f(i2).b(this, v28.o5);
        v28.f(i2).b(this, v28.H1);
        arrayList.add(rect);
        h42 h42Var = new h42(this, context);
        this.B2 = h42Var;
        h42Var.setDelegate(new i42(this));
        this.d = h42Var;
        h42Var.addOnAttachStateChangeListener(new ke(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        h42 h42Var2 = this.d;
        int i3 = this.w;
        h42Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, z6cVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(cn.M(46.0f));
        aVar.setBackButtonDrawable(new ag0(false));
        int i4 = d7c.d5;
        f8c.l(aVar, 1, i4, z6cVar);
        jb5 jb5Var4 = jb5Var;
        int i5 = d7c.C5;
        f8c.l(aVar, 3, i5, z6cVar);
        f8c.l(aVar, 5, i4, z6cVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new j42(this, (byte) 0));
        v3b v3bVar = new v3b(context, z6cVar);
        this.k2 = v3bVar;
        jo0 jo0Var3 = jo0Var;
        v3bVar.setBackButtonDrawable(new ag0(false));
        v3bVar.setTitleGlass(true);
        v3bVar.setAlpha(0.0f);
        v3bVar.setVisibility(4);
        v3bVar.setMenuOverlayProvider(new si0(this, (byte) 1));
        this.l2 = new s72(aVar, v3bVar, m3aVar);
        v3bVar.setActionBarMenuOnItemClick(new j42(this, (byte) 1));
        c4b a = v3bVar.F().a(-100, 2131231253);
        this.o2 = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        a.Y(false, false);
        b4b menu = v3bVar.getMenu();
        ru7 ru7Var = new ru7();
        this.u2 = ru7Var;
        menu.getClass();
        c4b b = menu.b(-101, 0, null, ru7Var, cn.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(uo6.M0(2131754834, null));
        b.Y(false, false);
        c4b a2 = v3bVar.getMenu().a(-102, 2131232517);
        this.q2 = a2;
        a2.setContentDescription(uo6.M0(2131745398, null));
        a2.Y(false, false);
        c4b a3 = v3bVar.getMenu().a(-103, 2131231253);
        this.r2 = a3;
        a3.setContentDescription(uo6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        jb5 jb5Var5 = jb5Var2;
        hb5 hb5Var2 = w95Var;
        jo0 jo0Var4 = jo0Var2;
        t7 t7Var = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(uo6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new b32(this, (byte) 11));
        t7Var.setAdditionalYOffset(cn.M(72.0f));
        t7Var.setTranslationX(cn.M(1.0f));
        k3a d0 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
        b8c M3 = f8c.M(i5);
        t7Var.setBackground(d0);
        f8c.j(t7Var, d0, null, M3, z6cVar);
        t7 t7Var2 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new ru7());
        t7Var2.setContentDescription(uo6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(cn.M(72.0f));
        t7Var2.setTranslationX(-cn.M(3.0f));
        k3a d02 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
        b8c M4 = f8c.M(i5);
        t7Var2.setBackground(d02);
        f8c.j(t7Var2, d02, null, M4, z6cVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s52 s52Var;
                int i6;
                byte b2 = r2;
                y42 y42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = y42Var.k1;
                        if (!z5) {
                            y42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = y42Var.k1;
                        if (z6) {
                            y42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        y42Var.H0();
                        return;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i7);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            if (!i0) {
                                i6 = 2131748471;
                            } else {
                                i6 = 2131748472;
                            }
                            ss5Var2.v(cn.W2(uo6.M0(i6, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232517);
            t7Var3.setContentDescription(uo6.M0(2131745398, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-cn.M(42.0f));
            k3a d03 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
            b8c M5 = f8c.M(i5);
            t7Var3.setBackground(d03);
            f8c.j(t7Var3, d03, null, M5, z6cVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        }
        t7 t7Var4 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231253);
        t7Var4.setContentDescription(uo6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        k3a d04 = d7c.d0(d7c.u0(i5, this.a), 3, -1);
        b8c M6 = f8c.M(i5);
        t7Var4.setBackground(d04);
        f8c.j(t7Var4, d04, null, M6, z6cVar);
        t7Var4.e(1, 2131232059, uo6.M0(2131744330, null)).setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wx1 wx1Var;
                byte b2 = r3;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i6 = y42Var.Z2;
                        boolean z7 = y42Var.a3;
                        r02.h = i6;
                        r02.n = z7;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        p32 p32Var = new p32(y42Var, l17Var);
                        if (eVar2 instanceof wx1) {
                            wx1Var = (wx1) eVar2;
                        } else {
                            wx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, p32Var, wx1Var);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        v32 v32Var = y42Var.Q1;
                        if (v32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var.getText());
                            a1Var.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var = y42Var2.b2;
                                            y32Var.setText(charSequence);
                                            y32Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = y42Var.d1;
                            if (y42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new h32(y42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        y32 y32Var = y42Var.b2;
                        if (y32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var.getText());
                            a1Var2.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = y42Var.d1;
                            if (y42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new h32(y42Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        t7Var4.setMenuYOffset(cn.M(-12.0f));
        t7Var4.setAdditionalXOffset(cn.M(12.0f));
        zz0 zz0Var = new zz0((byte) 2, context, this);
        this.y2 = zz0Var;
        zz0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, z6cVar);
        this.s1 = chatAttachAlertPhotoLayout;
        m42VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, eff.c(-1.0f, -1));
        q32 q32Var = new q32(this, context, (byte) 0);
        this.h1 = q32Var;
        this.d.addView(q32Var, eff.g());
        r32 r32Var = new r32(context);
        this.a2 = r32Var;
        this.d.addView(r32Var, eff.e(-1, -2, 55));
        this.d.addView(aVar, eff.c(-2.0f, -1));
        this.d.addView(v3bVar, eff.c(-2.0f, -1));
        s32 s32Var = new s32(this, context, (byte) 0);
        this.E2 = s32Var;
        t32 t32Var = new t32(this, context);
        this.F2 = t32Var;
        t32Var.setClipChildren(true);
        t32Var.setClipToPadding(false);
        r42 r42Var = new r42(this, context);
        this.H2 = r42Var;
        t32Var.setAdapter(r42Var);
        bi6 bi6Var = new bi6(0, false);
        this.G2 = bi6Var;
        t32Var.setLayoutManager(bi6Var);
        t32Var.setVerticalScrollBarEnabled(false);
        t32Var.setHorizontalScrollBarEnabled(false);
        t32Var.setItemAnimator(null);
        t32Var.setLayoutAnimation(null);
        f8c.l(t32Var, 21, d7c.u5, z6cVar);
        t32Var.C2 = true;
        t32Var.setOverScrollMode(2);
        ia5 ia5Var = this.e;
        jo0Var3.j = ia5Var;
        jo0Var4.j = ia5Var;
        oa5 a4 = zi0.a(ia5Var, hb5Var2, fb5Var, q32Var);
        this.f1 = a4;
        oa5 c = zi0.c(this.e, hb5Var2, fb5Var, q32Var, cn.M(72.0f), cn.M(96.0f), cn.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        ho0 c2 = jo0Var3.c(s32Var, che.g(z6cVar), false);
        c2.s(cn.M(28.0f));
        c2.r(cn.M(7.0f));
        s32Var.setBackground(c2);
        t32Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        t32Var.setClipToOutline(true);
        tk tkVar = s3d.a;
        t32Var.setOutlineProvider(new q3d(cn.M(11.0f), cn.M(28.0f)));
        t32Var.setImportantForAccessibility(1);
        s32Var.addView(t32Var, eff.g());
        this.d.addView(s32Var, eff.e(-1, 70, 81));
        t32Var.setOnItemClickListener(new k0(this, z6cVar, (byte) 8));
        t32Var.setOnItemLongClickListener(new b32(this, (byte) 2));
        kp kpVar = new kp(context, true, false, true);
        this.L2 = kpVar;
        kpVar.setVisibility(8);
        kpVar.setAlpha(0.0f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        int M7 = cn.M(16.0f);
        kpVar.setPadding(M7, 0, M7, 0);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s52 s52Var;
                int i6;
                byte b2 = r2;
                y42 y42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = y42Var.k1;
                        if (!z5) {
                            y42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = y42Var.k1;
                        if (z6) {
                            y42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        y42Var.H0();
                        return;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            if (!i0) {
                                i6 = 2131748471;
                            } else {
                                i6 = 2131748472;
                            }
                            ss5Var2.v(cn.W2(uo6.M0(i6, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(kpVar, eff.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, eff.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = d7c.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i6, z6cVar, mode);
        imageView.setImageResource(2131231851);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s52 s52Var;
                int i62;
                byte b2 = r2;
                y42 y42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = y42Var.k1;
                        if (!z5) {
                            y42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = y42Var.k1;
                        if (z6) {
                            y42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        y42Var.H0();
                        return;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            if (!i0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ss5Var2.v(cn.W2(uo6.M0(i62, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        s32 s32Var2 = new s32(this, context, (byte) 1);
        this.P1 = s32Var2;
        u32 u32Var = new u32(this, context);
        this.O1 = u32Var;
        s32Var2.addView(u32Var, eff.e(-1, -1, 119));
        ho0 c3 = jo0Var4.c(h42Var, che.o(z6cVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        c3.v(cn.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        ho0 c4 = jo0Var3.c(u32Var, che.o(z6cVar), false);
        this.N1 = c4;
        c4.s(cn.M(22.0f));
        c4.r(cn.M(7.0f));
        u32Var.setPadding(cn.M(7.0f), cn.M(5.0f), cn.M(7.0f), cn.M(5.0f));
        s32Var2.setWillNotDraw(false);
        s32Var2.setVisibility(4);
        s32Var2.setAlpha(0.0f);
        this.d.addView(s32Var2, eff.e(-1, -2, 83));
        s32Var2.setOnTouchListener(new s8((byte) 28));
        kp kpVar2 = new kp(context, false, false, false);
        this.D0 = kpVar2;
        kpVar2.setAllowCancel(true);
        kpVar2.setScaleProperty(0.6f);
        kpVar2.setVisibility(8);
        kpVar2.setTextSize(cn.M(15.0f));
        int i7 = d7c.s6;
        f8c.U(kpVar2, i7, z6cVar);
        kpVar2.setTypeface(cn.o());
        kpVar2.setGravity(17);
        u32Var.addView(kpVar2, eff.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        ud udVar = new ud(context);
        this.G0 = udVar;
        imageView2.setImageDrawable(udVar);
        imageView2.setScaleType(scaleType);
        int i8 = d7c.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView2, i8, z6cVar, mode2);
        int i9 = d7c.c6;
        k3a d05 = d7c.d0(d7c.u0(i9, this.a), 1, cn.M(16.0f));
        b8c M8 = f8c.M(i9);
        imageView2.setBackground(d05);
        f8c.j(imageView2, d05, null, M8, z6cVar);
        u32Var.addView(imageView2, eff.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wx1 wx1Var;
                byte b2 = r3;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = y42Var.Z2;
                        boolean z7 = y42Var.a3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        p32 p32Var = new p32(y42Var, l17Var);
                        if (eVar2 instanceof wx1) {
                            wx1Var = (wx1) eVar2;
                        } else {
                            wx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, p32Var, wx1Var);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        v32 v32Var = y42Var.Q1;
                        if (v32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var.getText());
                            a1Var.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = y42Var.d1;
                            if (y42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new h32(y42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        y32 y32Var = y42Var.b2;
                        if (y32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var.getText());
                            a1Var2.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = y42Var.d1;
                            if (y42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new h32(y42Var, (byte) 0));
                            a1Var2.show();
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
        this.O0 = cq7.w1(yuc.w0).J0();
        v32 v32Var = new v32(this, context, h42Var, z6cVar);
        this.Q1 = v32Var;
        v32Var.N = true;
        v32Var.setKeyboardHost(wvdVar);
        v32Var.setHint(uo6.M0(2131754447, "AddCaption"));
        v32Var.v();
        v32Var.getEditText().setLayoutParams(eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        v32Var.getEditText().addTextChangedListener(new w32(this, (byte) 0));
        u32Var.addView(v32Var, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        u32Var.setClipChildren(false);
        s32Var2.setClipChildren(false);
        v32Var.setClipChildren(false);
        r32Var.setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(10.0f), cn.M(10.0f));
        r32Var.setWillNotDraw(false);
        y32 y32Var = new y32(this, context, h42Var, z6cVar);
        this.b2 = y32Var;
        y32Var.N = true;
        y32Var.setKeyboardHost(wvdVar);
        y32Var.getEditText().addTextChangedListener(new z32(this, eVar));
        y32Var.getEditText().setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        y32Var.getEditText().setLayoutParams(eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        y32Var.getEditText().setTextSize(1, 17.0f);
        y32Var.getEmojiButton().setLayoutParams(eff.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        y32Var.setHint(uo6.M0(2131754447, "AddCaption"));
        r32Var.addView(y32Var, eff.e(-1, -2, 119));
        r32Var.setAlpha(0.0f);
        r32Var.setVisibility(8);
        v32Var.addView(imageView, eff.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        ho0 c5 = jo0Var3.c(r32Var, che.o(z6cVar), false);
        c5.s(cn.M(22.0f));
        c5.r(cn.M(7.0f));
        r32Var.setBackground(c5);
        r32Var.setPadding(cn.M(11.0f), cn.M(9.0f), cn.M(11.0f), cn.M(9.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.E0 = kpVar3;
        kpVar3.setScaleProperty(0.6f);
        kpVar3.setVisibility(8);
        kpVar3.setTextSize(cn.M(15.0f));
        f8c.U(kpVar3, i7, z6cVar);
        kpVar3.setTypeface(cn.o());
        kpVar3.setGravity(17);
        kpVar3.setAllowCancel(true);
        r32Var.addView(kpVar3, eff.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231852);
        f8c.s(imageView3, d7c.Ie, z6cVar, mode);
        y32Var.addView(imageView3, eff.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s52 s52Var;
                int i62;
                byte b2 = r2;
                y42 y42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = y42Var.k1;
                        if (!z5) {
                            y42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = y42Var.k1;
                        if (z6) {
                            y42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        y42Var.H0();
                        return;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            if (!i0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ss5Var2.v(cn.W2(uo6.M0(i62, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        ud udVar2 = new ud(context);
        this.I0 = udVar2;
        imageView4.setImageDrawable(udVar2);
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i8, z6cVar, mode2);
        k3a d06 = d7c.d0(d7c.u0(i9, this.a), 1, cn.M(16.0f));
        b8c M9 = f8c.M(i9);
        imageView4.setBackground(d06);
        f8c.j(imageView4, d06, null, M9, z6cVar);
        r32Var.addView(imageView4, eff.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wx1 wx1Var;
                byte b2 = r3;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = y42Var.Z2;
                        boolean z7 = y42Var.a3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        p32 p32Var = new p32(y42Var, l17Var);
                        if (eVar2 instanceof wx1) {
                            wx1Var = (wx1) eVar2;
                        } else {
                            wx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, p32Var, wx1Var);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        v32 v32Var2 = y42Var.Q1;
                        if (v32Var2 != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var2.getText());
                            a1Var.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var22 = y42Var2.Q1;
                                            v32Var22.setText(charSequence);
                                            v32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = y42Var.d1;
                            if (y42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new h32(y42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        y32 y32Var2 = y42Var.b2;
                        if (y32Var2 != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var2.getText());
                            a1Var2.d2 = new cxc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            y32 y32Var22 = y42Var2.b2;
                                            y32Var22.setText(charSequence);
                                            y32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            v32 v32Var22 = y42Var2.Q1;
                                            v32Var22.setText(charSequence);
                                            v32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = y42Var.d1;
                            if (y42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new h32(y42Var, (byte) 0));
                            a1Var2.show();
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
        s32 s32Var3 = new s32(this, context, (byte) 2);
        this.T1 = s32Var3;
        s32Var3.setFocusable(true);
        s32Var3.setFocusableInTouchMode(true);
        s32Var3.setVisibility(4);
        s32Var3.setScaleX(0.2f);
        s32Var3.setScaleY(0.2f);
        s32Var3.setAlpha(0.0f);
        s32Var3.setClipChildren(false);
        s32Var3.setClipToPadding(false);
        this.d.addView(s32Var3, eff.e(110, 50, 85));
        a42 a42Var = new a42(this, z6cVar, context);
        this.U1 = a42Var;
        a42Var.setImportantForAccessibility(2);
        s32Var3.addView(a42Var, eff.e(-1, -1, 119));
        a42Var.setTranslationX(this.w);
        int M10 = cn.M(52.0f);
        int M11 = cn.M(38.0f);
        a42Var.O = M10;
        a42Var.P = M11;
        a42Var.S = cn.M(7.0f);
        a42Var.T = cn.M(6.0f);
        a42Var.w0 = true;
        a42Var.setOnClickListener(new View.OnClickListener(this) {
            public final y42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s52 s52Var;
                int i62;
                byte b2 = r2;
                y42 y42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = y42Var.k1;
                        if (!z5) {
                            y42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = y42Var.k1;
                        if (z6) {
                            y42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        y42Var.H0();
                        return;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            if (!i0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ss5Var2.v(cn.W2(uo6.M0(i62, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        a42Var.setOnLongClickListener(new ap1(this, context, z6cVar, eVar, (byte) 1));
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setTypeface(cn.o());
        q32 q32Var2 = new q32(this, context, (byte) 1);
        q32Var2.setAlpha(0.0f);
        q32Var2.setScaleX(0.2f);
        q32Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        af8 af8Var = new af8(context);
        this.W0 = af8Var;
        this.d.addView(af8Var, eff.c(-1.0f, -1));
        mo0 mo0Var = new mo0(z6cVar);
        mo0Var.e = new b32(this, (byte) 4);
        mo0Var.c = new b32(this, (byte) 5);
        mo0Var.d = new b32(this, (byte) 6);
        mo0Var.b = new b32(this, (byte) 7);
        float O = cn.O(3.3333333f);
        float O2 = cn.O(0.6666667f);
        mo0Var.n = O;
        mo0Var.r = O2;
        float O3 = cn.O(1.0f);
        float O4 = cn.O(0.6666667f);
        mo0Var.f = O3;
        mo0Var.h = O4;
        aVar.U(jo0Var3, mo0Var, false);
        v3bVar.d0 = jo0Var3;
        v3bVar.e0 = mo0Var;
        v3bVar.D();
        v3bVar.setMenuGlassColorProvider(che.m(z6cVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(jo0Var3, mo0Var);
        if (jb5Var5 != null && jb5Var4 != null) {
            gb5 gb5Var = new gb5(jb5Var5, jb5Var4);
            jo0 jo0Var5 = new jo0(gb5Var, jb5Var4, fb5Var);
            jo0Var5.k = true;
            int M12 = cn.M(48.0f);
            jo0Var5.d = M12;
            jo0Var5.e = M12;
            jo0Var5.j = this.e;
            v3bVar.E0 = jo0Var5;
            v3bVar.F0 = gb5Var;
        }
        or9Var.c(1L, false);
        this.e.i(this.d);
        ia5 ia5Var2 = this.e;
        ia5Var2.a = new b32(this, (byte) 8);
        if (x95Var != null) {
            ia5Var2.p = new b32(this, (byte) 9);
            js jsVar2 = ia5Var2.q;
            if (jsVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i = -1;
                obj.b = -1;
                ia5Var2.q = obj;
                jsVar = obj;
            } else {
                i = -1;
                jsVar = jsVar2;
            }
            jsVar.b = i;
        }
    }

    public static void A(p00 p00Var, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = p00Var.A.isEmpty();
            RectF rectF = p00Var.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            p00Var.B = Math.max(p00Var.B, f2);
        }
    }

    public static boolean I(m42 m42Var) {
        if (m42Var != null && m42Var.getImeMode() == 0 && m42Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(m42 m42Var) {
        if (m42Var != null) {
            int i = f8c.b;
            Object tag = m42Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            m42Var.setTag(2131296712, Integer.valueOf(i));
            try {
                f8c.c0(m42Var, true);
                m42Var.i();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public static float j1(m42 m42Var) {
        if (m42Var != null && !m42Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !lvc.D(user) && !lvc.v(user) && !lvc.z(user) && !lvc.C(user.id) && !lvc.B(user) && !lvc.u(user) && user.id != 489000 && !cq7.O2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        s42 s42Var = this.g3;
        if (s42Var != null && !this.D2) {
            boolean K = s42Var.K();
            this.D2 = true;
            jn7 jn7Var = new jn7(this, editTextBoldCursor, z, (byte) 12);
            if (K) {
                j = 200;
            } else {
                j = 0;
            }
            cn.h3(jn7Var, j);
        }
    }

    public final void B(m42 m42Var) {
        float j1 = j1(m42Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new c32(this, (byte) 2));
        ofFloat.addListener(new i00(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k93.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int o0 = o0();
            d7c.B1(o0, drawable);
            this.i4 = o0;
            M(o0);
            E(true);
            this.d.invalidate();
        }
    }

    public final void C() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.K1.c(i0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                break;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.x();
            }
            i++;
        }
        int i2 = this.Q2;
        v28.f(i2).n(this, v28.V0);
        v28.f(i2).n(this, v28.f5);
        v28.f(i2).n(this, v28.o5);
        v28.f(i2).n(this, v28.H1);
        this.Z0 = true;
        v32 v32Var = this.Q1;
        if (v32Var != null) {
            v32Var.q();
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            y32Var.q();
        }
    }

    public final void D(p00 p00Var) {
        int i;
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.setTranslationY(p00Var.D - p00Var.f);
            View backButton = v3bVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = p00Var.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (p00Var.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (p00Var.l < 0.5f) {
                z = true;
            }
            v3bVar.setForceSkipTouches(z);
            if (v3bVar.getDoneButton() != null) {
                v3bVar.b0(1.0f - p00Var.l, l0() - cn.M(7.0f), cn.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (!this.Q && this.d != null && this.K1 != null) {
            M0();
        }
    }

    public final void E(boolean z) {
        m42 m42Var;
        m42 m42Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        t92 t92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            u3b u3bVar = v3bVar.c;
            s72 s72Var = this.l2;
            if (s72Var != null && (m42Var = this.K1) != null) {
                m42 m42Var3 = this.L1;
                if (m42Var3 != null && s72Var.d == 0.0f) {
                    m42Var2 = m42Var3;
                } else {
                    m42Var2 = m42Var;
                }
                t42 headerSpec = m42Var2.getHeaderSpec();
                m42 m42Var4 = this.m4;
                boolean z5 = true;
                if (m42Var2 != m42Var4 && (m42Var4 == null || (t92Var = this.z1) == null || ((m42Var2 != (chatAttachAlertPhotoLayout = this.s1) || m42Var4 != t92Var) && (m42Var2 != t92Var || m42Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (s72Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !m42Var2.a0())) {
                    W0(false, z);
                    if (this.j4 > 0.0f) {
                        return;
                    }
                }
                m42 m42Var5 = this.m4;
                if (m42Var5 != m42Var2) {
                    this.m4 = m42Var2;
                    if (m42Var5 != null) {
                        m42Var5.B(false);
                    }
                    m42Var2.B(true);
                }
                if (s72Var.d >= 0.5f) {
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
                if (!TextUtils.equals(charSequence, this.n4)) {
                    this.n4 = charSequence;
                    if (z && v3bVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!v3bVar.O()) {
                            v3bVar.setTitle(charSequence);
                            v3bVar.f0(b, u3bVar.h);
                        } else {
                            u3bVar.n = b;
                            u3bVar.f(charSequence, z6, 150L, k93.h);
                            u3bVar.a(0);
                        }
                        this.p4 = b;
                    } else {
                        v3bVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.o4 || b != this.p4) {
                    this.o4 = runnable2;
                    this.p4 = b;
                    v3bVar.f0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231249;
                }
                int i2 = this.q4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        v3bVar.setBackButtonImageAnimated(i);
                    } else {
                        v3bVar.setBackButtonImage(i);
                    }
                    this.q4 = i;
                }
                this.o2.Y(headerSpec.g, z);
                this.p2.Y(headerSpec.h, z);
                this.q2.Y(false, z);
                this.r2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (v3bVar.getDoneButton() == null) {
                        v3bVar.E(40, uo6.M0(2131751676, null), x3b.b, w3b.b);
                        v3bVar.b0(1.0f - this.i3.l, l0() - cn.M(7.0f), cn.M(7.0f));
                    }
                    v3bVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    y3b y3bVar = v3bVar.n;
                    if (y3bVar != null) {
                        v3bVar.removeView(y3bVar);
                        v3bVar.n = null;
                        v3bVar.t();
                        v3bVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !m42Var2.a0()) {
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
            r = lvc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = uo6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = uo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = uo6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new eg(this, tL_attachMenuBot, user, (byte) 20));
        k09.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F(int i) {
        int i2;
        int i3;
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            u42 u42Var = this.r3;
            if (i == u42Var.a && round == u42Var.b) {
                return;
            }
            for (View view : f0) {
                s32 s32Var = this.E2;
                if (view == s32Var) {
                    i2 = u42Var.b;
                } else {
                    i2 = u42Var.a;
                }
                if (view == s32Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            u42Var.a = i;
            u42Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i < m42VarArr.length) {
                m42 m42Var = m42VarArr[i];
                if (m42Var != null) {
                    m42Var.L();
                }
                i++;
            } else {
                this.j3 = true;
                return;
            }
        }
    }

    public final void G() {
        boolean z = false;
        cn.s3(this, 0, false, null);
        if (cn.B(o0()) > 0.721d) {
            z = true;
        }
        cn.m3(this, z);
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                break;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.K();
        }
        r42 r42Var = this.H2;
        if (r42Var != null) {
            r42Var.f();
        }
    }

    public final void H() {
        m42 m42Var;
        oa5 oa5Var;
        v82 v82Var;
        int i;
        p00 p00Var = this.i3;
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.setRowHeight(p00Var.C);
        }
        q32 q32Var = this.h1;
        if (q32Var != null && (oa5Var = this.f1) != null) {
            int left = q32Var.getLeft();
            int top = q32Var.getTop();
            Rect rect = this.i1;
            rect.set(p00Var.h, (int) Math.max(p00Var.u, 0.0f), p00Var.i, (int) Math.ceil(p00Var.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            oa5Var.setBounds(rect);
            oa5Var.setAlpha((int) (p00Var.F * 255.0f));
            rect.set(p00Var.h, (int) Math.floor(p00Var.G), p00Var.i, p00Var.e);
            rect.offset(i2, i3);
            oa5 oa5Var2 = this.g1;
            oa5Var2.setBounds(rect);
            oa5Var2.setAlpha((int) (p00Var.H * 255.0f));
            q32Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (v82Var = chatAttachAlertPhotoLayout.T) != null && v82Var.getFastScroll() != null && v82Var.getFastScroll().l0 != (i = ((int) (p00Var.E - p00Var.f)) + chatAttachAlertPhotoLayout.S1)) {
                v82Var.getFastScroll().l0 = i;
                if (v82Var.h1 != null && v82Var.getMeasuredHeight() != 0) {
                    v82Var.r1();
                    v82Var.q1(v82Var.getTop());
                    v82Var.h1.invalidate();
                }
            }
        }
        D(p00Var);
        r32 r32Var = this.a2;
        if (r32Var != null && r32Var.getVisibility() == 0) {
            u1();
        }
        if (p00Var.m && this.L1 != null) {
            m42 m42Var2 = this.K1;
            float f = p00Var.u - p00Var.q;
            if (m42Var2.getTranslationY() != f) {
                m42Var2.setTranslationY(f);
                m42Var2.u();
            }
            m42 m42Var3 = this.L1;
            float f2 = p00Var.u - p00Var.k[1];
            if (m42Var3.getTranslationY() != f2) {
                m42Var3.setTranslationY(f2);
                m42Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                m42Var = this.K1;
            } else {
                m42Var = this.L1;
            }
            if (m42Var != null) {
                m42Var.R(p00Var);
            }
        }
        this.d.invalidate();
    }

    public final void H0() {
        h01 h01Var;
        qh7 qh7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (qh7Var != null && qh7Var.D5() && !fh2.z(i, 24, qh7.E0(this.O2.k)) && (eVar instanceof wx1)) {
            wx1 wx1Var = (wx1) eVar;
            fk7 fk7Var = wx1Var.C5;
            if (fk7Var == null) {
                fk7Var = fk7.b(this.O2.k.suggested_post);
            }
            if (!zfb.R(i, fk7Var.a)) {
                wx1Var.Ic(fk7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            cn.D3(this.D0);
            cn.D3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!cq7.w1(i).S3() && cq7.w1(i).r4.w1.f() > this.P0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.O2 == null && (eVar instanceof wx1)) {
            wx1 wx1Var2 = (wx1) eVar;
            if (wx1Var2.c8()) {
                wvd I = el.I(getContext(), wx1Var2.a(), new b32(this, (byte) 13), this.a);
                if (I != null) {
                    h01Var = (h01) I.b;
                } else {
                    h01Var = null;
                }
                this.q1 = h01Var;
                return;
            }
        }
        m42 m42Var = this.K1;
        if (m42Var != this.s1 && m42Var != this.z1) {
            if (!m42Var.W(true, 0, 0, this.Z1, w0())) {
                this.I4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.Z1, w0());
    }

    public final void I0(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !K()) {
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
        } else if (i == 6 && cn.L1(eVar)) {
            if (this.x1 == null) {
                f82 f82Var = new f82(this, getContext(), this.a, (this.L0 || this.Y2) ? false : false);
                this.x1 = f82Var;
                this.I1[5] = f82Var;
                d82 d82Var = this.y4;
                if (d82Var != null) {
                    f82Var.setDelegate(d82Var);
                } else if (eVar instanceof wx1) {
                    f82Var.setDelegate(new b32(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final void J() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        z6c z6cVar = this.a;
        if (!z2 && z) {
            pb2 pb2Var = new pb2(3, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            i52 i52Var = new i52(this, z6cVar, getContext());
            this.u1 = i52Var;
            this.I1[3] = i52Var;
            i52Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new b32(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            TLRPC.Chat chat = ((wx1) eVar).e;
            i52 i52Var2 = this.u1;
            if ((chat == null || fh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            i52Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K() {
        e eVar = this.n1;
        if ((eVar instanceof wx1) && ((wx1) eVar).b5()) {
            return true;
        }
        return false;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.X2;
        z6c z6cVar = this.a;
        if (!z2) {
            pb2 pb2Var = new pb2(5, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        if (this.t1 == null) {
            l62 l62Var = new l62(this, z6cVar, getContext());
            this.t1 = l62Var;
            this.I1[2] = l62Var;
            l62Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new f42(this));
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            TLRPC.Chat chat = ((wx1) eVar).e;
            l62 l62Var2 = this.t1;
            if (chat != null && !fh2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            l62Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            return ChatActivityEnterView.O(this.Q2, ((wx1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.R2;
        z6c z6cVar = this.a;
        if (!z2 && z) {
            pb2 pb2Var = new pb2(4, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            if (this.R0) {
                i = 2;
            } else {
                i = 0;
            }
            e72 e72Var = new e72(i, this, z6cVar, getContext());
            this.y1 = e72Var;
            this.I1[4] = e72Var;
            e72Var.setDelegate(new g42(this));
        }
        int i2 = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof wx1) {
                TLRPC.Chat chat = ((wx1) eVar).e;
                e72 e72Var2 = this.y1;
                if ((chat == null || fh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i2 = -1;
                }
                e72Var2.setMaxSelectedFiles(i2);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                e72 e72Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                e72Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        e72 e72Var4 = this.y1;
        e72Var4.u0 = this.R0;
        if (z) {
            d1(e72Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            m42 m42Var = this.L1;
            if (m42Var == null) {
                m42Var = this.K1;
            }
            if ((m42Var instanceof s52) && (customActionBarColorKey = ((s52) m42Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = d7c.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        fb5 fb5Var = this.M4;
        if (fb5Var.b != i) {
            fb5Var.a(i);
            o1();
            q32 q32Var = this.h1;
            if (q32Var != null) {
                q32Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && q0() > this.W.e && !this.V0 && this.L1 == null && I(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int n0 = n0(this.K1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                this.K1.getKeyboardList().D0(currentItemTop - n0, 250, k93.h);
            }
        }
    }

    public final void N() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        t32 t32Var = this.F2;
        if (t32Var == null) {
            return;
        }
        int childCount = t32Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            t32Var.getChildAt(i9);
        }
        boolean z2 = this.k3;
        if (z2) {
            i = d7c.Qg;
        } else {
            i = d7c.d5;
        }
        zz0 zz0Var = this.y2;
        z6c z6cVar = this.a;
        f8c.X(zz0Var, i, z6cVar);
        if (z2) {
            i2 = d7c.Qg;
        } else {
            i2 = d7c.d5;
        }
        int u0 = d7c.u0(i2, z6cVar);
        if (this.a4 && u0 == this.Z3) {
            z = false;
        } else {
            z = true;
        }
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z) {
            t7Var.setIconColor(u0);
        }
        Drawable background = t7Var.getBackground();
        if (z2) {
            i3 = d7c.Rg;
        } else {
            i3 = d7c.C5;
        }
        d7c.B1(d7c.u0(i3, z6cVar), background);
        int i10 = d7c.y8;
        t7Var.O(d7c.u0(i10, z6cVar), false);
        t7Var.O(d7c.u0(i10, z6cVar), true);
        t7Var.I(d7c.u0(d7c.A8, z6cVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z) {
                t7Var3.setIconColor(u0);
            }
            Drawable background2 = t7Var3.getBackground();
            if (z2) {
                i7 = d7c.Rg;
            } else {
                i7 = d7c.C5;
            }
            d7c.B1(d7c.u0(i7, z6cVar), background2);
        }
        v32 v32Var = this.Q1;
        z6c z6cVar2 = v32Var.P;
        y04 y04Var = v32Var.a;
        int i11 = v32Var.O;
        if (i11 == 0) {
            y04Var.setHintTextColor(d7c.u0(d7c.B6, z6cVar2));
            int i12 = d7c.A6;
            y04Var.setCursorColor(d7c.u0(i12, z6cVar2));
            y04Var.setTextColor(d7c.u0(i12, z6cVar2));
        } else if (i11 != 2 && i11 != 3) {
            y04Var.setHintTextColor(d7c.u0(d7c.n5, z6cVar2));
            y04Var.setTextColor(d7c.u0(d7c.d5, z6cVar2));
        } else {
            y04Var.setHintTextColor(-1929379841);
            y04Var.setTextColor(-1);
            y04Var.setCursorColor(-1);
            y04Var.setHandlesColor(-1);
            y04Var.setHighlightColor(822083583);
            y04Var.H = -1;
        }
        v32Var.c.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.Ie, z6cVar2), PorterDuff.Mode.MULTIPLY));
        z04 z04Var = v32Var.d;
        if (z04Var != null) {
            z04Var.updateColors();
        }
        f8c.l(t32Var, 21, d7c.u5, z6cVar);
        if (z2) {
            i4 = d7c.Qg;
        } else {
            i4 = d7c.d5;
        }
        a aVar = this.j2;
        f8c.l(aVar, 1, i4, z6cVar);
        if (z2) {
            i5 = d7c.Rg;
        } else {
            i5 = d7c.C5;
        }
        f8c.l(aVar, 3, i5, z6cVar);
        if (z2) {
            i6 = d7c.Qg;
        } else {
            i6 = d7c.d5;
        }
        f8c.l(aVar, 5, i6, z6cVar);
        v1();
        int o0 = o0();
        d7c.B1(o0, this.r);
        this.i4 = o0;
        M(o0);
        this.d.invalidate();
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i8 < m42VarArr.length) {
                m42 m42Var = m42VarArr[i8];
                if (m42Var != null) {
                    m42Var.i();
                }
                i8++;
            } else {
                G();
                return;
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = cn.M(configuration.screenWidthDp);
            i2 = cn.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= cn.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return cn.M(f);
    }

    public final void O(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.O(boolean):void");
    }

    public final void P() {
        float f;
        float f2 = this.y0.e;
        float f3 = this.z0.e;
        float a = e9f.a(this.A0.e);
        if (this.Y2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        uy4.d(this.R1, bxb.C(f2, f3, a, f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        h42 h42Var = this.d;
        if (h42Var != null) {
            h42Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof h8b) {
                ((h8b) obj).d();
            }
        }
        J();
        m42 m42Var = this.m4;
        this.m4 = null;
        if (m42Var != null) {
            m42Var.B(false);
        }
        R();
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.y(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            s52 s52Var = (s52) longSparseArray.valueAt(i);
            if (s52Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(s52Var)) {
                    arrayList.add(s52Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i2 >= m42VarArr.length) {
                break;
            }
            m42 m42Var2 = m42VarArr[i2];
            if (m42Var2 != null) {
                m42Var2.x();
                this.d.removeView(m42VarArr[i2]);
                m42VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = b3d.a;
                r2d.c(fragmentView);
            }
        }
    }

    public final void Q() {
        a42 a42Var = this.U1;
        s32 s32Var = this.T1;
        r32 r32Var = this.a2;
        if (r32Var != null && r32Var.getVisibility() == 0 && r32Var.getAlpha() != 0.0f) {
            float f = this.v0.e;
            float abs = Math.abs(cn.V1(-1.0f, 1.0f, f));
            a42Var.setAlpha(abs * abs * abs * abs);
            s32Var.setTranslationY(cn.V1(0.0f, ((r32Var.getTranslationY() + r32Var.getTop()) - s32Var.getTop()) + cn.M(8.0f), k93.j.getInterpolation(f)));
            return;
        }
        s32Var.setTranslationY(0.0f);
        a42Var.setAlpha(1.0f);
    }

    public final void Q0() {
        h42 h42Var;
        J();
        this.O3 = false;
        if (f0() != null) {
            F(0);
        }
        u42 u42Var = this.r3;
        u42Var.a = 0;
        u42Var.b = 0;
        u42Var.c = 0;
        u42Var.d = 0;
        u42Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        m42 m42Var = this.x3;
        if (m42Var != null) {
            this.x3 = null;
            m42Var.H();
        }
        this.y3 = false;
        m42 m42Var2 = this.K1;
        if (m42Var2 != null) {
            m42Var2.F();
        }
        m42 m42Var3 = this.L1;
        if (m42Var3 != null && m42Var3 != this.K1) {
            m42Var3.F();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (h42Var = this.d) != null) {
            h42Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        v32 v32Var = this.Q1;
        if (v32Var != null && this.J4 != null) {
            l1();
        }
        if (v32Var != null) {
            v32Var.s(false);
            v32Var.e();
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            y32Var.s(false);
            y32Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        v3b v3bVar = this.k2;
        if (v3bVar != null && v3bVar.Q) {
            v3bVar.z(true);
        }
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            wx1 wx1Var = (wx1) eVar;
            TLRPC.Chat chat = wx1Var.e;
            if (wx1Var.j() != null || ((fh2.T(chat) && chat.megagroup) || !fh2.T(chat))) {
                SharedPreferences.Editor edit = cq7.w1(this.Q2).c4.edit();
                edit.putBoolean("silent_" + wx1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (L(i0().getText())) {
            return true;
        }
        C();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.I0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        m42 m42Var = this.K1;
        if (m42Var != null) {
            i3 = m42Var.getSelectedItemsCount();
        }
        return el.Y(this.Q2, j0, e0() + i3, new cxc() {
            @Override
            public final void a(Object obj) {
                y42 y42Var = y42.this;
                y42Var.P2 = true;
                y42Var.g3.I0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        boolean z2;
        int i2;
        ?? r17;
        float f4;
        r32 r32Var;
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
        u32 u32Var;
        if (this.d != null && this.K1 != null && !this.f4) {
            p00 p00Var = this.i3;
            p00Var.K = 0;
            RectF rectF = p00Var.A;
            RectF rectF2 = p00Var.y;
            int[] iArr = p00Var.b;
            float[] fArr = p00Var.k;
            p00Var.C = N0();
            l00 l00Var = this.b;
            p00Var.a(l00Var.getWidth());
            p00Var.c = l00Var.getHeight();
            p00Var.d = this.d.getWidth();
            p00Var.e = this.d.getHeight();
            boolean z4 = this.o1;
            if (z4) {
                i = 0;
            } else {
                i = this.W.c;
            }
            p00Var.f = i;
            p00Var.g = this.W.e;
            int i3 = this.w;
            p00Var.h = i3;
            p00Var.i = this.d.getWidth() - i3;
            p00Var.j = p0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (p00Var.f + iArr[i4]) - p00Var.j;
            }
            m42 m42Var = this.L1;
            if (m42Var != null && ((this.K1 instanceof t92) || (m42Var instanceof t92))) {
                z = true;
            } else {
                z = false;
            }
            p00Var.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.l1;
            } else {
                f = 0.0f;
            }
            p00Var.s = f;
            s72 s72Var = this.l2;
            if (s72Var != null) {
                f2 = s72Var.d;
            } else {
                f2 = 0.0f;
            }
            p00Var.l = f2;
            p00Var.a(this.j4);
            if (p00Var.m) {
                float f13 = p00Var.p;
                f3 = (cn.M(78.0f) * p00Var.o) + pl4.z(fArr[1], f13, p00Var.n, f13);
            } else if (p00Var.r) {
                float f14 = fArr[0];
                f3 = pl4.z(fArr[1], f14, p00Var.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = p00Var.l;
            p00Var.u = pl4.z(0.0f, max, f15, max) - p00Var.t;
            p00Var.v = 1.0f - f15;
            int i5 = this.i4;
            p00Var.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            p00Var.x = z2;
            int M2 = cn.M(7.0f);
            rectF2.setEmpty();
            p00Var.z = 0.0f;
            r32 r32Var2 = this.a2;
            if (r32Var2 != null && r32Var2.getVisibility() == 0 && r32Var2.getAlpha() > 0.0f) {
                float r0 = r0(p00Var) + r32Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(r32Var2.getX() + f16, r0 + f16, (r32Var2.getX() + r32Var2.getWidth()) - f16, (r0 + r32Var2.getHeight()) - f16);
                p00Var.z = r32Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            p00Var.B = 0.0f;
            s32 s32Var = this.E2;
            if (s32Var != null) {
                r32Var = r32Var2;
                A(p00Var, s32Var, s32Var.getY(), M2, M2, s32Var.getAlpha());
            } else {
                r32Var = r32Var2;
            }
            s32 s32Var2 = this.P1;
            if (s32Var2 != null && (u32Var = this.O1) != null && u32Var.getAlpha() > 0.0f) {
                A(p00Var, s32Var2, s32Var2.getY(), M2 + u32Var.getTop() + ((int) this.c3), 0, s32Var2.getAlpha() * u32Var.getAlpha());
            }
            s32 s32Var3 = this.T1;
            if (s32Var3 != null) {
                if (r32Var != null && r32Var.getVisibility() == 0 && r32Var.getAlpha() != 0.0f) {
                    f11 = this.v0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(p00Var, s32Var3, s32Var3.getTop(), 0, 0, (f4 - f11) * s32Var3.getAlpha());
                }
            }
            kp kpVar = this.L2;
            if (kpVar != null) {
                int i6 = i2;
                A(p00Var, kpVar, kpVar.getY(), i6 == 1 ? 1 : 0, i2, kpVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            p00Var.a((int) this.d0);
            p00Var.D = Math.max(p00Var.f, p00Var.u - cn.M(f4));
            m42 m42Var2 = this.L1;
            if (m42Var2 == null || s72Var == null || s72Var.d != 0.0f) {
                m42Var2 = this.K1;
            }
            if (this.K1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            m42 m42Var3 = this.L1;
            if (m42Var3 != null) {
                if (p00Var.m) {
                    f9 = p00Var.n;
                } else if (p00Var.r) {
                    f9 = p00Var.s;
                } else {
                    f9 = f4;
                }
                if (m42Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = pl4.z(f10, f5, f9, f5);
            }
            float M3 = cn.M(6.0f) + N0() + p00Var.f;
            if (!rectF2.isEmpty()) {
                M3 = pl4.z(rectF2.bottom + cn.M(5.33f), M3, p00Var.z, M3);
            }
            p00Var.E = M3;
            if (!m42Var2.l() && s72Var != null && s72Var.h && s72Var.g) {
                f6 = s72Var.d;
            } else {
                f6 = 0.0f;
            }
            p00Var.F = f6;
            if (rectF.isEmpty()) {
                M = p00Var.e;
            } else {
                M = rectF.top - cn.M(9.0f);
            }
            p00Var.G = M;
            p00Var.H = p00Var.B * f5;
            m42 m42Var4 = this.K1;
            m42 m42Var5 = this.L1;
            p00Var.a(iArr[r5]);
            p00Var.a(iArr[r17]);
            p00Var.a(p00Var.c);
            p00Var.a(p00Var.d);
            p00Var.a(p00Var.e);
            p00Var.a(p00Var.f);
            p00Var.a(p00Var.g);
            p00Var.a(p00Var.h);
            p00Var.a(p00Var.i);
            p00Var.a(p00Var.j);
            p00Var.a(fArr[r5]);
            p00Var.a(fArr[r17]);
            p00Var.a(p00Var.l);
            if (p00Var.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            p00Var.a(f7);
            p00Var.a(p00Var.n);
            p00Var.a(p00Var.o);
            p00Var.a(p00Var.p);
            p00Var.a(p00Var.q);
            if (p00Var.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            p00Var.a(f8);
            p00Var.a(p00Var.s);
            p00Var.a(p00Var.t);
            p00Var.a(p00Var.u);
            p00Var.a(p00Var.v);
            p00Var.a(p00Var.w >>> 16);
            p00Var.a(p00Var.w & 65535);
            if (p00Var.x) {
                f12 = f4;
            }
            p00Var.a(f12);
            p00Var.a(rectF2.left);
            p00Var.a(rectF2.top);
            p00Var.a(rectF2.right);
            p00Var.a(rectF2.bottom);
            p00Var.a(p00Var.z);
            p00Var.a(rectF.left);
            p00Var.a(rectF.top);
            p00Var.a(rectF.right);
            p00Var.a(rectF.bottom);
            p00Var.a(p00Var.B);
            p00Var.a(p00Var.C);
            p00Var.a(p00Var.D);
            p00Var.a(p00Var.E);
            p00Var.a(p00Var.F);
            p00Var.a(p00Var.G);
            p00Var.a(p00Var.H);
            if (m42Var4 == p00Var.M && m42Var5 == p00Var.N && p00Var.K == p00Var.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= p00Var.K) {
                        break;
                    } else if (Float.compare(p00Var.I[i7], p00Var.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = p00Var.J;
            p00Var.J = p00Var.I;
            p00Var.I = fArr2;
            p00Var.L = p00Var.K;
            p00Var.M = m42Var4;
            p00Var.N = m42Var5;
            if (z3) {
                p00Var.a++;
                this.f4 = r17;
                try {
                    H();
                } finally {
                    this.f4 = r5;
                }
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        tn1 tn1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(tn1Var);
            this.S3 = null;
        }
        if (z && (eVar = this.n1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.S3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(tn1Var);
        }
    }

    public final void T() {
        ne1 ne1Var = new ne1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = ne1Var;
        ne1Var.p(new ob5(this));
        h42 h42Var = this.d;
        h42Var.addView(this.J4, h42Var.indexOfChild(this.P1), eff.e(-1, -1, 83));
        ne1 ne1Var2 = this.J4;
        ne1Var2.getAdapter().c = false;
        ne1Var2.getAdapter().d = false;
        ne1Var2.getAdapter().e = false;
        e eVar = this.n1;
        boolean z = true;
        if (eVar instanceof wx1) {
            ne1Var2.getAdapter().q0 = false;
            wx1 wx1Var = (wx1) eVar;
            ne7 adapter = ne1Var2.getAdapter();
            wx1Var.j();
            TLRPC.Chat chat = wx1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            ne1Var2.getAdapter().V(wx1Var.x8);
            ne7 adapter2 = ne1Var2.getAdapter();
            if (wx1Var.e == null) {
                z = false;
            }
            adapter2.i0 = z;
        } else {
            ne1Var2.getAdapter().q0 = true;
            ne1Var2.getAdapter().V(null);
            ne1Var2.getAdapter().i0 = false;
        }
        ne1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.v0.a(z, z2);
        e14 i0 = i0();
        this.k1 = z;
        e14 i02 = i0();
        int i2 = 0;
        if (this.P1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        m42 m42Var = this.K1;
        if (m42Var != this.s1 && m42Var != this.z1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.k1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        r32 r32Var = this.a2;
        float f3 = 1.0f;
        u32 u32Var = this.O1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            r32Var.setVisibility(i3);
            ViewPropertyAnimator animate = r32Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).setUpdateListener(new c32(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final y42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    y42 y42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                y42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                y42Var.a2.setVisibility(8);
                            }
                            y42Var.w1();
                            return;
                    }
                }
            }).start();
            u32Var.setVisibility(0);
            ViewPropertyAnimator animate2 = u32Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = u32Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(k93Var).setUpdateListener(new c32(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final y42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    y42 y42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                y42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                y42Var.a2.setVisibility(8);
                            }
                            y42Var.w1();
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
            r32Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            r32Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            u32Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = u32Var.getMeasuredHeight();
            }
            u32Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            u32Var.setVisibility(i2);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(co.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        cn.g3(new tt0(this, (byte) 1));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s52 s52Var = (s52) arrayList.get(size);
            if ((s52Var != this.K1 || this.Q) && s52Var != this.L1) {
                arrayList.remove(size);
                s52Var.x();
                ViewParent parent = s52Var.getParent();
                h42 h42Var = this.d;
                if (parent == h42Var) {
                    h42Var.removeView(s52Var);
                }
            }
        }
    }

    public final void U0(int i, qh7 qh7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (qh7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.p0();
        }
        if (this.O2 == qh7Var && this.N2 == i) {
            return;
        }
        this.O2 = qh7Var;
        if (qh7Var != null && qh7Var.J2()) {
            if (this.O2.U3()) {
                i = 2;
            } else if (this.O2.g3()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    public final void V(boolean z) {
        this.I4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        r72 r72Var = this.F1;
        if (r72Var != null) {
            r72Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W() {
        ef efVar = this.H4;
        if (efVar != null) {
            this.H4 = null;
            efVar.dismiss();
        }
        ta2 ta2Var = this.v1;
        if (ta2Var != null) {
            ef efVar2 = ta2Var.A1;
            if (efVar2 != null) {
                ta2Var.A1 = null;
                efVar2.dismiss();
            }
            d71 d71Var = ta2Var.z1;
            if (d71Var != null && d71Var.isShowing()) {
                d71Var.W();
                d71Var.C0();
            }
        }
        ta2 ta2Var2 = this.w1;
        if (ta2Var2 != null) {
            ef efVar3 = ta2Var2.A1;
            if (efVar3 != null) {
                ta2Var2.A1 = null;
                efVar3.dismiss();
            }
            d71 d71Var2 = ta2Var2.z1;
            if (d71Var2 != null && d71Var2.isShowing()) {
                d71Var2.W();
                d71Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0() && PhotoViewer.r0().e2 == this) {
            PhotoViewer.r0().C(false, true);
        }
        r02 r02Var = this.p1;
        if (r02Var != null) {
            this.p1 = null;
            r02Var.f(false);
        }
        h01 h01Var = this.q1;
        if (h01Var != null) {
            this.q1 = null;
            if (h01Var.isShowing()) {
                h01Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.q0(false);
        }
        v32 v32Var = this.Q1;
        if (v32Var != null) {
            cn.x1(v32Var.getEditText());
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            cn.x1(y32Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                cn.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        boolean z3;
        h42 h42Var;
        float f;
        ep0 ep0Var = this.k4;
        if (ep0Var.f == z) {
            gg4 gg4Var = ep0Var.h;
            if (gg4Var != null && gg4Var.h) {
                return;
            }
            float f2 = ep0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (h42Var = this.d) != null && h42Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l4 = !z3;
        try {
            ep0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X(int i) {
        int i2;
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            h42 h42Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (h42Var != null) {
                i2 = h42Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(h42Var, property, cn.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, up.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(k93.g);
            this.y.addListener(new i00(this, (byte) 0));
            v28.e().k(v28.l1, 512);
            this.y.start();
        }
        this.K1.z(i);
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(m42 m42Var) {
        t92 t92Var = this.z1;
        if (m42Var == t92Var) {
            t92Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = t92Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                t92Var.g0 = null;
            }
            t92Var.R.setAlpha(0.0f);
            t92Var.b0 = null;
            s92 s92Var = t92Var.P;
            ArrayList arrayList = s92Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((r92) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    q92 q92Var = (q92) arrayList2.get(i2);
                    y7b y7bVar = q92Var.s;
                    if (y7bVar != null) {
                        y7bVar.b(q92Var.O.z);
                        q92Var.s = null;
                    }
                }
            }
            arrayList.clear();
            s92Var.c.clear();
            s92Var.h = new ArrayList();
            s92Var.d = new HashMap();
            s92Var.requestLayout();
            t92Var.f0();
        }
        m42Var.setVisibility(8);
        if (m42Var != this.s1) {
            ViewParent parent = m42Var.getParent();
            h42 h42Var = this.d;
            if (parent == h42Var) {
                h42Var.removeView(m42Var);
            }
        }
        m42Var.C();
    }

    public final void Y0(String str) {
        boolean z = true;
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            y42 y42Var = chatAttachAlertPhotoLayout.d;
            if (y42Var.c2 == 0 || y42Var.J0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.E1 = z;
        }
    }

    public final void Z(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            this.y2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.K1.K();
        if (this.k2 != null) {
            m0();
        }
        cn.k2(uo6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.T2 && !this.S2) {
            K();
        }
    }

    public final void a0(c cVar) {
        String M0 = uo6.M0(2131752045, null);
        zz0 zz0Var = this.y2;
        zz0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = cVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            zz0Var.setTranslationY(-cn.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void a1(long r19, java.lang.String r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(t42 t42Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (this.c2 == 0 && !this.f2 && !this.J0 && !this.R0) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        if (z) {
            t42Var.c = uo6.M0(2131753911, null);
            t42Var.d = new tt0(this, (byte) 2);
            t42Var.e = (byte) 3;
        } else if (this.A2 || z2) {
            zz0 zz0Var = this.y2;
            if (zz0Var != null) {
                charSequence = zz0Var.getText();
            }
            t42Var.c = charSequence;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z2) {
                t42Var.d = new tt0(this, (byte) 3);
                t42Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (!z && chatAttachAlertPhotoLayout != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((z3 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z3 && !this.J0 && !this.f2 && ((this.c2 != 0 || !this.A2) && (this.S2 || this.T2)))) {
            z4 = true;
        } else {
            z4 = false;
        }
        t42Var.g = z4;
        if (z3 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z5 = true;
                t42Var.h = z5;
                if (z3 || !this.K0 || this.z2 == null) {
                    z6 = false;
                }
                t42Var.i = z6;
            }
        }
        z5 = false;
        t42Var.h = z5;
        if (z3) {
        }
        z6 = false;
        t42Var.i = z6;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof wx1) && fh2.V(((wx1) eVar).e)) {
            new b61(this.B2, this.a).f(cq7.w1(this.Q2).r4.w1.f(), new a12(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            h8b h8bVar = this.U3;
            if (h8bVar != null) {
                h8bVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0() {
        m42 m42Var;
        if (this.H == 1) {
            p00 p00Var = this.i3;
            float f = p00Var.t;
            h8b h8bVar = this.U3;
            if (h8bVar != null) {
                this.U3 = null;
                h8bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            e42 e42Var = this.T3;
            e42Var.getClass();
            e42Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            hr1 hr1Var = this.W3;
            this.W3 = null;
            if (hr1Var != null) {
                hr1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (m42Var = this.K1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new gm(this, m42Var, (byte) 7));
                ofFloat.addListener(new v5(this, m42Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(k93.f);
                this.X3 = ofFloat;
                ofFloat.start();
                return;
            }
            p00Var.t = 0.0f;
            m42 m42Var2 = this.K1;
            if (m42Var2 != null) {
                m42Var2.setTranslationY(0.0f);
            }
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        v32 v32Var;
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
        m42 m42Var;
        float f10;
        float M;
        long Q1;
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
        this.w0.a(z, true);
        s32 s32Var = this.P1;
        if (s32Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        s32Var.setTag(num);
        v32 v32Var2 = this.Q1;
        if (v32Var2.getEditText().isFocused()) {
            j(v32Var2.getEditText());
        }
        v32Var2.m(true);
        this.b2.m(true);
        s72 s72Var = this.l2;
        s32 s32Var2 = this.E2;
        s32 s32Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                s32Var.setVisibility(0);
            }
            s32Var3.setVisibility(0);
        } else if (this.e2 && !s72Var.f) {
            s32Var2.setVisibility(0);
        }
        m42 m42Var2 = this.K1;
        if ((m42Var2 == this.s1 || m42Var2 == this.z1) && this.k1) {
            z4 = true;
        } else {
            z4 = false;
        }
        r32 r32Var = this.a2;
        u32 u32Var = this.O1;
        a42 a42Var = this.U1;
        float f20 = 1.0f;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z4) {
                r32Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(s32Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u32Var, property, f12));
            if (z && !z4) {
                u32Var.setVisibility(0);
                v32Var = v32Var2;
                arrayList.add(ObjectAnimator.ofFloat(u32Var, View.TRANSLATION_Y, 0.0f));
            } else {
                v32Var = v32Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(r32Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(a42Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(a42Var, property3, f18));
            if (s72Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = cn.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(s32Var, property4, M2));
            } else if (this.e2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = cn.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(s32Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(s32Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new c32(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z4, (byte) 3));
            this.Y1.start();
            i = 0;
        } else {
            v32Var = v32Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            s32Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            u32Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                u32Var.setVisibility(0);
                f3 = 0.0f;
                u32Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            s32Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            s32Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            s32Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            r32Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            r32Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            a42Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            a42Var.setScaleY(f9);
            if (s72Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = cn.M(48.0f);
                }
                s32Var.setTranslationY(M);
            } else if (this.e2 && ((m42Var = this.K1) == null || m42Var.X())) {
                if (z) {
                    f10 = cn.M(84.0f);
                } else {
                    f10 = f3;
                }
                s32Var2.setTranslationY(f10);
            }
            if (!z) {
                s32Var.setVisibility(4);
                s32Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        a42Var.g(i, z2);
        if (this.O2 != null) {
            Q1 = 0;
        } else {
            Q1 = cq7.w1(this.Q2).Q1(j0());
        }
        a42Var.i(e0() + this.K1.getSelectedItemsCount(), Q1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v32Var.getLayoutParams();
        int max = Math.max(cn.M(48.0f), a42Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            v32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        s42 s42Var = this.g3;
        if (s42Var != null && !this.E4) {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            s42Var.u(o1Var);
            return;
        }
        this.F4 = null;
        P0();
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.Q) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                u(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    cn.g3(new a12(this, editTextBoldCursor, (byte) 7));
                }
            } else if (i > 0) {
                cn.h3(new kv1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.D2 = false;
            }
        }
    }

    public final void d1(m42 m42Var) {
        long j = this.i2;
        pb2 pb2Var = this.X0;
        if (m42Var == pb2Var) {
            j = pb2Var.O;
        } else if (m42Var == this.s1) {
            j = 1;
        } else if (m42Var == this.u1) {
            j = 3;
        } else if (m42Var == this.y1) {
            j = 4;
        } else if (m42Var == this.t1) {
            j = 5;
        } else if (m42Var == this.x1) {
            j = 6;
        } else if (m42Var == this.v1) {
            j = 9;
        } else if (m42Var == this.A1) {
            j = 10;
        } else if (m42Var == this.B1) {
            j = 11;
        } else if (m42Var == this.w1) {
            j = 12;
        } else if (m42Var == this.C1) {
            j = 14;
        } else if (m42Var == this.D1) {
            j = 13;
        } else if (m42Var == this.E1) {
            j = 16;
        } else if (m42Var == this.F1) {
            j = 17;
        }
        e1(m42Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.V0 && i != v28.f5 && i != v28.H1) {
            if (i == v28.o5) {
                this.O0 = cq7.w1(yuc.w0).J0();
                return;
            }
            return;
        }
        r42 r42Var = this.H2;
        if (r42Var != null) {
            r42Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        y32 y32Var;
        v32 v32Var;
        if (!this.K1.y() && !this.Q) {
            m42 m42Var = this.K1;
            r72 r72Var = this.F1;
            if (m42Var == r72Var && r72Var != null && !r72Var.c0 && r72Var.d1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.G1 = z;
            if (!z && (v32Var = this.Q1) != null) {
                j(v32Var.getEditText());
            }
            if (!this.G1 && (y32Var = this.b2) != null) {
                j(y32Var.getEditText());
            }
            e eVar = this.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            boolean z2 = this.I4;
            z6c z6cVar = this.a;
            if (!z2 && eVar != null && this.K1.getSelectedItemsCount() > 0 && !this.J0) {
                if (!this.G4) {
                    this.G4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
                    String M0 = uo6.M0(2131751322, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131751323, null);
                    alertDialog$Builder.j(uo6.M0(2131751329, null), new b32(this, (byte) 0));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new b32(this, (byte) 3));
                    efVar.setOnCancelListener(new yu0(this, (byte) 3));
                    efVar.R = new n1(this, (byte) 14);
                    this.H4 = efVar;
                    efVar.show();
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, z6cVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                m42[] m42VarArr = this.I1;
                if (i >= m42VarArr.length) {
                    break;
                }
                m42 m42Var2 = m42VarArr[i];
                if (m42Var2 != null && this.K1 != m42Var2) {
                    m42Var2.y();
                }
                i++;
            }
            cn.s3(this, mr2.p(d7c.u0(d7c.U6, z6cVar), 0), true, new b32(this, (byte) 14));
            if (eVar != null) {
                cn.p3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
        }
    }

    public final int e0() {
        uh7 uh7Var;
        sh7 sh7Var;
        e eVar = this.n1;
        if (!(eVar instanceof wx1) || (uh7Var = ((wx1) eVar).B5) == null || (sh7Var = uh7Var.b) == null) {
            return 0;
        }
        return sh7Var.g.size();
    }

    public final void e1(m42 m42Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        g92 g92Var;
        g92 g92Var2;
        s52 s52Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        y42 y42Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (y42Var.C2 == null && y42Var.L1 == null && y42Var.Y1 == null) {
            m42 m42Var2 = y42Var.K1;
            if (m42Var2 == m42Var) {
                m42Var2.V();
                return;
            }
            ta2 ta2Var = y42Var.w1;
            e eVar = y42Var.n1;
            if (m42Var == ta2Var && !yuc.h(y42Var.Q2).p()) {
                new a19(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            y42Var.z0.a(z2, z);
            y42Var.B0.c(Long.valueOf(j), z);
            y42Var.K2 = false;
            y42Var.I2 = false;
            y42Var.M2 = 0.0f;
            y42Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = y42Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            s32 s32Var = y42Var.E2;
            s32Var.setAlpha(1.0f);
            s32Var.setTranslationY(y42Var.M2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = y42Var.J1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((s52) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            y42Var.i2 = j;
            t32 t32Var = y42Var.F2;
            int childCount = t32Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = t32Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof o42) {
                    ((o42) childAt).b(true);
                } else if (childAt instanceof n42) {
                    ((n42) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            y42Var.L1 = m42Var;
            v3b v3bVar = y42Var.k2;
            if (v3bVar != null) {
                v3bVar.y(false);
            }
            s72 s72Var = y42Var.l2;
            if (s72Var.d == f3) {
                y42Var.p1(y42Var.L1);
            }
            if (y42Var.L1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (s72Var.g != z3) {
                s72Var.g = z3;
                s72Var.a();
            }
            y42Var.R();
            y42Var.K1.D();
            m42 m42Var3 = y42Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
            if (m42Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            y42Var.L1.T(y42Var.K1);
            y42Var.L1.setVisibility(0);
            y42Var.B(y42Var.L1);
            y42Var.J();
            if (m42Var.getParent() != null) {
                y42Var.d.removeView(y42Var.L1);
            }
            int indexOfChild = y42Var.d.indexOfChild(y42Var.K1);
            if (y42Var.L1.getParent() != y42Var.d) {
                O0(y42Var.L1);
                h42 h42Var = y42Var.d;
                m42 m42Var4 = y42Var.L1;
                if (m42Var4 != y42Var.x1) {
                    indexOfChild++;
                }
                h42Var.addView(m42Var4, indexOfChild, eff.c(-1.0f, -1));
            }
            tt0 tt0Var = new tt0(y42Var, (byte) 7);
            m42 m42Var5 = y42Var.K1;
            boolean z4 = m42Var5 instanceof t92;
            e42 e42Var = y42Var.m1;
            if (!z4 && !(y42Var.L1 instanceof t92)) {
                if (z) {
                    AnimatorSet animatorSet = y42Var.s2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        y42Var.s2 = null;
                    }
                    y42Var.V0 = false;
                    if (s72Var.f) {
                        s72Var.f = false;
                        y42Var.x0.a(false, true);
                        if (y42Var.e2 && y42Var.P1.getTag() == null) {
                            s32Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            cn.p3(y42Var, eVar.isLightStatusBar());
                        }
                    }
                    y42Var.S();
                    p00 p00Var = y42Var.i3;
                    p00Var.p = Math.max(p00Var.k[0], f3);
                    p00Var.q = p00Var.u;
                    p00Var.n = f3;
                    p00Var.o = f3;
                    p00Var.m = true;
                    y42Var.L1.setAlpha(f3);
                    m42 m42Var6 = y42Var.K1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(y42Var.K1, e42Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(s72Var, s72.i, s72Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(k93.f);
                    y42Var = this;
                    animatorSet2.addListener(new d42(y42Var, p00Var, tt0Var, m42Var6, (byte) 0));
                    y42Var.C2 = animatorSet2;
                    m42 m42Var7 = y42Var.K1;
                    e42Var.getClass();
                    e42Var.a(m42Var7, valueOf);
                    animatorSet2.start();
                } else {
                    m42Var5.setAlpha(f3);
                    tt0Var.run();
                    y42Var.u1();
                    y42Var.d.invalidate();
                }
            } else {
                int max = Math.max(y42Var.L1.getWidth(), y42Var.K1.getWidth());
                m42 m42Var8 = y42Var.L1;
                if (m42Var8 instanceof t92) {
                    m42Var8.setTranslationX(max);
                    m42 m42Var9 = y42Var.K1;
                    if ((m42Var9 instanceof ChatAttachAlertPhotoLayout) && (g92Var2 = ((ChatAttachAlertPhotoLayout) m42Var9).h0) != null) {
                        g92Var2.setVisibility(4);
                    }
                } else {
                    y42Var.K1.setTranslationX(-max);
                    m42 m42Var10 = y42Var.L1;
                    if (m42Var10 == chatAttachAlertPhotoLayout && (g92Var = ((ChatAttachAlertPhotoLayout) m42Var10).h0) != null) {
                        g92Var.setVisibility(0);
                    }
                }
                y42Var.L1.setAlpha(1.0f);
                y42Var.K1.setAlpha(1.0f);
                m42 m42Var11 = y42Var.K1;
                if (z) {
                    e42Var.getClass();
                    e42Var.a(m42Var11, valueOf);
                    y42Var.d.getViewTreeObserver().addOnPreDrawListener(new ui1(y42Var, m42Var, tt0Var, (byte) 1));
                } else {
                    m42Var11.E(1.0f);
                    y42Var.L1.E(1.0f);
                    y42Var.K1.u();
                    y42Var.L1.u();
                    y42Var.d.invalidate();
                    m42 m42Var12 = y42Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    e42Var.getClass();
                    e42Var.a(m42Var12, valueOf2);
                    tt0Var.run();
                }
            }
            a aVar = y42Var.j2;
            if (aVar != null) {
                boolean z5 = m42Var instanceof s52;
                if (z5) {
                    s52Var = (s52) m42Var;
                } else {
                    s52Var = null;
                }
                if (s52Var != null && s52Var.l0) {
                    int customActionBarColorKey = s52Var.getCustomActionBarColorKey();
                    z6c z6cVar = y42Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = d7c.u0(customActionBarColorKey, z6cVar);
                    } else {
                        customActionBarBackground = s52Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = s52Var.o0;
                    y42Var.e1 = z6;
                    y42Var.p3 = i7;
                    y42Var.o3 = true;
                    my0 my0Var = new my0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    my0Var.c(my0Var.a, i2, z6cVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    my0Var.c(my0Var.b, i3, z6cVar);
                    aVar.updateColors();
                    my0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (v3bVar != null) {
                        int a = my0Var.a(d7c.A6);
                        v3bVar.setTitleColor(a);
                        i = 0;
                        v3bVar.d0(a, false);
                        v3bVar.c0(my0Var.a(d7c.o8), false);
                        v3bVar.h0();
                    } else {
                        i = 0;
                    }
                    y42Var.M(i7);
                } else {
                    i = 0;
                    if (y42Var.o3) {
                        y42Var.o3 = false;
                        y42Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        y42Var.v1();
                        y42Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = cn.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = cn.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final View[] f0() {
        s32 s32Var;
        s32 s32Var2;
        s32 s32Var3;
        kp kpVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr == null && (s32Var = this.P1) != null && (s32Var2 = this.T1) != null && (s32Var3 = this.E2) != null && (kpVar = this.L2) != null && (radialProgressView = this.J2) != null) {
            View[] viewArr2 = {s32Var, s32Var2, s32Var3, kpVar, radialProgressView};
            this.s3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void f1(boolean z, Boolean bool) {
        y42 y42Var;
        if (this.v1 == null) {
            y42Var = this;
            ta2 ta2Var = new ta2(y42Var, getContext(), false, this.a, bool);
            y42Var.v1 = ta2Var;
            y42Var.I1[1] = ta2Var;
            ta2Var.setDelegate(new b32(y42Var, (byte) 18));
        } else {
            y42Var = this;
        }
        y42Var.e1(y42Var.v1, 9L, z);
    }

    @Override
    public final boolean g(Rect rect) {
        View view;
        e eVar = this.n1;
        if (eVar != null) {
            view = eVar.getFragmentView();
        } else {
            view = null;
        }
        if (view == null || !view.isAttachedToWindow() || view.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        view.getLocationOnScreen(iArr);
        View view2 = this.b;
        if (view2.getWidth() <= 0) {
            view2 = view.getRootView();
        }
        int[] iArr2 = this.Q3;
        view2.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, view.getWidth() + i, view2.getHeight());
        return true;
    }

    public final TLRPC.Chat g0() {
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).e;
        }
        return cq7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        u42 u42Var = this.r3;
        int i3 = u42Var.c - i;
        if (i3 > 0) {
            m42 m42Var = this.K1;
            if (m42Var != null) {
                recyclerView = m42Var.getKeyboardList();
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
                u42Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<h8c> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i < m42VarArr.length) {
                m42 m42Var = m42VarArr[i];
                if (m42Var != null && (themeDescriptions = m42Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c5));
                return arrayList;
            }
        }
    }

    public final float h0() {
        s32 s32Var = this.P1;
        float alpha = 1.0f - s32Var.getAlpha();
        return s32Var.getMeasuredHeight() - (alpha * (s32Var.getMeasuredHeight() - cn.M(84.0f)));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.y3 = false;
        m42 m42Var = this.x3;
        if (m42Var != null) {
            this.x3 = null;
            m42Var.H();
        }
        m42 m42Var2 = this.K1;
        if (m42Var2 == null) {
            return;
        }
        this.x3 = m42Var2;
        u42 u42Var = this.r3;
        int i2 = u42Var.a;
        int i3 = this.e0;
        if (i3 < 0) {
            i3 = this.W.g;
        }
        this.z3 = Math.max(i2, Math.max(0, i3 - this.W.e));
        this.A3 = u42Var.a;
        this.B3 = z;
        if ((this.K1 instanceof s52) && !this.K2) {
            if (z) {
                i = 8;
            }
            this.E2.setVisibility(i);
        }
        this.x3.I(z);
    }

    public final e14 i0() {
        m42 m42Var;
        if (this.k1 && ((m42Var = this.K1) == this.s1 || m42Var == this.z1)) {
            return this.b2;
        }
        return this.Q1;
    }

    public final void i1() {
        m42 m42Var;
        int i;
        int i2;
        if (this.Q1 != null && this.b2 != null && (m42Var = this.K1) != null) {
            boolean z = true;
            if (m42Var.getOwnEmojiPanelView() != null) {
                if (this.K1.q()) {
                    i2 = this.K1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                e14 i0 = i0();
                if (i0.e) {
                    i = i0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (i0.Q) {
                    this.t3 = true;
                }
                i2 = i;
            }
            f00 f00Var = this.K;
            if (i2 > 0) {
                this.t3 = false;
                if (f00Var.w != i2 || f00Var.s == 1 || this.u3) {
                    this.u3 = false;
                    f00Var.g(i2);
                    s0(q0());
                }
            } else if (f00Var.w != 0 && !this.u3) {
                this.u3 = true;
                if (!this.t3 || this.J) {
                    z = false;
                }
                f00Var.i(z);
            }
        }
    }

    public final long j0() {
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).a();
        }
        return this.d1;
    }

    public final int k0() {
        r32 r32Var;
        int N0 = N0() + cn.M(7.0f);
        if (this.k1 && (r32Var = this.a2) != null && r32Var.getVisibility() == 0 && r32Var.getAlpha() > 0.0f) {
            return cn.Y1(r32Var.getAlpha(), N0, r32Var.getMeasuredHeight() + cn.M(11.0f) + cn.M(1.0f) + l0());
        }
        return N0;
    }

    public final void k1(boolean z, boolean z2) {
        m42 m42Var;
        float f;
        int i;
        boolean z3;
        this.x0.a(z, z2);
        s72 s72Var = this.l2;
        if (z != s72Var.f) {
            s72Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            s32 s32Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                s32Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    if (this.k3) {
                        i = d7c.ch;
                    } else {
                        i = d7c.b5;
                    }
                    if (mr2.h(d7c.u0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cn.p3(this, z3);
                } else {
                    cn.p3(this, eVar.isLightStatusBar());
                }
            }
            float f2 = 0.0f;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.s2 = animatorSet2;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                animatorSet2.setDuration(Math.abs(f - s72Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                ro roVar = s72.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(s72Var, roVar, f2));
                this.s2.playTogether(arrayList);
                this.s2.addListener(new a8((byte) 14, this, z));
                this.s2.setInterpolator(k93.g);
                this.s2.setDuration(220L);
                this.s2.start();
                return;
            }
            if (z && this.e2 && ((m42Var = this.K1) == null || m42Var.X())) {
                s32Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            s72Var.b(f2);
        }
    }

    public final int l0() {
        return (cn.M(6.0f) + (cn.M(23.0f) + ((N0() / 2) - cn.M(1.0f)))) - cn.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        v32 v32Var = this.Q1;
        v32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            m42 m42Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((m42Var == chatAttachAlertPhotoLayout || m42Var == this.z1) && this.k1) {
                r32 r32Var = this.a2;
                alpha = (r32Var.getAlpha() * r32Var.getMeasuredHeight()) + (r32Var.getY() - this.J4.getTop());
            } else {
                alpha = (-v32Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        Q();
    }

    public final e4b m0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            e4b e4bVar = new e4b(getContext());
            this.n2 = e4bVar;
            this.d.addView(e4bVar, eff.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.m1(int):void");
    }

    public final int n0(m42 m42Var) {
        int p0 = (p0() + m42Var.getButtonsHideOffset()) - cn.M(13.0f);
        if (m42Var == this.s1) {
            return Math.min(p0, k0());
        }
        return p0;
    }

    public final void n1(float f) {
        e14 e14Var;
        n94 n94Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                e14Var = this.Q1;
            } else {
                e14Var = this.b2;
            }
            if (e14Var != null) {
                n94Var = e14Var.getEmojiView();
            } else {
                n94Var = null;
            }
            if (n94Var != null && n94Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.W.e) {
                    max = height - n94Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - n94Var.getTop());
                }
                if (n94Var.getTranslationY() != max) {
                    n94Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0() {
        boolean o;
        int i;
        boolean z = this.k3;
        z6c z6cVar = this.a;
        if (z) {
            return d7c.u0(d7c.ch, z6cVar);
        }
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            long longValue = ((Long) ck6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ck6Var.c();
            }
        }
        float a = igf.a(f, 0.0f, 1.0f);
        int u0 = d7c.u0(d7c.b5, z6cVar);
        if (o) {
            i = d7c.U6;
        } else {
            i = d7c.c5;
        }
        return mr2.f(a, u0, d7c.u0(i, z6cVar));
    }

    public final void o1() {
        oa5 oa5Var = this.g1;
        if (oa5Var != null) {
            oa5Var.updateColors();
            oa5Var.invalidateSelf();
        }
        oa5 oa5Var2 = this.f1;
        if (oa5Var2 != null) {
            oa5Var2.updateColors();
            oa5Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i < arrayList.size()) {
                ((oa5) arrayList.get(i)).updateColors();
                ((oa5) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        v3b v3bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.m2 || (v3bVar = this.k2) == null || !v3bVar.S()) {
            a aVar = this.j2;
            if (aVar.r0) {
                aVar.t(true);
            } else if (this.K1.s()) {
            } else {
                if (i0() != null && i0().e) {
                    i0().m(true);
                } else {
                    super.onBackPressed();
                }
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            cn.p3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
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
            ((LaunchActivity) context).D0.add(this.W0);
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
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        int i;
        r32 r32Var = this.a2;
        if (r32Var != null) {
            i = (int) (r32Var.getAlpha() * r32Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void p1(m42 m42Var) {
        boolean z;
        v3b v3bVar;
        if (m42Var != null && !m42Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        s72 s72Var = this.l2;
        if (s72Var != null && s72Var.h != z) {
            s72Var.h = z;
            s72Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (v3bVar = this.k2) != null) {
                v3bVar.y(false);
            }
            this.j2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.q():void");
    }

    public final int q0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void q1(m42 m42Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        m42 m42Var2;
        if (m42Var != null && (currentItemTop = m42Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (m42Var == this.K1) {
                this.b4 = currentItemTop;
                RecyclerView recyclerView2 = this.H3;
                if (recyclerView2 != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView2.getScrollState() == 0))) {
                    this.H3 = null;
                    this.G3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m42Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int h = bs1.h(11.0f, i2, currentItemTop);
            m42 m42Var3 = this.K1;
            if (m42Var3 == m42Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((m42Var3 instanceof t92) || (this.L1 instanceof t92)) {
                Object obj = this.C2;
                if ((obj instanceof h8b) && ((h8b) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.i3.b;
            if (iArr[c] != h || z) {
                iArr[c] = h;
                this.d.invalidate();
            }
            if (i != 0 && m42Var == (m42Var2 = this.K1)) {
                if (m42Var2 != null) {
                    recyclerView = m42Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.r3.c > q0()) {
                    g1(q0());
                }
            }
        }
    }

    public final float r0(p00 p00Var) {
        int N0 = N0();
        float M = N0 - ((N0 - cn.M(46.0f)) / 2.0f);
        return Math.max(M, (p00Var.u - this.a2.getTop()) + cn.V1(cn.Y1(this.j4, cn.M(13.0f), l0()) + cn.M(9.0f), M - cn.M(1.0f), this.j4));
    }

    public final void r1(boolean z) {
        ru7 ru7Var;
        if (this.s1 != null && (ru7Var = this.u2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.i0();
            ru7Var.e = z2;
            if (!z) {
                ru7Var.f.a(z2);
            }
            ru7Var.invalidateSelf();
            E(true);
        }
    }

    public final void s0(int i) {
        u42 u42Var = this.r3;
        if (i > u42Var.c) {
            u42Var.c = i;
            h42 h42Var = this.d;
            if (h42Var != null) {
                h42Var.requestLayout();
            }
        }
    }

    public final void s1(boolean z) {
        m42 m42Var = this.s1;
        if (z) {
            if (!this.Q0) {
                return;
            }
            if (this.z1 == null) {
                Context context = getContext();
                z6c z6cVar = this.C0;
                if (z6cVar == null) {
                    z6cVar = this.a;
                }
                ?? m42Var2 = new m42(this, z6cVar, context);
                m42Var2.S = 0.0f;
                m42Var2.T = 0.0f;
                m42Var2.U = 0.0f;
                m42Var2.V = 0.0f;
                m42Var2.W = 0.0f;
                m42Var2.a0 = 0.0f;
                m42Var2.b0 = null;
                m42Var2.c0 = false;
                m42Var2.e0 = 0.0f;
                m42Var2.i0 = false;
                m42Var2.k0 = Integer.MIN_VALUE;
                m42Var2.l0 = false;
                y42 y42Var = m42Var2.d;
                m42Var2.m0 = !y42Var.o();
                m42Var2.M = z6cVar;
                m42Var2.n = true;
                m42Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                m42Var2.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = d7c.d5;
                z6c z6cVar2 = m42Var2.c;
                f8c.X(textView, i, z6cVar2);
                textView.setText(uo6.M0(2131753911, null));
                textView.setTypeface(cn.o());
                textView.setCompoundDrawablePadding(cn.M(4.0f));
                textView.setPadding(0, 0, cn.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ew ewVar = new ew(m42Var2, context, z6cVar2, (byte) 10);
                m42Var2.N = ewVar;
                ewVar.setAdapter(new lt(m42Var2, (byte) 3));
                bi6 bi6Var = new bi6(1, false);
                m42Var2.O = bi6Var;
                ewVar.setLayoutManager(bi6Var);
                ewVar.setClipChildren(false);
                ewVar.setClipToPadding(false);
                ewVar.setOverScrollMode(2);
                ewVar.setVerticalScrollBarEnabled(false);
                s92 s92Var = new s92(m42Var2, context);
                m42Var2.P = s92Var;
                s92Var.setClipToPadding(true);
                s92Var.setClipChildren(true);
                m42Var2.addView(ewVar, eff.c(-1.0f, -1));
                m42Var2.setBlur3Capture(ewVar);
                m42Var2.h0 = y42Var.s1;
                s92Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = m42Var2.h0;
                s92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                s92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                s92Var.c();
                UndoView undoView = new UndoView(context, null, false, y42Var.C0);
                m42Var2.Q = undoView;
                undoView.setEnterOffsetMargin(cn.M(32.0f));
                m42Var2.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                m42Var2.f0 = context.getResources().getDrawable(2131232580);
                this.z1 = m42Var2;
                m42Var2.bringToFront();
            }
            m42 m42Var3 = this.K1;
            t92 t92Var = this.z1;
            if (m42Var3 != t92Var) {
                m42Var = t92Var;
            }
            d1(m42Var);
            return;
        }
        d1(m42Var);
    }

    @Override
    public final void show() {
        super.show();
        this.P2 = false;
        E(true);
        G();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0() {
        View view;
        e14 i0;
        this.O3 = true;
        J();
        h42 h42Var = this.d;
        if (h42Var != null) {
            view = h42Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.J) {
            j(view);
        }
        m42 m42Var = this.K1;
        if ((m42Var == null || !m42Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void t1() {
        boolean z;
        m42 m42Var = this.K1;
        if (m42Var != null && this.l2 != null && this.b4 != Integer.MAX_VALUE && !this.i3.m) {
            m42 m42Var2 = this.L1;
            if (m42Var2 == null || (!(m42Var instanceof t92) && !(m42Var2 instanceof t92))) {
                this.c4 = p0();
                if (this.H3 == null) {
                    if (hd9.f(13.0f, p0(), this.b4) > this.K1.getButtonsHideOffset()) {
                        z = false;
                        this.V0 = z;
                        k1(z, true);
                    }
                }
                z = true;
                this.V0 = z;
                k1(z, true);
            }
        }
    }

    @Override
    public final void u0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            E(true);
        }
    }

    public final void u1() {
        r32 r32Var = this.a2;
        if (r32Var == null) {
            return;
        }
        r32Var.setTranslationY(r0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        v3b v3bVar = this.k2;
        if (v3bVar == null) {
            return;
        }
        boolean z = this.k3;
        if (z) {
            i = d7c.Qg;
        } else {
            i = d7c.d5;
        }
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        v3bVar.setTitleColor(u0);
        v3bVar.d0(u0, false);
        if (z) {
            i2 = d7c.Rg;
        } else {
            i2 = d7c.C5;
        }
        v3bVar.c0(d7c.u0(i2, z6cVar), false);
        v3bVar.updateColors();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            Q();
        } else if (i == 3) {
            P();
        } else if (i == 4) {
            P();
        } else if (i == 5) {
            P();
            a42 a42Var = this.U1;
            if (a42Var != null) {
                a42Var.setEphemeralFactor(f);
                a42Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.j4 = f;
            s72 s72Var = this.l2;
            if (s72Var != null && s72Var.e != f) {
                s72Var.e = f;
                s72Var.a();
            }
            h42 h42Var = this.d;
            if (h42Var != null) {
                h42Var.invalidate();
            }
        }
    }

    public final boolean w0() {
        if (this.k1) {
            m42 m42Var = this.K1;
            if (m42Var == this.s1 || m42Var == this.z1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        if (i > cn.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        m42 m42Var = this.K1;
        if (q0() > this.W.e && this.L1 == null && I(m42Var) && m42Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public y42(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
