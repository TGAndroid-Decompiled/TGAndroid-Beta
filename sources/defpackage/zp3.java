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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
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
public class zp3 extends e implements a38, tt4, ag4, kw6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final fm3 K4 = new fm3((byte) 1);
    public static float L4;
    public i22 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final go0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final go0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public rn3 C4;
    public np3 D0;
    public wd2 D1;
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
    public gp3 G0;
    public ho3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public k1b H0;
    public jo3 H1;
    public tp3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public oo3 I0;
    public t7 I1;
    public ArrayList I2;
    public nn I3;
    public boolean J;
    public aq3 J0;
    public final TextPaint J1;
    public String J2;
    public yo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public fo3 K1;
    public CharSequence K2;
    public ro3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public kxa L2;
    public final go3 L3;
    public ValueAnimator M;
    public float M0;
    public fo3 M1;
    public uj3 M2;
    public final go3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public hk3 N3;
    public boolean O;
    public wb O0;
    public cq3 O1;
    public boolean O2;
    public t5f O3;
    public boolean P;
    public y66 P0;
    public bq3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public to3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public yq3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public hde S1;
    public int S2;
    public final ira S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final kn3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public ws2 V1;
    public int V2;
    public boolean V3;
    public q51 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final kn3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public df Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public gb8 a1;
    public boolean a2;
    public boolean a3;
    public ae3 a4;
    public final bp0 b;
    public mp3 b0;
    public vl3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final bp0 c;
    public pea c0;
    public vl3 c1;
    public TLObject c2;
    public zp3 c3;
    public ArrayList c4;
    public final bp0 d;
    public cea d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final bp0 e;
    public epe e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final bp0 f;
    public gq4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public vg0 g3;
    public float g4;
    public final bp0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public je0 h3;
    public boolean h4;
    public yp3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public yf0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public e06 k4;
    public fx3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final bp0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public q51 n4;
    public t7 o0;
    public t7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public t7 p0;
    public t7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public t7 q0;
    public t7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final bp0 r;
    public re9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final bp0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ns5 t0;
    public c8 t1;
    public String t2;
    public q51 t3;
    public int t4;
    public ns5 u0;
    public c8 u1;
    public final zs7 u2;
    public final pp u3;
    public final kx3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final fb5 v4;
    public final eaf w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final fb5 w4;
    public boolean x;
    public qy4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final bb5 x4;
    public int y;
    public qy4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final go0 y4;
    public z71 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final go0 z4;

    public zp3(Bundle bundle) {
        super(bundle);
        byte b;
        go0 go0Var;
        go0 go0Var2;
        go0 go0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        d93 d93Var = d93.h;
        this.b = new bp0(1, this, d93Var, 350L, false);
        this.c = new bp0(2, this, d93Var, 350L, false);
        this.d = new bp0(3, this, d93Var, 350L, false);
        this.e = new bp0(4, this, d93Var, 350L, false);
        this.f = new bp0(5, this, d93Var, 350L, false);
        this.h = new bp0(6, this, d93Var, 350L, false);
        this.n = new bp0(7, this, d93Var, 350L, false);
        this.r = new bp0(8, this, d93Var, 350L, false);
        this.s = new bp0(9, this, d93Var, 350L, false);
        this.w = new eaf(new kn3(this, (byte) 7));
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
        this.u3 = new pp((int[]) null);
        this.L3 = new go3(this, (byte) 0);
        this.M3 = new go3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ni4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new ira(new bv3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new uf(i2, (byte) 6));
        this.T3 = new kn3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new kn3(this, (byte) 9);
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
        bb5 d = this.glassEngine.d(new fn3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            kx3 kx3Var = new kx3(false);
            this.u4 = kx3Var;
            fb5 fb5Var = new fb5(d);
            this.w4 = fb5Var;
            fb5Var.f = d;
            fb5Var.d = kx3Var;
            fb5Var.e = -2;
            fb5 fb5Var2 = new fb5(null);
            this.v4 = fb5Var2;
            fb5Var2.f = d;
            fb5Var2.d = kx3Var;
            fb5Var2.e = -3;
            go0Var2 = new go0(fb5Var, fb5Var, fb5Var);
            this.A4 = go0Var2;
            go0Var2.k = true;
            if (il6.e(262144)) {
                M = an.M(8.0f);
            } else {
                M = an.M(48.0f);
            }
            go0Var2.d = M;
            go0Var2.e = M;
            go0Var = new go0(fb5Var2, fb5Var2, fb5Var2);
            this.y4 = go0Var;
            go0Var.k = true;
            int M2 = an.M(48.0f);
            go0Var.d = M2;
            go0Var.e = M2;
            go0Var3 = new go0(fb5Var2, fb5Var2, fb5Var2);
            this.z4 = go0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            go0Var = new go0(d, d, d);
            this.y4 = go0Var;
            go0Var2 = new go0(d, d, d);
            this.A4 = go0Var2;
            go0Var3 = new go0(d, d, d);
            this.z4 = go0Var3;
        }
        go0 go0Var4 = new go0(d, d, d);
        this.B4 = go0Var4;
        ea5 ea5Var = this.glassEngine;
        go0Var2.j = ea5Var;
        go0Var.j = ea5Var;
        go0Var3.j = ea5Var;
        go0Var4.j = ea5Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            kq7 w1 = kq7.w1(i);
            if (w1.p2 == 0 && !w1.getUserConfig().W) {
                SharedPreferences sharedPreferences = kq7.w1(w1.currentAccount).c4;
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
                        tLMethod.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        tLMethod.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        tLMethod.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    w1.getConnectionsManager().sendRequest(tLMethod, new kl7(w1, i2, (byte) 1));
                }
                w1.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(w1, (byte) 6));
            }
            if (!w1.getUserConfig().X && !w1.q2) {
                w1.q2 = true;
                w1.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(w1, (byte) 12));
            }
            w1.i3(0, 0, 100, true, null);
            if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.referer = w1.z3;
                w1.getConnectionsManager().sendRequest(tLMethod2, new ok7(w1, (byte) 5));
            }
            w1.t3(0, mfe.h(i).f(), false);
            b03.r(i).f();
            q57.e0(i).x(false);
            an.i3(new bg3(k5Var, (byte) 7), 200L);
            Iterator it = w1.E3.iterator();
            while (it.hasNext()) {
                q57.e0(i).f1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(rx1 rx1Var, vh7 vh7Var) {
        CharSequence charSequence;
        if (vh7Var != null && vh7Var.A2()) {
            try {
                if (!TextUtils.isEmpty(vh7Var.z)) {
                    charSequence = vh7Var.z;
                } else {
                    charSequence = vh7Var.v;
                }
                CharSequence z1 = an.z1(charSequence, vh7Var.b2, null);
                if (z1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                    zw4[] zw4VarArr = (zw4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zw4.class);
                    if (zw4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(zw4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(zw4VarArr[0]);
                        for (int i = 1; i < zw4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(zw4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(zw4VarArr[i]);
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
                        rx1Var.Yb(vh7Var.P1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public static int l2(zp3 zp3Var) {
        return zp3Var.currentAccount;
    }

    public static int m2(zp3 zp3Var) {
        return zp3Var.currentAccount;
    }

    public static int o2(zp3 zp3Var) {
        return zp3Var.classGuid;
    }

    public static vl3 u3(yp3 yp3Var) {
        vp3 vp3Var = yp3Var.a;
        for (int i = 0; i < vp3Var.getChildCount(); i++) {
            View childAt = vp3Var.getChildAt(i);
            if (childAt instanceof vl3) {
                vl3 vl3Var = (vl3) childAt;
                if (vl3Var.T()) {
                    return vl3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        ro3 ro3Var = this.K3;
        if (ro3Var != null && ro3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        kq7.w1(this.currentAccount).C4(0L, "PREMIUM_CHRISTMAS");
        y5();
        q51 G = x51.b0(this).G(2131624048, 4, qo6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void A5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.A5(boolean, boolean):void");
    }

    public final float B3() {
        return -an.Y1(this.b.e, an.M(4.0f), an.M(48.0f));
    }

    public final void B4() {
        kq7.w1(this.currentAccount).C4(0L, "PREMIUM_RESTORE");
        y5();
    }

    public final void B5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.B5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final npb C3() {
        return getMessagesController().S1();
    }

    public final void C4() {
        String str;
        kq7 w1 = kq7.w1(this.currentAccount);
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
        qy4 qy4Var = this.x0;
        if (qy4Var != null) {
            qy4Var.setTranslationY(f);
        }
        qy4 qy4Var2 = this.y0;
        if (qy4Var2 != null) {
            qy4Var2.setTranslationY(f - an.M(52.0f));
            ns5 ns5Var = this.t0;
            if (ns5Var != null) {
                ns5Var.setTranslationY(f - an.M(52.0f));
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
            sp3 sp3Var = (sp3) this.fragmentView;
            sp3Var.removeView(undoViewArr[0]);
            sp3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        kq7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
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
        qy4 qy4Var = this.x0;
        if (qy4Var != null) {
            qy4Var.e(z2, z);
        }
        qy4 qy4Var2 = this.y0;
        if (qy4Var2 != null) {
            qy4Var2.e(z2, z);
        }
    }

    @Override
    public final fb5 E() {
        return this.w4;
    }

    public final qp7 E3() {
        yp3[] yp3VarArr = this.i0;
        if (yp3VarArr != null && yp3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (qp7) V0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.E4():void");
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().V(((vh7) getDownloadController().K.get(i2)).W0())) {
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
                c8 c8Var = this.s0;
                if (z5) {
                    if (z4) {
                        i = 2131748247;
                    } else {
                        i = 2131748246;
                    }
                } else {
                    i = 2131748245;
                }
                c8Var.setSubtext(qo6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
        }
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            kq7 messagesController = getMessagesController();
            messagesController.getClass();
            if (pxa.m1 && messagesController.W.f(2305843009213693953L) != null) {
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
                i = ord.p8;
            } else {
                i = ord.I8;
            }
            int themedColor = getThemedColor(i);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i3 = ord.s8;
            aVar.L(gr2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(gr2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = ord.n8;
            } else {
                i2 = ord.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(gr2.f(this.C1, themedColor2, getThemedColor(ord.t8)), false);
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
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j2);
        int i = 0;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(dialog.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], dialog)) {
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
                    } else if (((TLRPC.Dialog) this.W1.get(i3)).id == j2) {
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
            kq7 messagesController = getMessagesController();
            at7 messagesStorage = messagesController.getMessagesStorage();
            nn7 nn7Var = new nn7(messagesController, j2);
            jv3 jv3Var = messagesStorage.a;
            zi2 zi2Var = new zi2(messagesStorage, j2, nn7Var, (byte) 5);
            j2 = j2;
            jv3Var.b(zi2Var);
        }
        getMessagesController().B3(j2, 0L);
        kq7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.w3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        kxa kxaVar;
        int i;
        ho3 ho3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (ho3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            H5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750493;
                } else {
                    i = 2131745225;
                }
                String M0 = qo6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.S(M0, true, 350L, d93.h);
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
                    if (!this.f4 && (kxaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = qo6.M0(2131744985, null);
                        kxaVar.j();
                        kxaVar.J = M02;
                        ((i5b) kxaVar.a[0].f).l(M02, false);
                        yja yjaVar = new yja(kxaVar, (byte) 15);
                        kxaVar.K = yjaVar;
                        an.i3(yjaVar, 1000L);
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
                        Q1 = dm3.j(getMessagesController().T2(longValue));
                    }
                    j += Q1;
                }
                this.H1.i(i2, j, true);
                this.G1.Q2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(qo6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.S(qo6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, d93.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
        }
    }

    @Override
    public final List H() {
        return Arrays.asList(new st4(qo6.M0(2131751571, null)), new st4(qo6.M0(2131751999, null), new zm3(this, (byte) 28)), new st4(qo6.M0(2131751572, null), new zm3(this, (byte) 29)));
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof vl3) {
                ((vl3) view).a0(false, true);
            } else if (view instanceof pc9) {
                ((pc9) view).s(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof vl3) {
            ((vl3) view).a0(true, true);
        } else if (view instanceof pc9) {
            ((pc9) view).s(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        yf0 yf0Var = this.j1;
        if (yf0Var != null) {
            yf0Var.c(true, 0.0f);
        }
        np3 np3Var = this.D0;
        if (np3Var != null) {
            np3Var.c(ord.E8, ord.C8, ord.D8, ord.F8, ord.X5);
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
            yp3[] yp3VarArr = this.i0;
            if (i2 >= yp3VarArr.length) {
                break;
            }
            yp3 yp3Var = yp3VarArr[i2];
            if (yp3Var != null) {
                yp3Var.a.P0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, an.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new nn3(this, max, (byte) 1));
        this.A3.addListener(new ap3(this, max, (byte) 0));
        this.A3.setInterpolator(d93.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                qp7 qp7Var = (qp7) arrayList.get(i3);
                zn4.H0(qp7Var, qp7Var.g, qp7Var.b, qp7Var.c, qp7Var.n, qp7Var.m, qp7Var.h, qp7Var.i, qp7Var.j, false, false, true, true, false, this, null);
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
                yp3[] yp3VarArr2 = this.i0;
                if (i4 >= yp3VarArr2.length) {
                    break;
                }
                yp3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = kq7.A5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        O5(196608 | i6, true);
    }

    public final boolean H4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.H4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void H5() {
        kxa kxaVar = this.L2;
        if (kxaVar != null) {
            int i = this.currentAccount;
            kxaVar.h(i);
            kxaVar.d = mfe.h(k5.a(i).a).e();
            ArrayList arrayList = kxaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            y24 y24Var = kxaVar.a[0];
            if (kxaVar.b == 1) {
                ((i5b) y24Var.e).l(kxaVar.c(y24Var), false);
            }
        }
    }

    public final void I2(eq4 eq4Var) {
        gp3 gp3Var;
        if (this.v3 && (gp3Var = this.G0) != null) {
            ArrayList arrayList = gp3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (eq4Var.b((eq4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(eq4Var);
            mp3 mp3Var = this.b0;
            ArrayList arrayList2 = mp3Var.K;
            arrayList2.add(eq4Var);
            mp3Var.N = arrayList2.size() - 1;
            mp3Var.f();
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
                ns5 ns5Var = this.t0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                ns5 ns5Var2 = this.u0;
                if (ns5Var2 != null) {
                    ns5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user != null && !zfe.B(user) && !zfe.z(user)) {
            Boolean bool = tL_requestPeerTypeUser.bot;
            if (bool == null || bool.booleanValue() == user.bot) {
                Boolean bool2 = tL_requestPeerTypeUser.premium;
                if (bool2 == null || bool2.booleanValue() == user.premium) {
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
                vh7 vh7Var = (vh7) obj;
                if (vh7Var.I0() != null && vh7Var.I0().size >= 157286400) {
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
            vh7 vh7Var2 = (vh7) obj2;
            if (vh7Var2.I0() != null && vh7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().T3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && n48.A0(parentActivity)) {
                if (z) {
                    showDialog(new n48(parentActivity, !o3h.a(), new ln3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    df dfVar = dl.v(parentActivity, new ym3(this, (byte) 1)).a;
                    this.Y1 = dfVar;
                    showDialog(dfVar);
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
            } else if ((i <= 28 || a41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        d01 j = g19.j(getParentActivity(), false, 1, null);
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
        if (pxa.m1) {
            i2 = 2131231004;
        } else {
            i2 = 2131231008;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = qo6.M0(2131748321, null);
        } else {
            str = null;
        }
        if (pxa.m1) {
            i3 = 2131746810;
        } else {
            i3 = 2131748966;
        }
        CharSequence[] charSequenceArr = {str, qo6.M0(i3, null)};
        h50 h50Var = new h50(this, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = h50Var;
        showDialog(j);
    }

    public final void J5(TLRPC.User user, boolean z) {
        nn nnVar;
        krd krdVar;
        oo3 oo3Var = this.I0;
        nn nnVar2 = null;
        if (oo3Var != null && (nnVar = oo3Var.e0) != null && oo3Var.u0 != null) {
            Long i = zfe.i(user);
            if (i != null) {
                nnVar.j(i.longValue(), z);
                nnVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    kq7.w1(oo3Var.f);
                    if (kq7.J2(user)) {
                        if (oo3Var.R0 == null) {
                            oo3Var.R0 = oo3Var.getContext().getResources().getDrawable(2131232322).mutate();
                            oo3Var.R0 = new on(an.M(18.0f), an.M(18.0f), oo3Var.R0);
                        }
                        Drawable drawable = oo3Var.R0;
                        int i2 = ord.ii;
                        zp3 zp3Var = oo3Var.i0;
                        if (zp3Var != null) {
                            krdVar = zp3Var.getResourceProvider();
                        } else {
                            krdVar = null;
                        }
                        qsd.x(oo3Var, drawable, i2, krdVar, PorterDuff.Mode.MULTIPLY);
                        nnVar.g(oo3Var.R0, z);
                        nnVar.m(false, z);
                    }
                }
                nnVar.g(null, z);
                nnVar.m(false, z);
            }
            nnVar.k(Integer.valueOf(oo3Var.f(ord.ii)));
            oo3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long i3 = zfe.i(user);
            this.G3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.I3.j(i3.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new en3(this, (byte) 1));
                pja.r(this.currentAccount);
            } else {
                if (user != null) {
                    kq7.w1(this.currentAccount);
                    if (kq7.J2(user)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232322).mutate();
                            this.P3 = new on(an.M(18.0f), an.M(18.0f), this.P3);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(ord.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new en3(this, (byte) 2));
                        pja.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            nn nnVar3 = this.I3;
            int i4 = ord.ii;
            nnVar3.k(Integer.valueOf(getThemedColor(i4)));
            yo yoVar = this.J3;
            if (yoVar != null) {
                yoVar.setColor(getThemedColor(i4));
            }
            to3 to3Var = this.Q0;
            if (to3Var != null && (to3Var.getContentView() instanceof pja)) {
                i5b titleTextView = this.actionBar.getTitleTextView();
                pja pjaVar = (pja) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    nn nnVar4 = this.I3;
                    if (rightDrawable == nnVar4) {
                        nnVar2 = nnVar4;
                    }
                }
                pjaVar.x(nnVar2, titleTextView);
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
                kxa kxaVar = new kxa(getParentActivity(), getResourceProvider());
                this.L2 = kxaVar;
                kxaVar.setLayoutClickListener(new en3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new fn3(this, (byte) 11));
                ho3 ho3Var = this.G1;
                kxa kxaVar2 = this.L2;
                if (kxaVar2 == null) {
                    ho3Var.getClass();
                } else {
                    ho3Var.y2 = kxaVar2;
                    ho3Var.addView(kxaVar2, 0, tzg.e(-1, 48, 51));
                    ho3Var.Y3 = false;
                    ho3Var.U();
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
                    kxa kxaVar3 = this.L2;
                    kxaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        kxaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        kxa kxaVar4 = this.L2;
                        kxaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            kxaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            ho3 ho3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131745018;
            }
            ho3Var2.setOverrideHint(qo6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.no9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.K4(android.view.View, int, no9):void");
    }

    public final void K5() {
        boolean r5 = getMessagesController().r5();
        if (this.U3 != r5) {
            C5();
            if (!this.U3 && r5 && this.t0 != null && (b03.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = r5;
        }
        qy4 qy4Var = this.x0;
        if (qy4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            qy4Var.setImageResource(2131231204);
            this.x0.setContentDescription(qo6.M0(2131751277, null));
            return;
        }
        qy4Var.setImageResource(2131231113);
        this.x0.setContentDescription(qo6.M0(2131747904, null));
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
                    sb.append(qo6.M0(2131745463, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = dm3.k(i2, longValue);
                    } else {
                        r = dm3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return qo6.a0(null, null, 2131744995, sb.toString());
        }
        return qo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, no9 no9Var) {
        dfa dfaVar;
        long j;
        dfa dfaVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof yq3) && no9Var.d(i) != 21) {
            if (!this.actionBar.D() && !an.S1() && !this.q2 && (view instanceof vl3)) {
                vl3 vl3Var = (vl3) view;
                if (!getMessagesController().z2(vl3Var.getDialogId()) && !this.K3.c() && vl3Var.W(f)) {
                    return k5(vl3Var);
                }
            }
            ro3 ro3Var = this.K3;
            if (ro3Var == null || !ro3Var.c()) {
                gp3 gp3Var = this.G0;
                boolean z = true;
                if (gp3Var != null && no9Var == (dfaVar2 = gp3Var.h0)) {
                    Object I = dfaVar2.I(i);
                    gp3 gp3Var2 = this.G0;
                    if (!gp3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qo6.M0(2131751977, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                dfVar.X = qo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, jx4.i(this.currentAccount, chat, false));
                            } else {
                                dfVar.X = qo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                dfVar.X = qo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, qo6.M0(2131745463, null));
                            } else {
                                dfVar.X = qo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, b03.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            dfVar.X = qo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, b03.m(0, b2.first_name, b2.last_name));
                            E = dm3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(qo6.M0(2131751978, null), new e32(this, E, (byte) 1));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, getResourceProvider());
                        }
                        return true;
                    }
                    gp3Var = gp3Var2;
                }
                if (gp3Var != null && no9Var == (dfaVar = gp3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, no9Var);
                        return false;
                    }
                    if ((view instanceof pc9) && !dfaVar.N(i)) {
                        j = ((pc9) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        p5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((kq3) no9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(dialog.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().z2(dialog.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -dialog.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.W0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.S0);
                                    bundle.putBoolean("reply_to", this.R0);
                                    u3e u3eVar = new u3e(bundle);
                                    u3eVar.P0 = this;
                                    presentFragment(u3eVar);
                                    return false;
                                }
                                H2(dialog.id, view);
                                G5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.D() || !P3(dialog)) {
                            p5(dialog.id, view);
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
        oo3 oo3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        oo3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-an.M(81.0f))) - an.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                oo3 oo3Var2 = this.I0;
                oo3Var2.setClipTop((int) (an.m - oo3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / an.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-an.M(81.0f)) - an.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - an.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(an.m);
            this.actionBar.getTitlesContainer().setPivotX(an.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-an.M(30.0f));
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
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + an.M(9.0f) + an.M(7.0f) + an.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return an.M(72.0f) + i2;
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
            if (mfe.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new v43((byte) 12));
        y66 K = y66.K(this, view);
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
                int i3 = ord.c6;
                Drawable W = ord.W(getThemedColor(i3), 0, 0);
                msd M = qsd.M(i3);
                krd resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                qsd.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = mfe.h(intValue).f();
                je0 je0Var = new je0((krd) null);
                je0Var.q(f);
                lp3 lp3Var = new lp3(this, getParentActivity(), z);
                linearLayout.addView(lp3Var, tzg.t(34, 34, 16, 12, 0, 0, 0));
                vg0 vg0Var = new vg0(getParentActivity());
                if (z) {
                    vg0Var.setScaleX(0.833f);
                    vg0Var.setScaleY(0.833f);
                }
                vg0Var.setRoundRadius(an.M(16.0f));
                vg0Var.getImageReceiver().d = intValue;
                vg0Var.g(f, je0Var);
                lp3Var.addView(vg0Var, tzg.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                qsd.X(textView, ord.d5, getResourceProvider());
                textView.setText(zfe.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, tzg.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new vf(this, intValue, K, (byte) 7));
                K.r(linearLayout, tzg.o(230, 48));
            }
        }
        ShapeDrawable Z = ord.Z(an.M(24.0f), getThemedColor(ord.X5));
        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
        K.G.set(-an.M(4.0f), -an.M(4.0f), -an.M(4.0f), -an.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -an.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        boolean z3;
        npb C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            ro3 ro3Var = this.K3;
            if ((ro3Var == null || !ro3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.D() && !this.q2) {
                lvb lvbVar = lvb.K2;
                int i2 = 0;
                if ((lvbVar != null && lvbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                    oo3 oo3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    oo3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new ug0(this, (byte) 3));
                        this.N.addListener(new qi2(this, (byte) 13));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(d93.f);
                        this.N.start();
                    } else {
                        oo3 oo3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        oo3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new fp3(this, f5, z3, f3));
                        this.M.addListener(new xo3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(d93.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    oo3 oo3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    oo3Var3.setVisibility(i3);
                    if (!z3) {
                        e5(0.0f);
                    } else {
                        this.D3 = -an.M(81.0f);
                        e5(-x3());
                    }
                    while (true) {
                        yp3[] yp3VarArr = this.i0;
                        if (i2 >= yp3VarArr.length) {
                            break;
                        }
                        yp3 yp3Var = yp3VarArr[i2];
                        if (yp3Var != null) {
                            yp3Var.a.requestLayout();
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
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (O0 != null && !yg2.l(O0)) {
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
            ((qj9) ((je0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            e06 e06Var = new e06(0, true, true);
            this.k4 = e06Var;
            e06Var.L = true;
            e06Var.a = this;
            e06Var.b = new kp3(this);
            getMediaDataController().A();
            getMessagesController().q3();
            getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(mfe.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = mfe.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        t42 t42Var = this.k4.c;
        if (t42Var != null) {
            t42Var.M();
        }
        e06 e06Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        e06Var2.n(z, new zm3(this, (byte) 5), new bn3(this, (byte) 0), 0);
    }

    public final void N5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            qp7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            np3 np3Var = this.D0;
            if (z && np3Var.getVisibility() == 0) {
                z3 = true;
            }
            np3Var.m(z2, z3);
        }
    }

    public final void O2() {
        int themedColor;
        k09 k09Var;
        do3 do3Var;
        dfa dfaVar;
        esd esdVar;
        gp3 gp3Var = this.G0;
        if (gp3Var != null && (dfaVar = gp3Var.h0) != null && (esdVar = dfaVar.o0) != null) {
            int childCount = esdVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = esdVar.getChildAt(i);
                if (childAt instanceof hs5) {
                    hs5 hs5Var = (hs5) childAt;
                    je0 je0Var = hs5Var.c;
                    boolean D = dm3.D(hs5Var.f);
                    int i2 = hs5Var.h;
                    if (D) {
                        TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(hs5Var.f));
                        hs5Var.e = b2;
                        je0Var.q(b2);
                    } else {
                        je0Var.p(kq7.w1(i2).O0(Long.valueOf(-hs5Var.f)));
                        hs5Var.e = null;
                    }
                    hs5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                yp3[] yp3VarArr = this.i0;
                if (i3 >= yp3VarArr.length) {
                    break;
                }
                yp3 yp3Var = yp3VarArr[i3];
                if (yp3Var != null && (do3Var = yp3Var.n) != null) {
                    do3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ord.A8), true);
            this.actionBar.N(getThemedColor(ord.y8), false, true);
            this.actionBar.N(getThemedColor(ord.z8), true, true);
            this.actionBar.O(getThemedColor(ord.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(ord.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            nn nnVar = this.I3;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(themedColor2));
            }
            yo yoVar = this.J3;
            if (yoVar != null) {
                yoVar.setColor(themedColor2);
            }
        }
        yq3 yq3Var = this.R1;
        if (yq3Var != null) {
            ord.G1(yq3Var.getBackground(), ord.v0(null, ord.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(ord.p8));
        }
        ho3 ho3Var = this.G1;
        if (ho3Var != null) {
            ho3Var.updateColors();
        }
        np3 np3Var = this.D0;
        if (np3Var != null) {
            eo0 eo0Var = np3Var.J0;
            if (eo0Var != null) {
                eo0Var.updateColors();
            }
            dr0 dr0Var = np3Var.D0;
            if (dr0Var != null) {
                dr0Var.e();
            }
            np3Var.invalidate();
        }
        gq4 gq4Var = this.f0;
        if (gq4Var != null) {
            gq4Var.updateColors();
        }
        gp3 gp3Var2 = this.G0;
        if (gp3Var2 != null && (k09Var = gp3Var2.v0) != null) {
            k09Var.c();
        }
        epe epeVar = this.e0;
        if (epeVar != null) {
            epeVar.updateColors();
        }
        cea ceaVar = this.d0;
        if (ceaVar != null) {
            ceaVar.updateColors();
        }
        if (this.O0 != null) {
            int p = gr2.p(getThemedColor(ord.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (z) {
                if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                    ((ColorDrawable) this.O0.getForeground()).setColor(p);
                }
            } else {
                wbVar.setForeground(new ColorDrawable(p));
            }
        }
        qy4 qy4Var = this.x0;
        if (qy4Var != null) {
            qy4Var.updateColors();
        }
        qy4 qy4Var2 = this.y0;
        if (qy4Var2 != null) {
            qy4Var2.updateColors();
        }
        int i4 = ord.X5;
        this.x4.a(getThemedColor(i4));
        cq3 cq3Var = this.O1;
        if (cq3Var != null) {
            cq3Var.updateColors();
        }
        bq3 bq3Var = this.P1;
        if (bq3Var != null) {
            bq3Var.setColor(ord.v0(null, i4, false));
        }
        fo3 fo3Var = this.M1;
        if (fo3Var != null) {
            fo3Var.updateColors();
        }
        fo3 fo3Var2 = this.K1;
        if (fo3Var2 != null) {
            fo3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        oo3 oo3Var = this.I0;
        if (oo3Var != null) {
            oo3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(ord.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        mp3 mp3Var = this.b0;
        if (mp3Var != null) {
            mp3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
        if (!zfe.w(b2)) {
            return false;
        }
        ArrayList m = kq7.w1(this.currentAccount).m4.m(-b2.id);
        if ((m != null && !m.isEmpty()) || !kq7.w1(this.currentAccount).m4.f(-b2.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            ns5 ns5Var = this.u0;
            if (ns5Var != null) {
                if (ns5Var.c0) {
                    return;
                }
                an.F2(ns5Var);
            }
            SpannableStringBuilder S2 = an.S2(qo6.N0("StoriesPremiumHint2").replace('\n', ' '), ord.pj, 0, new kn3(this, (byte) 16), null);
            ns5 ns5Var2 = new ns5(getParentActivity(), 2);
            ns5Var2.s(8.0f);
            ns5Var2.d = 8000L;
            ns5Var2.j(true);
            ns5Var2.r(true);
            ns5Var2.h = an.q.x - an.M(148.0f);
            ns5Var2.v(S2);
            ns5Var2.p(1.0f, -40.0f);
            ns5Var2.i(getThemedColor(ord.oj));
            this.u0 = ns5Var2;
            ns5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, tzg.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.y();
            return;
        }
        ns5 ns5Var3 = this.t0;
        if (ns5Var3 != null) {
            ns5Var3.f(true);
        }
        xz n = kq7.w1(this.currentAccount).S1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new kh6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        lvb D = lvb.D(getParentActivity(), this.currentAccount);
        D.y = new io3(this);
        D.R(null);
    }

    public final void O5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.O5(int, boolean):void");
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            mp3 mp3Var = this.b0;
            bp0 bp0Var = this.b;
            mp3Var.setBlurredBackgroundVisibility(bp0Var.e);
            float a = ttg.a(bp0Var.e);
            vg0 vg0Var = this.g3;
            if (vg0Var != null) {
                vg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                vg0 vg0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                vg0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float V1 = an.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                z71 z71Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                z71Var.setVisibility(i2);
                this.A0.setAlpha(a);
                i22 i22Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                i22Var.setVisibility(i4);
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

    public final void P2() {
        an.i3(new zm3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.i0[0].s;
            qp7 qp7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                qp7[] qp7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                qp7Var = qp7VarArr[c];
            }
            if (qp7Var != null) {
                if (qp7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean P4(yp3 yp3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat c1;
        if (yp3Var != null && dialog != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(yp3Var)) {
                    return true;
                }
                qp7 z3 = z3(yp3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = kq7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (dm3.B(j) && (c1 = kq7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        TLRPC.Chat O0;
        ho3 ho3Var;
        if ((this.X0 <= 1 && ((ho3Var = this.G1) == null || ho3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !dm3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || yg2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        dl.r0(this, qo6.M0(2131744837, null), qo6.M0(2131744829, null), null);
        return false;
    }

    public final boolean Q2(yp3 yp3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && yp3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = an.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    jr jrVar = yp3Var.b;
                    if (i2 < i3) {
                        jrVar.A(-i2);
                        return true;
                    }
                    jrVar.A(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / an.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                jr jrVar2 = yp3Var.b;
                if (i4 < 0) {
                    jrVar2.A(-i);
                    return true;
                }
                jrVar2.A(y3 - i);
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
            kq7 messagesController = getMessagesController();
            qp7[] qp7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.y2(qp7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(yp3 yp3Var) {
        if (yp3Var == null) {
            return false;
        }
        if (S3(yp3Var)) {
            return true;
        }
        qp7 z3 = z3(yp3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = kq7.A5;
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
            if (dm3.y(j)) {
                long j2 = -j;
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                if (yg2.T(O0) && !O0.megagroup) {
                    if (!this.v2) {
                        TLRPC.Chat O02 = kq7.w1(this.currentAccount).O0(Long.valueOf(j2));
                        if ((yg2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131745152, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        dfVar.X = qo6.M0(2131743538, null);
                    } else if (i3 == 2) {
                        dfVar.X = qo6.M0(2131746151, null);
                    } else {
                        dfVar.X = qo6.M0(2131752376, null);
                    }
                    alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                    showDialog(dfVar);
                    return false;
                }
                return true;
            } else if (dm3.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = qo6.M0(2131745152, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        dfVar2.X = qo6.M0(2131743537, null);
                    } else if (i4 != 0) {
                        dfVar2.X = qo6.M0(2131746740, null);
                    } else {
                        dfVar2.X = qo6.M0(2131748746, null);
                    }
                    alertDialog$Builder2.g(qo6.M0(2131747396, null), null);
                    showDialog(dfVar2);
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

    public final void R4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (yg2.r0(chat)) {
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
        if (an.S1()) {
            getNotificationCenter().k(e38.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        ws2 ws2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        cq3 cq3Var = this.O1;
        if (cq3Var != null && (ws2Var = this.V1) != null && (chatFull = this.f3) != null) {
            if (this.d3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            cq3Var.j(ws2Var, z2, z);
            this.V1.setTitle(qo6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(yp3 yp3Var) {
        if (yp3Var != null && Q3(yp3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.yp3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.T2(yp3):void");
    }

    public final void T3() {
        x41 x41Var = new x41(getParentActivity(), this.resourceProvider);
        x41Var.h(2131624009, new String[0]);
        x41Var.b.setText(qo6.M0(2131742157, null));
        q51.g(this, x41Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, qp7 qp7Var, int i, boolean z2) {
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
        if (qp7Var != null) {
            int i5 = qp7Var.j.get(j, Integer.MIN_VALUE);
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
                    if (((TLRPC.Dialog) this.W1.get(i7)).id == j) {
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
        if (qp7Var != null) {
            LongSparseIntArray longSparseIntArray = qp7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().M3(qp7Var);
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
                    } else if (((TLRPC.Dialog) v3.get(i8)).id == j) {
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
                    arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i3));
                    this.i0[0].y.D();
                    this.i0[0].b(true);
                    yp3 yp3Var = this.i0[0];
                    ao3 ao3Var = yp3Var.c;
                    if (yp3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    ao3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    an.i3(new zm3(this, (byte) 26), 200L);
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
        lce G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e n0 = iu0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
        } else if (obj instanceof vh7) {
            vh7 vh7Var = (vh7) obj;
            Bundle bundle = new Bundle();
            int i3 = (vh7.E0(vh7Var.k) > 0L ? 1 : (vh7.E0(vh7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = vh7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", vh7.E0(message));
            } else {
                bundle.putLong("chat_id", -vh7.E0(message));
            }
            bundle.putInt("message_id", vh7Var.i1());
            rx1 rx1Var = new rx1(bundle);
            J3(rx1Var, vh7Var);
            presentFragment(rx1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(ord.X5));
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
                yp3[] yp3VarArr = this.i0;
                if (i < yp3VarArr.length) {
                    yp3 yp3Var = yp3VarArr[i];
                    if (yp3Var != null) {
                        vp3 vp3Var = yp3Var.a;
                        vp3Var.setPadding(0, vp3Var.j3, 0, M2);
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
        TLRPC.User user;
        yea yeaVar = this.G0.u0;
        if (i >= yeaVar.d0 && i < yeaVar.e0) {
            lce G = yeaVar.G(i);
            if (G != null) {
                obj = G.H;
            } else {
                obj = null;
            }
        } else {
            obj = Boolean.FALSE;
        }
        if (obj instanceof TLRPC.User) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = qo6.M0(2131754133, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.a0(null, null, 2131754132, "\"" + zfe.r(user) + "\"");
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.j(qo6.M0(2131745885, null), new eb2(this, (TLRPC.User) obj, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        yp3[] yp3VarArr = this.i0;
        if (yp3VarArr != null && !this.X1) {
            for (yp3 yp3Var : yp3VarArr) {
                if (yp3Var.getVisibility() == 0) {
                    if (z) {
                        yn3 yn3Var = yp3Var.y;
                        yn3Var.D();
                        yn3Var.A = true;
                    }
                    yp3Var.b(z);
                    T2(yp3Var);
                }
            }
        }
        np3 np3Var = this.D0;
        if (np3Var != null && np3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        wd2 wd2Var = this.D1;
        if (wd2Var != null) {
            wd2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + an.M(9.0f) + an.M(7.0f));
        }
    }

    public final void W3(yp3 yp3Var, View view, int i) {
        int i2;
        vic vicVar;
        if (view instanceof mh5) {
            return;
        }
        boolean z = view instanceof vl3;
        if (z) {
            vl3 vl3Var = (vl3) view;
            if (vl3Var.r2) {
                q5(vl3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, yp3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof hod)) {
            yp3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = sw2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            ap5 ap5Var = new ap5(m);
            ap5Var.a0 = new bo3(this);
            presentFragment(ap5Var);
            return;
        }
        if ((view instanceof yq3) && ((i2 = yp3Var.s) == 7 || i2 == 8)) {
            iq3 iq3Var = (iq3) yp3Var.d.Q.get(0);
            if (iq3Var != null && iq3Var.a == 17) {
                vicVar = iq3Var.i;
            } else {
                vicVar = null;
            }
            if (vicVar != null) {
                qp7 qp7Var = getMessagesController().Q[yp3Var.s - 7];
                if (qp7Var != null) {
                    int i5 = qp7Var.a;
                    ?? e11Var = new e11(this, false);
                    e11Var.S1 = -1;
                    e11Var.W1 = "";
                    e11Var.X1 = new ArrayList();
                    e11Var.Z1 = "";
                    e11Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    e11Var.c2 = arrayList;
                    e11Var.t2 = -1;
                    e11Var.w2 = -5;
                    e11Var.S1 = i5;
                    e11Var.U1 = vicVar;
                    arrayList.clear();
                    e11Var.a2 = vicVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((qp7) arrayList2.get(i4)).a == i5) {
                                e11Var.W1 = ((qp7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    e11Var.W0();
                    showDialog(e11Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((vl3) view).c2;
            an.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, yp3Var.d);
    }

    public final void W4(yp3 yp3Var) {
        int i;
        it4 it4Var;
        if (yp3Var.getVisibility() != 0) {
            return;
        }
        int i2 = yp3Var.d.w;
        if (yp3Var.s == 0 && F3() && yp3Var.a.getChildCount() == 0 && yp3Var.w == 2) {
            ((xh6) yp3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        yp3Var.d.getClass();
        yp3Var.d.Q();
        int b = yp3Var.d.b();
        if (b == 1 && i2 == 1 && yp3Var.d.d(0) == 5) {
            yp3Var.b(true);
        } else {
            yp3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                yp3Var.H.b(i2);
            }
        }
        try {
            vp3 vp3Var = yp3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                it4Var = yp3Var.x;
            } else {
                it4Var = null;
            }
            vp3Var.setEmptyView(it4Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        T2(yp3Var);
    }

    public final void X2() {
        int i;
        yp3 yp3Var;
        boolean z = true;
        float w3 = w3(true);
        np3 np3Var = this.D0;
        if (np3Var != null) {
            if (np3Var.getAlpha() == w3) {
                z = false;
            }
            float V1 = an.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            np3 np3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            np3Var2.setVisibility(i);
            if (z && (yp3Var = this.i0[0]) != null) {
                yp3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).w()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(zs7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.s(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (kq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(sw2.m("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(d93.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float V1 = an.V1(0.2f, 1.0f, f);
        jo3 jo3Var = this.H1;
        int i3 = 8;
        if (jo3Var != null) {
            jo3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            jo3 jo3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jo3Var2.setVisibility(i2);
        }
        wd2 wd2Var = this.D1;
        if (wd2Var != null) {
            wd2Var.setAlpha(f);
            wd2 wd2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            wd2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        kq7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        qy4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(df[] dfVarArr) {
        rt2.e(dfVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        ro3 ro3Var = this.K3;
        if (ro3Var != null && ro3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -an.M(81.0f);
        } else {
            i2 = 0;
        }
        yp3[] yp3VarArr = this.i0;
        if (z) {
            j97 j97Var = yp3VarArr[0].r;
            j97Var.b = 1;
            j97Var.d(i, i2, false, false);
            X4();
            return;
        }
        yp3VarArr[0].c.g1(i, i2);
        X4();
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qy4.d(this.k0, ayb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(df dfVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, q3d q3dVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((jlc) tLObject).confirm_text;
            hv hvVar = new hv(this, j, (byte) 13);
            Pattern pattern = dl.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = mfe.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    qsd.X(textView, ord.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (qo6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    je0 je0Var = new je0((krd) null);
                    je0Var.s(an.M(12.0f));
                    vg0 vg0Var = new vg0(parentActivity);
                    vg0Var.setRoundRadius(an.M(20.0f));
                    if (qo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(vg0Var, tzg.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    kl4.w(textView2, ord.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (qo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(qo6.M0(2131748887, null));
                    boolean z = qo6.a0;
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
                    frameLayout.addView(textView2, tzg.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (qo6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, tzg.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (zfe.B(user)) {
                            je0Var.p = 0.8f;
                            je0Var.f(12);
                            vg0Var.m(null, null, je0Var, user);
                        } else if (user.id == e2) {
                            je0Var.p = 0.8f;
                            je0Var.f(1);
                            vg0Var.m(null, null, je0Var, user);
                        } else {
                            je0Var.p = 1.0f;
                            je0Var.q(user);
                            vg0Var.g(user, je0Var);
                        }
                    } else {
                        je0Var.p(chat);
                        vg0Var.g(chat, je0Var);
                    }
                    textView.setText(an.X2(str));
                    alertDialog$Builder.j(qo6.M0(2131748907, null), new l0(hvVar, (byte) 12));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        dl.c0(this.currentAccount, tL_error, this, q3dVar, new Object[0]);
        getNotificationCenter().k(e38.x1, Long.valueOf(j), q3dVar, tL_error);
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        pea peaVar = this.c0;
        if (peaVar != null) {
            peaVar.b(true);
        }
        mp3 mp3Var = this.b0;
        if (mp3Var != null) {
            mp3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Rk));
        hashSet.add(Integer.valueOf(ord.Qk));
        hashSet.add(Integer.valueOf(ord.Vk));
        hashSet.add(Integer.valueOf(ord.Uk));
        hashSet.add(Integer.valueOf(ord.Tk));
        hashSet.add(Integer.valueOf(ord.Sk));
        hashSet.add(Integer.valueOf(ord.Li));
        hashSet.add(Integer.valueOf(ord.a8));
        hashSet.add(Integer.valueOf(ord.He));
        hashSet.add(Integer.valueOf(ord.Bj));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.Ge));
        hashSet.add(Integer.valueOf(ord.Fe));
        hashSet.add(Integer.valueOf(ord.Ee));
        hashSet.add(Integer.valueOf(ord.De));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.N8));
        hashSet.add(Integer.valueOf(ord.Z8));
        hashSet.add(Integer.valueOf(ord.Q8));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.O8));
        hashSet.add(Integer.valueOf(ord.M9));
        hashSet.add(Integer.valueOf(ord.L9));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.g9));
        hashSet.add(Integer.valueOf(ord.Rl));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.Y8));
        hashSet.add(Integer.valueOf(ord.X8));
        hashSet.add(Integer.valueOf(ord.W8));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.G7));
        hashSet.add(Integer.valueOf(ord.H7));
        hashSet.add(Integer.valueOf(ord.b9));
        hashSet.add(Integer.valueOf(ord.h9));
        hashSet.add(Integer.valueOf(ord.f9));
        hashSet.add(Integer.valueOf(ord.S8));
        hashSet.add(Integer.valueOf(ord.i9));
        hashSet.add(Integer.valueOf(ord.d9));
        hashSet.add(Integer.valueOf(ord.e9));
        hashSet.add(Integer.valueOf(ord.F7));
        hashSet.add(Integer.valueOf(ord.V7));
        hashSet.add(Integer.valueOf(ord.U7));
        hashSet.add(Integer.valueOf(ord.T7));
        hashSet.add(Integer.valueOf(ord.S7));
        hashSet.add(Integer.valueOf(ord.R7));
        hashSet.add(Integer.valueOf(ord.Q7));
        hashSet.add(Integer.valueOf(ord.P7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.E7));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.j6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.e7));
        hashSet.add(Integer.valueOf(ord.ik));
        hashSet.add(Integer.valueOf(ord.T5));
        hashSet.add(Integer.valueOf(ord.v9));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.s9));
        hashSet.add(Integer.valueOf(ord.r9));
        hashSet.add(Integer.valueOf(ord.q9));
        hashSet.add(Integer.valueOf(ord.p9));
        hashSet.add(Integer.valueOf(ord.o9));
        hashSet.add(Integer.valueOf(ord.n9));
        hashSet.add(Integer.valueOf(ord.m9));
        hashSet.add(Integer.valueOf(ord.l9));
        hashSet.add(Integer.valueOf(ord.k9));
        hashSet.add(Integer.valueOf(ord.j9));
        hashSet.add(Integer.valueOf(ord.c9));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.V8));
        hashSet.add(Integer.valueOf(ord.U8));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.O9));
        hashSet.add(Integer.valueOf(ord.N9));
        hashSet.add(Integer.valueOf(ord.qi));
        hashSet.add(Integer.valueOf(ord.C5));
        hashSet.add(Integer.valueOf(ord.y8));
        hashSet.add(Integer.valueOf(ord.A8));
    }

    public final void b3() {
        float f;
        if (pxa.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        qy4.d(this.j0, ayb.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        yp3[] yp3VarArr;
        this.g0 = f;
        for (yp3 yp3Var : this.i0) {
            vp3 vp3Var = yp3Var.a;
            for (int i = 0; i < vp3Var.getChildCount(); i++) {
                View childAt = vp3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= yp3Var.d.f + 1) {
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
        qy4.d(this.n0, ayb.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        oo3 oo3Var = this.I0;
        if (oo3Var != null) {
            oo3Var.invalidate();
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
            yp3 yp3Var = this.i0[0];
            yp3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = yp3Var.a.g0();
                yp3[] yp3VarArr = this.i0;
                if (g0) {
                    yp3VarArr[0].a.post(new zm3(this, (byte) 0));
                } else {
                    yp3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        np3 np3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (np3Var = this.D0) != null && np3Var.getVisibility() == 0 && this.D0.O > 0) {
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
            gp3 gp3Var = this.G0;
            if (gp3Var != null) {
                gp3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        n40 n40Var = new n40(this, context, this.resourceProvider, (byte) 1);
        n40Var.setAllowOverlayTitle(true);
        n40Var.K0 = true;
        if (n40Var.J0 == null) {
            b6 b6Var = new b6(n40Var.getContext(), (byte) 0);
            n40Var.J0 = b6Var;
            n40Var.addView(b6Var);
        }
        qsd.l(n40Var, 3, ord.n8, getResourceProvider());
        qsd.a(n40Var, ord.t8, getResourceProvider(), true);
        qsd.l(n40Var, 1, ord.p8, getResourceProvider());
        qsd.b(n40Var, ord.s8, getResourceProvider(), true);
        if (n40Var.D1 == null) {
            c6 c6Var = new c6(n40Var, n40Var.getContext(), n40Var.N0, n40Var.S0);
            n40Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            n40Var.addView(n40Var.D1);
        }
        n40Var.getAdditionalSubTitleOverlayContainer().setTranslationX(an.M(4.0f));
        n40Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-an.M(3.0f));
        if (!this.inPreviewMode && (!an.S1() || this.b3 == 0 || N3())) {
            return n40Var;
        }
        n40Var.setOccupyStatusBar(false);
        return n40Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        ro3 ro3Var;
        wb wbVar;
        np3 np3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((ro3Var = this.K3) == null || !ro3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((np3Var = this.D0) == null || !np3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                np3 np3Var2 = this.D0;
                if (np3Var2 != null && np3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                np3 np3Var3 = this.D0;
                if (np3Var3 != null && np3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                pxa.m(this.currentAccount);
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

    public final void d3() {
        qy4.d(this.p0, ayb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, y66 y66Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            y66Var.v();
            if (getParentActivity() == null) {
                return;
            }
            tp3 tp3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            ho3 ho3Var = this.G1;
            if (ho3Var != null) {
                charSequence = ho3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.P0(i);
            zp3 zp3Var = new zp3(this.arguments);
            zp3Var.H2 = tp3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    zp3Var.I2 = null;
                } else {
                    zp3Var.I2 = arrayList;
                    zp3Var.J2 = null;
                    zp3Var.R2 = false;
                    if (zp3Var.G1 != null) {
                        zp3Var.K2(charSequence);
                    } else {
                        zp3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                zp3Var.g5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    zp3Var.K2 = null;
                } else {
                    zp3Var.K2 = charSequence2;
                    zp3Var.J2 = null;
                    zp3Var.I2 = null;
                    if (zp3Var.G1 != null) {
                        zp3Var.K2(charSequence);
                    } else {
                        zp3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.v0(zp3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        yp3 yp3Var;
        if (pxa.o() > 1 && il6.e(32768)) {
            yp3[] yp3VarArr = this.i0;
            if (z) {
                if (yp3VarArr != null && (yp3Var = yp3VarArr[0]) != null) {
                    yp3Var.setLayerType(2, null);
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
            if (yp3VarArr != null) {
                int i = 0;
                while (true) {
                    yp3[] yp3VarArr2 = this.i0;
                    if (i >= yp3VarArr2.length) {
                        break;
                    }
                    yp3 yp3Var2 = yp3VarArr2[i];
                    if (yp3Var2 != null) {
                        yp3Var2.setLayerType(0, null);
                        yp3Var2.setClipChildren(true);
                        yp3Var2.setClipToPadding(true);
                        yp3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            oo3 oo3Var = this.I0;
            if (oo3Var != null) {
                oo3Var.setLayerType(0, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof nz0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final void e0(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (pxa.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = q57.e0(this.currentAccount).H;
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
                            hk4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final void e3() {
        boolean z;
        wb wbVar;
        if (!this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        hk3 hk3Var = this.N3;
        if (hk3Var != null) {
            ((lw6) hk3Var.b).I.a(z, true);
        }
    }

    public final void e4() {
        kq7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        yp3[] yp3VarArr = this.i0;
        int i = 0;
        if (yp3VarArr != null) {
            int paddingTop = yp3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                yp3[] yp3VarArr2 = this.i0;
                if (i2 >= yp3VarArr2.length) {
                    break;
                }
                yp3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            q51 q51Var = this.t3;
            if (q51Var != null) {
                q51Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                yo yoVar = this.J3;
                float f2 = (int) f;
                float f3 = yoVar.f;
                yoVar.h = f2;
                yoVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(x0h.a(currentActionBarHeight, 0.0f, 1.0f));
                yo yoVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                yoVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    public final void f3() {
        Z2();
        qy4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            kq7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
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
        if (pxa.o() != 0) {
            il6.e(32768);
        }
        w5();
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        y66 y66Var = this.P0;
        if (y66Var != null) {
            y66Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745268;
        } else {
            i = 2131745375;
        }
        String M0 = qo6.M0(i, null);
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
            kq7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(e38.r, Boolean.TRUE);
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
    public final tw5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return tw5.b;
        }
        return tw5.a;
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
        ofFloat2.addUpdateListener(new cn3(this, (byte) 1));
        this.j4.setInterpolator(d93.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - x0h.a(((-this.R) - y3()) / an.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        mp3 mp3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        mp3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && yg2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || yg2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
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
                    if (((TLRPC.Dialog) this.W1.get(i4)).id == j) {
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
            D3.j(i3, j, new mn3(this, i, j, chat2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i7 = 0;
        while (true) {
            if (i7 >= arrayList2.size()) {
                break;
            } else if (((TLRPC.Dialog) arrayList2.get(i7)).id == j) {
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
        if (pxa.o() <= 0) {
            boolean z = a41.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (pxa.o() > 1 && il6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-an.M(40.0f));
                oo3 oo3Var = this.I0;
                if (oo3Var != null) {
                    oo3Var.setTranslationX(f2);
                }
                mp3 mp3Var = this.b0;
                if (mp3Var != null) {
                    mp3Var.setTranslationX(f2);
                }
                ro3 ro3Var = this.K3;
                if (ro3Var != null && ro3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-an.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            oo3 oo3Var2 = this.I0;
            if (oo3Var2 != null) {
                oo3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            mp3 mp3Var2 = this.b0;
            if (mp3Var2 != null) {
                mp3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            ro3 ro3Var2 = this.K3;
            if (ro3Var2 != null && ro3Var2.getFragmentView() != null) {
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
            float V1 = an.V1(0.98f, 1.0f, f2);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f2);
            cea ceaVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ceaVar.setVisibility(i2);
        }
        epe epeVar = this.e0;
        bp0 bp0Var = this.s;
        if (epeVar != null) {
            float f3 = 1.0f - bp0Var.e;
            epeVar.setAlpha(f3);
            epe epeVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            epeVar2.setVisibility(i);
        }
        gq4 gq4Var = this.f0;
        if (gq4Var != null) {
            float f4 = bp0Var.e;
            gq4Var.setAlpha(f4);
            gq4 gq4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            gq4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", mfe.h(this.currentAccount).e());
        presentFragment(new rx1(bundle));
    }

    public final void i5(yp3 yp3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            yp3Var.a.setViewsOffset(f);
            vp3 vp3Var = yp3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            vp3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > an.M(90.0f) && !this.Y) {
                oo3 oo3Var = this.I0;
                ValueAnimator valueAnimator = oo3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    oo3Var.i(oo3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new kn3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        ro3 ro3Var;
        if (!this.o2 && (ro3Var = this.K3) != null && ro3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (gr2.h(getThemedColor(ord.X5)) > 0.699999988079071d) {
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
            int i3 = an.n;
            int M = an.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = an.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            cq3 cq3Var = this.O1;
            if (cq3Var != null) {
                i2 = (int) cq3Var.c(an.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            gp3 gp3Var = this.G0;
            SparseArray sparseArray = gp3Var.h;
            gp3Var.Z0 = i7;
            gp3Var.a1 = i3;
            tda tdaVar = gp3Var.e0;
            if (z) {
                tdaVar.y1(0, i7, 0, i3);
            } else {
                tdaVar.setPadding(0, i7, 0, i3);
            }
            gp3Var.S0.j(gp3Var.Z0, gp3Var.a1, z);
            xea xeaVar = gp3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xeaVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = gp3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != gp3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = gp3Var.a1;
                xeaVar.requestLayout();
            }
            kfa.Q(gp3Var.l0, gp3Var.o0, gp3Var.Z0, gp3Var.a1, z);
            kfa.Q(gp3Var.q0, gp3Var.t0, gp3Var.Z0, gp3Var.a1, z);
            kfa.Q(gp3Var.x0, gp3Var.A0, gp3Var.Z0, gp3Var.a1, z);
            k09 k09Var = gp3Var.v0;
            int i10 = gp3Var.Z0;
            int i11 = gp3Var.a1;
            k09Var.setClipToPadding(false);
            cee ceeVar = k09Var.c;
            k09Var.N = z;
            k09Var.setPadding(0, i10, 0, i11);
            if (z) {
                ceeVar.y1(0, i10, 0, i11);
            } else {
                ceeVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ceeVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            k09Var.N = false;
            yda ydaVar = gp3Var.M0;
            if (ydaVar != null) {
                ydaVar.b(gp3Var.Z0, gp3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof op4) {
                    ((op4) view).j(gp3Var.Z0, gp3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < gp3Var.getChildCount(); i13++) {
                if (gp3Var.getChildAt(i13) instanceof op4) {
                    ((op4) gp3Var.getChildAt(i13)).j(gp3Var.Z0, gp3Var.a1, z);
                }
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        q57 e0 = q57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new zk7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        xt xtVar = new xt(getParentActivity(), this.currentAccount, getResourceProvider(), new uj3(this, r1, (byte) 3), new bg3(r1, (byte) 6));
        d01 j = g19.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = xtVar;
        j.V0 = (byte) 49;
        j.show();
        d01[] d01VarArr = {j};
        j.G(ord.b5);
    }

    @Override
    public final fb5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = an.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = kq7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new aq0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean k5(defpackage.vl3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.k5(vl3):boolean");
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            m4f.a(getParentActivity(), new vo7(this, tL_attachMenuBot, launchActivity, (byte) 15), null);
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
        t7 t7Var = this.q0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        t7 t7Var2 = this.q0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(t7Var2, property, f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new xo3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void m3() {
        if (an.S1()) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                gp3 gp3Var = this.G0;
                if (gp3Var != null) {
                    gp3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        nz0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().V0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("filterhint", false)) {
                g1.edit().putBoolean("filterhint", true).apply();
                an.i3(new zm3(this, (byte) 2), 1000L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.n5():void");
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        s6 v = this.actionBar.v(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new yf0(true));
            qsd.s(this.l1, ord.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = ord.t8;
            qsd.R(imageView2, ord.d0(getThemedColor(i), 1, -1), null, qsd.M(i), getResourceProvider());
            this.l1.setOnClickListener(new en3(this, (byte) 5));
            v.addView(this.l1, tzg.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(an.o());
        this.m1.setTextColor(getThemedColor(ord.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        v.addView(numberTextView2, tzg.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new q72((byte) 3));
        this.p1 = v.f(100, 2131232308, an.M(48.0f));
        this.q1 = v.f(104, 2131232271, an.M(48.0f));
        this.r1 = v.f(107, 2131232066, an.M(48.0f));
        this.o1 = v.g(102, 2131232123, an.M(48.0f), qo6.M0(2131751521, null));
        t7 g = v.g(0, 2131231253, an.M(48.0f), qo6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), tzg.o(5, -1));
        this.v1 = g.e(105, 2131232066, qo6.M0(2131754125, null));
        this.s1 = g.e(108, 2131232308, qo6.M0(2131751376, null));
        this.t1 = g.e(109, 2131232061, qo6.M0(2131750735, null));
        this.u1 = g.e(110, 2131232344, qo6.M0(2131750633, null));
        this.x1 = g.e(101, 2131232230, qo6.M0(2131748320, null));
        this.w1 = g.e(103, 2131232107, qo6.M0(2131752012, null));
        this.y1 = g.e(106, 2131232082, qo6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new jn3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        an.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131748961, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(qo6.M0(2131748962, null));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131749192, null), new fn3(this, (byte) 5));
                    showDialog(dfVar, new bn3(this, (byte) 1));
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
                gp3 gp3Var = this.G0;
                if (gp3Var != null) {
                    gp3Var.S();
                    return false;
                }
            }
        } else {
            y66 y66Var = this.P0;
            if (y66Var != null) {
                if (z) {
                    y66Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                np3 np3Var = this.D0;
                if (np3Var != null && np3Var.n) {
                    if (z) {
                        np3Var.setIsEditing(false);
                        l5(false);
                        return false;
                    }
                } else {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar != null && aVar.D()) {
                        if (z) {
                            gp3 gp3Var2 = this.G0;
                            if (gp3Var2 != null && gp3Var2.getVisibility() == 0) {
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
                        np3 np3Var2 = this.D0;
                        if (np3Var2 != null && np3Var2.getVisibility() == 0 && !this.m3) {
                            np3 np3Var3 = this.D0;
                            if (!np3Var3.T && !this.r3) {
                                ArrayList arrayList = np3Var3.h;
                                if (!arrayList.isEmpty() && np3Var3.P != ((oo4) arrayList.get(0)).a) {
                                    if (z) {
                                        np3 np3Var4 = this.D0;
                                        ArrayList arrayList2 = np3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            np3Var4.i((oo4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        ho3 ho3Var = this.G1;
                        if (ho3Var != null && ho3Var.Z0()) {
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else {
                            oo3 oo3Var = this.I0;
                            if (oo3Var.S == 0 && oo3Var.W.K0() != 0) {
                                oo3Var.h.E0(0);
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
        wb wbVar;
        np3 np3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                gp3 gp3Var = this.G0;
                if (gp3Var != null) {
                    gp3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (np3Var = this.D0) != null && np3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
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
            SharedPreferences g1 = kq7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                kq7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (b03.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        an.i3(new kn3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y66 y66Var = this.P0;
        if (y66Var != null) {
            y66Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        df dfVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (dfVar = this.Y1) != null && dialog == dfVar && getParentActivity() != null) {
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
            this.Z1 = kq7.h1().getBoolean("askAboutContacts", true);
            pxa.t();
        }
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new t5f(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.c(e38.r4);
            if (!this.q2) {
                this.O3.c(e38.R4);
                this.O3.c(e38.J4);
                this.O3.b(e38.S2);
                this.O3.b(e38.f2);
            }
            t5f t5fVar = this.O3;
            t5fVar.b(e38.r);
            t5fVar.b(e38.P2);
            t5fVar.b(e38.Q2);
            t5fVar.b(e38.R2);
            t5fVar.b(2);
            t5fVar.b(e38.a0);
            t5fVar.b(e38.N);
            t5fVar.b(e38.J2);
            t5fVar.b(e38.j0);
            t5fVar.b(e38.h0);
            t5fVar.b(e38.I);
            t5fVar.b(e38.J);
            t5fVar.b(e38.L);
            t5fVar.b(e38.R0);
            t5fVar.b(e38.u0);
            t5fVar.b(e38.z5);
            t5fVar.b(e38.U0);
            t5fVar.b(e38.V1);
            t5fVar.b(e38.k5);
            t5fVar.b(e38.L2);
            t5fVar.b(e38.f0);
            t5fVar.b(e38.u1);
            t5fVar.b(e38.h5);
            t5fVar.b(e38.i5);
            t5fVar.b(e38.M);
            t5fVar.b(e38.v5);
            t5fVar.b(e38.o5);
            this.O3.c(e38.p0);
        }
        t5f t5fVar2 = this.O3;
        t5fVar2.b(e38.v);
        t5fVar2.b(e38.b5);
        t5fVar2.b(e38.j5);
        t5fVar2.b(e38.V);
        t5fVar2.b(e38.U4);
        t5fVar2.b(e38.C5);
        t5fVar2.b(e38.E5);
        t5fVar2.b(e38.c3);
        t5fVar2.b(e38.g3);
        t5fVar2.b(e38.p5);
        t5fVar2.b(e38.E3);
        t5fVar2.b(e38.G3);
        t5fVar2.b(e38.b6);
        t5fVar2.b(e38.c6);
        t5fVar2.b(e38.W3);
        t5fVar2.b(e38.X3);
        if (this.W0 == 0) {
            this.O3.b(e38.I5);
            this.O3.b(e38.R1);
        }
        F4(getAccountInstance());
        npb S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new TLMethod<>(), new qob(S1, (byte) 4));
            }
        }
        getMessagesController().o3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ae3 ae3Var = this.a4;
            if (ae3Var.getParent() != null) {
                ((ViewGroup) ae3Var.getParent()).removeView(ae3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            npb S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            iba J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().j3(0, this.d3, true);
        }
        hm0 a = hm0.a(this.currentAccount);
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
                boolean z2 = a41.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new asc((byte) 15), new sg(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = an.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = an.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        an.r(this.W3);
        an.r(this.T3);
        this.S3.A();
        super.onFragmentDestroy();
        t5f t5fVar = this.O3;
        if (t5fVar != null) {
            t5fVar.a();
            this.O3 = null;
        }
        ho3 ho3Var = this.G1;
        if (ho3Var != null) {
            ho3Var.m1();
        }
        kxa kxaVar = this.L2;
        if (kxaVar != null) {
            kxaVar.j();
        }
        uj3 uj3Var = this.M2;
        if (uj3Var != null) {
            an.r(uj3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = a95.k1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            ho3 ho3Var = this.G1;
            int i = 0;
            if (ho3Var != null && ho3Var.Z0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    yp3[] yp3VarArr = this.i0;
                    if (i >= yp3VarArr.length) {
                        break;
                    }
                    yp3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    q51 q51Var = this.t3;
                    if (q51Var != null) {
                        q51Var.l();
                    }
                }
                gp3 gp3Var = this.G0;
                if (gp3Var != null) {
                    gp3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                yp3[] yp3VarArr2 = this.i0;
                if (i >= yp3VarArr2.length) {
                    break;
                }
                yp3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                q51 q51Var2 = this.t3;
                if (q51Var2 != null) {
                    q51Var2.l();
                }
            }
            gp3 gp3Var2 = this.G0;
            if (gp3Var2 != null) {
                gp3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        an.r(this.T3);
        this.S3.A();
        q51 q51Var = this.W;
        if (q51Var != null) {
            q51Var.b();
            this.W = null;
        }
        ro3 ro3Var = this.K3;
        if (ro3Var != null) {
            ro3Var.r = true;
            yo3 yo3Var = ro3Var.a;
            if (yo3Var != null) {
                yo3Var.onPause();
            }
        }
        y66 y66Var = this.P0;
        if (y66Var != null) {
            y66Var.v();
        }
        ho3 ho3Var = this.G1;
        if (ho3Var != null) {
            ho3Var.o1();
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
            yp3[] yp3VarArr = this.i0;
            if (i < yp3VarArr.length) {
                yp3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        td0 td0Var;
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
                                c58.n(this.currentAccount).Y();
                                break;
                            } else {
                                n48.z0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                nz5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                an.h3(new kn3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = kq7.h1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (td0Var = FilesMigrationService.e) != null) {
                td0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        zp3 zp3Var;
        yp3 yp3Var;
        eo3 eo3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        dfa dfaVar;
        wb wbVar;
        super.onResume();
        E4();
        oo3 oo3Var = this.I0;
        char c = 0;
        if (oo3Var != null) {
            ArrayList arrayList = oo3Var.y;
            npb npbVar = oo3Var.s;
            npbVar.k(npbVar.g);
            npbVar.k(npbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = npbVar.x(((um3) arrayList.get(i)).c);
                if (x != null) {
                    npbVar.Z(x);
                }
            }
        }
        ro3 ro3Var = this.K3;
        if (ro3Var != null) {
            ro3Var.r = false;
            yo3 yo3Var = ro3Var.a;
            if (yo3Var != null) {
                yo3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                yp3[] yp3VarArr = this.i0;
                if (i2 >= yp3VarArr.length) {
                    break;
                }
                yp3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().o5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    yp3[] yp3VarArr2 = this.i0;
                    if (i3 >= yp3VarArr2.length) {
                        break;
                    }
                    yp3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        ho3 ho3Var = this.G1;
        if (ho3Var != null) {
            ho3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        gp3 gp3Var = this.G0;
        if (gp3Var != null && (dfaVar = gp3Var.h0) != null) {
            dfaVar.f();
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
                if ((i4 <= 28 || a41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zp3Var = this;
                mz2 mz2Var = new mz2(zp3Var, z4, z2, z3, parentActivity);
                if (zp3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                an.i3(mz2Var, j);
            } else {
                zp3Var = this;
            }
        } else {
            zp3Var = this;
            if (!zp3Var.q2 && zp3Var.b3 == 0 && zp3Var.d3 == 0 && ach.b() && !ach.a()) {
                if (zp3Var.getParentActivity() != null) {
                    if (!kq7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
                        int i5 = ord.F5;
                        alertDialog$Builder.l(2131624136, 72, zp3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, zp3Var.getResourceProvider());
                        String M0 = qo6.M0(2131746863, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = M0;
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new fn3(zp3Var, (byte) 8));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), new ef3((byte) 22));
                        zp3Var.showDialog(dfVar);
                    }
                } else {
                    return;
                }
            } else if (zp3Var.b3 == 0 && zp3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (zp3Var.getParentActivity() != null) {
                    if (!kq7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zp3Var.getParentActivity());
                        int i6 = ord.F5;
                        alertDialog$Builder2.l(2131624136, 72, zp3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, zp3Var.getResourceProvider());
                        String M02 = qo6.M0(2131746879, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.X = M02;
                        alertDialog$Builder2.j(qo6.M0(2131746865, null), new fn3(zp3Var, (byte) 9));
                        alertDialog$Builder2.g(qo6.M0(2131751695, null), new ef3((byte) 23));
                        zp3Var.showDialog(dfVar2);
                    }
                } else {
                    return;
                }
            }
        }
        zp3Var.m5();
        if (zp3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                yp3[] yp3VarArr3 = zp3Var.i0;
                if (i7 >= yp3VarArr3.length) {
                    break;
                }
                yp3 yp3Var2 = yp3VarArr3[i7];
                if (yp3Var2.s == 0 && yp3Var2.w == 2 && yp3Var2.c.K0() == 0 && zp3Var.F3()) {
                    zp3Var.i0[i7].c.g1(1, (int) zp3Var.R);
                }
                yp3[] yp3VarArr4 = zp3Var.i0;
                if (i7 == 0) {
                    yp3VarArr4[i7].d.getClass();
                } else {
                    yp3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        zp3Var.o5();
        zp3Var.setBulletinDelegate(new i00(zp3Var, (byte) 10));
        if (zp3Var.v3) {
            an.a3(zp3Var.getParentActivity(), zp3Var.classGuid);
        }
        zp3Var.O5(0, false);
        zp3Var.E5(false, true);
        zp3Var.M5(false);
        zp3Var.U2();
        zp3Var.e3();
        if (zp3Var.D0 != null && (yp3Var = zp3Var.i0[0]) != null && (eo3Var = yp3Var.d) != null) {
            int i8 = eo3Var.h;
            if (i8 == 7 || i8 == 8) {
                qp7[] qp7VarArr = zp3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                qp7 qp7Var = qp7VarArr[c];
                if (qp7Var != null) {
                    zp3Var.D0.k(qp7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (pxa.o() <= 0) {
            boolean z2 = a41.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(ord.X5));
            O2();
            z5();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        zp3 zp3Var;
        ro3 ro3Var = this.K3;
        if (ro3Var != null && ro3Var.c()) {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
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
        if (!z && (zp3Var = this.c3) != null) {
            zp3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ro3 ro3Var = this.K3;
        if (ro3Var != null && ro3Var.c()) {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            wb wbVar = this.O0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.O0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
                }
            }
        }
        e3();
    }

    public final void p3() {
        int i;
        gp3 gp3Var = this.G0;
        if ((gp3Var != null && gp3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        gp3 gp3Var2 = new gp3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new hk3(this, (byte) 2));
        this.G0 = gp3Var2;
        this.glassEngine.c(gp3Var2);
        ((sp3) this.fragmentView).addView(this.G0, this.F0);
        gp3 gp3Var3 = this.G0;
        gp3Var3.h0.Y = new ip3(this);
        gp3Var3.o0.setOnItemClickListener(new fn3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new fn3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new gn3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new fn3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new fn3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new bo3(this));
        this.G0.setFilteredSearchViewDelegate(new fn3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.p5(long, android.view.View):void");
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
                yp3[] yp3VarArr = this.i0;
                if (i >= yp3VarArr.length) {
                    break;
                }
                yp3VarArr[i].d.getClass();
                i++;
            }
        }
        ns5 ns5Var = this.t0;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        ns5 ns5Var2 = this.u0;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
        q51.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new bp3(this, parentActivity);
                FrameLayout.LayoutParams d = tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((sp3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        String str;
        q51 K;
        int i = -this.Q3;
        this.Q3 = i;
        an.F3(i, view, null);
        oz0.APP_ERROR.a();
        if (j >= 0) {
            str = zfe.r(kq7.w1(this.currentAccount).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().T3()) {
            K = x51.b0(this).Q(2131624228, 36, an.X2(qo6.a0(null, null, 2131743209, str)));
        } else {
            K = x51.b0(this).K(2131624228, an.X2(qo6.a0(null, null, 2131743209, str)), qo6.M0(2131743208, null), new kn3(this, (byte) 3));
        }
        K.j();
    }

    public final void r3(final long j, final long j2, boolean z, final u3e u3eVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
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
                        if (dm3.B(j)) {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (b2 != null) {
                                M0 = qo6.M0(2131745152, null);
                                b0 = qo6.b0(this.k2, zfe.r(b2));
                                M02 = qo6.M0(2131745196, null);
                            } else {
                                return;
                            }
                        } else if (dm3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = qo6.M0(2131745152, null);
                                b0 = qo6.b0(this.l2, qo6.M0(2131745463, null));
                                M02 = qo6.M0(2131745196, null);
                            } else {
                                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                                if (b22 != null && this.k2 != null) {
                                    M0 = qo6.M0(2131745152, null);
                                    b0 = qo6.b0(this.k2, zfe.r(b22));
                                    M02 = qo6.M0(2131745196, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                            if (O0 != null) {
                                String str = O0.title;
                                if (j2 != 0 && (g = getMessagesController().m4.g(O0.id, j2)) != null) {
                                    str = ((Object) str) + " " + g.title;
                                }
                                if (this.m2 != null) {
                                    M0 = qo6.M0(2131754359, null);
                                    b0 = qo6.b0(this.m2, str);
                                    M02 = qo6.M0(2131754479, null);
                                } else {
                                    M0 = qo6.M0(2131745152, null);
                                    b0 = qo6.b0(this.l2, str);
                                    M02 = qo6.M0(2131745196, null);
                                }
                            } else {
                                return;
                            }
                        }
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = an.X2(b0);
                        alertDialog$Builder.j(M02, new ve() {
                            @Override
                            public final void o(df dfVar2, int i2) {
                                zp3.this.r3(j, j2, false, u3eVar);
                            }
                        });
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        if (showDialog(dfVar) == null) {
                            dfVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable zi2Var = new zi2(this, j, new e60(this, j, j2, u3eVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        u5(getMessagesController().O0(Long.valueOf(-j)), zi2Var, null);
                        return;
                    }
                    TLRPC.User b23 = getMessagesController().b2(Long.valueOf(j));
                    TLRPC.User b24 = getMessagesController().b2(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = qo6.a0(null, null, 2131754027, zfe.k(b23, true), zfe.k(b24, true));
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = a0;
                    dfVar2.X = TextUtils.concat(an.X2(qo6.a0(null, null, 2131754028, zfe.k(b23, true), zfe.k(b24, true))));
                    alertDialog$Builder2.j(qo6.a0("Send", null, 2131745196, new Object[0]), new oq2(zi2Var, (byte) 24));
                    alertDialog$Builder2.g(qo6.a0("Cancel", null, 2131752532, new Object[0]), new oga((byte) 8));
                    showDialog(dfVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zs7.a(j, j2));
                    if (this.H2.s(this, arrayList, null, false, this.O2, this.P2, this.Q2, u3eVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (dm3.D(j)) {
                TLRPC.User b25 = getMessagesController().b2(Long.valueOf(j));
                if (!b25.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = b25;
                chat = null;
            } else {
                TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(-j));
                if (yg2.N(O02) && yg2.w(1, O02)) {
                    chat = O02;
                    user = null;
                } else {
                    UndoView D32 = D3();
                    if (D32 != null) {
                        D32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            df dfVar3 = new df(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequest(tLMethod, new wn3(this, dfVar3, user, chat, j, (q3d) tLMethod));
            try {
                dfVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        kq7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                yp3[] yp3VarArr = this.i0;
                if (i < yp3VarArr.length) {
                    if (z) {
                        yp3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        yw5 yw5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (yw5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) yw5Var).o(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        kq7.w1(this.currentAccount).C4(0L, "PREMIUM_GRACE");
        y5();
    }

    public final void s5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.s5(boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        oo3 oo3Var = this.I0;
        if (oo3Var != null) {
            if (this.K0 && !z) {
                oo3Var.setVisibility(0);
            } else {
                oo3Var.setVisibility(8);
            }
        }
        D5(true);
        y5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                yp3[] yp3VarArr = this.i0;
                if (i < yp3VarArr.length) {
                    int childCount = yp3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof vl3) {
                                vl3 vl3Var = (vl3) childAt;
                                if (vl3Var.getDialogId() == j) {
                                    vl3Var.a0(z, true);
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

    public final void t4(x6c x6cVar) {
        kq7.w1(this.currentAccount).C4(0L, x6cVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !pxa.v) {
            if (!this.O || this.I0.g()) {
                gja[] gjaVarArr = new gja[1];
                TLRPC.User f = mfe.h(mfe.w0).f();
                i5b titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = an.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - an.M(16.0f);
                    i = an.M(4.0f) + (rect.centerX() - an.M(16.0f));
                    yo yoVar = this.J3;
                    if (yoVar != null) {
                        yoVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                so3 so3Var = new so3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), gjaVarArr);
                if (f != null && dm3.g(f.emoji_status) > 0) {
                    so3Var.setExpireDateHint(dm3.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    so3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof pn) {
                        l = Long.valueOf(((pn) drawable2).h());
                    } else {
                        l = null;
                    }
                    so3Var.setSelected(l);
                }
                so3Var.setSaveState(1);
                so3Var.x(this.I3, titleTextView);
                to3 to3Var = new to3(this, so3Var);
                this.Q0 = to3Var;
                gjaVarArr[0] = to3Var;
                to3Var.showAsDropDown(this.actionBar, an.M(16.0f), i2, 48);
                gjaVarArr[0].a();
            }
        }
    }

    public final void u4() {
        kq7.w1(this.currentAccount).C4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    public final void u5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.u5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(fm0 fm0Var) {
        ArrayList arrayList = fm0Var.c;
        if (arrayList.size() == 1) {
            x85 x85Var = new x85(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            x85Var.W0(true);
            showDialog(x85Var);
            return;
        }
        b85.c1(false, fm0Var);
    }

    public final void v5(boolean z) {
        yp3[] yp3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            yp3VarArr = this.i0;
            if (i2 >= yp3VarArr.length) {
                break;
            }
            yp3VarArr[i2].a.I0();
            i2++;
        }
        if (z && yp3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = yp3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().V0().size()) {
            qp7 qp7Var = (qp7) getMessagesController().V0().get(this.i0[c].h);
            boolean d = qp7Var.d();
            yp3[] yp3VarArr2 = this.i0;
            if (d) {
                yp3 yp3Var = yp3VarArr2[c];
                yp3Var.s = this.W0;
                vp3 vp3Var = yp3Var.a;
                int i4 = vp3.F3;
                vp3Var.M1();
            } else {
                if (yp3VarArr2[c ^ 1].s == 7) {
                    yp3VarArr2[c].s = 8;
                } else {
                    yp3VarArr2[c].s = 7;
                }
                yp3VarArr2[c].a.setScrollEnabled(true);
                kq7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                qp7[] qp7VarArr = messagesController.Q;
                qp7 qp7Var2 = qp7VarArr[c2];
                if (qp7Var2 != qp7Var) {
                    qp7VarArr[c2] = qp7Var;
                    int i5 = c2 ^ 1;
                    if (qp7VarArr[i5] == qp7Var) {
                        qp7VarArr[i5] = null;
                    }
                    if (qp7VarArr[c2] == null) {
                        if (qp7Var2 != null) {
                            qp7Var2.k.clear();
                            qp7Var2.l.clear();
                        }
                    } else {
                        messagesController.o5(null);
                    }
                }
            }
            yp3[] yp3VarArr3 = this.i0;
            if (yp3VarArr3.length > 1) {
                yp3VarArr3[1].I = qp7Var.p;
            }
            yp3 yp3Var2 = yp3VarArr3[c];
            eo3 eo3Var = yp3Var2.d;
            eo3Var.h = yp3Var2.s;
            eo3Var.f();
            yp3 yp3Var3 = this.i0[c];
            ao3 ao3Var = yp3Var3.c;
            if (yp3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            ao3Var.g1(i, (int) this.R);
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
        hm0 a = hm0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        fm0 fm0Var = a.c;
        if (fm0Var != null && !set.contains(fm0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = kq7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            e38.f(i).k(e38.p5, new Object[0]);
        }
        kq7.w1(this.currentAccount).C4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        q51 G = x51.b0(this).G(2131624048, 4, qo6.M0(2131753285, null));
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
        cea ceaVar = this.d0;
        if (ceaVar != null && ceaVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = an.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + kl4.z(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        mp3 mp3Var = this.b0;
        if (mp3Var != null && mp3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = an.M(4.0f) * f5;
        np3 np3Var = this.D0;
        if (np3Var != null) {
            np3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + an.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        cq3 cq3Var = this.O1;
        if (cq3Var != null) {
            float f14 = f6 - M;
            int i2 = -an.M(3.0f);
            if (this.e0 == null) {
                i = an.M(44.0f);
            } else {
                i = 0;
            }
            cq3Var.setTranslationY(an.V1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        bq3 bq3Var = this.P1;
        if (bq3Var != null) {
            bq3Var.setTranslationY(f13 - M);
            float Y1 = an.Y1(Math.min(f9, f7), an.M(7.0f), an.M(50.0f));
            bq3 bq3Var2 = this.P1;
            float min = Math.min(an.M(40.0f), (f10 + f8) - Y1);
            Matrix matrix = bq3Var2.b;
            if (bq3Var2.e != Y1 || bq3Var2.f != min) {
                bq3Var2.e = Y1;
                bq3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = bq3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                bq3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    @Override
    public final void x() {
        Z4(true, true);
    }

    public final int x3() {
        if (this.O) {
            return an.M(48.0f) + an.M(81.0f);
        }
        return an.M(48.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            q51 I = x51.b0(this).I(2131624048, qo6.M0(2131746422, null), qo6.M0(2131746421, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (userFull != null) {
            int i = userFull.flags2;
            if (tL_birthday == null) {
                userFull.flags2 = i & (-33);
            } else {
                userFull.flags2 = i | 32;
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().q2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = qo6.M0(2131746418, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131746419, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                showDialog(dfVar);
                return;
            }
            return;
        }
        sw2.v(null, 2131743328, x51.b0(this), 2131624012, 36);
    }

    public final void x5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.x5(boolean):void");
    }

    public final int y3() {
        if (this.O) {
            return an.M(81.0f);
        }
        return 0;
    }

    public final void y4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        ?? tLMethod = new TLMethod();
        tLMethod.birthday = tL_birthday;
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            tL_birthday2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tLMethod, new aq0(this, c2, tL_birthday2, (byte) 21), 1024);
        kq7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    public final void y5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.y5():void");
    }

    public final qp7 z3(yp3 yp3Var) {
        char c;
        if (yp3Var != null) {
            int i = yp3Var.s;
            if (i == 7 || i == 8) {
                qp7[] qp7VarArr = getMessagesController().Q;
                if (yp3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return qp7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        kq7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
        q51 K = x51.b0(this).K(2131623982, qo6.M0(2131753668, null), qo6.M0(2131745051, null), new zm3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        tda tdaVar;
        vp3 vp3Var;
        boolean z;
        int i;
        try {
            ho3 ho3Var = this.G1;
            if (ho3Var != null && ho3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(ord.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ord.s8));
            }
            np3 np3Var = this.D0;
            int i2 = 0;
            if (np3Var != null && (np3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = ord.pi;
                } else {
                    i = ord.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(ord.K8), false);
                    this.actionBar.Q(getThemedColor(ord.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(ord.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    yp3[] yp3VarArr = this.i0;
                    if (i2 >= yp3VarArr.length) {
                        break;
                    }
                    yp3 yp3Var = yp3VarArr[i2];
                    if (yp3Var != null && (vp3Var = yp3Var.a) != null) {
                        vp3Var.setGlowColor(getThemedColor(ord.X5));
                    }
                    i2++;
                }
            }
            gp3 gp3Var = this.G0;
            if (gp3Var != null && (tdaVar = gp3Var.e0) != null) {
                tdaVar.setGlowColor(getThemedColor(ord.X5));
            }
            jo3 jo3Var = this.H1;
            if (jo3Var != null) {
                jo3Var.setScrimViewBackgroundColor(getThemedColor(ord.X5));
            }
            ns5 ns5Var = this.t0;
            if (ns5Var != null) {
                ns5Var.i(getThemedColor(ord.oj));
            }
            ns5 ns5Var2 = this.u0;
            if (ns5Var2 != null) {
                ns5Var2.i(getThemedColor(ord.oj));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void J() {
    }
}
