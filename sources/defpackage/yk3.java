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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public class yk3 extends e implements gr7, cn4, y94, km6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final dh3 G4 = new dh3((byte) 1);
    public static float H4;
    public mk3 A0;
    public bb2 A1;
    public boolean A2;
    public float A3;
    public final RectF A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public int C4;
    public fk3 D0;
    public gj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public una E0;
    public ij3 E1;
    public sk3 E2;
    public Drawable E3;
    public boolean F;
    public nj3 F0;
    public r7 F1;
    public ArrayList F2;
    public tl F3;
    public boolean G;
    public zk3 G0;
    public final TextPaint G1;
    public String G2;
    public ym G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public ej3 H1;
    public CharSequence H2;
    public qj3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public nja I2;
    public final fj3 I3;
    public ValueAnimator J;
    public float J0;
    public ej3 J1;
    public bi3 J2;
    public final fj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public eo3 K3;
    public boolean L;
    public sb L0;
    public bl3 L1;
    public boolean L2;
    public oda L3;
    public boolean M;
    public hx5 M0;
    public al3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public sj3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public xl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public xdc P1;
    public int P2;
    public final oda P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final hi3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public np2 S1;
    public int S2;
    public boolean S3;
    public h31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final hi3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public hd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public wy7 X0;
    public boolean X1;
    public boolean X2;
    public ja3 X3;
    public lk3 Y;
    public tg3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public j1a Z;
    public tg3 Z0;
    public TLObject Z1;
    public yk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public v0a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final qm0 b;
    public tnc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final qm0 c;
    public sj4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final qm0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public ne0 d3;
    public float d4;
    public final qm0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public bc0 e3;
    public boolean e4;
    public final qm0 f;
    public xk3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public qd0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final qm0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public yq5 h4;
    public vr3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public r7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public h31 k4;
    public r7 l0;
    public r7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public r7 m0;
    public r7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final qm0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public r19 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public kj5 q0;
    public a8 q1;
    public String q2;
    public h31 q3;
    public final as3 q4;
    public final qm0 r;
    public kj5 r0;
    public a8 r1;
    public final ti7 r2;
    public final on r3;
    public final g25 r4;
    public final qm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final g25 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final d25 t4;
    public xr4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final wl0 u4;
    public xr4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final wl0 v4;
    public final l8d w;
    public o51 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final wl0 w4;
    public boolean x;
    public xz1 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final wl0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public pi3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public yk3(Bundle bundle) {
        super(bundle);
        byte b;
        wl0 wl0Var;
        wl0 wl0Var2;
        wl0 wl0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        q53 q53Var = q53.h;
        this.b = new qm0(1, this, q53Var, 350L, false);
        this.c = new qm0(2, this, q53Var, 350L, false);
        this.d = new qm0(3, this, q53Var, 350L, false);
        this.e = new qm0(4, this, q53Var, 350L, false);
        this.f = new qm0(5, this, q53Var, 350L, false);
        this.h = new qm0(6, this, q53Var, 350L, false);
        this.n = new qm0(7, this, q53Var, 350L, false);
        this.r = new qm0(8, this, q53Var, 350L, false);
        this.s = new qm0(9, this, q53Var, 350L, false);
        this.w = new l8d(new hi3(this, (byte) 7));
        this.y = -1;
        this.G = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.R = true;
        this.d0 = 1.0f;
        this.z0 = new UndoView[2];
        this.c1 = new ArrayList();
        this.h1 = new Paint();
        this.k1 = new ArrayList();
        new Paint(1);
        this.G1 = new TextPaint(1);
        this.W1 = true;
        this.e2 = true;
        this.k2 = true;
        this.r2 = new Object();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new on((int[]) null);
        this.I3 = new fj3(this, (byte) 0);
        this.J3 = new fj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = bc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        dt3 dt3Var = new dt3((byte) 23);
        xd xdVar = new xd(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = dt3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = xdVar;
        this.P3 = obj;
        this.Q3 = new hi3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new hi3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.z4 = arrayList;
        RectF rectF = new RectF();
        this.A4 = rectF;
        RectF rectF2 = new RectF();
        this.B4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        d25 d = this.glassEngine.d(new di3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            as3 as3Var = new as3(false);
            this.q4 = as3Var;
            g25 g25Var = new g25(d);
            this.s4 = g25Var;
            g25Var.f = d;
            g25Var.d = as3Var;
            g25Var.e = -2;
            g25 g25Var2 = new g25(null);
            this.r4 = g25Var2;
            g25Var2.f = d;
            g25Var2.d = as3Var;
            g25Var2.e = -3;
            wl0Var2 = new wl0(g25Var, g25Var, g25Var);
            this.w4 = wl0Var2;
            wl0Var2.k = true;
            if (mb6.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            wl0Var2.d = M;
            wl0Var2.e = M;
            wl0Var = new wl0(g25Var2, g25Var2, g25Var2);
            this.u4 = wl0Var;
            wl0Var.k = true;
            int M2 = gl.M(48.0f);
            wl0Var.d = M2;
            wl0Var.e = M2;
            wl0Var3 = new wl0(g25Var2, g25Var2, g25Var2);
            this.v4 = wl0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            wl0Var = new wl0(d, d, d);
            this.u4 = wl0Var;
            wl0Var2 = new wl0(d, d, d);
            this.w4 = wl0Var2;
            wl0Var3 = new wl0(d, d, d);
            this.v4 = wl0Var3;
        }
        wl0 wl0Var4 = new wl0(d, d, d);
        this.x4 = wl0Var4;
        j15 j15Var = this.glassEngine;
        wl0Var2.j = j15Var;
        wl0Var.j = j15Var;
        wl0Var3.j = j15Var;
        wl0Var4.j = j15Var;
    }

    public static void B3(ov1 ov1Var, z77 z77Var) {
        CharSequence charSequence;
        if (z77Var != null && z77Var.r2()) {
            try {
                if (!TextUtils.isEmpty(z77Var.z)) {
                    charSequence = z77Var.z;
                } else {
                    charSequence = z77Var.v;
                }
                CharSequence w1 = gl.w1(charSequence, z77Var.a2, null);
                if (w1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                    gq4[] gq4VarArr = (gq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gq4.class);
                    if (gq4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(gq4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(gq4VarArr[0]);
                        for (int i = 1; i < gq4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(gq4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(gq4VarArr[i]);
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
                        ov1Var.Kb(z77Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public static int e2(yk3 yk3Var) {
        return yk3Var.currentAccount;
    }

    public static int g2(yk3 yk3Var) {
        return yk3Var.currentAccount;
    }

    public static int h2(yk3 yk3Var) {
        return yk3Var.classGuid;
    }

    public static tg3 m3(xk3 xk3Var) {
        uk3 uk3Var = xk3Var.a;
        for (int i = 0; i < uk3Var.getChildCount(); i++) {
            View childAt = uk3Var.getChildAt(i);
            if (childAt instanceof tg3) {
                tg3 tg3Var = (tg3) childAt;
                if (tg3Var.W()) {
                    return tg3Var;
                }
            }
        }
        return null;
    }

    public static void w4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (!zArr[i]) {
            fg7 s1 = fg7.s1(i);
            if (s1.k2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = fg7.s1(s1.currentAccount).X3;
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
                s1.k2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new lb7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new ra7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.l2) {
                s1.l2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new ra7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.u3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new ra7(s1, (byte) 5));
            }
            s1.o3(0, yfc.h(i).f(), false);
            pw2.r(i).f();
            nv6.d0(i).w(false);
            gl.e3(new ie3(k5Var, (byte) 3), 200L);
            Iterator it = s1.z3.iterator();
            while (it.hasNext()) {
                nv6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    @Override
    public final g25 A() {
        return this.s4;
    }

    public final void A2(qj4 qj4Var) {
        fk3 fk3Var;
        if (this.s3 && (fk3Var = this.D0) != null) {
            ArrayList arrayList = fk3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (qj4Var.b((qj4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(qj4Var);
            lk3 lk3Var = this.Y;
            ArrayList arrayList2 = lk3Var.H;
            arrayList2.add(qj4Var);
            lk3Var.K = arrayList2.size() - 1;
            lk3Var.f();
            this.Y.r.getText().clear();
            s5(true, null, null, false, true);
        }
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            u5(true);
            if (z) {
                kj5 kj5Var = this.q0;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                kj5 kj5Var2 = this.r0;
                if (kj5Var2 != null) {
                    kj5Var2.f(true);
                }
            }
        }
    }

    public final void A4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        yx0 i4 = vo8.i(getParentActivity(), false, 1, null);
        if (getMessagesStorage().M != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232223;
        } else {
            i = 0;
        }
        if (sja.m1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = ue6.M0(2131748428, null);
        } else {
            str = null;
        }
        if (sja.m1) {
            i3 = 2131746965;
        } else {
            i3 = 2131749070;
        }
        CharSequence[] charSequenceArr = {str, ue6.M0(i3, null)};
        b30 b30Var = new b30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = b30Var;
        showDialog(i4);
    }

    public final void A5(TLRPC.User user, boolean z) {
        tl tlVar;
        vsb vsbVar;
        nj3 nj3Var = this.F0;
        tl tlVar2 = null;
        if (nj3Var != null && (tlVar = nj3Var.b0) != null && nj3Var.r0 != null) {
            Long i = lgc.i(user);
            if (i != null) {
                tlVar.j(i.longValue(), z);
                tlVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    fg7.s1(nj3Var.f);
                    if (fg7.F2(user)) {
                        if (nj3Var.O0 == null) {
                            nj3Var.O0 = nj3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            nj3Var.O0 = new ul(gl.M(18.0f), gl.M(18.0f), nj3Var.O0);
                        }
                        Drawable drawable = nj3Var.O0;
                        int i2 = zsb.qi;
                        yk3 yk3Var = nj3Var.f0;
                        if (yk3Var != null) {
                            vsbVar = yk3Var.getResourceProvider();
                        } else {
                            vsbVar = null;
                        }
                        xtb.x(nj3Var, drawable, i2, vsbVar, PorterDuff.Mode.MULTIPLY);
                        tlVar.g(nj3Var.O0, z);
                        tlVar.m(false, z);
                    }
                }
                tlVar.g(null, z);
                tlVar.m(false, z);
            }
            tlVar.k(Integer.valueOf(nj3Var.f(zsb.qi)));
            nj3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = lgc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new ci3(this, (byte) 1));
                e6a.s(this.currentAccount);
            } else {
                if (user != null) {
                    fg7.s1(this.currentAccount);
                    if (fg7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new ul(gl.M(18.0f), gl.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(zsb.qi);
                        this.D4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new ci3(this, (byte) 2));
                        e6a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            tl tlVar3 = this.F3;
            int i4 = zsb.qi;
            tlVar3.k(Integer.valueOf(getThemedColor(i4)));
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(getThemedColor(i4));
            }
            sj3 sj3Var = this.N0;
            if (sj3Var != null && (sj3Var.getContentView() instanceof e6a)) {
                ara titleTextView = this.actionBar.getTitleTextView();
                e6a e6aVar = (e6a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    tl tlVar4 = this.F3;
                    if (rightDrawable == tlVar4) {
                        tlVar2 = tlVar4;
                    }
                }
                e6aVar.y(tlVar2, titleTextView);
            }
        }
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && us7.z0(parentActivity)) {
                if (z) {
                    showDialog(new us7(parentActivity, !g1f.a(), new ii3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    hd hdVar = ij.v(parentActivity, new vh3(this, (byte) 1)).a;
                    this.V1 = hdVar;
                    showDialog(hdVar);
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
            } else if ((i <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.B0) {
                    this.B0 = false;
                    d5();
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

    public final void B4(android.view.View r27, int r28, defpackage.pb9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.B4(android.view.View, int, pb9):void");
    }

    public final void B5() {
        kj5 kj5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            t5();
            if (!this.R3 && k5 && (kj5Var = this.q0) != null) {
                kj5Var.w();
            }
            this.R3 = k5;
        }
        xr4 xr4Var = this.u0;
        if (xr4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            xr4Var.setImageResource(2131231201);
            this.u0.setContentDescription(ue6.M0(2131751311, null));
            return;
        }
        xr4Var.setImageResource(2131231112);
        this.u0.setContentDescription(ue6.M0(2131748016, null));
    }

    public final void C2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                nja njaVar = new nja(getParentActivity(), getResourceProvider());
                this.I2 = njaVar;
                njaVar.setLayoutClickListener(new ci3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new di3(this, (byte) 11));
                gj3 gj3Var = this.D1;
                nja njaVar2 = this.I2;
                if (njaVar2 == null) {
                    gj3Var.getClass();
                } else {
                    gj3Var.v2 = njaVar2;
                    gj3Var.addView(njaVar2, 0, rxe.e(-1, 48, 51));
                    gj3Var.V3 = false;
                    gj3Var.T();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (y3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    nja njaVar3 = this.I2;
                    njaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        njaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        nja njaVar4 = this.I2;
                        njaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            njaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            gj3 gj3Var2 = this.D1;
            if (y3()) {
                i = 2131754447;
            } else {
                i = 2131745182;
            }
            gj3Var2.setOverrideHint(ue6.M0(i, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            y5();
        }
    }

    public final void C3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.C3(int):void");
    }

    public final boolean C4(View view, int i, float f, pb9 pb9Var) {
        y1a y1aVar;
        long j;
        y1a y1aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof xl3) && pb9Var.d(i) != 21) {
            if (!this.actionBar.C() && !gl.P1() && !this.n2 && (view instanceof tg3)) {
                tg3 tg3Var = (tg3) view;
                if (!getMessagesController().v2(tg3Var.getDialogId()) && !this.H3.c() && tg3Var.Z(f)) {
                    return b5(tg3Var);
                }
            }
            qj3 qj3Var = this.H3;
            if (qj3Var == null || !qj3Var.c()) {
                fk3 fk3Var = this.D0;
                boolean z = true;
                if (fk3Var != null && pb9Var == (y1aVar2 = fk3Var.e0)) {
                    Object I = y1aVar2.I(i);
                    fk3 fk3Var2 = this.D0;
                    if (!fk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ue6.M0(2131752011, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, qq4.j(this.currentAccount, chat, false));
                            } else {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                hdVar.U = ue6.a0("ClearSearchSingleChatAlertText", null, 2131752010, ue6.M0(2131745621, null));
                            } else {
                                hdVar.U = ue6.a0("ClearSearchSingleUserAlertText", null, 2131752008, pw2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            hdVar.U = ue6.a0("ClearSearchSingleUserAlertText", null, 2131752008, pw2.m(0, X1.first_name, X1.last_name));
                            E = bh3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(ue6.M0(2131752012, null), new u02(this, E, (byte) 1));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            xtb.X(textView, zsb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    fk3Var = fk3Var2;
                }
                if (fk3Var != null && pb9Var == (y1aVar = fk3Var.e0)) {
                    if (this.n2) {
                        B4(view, i, pb9Var);
                        return false;
                    }
                    if ((view instanceof qz8) && !y1aVar.N(i)) {
                        j = ((qz8) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        g5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((jl3) pb9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && G5(dialog.id)) {
                                if (this.T0 == 1 && d3() && this.o2 && getMessagesController().v2(dialog.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -dialog.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.T0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.P0);
                                    bundle.putBoolean("reply_to", this.O0);
                                    t4c t4cVar = new t4c(bundle);
                                    t4cVar.M0 = this;
                                    presentFragment(t4cVar);
                                    return false;
                                }
                                z2(dialog.id, view);
                                x5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            A4(view);
                            return false;
                        } else if (!this.actionBar.C() || !G3(dialog)) {
                            g5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void C5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        nj3 nj3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        nj3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-gl.M(81.0f))) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                nj3 nj3Var2 = this.F0;
                nj3Var2.setClipTop((int) (gl.m - nj3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-gl.M(81.0f)) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - gl.M(8.0f));
                this.F0.l(!this.H3.c(), i5);
                if (!this.N) {
                    f3 = this.I0;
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
        a aVar = this.actionBar;
        if (i7 != 0) {
            aVar.getTitlesContainer().setPivotY(gl.m);
            this.actionBar.getTitlesContainer().setPivotX(gl.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-gl.M(30.0f));
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f7);
            float f8 = (1.0f - this.w3) * f6;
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
        float f9 = 1.0f - this.w3;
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

    @Override
    public final void D(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (sja.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = nv6.d0(this.currentAccount).E;
                    String o0 = PremiumPreviewFragment.o0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(o0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            ud4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final String D2() {
        String r;
        ArrayList arrayList = this.K2;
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
                    sb.append(ue6.M0(2131745621, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = bh3.k(i2, longValue);
                    } else {
                        r = bh3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return ue6.a0(null, null, 2131745159, sb.toString());
        }
        return ue6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final boolean D3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void D4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (yfc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new i13((byte) 12));
        hx5 K = hx5.K(this, view);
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
                int i3 = zsb.i6;
                Drawable Y = zsb.Y(getThemedColor(i3), 0, 0);
                ttb M = xtb.M(i3);
                vsb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                xtb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = yfc.h(intValue).f();
                bc0 bc0Var = new bc0((vsb) null);
                bc0Var.q(f);
                kk3 kk3Var = new kk3(this, getParentActivity(), z);
                linearLayout.addView(kk3Var, rxe.t(34, 34, 16, 12, 0, 0, 0));
                ne0 ne0Var = new ne0(getParentActivity());
                if (z) {
                    ne0Var.setScaleX(0.833f);
                    ne0Var.setScaleY(0.833f);
                }
                ne0Var.setRoundRadius(gl.M(16.0f));
                ne0Var.getImageReceiver().d = intValue;
                ne0Var.g(f, bc0Var);
                kk3Var.addView(ne0Var, rxe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                xtb.X(textView, zsb.j5, getResourceProvider());
                textView.setText(lgc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, rxe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd(this, intValue, K, (byte) 7));
                K.r(linearLayout, rxe.o(230, 48));
            }
        }
        ShapeDrawable b0 = zsb.b0(gl.M(24.0f), getThemedColor(zsb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
        K.E.set(-gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -gl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void D5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        abb u3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            qj3 qj3Var = this.H3;
            if ((qj3Var == null || !qj3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                rgb rgbVar = rgb.H2;
                int i2 = 0;
                if ((rgbVar != null && rgbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!E3() && u3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (E3()) {
                    z3 = !u3().h.isEmpty();
                } else {
                    if (!z2 && (((arrayList = (u3 = u3()).g) != null && arrayList.size() > 0) || u3.I())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = u3().H();
                }
                this.M = z2;
                boolean z6 = this.H0;
                if (!z2 && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.H0 = z4;
                if (z3 || z4) {
                    nj3 nj3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    nj3Var.p(z, z5);
                }
                boolean z7 = this.H0;
                int i3 = 8;
                float f3 = 0.0f;
                if (z7 != z6) {
                    if (z) {
                        ValueAnimator valueAnimator = this.K;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (this.H0 && !isInPreviewMode()) {
                            this.F0.setVisibility(0);
                        }
                        float f4 = this.I0;
                        if (this.H0) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
                        this.K = ofFloat;
                        ofFloat.addUpdateListener(new me0(this, (byte) 4));
                        this.K.addListener(new rh2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(q53.f);
                        this.K.start();
                    } else {
                        nj3 nj3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        nj3Var2.setVisibility(i);
                        if (this.H0) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.I0 = f;
                        View view = this.fragmentView;
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                }
                if (z3 != this.N) {
                    this.N = z3;
                    if (z3) {
                        this.F0.l(false, 1.0f);
                    }
                    if (z && !isInPreviewMode()) {
                        this.F0.setVisibility(0);
                        float f5 = -this.O;
                        if (!z3) {
                            f3 = p3();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat2;
                        ofFloat2.addUpdateListener(new ek3(this, f5, z3, f3));
                        this.J.addListener(new wj3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(q53.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    nj3 nj3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    nj3Var3.setVisibility(i3);
                    if (!z3) {
                        V4(0.0f);
                    } else {
                        this.A3 = -gl.M(81.0f);
                        V4(-p3());
                    }
                    while (true) {
                        xk3[] xk3VarArr = this.f0;
                        if (i2 >= xk3VarArr.length) {
                            break;
                        }
                        xk3 xk3Var = xk3VarArr[i2];
                        if (xk3Var != null) {
                            xk3Var.a.requestLayout();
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

    @Override
    public final List E() {
        return Arrays.asList(new bn4(ue6.M0(2131751605, null)), new bn4(ue6.M0(2131752033, null), new wh3(this, (byte) 28)), new bn4(ue6.M0(2131751606, null), new wh3(this, (byte) 29)));
    }

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f) + gl.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return gl.M(72.0f) + i2;
        }
        return i2 + this.o4;
    }

    public final boolean E3() {
        if (this.Y2 == 1) {
            return true;
        }
        return false;
    }

    public final void E4() {
        boolean z = true;
        try {
            ((o69) ((bc0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            yq5 yq5Var = new yq5(0, true, true);
            this.h4 = yq5Var;
            yq5Var.I = true;
            yq5Var.a = this;
            yq5Var.b = new jk3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(yfc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = yfc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        j22 j22Var = this.h4.c;
        if (j22Var != null) {
            j22Var.O();
        }
        yq5 yq5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        yq5Var2.n(z, new wh3(this, (byte) 5), new yh3(this, (byte) 0), 0);
    }

    public final void E5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            lf7 w3 = w3();
            this.U3 = -1;
            boolean z3 = false;
            if (w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            mk3 mk3Var = this.A0;
            if (z && mk3Var.getVisibility() == 0) {
                z3 = true;
            }
            mk3Var.m(z2, z3);
        }
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !ae2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean F3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!lgc.w(X1)) {
            return false;
        }
        ArrayList l = fg7.s1(this.currentAccount).h4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !fg7.s1(this.currentAccount).h4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void F4() {
        if (!this.R3) {
            kj5 kj5Var = this.r0;
            if (kj5Var != null) {
                if (kj5Var.W) {
                    return;
                }
                gl.C2(kj5Var);
            }
            SpannableStringBuilder O2 = gl.O2(ue6.N0("StoriesPremiumHint2").replace('\n', ' '), zsb.xj, 0, new hi3(this, (byte) 16), null);
            kj5 kj5Var2 = new kj5(getParentActivity(), 2);
            kj5Var2.r(8.0f);
            kj5Var2.d = 8000L;
            kj5Var2.j(true);
            kj5Var2.q(true);
            kj5Var2.h = gl.q.x - gl.M(148.0f);
            kj5Var2.u(O2);
            kj5Var2.o(1.0f, -40.0f);
            kj5Var2.i(getThemedColor(zsb.wj));
            this.r0 = kj5Var2;
            kj5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, rxe.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        kj5 kj5Var3 = this.q0;
        if (kj5Var3 != null) {
            kj5Var3.f(true);
        }
        vx n = fg7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new o76(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        rgb D = rgb.D(getParentActivity(), this.currentAccount);
        D.y = new hj3(this);
        D.R(null);
    }

    public final void F5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.F5(int, boolean):void");
    }

    public final void G2() {
        int themedColor;
        zn8 zn8Var;
        cj3 cj3Var;
        y1a y1aVar;
        ptb ptbVar;
        fk3 fk3Var = this.D0;
        if (fk3Var != null && (y1aVar = fk3Var.e0) != null && (ptbVar = y1aVar.l0) != null) {
            int childCount = ptbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ptbVar.getChildAt(i);
                if (childAt instanceof ej5) {
                    ej5 ej5Var = (ej5) childAt;
                    bc0 bc0Var = ej5Var.c;
                    boolean D = bh3.D(ej5Var.f);
                    int i2 = ej5Var.h;
                    if (D) {
                        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(ej5Var.f));
                        ej5Var.e = X1;
                        bc0Var.q(X1);
                    } else {
                        bc0Var.p(fg7.s1(i2).M0(Long.valueOf(-ej5Var.f)));
                        ej5Var.e = null;
                    }
                    ej5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i3 >= xk3VarArr.length) {
                    break;
                }
                xk3 xk3Var = xk3VarArr[i3];
                if (xk3Var != null && (cj3Var = xk3Var.n) != null) {
                    cj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(zsb.G8), true);
            this.actionBar.N(getThemedColor(zsb.E8), false, true);
            this.actionBar.N(getThemedColor(zsb.F8), true, true);
            this.actionBar.O(getThemedColor(zsb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(zsb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            tl tlVar = this.F3;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(themedColor2));
            }
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(themedColor2);
            }
        }
        xl3 xl3Var = this.O1;
        if (xl3Var != null) {
            zsb.F1(xl3Var.getBackground(), zsb.w0(null, zsb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(zsb.v8));
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.updateColors();
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            ul0 ul0Var = mk3Var.G0;
            if (ul0Var != null) {
                ul0Var.updateColors();
            }
            uo0 uo0Var = mk3Var.A0;
            if (uo0Var != null) {
                uo0Var.e();
            }
            mk3Var.invalidate();
        }
        sj4 sj4Var = this.c0;
        if (sj4Var != null) {
            sj4Var.updateColors();
        }
        fk3 fk3Var2 = this.D0;
        if (fk3Var2 != null && (zn8Var = fk3Var2.s0) != null) {
            zn8Var.c();
        }
        tnc tncVar = this.b0;
        if (tncVar != null) {
            tncVar.updateColors();
        }
        v0a v0aVar = this.a0;
        if (v0aVar != null) {
            v0aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = yn2.o(getThemedColor(zsb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            sb sbVar = this.L0;
            if (z) {
                if (((ColorDrawable) sbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                sbVar.setForeground(new ColorDrawable(o));
            }
        }
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.updateColors();
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.updateColors();
        }
        int i4 = zsb.d6;
        this.t4.a(getThemedColor(i4));
        bl3 bl3Var = this.L1;
        if (bl3Var != null) {
            bl3Var.updateColors();
        }
        al3 al3Var = this.M1;
        if (al3Var != null) {
            al3Var.setColor(zsb.w0(null, i4, false));
        }
        ej3 ej3Var = this.J1;
        if (ej3Var != null) {
            ej3Var.updateColors();
        }
        ej3 ej3Var2 = this.H1;
        if (ej3Var2 != null) {
            ej3Var2.updateColors();
        }
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            nj3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(zsb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        lk3 lk3Var = this.Y;
        if (lk3Var != null) {
            lk3Var.updateColors();
        }
    }

    public final boolean G3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            lf7 lf7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.E(null))) {
                lf7[] lf7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                lf7Var = lf7VarArr[c];
            }
            if (lf7Var != null) {
                if (lf7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean G4(xk3 xk3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (xk3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (J3(xk3Var)) {
                    return true;
                }
                lf7 r3 = r3(xk3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = fg7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (bh3.B(j) && (a1 = fg7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!r3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean G5(long j) {
        TLRPC.Chat M0;
        gj3 gj3Var;
        if ((this.U0 <= 1 && ((gj3Var = this.D1) == null || gj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !bh3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ae2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ij.r0(this, ue6.M0(2131745030, null), ue6.M0(2131745022, null), null);
        return false;
    }

    public final void H2() {
        gl.e3(new wh3(this, (byte) 7), 300L);
    }

    public final boolean H3(int i) {
        char c;
        if (i == 0) {
            return D3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            fg7 messagesController = getMessagesController();
            lf7[] lf7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(lf7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(xk3 xk3Var) {
        if (xk3Var == null) {
            return false;
        }
        if (J3(xk3Var)) {
            return true;
        }
        lf7 r3 = r3(xk3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = fg7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I2(xk3 xk3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int p3 = p3();
            int q3 = q3();
            if (i != 0 && i != p3 && i != q3 && xk3Var.a.canScrollVertically(-1)) {
                if (q3 < i && i < p3) {
                    int M = gl.M(48.0f);
                    int i2 = i - q3;
                    int i3 = M / 2;
                    jp jpVar = xk3Var.b;
                    if (i2 < i3) {
                        jpVar.z(-i2);
                        return true;
                    }
                    jpVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                jp jpVar2 = xk3Var.b;
                if (i4 < 0) {
                    jpVar2.z(-i);
                    return true;
                }
                jpVar2.z(q3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        if (this.E2 == null && this.p2 == null) {
            return true;
        }
        return false;
    }

    public final void I4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (ae2.r0(chat)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (gl.P1()) {
            getNotificationCenter().k(kr7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (bh3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (ae2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = fg7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((ae2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = ue6.M0(2131745316, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        hdVar.U = ue6.M0(2131743736, null);
                    } else if (i3 == 2) {
                        hdVar.U = ue6.M0(2131746306, null);
                    } else {
                        hdVar.U = ue6.M0(2131752406, null);
                    }
                    alertDialog$Builder.g(ue6.M0(2131747550, null), null);
                    showDialog(hdVar);
                    return false;
                }
                return true;
            } else if (bh3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = ue6.M0(2131745316, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        hdVar2.U = ue6.M0(2131743735, null);
                    } else if (i4 != 0) {
                        hdVar2.U = ue6.M0(2131746895, null);
                    } else {
                        hdVar2.U = ue6.M0(2131748850, null);
                    }
                    alertDialog$Builder2.g(ue6.M0(2131747550, null), null);
                    showDialog(hdVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean J3(xk3 xk3Var) {
        if (xk3Var != null && H3(xk3Var.s)) {
            return true;
        }
        return false;
    }

    public final void J4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.J4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void K2(boolean z) {
        np2 np2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        bl3 bl3Var = this.L1;
        if (bl3Var != null && (np2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            bl3Var.j(np2Var, z2, z);
            this.S1.setTitle(ue6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void K3() {
        o21 o21Var = new o21(getParentActivity(), this.resourceProvider);
        o21Var.h(2131624009, new String[0]);
        o21Var.b.setText(ue6.M0(2131742361, null));
        h31.g(this, o21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void K4(long j, boolean z, lf7 lf7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean K3;
        int i4 = 0;
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (lf7Var != null) {
            int i5 = lf7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            T4(true, true);
            H2();
            if (this.T1 != null) {
                for (int i7 = 0; i7 < this.T1.size(); i7++) {
                    if (((TLRPC.Dialog) this.T1.get(i7)).id == j) {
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
        if (lf7Var != null) {
            LongSparseIntArray longSparseIntArray = lf7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(lf7Var);
            }
            K3 = true;
        } else {
            K3 = getMessagesController().K3(j, z, null, -1L);
        }
        if (K3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                Q4(true, false);
            } else {
                ArrayList n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= n3.size()) {
                        break;
                    } else if (((TLRPC.Dialog) n3.get(i8)).id == j) {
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
                ArrayList arrayList = this.T1;
                if (arrayList != null && i6 >= 0 && i3 != i6) {
                    arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i3));
                    this.f0[0].y.D();
                    this.f0[0].b(true);
                    xk3 xk3Var = this.f0[0];
                    zi3 zi3Var = xk3Var.c;
                    if (xk3Var.s == 0 && x3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    zi3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    gl.e3(new wh3(this, (byte) 26), 200L);
                    return;
                }
            }
            T4(false, true);
        }
    }

    public final void L2(defpackage.xk3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.L2(xk3):void");
    }

    public final void L3(int i) {
        Object obj;
        cdc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e e0 = cs0.e0(i2, j);
            if (e0 == null) {
                e0 = ProfileActivity.P2(j);
            }
            presentFragment(e0);
        } else if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            Bundle bundle = new Bundle();
            int i3 = (z77.B0(z77Var.k) > 0L ? 1 : (z77.B0(z77Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = z77Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", z77.B0(message));
            } else {
                bundle.putLong("chat_id", -z77.B0(message));
            }
            bundle.putInt("message_id", z77Var.e1());
            ov1 ov1Var = new ov1(bundle);
            B3(ov1Var, z77Var);
            presentFragment(ov1Var);
        }
    }

    public final void L4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(zsb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        Object obj;
        TLRPC.User user;
        t1a t1aVar = this.D0.r0;
        if (i >= t1aVar.a0 && i < t1aVar.b0) {
            cdc G = t1aVar.G(i);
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
            String M0 = ue6.M0(2131754165, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.a0(null, null, 2131754164, "\"" + lgc.r(user) + "\"");
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.j(ue6.M0(2131746040, null), new r82(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void M4(boolean z) {
        xk3[] xk3VarArr = this.f0;
        if (xk3VarArr != null && !this.U1) {
            for (xk3 xk3Var : xk3VarArr) {
                if (xk3Var.getVisibility() == 0) {
                    if (z) {
                        xi3 xi3Var = xk3Var.y;
                        xi3Var.D();
                        xi3Var.A = true;
                    }
                    xk3Var.b(z);
                    L2(xk3Var);
                }
            }
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null && mk3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void N2() {
        if (this.f0 != null) {
            int E2 = E2();
            int i = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i < xk3VarArr.length) {
                    xk3 xk3Var = xk3VarArr[i];
                    if (xk3Var != null) {
                        uk3 uk3Var = xk3Var.a;
                        uk3Var.setPadding(0, uk3Var.g3, 0, E2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void N3(xk3 xk3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof m85) {
            return;
        }
        boolean z = view instanceof tg3;
        if (z) {
            tg3 tg3Var = (tg3) view;
            if (tg3Var.o2) {
                h5(tg3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            C4(view, i, 0.0f, xk3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof spb)) {
            xk3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = et2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            xf5 xf5Var = new xf5(l);
            xf5Var.Z = new aj3(this);
            presentFragment(xf5Var);
            return;
        }
        if ((view instanceof xl3) && ((i2 = xk3Var.s) == 7 || i2 == 8)) {
            hl3 hl3Var = (hl3) xk3Var.d.N.get(0);
            if (hl3Var != null && hl3Var.a == 17) {
                tL_chatlists_chatlistUpdates = hl3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                lf7 lf7Var = getMessagesController().N[xk3Var.s - 7];
                if (lf7Var != null) {
                    int i5 = lf7Var.a;
                    ?? zy0Var = new zy0(this, false);
                    zy0Var.P1 = -1;
                    zy0Var.T1 = "";
                    zy0Var.U1 = new ArrayList();
                    zy0Var.W1 = "";
                    zy0Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    zy0Var.Z1 = arrayList;
                    zy0Var.q2 = -1;
                    zy0Var.t2 = -5;
                    zy0Var.P1 = i5;
                    zy0Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    zy0Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((lf7) arrayList2.get(i4)).a == i5) {
                                zy0Var.T1 = ((lf7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    zy0Var.V0();
                    showDialog(zy0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((tg3) view).Z1;
            gl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        B4(view, i, xk3Var.d);
    }

    public final void N4(xk3 xk3Var) {
        int i;
        rm4 rm4Var;
        if (xk3Var.getVisibility() != 0) {
            return;
        }
        int i2 = xk3Var.d.w;
        if (xk3Var.s == 0 && x3() && xk3Var.a.getChildCount() == 0 && xk3Var.w == 2) {
            ((a86) xk3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        xk3Var.d.getClass();
        xk3Var.d.Q();
        int b = xk3Var.d.b();
        if (b == 1 && i2 == 1 && xk3Var.d.d(0) == 5) {
            xk3Var.b(true);
        } else {
            xk3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                xk3Var.E.b(i2);
            }
        }
        try {
            uk3 uk3Var = xk3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                rm4Var = xk3Var.x;
            } else {
                rm4Var = null;
            }
            uk3Var.setEmptyView(rm4Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        L2(xk3Var);
    }

    public final void O2() {
        bb2 bb2Var = this.A1;
        if (bb2Var != null) {
            bb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        }
    }

    public final void O3() {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(ti7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(et2.l("destroyAfterSelect", true)));
        }
    }

    public final void O4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -q3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(q53.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void P2() {
        int i;
        xk3 xk3Var;
        boolean z = true;
        float o3 = o3(true);
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            if (mk3Var.getAlpha() == o3) {
                z = false;
            }
            float S1 = gl.S1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            mk3 mk3Var2 = this.A0;
            if (o3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            mk3Var2.setVisibility(i);
            if (z && (xk3Var = this.f0[0]) != null) {
                xk3Var.a.requestLayout();
            }
        }
        n5();
    }

    public final void P3() {
        fg7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    public final void P4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.P4(int):void");
    }

    public final void Q2() {
        int i;
        int i2;
        float f = this.n.e;
        float S1 = gl.S1(0.2f, 1.0f, f);
        ij3 ij3Var = this.E1;
        int i3 = 8;
        if (ij3Var != null) {
            ij3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            ij3 ij3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ij3Var2.setVisibility(i2);
        }
        bb2 bb2Var = this.A1;
        if (bb2Var != null) {
            bb2Var.setAlpha(f);
            bb2 bb2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            bb2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Q3(hd[] hdVarArr) {
        jq2.e(hdVarArr, this, this.currentAccount, this.b3);
    }

    public final void Q4(boolean z, boolean z2) {
        int i;
        int i2;
        qj3 qj3Var = this.H3;
        if (qj3Var != null && qj3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -gl.M(81.0f);
        } else {
            i2 = 0;
        }
        xk3[] xk3VarArr = this.f0;
        if (z) {
            kz6 kz6Var = xk3VarArr[0].r;
            kz6Var.b = 1;
            kz6Var.n(i, i2, false, false);
            O4();
            return;
        }
        xk3VarArr[0].c.g1(i, i2);
        O4();
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        xr4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e)));
    }

    public final void R3(hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            ht htVar = new ht(this, j, (byte) 14);
            Pattern pattern = ij.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = yfc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    xtb.X(textView, zsb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (ue6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    bc0 bc0Var = new bc0((vsb) null);
                    bc0Var.s(gl.M(12.0f));
                    ne0 ne0Var = new ne0(parentActivity);
                    ne0Var.setRoundRadius(gl.M(20.0f));
                    if (ue6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(ne0Var, rxe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    nf4.x(textView2, zsb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (ue6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(ue6.M0(2131748991, null));
                    boolean z = ue6.a0;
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
                    frameLayout.addView(textView2, rxe.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (ue6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, rxe.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (lgc.B(user)) {
                            bc0Var.p = 0.8f;
                            bc0Var.f(12);
                            ne0Var.n(null, null, bc0Var, user);
                        } else if (user.id == e2) {
                            bc0Var.p = 0.8f;
                            bc0Var.f(1);
                            ne0Var.n(null, null, bc0Var, user);
                        } else {
                            bc0Var.p = 1.0f;
                            bc0Var.q(user);
                            ne0Var.g(user, bc0Var);
                        }
                    } else {
                        bc0Var.p(chat);
                        ne0Var.g(chat, bc0Var);
                    }
                    textView.setText(gl.T2(str));
                    alertDialog$Builder.j(ue6.M0(2131749011, null), new m0(htVar, (byte) 10));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        ij.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(kr7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void R4(String str, boolean z) {
        j5(true, false, true, false);
        j1a j1aVar = this.Z;
        if (j1aVar != null) {
            j1aVar.b(true);
        }
        lk3 lk3Var = this.Y;
        if (lk3Var != null) {
            lk3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void S2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xr4.d(this.h0, ksb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        Z2();
        R2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void S4(float f) {
        xk3[] xk3VarArr;
        this.d0 = f;
        for (xk3 xk3Var : this.f0) {
            uk3 uk3Var = xk3Var.a;
            for (int i = 0; i < uk3Var.getChildCount(); i++) {
                View childAt = uk3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= xk3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void T2() {
        float f;
        if (sja.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        xr4.d(this.g0, ksb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void T3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().h5(null);
            M4(false);
            return;
        }
        this.S3 = true;
    }

    public final void T4(boolean z, boolean z2) {
        if (this.f0 != null && this.U1 != z) {
            if (z) {
                this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            xk3 xk3Var = this.f0[0];
            xk3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = xk3Var.a.e0();
                xk3[] xk3VarArr = this.f0;
                if (e0) {
                    xk3VarArr[0].a.post(new wh3(this, (byte) 0));
                } else {
                    xk3VarArr[0].d.f();
                }
            }
        }
    }

    public final void U2() {
        float f;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xr4.d(this.k0, ksb.C(f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            nj3Var.invalidate();
        }
    }

    public final void U3(int i, hx5 hx5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            hx5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            sk3 sk3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            gj3 gj3Var = this.D1;
            if (gj3Var != null) {
                charSequence = gj3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            yk3 yk3Var = new yk3(this.arguments);
            yk3Var.E2 = sk3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    yk3Var.F2 = null;
                } else {
                    yk3Var.F2 = arrayList;
                    yk3Var.G2 = null;
                    yk3Var.O2 = false;
                    if (yk3Var.D1 != null) {
                        yk3Var.C2(charSequence);
                    } else {
                        yk3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                yk3Var.X4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    yk3Var.H2 = null;
                } else {
                    yk3Var.H2 = charSequence2;
                    yk3Var.G2 = null;
                    yk3Var.F2 = null;
                    if (yk3Var.D1 != null) {
                        yk3Var.C2(charSequence);
                    } else {
                        yk3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(yk3Var, false, true);
        }
    }

    public final void U4(boolean z) {
        xk3 xk3Var;
        if (sja.o() > 1 && mb6.e(32768)) {
            xk3[] xk3VarArr = this.f0;
            if (z) {
                if (xk3VarArr != null && (xk3Var = xk3VarArr[0]) != null) {
                    xk3Var.setLayerType(2, null);
                    this.f0[0].setClipChildren(false);
                    this.f0[0].setClipToPadding(false);
                    this.f0[0].a.setClipChildren(false);
                }
                a aVar = this.actionBar;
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
            if (xk3VarArr != null) {
                int i = 0;
                while (true) {
                    xk3[] xk3VarArr2 = this.f0;
                    if (i >= xk3VarArr2.length) {
                        break;
                    }
                    xk3 xk3Var2 = xk3VarArr2[i];
                    if (xk3Var2 != null) {
                        xk3Var2.setLayerType(0, null);
                        xk3Var2.setClipChildren(true);
                        xk3Var2.setClipToPadding(true);
                        xk3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            nj3 nj3Var = this.F0;
            if (nj3Var != null) {
                nj3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void V2() {
        xr4.d(this.m0, ksb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3() {
        fg7.s1(this.currentAccount).j0(null);
    }

    public final void V4(float f) {
        xk3[] xk3VarArr = this.f0;
        int i = 0;
        if (xk3VarArr != null) {
            int paddingTop = xk3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i2 >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            h31 h31Var = this.q3;
            if (h31Var != null) {
                h31Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                ym ymVar = this.G3;
                float f2 = (int) f;
                float f3 = ymVar.f;
                ymVar.h = f2;
                ymVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(xye.a(currentActionBarHeight, 0.0f, 1.0f));
                ym ymVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                ymVar2.setVisibility(i);
            }
            Z2();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        qj3 qj3Var;
        sb sbVar;
        mk3 mk3Var;
        boolean z2;
        boolean z3;
        mk3 mk3Var2;
        if (!this.s3 && (((qj3Var = this.H3) == null || !qj3Var.c()) && (((sbVar = this.L0) == null || sbVar.getVisibility() != 0) && ((mk3Var = this.A0) == null || !mk3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight() && (z || ((mk3Var2 = this.A0) != null && mk3Var2.getVisibility() == 0 && this.A0.getTabsCount() >= 2))) {
                mk3 mk3Var3 = this.A0;
                if (mk3Var3 != null && mk3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mk3 mk3Var4 = this.A0;
                if (mk3Var4 != null && mk3Var4.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sja.m(this.currentAccount);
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

    public final void W2() {
        boolean z;
        sb sbVar;
        if (!this.l2 && ((sbVar = this.L0) == null || sbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        eo3 eo3Var = this.K3;
        if (eo3Var != null) {
            ((lm6) eo3Var.b).F.a(z, true);
        }
    }

    public final void W3() {
        if (this.h4.g()) {
            fg7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
            p5();
        }
    }

    public final void W4(float f) {
        this.z1 = f;
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (sja.o() != 0) {
            mb6.e(32768);
        }
        n5();
    }

    public final void X2() {
        R2();
        xr4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final void X3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().j0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            J4(arrayList, i, false, false, hashSet2);
            fg7 messagesController = getMessagesController();
            messagesController.j0 = false;
            messagesController.getNotificationCenter().k(kr7.r, Boolean.TRUE);
            getMessagesController().H(this.Y2);
            int i2 = this.Y2;
            if (i2 != 0 && n3(this.currentAccount, this.f0[0].s, i2, false).size() == 0) {
                this.f0[0].a.setEmptyView(null);
                this.f0[0].x.setVisibility(4);
                finishFragment();
                return;
            }
            return;
        }
        J4(arrayList, i, false, false, null);
    }

    public final void X4(CharSequence charSequence, String str) {
        if (str != null && !str.isEmpty()) {
            this.G2 = str;
            this.H2 = null;
            this.F2 = null;
            if (this.D1 != null) {
                C2(charSequence);
                return;
            } else {
                this.b4 = charSequence;
                return;
            }
        }
        this.G2 = null;
        this.H2 = null;
    }

    public final void Y2() {
        int i;
        if (s3() > 0.5f) {
            i = 2131745426;
        } else {
            i = 2131745533;
        }
        String M0 = ue6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        z3(false);
        if (i == 103 && ae2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ae2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i5 = this.Y2) != 0 && n3(this.currentAccount, this.f0[0].s, i5, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i6 = -1;
        if (i == 102) {
            T4(true, true);
            if (this.T1 != null) {
                i4 = 0;
                while (i4 < this.T1.size()) {
                    if (((TLRPC.Dialog) this.T1.get(i4)).id == j) {
                        break;
                    }
                    i4++;
                }
            }
            i4 = -1;
            H2();
            i2 = i4;
        } else {
            i2 = -1;
        }
        UndoView v3 = v3();
        if (v3 != null) {
            if (i == 103) {
                i3 = 0;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = 95;
            }
            v3.j(i3, j, new Runnable() {
                @Override
                public final void run() {
                    yk3.this.I4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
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
            if (i2 >= 0 && i6 < 0 && (arrayList = this.T1) != null) {
                arrayList.remove(i2);
                this.f0[0].y.D();
                this.f0[0].b(true);
                return;
            }
            T4(false, true);
        }
    }

    public final void Y4(float f) {
        if (sja.o() <= 0) {
            boolean z = r11.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (sja.o() > 1 && mb6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-gl.M(40.0f));
                nj3 nj3Var = this.F0;
                if (nj3Var != null) {
                    nj3Var.setTranslationX(f2);
                }
                lk3 lk3Var = this.Y;
                if (lk3Var != null) {
                    lk3Var.setTranslationX(f2);
                }
                qj3 qj3Var = this.H3;
                if (qj3Var != null && qj3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-gl.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            nj3 nj3Var2 = this.F0;
            if (nj3Var2 != null) {
                nj3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            lk3 lk3Var2 = this.Y;
            if (lk3Var2 != null) {
                lk3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            qj3 qj3Var2 = this.H3;
            if (qj3Var2 != null && qj3Var2.getFragmentView() != null) {
                if (!this.E) {
                    this.H3.getFragmentView().setScaleX(f5);
                    this.H3.getFragmentView().setScaleY(f5);
                    this.H3.getFragmentView().setTranslationX(f4);
                }
                this.H3.getFragmentView().setPivotX(0.0f);
                this.H3.getFragmentView().setPivotY(0.0f);
            }
        }
    }

    public final void Z2() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - xye.a(((-this.O) - q3()) / gl.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - s3()) * a);
        this.Y.setAlpha(max2);
        lk3 lk3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        lk3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void Z3() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", yfc.h(this.currentAccount).e());
        presentFragment(new ov1(bundle));
    }

    public final void Z4(xk3 xk3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            xk3Var.a.setViewsOffset(f);
            uk3 uk3Var = xk3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            uk3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > gl.M(90.0f) && !this.V) {
                nj3 nj3Var = this.F0;
                ValueAnimator valueAnimator = nj3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    nj3Var.i(nj3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().u(new hi3(this, (byte) 0));
                }
            }
        }
    }

    public final void a3() {
        int i;
        float f;
        int i2;
        int i3 = 8;
        if (this.a0 != null) {
            if (this.b0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float f2 = f * this.b.e;
            float S1 = gl.S1(0.98f, 1.0f, f2);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f2);
            v0a v0aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            v0aVar.setVisibility(i2);
        }
        tnc tncVar = this.b0;
        qm0 qm0Var = this.s;
        if (tncVar != null) {
            float f3 = 1.0f - qm0Var.e;
            tncVar.setAlpha(f3);
            tnc tncVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            tncVar2.setVisibility(i);
        }
        sj4 sj4Var = this.c0;
        if (sj4Var != null) {
            float f4 = qm0Var.e;
            sj4Var.setAlpha(f4);
            sj4 sj4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            sj4Var2.setVisibility(i3);
        }
    }

    public final void a4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        nv6 d0 = nv6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new bb7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void a5() {
        getContactsController().B();
        xr xrVar = new xr(getParentActivity(), this.currentAccount, getResourceProvider(), new bi3(this, r1, (byte) 1), new ie3(r1, (byte) 2));
        yx0 i = vo8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = xrVar;
        i.S0 = (byte) 49;
        i.show();
        yx0[] yx0VarArr = {i};
        i.I(zsb.h5);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.Zk));
        hashSet.add(Integer.valueOf(zsb.Yk));
        hashSet.add(Integer.valueOf(zsb.dl));
        hashSet.add(Integer.valueOf(zsb.cl));
        hashSet.add(Integer.valueOf(zsb.bl));
        hashSet.add(Integer.valueOf(zsb.al));
        hashSet.add(Integer.valueOf(zsb.Ti));
        hashSet.add(Integer.valueOf(zsb.g8));
        hashSet.add(Integer.valueOf(zsb.Ne));
        hashSet.add(Integer.valueOf(zsb.Jj));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.Me));
        hashSet.add(Integer.valueOf(zsb.Le));
        hashSet.add(Integer.valueOf(zsb.Ke));
        hashSet.add(Integer.valueOf(zsb.Je));
        hashSet.add(Integer.valueOf(zsb.yj));
        hashSet.add(Integer.valueOf(zsb.wj));
        hashSet.add(Integer.valueOf(zsb.xj));
        hashSet.add(Integer.valueOf(zsb.T8));
        hashSet.add(Integer.valueOf(zsb.f9));
        hashSet.add(Integer.valueOf(zsb.W8));
        hashSet.add(Integer.valueOf(zsb.V8));
        hashSet.add(Integer.valueOf(zsb.U8));
        hashSet.add(Integer.valueOf(zsb.S9));
        hashSet.add(Integer.valueOf(zsb.R9));
        hashSet.add(Integer.valueOf(zsb.g9));
        hashSet.add(Integer.valueOf(zsb.m9));
        hashSet.add(Integer.valueOf(zsb.Zl));
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.e9));
        hashSet.add(Integer.valueOf(zsb.d9));
        hashSet.add(Integer.valueOf(zsb.c9));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.M7));
        hashSet.add(Integer.valueOf(zsb.N7));
        hashSet.add(Integer.valueOf(zsb.h9));
        hashSet.add(Integer.valueOf(zsb.n9));
        hashSet.add(Integer.valueOf(zsb.l9));
        hashSet.add(Integer.valueOf(zsb.Y8));
        hashSet.add(Integer.valueOf(zsb.o9));
        hashSet.add(Integer.valueOf(zsb.j9));
        hashSet.add(Integer.valueOf(zsb.k9));
        hashSet.add(Integer.valueOf(zsb.L7));
        hashSet.add(Integer.valueOf(zsb.b8));
        hashSet.add(Integer.valueOf(zsb.a8));
        hashSet.add(Integer.valueOf(zsb.Z7));
        hashSet.add(Integer.valueOf(zsb.Y7));
        hashSet.add(Integer.valueOf(zsb.X7));
        hashSet.add(Integer.valueOf(zsb.W7));
        hashSet.add(Integer.valueOf(zsb.V7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.K7));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.p6));
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.k7));
        hashSet.add(Integer.valueOf(zsb.qk));
        hashSet.add(Integer.valueOf(zsb.Z5));
        hashSet.add(Integer.valueOf(zsb.B9));
        hashSet.add(Integer.valueOf(zsb.z9));
        hashSet.add(Integer.valueOf(zsb.A9));
        hashSet.add(Integer.valueOf(zsb.y9));
        hashSet.add(Integer.valueOf(zsb.x9));
        hashSet.add(Integer.valueOf(zsb.w9));
        hashSet.add(Integer.valueOf(zsb.v9));
        hashSet.add(Integer.valueOf(zsb.u9));
        hashSet.add(Integer.valueOf(zsb.t9));
        hashSet.add(Integer.valueOf(zsb.s9));
        hashSet.add(Integer.valueOf(zsb.r9));
        hashSet.add(Integer.valueOf(zsb.q9));
        hashSet.add(Integer.valueOf(zsb.p9));
        hashSet.add(Integer.valueOf(zsb.i9));
        hashSet.add(Integer.valueOf(zsb.Z8));
        hashSet.add(Integer.valueOf(zsb.X8));
        hashSet.add(Integer.valueOf(zsb.b9));
        hashSet.add(Integer.valueOf(zsb.a9));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.U9));
        hashSet.add(Integer.valueOf(zsb.T9));
        hashSet.add(Integer.valueOf(zsb.yi));
        hashSet.add(Integer.valueOf(zsb.I5));
        hashSet.add(Integer.valueOf(zsb.E8));
        hashSet.add(Integer.valueOf(zsb.G8));
    }

    public final void b3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = gl.n;
            int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(this.a);
            if (this.b0 != null) {
                i = gl.M(50.0f);
            } else {
                i = 0;
            }
            int i4 = measuredHeight + i;
            bl3 bl3Var = this.L1;
            if (bl3Var != null) {
                i2 = (int) bl3Var.c(gl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            fk3 fk3Var = this.D0;
            SparseArray sparseArray = fk3Var.h;
            fk3Var.X0 = i5;
            fk3Var.Y0 = i3;
            y0a y0aVar = fk3Var.b0;
            if (z) {
                y0aVar.w1(0, i5, 0, i3);
            } else {
                y0aVar.setPadding(0, i5, 0, i3);
            }
            fk3Var.P0.j(fk3Var.X0, fk3Var.Y0, z);
            s1a s1aVar = fk3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s1aVar.getLayoutParams();
            int i6 = marginLayoutParams.topMargin;
            int i7 = fk3Var.X0;
            if (i6 != i7 || marginLayoutParams.bottomMargin != fk3Var.Y0) {
                marginLayoutParams.topMargin = i7;
                marginLayoutParams.bottomMargin = fk3Var.Y0;
                s1aVar.requestLayout();
            }
            f2a.Q(fk3Var.i0, fk3Var.l0, fk3Var.X0, fk3Var.Y0, z);
            f2a.Q(fk3Var.n0, fk3Var.q0, fk3Var.X0, fk3Var.Y0, z);
            f2a.Q(fk3Var.u0, fk3Var.x0, fk3Var.X0, fk3Var.Y0, z);
            zn8 zn8Var = fk3Var.s0;
            int i8 = fk3Var.X0;
            int i9 = fk3Var.Y0;
            zn8Var.setClipToPadding(false);
            qec qecVar = zn8Var.c;
            zn8Var.K = z;
            zn8Var.setPadding(0, i8, 0, i9);
            if (z) {
                qecVar.w1(0, i8, 0, i9);
            } else {
                qecVar.setPadding(0, i8, 0, i9);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qecVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i8;
            marginLayoutParams2.bottomMargin = -i9;
            zn8Var.K = false;
            r0a r0aVar = fk3Var.J0;
            if (r0aVar != null) {
                r0aVar.b(fk3Var.X0, fk3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) sparseArray.valueAt(i10);
                if (view instanceof zi4) {
                    ((zi4) view).j(fk3Var.X0, fk3Var.Y0, z);
                }
            }
            for (int i11 = 0; i11 < fk3Var.getChildCount(); i11++) {
                if (fk3Var.getChildAt(i11) instanceof zi4) {
                    ((zi4) fk3Var.getChildAt(i11)).j(fk3Var.X0, fk3Var.Y0, z);
                }
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new qn0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean b5(defpackage.tg3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.b5(tg3):boolean");
    }

    public final void c3() {
        if (this.L1 != null) {
            float S1 = gl.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            t2d.a(getParentActivity(), new et(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        }
    }

    public final void c5(boolean z) {
        float f;
        this.c.a(z, true);
        if (this.n0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.V3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.V3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.n0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        r7 r7Var2 = this.n0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(r7Var2, property, f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new wj3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final boolean canBeginSlide() {
        mk3 mk3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (mk3Var = this.A0) != null && mk3Var.getVisibility() == 0 && this.A0.L > 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean closeLastFragment() {
        if (this.H3.c()) {
            this.H3.a();
            fk3 fk3Var = this.D0;
            if (fk3Var != null) {
                fk3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        h20 h20Var = new h20(this, context, this.resourceProvider, (byte) 1);
        h20Var.setAllowOverlayTitle(true);
        h20Var.H0 = true;
        if (h20Var.G0 == null) {
            b6 b6Var = new b6(h20Var.getContext(), (byte) 0);
            h20Var.G0 = b6Var;
            h20Var.addView(b6Var);
        }
        xtb.l(h20Var, 3, zsb.t8, getResourceProvider());
        xtb.a(h20Var, zsb.z8, getResourceProvider(), true);
        xtb.l(h20Var, 1, zsb.v8, getResourceProvider());
        xtb.b(h20Var, zsb.y8, getResourceProvider(), true);
        if (h20Var.A1 == null) {
            c6 c6Var = new c6(h20Var, h20Var.getContext(), h20Var.K0, h20Var.P0);
            h20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            h20Var.addView(h20Var.A1);
        }
        h20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(gl.M(4.0f));
        h20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-gl.M(3.0f));
        if (!this.inPreviewMode && (!gl.P1() || this.Y2 == 0 || E3())) {
            return h20Var;
        }
        h20Var.setOccupyStatusBar(false);
        return h20Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.createView(android.content.Context):android.view.View");
    }

    public boolean d3() {
        if (this.T0 == 10) {
            return true;
        }
        return false;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ix0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void d5() {
        if (!this.B0 && getMessagesController().L0 && getMessagesController().n3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                gl.e3(new wh3(this, (byte) 2), 1000L);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ix0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        if (gl.P1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void e4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.w3 = floatValue;
        this.f0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        Z2();
        R2();
    }

    public final void e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.e5():void");
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.r(true);
            this.s3 = false;
            r5(true, true);
        }
    }

    public final void f4() {
        presentFragment(new PrivacySettingsActivity());
        gl.g3(this.parentLayout, "newChatsRow");
    }

    public final void f5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ue6.M0(2131749065, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(ue6.M0(2131749066, null));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131749296, null), new di3(this, (byte) 5));
                    showDialog(hdVar, new yh3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
    }

    public final void g3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 t = this.actionBar.t(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new qd0(true));
            xtb.s(this.i1, zsb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = zsb.z8;
            xtb.R(imageView2, zsb.f0(getThemedColor(i), 1, -1), null, xtb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new ci3(this, (byte) 5));
            t.addView(this.i1, rxe.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(gl.o());
        this.j1.setTextColor(getThemedColor(zsb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        t.addView(numberTextView2, rxe.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new q02((byte) 5));
        this.m1 = t.g(100, 2131232301, gl.M(48.0f));
        this.n1 = t.g(104, 2131232264, gl.M(48.0f));
        this.o1 = t.g(107, 2131232059, gl.M(48.0f));
        this.l1 = t.h(102, 2131232116, gl.M(48.0f), ue6.M0(2131751555, null));
        r7 h = t.h(0, 2131231250, gl.M(48.0f), ue6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), rxe.o(5, -1));
        this.s1 = h.e(105, 2131232059, ue6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, ue6.M0(2131751410, null));
        this.q1 = h.e(109, 2131232054, ue6.M0(2131750769, null));
        this.r1 = h.e(110, 2131232337, ue6.M0(2131750667, null));
        this.u1 = h.e(101, 2131232223, ue6.M0(2131748427, null));
        this.t1 = h.e(103, 2131232100, ue6.M0(2131752046, null));
        this.v1 = h.e(106, 2131232075, ue6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new gi3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        o5(false);
    }

    public final void g4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void g5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.g5(long, android.view.View):void");
    }

    @Override
    public final rn5 getBackButtonState() {
        if (!E3() && !this.H3.f) {
            return rn5.b;
        }
        return rn5.a;
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        int i;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        if (getLayoutContainer() != null && getLayoutContainer().getMeasuredWidth() > 0) {
            i = (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        } else {
            i = 150;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new zh3(this, (byte) 1));
        this.g4.setInterpolator(q53.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        int i;
        fk3 fk3Var = this.D0;
        if ((fk3Var != null && fk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        fk3 fk3Var2 = new fk3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new l25(this));
        this.D0 = fk3Var2;
        this.glassEngine.c(fk3Var2);
        ((rk3) this.fragmentView).addView(this.D0, this.C0);
        fk3 fk3Var3 = this.D0;
        fk3Var3.e0.V = new hk3(this);
        fk3Var3.l0.setOnItemClickListener(new di3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new di3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new ei3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new di3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new di3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new aj3(this));
        this.D0.setFilteredSearchViewDelegate(new di3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void h4() {
        PasskeysActivity.e0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void h5(long j, View view) {
        String str;
        h31 K;
        int i = -this.N3;
        this.N3 = i;
        gl.B3(i, view, null);
        jx0.APP_ERROR.a();
        if (j >= 0) {
            str = lgc.r(fg7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().M3()) {
            K = p31.b0(this).Q(2131624213, 36, gl.T2(ue6.a0(null, null, 2131743407, str)));
        } else {
            K = p31.b0(this).K(2131624213, gl.T2(ue6.a0(null, null, 2131743407, str)), ue6.M0(2131743406, null), new hi3(this, (byte) 3));
        }
        K.j();
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new ak3(this, parentActivity);
                FrameLayout.LayoutParams d = rxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((rk3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void i4() {
        fg7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        p5();
    }

    public final void i5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i < xk3VarArr.length) {
                    if (z) {
                        xk3VarArr[i].a.setScrollbarFadingEnabled(false);
                    }
                    this.f0[i].a.setVerticalScrollBarEnabled(z);
                    if (z) {
                        this.f0[i].a.setScrollbarFadingEnabled(true);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        qj3 qj3Var;
        if (!this.l2 && (qj3Var = this.H3) != null && qj3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (yn2.h(getThemedColor(zsb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final g25 j() {
        return this.r4;
    }

    public final void j3(final long j, final long j2, boolean z, final t4c t4cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.h2 != null && this.i2 != null) || this.j2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (bh3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = ue6.M0(2131745316, null);
                                b0 = ue6.b0(this.h2, lgc.r(X1));
                                M02 = ue6.M0(2131745360, null);
                            } else {
                                return;
                            }
                        } else if (bh3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = ue6.M0(2131745316, null);
                                b0 = ue6.b0(this.i2, ue6.M0(2131745621, null));
                                M02 = ue6.M0(2131745360, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = ue6.M0(2131745316, null);
                                    b0 = ue6.b0(this.h2, lgc.r(X12));
                                    M02 = ue6.M0(2131745360, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0 && (f = getMessagesController().h4.f(M03.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.j2 != null) {
                                    M0 = ue6.M0(2131754359, null);
                                    b0 = ue6.b0(this.j2, str);
                                    M02 = ue6.M0(2131754479, null);
                                } else {
                                    M0 = ue6.M0(2131745316, null);
                                    b0 = ue6.b0(this.i2, str);
                                    M02 = ue6.M0(2131745360, null);
                                }
                            } else {
                                return;
                            }
                        }
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = gl.T2(b0);
                        alertDialog$Builder.j(M02, new ed() {
                            @Override
                            public final void r(hd hdVar2, int i2) {
                                yk3.this.j3(j, j2, false, t4cVar);
                            }
                        });
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        if (showDialog(hdVar) == null) {
                            hdVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable xf2Var = new xf2(this, j, new x30(this, j, j2, t4cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        l5(getMessagesController().M0(Long.valueOf(-j)), xf2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = ue6.a0(null, null, 2131754059, lgc.k(X13, true), lgc.k(X14, true));
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = a0;
                    hdVar2.U = TextUtils.concat(gl.T2(ue6.a0(null, null, 2131754060, lgc.k(X13, true), lgc.k(X14, true))));
                    alertDialog$Builder2.j(ue6.a0("Send", null, 2131745360, new Object[0]), new ku2(xf2Var, (byte) 23));
                    alertDialog$Builder2.g(ue6.a0("Cancel", null, 2131752562, new Object[0]), new aw9((byte) 27));
                    showDialog(hdVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ti7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, t4cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (bh3.D(j)) {
                TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                if (!X15.mutual_contact) {
                    UndoView v3 = v3();
                    if (v3 != null) {
                        v3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = X15;
                chat = null;
            } else {
                TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                if (ae2.N(M04) && ae2.w(1, M04)) {
                    chat = M04;
                    user = null;
                } else {
                    UndoView v32 = v3();
                    if (v32 != null) {
                        v32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            hd hdVar3 = new hd(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new vi3(this, hdVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                hdVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void j4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
        p5();
    }

    public final void j5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.j5(boolean, boolean, boolean, boolean):void");
    }

    public final void k3(Canvas canvas, int i) {
        wn5 wn5Var;
        if (this.parentLayout != null && this.actionBar != null) {
            float max = Math.max(this.e.e, s3());
            float f = 1.0f;
            float f2 = 1.0f - this.z1;
            float f3 = max * f2 * f2;
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                if (-1 >= i) {
                    f = 0.0f;
                    i = -1;
                }
                if (f > 0.0f && i2 > 0 && i > 0 && (wn5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) wn5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void k4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        fg7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        p5();
    }

    public final void k5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !sja.w) {
            if (!this.L || this.F0.g()) {
                u5a[] u5aVarArr = new u5a[1];
                TLRPC.User f = yfc.h(yfc.t0).f();
                ara titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = gl.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = gl.M(4.0f) + (rect.centerX() - gl.M(16.0f));
                    ym ymVar = this.G3;
                    if (ymVar != null) {
                        ymVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                rj3 rj3Var = new rj3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), u5aVarArr);
                if (f != null && bh3.g(f.emoji_status) > 0) {
                    rj3Var.setExpireDateHint(bh3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    rj3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof vl) {
                        l = Long.valueOf(((vl) drawable2).h());
                    } else {
                        l = null;
                    }
                    rj3Var.setSelected(l);
                }
                rj3Var.setSaveState(1);
                rj3Var.y(this.F3, titleTextView);
                sj3 sj3Var = new sj3(this, rj3Var);
                this.N0 = sj3Var;
                u5aVarArr[0] = sj3Var;
                sj3Var.showAsDropDown(this.actionBar, gl.M(16.0f), i2, 48);
                u5aVarArr[0].a();
            }
        }
    }

    public final void l3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i < xk3VarArr.length) {
                    int childCount = xk3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof tg3) {
                                tg3 tg3Var = (tg3) childAt;
                                if (tg3Var.getDialogId() == j) {
                                    tg3Var.d0(z, true);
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

    public final void l4() {
        fg7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        p5();
    }

    public final void l5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.l5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void m4(yj0 yj0Var) {
        ArrayList arrayList = yj0Var.c;
        if (arrayList.size() == 1) {
            m05 m05Var = new m05(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            m05Var.V0(true);
            showDialog(m05Var);
            return;
        }
        pz4.a1(false, yj0Var);
    }

    public final void m5(boolean z) {
        xk3[] xk3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            xk3VarArr = this.f0;
            if (i2 >= xk3VarArr.length) {
                break;
            }
            xk3VarArr[i2].a.G0();
            i2++;
        }
        if (z && xk3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = xk3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            lf7 lf7Var = (lf7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = lf7Var.d();
            xk3[] xk3VarArr2 = this.f0;
            if (d) {
                xk3 xk3Var = xk3VarArr2[c];
                xk3Var.s = this.T0;
                uk3 uk3Var = xk3Var.a;
                int i4 = uk3.C3;
                uk3Var.J1();
            } else {
                if (xk3VarArr2[c ^ 1].s == 7) {
                    xk3VarArr2[c].s = 8;
                } else {
                    xk3VarArr2[c].s = 7;
                }
                xk3VarArr2[c].a.setScrollEnabled(true);
                fg7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                lf7[] lf7VarArr = messagesController.N;
                lf7 lf7Var2 = lf7VarArr[c2];
                if (lf7Var2 != lf7Var) {
                    lf7VarArr[c2] = lf7Var;
                    int i5 = c2 ^ 1;
                    if (lf7VarArr[i5] == lf7Var) {
                        lf7VarArr[i5] = null;
                    }
                    if (lf7VarArr[c2] == null) {
                        if (lf7Var2 != null) {
                            lf7Var2.k.clear();
                            lf7Var2.l.clear();
                        }
                    } else {
                        messagesController.h5(null);
                    }
                }
            }
            xk3[] xk3VarArr3 = this.f0;
            if (xk3VarArr3.length > 1) {
                xk3VarArr3[1].F = lf7Var.p;
            }
            xk3 xk3Var2 = xk3VarArr3[c];
            dj3 dj3Var = xk3Var2.d;
            dj3Var.h = xk3Var2.s;
            dj3Var.f();
            xk3 xk3Var3 = this.f0[c];
            zi3 zi3Var = xk3Var3.c;
            if (xk3Var3.s == 0 && x3() && this.f0[c].w == 2) {
                i = 1;
            }
            zi3Var.g1(i, (int) this.O);
            L2(this.f0[c]);
        }
    }

    public final java.util.ArrayList n3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.n3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void n4() {
        ak0 a = ak0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        yj0 yj0Var = a.c;
        if (yj0Var != null && !set.contains(yj0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = fg7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            kr7.f(i).k(kr7.j5, new Object[0]);
        }
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        p5();
        h31 G = p31.b0(this).G(2131624034, 4, ue6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void n5() {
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
        v0a v0aVar = this.a0;
        if (v0aVar != null && v0aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = gl.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + nf4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        lk3 lk3Var = this.Y;
        if (lk3Var != null && lk3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = gl.M(4.0f) * f5;
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + gl.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        bl3 bl3Var = this.L1;
        if (bl3Var != null) {
            float f14 = f6 - M;
            int i2 = -gl.M(3.0f);
            if (this.b0 == null) {
                i = gl.M(44.0f);
            } else {
                i = 0;
            }
            bl3Var.setTranslationY(gl.S1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        al3 al3Var = this.M1;
        if (al3Var != null) {
            al3Var.setTranslationY(f13 - M);
            float V1 = gl.V1(Math.min(f9, f7), gl.M(7.0f), gl.M(50.0f));
            al3 al3Var2 = this.M1;
            float min = Math.min(gl.M(40.0f), (f10 + f8) - V1);
            Matrix matrix = al3Var2.b;
            if (al3Var2.e != V1 || al3Var2.f != min) {
                al3Var2.e = V1;
                al3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = al3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                al3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f7, f9));
        }
    }

    public final float o3(boolean z) {
        float f;
        if (z) {
            f = 1.0f - this.b.e;
        } else {
            f = 1.0f;
        }
        return f * (1.0f - s3()) * this.r.e;
    }

    public final void o4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            h31 I = p31.b0(this).I(2131624034, ue6.M0(2131746577, null), ue6.M0(2131746576, null));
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
            getMessagesStorage().l2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ue6.M0(2131746573, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131746574, null);
                alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        et2.u(null, 2131743526, p31.b0(this), 2131624012, 36);
    }

    public final void o5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.o5(boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (this.H3.c() && this.H3.getFragment().onBackPressed(z)) {
            if (z) {
                this.H3.a();
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.S();
                    return false;
                }
            }
        } else {
            hx5 hx5Var = this.M0;
            if (hx5Var != null) {
                if (z) {
                    hx5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                mk3 mk3Var = this.A0;
                if (mk3Var != null && mk3Var.n) {
                    if (z) {
                        mk3Var.setIsEditing(false);
                        c5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.C()) {
                        if (z) {
                            fk3 fk3Var2 = this.D0;
                            if (fk3Var2 != null && fk3Var2.getVisibility() == 0) {
                                this.D0.R(false);
                            }
                            z3(true);
                            return false;
                        }
                    } else if (this.b.f) {
                        if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else {
                        mk3 mk3Var2 = this.A0;
                        if (mk3Var2 != null && mk3Var2.getVisibility() == 0 && !this.j3) {
                            mk3 mk3Var3 = this.A0;
                            if (!mk3Var3.Q && !this.o3) {
                                ArrayList arrayList = mk3Var3.h;
                                if (!arrayList.isEmpty() && mk3Var3.M != ((bi4) arrayList.get(0)).a) {
                                    if (z) {
                                        mk3 mk3Var4 = this.A0;
                                        ArrayList arrayList2 = mk3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            mk3Var4.i((bi4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        gj3 gj3Var = this.D1;
                        if (gj3Var != null && gj3Var.U0()) {
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else {
                            nj3 nj3Var = this.F0;
                            if (nj3Var.P == 0 && nj3Var.T.K0() != 0) {
                                nj3Var.h.C0(0);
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
        sb sbVar;
        mk3 mk3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (mk3Var = this.A0) != null && mk3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.O);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.f0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        W2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        kj5 kj5Var;
        super.onBecomeFullyVisible();
        if (E3()) {
            SharedPreferences e1 = fg7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                fg7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                a5();
            }
        }
        if (this.s0 && !this.t0 && (kj5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            kj5Var.w();
        }
        gl.e3(new hi3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        hd hdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (hdVar = this.V1) != null && dialog == hdVar && getParentActivity() != null) {
            B2(false);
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
            this.n2 = bundle.getBoolean("onlySelect", false);
            this.o2 = this.arguments.getBoolean("canSelectTopics", false);
            this.s2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.T0 = this.arguments.getInt("dialogsType", 0);
            this.P0 = this.arguments.getBoolean("quote", false);
            this.O0 = this.arguments.getBoolean("reply_to", false);
            this.Q0 = this.arguments.getLong("reply_to_author", 0L);
            this.R0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.S0 = this.arguments.getLong("forward_into_channel", 0L);
            this.h2 = this.arguments.getString("selectAlertString");
            this.i2 = this.arguments.getString("selectAlertStringGroup");
            this.j2 = this.arguments.getString("addToGroupAlertString");
            this.t2 = this.arguments.getBoolean("allowSwitchAccount");
            this.u2 = this.arguments.getBoolean("checkCanWrite", true);
            this.v2 = this.arguments.getBoolean("afterSignup", false);
            this.Y2 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.a3 = j;
            if (j != 0) {
                this.b3 = getMessagesController().M0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().N0(this.a3);
            }
            this.k2 = this.arguments.getBoolean("resetDelegate", true);
            this.U0 = this.arguments.getInt("messagesCount", 0);
            this.V0 = this.arguments.getInt("hasPoll", 0);
            this.W0 = this.arguments.getBoolean("hasInvoice", false);
            this.w2 = this.arguments.getBoolean("showSetPasswordConfirm", this.w2);
            this.arguments.getInt("otherwiseRelogin");
            this.x2 = this.arguments.getBoolean("allowGroups", true);
            this.y2 = this.arguments.getBoolean("allowMegagroups", true);
            this.z2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.A2 = this.arguments.getBoolean("allowChannels", true);
            this.B2 = this.arguments.getBoolean("allowUsers", true);
            this.C2 = this.arguments.getBoolean("allowBots", true);
            this.D2 = this.arguments.getBoolean("closeFragment", true);
            this.G = this.arguments.getBoolean("allowGlobalSearch", true);
            this.X = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.H = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.I = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.T0 == 0) {
            this.W1 = fg7.f1().getBoolean("askAboutContacts", true);
            sja.t();
        }
        kr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new oda(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.d(kr7.l4);
            if (!this.n2) {
                this.L3.d(kr7.L4);
                this.L3.d(kr7.D4);
                this.L3.b(kr7.Q2);
                this.L3.b(kr7.d2);
            }
            oda odaVar = this.L3;
            odaVar.b(kr7.r);
            odaVar.b(kr7.N2);
            odaVar.b(kr7.O2);
            odaVar.b(kr7.P2);
            odaVar.b(2);
            odaVar.b(kr7.Y);
            odaVar.b(kr7.N);
            odaVar.b(kr7.H2);
            odaVar.b(kr7.h0);
            odaVar.b(kr7.f0);
            odaVar.b(kr7.I);
            odaVar.b(kr7.J);
            odaVar.b(kr7.L);
            odaVar.b(kr7.P0);
            odaVar.b(kr7.s0);
            odaVar.b(kr7.t5);
            odaVar.b(kr7.S0);
            odaVar.b(kr7.T1);
            odaVar.b(kr7.e5);
            odaVar.b(kr7.J2);
            odaVar.b(kr7.d0);
            odaVar.b(kr7.s1);
            odaVar.b(kr7.b5);
            odaVar.b(kr7.c5);
            odaVar.b(kr7.M);
            odaVar.b(kr7.p5);
            odaVar.b(kr7.i5);
            this.L3.d(kr7.n0);
        }
        oda odaVar2 = this.L3;
        odaVar2.b(kr7.v);
        odaVar2.b(kr7.V4);
        odaVar2.b(kr7.d5);
        odaVar2.b(kr7.T);
        odaVar2.b(kr7.O4);
        odaVar2.b(kr7.w5);
        odaVar2.b(kr7.y5);
        odaVar2.b(kr7.a3);
        odaVar2.b(kr7.e3);
        odaVar2.b(kr7.j5);
        odaVar2.b(kr7.z3);
        odaVar2.b(kr7.B3);
        odaVar2.b(kr7.V5);
        odaVar2.b(kr7.W5);
        odaVar2.b(kr7.R3);
        odaVar2.b(kr7.S3);
        if (this.T0 == 0) {
            this.L3.b(kr7.C5);
            this.L3.b(kr7.P1);
        }
        w4(getAccountInstance());
        abb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new eab(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            ja3 ja3Var = this.X3;
            if (ja3Var.getParent() != null) {
                ((ViewGroup) ja3Var.getParent()).removeView(ja3Var);
            }
            this.X3 = null;
        }
        if (E3()) {
            abb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            dy9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        ak0 a = ak0.a(this.currentAccount);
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
                boolean z2 = r11.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new xe(a, (byte) 3));
            }
        }
        if (this.X) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = gl.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        gl.r(this.T3);
        gl.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        oda odaVar = this.L3;
        if (odaVar != null) {
            odaVar.a();
            this.L3 = null;
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.g1();
        }
        nja njaVar = this.I2;
        if (njaVar != null) {
            njaVar.j();
        }
        bi3 bi3Var = this.J2;
        if (bi3Var != null) {
            gl.r(bi3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = p05.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            gj3 gj3Var = this.D1;
            int i = 0;
            if (gj3Var != null && gj3Var.U0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    xk3[] xk3VarArr = this.f0;
                    if (i >= xk3VarArr.length) {
                        break;
                    }
                    xk3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    h31 h31Var = this.q3;
                    if (h31Var != null) {
                        h31Var.l();
                    }
                }
                fk3 fk3Var = this.D0;
                if (fk3Var != null) {
                    fk3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                h31 h31Var2 = this.q3;
                if (h31Var2 != null) {
                    h31Var2.l();
                }
            }
            fk3 fk3Var2 = this.D0;
            if (fk3Var2 != null) {
                fk3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        gl.r(this.Q3);
        this.P3.y();
        h31 h31Var = this.T;
        if (h31Var != null) {
            h31Var.b();
            this.T = null;
        }
        qj3 qj3Var = this.H3;
        if (qj3Var != null) {
            qj3Var.r = true;
            xj3 xj3Var = qj3Var.a;
            if (xj3Var != null) {
                xj3Var.onPause();
            }
        }
        hx5 hx5Var = this.M0;
        if (hx5Var != null) {
            hx5Var.v();
        }
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.i1();
        }
        int i = 0;
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.f0 == null) {
            return;
        }
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i < xk3VarArr.length) {
                xk3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kb0 kb0Var;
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
                                lt7.n(this.currentAccount).Y();
                                break;
                            } else {
                                us7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                hq5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                gl.d3(new hi3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = fg7.f1().edit();
                                this.W1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.B0) {
                this.B0 = false;
                d5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (kb0Var = FilesMigrationService.e) != null) {
                kb0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        yk3 yk3Var;
        xk3 xk3Var;
        dj3 dj3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        y1a y1aVar;
        sb sbVar;
        super.onResume();
        v4();
        nj3 nj3Var = this.F0;
        char c = 0;
        if (nj3Var != null) {
            ArrayList arrayList = nj3Var.y;
            abb abbVar = nj3Var.s;
            abbVar.k(abbVar.g);
            abbVar.k(abbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = abbVar.x(((rh3) arrayList.get(i)).c);
                if (x != null) {
                    abbVar.Z(x);
                }
            }
        }
        qj3 qj3Var = this.H3;
        if (qj3Var != null) {
            qj3Var.r = false;
            xj3 xj3Var = qj3Var.a;
            if (xj3Var != null) {
                xj3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i2 >= xk3VarArr.length) {
                    break;
                }
                xk3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    xk3[] xk3VarArr2 = this.f0;
                    if (i3 >= xk3VarArr2.length) {
                        break;
                    }
                    xk3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        E5(-1, false);
        gj3 gj3Var = this.D1;
        if (gj3Var != null) {
            gj3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        fk3 fk3Var = this.D0;
        if (fk3Var != null && (y1aVar = fk3Var.e0) != null) {
            y1aVar.f();
        }
        if (!this.v2 && getUserConfig().a0 != null) {
            z = false;
        } else {
            z = true;
        }
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.Y2 == 0 && this.a3 == 0 && this.e2 && !this.n2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.e2 = false;
                if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i4 = Build.VERSION.SDK_INT;
                if ((i4 <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                yk3Var = this;
                zv2 zv2Var = new zv2(yk3Var, z4, z2, z3, parentActivity);
                if (yk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                gl.e3(zv2Var, j);
            } else {
                yk3Var = this;
            }
        } else {
            yk3Var = this;
            if (!yk3Var.n2 && yk3Var.Y2 == 0 && yk3Var.a3 == 0 && z8f.b() && !z8f.a()) {
                if (yk3Var.getParentActivity() != null) {
                    if (!fg7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
                        int i5 = zsb.L5;
                        alertDialog$Builder.l(2131624118, 72, yk3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, yk3Var.getResourceProvider());
                        String M0 = ue6.M0(2131747017, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        alertDialog$Builder.j(ue6.M0(2131747019, null), new di3(yk3Var, (byte) 8));
                        alertDialog$Builder.g(ue6.M0(2131751729, null), new jb3((byte) 17));
                        yk3Var.showDialog(hdVar);
                    }
                } else {
                    return;
                }
            } else if (yk3Var.Y2 == 0 && yk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (yk3Var.getParentActivity() != null) {
                    if (!fg7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yk3Var.getParentActivity());
                        int i6 = zsb.L5;
                        alertDialog$Builder2.l(2131624118, 72, yk3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, yk3Var.getResourceProvider());
                        String M02 = ue6.M0(2131747033, null);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.U = M02;
                        alertDialog$Builder2.j(ue6.M0(2131747019, null), new di3(yk3Var, (byte) 9));
                        alertDialog$Builder2.g(ue6.M0(2131751729, null), new jb3((byte) 18));
                        yk3Var.showDialog(hdVar2);
                    }
                } else {
                    return;
                }
            }
        }
        yk3Var.d5();
        if (yk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                xk3[] xk3VarArr3 = yk3Var.f0;
                if (i7 >= xk3VarArr3.length) {
                    break;
                }
                xk3 xk3Var2 = xk3VarArr3[i7];
                if (xk3Var2.s == 0 && xk3Var2.w == 2 && xk3Var2.c.K0() == 0 && yk3Var.x3()) {
                    yk3Var.f0[i7].c.g1(1, (int) yk3Var.O);
                }
                xk3[] xk3VarArr4 = yk3Var.f0;
                if (i7 == 0) {
                    xk3VarArr4[i7].d.getClass();
                } else {
                    xk3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        yk3Var.f5();
        yk3Var.setBulletinDelegate(new fy(yk3Var, (byte) 9));
        if (yk3Var.s3) {
            gl.W2(yk3Var.getParentActivity(), yk3Var.classGuid);
        }
        yk3Var.F5(0, false);
        yk3Var.v5(false, true);
        yk3Var.D5(false);
        yk3Var.M2();
        yk3Var.W2();
        if (yk3Var.A0 != null && (xk3Var = yk3Var.f0[0]) != null && (dj3Var = xk3Var.d) != null) {
            int i8 = dj3Var.h;
            if (i8 == 7 || i8 == 8) {
                lf7[] lf7VarArr = yk3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                lf7 lf7Var = lf7VarArr[c];
                if (lf7Var != null) {
                    yk3Var.A0.k(lf7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (sja.o() <= 0) {
            boolean z2 = r11.a;
        } else if (this.f4 && this.g4 == null) {
            Y4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(zsb.d6));
            G2();
            q5();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sb sbVar;
        yk3 yk3Var;
        qj3 qj3Var = this.H3;
        if (qj3Var != null && qj3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
                this.L0.setVisibility(8);
                this.L0.setBackground(null);
            }
            if (z && this.v2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).w0.c(false);
                }
            }
        }
        if (!z && (yk3Var = this.Z2) != null) {
            yk3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        qj3 qj3Var = this.H3;
        if (qj3Var != null && qj3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            sb sbVar = this.L0;
            if (sbVar != null && sbVar.getVisibility() == 0) {
                sb sbVar2 = this.L0;
                if (z) {
                    sbVar2.setAlpha(1.0f - f);
                } else {
                    sbVar2.setAlpha(f);
                }
            }
        }
        W2();
    }

    public final int p3() {
        if (this.L) {
            return gl.M(48.0f) + gl.M(81.0f);
        }
        return gl.M(48.0f);
    }

    public final void p4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 != null) {
            tL_birthday2 = Y1.birthday;
            Y1.flags2 |= 32;
            Y1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().j2();
        getConnectionsManager().sendRequest(updatebirthday, new qn0(this, Y1, tL_birthday2, (byte) 21), 1024);
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.p5():void");
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            U4(true);
            return;
        }
        this.g4 = null;
        this.f4 = false;
        U4(false);
        Y4(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                xk3[] xk3VarArr = this.f0;
                if (i >= xk3VarArr.length) {
                    break;
                }
                xk3VarArr[i].d.getClass();
                i++;
            }
        }
        kj5 kj5Var = this.q0;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        kj5 kj5Var2 = this.r0;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        h31.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return gl.M(81.0f);
        }
        return 0;
    }

    public final void q4() {
        fg7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
        h31 K = p31.b0(this).K(2131623982, ue6.M0(2131753699, null), ue6.M0(2131745215, null), new wh3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void q5() {
        y0a y0aVar;
        uk3 uk3Var;
        boolean z;
        int i;
        try {
            gj3 gj3Var = this.D1;
            if (gj3Var != null && gj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(zsb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(zsb.y8));
            }
            mk3 mk3Var = this.A0;
            int i2 = 0;
            if (mk3Var != null && (mk3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = zsb.xi;
                } else {
                    i = zsb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(zsb.Q8), false);
                    this.actionBar.P(getThemedColor(zsb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(zsb.d6));
                }
                w5();
            }
            if (this.f0 != null) {
                while (true) {
                    xk3[] xk3VarArr = this.f0;
                    if (i2 >= xk3VarArr.length) {
                        break;
                    }
                    xk3 xk3Var = xk3VarArr[i2];
                    if (xk3Var != null && (uk3Var = xk3Var.a) != null) {
                        uk3Var.setGlowColor(getThemedColor(zsb.d6));
                    }
                    i2++;
                }
            }
            fk3 fk3Var = this.D0;
            if (fk3Var != null && (y0aVar = fk3Var.b0) != null) {
                y0aVar.setGlowColor(getThemedColor(zsb.d6));
            }
            ij3 ij3Var = this.E1;
            if (ij3Var != null) {
                ij3Var.setScrimViewBackgroundColor(getThemedColor(zsb.d6));
            }
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.i(getThemedColor(zsb.wj));
            }
            kj5 kj5Var2 = this.r0;
            if (kj5Var2 != null) {
                kj5Var2.i(getThemedColor(zsb.wj));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final lf7 r3(xk3 xk3Var) {
        char c;
        if (xk3Var != null) {
            int i = xk3Var.s;
            if (i == 7 || i == 8) {
                lf7[] lf7VarArr = getMessagesController().N;
                if (xk3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return lf7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void r4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        p5();
        h31 G = p31.b0(this).G(2131624034, 4, ue6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void r5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.r5(boolean, boolean):void");
    }

    public final float s3() {
        qj3 qj3Var = this.H3;
        if (qj3Var != null && qj3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void s4() {
        fg7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        p5();
    }

    public final void s5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.s5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        nj3 nj3Var = this.F0;
        if (nj3Var != null) {
            if (this.H0 && !z) {
                nj3Var.setVisibility(0);
            } else {
                nj3Var.setVisibility(8);
            }
        }
        u5(true);
        p5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        return -gl.V1(this.b.e, gl.M(4.0f), gl.M(48.0f));
    }

    public final void t4() {
        String str;
        fg7 s1 = fg7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.v4(0L, str);
        p5();
    }

    public final void t5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.setTranslationY(f);
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.setTranslationY(f - gl.M(52.0f));
            kj5 kj5Var = this.q0;
            if (kj5Var != null) {
                kj5Var.setTranslationY(f - gl.M(52.0f));
            }
        }
    }

    @Override
    public final void u() {
        Q4(true, true);
    }

    public final abb u3() {
        return getMessagesController().O1();
    }

    public final void u4() {
        fg7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
        p5();
    }

    public final void u5(boolean z) {
        boolean z2;
        boolean z3 = this.n2;
        if ((!z3 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && ((!this.l2 || z3) && !this.a4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        xr4 xr4Var = this.u0;
        if (xr4Var != null) {
            xr4Var.e(z2, z);
        }
        xr4 xr4Var2 = this.v0;
        if (xr4Var2 != null) {
            xr4Var2.e(z2, z);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            lk3 lk3Var = this.Y;
            qm0 qm0Var = this.b;
            lk3Var.setBlurredBackgroundVisibility(qm0Var.e);
            float a = sqe.a(qm0Var.e);
            ne0 ne0Var = this.d3;
            if (ne0Var != null) {
                ne0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                ne0 ne0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                ne0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float S1 = gl.S1(0.9f, 1.0f, a);
                this.w0.setScaleX(S1);
                this.w0.setScaleY(S1);
                this.w0.setAlpha(a);
                o51 o51Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                o51Var.setVisibility(i2);
                this.x0.setAlpha(a);
                xz1 xz1Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                xz1Var.setVisibility(i4);
            }
        } else if (i == 2) {
            X2();
            Z2();
        } else if (i == 3) {
            V2();
        } else if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        } else if (i == 5) {
            U2();
        } else if (i == 6) {
            X2();
            Z2();
        } else if (i == 7) {
            Q2();
        } else if (i == 8) {
            P2();
            a3();
        } else if (i == 9) {
            a3();
        }
    }

    public final UndoView v3() {
        i3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            rk3 rk3Var = (rk3) this.fragmentView;
            rk3Var.removeView(undoViewArr[0]);
            rk3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void v4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.v4():void");
    }

    public final void v5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((z77) getDownloadController().H.get(i2)).S0())) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (getDownloadController().J.size() <= 0 && !z3 && (this.h0.getVisibility() != 0 || this.h0.getAlpha() != 1.0f || z2)) {
                    this.j0 = false;
                } else {
                    this.j0 = true;
                }
                S2();
                boolean z5 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.f2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                a8 a8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748354;
                    } else {
                        i = 2131748353;
                    }
                } else {
                    i = 2131748352;
                }
                a8Var.setSubtext(ue6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final lf7 w3() {
        xk3[] xk3VarArr = this.f0;
        if (xk3VarArr != null && xk3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (lf7) T0.get(i);
            }
        }
        return null;
    }

    public final void w5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = zsb.v8;
            } else {
                i = zsb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = zsb.y8;
            aVar.L(yn2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(yn2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = zsb.t8;
            } else {
                i2 = zsb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(yn2.f(this.z1, themedColor2, getThemedColor(zsb.z8)), false);
        }
    }

    public final boolean x3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            fg7 messagesController = getMessagesController();
            messagesController.getClass();
            if (sja.m1 && messagesController.R.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void x4(long j) {
        boolean z;
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j2);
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
                x4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.C() || this.actionBar.E(null)) && G4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            T4(true, true);
            H2();
            if (this.T1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.T1.size()) {
                        break;
                    } else if (((TLRPC.Dialog) this.T1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 < 0) {
                    T4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            fg7 messagesController = getMessagesController();
            ui7 messagesStorage = messagesController.getMessagesStorage();
            id7 id7Var = new id7(messagesController, j2);
            zp3 zp3Var = messagesStorage.a;
            xf2 xf2Var = new xf2(messagesStorage, j2, id7Var, (byte) 5);
            j2 = j2;
            zp3Var.c(xf2Var);
        }
        getMessagesController().w3(j2, 0L);
        fg7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void x5() {
        nja njaVar;
        int i;
        gj3 gj3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (gj3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            y5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750527;
                } else {
                    i = 2131745389;
                }
                String M0 = ue6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, q53.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.O0(false, false, false);
                    this.D1.V();
                    this.D1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.D1.getTag() == null) {
                    if (!y3() && this.G2 == null) {
                        this.D1.setFieldText("");
                    }
                    this.D1.setTag(1);
                    if (!this.c4 && (njaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = ue6.M0(2131745149, null);
                        njaVar.j();
                        njaVar.G = M02;
                        ((ara) njaVar.a[0].f).l(M02, false);
                        j0a j0aVar = new j0a(njaVar, (byte) 25);
                        njaVar.H = j0aVar;
                        gl.e3(j0aVar, 1000L);
                    }
                }
                this.E1.g(Math.max(1, arrayList.size()), true);
                int i2 = this.U0 + (!TextUtils.isEmpty(this.D1.getFieldText()) ? 1 : 0);
                int size = arrayList.size();
                int i3 = 0;
                long j = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    long longValue = ((Long) obj).longValue();
                    long M1 = getMessagesController().M1(longValue);
                    if (M1 <= 0 && longValue > 0) {
                        M1 = bh3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.J2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(ue6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(ue6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, q53.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            A3(arrayList.isEmpty());
        }
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean y4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.y4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void y5() {
        nja njaVar = this.I2;
        if (njaVar != null) {
            int i = this.currentAccount;
            njaVar.h(i);
            njaVar.d = yfc.h(k5.a(i).a).e();
            ArrayList arrayList = njaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ix3 ix3Var = njaVar.a[0];
            if (njaVar.b == 1) {
                ((ara) ix3Var.e).l(njaVar.c(ix3Var), false);
            }
        }
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof tg3) {
                ((tg3) view).d0(false, true);
            } else if (view instanceof qz8) {
                ((qz8) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof tg3) {
            ((tg3) view).d0(true, true);
        } else if (view instanceof qz8) {
            ((qz8) view).x(true, true);
        }
        return true;
    }

    public final void z3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        qd0 qd0Var = this.g1;
        if (qd0Var != null) {
            qd0Var.c(true, 0.0f);
        }
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3Var.c(zsb.K8, zsb.I8, zsb.J8, zsb.L8, zsb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        V4(-p3());
        int i2 = 0;
        while (true) {
            xk3[] xk3VarArr = this.f0;
            if (i2 >= xk3VarArr.length) {
                break;
            }
            xk3 xk3Var = xk3VarArr[i2];
            if (xk3Var != null) {
                xk3Var.a.M0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, gl.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new li3(this, max, (byte) 1));
        this.x3.addListener(new zj3(this, max, (byte) 0));
        this.x3.setInterpolator(q53.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                lf7 lf7Var = (lf7) arrayList.get(i3);
                lh4.y0(lf7Var, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, lf7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().x4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        o5(true);
        if (this.f0 != null) {
            int i4 = z2;
            while (true) {
                xk3[] xk3VarArr2 = this.f0;
                if (i4 >= xk3VarArr2.length) {
                    break;
                }
                xk3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = fg7.s5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        F5(196608 | i6, true);
    }

    public final boolean z4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !lgc.B(user) && !lgc.z(user)) {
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

    public final void z5(boolean z) {
        boolean z2;
        if (this.m0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().H;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z77 z77Var = (z77) obj;
                if (z77Var.F0() != null && z77Var.F0().size >= 157286400) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().I;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            z77 z77Var2 = (z77) obj2;
            if (z77Var2.F0() != null && z77Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().M3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }
}
