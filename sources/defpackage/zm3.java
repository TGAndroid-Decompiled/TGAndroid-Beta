package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public class zm3 extends e implements uv7, vp4, kc4, cq6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final hj3 K4 = new hj3((byte) 1);
    public static float L4;
    public n02 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final kn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final kn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public tk3 C4;
    public nm3 D0;
    public tb2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public hm3 G0;
    public jl3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public nqa H0;
    public ll3 H1;
    public tm3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public ql3 I0;
    public r7 I1;
    public ArrayList I2;
    public an I3;
    public boolean J;
    public an3 J0;
    public final TextPaint J1;
    public String J2;
    public lo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public hl3 K1;
    public CharSequence K2;
    public tl3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public ana L2;
    public final il3 L3;
    public ValueAnimator M;
    public float M0;
    public hl3 M1;
    public zg3 M2;
    public final il3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public yd3 N3;
    public boolean O;
    public ub O0;
    public cn3 O1;
    public boolean O2;
    public fha O3;
    public boolean P;
    public g16 P0;
    public bn3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public vl3 Q0;
    public m9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public yn3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public z3f S1;
    public int S2;
    public final ewf S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final nk3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public hq2 V1;
    public int V2;
    public boolean V3;
    public n41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final nk3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ze Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public n38 a1;
    public boolean a2;
    public boolean a3;
    public db3 a4;
    public final fo0 b;
    public mm3 b0;
    public xi3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public u4a c0;
    public xi3 c1;
    public TLObject c2;
    public zm3 c3;
    public ArrayList c4;
    public final fo0 d;
    public i4a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public sff e0;
    public boolean e1;
    public int e2;
    public tub e3;
    public CharSequence e4;
    public final fo0 f;
    public mm4 f0;
    public final ArrayList f1;
    public boolean f2;
    public vub f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public cg0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public sd0 h3;
    public boolean h4;
    public ym3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public r7 j0;
    public ff0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public r7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public ou5 k4;
    public du3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fo0 n;
    public r7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public n41 n4;
    public r7 o0;
    public r7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public r7 p0;
    public r7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public r7 q0;
    public r7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final fo0 r;
    public r59 r0;
    public r7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public a8 s0;
    public a8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ym5 t0;
    public a8 t1;
    public String t2;
    public n41 t3;
    public int t4;
    public ym5 u0;
    public a8 u1;
    public final wl7 u2;
    public final cp u3;
    public final iu3 u4;
    public boolean v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final d75 v4;
    public final o0g w;
    public boolean w0;
    public a8 w1;
    public boolean w2;
    public boolean w3;
    public final d75 w4;
    public boolean x;
    public qu4 x0;
    public a8 x1;
    public boolean x2;
    public boolean x3;
    public final z65 x4;
    public int y;
    public qu4 y0;
    public a8 y1;
    public boolean y2;
    public boolean y3;
    public final kn0 y4;
    public v61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final kn0 z4;

    public zm3(Bundle bundle) {
        super(bundle);
        byte b;
        kn0 kn0Var;
        kn0 kn0Var2;
        kn0 kn0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        h63 h63Var = h63.h;
        this.b = new fo0(1, this, h63Var, 350L, false);
        this.c = new fo0(2, this, h63Var, 350L, false);
        this.d = new fo0(3, this, h63Var, 350L, false);
        this.e = new fo0(4, this, h63Var, 350L, false);
        this.f = new fo0(5, this, h63Var, 350L, false);
        this.h = new fo0(6, this, h63Var, 350L, false);
        this.n = new fo0(7, this, h63Var, 350L, false);
        this.r = new fo0(8, this, h63Var, 350L, false);
        this.s = new fo0(9, this, h63Var, 350L, false);
        this.w = new o0g(new nk3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new Object();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new cp((int[]) null);
        this.L3 = new il3(this, (byte) 0);
        this.M3 = new il3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ue4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new ewf(new as3((byte) 28), (HashSet) hashMap.get(Integer.valueOf(i2)), new xf(i2, (byte) 6));
        this.T3 = new nk3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new nk3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        z65 d = this.glassEngine.d(new hk3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            iu3 iu3Var = new iu3(false);
            this.u4 = iu3Var;
            d75 d75Var = new d75(d);
            this.w4 = d75Var;
            d75Var.f = d;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            d75 d75Var2 = new d75(null);
            this.v4 = d75Var2;
            d75Var2.f = d;
            d75Var2.d = iu3Var;
            d75Var2.e = -3;
            kn0Var2 = new kn0(d75Var, d75Var, d75Var);
            this.A4 = kn0Var2;
            kn0Var2.k = true;
            if (crh.e(262144)) {
                M = nm.M(8.0f);
            } else {
                M = nm.M(48.0f);
            }
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var = new kn0(d75Var2, d75Var2, d75Var2);
            this.y4 = kn0Var;
            kn0Var.k = true;
            int M2 = nm.M(48.0f);
            kn0Var.d = M2;
            kn0Var.e = M2;
            kn0Var3 = new kn0(d75Var2, d75Var2, d75Var2);
            this.z4 = kn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            kn0Var = new kn0(d, d, d);
            this.y4 = kn0Var;
            kn0Var2 = new kn0(d, d, d);
            this.A4 = kn0Var2;
            kn0Var3 = new kn0(d, d, d);
            this.z4 = kn0Var3;
        }
        kn0 kn0Var4 = new kn0(d, d, d);
        this.B4 = kn0Var4;
        c65 c65Var = this.glassEngine;
        kn0Var2.j = c65Var;
        kn0Var.j = c65Var;
        kn0Var3.j = c65Var;
        kn0Var4.j = c65Var;
    }

    public static void F4(j5 j5Var) {
        SharedPreferences.Editor editor;
        int i = j5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            gj7 w1 = gj7.w1(i);
            if (w1.p2 == 0 && !w1.getUserConfig().W) {
                SharedPreferences sharedPreferences = gj7.w1(w1.currentAccount).c4;
                if (sharedPreferences.contains("EnableGroup")) {
                    boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                    editor = sharedPreferences.edit();
                    if (!z) {
                        editor.putInt("EnableGroup2", Integer.MAX_VALUE);
                        editor.putInt("EnableChannel2", Integer.MAX_VALUE);
                    }
                    editor.remove("EnableGroup").commit();
                } else {
                    editor = null;
                }
                if (sharedPreferences.contains("EnableAll")) {
                    boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                    if (editor == null) {
                        editor = sharedPreferences.edit();
                    }
                    if (!z2) {
                        editor.putInt("EnableAll2", Integer.MAX_VALUE);
                    }
                    editor.remove("EnableAll").commit();
                }
                if (editor != null) {
                    editor.commit();
                }
                w1.p2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    ?? tLMethod = new TLMethod();
                    if (i2 == 0) {
                        tLMethod.peer = new d5c((byte) 1);
                    } else if (i2 == 1) {
                        tLMethod.peer = new d5c((byte) 2);
                    } else {
                        tLMethod.peer = new d5c((byte) 0);
                    }
                    w1.getConnectionsManager().sendRequest(tLMethod, new ie7(w1, i2, (byte) 1));
                }
                w1.getConnectionsManager().sendRequest(new hkd((byte) 9), new ld7(w1, (byte) 7));
            }
            if (!w1.getUserConfig().X && !w1.q2) {
                w1.q2 = true;
                w1.getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(w1, (byte) 14));
            }
            w1.i3(0, 0, 100, true, null);
            if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.referer = w1.z3;
                w1.getConnectionsManager().sendRequest(tLMethod2, new ld7(w1, (byte) 6));
            }
            w1.t3(0, b6f.h(i).f(), false);
            hx2.r(i).f();
            sy6.e0(i).x(false);
            nm.i3(new ed3(j5Var, (byte) 7), 200L);
            Iterator it = w1.E3.iterator();
            while (it.hasNext()) {
                sy6.e0(i).f1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(yv1 yv1Var, xa7 xa7Var) {
        CharSequence charSequence;
        if (xa7Var != null && xa7Var.B2()) {
            try {
                if (!TextUtils.isEmpty(xa7Var.z)) {
                    charSequence = xa7Var.z;
                } else {
                    charSequence = xa7Var.v;
                }
                CharSequence z1 = nm.z1(charSequence, xa7Var.b2, null);
                if (z1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                    at4[] at4VarArr = (at4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), at4.class);
                    if (at4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(at4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(at4VarArr[0]);
                        for (int i = 1; i < at4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(at4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(at4VarArr[i]);
                            if (spanStart2 != spanEnd) {
                                if (spanStart2 > spanEnd) {
                                    for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                        if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                        }
                                    }
                                }
                            }
                            spanEnd = spanStart3;
                        }
                        yv1Var.Yb(xa7Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public static int l2(zm3 zm3Var) {
        return zm3Var.currentAccount;
    }

    public static int m2(zm3 zm3Var) {
        return zm3Var.currentAccount;
    }

    public static int o2(zm3 zm3Var) {
        return zm3Var.classGuid;
    }

    public static xi3 u3(ym3 ym3Var) {
        vm3 vm3Var = ym3Var.a;
        for (int i = 0; i < vm3Var.getChildCount(); i++) {
            View childAt = vm3Var.getChildAt(i);
            if (childAt instanceof xi3) {
                xi3 xi3Var = (xi3) childAt;
                if (xi3Var.V()) {
                    return xi3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        tl3 tl3Var = this.K3;
        if (tl3Var != null && tl3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_CHRISTMAS");
        y5();
        n41 G = u41.b0(this).G(2131624048, 4, ki6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void A5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.A5(boolean, boolean):void");
    }

    public final float B3() {
        return -nm.Y1(this.b.e, nm.M(4.0f), nm.M(48.0f));
    }

    public final void B4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_RESTORE");
        y5();
    }

    public final void B5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.B5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final deb C3() {
        return getMessagesController().S1();
    }

    public final void C4() {
        String str;
        gj7 w1 = gj7.w1(this.currentAccount);
        if (this.F3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        w1.C4(0L, str);
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.setTranslationY(f);
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.setTranslationY(f - nm.M(52.0f));
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.setTranslationY(f - nm.M(52.0f));
            }
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            sm3 sm3Var = (sm3) this.fragmentView;
            sm3Var.removeView(undoViewArr[0]);
            sm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        gj7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2;
        boolean z3 = this.q2;
        if ((!z3 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && ((!this.o2 || z3) && !this.d4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.e(z2, z);
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.e(z2, z);
        }
    }

    public final ni7 E3() {
        ym3[] ym3VarArr = this.i0;
        if (ym3VarArr != null && ym3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (ni7) V0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.E4():void");
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().V(((xa7) getDownloadController().K.get(i2)).W0())) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (getDownloadController().M.size() <= 0 && !z3 && (this.k0.getVisibility() != 0 || this.k0.getAlpha() != 1.0f || z2)) {
                    this.m0 = false;
                } else {
                    this.m0 = true;
                }
                a3();
                boolean z5 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.i2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                a8 a8Var = this.s0;
                if (z5) {
                    if (z4) {
                        i = 2131748247;
                    } else {
                        i = 2131748246;
                    }
                } else {
                    i = 2131748245;
                }
                a8Var.setSubtext(ki6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
        }
    }

    @Override
    public final d75 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            gj7 messagesController = getMessagesController();
            messagesController.getClass();
            if (fna.m1 && messagesController.W.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F5() {
        int i;
        int i2;
        if (this.x3 && this.actionBar != null) {
            if (this.b3 == 0 && this.d3 == 0) {
                i = aje.p8;
            } else {
                i = aje.I8;
            }
            int themedColor = getThemedColor(i);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i3 = aje.s8;
            aVar.M(ro2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.M(ro2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = aje.n8;
            } else {
                i2 = aje.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.L(ro2.f(this.C1, themedColor2, getThemedColor(aje.t8)), false);
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            mm3 mm3Var = this.b0;
            fo0 fo0Var = this.b;
            mm3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = qkh.a(fo0Var.e);
            cg0 cg0Var = this.g3;
            if (cg0Var != null) {
                cg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                cg0 cg0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                cg0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float V1 = nm.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                v61 v61Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                v61Var.setVisibility(i2);
                this.A0.setAlpha(a);
                n02 n02Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                n02Var.setVisibility(i4);
            }
        } else if (i == 2) {
            f3();
            h3();
        } else if (i == 3) {
            d3();
        } else if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        } else if (i == 5) {
            c3();
        } else if (i == 6) {
            f3();
            h3();
        } else if (i == 7) {
            Y2();
        } else if (i == 8) {
            X2();
            i3();
        } else if (i == 9) {
            i3();
        }
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void G4(long j) {
        boolean z;
        long j2 = j;
        yxb yxbVar = (yxb) getMessagesController().W.f(j2);
        int i = 0;
        if (yxbVar instanceof jyb) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(yxbVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((yxb) obj).id);
            }
            return;
        }
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], yxbVar)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    } else if (((yxb) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            gj7 messagesController = getMessagesController();
            xl7 messagesStorage = messagesController.getMessagesStorage();
            cg7 cg7Var = new cg7(messagesController, j2);
            is3 is3Var = messagesStorage.a;
            ng2 ng2Var = new ng2(messagesStorage, j2, cg7Var, (byte) 5);
            j2 = j2;
            is3Var.b(ng2Var);
        }
        getMessagesController().B3(j2, 0L);
        gj7 messagesController2 = getMessagesController();
        int i5 = yxbVar.top_message;
        messagesController2.w3(j2, i5, i5, yxbVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        ana anaVar;
        int i;
        jl3 jl3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (jl3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            H5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750493;
                } else {
                    i = 2131745225;
                }
                String M0 = ki6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.S(M0, true, 350L, h63.h);
                }
                if (this.G1.getTag() != null) {
                    this.G1.R0(false, false, false);
                    this.G1.W();
                    this.G1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.G1.getTag() == null) {
                    if (!G3() && this.J2 == null) {
                        this.G1.setFieldText("");
                    }
                    this.G1.setTag(1);
                    if (!this.f4 && (anaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = ki6.M0(2131744985, null);
                        anaVar.j();
                        anaVar.J = M02;
                        ((hua) anaVar.a[0].f).l(M02, false);
                        i7a i7aVar = new i7a(anaVar, (byte) 18);
                        anaVar.K = i7aVar;
                        nm.i3(i7aVar, 1000L);
                    }
                }
                this.H1.g(Math.max(1, arrayList.size()), true);
                int i2 = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
                int size = arrayList.size();
                int i3 = 0;
                long j = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    long longValue = ((Long) obj).longValue();
                    long Q1 = getMessagesController().Q1(longValue);
                    if (Q1 <= 0 && longValue > 0) {
                        Q1 = fj3.j(getMessagesController().T2(longValue));
                    }
                    j += Q1;
                }
                this.H1.i(i2, j, true);
                this.G1.Q2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(ki6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.S(ki6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, h63.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
        }
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xi3) {
                ((xi3) view).c0(false, true);
            } else if (view instanceof t39) {
                ((t39) view).v(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xi3) {
            ((xi3) view).c0(true, true);
        } else if (view instanceof t39) {
            ((t39) view).v(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ff0 ff0Var = this.j1;
        if (ff0Var != null) {
            ff0Var.c(true, 0.0f);
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            nm3Var.c(aje.E8, aje.C8, aje.D8, aje.F8, aje.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        int i2 = 0;
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i2 >= ym3VarArr.length) {
                break;
            }
            ym3 ym3Var = ym3VarArr[i2];
            if (ym3Var != null) {
                ym3Var.a.P0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, nm.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new pk3(this, max, (byte) 1));
        this.A3.addListener(new cm3(this, max, (byte) 0));
        this.A3.setInterpolator(h63.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                ni7 ni7Var = (ni7) arrayList.get(i3);
                hk4.H0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().E4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        x5(true);
        if (this.i0 != null) {
            int i4 = z2;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i4 >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = gj7.A5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        O5(196608 | i6, true);
    }

    public final boolean H4(defpackage.tub r6, defpackage.qzc r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.H4(tub, qzc):boolean");
    }

    public final void H5() {
        ana anaVar = this.L2;
        if (anaVar != null) {
            int i = this.currentAccount;
            anaVar.h(i);
            anaVar.d = b6f.h(j5.a(i).a).e();
            ArrayList arrayList = anaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            wz3 wz3Var = anaVar.a[0];
            if (anaVar.b == 1) {
                ((hua) wz3Var.e).l(anaVar.c(wz3Var), false);
            }
        }
    }

    public final void I2(km4 km4Var) {
        hm3 hm3Var;
        if (this.v3 && (hm3Var = this.G0) != null) {
            ArrayList arrayList = hm3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (km4Var.b((km4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(km4Var);
            mm3 mm3Var = this.b0;
            ArrayList arrayList2 = mm3Var.K;
            arrayList2.add(km4Var);
            mm3Var.N = arrayList2.size() - 1;
            mm3Var.f();
            this.b0.r.getText().clear();
            B5(true, null, null, false, true);
        }
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (!z || !this.g2) {
            this.d4 = z;
            D5(true);
            if (z) {
                ym5 ym5Var = this.t0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                ym5 ym5Var2 = this.u0;
                if (ym5Var2 != null) {
                    ym5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(qzc qzcVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (qzcVar != null && !n6f.B(qzcVar) && !n6f.z(qzcVar)) {
            Boolean bool = tL_requestPeerTypeUser.bot;
            if (bool == null || bool.booleanValue() == qzcVar.bot) {
                Boolean bool2 = tL_requestPeerTypeUser.premium;
                if (bool2 == null || bool2.booleanValue() == qzcVar.premium) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void I5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xa7 xa7Var = (xa7) obj;
                if (xa7Var.I0() != null && xa7Var.I0().size >= 157286400) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            xa7 xa7Var2 = (xa7) obj2;
            if (xa7Var2.I0() != null && xa7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().T3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override
    public final List J() {
        return Arrays.asList(new up4(ki6.M0(2131751571, null)), new up4(ki6.M0(2131751999, null), new bk3(this, (byte) 28)), new up4(ki6.M0(2131751572, null), new bk3(this, (byte) 29)));
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && ix7.A0(parentActivity)) {
                if (z) {
                    showDialog(new ix7(parentActivity, !nuh.a(), new ok3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ze zeVar = qk.v(parentActivity, new ak3(this, (byte) 1)).a;
                    this.Y1 = zeVar;
                    showDialog(zeVar);
                    return;
                }
                arrayList.add("android.permission.READ_CONTACTS");
                arrayList.add("android.permission.WRITE_CONTACTS");
                arrayList.add("android.permission.GET_ACCOUNTS");
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || y21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.E0) {
                    this.E0 = false;
                    m5();
                    return;
                }
                return;
            }
            try {
                parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void J4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        dz0 j = vs8.j(getParentActivity(), false, 1, null);
        if (getMessagesStorage().P != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232230;
        } else {
            i = 0;
        }
        if (fna.m1) {
            i2 = 2131231004;
        } else {
            i2 = 2131231008;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = ki6.M0(2131748321, null);
        } else {
            str = null;
        }
        if (fna.m1) {
            i3 = 2131746810;
        } else {
            i3 = 2131748966;
        }
        CharSequence[] charSequenceArr = {str, ki6.M0(i3, null)};
        s40 s40Var = new s40(this, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = s40Var;
        showDialog(j);
    }

    public final void J5(qzc qzcVar, boolean z) {
        an anVar;
        wie wieVar;
        ql3 ql3Var = this.I0;
        an anVar2 = null;
        if (ql3Var != null && (anVar = ql3Var.e0) != null && ql3Var.u0 != null) {
            Long h = n6f.h(qzcVar);
            if (h != null) {
                anVar.j(h.longValue(), z);
                anVar.m(qzcVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (qzcVar != null) {
                    gj7.w1(ql3Var.f);
                    if (gj7.J2(qzcVar)) {
                        if (ql3Var.R0 == null) {
                            ql3Var.R0 = ql3Var.getContext().getResources().getDrawable(2131232322).mutate();
                            ql3Var.R0 = new rj3(ql3Var.R0, nm.M(18.0f), nm.M(18.0f), (byte) 0);
                        }
                        Drawable drawable = ql3Var.R0;
                        int i = aje.ii;
                        zm3 zm3Var = ql3Var.i0;
                        if (zm3Var != null) {
                            wieVar = zm3Var.getResourceProvider();
                        } else {
                            wieVar = null;
                        }
                        cke.x(ql3Var, drawable, i, wieVar, PorterDuff.Mode.MULTIPLY);
                        anVar.g(ql3Var.R0, z);
                        anVar.m(false, z);
                    }
                }
                anVar.g(null, z);
                anVar.m(false, z);
            }
            anVar.k(Integer.valueOf(ql3Var.f(aje.ii)));
            ql3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long h2 = n6f.h(qzcVar);
            this.G3 = null;
            if (h2 != null) {
                boolean z2 = qzcVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.I3.j(h2.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) qzcVar.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new gk3(this, (byte) 2));
                v9a.r(this.currentAccount);
            } else {
                if (qzcVar != null) {
                    gj7.w1(this.currentAccount);
                    if (gj7.J2(qzcVar)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232322).mutate();
                            this.P3 = new rj3(this.P3, nm.M(18.0f), nm.M(18.0f), (byte) 1);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(aje.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new gk3(this, (byte) 3));
                        v9a.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            an anVar3 = this.I3;
            int i2 = aje.ii;
            anVar3.k(Integer.valueOf(getThemedColor(i2)));
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(getThemedColor(i2));
            }
            vl3 vl3Var = this.Q0;
            if (vl3Var != null && (vl3Var.getContentView() instanceof v9a)) {
                hua titleTextView = this.actionBar.getTitleTextView();
                v9a v9aVar = (v9a) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    an anVar4 = this.I3;
                    if (rightDrawable == anVar4) {
                        anVar2 = anVar4;
                    }
                }
                v9aVar.x(anVar2, titleTextView);
            }
        }
    }

    public final void K2(CharSequence charSequence) {
        int i;
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                ana anaVar = new ana(getParentActivity(), getResourceProvider());
                this.L2 = anaVar;
                anaVar.setLayoutClickListener(new gk3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new hk3(this, (byte) 11));
                jl3 jl3Var = this.G1;
                ana anaVar2 = this.L2;
                if (anaVar2 == null) {
                    jl3Var.getClass();
                } else {
                    jl3Var.y2 = anaVar2;
                    jl3Var.addView(anaVar2, 0, nqh.e(-1, 48, 51));
                    jl3Var.Y3 = false;
                    jl3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    ana anaVar3 = this.L2;
                    anaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        anaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        ana anaVar4 = this.L2;
                        anaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            anaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            jl3 jl3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131745018;
            }
            jl3Var2.setOverrideHint(ki6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.jf9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.K4(android.view.View, int, jf9):void");
    }

    public final void K5() {
        boolean r5 = getMessagesController().r5();
        if (this.U3 != r5) {
            C5();
            if (!this.U3 && r5 && this.t0 != null && (hx2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = r5;
        }
        qu4 qu4Var = this.x0;
        if (qu4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            qu4Var.setImageResource(2131231204);
            this.x0.setContentDescription(ki6.M0(2131751277, null));
            return;
        }
        qu4Var.setImageResource(2131231113);
        this.x0.setContentDescription(ki6.M0(2131747904, null));
    }

    public final String L2() {
        String r;
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() < 3) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                if (longValue == getUserConfig().e()) {
                    sb.append(ki6.M0(2131745463, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = fj3.k(i2, longValue);
                    } else {
                        r = fj3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return ki6.a0(null, null, 2131744995, sb.toString());
        }
        return ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, jf9 jf9Var) {
        i5a i5aVar;
        long j;
        i5a i5aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof yn3) && jf9Var.d(i) != 21) {
            if (!this.actionBar.D() && !nm.S1() && !this.q2 && (view instanceof xi3)) {
                xi3 xi3Var = (xi3) view;
                if (!getMessagesController().z2(xi3Var.getDialogId()) && !this.K3.c() && xi3Var.Y(f)) {
                    return k5(xi3Var);
                }
            }
            tl3 tl3Var = this.K3;
            if (tl3Var == null || !tl3Var.c()) {
                hm3 hm3Var = this.G0;
                boolean z = true;
                if (hm3Var != null && jf9Var == (i5aVar2 = hm3Var.h0)) {
                    Object I = i5aVar2.I(i);
                    hm3 hm3Var2 = this.G0;
                    if (!hm3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ki6.M0(2131751977, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        if (I instanceof tub) {
                            tub tubVar = (tub) I;
                            if (tubVar.monoforum) {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, kt4.i(this.currentAccount, tubVar, false));
                            } else {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, tubVar.title);
                            }
                            E = -tubVar.id;
                        } else if (I instanceof qzc) {
                            qzc qzcVar = (qzc) I;
                            if (qzcVar.id == getUserConfig().n) {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, ki6.M0(2131745463, null));
                            } else {
                                zeVar.X = ki6.a0("ClearSearchSingleUserAlertText", null, 2131751974, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                            }
                            E = qzcVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            qzc b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            zeVar.X = ki6.a0("ClearSearchSingleUserAlertText", null, 2131751974, hx2.m(0, b2.first_name, b2.last_name));
                            E = fj3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(ki6.M0(2131751978, null), new j12(this, E, (byte) 1));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, getResourceProvider());
                        }
                        return true;
                    }
                    hm3Var = hm3Var2;
                }
                if (hm3Var != null && jf9Var == (i5aVar = hm3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, jf9Var);
                        return false;
                    }
                    if ((view instanceof t39) && !i5aVar.N(i)) {
                        j = ((t39) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        p5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((kn3) jf9Var).J(i);
                    if (J instanceof yxb) {
                        yxb yxbVar = (yxb) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(yxbVar.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().z2(yxbVar.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -yxbVar.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.W0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.S0);
                                    bundle.putBoolean("reply_to", this.R0);
                                    uue uueVar = new uue(bundle);
                                    uueVar.P0 = this;
                                    presentFragment(uueVar);
                                    return false;
                                }
                                H2(yxbVar.id, view);
                                G5();
                                return true;
                            }
                        } else if (yxbVar instanceof kyb) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.D() || !P3(yxbVar)) {
                            p5(yxbVar.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        ql3 ql3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        ql3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-nm.M(81.0f))) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                ql3 ql3Var2 = this.I0;
                ql3Var2.setClipTop((int) (nm.m - ql3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-nm.M(81.0f)) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - nm.M(8.0f));
                this.I0.l(!this.K3.c(), i5);
                if (!this.Q) {
                    f3 = this.L0;
                } else {
                    f2 = 1.0f - i6;
                    this.actionBar.setTranslationY(0.0f);
                }
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        int i7 = (f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (i7 != 0) {
            aVar.getTitlesContainer().setPivotY(nm.m);
            this.actionBar.getTitlesContainer().setPivotX(nm.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-nm.M(30.0f));
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f7);
            float f8 = (1.0f - this.z3) * f6;
            this.actionBar.getTitlesContainer().setAlpha(f8);
            FrameLayout titlesContainer = this.actionBar.getTitlesContainer();
            int i8 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            titlesContainer.setVisibility(i2);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f8);
            FrameLayout additionalSubTitleOverlayContainer = this.actionBar.getAdditionalSubTitleOverlayContainer();
            if (i8 <= 0) {
                i4 = 4;
            }
            additionalSubTitleOverlayContainer.setVisibility(i4);
            return;
        }
        aVar.getTitlesContainer().setScaleY(1.0f);
        this.actionBar.getTitlesContainer().setScaleX(1.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
        float f9 = 1.0f - this.z3;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        FrameLayout titlesContainer2 = this.actionBar.getTitlesContainer();
        int i9 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
        if (i9 > 0) {
            i = 0;
        } else {
            i = 4;
        }
        titlesContainer2.setVisibility(i);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        FrameLayout additionalSubTitleOverlayContainer2 = this.actionBar.getAdditionalSubTitleOverlayContainer();
        if (i9 <= 0) {
            i4 = 4;
        }
        additionalSubTitleOverlayContainer2.setVisibility(i4);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f) + nm.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return nm.M(72.0f) + i2;
        }
        return i2 + this.r4;
    }

    public final boolean M3() {
        if (this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2()) {
            return true;
        }
        return false;
    }

    public final void M4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (b6f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new a23((byte) 12));
        g16 K = g16.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = true;
                } else {
                    z = false;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = aje.c6;
                Drawable W = aje.W(getThemedColor(i3), 0, 0);
                yje M = cke.M(i3);
                wie resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                cke.j(linearLayout, W, null, M, resourceProvider);
                qzc f = b6f.h(intValue).f();
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.p(f);
                lm3 lm3Var = new lm3(this, getParentActivity(), z);
                linearLayout.addView(lm3Var, nqh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                lm3Var.addView(cg0Var, nqh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                cke.X(textView, aje.d5, getResourceProvider());
                textView.setText(n6f.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, nqh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf(this, intValue, K, (byte) 7));
                K.r(linearLayout, nqh.o(230, 48));
            }
        }
        ShapeDrawable Z = aje.Z(nm.M(24.0f), getThemedColor(aje.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
        K.G.set(-nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -nm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        boolean z3;
        deb C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            tl3 tl3Var = this.K3;
            if ((tl3Var == null || !tl3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.D() && !this.q2) {
                xjb xjbVar = xjb.K2;
                int i2 = 0;
                if ((xjbVar != null && xjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
                    z = false;
                }
                if (!N3() && C3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.d3 != 0) {
                    z3 = false;
                } else if (N3()) {
                    z3 = !C3().h.isEmpty();
                } else {
                    if (!z2 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = C3().H();
                }
                this.P = z2;
                boolean z6 = this.K0;
                if (!z2 && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.K0 = z4;
                if (z3 || z4) {
                    ql3 ql3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ql3Var.p(z, z5);
                }
                boolean z7 = this.K0;
                int i3 = 8;
                float f3 = 0.0f;
                if (z7 != z6) {
                    if (z) {
                        ValueAnimator valueAnimator = this.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (this.K0 && !isInPreviewMode()) {
                            this.I0.setVisibility(0);
                        }
                        float f4 = this.L0;
                        if (this.K0) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
                        this.N = ofFloat;
                        ofFloat.addUpdateListener(new bg0(this, (byte) 3));
                        this.N.addListener(new ch2(this, (byte) 12));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(h63.f);
                        this.N.start();
                    } else {
                        ql3 ql3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        ql3Var2.setVisibility(i);
                        if (this.K0) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.L0 = f;
                        View view = this.fragmentView;
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                }
                if (z3 != this.Q) {
                    this.Q = z3;
                    if (z3) {
                        this.I0.l(false, 1.0f);
                    }
                    if (z && !isInPreviewMode()) {
                        this.I0.setVisibility(0);
                        float f5 = -this.R;
                        if (!z3) {
                            f3 = x3();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat2;
                        ofFloat2.addUpdateListener(new fm3(this, f5, z3, f3));
                        this.M.addListener(new zl3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(h63.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    ql3 ql3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    ql3Var3.setVisibility(i3);
                    if (!z3) {
                        e5(0.0f);
                    } else {
                        this.D3 = -nm.M(81.0f);
                        e5(-x3());
                    }
                    while (true) {
                        ym3[] ym3VarArr = this.i0;
                        if (i2 >= ym3VarArr.length) {
                            break;
                        }
                        ym3 ym3Var = ym3VarArr[i2];
                        if (ym3Var != null) {
                            ym3Var.a.requestLayout();
                        }
                        i2++;
                    }
                    View view2 = this.fragmentView;
                    if (view2 != null) {
                        view2.requestLayout();
                        this.fragmentView.invalidate();
                    }
                }
            }
        }
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i < arrayList.size()) {
                tub O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (O0 != null && !pe2.l(O0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean N3() {
        if (this.b3 == 1) {
            return true;
        }
        return false;
    }

    public final void N4() {
        boolean z = true;
        try {
            ((pa9) ((sd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            ou5 ou5Var = new ou5(0, true, true);
            this.k4 = ou5Var;
            ou5Var.L = true;
            ou5Var.a = this;
            ou5Var.b = new km3(this);
            getMediaDataController().A();
            getMessagesController().q3();
            getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
        }
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = b6f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        v22 v22Var = this.k4.c;
        if (v22Var != null) {
            v22Var.N();
        }
        ou5 ou5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        ou5Var2.n(z, new bk3(this, (byte) 5), new dk3(this, (byte) 0), 0);
    }

    public final void N5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            ni7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            nm3 nm3Var = this.D0;
            if (z && nm3Var.getVisibility() == 0) {
                z3 = true;
            }
            nm3Var.m(z2, z3);
        }
    }

    public final void O2() {
        int themedColor;
        zr8 zr8Var;
        fl3 fl3Var;
        i5a i5aVar;
        qje qjeVar;
        hm3 hm3Var = this.G0;
        if (hm3Var != null && (i5aVar = hm3Var.h0) != null && (qjeVar = i5aVar.o0) != null) {
            int childCount = qjeVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = qjeVar.getChildAt(i);
                if (childAt instanceof sm5) {
                    sm5 sm5Var = (sm5) childAt;
                    sd0 sd0Var = sm5Var.c;
                    boolean D = fj3.D(sm5Var.f);
                    int i2 = sm5Var.h;
                    if (D) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(sm5Var.f));
                        sm5Var.e = b2;
                        sd0Var.p(b2);
                    } else {
                        sd0Var.o(gj7.w1(i2).O0(Long.valueOf(-sm5Var.f)));
                        sm5Var.e = null;
                    }
                    sm5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i3 >= ym3VarArr.length) {
                    break;
                }
                ym3 ym3Var = ym3VarArr[i3];
                if (ym3Var != null && (fl3Var = ym3Var.n) != null) {
                    fl3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(aje.A8), true);
            this.actionBar.O(getThemedColor(aje.y8), false, true);
            this.actionBar.O(getThemedColor(aje.z8), true, true);
            this.actionBar.P(getThemedColor(aje.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(aje.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            an anVar = this.I3;
            if (anVar != null) {
                anVar.k(Integer.valueOf(themedColor2));
            }
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(themedColor2);
            }
        }
        yn3 yn3Var = this.R1;
        if (yn3Var != null) {
            aje.G1(yn3Var.getBackground(), aje.v0(null, aje.c6, false), true);
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(aje.p8));
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.updateColors();
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            in0 in0Var = nm3Var.J0;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            fq0 fq0Var = nm3Var.D0;
            if (fq0Var != null) {
                fq0Var.e();
            }
            nm3Var.invalidate();
        }
        mm4 mm4Var = this.f0;
        if (mm4Var != null) {
            mm4Var.updateColors();
        }
        hm3 hm3Var2 = this.G0;
        if (hm3Var2 != null && (zr8Var = hm3Var2.v0) != null) {
            zr8Var.c();
        }
        sff sffVar = this.e0;
        if (sffVar != null) {
            sffVar.updateColors();
        }
        i4a i4aVar = this.d0;
        if (i4aVar != null) {
            i4aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = ro2.p(getThemedColor(aje.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            ub ubVar = this.O0;
            if (z) {
                if (((ColorDrawable) ubVar.getForeground()).getColor() != p) {
                    ((ColorDrawable) this.O0.getForeground()).setColor(p);
                }
            } else {
                ubVar.setForeground(new ColorDrawable(p));
            }
        }
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.updateColors();
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.updateColors();
        }
        int i4 = aje.X5;
        this.x4.a(getThemedColor(i4));
        cn3 cn3Var = this.O1;
        if (cn3Var != null) {
            cn3Var.updateColors();
        }
        bn3 bn3Var = this.P1;
        if (bn3Var != null) {
            bn3Var.setColor(aje.v0(null, i4, false));
        }
        hl3 hl3Var = this.M1;
        if (hl3Var != null) {
            hl3Var.updateColors();
        }
        hl3 hl3Var2 = this.K1;
        if (hl3Var2 != null) {
            hl3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ql3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(aje.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        mm3 mm3Var = this.b0;
        if (mm3Var != null) {
            mm3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(j));
        if (!n6f.w(b2)) {
            return false;
        }
        ArrayList m = gj7.w1(this.currentAccount).m4.m(-b2.id);
        if ((m != null && !m.isEmpty()) || !gj7.w1(this.currentAccount).m4.f(-b2.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            ym5 ym5Var = this.u0;
            if (ym5Var != null) {
                if (ym5Var.c0) {
                    return;
                }
                nm.F2(ym5Var);
            }
            SpannableStringBuilder S2 = nm.S2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), aje.pj, 0, new nk3(this, (byte) 16), null);
            ym5 ym5Var2 = new ym5(getParentActivity(), 2);
            ym5Var2.s(8.0f);
            ym5Var2.d = 8000L;
            ym5Var2.j(true);
            ym5Var2.r(true);
            ym5Var2.h = nm.q.x - nm.M(148.0f);
            ym5Var2.v(S2);
            ym5Var2.p(1.0f, -40.0f);
            ym5Var2.i(getThemedColor(aje.oj));
            this.u0 = ym5Var2;
            ym5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, nqh.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.y();
            return;
        }
        ym5 ym5Var3 = this.t0;
        if (ym5Var3 != null) {
            ym5Var3.f(true);
        }
        iz n = gj7.w1(this.currentAccount).S1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new gb6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        xjb D = xjb.D(getParentActivity(), this.currentAccount);
        D.y = new em3(this);
        D.R(null);
    }

    public final void O5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.O5(int, boolean):void");
    }

    public final void P2() {
        nm.i3(new bk3(this, (byte) 7), 300L);
    }

    public final boolean P3(yxb yxbVar) {
        char c;
        if (yxbVar != null) {
            int i = this.i0[0].s;
            ni7 ni7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                ni7[] ni7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ni7Var = ni7VarArr[c];
            }
            if (ni7Var != null) {
                if (ni7Var.j.indexOfKey(yxbVar.id) >= 0) {
                    return true;
                }
            } else {
                return yxbVar.pinned;
            }
        }
        return false;
    }

    public final boolean P4(ym3 ym3Var, yxb yxbVar) {
        TLRPC.EncryptedChat c1;
        if (ym3Var != null && yxbVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(yxbVar.id))) {
                if (S3(ym3Var)) {
                    return true;
                }
                ni7 z3 = z3(ym3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = gj7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = yxbVar.id;
                        if (fj3.B(j) && (c1 = gj7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean P5(long j) {
        tub O0;
        jl3 jl3Var;
        if ((this.X0 <= 1 && ((jl3Var = this.G1) == null || jl3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !fj3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || pe2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        qk.r0(this, ki6.M0(2131744837, null), ki6.M0(2131744829, null), null);
        return false;
    }

    public final boolean Q2(ym3 ym3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && ym3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = nm.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    wq wqVar = ym3Var.b;
                    if (i2 < i3) {
                        wqVar.z(-i2);
                        return true;
                    }
                    wqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                wq wqVar2 = ym3Var.b;
                if (i4 < 0) {
                    wqVar2.z(-i);
                    return true;
                }
                wqVar2.z(y3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Q3(int i) {
        char c;
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            gj7 messagesController = getMessagesController();
            ni7[] ni7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.y2(ni7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(ym3 ym3Var) {
        if (ym3Var == null) {
            return false;
        }
        if (S3(ym3Var)) {
            return true;
        }
        ni7 z3 = z3(ym3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = gj7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 != 15 && i2 != 16 && this.m2 == null && this.x2) {
            if (fj3.y(j)) {
                long j2 = -j;
                tub O0 = getMessagesController().O0(Long.valueOf(j2));
                if (pe2.T(O0) && !O0.megagroup) {
                    if (!this.v2) {
                        tub O02 = gj7.w1(this.currentAccount).O0(Long.valueOf(j2));
                        if ((pe2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131745152, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        zeVar.X = ki6.M0(2131743538, null);
                    } else if (i3 == 2) {
                        zeVar.X = ki6.M0(2131746151, null);
                    } else {
                        zeVar.X = ki6.M0(2131752376, null);
                    }
                    alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                    showDialog(zeVar);
                    return false;
                }
                return true;
            } else if (fj3.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = ki6.M0(2131745152, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        zeVar2.X = ki6.M0(2131743537, null);
                    } else if (i4 != 0) {
                        zeVar2.X = ki6.M0(2131746740, null);
                    } else {
                        zeVar2.X = ki6.M0(2131748746, null);
                    }
                    alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
                    showDialog(zeVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean R3() {
        if (this.H2 == null && this.s2 == null) {
            return true;
        }
        return false;
    }

    public final void R4(int i, long j, tub tubVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (tubVar != null) {
            if (pe2.r0(tubVar)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (nm.S1()) {
            getNotificationCenter().k(yv7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        hq2 hq2Var;
        vub vubVar;
        boolean z2;
        cn3 cn3Var = this.O1;
        if (cn3Var != null && (hq2Var = this.V1) != null && (vubVar = this.f3) != null) {
            if (this.d3 != 0 && vubVar.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn3Var.j(hq2Var, z2, z);
            this.V1.setTitle(ki6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(ym3 ym3Var) {
        if (ym3Var != null && Q3(ym3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.ym3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.T2(ym3):void");
    }

    public final void T3() {
        u31 u31Var = new u31(getParentActivity(), this.resourceProvider);
        u31Var.h(2131624009, new String[0]);
        u31Var.b.setText(ki6.M0(2131742157, null));
        n41.g(this, u31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, ni7 ni7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean R3;
        int i4 = 0;
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.i0[0].c.K0();
        if (ni7Var != null) {
            int i5 = ni7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((yxb) this.W1.get(i7)).id == j) {
                        i3 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        } else {
            z3 = true;
        }
        i3 = -1;
        if (ni7Var != null) {
            LongSparseIntArray longSparseIntArray = ni7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().M3(ni7Var);
            }
            R3 = true;
        } else {
            R3 = getMessagesController().R3(j, z, null, -1L);
        }
        if (R3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    } else if (((yxb) v3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    } else {
                        i8++;
                    }
                }
            }
        }
        if (!z3) {
            if (i3 >= 0) {
                ArrayList arrayList = this.W1;
                if (arrayList != null && i6 >= 0 && i3 != i6) {
                    arrayList.add(i6, (yxb) arrayList.remove(i3));
                    this.i0[0].y.D();
                    this.i0[0].b(true);
                    ym3 ym3Var = this.i0[0];
                    cl3 cl3Var = ym3Var.c;
                    if (ym3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    cl3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    nm.i3(new bk3(this, (byte) 26), 200L);
                    return;
                }
            }
            c5(false, true);
        }
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        Object obj;
        d3f G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof qzc) {
            int i2 = this.currentAccount;
            long j = ((qzc) obj).id;
            e n0 = kt0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
        } else if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            Bundle bundle = new Bundle();
            int i3 = (xa7.E0(xa7Var.k) > 0L ? 1 : (xa7.E0(xa7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = xa7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", xa7.E0(message));
            } else {
                bundle.putLong("chat_id", -xa7.E0(message));
            }
            bundle.putInt("message_id", xa7Var.j1());
            yv1 yv1Var = new yv1(bundle);
            J3(yv1Var, xa7Var);
            presentFragment(yv1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(aje.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 != null) {
            int M2 = M2();
            int i = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i < ym3VarArr.length) {
                    ym3 ym3Var = ym3VarArr[i];
                    if (ym3Var != null) {
                        vm3 vm3Var = ym3Var.a;
                        vm3Var.setPadding(0, vm3Var.j3, 0, M2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void V3(int i) {
        Object obj;
        qzc qzcVar;
        d5a d5aVar = this.G0.u0;
        if (i >= d5aVar.d0 && i < d5aVar.e0) {
            d3f G = d5aVar.G(i);
            if (G != null) {
                obj = G.H;
            } else {
                obj = null;
            }
        } else {
            obj = Boolean.FALSE;
        }
        if (obj instanceof qzc) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ki6.M0(2131754133, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.a0(null, null, 2131754132, "\"" + n6f.r(qzcVar) + "\"");
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.j(ki6.M0(2131745885, null), new e92(this, (qzc) obj, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        ym3[] ym3VarArr = this.i0;
        if (ym3VarArr != null && !this.X1) {
            for (ym3 ym3Var : ym3VarArr) {
                if (ym3Var.getVisibility() == 0) {
                    if (z) {
                        al3 al3Var = ym3Var.y;
                        al3Var.D();
                        al3Var.A = true;
                    }
                    ym3Var.b(z);
                    T2(ym3Var);
                }
            }
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null && nm3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        tb2 tb2Var = this.D1;
        if (tb2Var != null) {
            tb2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f));
        }
    }

    public final void W3(ym3 ym3Var, View view, int i) {
        int i2;
        w6d w6dVar;
        if (view instanceof id5) {
            return;
        }
        boolean z = view instanceof xi3;
        if (z) {
            xi3 xi3Var = (xi3) view;
            if (xi3Var.r2) {
                q5(xi3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, ym3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof tfe)) {
            ym3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = du2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            nj5 nj5Var = new nj5(m);
            nj5Var.a0 = new dl3(this);
            presentFragment(nj5Var);
            return;
        }
        if ((view instanceof yn3) && ((i2 = ym3Var.s) == 7 || i2 == 8)) {
            in3 in3Var = (in3) ym3Var.d.Q.get(0);
            if (in3Var != null && in3Var.a == 17) {
                w6dVar = in3Var.i;
            } else {
                w6dVar = null;
            }
            if (w6dVar != null) {
                ni7 ni7Var = getMessagesController().Q[ym3Var.s - 7];
                if (ni7Var != null) {
                    int i5 = ni7Var.a;
                    ?? d01Var = new d01(this, false);
                    d01Var.S1 = -1;
                    d01Var.W1 = "";
                    d01Var.X1 = new ArrayList();
                    d01Var.Z1 = "";
                    d01Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    d01Var.c2 = arrayList;
                    d01Var.t2 = -1;
                    d01Var.w2 = -5;
                    d01Var.S1 = i5;
                    d01Var.U1 = w6dVar;
                    arrayList.clear();
                    d01Var.a2 = w6dVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((ni7) arrayList2.get(i4)).a == i5) {
                                d01Var.W1 = ((ni7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    d01Var.W0();
                    showDialog(d01Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((xi3) view).c2;
            nm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, ym3Var.d);
    }

    public final void W4(ym3 ym3Var) {
        int i;
        kp4 kp4Var;
        if (ym3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ym3Var.d.w;
        if (ym3Var.s == 0 && F3() && ym3Var.a.getChildCount() == 0 && ym3Var.w == 2) {
            ((tb6) ym3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        ym3Var.d.getClass();
        ym3Var.d.Q();
        int b = ym3Var.d.b();
        if (b == 1 && i2 == 1 && ym3Var.d.d(0) == 5) {
            ym3Var.b(true);
        } else {
            ym3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                ym3Var.H.b(i2);
            }
        }
        try {
            vm3 vm3Var = ym3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                kp4Var = ym3Var.x;
            } else {
                kp4Var = null;
            }
            vm3Var.setEmptyView(kp4Var);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        T2(ym3Var);
    }

    public final void X2() {
        int i;
        ym3 ym3Var;
        boolean z = true;
        float w3 = w3(true);
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            if (nm3Var.getAlpha() == w3) {
                z = false;
            }
            float V1 = nm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            nm3 nm3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            nm3Var2.setVisibility(i);
            if (z && (ym3Var = this.i0[0]) != null) {
                ym3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).w()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(wl7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (gj7.w1(this.currentAccount).B2()) {
            jog.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(du2.m("destroyAfterSelect", true)));
        }
    }

    public final void X4() {
        boolean z;
        float f = 0.0f;
        if (this.R != 0.0f && !(z = this.O)) {
            if (z) {
                f = -y3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
            animatorSet.setInterpolator(h63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float V1 = nm.V1(0.2f, 1.0f, f);
        ll3 ll3Var = this.H1;
        int i3 = 8;
        if (ll3Var != null) {
            ll3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            ll3 ll3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ll3Var2.setVisibility(i2);
        }
        tb2 tb2Var = this.D1;
        if (tb2Var != null) {
            tb2Var.setAlpha(f);
            tb2 tb2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            tb2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        gj7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        qu4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(ze[] zeVarArr) {
        cr2.e(zeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        tl3 tl3Var = this.K3;
        if (tl3Var != null && tl3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -nm.M(81.0f);
        } else {
            i2 = 0;
        }
        ym3[] ym3VarArr = this.i0;
        if (z) {
            m27 m27Var = ym3VarArr[0].r;
            m27Var.b = 1;
            m27Var.d(i, i2, false, false);
            X4();
            return;
        }
        ym3VarArr[0].c.g1(i, i2);
        X4();
    }

    @Override
    public final void a0(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (fna.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sy6.e0(this.currentAccount).H;
                    String x0 = PremiumPreviewFragment.x0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            og4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            animatedVectorDrawable.reset();
        }
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qu4.d(this.k0, emb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ze zeVar, TLObject tLObject, qzc qzcVar, tub tubVar, long j, TLRPC.TL_error tL_error, svd svdVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((xad) tLObject).confirm_text;
            tu tuVar = new tu(this, j, (byte) 13);
            Pattern pattern = qk.a;
            if (getParentActivity() != null) {
                if (tubVar != null || qzcVar != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = b6f.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    cke.X(textView, aje.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (ki6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    sd0 sd0Var = new sd0((wie) null);
                    sd0Var.s(nm.M(12.0f));
                    cg0 cg0Var = new cg0(parentActivity);
                    cg0Var.setRoundRadius(nm.M(20.0f));
                    if (ki6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(cg0Var, nqh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    rh4.w(textView2, aje.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (ki6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(ki6.M0(2131748887, null));
                    boolean z = ki6.a0;
                    if (z) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i8 = i4 | 48;
                    if (z) {
                        i5 = 21;
                    } else {
                        i5 = 76;
                    }
                    float f = i5;
                    if (z) {
                        i6 = 76;
                    } else {
                        i6 = 21;
                    }
                    frameLayout.addView(textView2, nqh.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (ki6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, nqh.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (qzcVar != null) {
                        if (n6f.B(qzcVar)) {
                            sd0Var.p = 0.8f;
                            sd0Var.f(12);
                            cg0Var.m(null, null, sd0Var, qzcVar);
                        } else if (qzcVar.id == e2) {
                            sd0Var.p = 0.8f;
                            sd0Var.f(1);
                            cg0Var.m(null, null, sd0Var, qzcVar);
                        } else {
                            sd0Var.p = 1.0f;
                            sd0Var.p(qzcVar);
                            cg0Var.g(qzcVar, sd0Var);
                        }
                    } else {
                        sd0Var.o(tubVar);
                        cg0Var.g(tubVar, sd0Var);
                    }
                    textView.setText(nm.X2(str));
                    alertDialog$Builder.j(ki6.M0(2131748907, null), new l0(tuVar, (byte) 14));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        qk.c0(this.currentAccount, tL_error, this, svdVar, new Object[0]);
        getNotificationCenter().k(yv7.x1, Long.valueOf(j), svdVar, tL_error);
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        u4a u4aVar = this.c0;
        if (u4aVar != null) {
            u4aVar.b(true);
        }
        mm3 mm3Var = this.b0;
        if (mm3Var != null) {
            mm3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Rk));
        hashSet.add(Integer.valueOf(aje.Qk));
        hashSet.add(Integer.valueOf(aje.Vk));
        hashSet.add(Integer.valueOf(aje.Uk));
        hashSet.add(Integer.valueOf(aje.Tk));
        hashSet.add(Integer.valueOf(aje.Sk));
        hashSet.add(Integer.valueOf(aje.Li));
        hashSet.add(Integer.valueOf(aje.a8));
        hashSet.add(Integer.valueOf(aje.He));
        hashSet.add(Integer.valueOf(aje.Bj));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.Ge));
        hashSet.add(Integer.valueOf(aje.Fe));
        hashSet.add(Integer.valueOf(aje.Ee));
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.N8));
        hashSet.add(Integer.valueOf(aje.Z8));
        hashSet.add(Integer.valueOf(aje.Q8));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.O8));
        hashSet.add(Integer.valueOf(aje.M9));
        hashSet.add(Integer.valueOf(aje.L9));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.Y8));
        hashSet.add(Integer.valueOf(aje.X8));
        hashSet.add(Integer.valueOf(aje.W8));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.G7));
        hashSet.add(Integer.valueOf(aje.H7));
        hashSet.add(Integer.valueOf(aje.b9));
        hashSet.add(Integer.valueOf(aje.h9));
        hashSet.add(Integer.valueOf(aje.f9));
        hashSet.add(Integer.valueOf(aje.S8));
        hashSet.add(Integer.valueOf(aje.i9));
        hashSet.add(Integer.valueOf(aje.d9));
        hashSet.add(Integer.valueOf(aje.e9));
        hashSet.add(Integer.valueOf(aje.F7));
        hashSet.add(Integer.valueOf(aje.V7));
        hashSet.add(Integer.valueOf(aje.U7));
        hashSet.add(Integer.valueOf(aje.T7));
        hashSet.add(Integer.valueOf(aje.S7));
        hashSet.add(Integer.valueOf(aje.R7));
        hashSet.add(Integer.valueOf(aje.Q7));
        hashSet.add(Integer.valueOf(aje.P7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.E7));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.ik));
        hashSet.add(Integer.valueOf(aje.T5));
        hashSet.add(Integer.valueOf(aje.v9));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.s9));
        hashSet.add(Integer.valueOf(aje.r9));
        hashSet.add(Integer.valueOf(aje.q9));
        hashSet.add(Integer.valueOf(aje.p9));
        hashSet.add(Integer.valueOf(aje.o9));
        hashSet.add(Integer.valueOf(aje.n9));
        hashSet.add(Integer.valueOf(aje.m9));
        hashSet.add(Integer.valueOf(aje.l9));
        hashSet.add(Integer.valueOf(aje.k9));
        hashSet.add(Integer.valueOf(aje.j9));
        hashSet.add(Integer.valueOf(aje.c9));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.V8));
        hashSet.add(Integer.valueOf(aje.U8));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.O9));
        hashSet.add(Integer.valueOf(aje.N9));
        hashSet.add(Integer.valueOf(aje.qi));
        hashSet.add(Integer.valueOf(aje.C5));
        hashSet.add(Integer.valueOf(aje.y8));
        hashSet.add(Integer.valueOf(aje.A8));
    }

    public final void b3() {
        float f;
        if (fna.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        qu4.d(this.j0, emb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        ym3[] ym3VarArr;
        this.g0 = f;
        for (ym3 ym3Var : this.i0) {
            vm3 vm3Var = ym3Var.a;
            for (int i = 0; i < vm3Var.getChildCount(); i++) {
                View childAt = vm3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= ym3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        float f;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qu4.d(this.n0, emb.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ql3Var.invalidate();
        }
    }

    public final void c4() {
        if (this.i0 == null) {
            return;
        }
        if (!this.X1 && !this.isPaused) {
            this.V3 = false;
            getMessagesController().o5(null);
            V4(false);
            return;
        }
        this.V3 = true;
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 != null && this.X1 != z) {
            if (z) {
                this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
            } else {
                this.W1 = null;
            }
            this.X1 = z;
            ym3 ym3Var = this.i0[0];
            ym3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = ym3Var.a.g0();
                ym3[] ym3VarArr = this.i0;
                if (g0) {
                    ym3VarArr[0].a.post(new bk3(this, (byte) 0));
                } else {
                    ym3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        nm3 nm3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (nm3Var = this.D0) != null && nm3Var.getVisibility() == 0 && this.D0.O > 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean closeLastFragment() {
        if (this.K3.c()) {
            this.K3.a();
            hm3 hm3Var = this.G0;
            if (hm3Var != null) {
                hm3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        y30 y30Var = new y30(this, context, this.resourceProvider, (byte) 1);
        y30Var.setAllowOverlayTitle(true);
        y30Var.K0 = true;
        if (y30Var.J0 == null) {
            a6 a6Var = new a6(y30Var.getContext(), (byte) 0);
            y30Var.J0 = a6Var;
            y30Var.addView(a6Var);
        }
        cke.l(y30Var, 3, aje.n8, getResourceProvider());
        cke.a(y30Var, aje.t8, getResourceProvider(), true);
        cke.l(y30Var, 1, aje.p8, getResourceProvider());
        cke.b(y30Var, aje.s8, getResourceProvider(), true);
        if (y30Var.D1 == null) {
            b6 b6Var = new b6(y30Var, y30Var.getContext(), y30Var.N0, y30Var.S0);
            y30Var.D1 = b6Var;
            b6Var.setClipChildren(false);
            y30Var.addView(y30Var.D1);
        }
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(nm.M(4.0f));
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-nm.M(3.0f));
        if (!this.inPreviewMode && (!nm.S1() || this.b3 == 0 || N3())) {
            return y30Var;
        }
        y30Var.setOccupyStatusBar(false);
        return y30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        qu4.d(this.p0, emb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, g16 g16Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            g16Var.v();
            if (getParentActivity() == null) {
                return;
            }
            tm3 tm3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            jl3 jl3Var = this.G1;
            if (jl3Var != null) {
                charSequence = jl3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.P0(i);
            zm3 zm3Var = new zm3(this.arguments);
            zm3Var.H2 = tm3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    zm3Var.I2 = null;
                } else {
                    zm3Var.I2 = arrayList;
                    zm3Var.J2 = null;
                    zm3Var.R2 = false;
                    if (zm3Var.G1 != null) {
                        zm3Var.K2(charSequence);
                    } else {
                        zm3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                zm3Var.g5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    zm3Var.K2 = null;
                } else {
                    zm3Var.K2 = charSequence2;
                    zm3Var.J2 = null;
                    zm3Var.I2 = null;
                    if (zm3Var.G1 != null) {
                        zm3Var.K2(charSequence);
                    } else {
                        zm3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.v0(zm3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        ym3 ym3Var;
        if (fna.o() > 1 && crh.e(32768)) {
            ym3[] ym3VarArr = this.i0;
            if (z) {
                if (ym3VarArr != null && (ym3Var = ym3VarArr[0]) != null) {
                    ym3Var.setLayerType(2, null);
                    this.i0[0].setClipChildren(false);
                    this.i0[0].setClipToPadding(false);
                    this.i0[0].a.setClipChildren(false);
                }
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setLayerType(2, null);
                }
                View view = this.fragmentView;
                if (view != null) {
                    ((ViewGroup) view).setClipChildren(false);
                    this.fragmentView.requestLayout();
                    return;
                }
                return;
            }
            if (ym3VarArr != null) {
                int i = 0;
                while (true) {
                    ym3[] ym3VarArr2 = this.i0;
                    if (i >= ym3VarArr2.length) {
                        break;
                    }
                    ym3 ym3Var2 = ym3VarArr2[i];
                    if (ym3Var2 != null) {
                        ym3Var2.setLayerType(0, null);
                        ym3Var2.setClipChildren(true);
                        ym3Var2.setClipToPadding(true);
                        ym3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            ql3 ql3Var = this.I0;
            if (ql3Var != null) {
                ql3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ny0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        tl3 tl3Var;
        ub ubVar;
        nm3 nm3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((tl3Var = this.K3) == null || !tl3Var.c()) && (((ubVar = this.O0) == null || ubVar.getVisibility() != 0) && ((nm3Var = this.D0) == null || !nm3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                nm3 nm3Var2 = this.D0;
                if (nm3Var2 != null && nm3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                nm3 nm3Var3 = this.D0;
                if (nm3Var3 != null && nm3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                fna.m(this.currentAccount);
                if (z) {
                    if (!z3 || z2) {
                    }
                } else {
                    return z2;
                }
            }
            return true;
        }
        return false;
    }

    public final void e3() {
        boolean z;
        ub ubVar;
        if (!this.o2 && ((ubVar = this.O0) == null || ubVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        yd3 yd3Var = this.N3;
        if (yd3Var != null) {
            ((dq6) yd3Var.b).I.a(z, true);
        }
    }

    public final void e4() {
        gj7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        ym3[] ym3VarArr = this.i0;
        int i = 0;
        if (ym3VarArr != null) {
            int paddingTop = ym3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i2 >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            n41 n41Var = this.t3;
            if (n41Var != null) {
                n41Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                lo loVar = this.J3;
                float f2 = (int) f;
                float f3 = loVar.f;
                loVar.h = f2;
                loVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(trh.a(currentActionBarHeight, 0.0f, 1.0f));
                lo loVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                loVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    public final void f3() {
        Z2();
        qu4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            gj7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (fna.o() != 0) {
            crh.e(32768);
        }
        w5();
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745268;
        } else {
            i = 2131745375;
        }
        String M0 = ki6.M0(i, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().o0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            S4(arrayList, i, false, false, hashSet2);
            gj7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(yv7.r, Boolean.TRUE);
            getMessagesController().H(this.b3);
            int i2 = this.b3;
            if (i2 != 0 && v3(this.currentAccount, this.i0[0].s, i2, false).size() == 0) {
                this.i0[0].a.setEmptyView(null);
                this.i0[0].x.setVisibility(4);
                finishFragment();
                return;
            }
            return;
        }
        S4(arrayList, i, false, false, null);
    }

    public final void g5(CharSequence charSequence, String str) {
        if (str != null && !str.isEmpty()) {
            this.J2 = str;
            this.K2 = null;
            this.I2 = null;
            if (this.G1 != null) {
                K2(charSequence);
                return;
            } else {
                this.e4 = charSequence;
                return;
            }
        }
        this.J2 = null;
        this.K2 = null;
    }

    @Override
    public final er5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return er5.b;
        }
        return er5.a;
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        int i;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        if (getLayoutContainer() != null && getLayoutContainer().getMeasuredWidth() > 0) {
            i = (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        } else {
            i = 150;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new ek3(this, (byte) 1));
        this.j4.setInterpolator(h63.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - trh.a(((-this.R) - y3()) / nm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        mm3 mm3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        mm3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(int i, long j, tub tubVar, boolean z, boolean z2) {
        tub tubVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && pe2.T(tubVar)) {
            tubVar2 = tubVar;
            if (!tubVar2.megagroup || pe2.t0(tubVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            tubVar2 = tubVar;
        }
        if (i == 102 && (i5 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i5, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i6 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i4 = 0;
                while (i4 < this.W1.size()) {
                    if (((yxb) this.W1.get(i4)).id == j) {
                        break;
                    }
                    i4++;
                }
            }
            i4 = -1;
            P2();
            i2 = i4;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            if (i == 103) {
                i3 = 0;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = 95;
            }
            D3.j(i3, j, new kk3(this, i, j, tubVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i7 = 0;
        while (true) {
            if (i7 >= arrayList2.size()) {
                break;
            } else if (((yxb) arrayList2.get(i7)).id == j) {
                i6 = i7;
                break;
            } else {
                i7++;
            }
        }
        if (i == 102) {
            if (i2 >= 0 && i6 < 0 && (arrayList = this.W1) != null) {
                arrayList.remove(i2);
                this.i0[0].y.D();
                this.i0[0].b(true);
                return;
            }
            c5(false, true);
        }
    }

    public final void h5(float f) {
        if (fna.o() <= 0) {
            boolean z = y21.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (fna.o() > 1 && crh.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-nm.M(40.0f));
                ql3 ql3Var = this.I0;
                if (ql3Var != null) {
                    ql3Var.setTranslationX(f2);
                }
                mm3 mm3Var = this.b0;
                if (mm3Var != null) {
                    mm3Var.setTranslationX(f2);
                }
                tl3 tl3Var = this.K3;
                if (tl3Var != null && tl3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-nm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            ql3 ql3Var2 = this.I0;
            if (ql3Var2 != null) {
                ql3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            mm3 mm3Var2 = this.b0;
            if (mm3Var2 != null) {
                mm3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            tl3 tl3Var2 = this.K3;
            if (tl3Var2 != null && tl3Var2.getFragmentView() != null) {
                if (!this.H) {
                    this.K3.getFragmentView().setScaleX(f5);
                    this.K3.getFragmentView().setScaleY(f5);
                    this.K3.getFragmentView().setTranslationX(f4);
                }
                this.K3.getFragmentView().setPivotX(0.0f);
                this.K3.getFragmentView().setPivotY(0.0f);
            }
        }
    }

    public final void i3() {
        int i;
        float f;
        int i2;
        int i3 = 8;
        if (this.d0 != null) {
            if (this.e0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float f2 = f * this.b.e;
            float V1 = nm.V1(0.98f, 1.0f, f2);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f2);
            i4a i4aVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            i4aVar.setVisibility(i2);
        }
        sff sffVar = this.e0;
        fo0 fo0Var = this.s;
        if (sffVar != null) {
            float f3 = 1.0f - fo0Var.e;
            sffVar.setAlpha(f3);
            sff sffVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            sffVar2.setVisibility(i);
        }
        mm4 mm4Var = this.f0;
        if (mm4Var != null) {
            float f4 = fo0Var.e;
            mm4Var.setAlpha(f4);
            mm4 mm4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            mm4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", b6f.h(this.currentAccount).e());
        presentFragment(new yv1(bundle));
    }

    public final void i5(ym3 ym3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            ym3Var.a.setViewsOffset(f);
            vm3 vm3Var = ym3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            vm3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > nm.M(90.0f) && !this.Y) {
                ql3 ql3Var = this.I0;
                ValueAnimator valueAnimator = ql3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    ql3Var.i(ql3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new nk3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        tl3 tl3Var;
        if (!this.o2 && (tl3Var = this.K3) != null && tl3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (ro2.h(getThemedColor(aje.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        int i;
        int i2;
        if (this.G0 != null && this.actionBar != null) {
            int i3 = nm.n;
            int M = nm.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = nm.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            cn3 cn3Var = this.O1;
            if (cn3Var != null) {
                i2 = (int) cn3Var.c(nm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            hm3 hm3Var = this.G0;
            SparseArray sparseArray = hm3Var.h;
            hm3Var.Z0 = i7;
            hm3Var.a1 = i3;
            sc8 sc8Var = hm3Var.e0;
            if (z) {
                sc8Var.y1(0, i7, 0, i3);
            } else {
                sc8Var.setPadding(0, i7, 0, i3);
            }
            hm3Var.S0.j(hm3Var.Z0, hm3Var.a1, z);
            c5a c5aVar = hm3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c5aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = hm3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != hm3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = hm3Var.a1;
                c5aVar.requestLayout();
            }
            p5a.Q(hm3Var.l0, hm3Var.o0, hm3Var.Z0, hm3Var.a1, z);
            p5a.Q(hm3Var.q0, hm3Var.t0, hm3Var.Z0, hm3Var.a1, z);
            p5a.Q(hm3Var.x0, hm3Var.A0, hm3Var.Z0, hm3Var.a1, z);
            zr8 zr8Var = hm3Var.v0;
            int i10 = hm3Var.Z0;
            int i11 = hm3Var.a1;
            zr8Var.setClipToPadding(false);
            t4f t4fVar = zr8Var.c;
            zr8Var.N = z;
            zr8Var.setPadding(0, i10, 0, i11);
            if (z) {
                t4fVar.y1(0, i10, 0, i11);
            } else {
                t4fVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) t4fVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            zr8Var.N = false;
            e4a e4aVar = hm3Var.M0;
            if (e4aVar != null) {
                e4aVar.b(hm3Var.Z0, hm3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof ul4) {
                    ((ul4) view).j(hm3Var.Z0, hm3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < hm3Var.getChildCount(); i13++) {
                if (hm3Var.getChildAt(i13) instanceof ul4) {
                    ((ul4) hm3Var.getChildAt(i13)).j(hm3Var.Z0, hm3Var.a1, z);
                }
            }
        }
    }

    public final void j4(ppb ppbVar, LaunchActivity launchActivity) {
        ppbVar.side_menu_disclaimer_needed = false;
        ppbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, ppbVar, null, true);
        sy6 e0 = sy6.e0(this.currentAccount);
        wpb wpbVar = e0.b;
        if (wpbVar != null) {
            e0.getMessagesStorage().a.b(new xd7(e0, wpbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5() {
        getContactsController().B();
        kt ktVar = new kt(getParentActivity(), this.currentAccount, getResourceProvider(), new zg3(this, r1, (byte) 3), new ed3(r1, (byte) 6));
        dz0 j = vs8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ktVar;
        j.V0 = (byte) 49;
        j.show();
        dz0[] dz0VarArr = {j};
        j.F(aje.b5);
    }

    @Override
    public final d75 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = nm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(ppb ppbVar, LaunchActivity launchActivity) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gj7.w1(this.currentAccount).s1(ppbVar.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, ppbVar, launchActivity, (byte) 22), 66);
    }

    public final boolean k5(defpackage.xi3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.k5(xi3):boolean");
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(ppb ppbVar, LaunchActivity launchActivity) {
        if (!ppbVar.inactive && !ppbVar.side_menu_disclaimer_needed) {
            LaunchActivity.H0(launchActivity, this.currentAccount, ppbVar, null, true);
        } else {
            wa7.U(getParentActivity(), new sh7(this, ppbVar, launchActivity, (byte) 15), null);
        }
    }

    public final void l5(boolean z) {
        float f;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.q0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        r7 r7Var2 = this.q0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(r7Var2, property, f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new zl3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void m3() {
        if (nm.S1()) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(ppb ppbVar) {
        ny0.l(this.currentAccount, ppbVar.bot_id, null);
    }

    public final void m5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().V0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("filterhint", false)) {
                g1.edit().putBoolean("filterhint", true).apply();
                nm.i3(new bk3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.r0) {
            aVar.t(true);
            this.v3 = false;
            A5(true, true);
        }
    }

    public final void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    public final void n5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.n5():void");
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 v = this.actionBar.v(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ff0(true));
            cke.s(this.l1, aje.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = aje.t8;
            cke.R(imageView2, aje.d0(getThemedColor(i), 1, -1), null, cke.M(i), getResourceProvider());
            this.l1.setOnClickListener(new gk3(this, (byte) 5));
            v.addView(this.l1, nqh.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(nm.o());
        this.m1.setTextColor(getThemedColor(aje.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        v.addView(numberTextView2, nqh.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new q52((byte) 3));
        this.p1 = v.f(100, 2131232308, nm.M(48.0f));
        this.q1 = v.f(104, 2131232271, nm.M(48.0f));
        this.r1 = v.f(107, 2131232066, nm.M(48.0f));
        this.o1 = v.g(102, 2131232123, nm.M(48.0f), ki6.M0(2131751521, null));
        r7 g = v.g(0, 2131231253, nm.M(48.0f), ki6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), nqh.o(5, -1));
        this.v1 = g.e(105, 2131232066, ki6.M0(2131754125, null));
        this.s1 = g.e(108, 2131232308, ki6.M0(2131751376, null));
        this.t1 = g.e(109, 2131232061, ki6.M0(2131750735, null));
        this.u1 = g.e(110, 2131232344, ki6.M0(2131750633, null));
        this.x1 = g.e(101, 2131232230, ki6.M0(2131748320, null));
        this.w1 = g.e(103, 2131232107, ki6.M0(2131752012, null));
        this.y1 = g.e(106, 2131232082, ki6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new lk3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        nm.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131748961, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.M0(2131748962, null));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131749192, null), new hk3(this, (byte) 5));
                    showDialog(zeVar, new dk3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (this.K3.c() && this.K3.getFragment().onBackPressed(z)) {
            if (z) {
                this.K3.a();
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.S();
                    return false;
                }
            }
        } else {
            g16 g16Var = this.P0;
            if (g16Var != null) {
                if (z) {
                    g16Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                nm3 nm3Var = this.D0;
                if (nm3Var != null && nm3Var.n) {
                    if (z) {
                        nm3Var.setIsEditing(false);
                        l5(false);
                        return false;
                    }
                } else {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar != null && aVar.D()) {
                        if (z) {
                            hm3 hm3Var2 = this.G0;
                            if (hm3Var2 != null && hm3Var2.getVisibility() == 0) {
                                this.G0.R(false);
                            }
                            H3(true);
                            return false;
                        }
                    } else if (this.b.f) {
                        if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else {
                        nm3 nm3Var2 = this.D0;
                        if (nm3Var2 != null && nm3Var2.getVisibility() == 0 && !this.m3) {
                            nm3 nm3Var3 = this.D0;
                            if (!nm3Var3.T && !this.r3) {
                                ArrayList arrayList = nm3Var3.h;
                                if (!arrayList.isEmpty() && nm3Var3.P != ((wk4) arrayList.get(0)).a) {
                                    if (z) {
                                        nm3 nm3Var4 = this.D0;
                                        ArrayList arrayList2 = nm3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            nm3Var4.i((wk4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        jl3 jl3Var = this.G1;
                        if (jl3Var != null && jl3Var.Z0()) {
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else {
                            ql3 ql3Var = this.I0;
                            if (ql3Var.S == 0 && ql3Var.W.K0() != 0) {
                                ql3Var.h.E0(0);
                                return false;
                            }
                            return super.onBackPressed(z);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        ub ubVar;
        nm3 nm3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (nm3Var = this.D0) != null && nm3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = gj7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                gj7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (hx2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        nm.i3(new nk3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ze zeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (zeVar = this.Y1) != null && dialog == zeVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        int i2 = 0;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = gj7.h1().getBoolean("askAboutContacts", true);
            fna.t();
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new fha(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(yv7.r4);
            if (!this.q2) {
                this.O3.d(yv7.R4);
                this.O3.d(yv7.J4);
                this.O3.b(yv7.S2);
                this.O3.b(yv7.f2);
            }
            fha fhaVar = this.O3;
            fhaVar.b(yv7.r);
            fhaVar.b(yv7.P2);
            fhaVar.b(yv7.Q2);
            fhaVar.b(yv7.R2);
            fhaVar.b(2);
            fhaVar.b(yv7.a0);
            fhaVar.b(yv7.N);
            fhaVar.b(yv7.J2);
            fhaVar.b(yv7.j0);
            fhaVar.b(yv7.h0);
            fhaVar.b(yv7.I);
            fhaVar.b(yv7.J);
            fhaVar.b(yv7.L);
            fhaVar.b(yv7.R0);
            fhaVar.b(yv7.u0);
            fhaVar.b(yv7.z5);
            fhaVar.b(yv7.U0);
            fhaVar.b(yv7.V1);
            fhaVar.b(yv7.k5);
            fhaVar.b(yv7.L2);
            fhaVar.b(yv7.f0);
            fhaVar.b(yv7.u1);
            fhaVar.b(yv7.h5);
            fhaVar.b(yv7.i5);
            fhaVar.b(yv7.M);
            fhaVar.b(yv7.v5);
            fhaVar.b(yv7.o5);
            this.O3.d(yv7.p0);
        }
        fha fhaVar2 = this.O3;
        fhaVar2.b(yv7.v);
        fhaVar2.b(yv7.b5);
        fhaVar2.b(yv7.j5);
        fhaVar2.b(yv7.V);
        fhaVar2.b(yv7.U4);
        fhaVar2.b(yv7.C5);
        fhaVar2.b(yv7.E5);
        fhaVar2.b(yv7.c3);
        fhaVar2.b(yv7.g3);
        fhaVar2.b(yv7.p5);
        fhaVar2.b(yv7.E3);
        fhaVar2.b(yv7.G3);
        fhaVar2.b(yv7.b6);
        fhaVar2.b(yv7.c6);
        fhaVar2.b(yv7.W3);
        fhaVar2.b(yv7.X3);
        if (this.W0 == 0) {
            this.O3.b(yv7.I5);
            this.O3.b(yv7.R1);
        }
        F4(getAccountInstance());
        deb S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new wxd((byte) 7), new hdb(S1, (byte) 4));
            }
        }
        getMessagesController().o3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            db3 db3Var = this.a4;
            if (db3Var.getParent() != null) {
                ((ViewGroup) db3Var.getParent()).removeView(db3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            deb S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            s1a J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().j3(0, this.d3, true);
        }
        ml0 a = ml0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            if (j2 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = y21.a;
                if (j3 > 43200000) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                if (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new hkd((byte) 22), new fg(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = nm.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        nm.r(this.W3);
        nm.r(this.T3);
        this.S3.w();
        super.onFragmentDestroy();
        fha fhaVar = this.O3;
        if (fhaVar != null) {
            fhaVar.a();
            this.O3 = null;
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.m1();
        }
        ana anaVar = this.L2;
        if (anaVar != null) {
            anaVar.j();
        }
        zg3 zg3Var = this.M2;
        if (zg3Var != null) {
            nm.r(zg3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = yt1.m1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            jl3 jl3Var = this.G1;
            int i = 0;
            if (jl3Var != null && jl3Var.Z0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    ym3[] ym3VarArr = this.i0;
                    if (i >= ym3VarArr.length) {
                        break;
                    }
                    ym3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    n41 n41Var = this.t3;
                    if (n41Var != null) {
                        n41Var.l();
                    }
                }
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                n41 n41Var2 = this.t3;
                if (n41Var2 != null) {
                    n41Var2.l();
                }
            }
            hm3 hm3Var2 = this.G0;
            if (hm3Var2 != null) {
                hm3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        nm.r(this.T3);
        this.S3.w();
        n41 n41Var = this.W;
        if (n41Var != null) {
            n41Var.b();
            this.W = null;
        }
        tl3 tl3Var = this.K3;
        if (tl3Var != null) {
            tl3Var.r = true;
            am3 am3Var = tl3Var.a;
            if (am3Var != null) {
                am3Var.onPause();
            }
        }
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i < ym3VarArr.length) {
                ym3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dd0 dd0Var;
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2) {
                    String str = strArr[i2];
                    str.getClass();
                    char c = 65535;
                    switch (str.hashCode()) {
                        case -1925850455:
                            if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1365911975:
                            if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1977429404:
                            if (str.equals("android.permission.READ_CONTACTS")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            if (iArr[i2] == 0) {
                                xx7.n(this.currentAccount).Y();
                                break;
                            } else {
                                ix7.z0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                xt5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                nm.h3(new nk3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = gj7.h1().edit();
                                this.Z1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.E0) {
                this.E0 = false;
                m5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (dd0Var = FilesMigrationService.e) != null) {
                dd0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        zm3 zm3Var;
        ym3 ym3Var;
        gl3 gl3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        i5a i5aVar;
        ub ubVar;
        super.onResume();
        E4();
        ql3 ql3Var = this.I0;
        char c = 0;
        if (ql3Var != null) {
            ArrayList arrayList = ql3Var.y;
            deb debVar = ql3Var.s;
            debVar.l(debVar.g);
            debVar.l(debVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                nic x = debVar.x(((wj3) arrayList.get(i)).c);
                if (x != null) {
                    debVar.Z(x);
                }
            }
        }
        tl3 tl3Var = this.K3;
        if (tl3Var != null) {
            tl3Var.r = false;
            am3 am3Var = tl3Var.a;
            if (am3Var != null) {
                am3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i2 >= ym3VarArr.length) {
                    break;
                }
                ym3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().o5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    ym3[] ym3VarArr2 = this.i0;
                    if (i3 >= ym3VarArr2.length) {
                        break;
                    }
                    ym3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        hm3 hm3Var = this.G0;
        if (hm3Var != null && (i5aVar = hm3Var.h0) != null) {
            i5aVar.f();
        }
        if (!this.y2 && getUserConfig().d0 != null) {
            z = false;
        } else {
            z = true;
        }
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i4 = Build.VERSION.SDK_INT;
                if ((i4 <= 28 || y21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zm3Var = this;
                sw2 sw2Var = new sw2(zm3Var, z4, z2, z3, parentActivity);
                if (zm3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                nm.i3(sw2Var, j);
            } else {
                zm3Var = this;
            }
        } else {
            zm3Var = this;
            if (!zm3Var.q2 && zm3Var.b3 == 0 && zm3Var.d3 == 0 && v2i.b() && !v2i.a()) {
                if (zm3Var.getParentActivity() != null) {
                    if (!gj7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
                        int i5 = aje.F5;
                        alertDialog$Builder.l(2131624136, 72, zm3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, zm3Var.getResourceProvider());
                        String M0 = ki6.M0(2131746863, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new hk3(zm3Var, (byte) 8));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), new hc3((byte) 22));
                        zm3Var.showDialog(zeVar);
                    }
                } else {
                    return;
                }
            } else if (zm3Var.b3 == 0 && zm3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (zm3Var.getParentActivity() != null) {
                    if (!gj7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zm3Var.getParentActivity());
                        int i6 = aje.F5;
                        alertDialog$Builder2.l(2131624136, 72, zm3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, zm3Var.getResourceProvider());
                        String M02 = ki6.M0(2131746879, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.X = M02;
                        alertDialog$Builder2.j(ki6.M0(2131746865, null), new hk3(zm3Var, (byte) 9));
                        alertDialog$Builder2.g(ki6.M0(2131751695, null), new hc3((byte) 23));
                        zm3Var.showDialog(zeVar2);
                    }
                } else {
                    return;
                }
            }
        }
        zm3Var.m5();
        if (zm3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                ym3[] ym3VarArr3 = zm3Var.i0;
                if (i7 >= ym3VarArr3.length) {
                    break;
                }
                ym3 ym3Var2 = ym3VarArr3[i7];
                if (ym3Var2.s == 0 && ym3Var2.w == 2 && ym3Var2.c.K0() == 0 && zm3Var.F3()) {
                    zm3Var.i0[i7].c.g1(1, (int) zm3Var.R);
                }
                ym3[] ym3VarArr4 = zm3Var.i0;
                if (i7 == 0) {
                    ym3VarArr4[i7].d.getClass();
                } else {
                    ym3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        zm3Var.o5();
        zm3Var.setBulletinDelegate(new tz(zm3Var, (byte) 10));
        if (zm3Var.v3) {
            nm.a3(zm3Var.getParentActivity(), zm3Var.classGuid);
        }
        zm3Var.O5(0, false);
        zm3Var.E5(false, true);
        zm3Var.M5(false);
        zm3Var.U2();
        zm3Var.e3();
        if (zm3Var.D0 != null && (ym3Var = zm3Var.i0[0]) != null && (gl3Var = ym3Var.d) != null) {
            int i8 = gl3Var.h;
            if (i8 == 7 || i8 == 8) {
                ni7[] ni7VarArr = zm3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                ni7 ni7Var = ni7VarArr[c];
                if (ni7Var != null) {
                    zm3Var.D0.k(ni7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (fna.o() <= 0) {
            boolean z2 = y21.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(aje.X5));
            O2();
            z5();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ub ubVar;
        zm3 zm3Var;
        tl3 tl3Var = this.K3;
        if (tl3Var != null && tl3Var.c()) {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        }
        if (!z && (zm3Var = this.c3) != null) {
            zm3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tl3 tl3Var = this.K3;
        if (tl3Var != null && tl3Var.c()) {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            ub ubVar = this.O0;
            if (ubVar != null && ubVar.getVisibility() == 0) {
                ub ubVar2 = this.O0;
                if (z) {
                    ubVar2.setAlpha(1.0f - f);
                } else {
                    ubVar2.setAlpha(f);
                }
            }
        }
        e3();
    }

    public final void p3() {
        int i;
        hm3 hm3Var = this.G0;
        if ((hm3Var != null && hm3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        hm3 hm3Var2 = new hm3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new gm3(this));
        this.G0 = hm3Var2;
        this.glassEngine.c(hm3Var2);
        ((sm3) this.fragmentView).addView(this.G0, this.F0);
        hm3 hm3Var3 = this.G0;
        hm3Var3.h0.Y = new dl3(this);
        hm3Var3.o0.setOnItemClickListener(new hk3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new hk3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new ik3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new hk3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new hk3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new kl3(this));
        this.G0.setFilteredSearchViewDelegate(new hk3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        jog.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.p5(long, android.view.View):void");
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
            return;
        }
        this.j4 = null;
        this.i4 = false;
        d5(false);
        h5(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i >= ym3VarArr.length) {
                    break;
                }
                ym3VarArr[i].d.getClass();
                i++;
            }
        }
        ym5 ym5Var = this.t0;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = this.u0;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        n41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new nt1(this, parentActivity, (byte) 1);
                FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((sm3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        String str;
        n41 K;
        int i = -this.Q3;
        this.Q3 = i;
        nm.F3(i, view, null);
        oy0.APP_ERROR.a();
        if (j >= 0) {
            str = n6f.r(gj7.w1(this.currentAccount).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().T3()) {
            K = u41.b0(this).Q(2131624228, 36, nm.X2(ki6.a0(null, null, 2131743209, str)));
        } else {
            K = u41.b0(this).K(2131624228, nm.X2(ki6.a0(null, null, 2131743209, str)), ki6.M0(2131743208, null), new nk3(this, (byte) 3));
        }
        K.j();
    }

    public final void r3(final long j, final long j2, boolean z, final uue uueVar) {
        tub tubVar;
        qzc qzcVar;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.k2 != null && this.l2 != null) || this.m2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (fj3.B(j)) {
                            qzc b2 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (b2 != null) {
                                M0 = ki6.M0(2131745152, null);
                                b0 = ki6.b0(this.k2, n6f.r(b2));
                                M02 = ki6.M0(2131745196, null);
                            } else {
                                return;
                            }
                        } else if (fj3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = ki6.M0(2131745152, null);
                                b0 = ki6.b0(this.l2, ki6.M0(2131745463, null));
                                M02 = ki6.M0(2131745196, null);
                            } else {
                                qzc b22 = getMessagesController().b2(Long.valueOf(j));
                                if (b22 != null && this.k2 != null) {
                                    M0 = ki6.M0(2131745152, null);
                                    b0 = ki6.b0(this.k2, n6f.r(b22));
                                    M02 = ki6.M0(2131745196, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            tub O0 = getMessagesController().O0(Long.valueOf(-j));
                            if (O0 != null) {
                                String str = O0.title;
                                if (j2 != 0 && (g = getMessagesController().m4.g(O0.id, j2)) != null) {
                                    str = ((Object) str) + " " + g.title;
                                }
                                if (this.m2 != null) {
                                    M0 = ki6.M0(2131754359, null);
                                    b0 = ki6.b0(this.m2, str);
                                    M02 = ki6.M0(2131754479, null);
                                } else {
                                    M0 = ki6.M0(2131745152, null);
                                    b0 = ki6.b0(this.l2, str);
                                    M02 = ki6.M0(2131745196, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = nm.X2(b0);
                        alertDialog$Builder.j(M02, new re() {
                            @Override
                            public final void u(ze zeVar2, int i2) {
                                zm3.this.r3(j, j2, false, uueVar);
                            }
                        });
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        if (showDialog(zeVar) == null) {
                            zeVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable ng2Var = new ng2(this, j, new p50(this, j, j2, uueVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        u5(getMessagesController().O0(Long.valueOf(-j)), ng2Var, null);
                        return;
                    }
                    qzc b23 = getMessagesController().b2(Long.valueOf(j));
                    qzc b24 = getMessagesController().b2(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = ki6.a0(null, null, 2131754027, n6f.k(b23, true), n6f.k(b24, true));
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = a0;
                    zeVar2.X = TextUtils.concat(nm.X2(ki6.a0(null, null, 2131754028, n6f.k(b23, true), n6f.k(b24, true))));
                    alertDialog$Builder2.j(ki6.a0("Send", null, 2131745196, new Object[0]), new zn2(ng2Var, (byte) 24));
                    alertDialog$Builder2.g(ki6.a0("Cancel", null, 2131752532, new Object[0]), new t6a((byte) 8));
                    showDialog(zeVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wl7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, uueVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (fj3.D(j)) {
                qzc b25 = getMessagesController().b2(Long.valueOf(j));
                if (!b25.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                qzcVar = b25;
                tubVar = null;
            } else {
                tub O02 = getMessagesController().O0(Long.valueOf(-j));
                if (pe2.N(O02) && pe2.w(1, O02)) {
                    tubVar = O02;
                    qzcVar = null;
                } else {
                    UndoView D32 = D3();
                    if (D32 != null) {
                        D32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            ze zeVar3 = new ze(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequest(tLMethod, new yk3(this, zeVar3, qzcVar, tubVar, j, (svd) tLMethod));
            try {
                zeVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        gj7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i < ym3VarArr.length) {
                    if (z) {
                        ym3VarArr[i].a.setScrollbarFadingEnabled(false);
                    }
                    this.i0[i].a.setVerticalScrollBarEnabled(z);
                    if (z) {
                        this.i0[i].a.setScrollbarFadingEnabled(true);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void s3(Canvas canvas, int i) {
        jr5 jr5Var;
        if (this.parentLayout != null && this.actionBar != null) {
            float max = Math.max(this.e.e, A3());
            float f = 1.0f;
            float f2 = 1.0f - this.C1;
            float f3 = max * f2 * f2;
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                if (-1 >= i) {
                    f = 0.0f;
                    i = -1;
                }
                if (f > 0.0f && i2 > 0 && i > 0 && (jr5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) jr5Var).o(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_GRACE");
        y5();
    }

    public final void s5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.s5(boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            if (this.K0 && !z) {
                ql3Var.setVisibility(0);
            } else {
                ql3Var.setVisibility(8);
            }
        }
        D5(true);
        y5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i < ym3VarArr.length) {
                    int childCount = ym3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof xi3) {
                                xi3 xi3Var = (xi3) childAt;
                                if (xi3Var.getDialogId() == j) {
                                    xi3Var.c0(z, true);
                                    break;
                                }
                            }
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void t4(vic vicVar) {
        gj7.w1(this.currentAccount).C4(0L, vicVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !fna.v) {
            if (!this.O || this.I0.g()) {
                m9a[] m9aVarArr = new m9a[1];
                qzc f = b6f.h(b6f.w0).f();
                hua titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = nm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - nm.M(16.0f);
                    i = nm.M(4.0f) + (rect.centerX() - nm.M(16.0f));
                    lo loVar = this.J3;
                    if (loVar != null) {
                        loVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                ul3 ul3Var = new ul3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), m9aVarArr);
                if (f != null && fj3.g(f.emoji_status) > 0) {
                    ul3Var.setExpireDateHint(fj3.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    ul3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof cn) {
                        l = Long.valueOf(((cn) drawable2).h());
                    } else {
                        l = null;
                    }
                    ul3Var.setSelected(l);
                }
                ul3Var.setSaveState(1);
                ul3Var.x(this.I3, titleTextView);
                vl3 vl3Var = new vl3(this, ul3Var);
                this.Q0 = vl3Var;
                m9aVarArr[0] = vl3Var;
                vl3Var.showAsDropDown(this.actionBar, nm.M(16.0f), i2, 48);
                m9aVarArr[0].a();
            }
        }
    }

    public final void u4() {
        gj7.w1(this.currentAccount).C4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    public final void u5(defpackage.tub r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.u5(tub, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(ewf ewfVar) {
        ArrayList arrayList = (ArrayList) ewfVar.d;
        if (arrayList.size() == 1) {
            w45 w45Var = new w45(getParentActivity(), this.currentAccount, ((qzc) arrayList.get(0)).id, null, null);
            w45Var.W0(true);
            showDialog(w45Var);
            return;
        }
        z35.c1(false, ewfVar);
    }

    public final void v5(boolean z) {
        ym3[] ym3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            ym3VarArr = this.i0;
            if (i2 >= ym3VarArr.length) {
                break;
            }
            ym3VarArr[i2].a.I0();
            i2++;
        }
        if (z && ym3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = ym3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().V0().size()) {
            ni7 ni7Var = (ni7) getMessagesController().V0().get(this.i0[c].h);
            boolean d = ni7Var.d();
            ym3[] ym3VarArr2 = this.i0;
            if (d) {
                ym3 ym3Var = ym3VarArr2[c];
                ym3Var.s = this.W0;
                vm3 vm3Var = ym3Var.a;
                int i4 = vm3.F3;
                vm3Var.M1();
            } else {
                if (ym3VarArr2[c ^ 1].s == 7) {
                    ym3VarArr2[c].s = 8;
                } else {
                    ym3VarArr2[c].s = 7;
                }
                ym3VarArr2[c].a.setScrollEnabled(true);
                gj7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                ni7[] ni7VarArr = messagesController.Q;
                ni7 ni7Var2 = ni7VarArr[c2];
                if (ni7Var2 != ni7Var) {
                    ni7VarArr[c2] = ni7Var;
                    int i5 = c2 ^ 1;
                    if (ni7VarArr[i5] == ni7Var) {
                        ni7VarArr[i5] = null;
                    }
                    if (ni7VarArr[c2] == null) {
                        if (ni7Var2 != null) {
                            ni7Var2.k.clear();
                            ni7Var2.l.clear();
                        }
                    } else {
                        messagesController.o5(null);
                    }
                }
            }
            ym3[] ym3VarArr3 = this.i0;
            if (ym3VarArr3.length > 1) {
                ym3VarArr3[1].I = ni7Var.p;
            }
            ym3 ym3Var2 = ym3VarArr3[c];
            gl3 gl3Var = ym3Var2.d;
            gl3Var.h = ym3Var2.s;
            gl3Var.f();
            ym3 ym3Var3 = this.i0[c];
            cl3 cl3Var = ym3Var3.c;
            if (ym3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            cl3Var.g1(i, (int) this.R);
            T2(this.i0[c]);
        }
    }

    public final float w3(boolean z) {
        float f;
        if (z) {
            f = 1.0f - this.b.e;
        } else {
            f = 1.0f;
        }
        return f * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        ml0 a = ml0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        ewf ewfVar = a.c;
        if (ewfVar != null && !set.contains((String) ewfVar.b)) {
            set.add((String) a.c.b);
            SharedPreferences.Editor edit = gj7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            yv7.f(i).k(yv7.p5, new Object[0]);
        }
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        n41 G = u41.b0(this).G(2131624048, 4, ki6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i;
        i4a i4aVar = this.d0;
        if (i4aVar != null && i4aVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = nm.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + rh4.z(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        mm3 mm3Var = this.b0;
        if (mm3Var != null && mm3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = nm.M(4.0f) * f5;
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            nm3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + nm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        cn3 cn3Var = this.O1;
        if (cn3Var != null) {
            float f14 = f6 - M;
            int i2 = -nm.M(3.0f);
            if (this.e0 == null) {
                i = nm.M(44.0f);
            } else {
                i = 0;
            }
            cn3Var.setTranslationY(nm.V1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        bn3 bn3Var = this.P1;
        if (bn3Var != null) {
            bn3Var.setTranslationY(f13 - M);
            float Y1 = nm.Y1(Math.min(f9, f7), nm.M(7.0f), nm.M(50.0f));
            bn3 bn3Var2 = this.P1;
            float min = Math.min(nm.M(40.0f), (f10 + f8) - Y1);
            Matrix matrix = bn3Var2.b;
            if (bn3Var2.e != Y1 || bn3Var2.f != min) {
                bn3Var2.e = Y1;
                bn3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = bn3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                bn3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    public final int x3() {
        if (this.O) {
            return nm.M(48.0f) + nm.M(81.0f);
        }
        return nm.M(48.0f);
    }

    public final void x4(TLObject tLObject, rzc rzcVar, gqb gqbVar, TLRPC.TL_error tL_error) {
        String str;
        if (emb.d(hqb.boolTrue, tLObject)) {
            n41 I = u41.b0(this).I(2131624048, ki6.M0(2131746422, null), ki6.M0(2131746421, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (rzcVar != null) {
            int i = rzcVar.flags2;
            if (gqbVar == null) {
                rzcVar.flags2 = i & (-33);
            } else {
                rzcVar.flags2 = i | 32;
            }
            rzcVar.birthday = gqbVar;
            getMessagesStorage().q2(rzcVar, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ki6.M0(2131746418, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131746419, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        du2.v(null, 2131743328, u41.b0(this), 2131624012, 36);
    }

    public final void x5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.x5(boolean):void");
    }

    @Override
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return nm.M(81.0f);
        }
        return 0;
    }

    public final void y4(gqb gqbVar) {
        gqb gqbVar2;
        ?? tLMethod = new TLMethod();
        tLMethod.birthday = gqbVar;
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            gqbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = gqbVar;
        } else {
            gqbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tLMethod, new dp0(this, c2, gqbVar2, (byte) 21), 1024);
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    public final void y5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.y5():void");
    }

    public final ni7 z3(ym3 ym3Var) {
        char c;
        if (ym3Var != null) {
            int i = ym3Var.s;
            if (i == 7 || i == 8) {
                ni7[] ni7VarArr = getMessagesController().Q;
                if (ym3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return ni7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
        n41 K = u41.b0(this).K(2131623982, ki6.M0(2131753668, null), ki6.M0(2131745051, null), new bk3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        sc8 sc8Var;
        vm3 vm3Var;
        boolean z;
        int i;
        try {
            jl3 jl3Var = this.G1;
            if (jl3Var != null && jl3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(aje.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(aje.s8));
            }
            nm3 nm3Var = this.D0;
            int i2 = 0;
            if (nm3Var != null && (nm3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = aje.pi;
                } else {
                    i = aje.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(aje.K8), false);
                    this.actionBar.Q(getThemedColor(aje.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(aje.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    ym3[] ym3VarArr = this.i0;
                    if (i2 >= ym3VarArr.length) {
                        break;
                    }
                    ym3 ym3Var = ym3VarArr[i2];
                    if (ym3Var != null && (vm3Var = ym3Var.a) != null) {
                        vm3Var.setGlowColor(getThemedColor(aje.X5));
                    }
                    i2++;
                }
            }
            hm3 hm3Var = this.G0;
            if (hm3Var != null && (sc8Var = hm3Var.e0) != null) {
                sc8Var.setGlowColor(getThemedColor(aje.X5));
            }
            ll3 ll3Var = this.H1;
            if (ll3Var != null) {
                ll3Var.setScrimViewBackgroundColor(getThemedColor(aje.X5));
            }
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.i(getThemedColor(aje.oj));
            }
            ym5 ym5Var2 = this.u0;
            if (ym5Var2 != null) {
                ym5Var2.i(getThemedColor(aje.oj));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void L() {
    }
}
