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
public class xl3 extends e implements ut7, ho4, wa4, vn6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ci3 H4 = new ci3((byte) 1);
    public static float I4;
    public ll3 A0;
    public tb2 A1;
    public boolean A2;
    public float A3;
    public final ArrayList A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public final RectF C4;
    public el3 D0;
    public fk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public gqa E0;
    public hk3 E1;
    public rl3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public mk3 F0;
    public t7 F1;
    public ArrayList F2;
    public hm F3;
    public boolean G;
    public yl3 G0;
    public final TextPaint G1;
    public String G2;
    public rn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public dk3 H1;
    public CharSequence H2;
    public pk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public zla I2;
    public final ek3 I3;
    public ValueAnimator J;
    public float J0;
    public dk3 J1;
    public aj3 J2;
    public final ek3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public pm4 K3;
    public boolean L;
    public vb L0;
    public am3 L1;
    public boolean L2;
    public zfa L3;
    public boolean M;
    public sy5 M0;
    public zl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public rk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public wm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public tgc P1;
    public int P2;
    public final zfa P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final gj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public fq2 S1;
    public int S2;
    public boolean S3;
    public z31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final gj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public wd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public e18 X0;
    public boolean X1;
    public boolean X2;
    public hb3 X3;
    public kl3 Y;
    public sh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public u3a Z;
    public sh3 Z0;
    public TLObject Z1;
    public xl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public g3a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final in0 b;
    public sqc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final in0 c;
    public zk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final in0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public gf0 d3;
    public float d4;
    public final in0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public uc0 e3;
    public boolean e4;
    public final in0 f;
    public wl3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public je0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final in0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public is5 h4;
    public vs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public t7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public z31 k4;
    public t7 l0;
    public t7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public t7 m0;
    public t7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final in0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public d49 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public uk5 q0;
    public c8 q1;
    public String q2;
    public z31 q3;
    public int q4;
    public final in0 r;
    public uk5 r0;
    public c8 r1;
    public final fk7 r2;
    public final io r3;
    public final at3 r4;
    public final in0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final q35 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final q35 t4;
    public ct4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final n35 u4;
    public ct4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final nm0 v4;
    public final ibd w;
    public g61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final nm0 w4;
    public boolean x;
    public p02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final nm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final nm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public oj3 z4;

    public xl3(Bundle bundle) {
        super(bundle);
        byte b;
        nm0 nm0Var;
        nm0 nm0Var2;
        nm0 nm0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        n63 n63Var = n63.h;
        this.b = new in0(1, this, n63Var, 350L, false);
        this.c = new in0(2, this, n63Var, 350L, false);
        this.d = new in0(3, this, n63Var, 350L, false);
        this.e = new in0(4, this, n63Var, 350L, false);
        this.f = new in0(5, this, n63Var, 350L, false);
        this.h = new in0(6, this, n63Var, 350L, false);
        this.n = new in0(7, this, n63Var, 350L, false);
        this.r = new in0(8, this, n63Var, 350L, false);
        this.s = new in0(9, this, n63Var, 350L, false);
        this.w = new ibd(new gj3(this, (byte) 7));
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
        this.r3 = new io((int[]) null);
        this.I3 = new ek3(this, (byte) 0);
        this.J3 = new ek3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = kd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        du3 du3Var = new du3((byte) 23);
        me meVar = new me(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = du3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = meVar;
        this.P3 = obj;
        this.Q3 = new gj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new gj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        this.q4 = -1;
        ArrayList arrayList = new ArrayList();
        this.A4 = arrayList;
        RectF rectF = new RectF();
        this.B4 = rectF;
        RectF rectF2 = new RectF();
        this.C4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        n35 d = this.glassEngine.d(new cj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            at3 at3Var = new at3(false);
            this.r4 = at3Var;
            q35 q35Var = new q35(d);
            this.t4 = q35Var;
            q35Var.f = d;
            q35Var.d = at3Var;
            q35Var.e = -2;
            q35 q35Var2 = new q35(null);
            this.s4 = q35Var2;
            q35Var2.f = d;
            q35Var2.d = at3Var;
            q35Var2.e = -3;
            nm0Var2 = new nm0(q35Var, q35Var, q35Var);
            this.x4 = nm0Var2;
            nm0Var2.k = true;
            if (wc6.e(262144)) {
                M = ul.M(8.0f);
            } else {
                M = ul.M(48.0f);
            }
            nm0Var2.d = M;
            nm0Var2.e = M;
            nm0Var = new nm0(q35Var2, q35Var2, q35Var2);
            this.v4 = nm0Var;
            nm0Var.k = true;
            int M2 = ul.M(48.0f);
            nm0Var.d = M2;
            nm0Var.e = M2;
            nm0Var3 = new nm0(q35Var2, q35Var2, q35Var2);
            this.w4 = nm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            nm0Var = new nm0(d, d, d);
            this.v4 = nm0Var;
            nm0Var2 = new nm0(d, d, d);
            this.x4 = nm0Var2;
            nm0Var3 = new nm0(d, d, d);
            this.w4 = nm0Var3;
        }
        nm0 nm0Var4 = new nm0(d, d, d);
        this.y4 = nm0Var4;
        t25 t25Var = this.glassEngine;
        nm0Var2.j = t25Var;
        nm0Var.j = t25Var;
        nm0Var3.j = t25Var;
        nm0Var4.j = t25Var;
    }

    public static void B3(gw1 gw1Var, k97 k97Var) {
        CharSequence charSequence;
        if (k97Var != null && k97Var.s2()) {
            try {
                if (!TextUtils.isEmpty(k97Var.z)) {
                    charSequence = k97Var.z;
                } else {
                    charSequence = k97Var.v;
                }
                CharSequence x1 = ul.x1(charSequence, k97Var.a2, null);
                if (x1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) x1;
                    lr4[] lr4VarArr = (lr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lr4.class);
                    if (lr4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(lr4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(lr4VarArr[0]);
                        for (int i = 1; i < lr4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(lr4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(lr4VarArr[i]);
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
                        gw1Var.Mb(k97Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public static int d2(xl3 xl3Var) {
        return xl3Var.currentAccount;
    }

    public static int e2(xl3 xl3Var) {
        return xl3Var.currentAccount;
    }

    public static int g2(xl3 xl3Var) {
        return xl3Var.classGuid;
    }

    public static sh3 m3(wl3 wl3Var) {
        tl3 tl3Var = wl3Var.a;
        for (int i = 0; i < tl3Var.getChildCount(); i++) {
            View childAt = tl3Var.getChildAt(i);
            if (childAt instanceof sh3) {
                sh3 sh3Var = (sh3) childAt;
                if (sh3Var.X()) {
                    return sh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (!zArr[i]) {
            qh7 s1 = qh7.s1(i);
            if (s1.m2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = qh7.s1(s1.currentAccount).Z3;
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
                s1.m2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new wc7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new dc7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.n2) {
                s1.n2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new dc7(s1, (byte) 13));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.w3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new dc7(s1, (byte) 6));
            }
            s1.o3(0, uic.h(i).f(), false);
            nx2.r(i).f();
            yw6.d0(i).w(false);
            ul.f3(new hf3(k5Var, (byte) 3), 200L);
            Iterator it = s1.B3.iterator();
            while (it.hasNext()) {
                yw6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public final void A2(xk4 xk4Var) {
        el3 el3Var;
        if (this.s3 && (el3Var = this.D0) != null) {
            ArrayList arrayList = el3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (xk4Var.b((xk4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(xk4Var);
            kl3 kl3Var = this.Y;
            ArrayList arrayList2 = kl3Var.H;
            arrayList2.add(xk4Var);
            kl3Var.K = arrayList2.size() - 1;
            kl3Var.f();
            this.Y.r.getText().clear();
            t5(true, null, null, false, true);
        }
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            v5(true);
            if (z) {
                uk5 uk5Var = this.q0;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                uk5 uk5Var2 = this.r0;
                if (uk5Var2 != null) {
                    uk5Var2.f(true);
                }
            }
        }
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !ijc.B(user) && !ijc.z(user)) {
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

    public final void A5(boolean z) {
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
                k97 k97Var = (k97) obj;
                if (k97Var.F0() != null && k97Var.F0().size >= 157286400) {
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
            k97 k97Var2 = (k97) obj2;
            if (k97Var2.F0() != null && k97Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override
    public final q35 B() {
        return this.t4;
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && hv7.z0(parentActivity)) {
                if (z) {
                    showDialog(new hv7(parentActivity, !h4f.a(), new hj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    wd wdVar = xj.v(parentActivity, new ui3(this, (byte) 1)).a;
                    this.V1 = wdVar;
                    showDialog(wdVar);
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
            } else if ((i <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.B0) {
                    this.B0 = false;
                    e5();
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

    public final void B4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        qy0 i4 = er8.i(getParentActivity(), false, 1, null);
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
        if (fma.l1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = fg6.M0(2131748426, null);
        } else {
            str = null;
        }
        if (fma.l1) {
            i3 = 2131746921;
        } else {
            i3 = 2131749071;
        }
        CharSequence[] charSequenceArr = {str, fg6.M0(i3, null)};
        u30 u30Var = new u30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = u30Var;
        showDialog(i4);
    }

    public final void B5(TLRPC.User user, boolean z) {
        hm hmVar;
        nvb nvbVar;
        mk3 mk3Var = this.F0;
        hm hmVar2 = null;
        if (mk3Var != null && (hmVar = mk3Var.b0) != null && mk3Var.r0 != null) {
            Long i = ijc.i(user);
            if (i != null) {
                hmVar.j(i.longValue(), z);
                hmVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    qh7.s1(mk3Var.f);
                    if (qh7.F2(user)) {
                        if (mk3Var.O0 == null) {
                            mk3Var.O0 = mk3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            mk3Var.O0 = new im(ul.M(18.0f), ul.M(18.0f), mk3Var.O0);
                        }
                        Drawable drawable = mk3Var.O0;
                        int i2 = svb.oi;
                        xl3 xl3Var = mk3Var.f0;
                        if (xl3Var != null) {
                            nvbVar = xl3Var.getResourceProvider();
                        } else {
                            nvbVar = null;
                        }
                        qwb.x(mk3Var, drawable, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
                        hmVar.g(mk3Var.O0, z);
                        hmVar.m(false, z);
                    }
                }
                hmVar.g(null, z);
                hmVar.m(false, z);
            }
            hmVar.k(Integer.valueOf(mk3Var.f(svb.oi)));
            mk3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = ijc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new bj3(this, (byte) 1));
                r8a.s(this.currentAccount);
            } else {
                if (user != null) {
                    qh7.s1(this.currentAccount);
                    if (qh7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new im(ul.M(18.0f), ul.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(svb.oi);
                        this.E4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new bj3(this, (byte) 2));
                        r8a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            hm hmVar3 = this.F3;
            int i4 = svb.oi;
            hmVar3.k(Integer.valueOf(getThemedColor(i4)));
            rn rnVar = this.G3;
            if (rnVar != null) {
                rnVar.setColor(getThemedColor(i4));
            }
            rk3 rk3Var = this.N0;
            if (rk3Var != null && (rk3Var.getContentView() instanceof r8a)) {
                tta titleTextView = this.actionBar.getTitleTextView();
                r8a r8aVar = (r8a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    hm hmVar4 = this.F3;
                    if (rightDrawable == hmVar4) {
                        hmVar2 = hmVar4;
                    }
                }
                r8aVar.y(hmVar2, titleTextView);
            }
        }
    }

    public final void C2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                zla zlaVar = new zla(getParentActivity(), getResourceProvider());
                this.I2 = zlaVar;
                zlaVar.setLayoutClickListener(new bj3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new cj3(this, (byte) 11));
                fk3 fk3Var = this.D1;
                zla zlaVar2 = this.I2;
                if (zlaVar2 == null) {
                    fk3Var.getClass();
                } else {
                    fk3Var.v2 = zlaVar2;
                    fk3Var.addView(zlaVar2, 0, n0f.e(-1, 48, 51));
                    fk3Var.V3 = false;
                    fk3Var.T();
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
                    zla zlaVar3 = this.I2;
                    zlaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        zlaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        zla zlaVar4 = this.I2;
                        zlaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            zlaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            fk3 fk3Var2 = this.D1;
            if (y3()) {
                i = 2131754447;
            } else {
                i = 2131745135;
            }
            fk3Var2.setOverrideHint(fg6.M0(i, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            z5();
        }
    }

    public final void C3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.C3(int):void");
    }

    public final void C4(android.view.View r27, int r28, defpackage.be9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.C4(android.view.View, int, be9):void");
    }

    public final void C5() {
        uk5 uk5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (uk5Var = this.q0) != null) {
                uk5Var.w();
            }
            this.R3 = l5;
        }
        ct4 ct4Var = this.u0;
        if (ct4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            ct4Var.setImageResource(2131231201);
            this.u0.setContentDescription(fg6.M0(2131751312, null));
            return;
        }
        ct4Var.setImageResource(2131231112);
        this.u0.setContentDescription(fg6.M0(2131748014, null));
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
                    sb.append(fg6.M0(2131745574, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = ai3.k(i2, longValue);
                    } else {
                        r = ai3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return fg6.a0(null, null, 2131745112, sb.toString());
        }
        return fg6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void D3() {
        this.glassEngine.g();
    }

    public final boolean D4(View view, int i, float f, be9 be9Var) {
        j4a j4aVar;
        long j;
        j4a j4aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof wm3) && be9Var.d(i) != 21) {
            if (!this.actionBar.C() && !ul.Q1() && !this.n2 && (view instanceof sh3)) {
                sh3 sh3Var = (sh3) view;
                if (!getMessagesController().v2(sh3Var.getDialogId()) && !this.H3.c() && sh3Var.a0(f)) {
                    return c5(sh3Var);
                }
            }
            pk3 pk3Var = this.H3;
            if (pk3Var == null || !pk3Var.c()) {
                el3 el3Var = this.D0;
                boolean z = true;
                if (el3Var != null && be9Var == (j4aVar2 = el3Var.e0)) {
                    Object I = j4aVar2.I(i);
                    el3 el3Var2 = this.D0;
                    if (!el3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fg6.M0(2131752012, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, vr4.j(this.currentAccount, chat, false));
                            } else {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                wdVar.U = fg6.a0("ClearSearchSingleChatAlertText", null, 2131752011, fg6.M0(2131745574, null));
                            } else {
                                wdVar.U = fg6.a0("ClearSearchSingleUserAlertText", null, 2131752009, nx2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            wdVar.U = fg6.a0("ClearSearchSingleUserAlertText", null, 2131752009, nx2.m(0, X1.first_name, X1.last_name));
                            E = ai3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(fg6.M0(2131752013, null), new m12(this, E, (byte) 1));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        showDialog(wdVar);
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    el3Var = el3Var2;
                }
                if (el3Var != null && be9Var == (j4aVar = el3Var.e0)) {
                    if (this.n2) {
                        C4(view, i, be9Var);
                        return false;
                    }
                    if ((view instanceof c29) && !j4aVar.N(i)) {
                        j = ((c29) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        h5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((im3) be9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && H5(dialog.id)) {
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
                                    l7c l7cVar = new l7c(bundle);
                                    l7cVar.M0 = this;
                                    presentFragment(l7cVar);
                                    return false;
                                }
                                z2(dialog.id, view);
                                y5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            B4(view);
                            return false;
                        } else if (!this.actionBar.C() || !H3(dialog)) {
                            h5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void D5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        mk3 mk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        mk3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-ul.M(81.0f))) - ul.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                mk3 mk3Var2 = this.F0;
                mk3Var2.setClipTop((int) (ul.m - mk3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / ul.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-ul.M(81.0f)) - ul.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - ul.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(ul.m);
            this.actionBar.getTitlesContainer().setPivotX(ul.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-ul.M(30.0f));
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
    public final List E() {
        return Arrays.asList(new go4(fg6.M0(2131751606, null)), new go4(fg6.M0(2131752034, null), new vi3(this, (byte) 28)), new go4(fg6.M0(2131751607, null), new vi3(this, (byte) 29)));
    }

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + ul.M(9.0f) + ul.M(7.0f) + ul.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return ul.M(72.0f) + i2;
        }
        return i2 + this.o4;
    }

    public final boolean E3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void E4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (uic.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new g23((byte) 12));
        sy5 K = sy5.K(this, view);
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
                int i3 = svb.i6;
                Drawable Y = svb.Y(getThemedColor(i3), 0, 0);
                mwb M = qwb.M(i3);
                nvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                qwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = uic.h(intValue).f();
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.q(f);
                jl3 jl3Var = new jl3(this, getParentActivity(), z);
                linearLayout.addView(jl3Var, n0f.t(34, 34, 16, 12, 0, 0, 0));
                gf0 gf0Var = new gf0(getParentActivity());
                if (z) {
                    gf0Var.setScaleX(0.833f);
                    gf0Var.setScaleY(0.833f);
                }
                gf0Var.setRoundRadius(ul.M(16.0f));
                gf0Var.getImageReceiver().d = intValue;
                gf0Var.g(f, uc0Var);
                jl3Var.addView(gf0Var, n0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                qwb.X(textView, svb.j5, getResourceProvider());
                textView.setText(ijc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, n0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new oe(this, intValue, K, (byte) 7));
                K.r(linearLayout, n0f.o(230, 48));
            }
        }
        ShapeDrawable b0 = svb.b0(ul.M(24.0f), getThemedColor(svb.d6));
        b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
        K.G.set(-ul.M(4.0f), -ul.M(4.0f), -ul.M(4.0f), -ul.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -ul.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        vdb u3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            pk3 pk3Var = this.H3;
            if ((pk3Var == null || !pk3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                kjb kjbVar = kjb.H2;
                int i2 = 0;
                if ((kjbVar != null && kjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!F3() && u3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (F3()) {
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
                    mk3 mk3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    mk3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new ff0(this, (byte) 4));
                        this.K.addListener(new ji2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(n63.f);
                        this.K.start();
                    } else {
                        mk3 mk3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        mk3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new dl3(this, f5, z3, f3));
                        this.J.addListener(new vk3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(n63.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    mk3 mk3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    mk3Var3.setVisibility(i3);
                    if (!z3) {
                        W4(0.0f);
                    } else {
                        this.A3 = -ul.M(81.0f);
                        W4(-p3());
                    }
                    while (true) {
                        wl3[] wl3VarArr = this.f0;
                        if (i2 >= wl3VarArr.length) {
                            break;
                        }
                        wl3 wl3Var = wl3VarArr[i2];
                        if (wl3Var != null) {
                            wl3Var.a.requestLayout();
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

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !se2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean F3() {
        if (this.Y2 == 1) {
            return true;
        }
        return false;
    }

    public final void F4() {
        boolean z = true;
        try {
            ((d99) ((uc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            is5 is5Var = new is5(0, true, true);
            this.h4 = is5Var;
            is5Var.I = true;
            is5Var.a = this;
            is5Var.b = new il3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = uic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        is5 is5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        is5Var2.n(z, new vi3(this, (byte) 5), new xi3(this, (byte) 0), 0);
    }

    public final void F5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            wg7 w3 = w3();
            this.U3 = -1;
            boolean z3 = false;
            if (w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ll3 ll3Var = this.A0;
            if (z && ll3Var.getVisibility() == 0) {
                z3 = true;
            }
            ll3Var.m(z2, z3);
        }
    }

    public final void G2() {
        int themedColor;
        iq8 iq8Var;
        bk3 bk3Var;
        j4a j4aVar;
        iwb iwbVar;
        el3 el3Var = this.D0;
        if (el3Var != null && (j4aVar = el3Var.e0) != null && (iwbVar = j4aVar.l0) != null) {
            int childCount = iwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = iwbVar.getChildAt(i);
                if (childAt instanceof ok5) {
                    ok5 ok5Var = (ok5) childAt;
                    uc0 uc0Var = ok5Var.c;
                    boolean D = ai3.D(ok5Var.f);
                    int i2 = ok5Var.h;
                    if (D) {
                        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(ok5Var.f));
                        ok5Var.e = X1;
                        uc0Var.q(X1);
                    } else {
                        uc0Var.p(qh7.s1(i2).M0(Long.valueOf(-ok5Var.f)));
                        ok5Var.e = null;
                    }
                    ok5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i3 >= wl3VarArr.length) {
                    break;
                }
                wl3 wl3Var = wl3VarArr[i3];
                if (wl3Var != null && (bk3Var = wl3Var.n) != null) {
                    bk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(svb.G8), true);
            this.actionBar.N(getThemedColor(svb.E8), false, true);
            this.actionBar.N(getThemedColor(svb.F8), true, true);
            this.actionBar.O(getThemedColor(svb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(svb.oi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            hm hmVar = this.F3;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(themedColor2));
            }
            rn rnVar = this.G3;
            if (rnVar != null) {
                rnVar.setColor(themedColor2);
            }
        }
        wm3 wm3Var = this.O1;
        if (wm3Var != null) {
            svb.H1(wm3Var.getBackground(), svb.x0(null, svb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(svb.v8));
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.updateColors();
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            lm0 lm0Var = ll3Var.G0;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            mp0 mp0Var = ll3Var.A0;
            if (mp0Var != null) {
                mp0Var.e();
            }
            ll3Var.invalidate();
        }
        zk4 zk4Var = this.c0;
        if (zk4Var != null) {
            zk4Var.updateColors();
        }
        el3 el3Var2 = this.D0;
        if (el3Var2 != null && (iq8Var = el3Var2.s0) != null) {
            iq8Var.c();
        }
        sqc sqcVar = this.b0;
        if (sqcVar != null) {
            sqcVar.updateColors();
        }
        g3a g3aVar = this.a0;
        if (g3aVar != null) {
            g3aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = qo2.o(getThemedColor(svb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            vb vbVar = this.L0;
            if (z) {
                if (((ColorDrawable) vbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                vbVar.setForeground(new ColorDrawable(o));
            }
        }
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.updateColors();
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.updateColors();
        }
        int i4 = svb.d6;
        this.u4.a(getThemedColor(i4));
        am3 am3Var = this.L1;
        if (am3Var != null) {
            am3Var.updateColors();
        }
        zl3 zl3Var = this.M1;
        if (zl3Var != null) {
            zl3Var.setColor(svb.x0(null, i4, false));
        }
        dk3 dk3Var = this.J1;
        if (dk3Var != null) {
            dk3Var.updateColors();
        }
        dk3 dk3Var2 = this.H1;
        if (dk3Var2 != null) {
            dk3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            mk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(svb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        kl3 kl3Var = this.Y;
        if (kl3Var != null) {
            kl3Var.updateColors();
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!ijc.w(X1)) {
            return false;
        }
        ArrayList l = qh7.s1(this.currentAccount).j4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !qh7.s1(this.currentAccount).j4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void G4() {
        if (!this.R3) {
            uk5 uk5Var = this.r0;
            if (uk5Var != null) {
                if (uk5Var.W) {
                    return;
                }
                ul.D2(uk5Var);
            }
            SpannableStringBuilder P2 = ul.P2(fg6.N0("StoriesPremiumHint2").replace('\n', ' '), svb.vj, 0, new gj3(this, (byte) 16), null);
            uk5 uk5Var2 = new uk5(getParentActivity(), 2);
            uk5Var2.r(8.0f);
            uk5Var2.d = 8000L;
            uk5Var2.j(true);
            uk5Var2.q(true);
            uk5Var2.h = ul.q.x - ul.M(148.0f);
            uk5Var2.u(P2);
            uk5Var2.o(1.0f, -40.0f);
            uk5Var2.i(getThemedColor(svb.uj));
            this.r0 = uk5Var2;
            uk5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, n0f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        uk5 uk5Var3 = this.q0;
        if (uk5Var3 != null) {
            uk5Var3.f(true);
        }
        py n = qh7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new z86(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        kjb D = kjb.D(getParentActivity(), this.currentAccount);
        D.y = new gk3(this);
        D.R(null);
    }

    public final void G5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.G5(int, boolean):void");
    }

    public final void H2() {
        ul.f3(new vi3(this, (byte) 7), 300L);
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            wg7 wg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                wg7[] wg7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                wg7Var = wg7VarArr[c];
            }
            if (wg7Var != null) {
                if (wg7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean H4(wl3 wl3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (wl3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(wl3Var)) {
                    return true;
                }
                wg7 r3 = r3(wl3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = qh7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (ai3.B(j) && (a1 = qh7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        fk3 fk3Var;
        if ((this.U0 <= 1 && ((fk3Var = this.D1) == null || fk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !ai3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || se2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        xj.r0(this, fg6.M0(2131744983, null), fg6.M0(2131744975, null), null);
        return false;
    }

    public final boolean I2(wl3 wl3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int p3 = p3();
            int q3 = q3();
            if (i != 0 && i != p3 && i != q3 && wl3Var.a.canScrollVertically(-1)) {
                if (q3 < i && i < p3) {
                    int M = ul.M(48.0f);
                    int i2 = i - q3;
                    int i3 = M / 2;
                    cq cqVar = wl3Var.b;
                    if (i2 < i3) {
                        cqVar.z(-i2);
                        return true;
                    }
                    cqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / ul.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                cq cqVar2 = wl3Var.b;
                if (i4 < 0) {
                    cqVar2.z(-i);
                    return true;
                }
                cqVar2.z(q3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3(int i) {
        char c;
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            qh7 messagesController = getMessagesController();
            wg7[] wg7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(wg7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(wl3 wl3Var) {
        if (wl3Var == null) {
            return false;
        }
        if (K3(wl3Var)) {
            return true;
        }
        wg7 r3 = r3(wl3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = qh7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void J(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (fma.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = yw6.d0(this.currentAccount).E;
                    String p0 = PremiumPreviewFragment.p0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(p0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            df4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (ai3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (se2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = qh7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((se2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = fg6.M0(2131745269, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        wdVar.U = fg6.M0(2131743686, null);
                    } else if (i3 == 2) {
                        wdVar.U = fg6.M0(2131746262, null);
                    } else {
                        wdVar.U = fg6.M0(2131752407, null);
                    }
                    alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                    showDialog(wdVar);
                    return false;
                }
                return true;
            } else if (ai3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = fg6.M0(2131745269, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        wdVar2.U = fg6.M0(2131743685, null);
                    } else if (i4 != 0) {
                        wdVar2.U = fg6.M0(2131746851, null);
                    } else {
                        wdVar2.U = fg6.M0(2131748851, null);
                    }
                    alertDialog$Builder2.g(fg6.M0(2131747506, null), null);
                    showDialog(wdVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean J3() {
        if (this.E2 == null && this.p2 == null) {
            return true;
        }
        return false;
    }

    public final void J4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (se2.r0(chat)) {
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
        if (ul.Q1()) {
            getNotificationCenter().k(yt7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void K2(boolean z) {
        fq2 fq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        am3 am3Var = this.L1;
        if (am3Var != null && (fq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            am3Var.j(fq2Var, z2, z);
            this.S1.setTitle(fg6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean K3(wl3 wl3Var) {
        if (wl3Var != null && I3(wl3Var.s)) {
            return true;
        }
        return false;
    }

    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(defpackage.wl3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.L2(wl3):void");
    }

    public final void L3() {
        g31 g31Var = new g31(getParentActivity(), this.resourceProvider);
        g31Var.h(2131624009, new String[0]);
        g31Var.b.setText(fg6.M0(2131742311, null));
        z31.g(this, g31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, wg7 wg7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean L3;
        int i4 = 0;
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (wg7Var != null) {
            int i5 = wg7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            U4(true, true);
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
        if (wg7Var != null) {
            LongSparseIntArray longSparseIntArray = wg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(wg7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                R4(true, false);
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
                    wl3 wl3Var = this.f0[0];
                    yj3 yj3Var = wl3Var.c;
                    if (wl3Var.s == 0 && x3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    yj3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    ul.f3(new vi3(this, (byte) 26), 200L);
                    return;
                }
            }
            U4(false, true);
        }
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        Object obj;
        yfc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = us0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.a3(j);
            }
            presentFragment(f0);
        } else if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            Bundle bundle = new Bundle();
            int i3 = (k97.B0(k97Var.k) > 0L ? 1 : (k97.B0(k97Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = k97Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", k97.B0(message));
            } else {
                bundle.putLong("chat_id", -k97.B0(message));
            }
            bundle.putInt("message_id", k97Var.f1());
            gw1 gw1Var = new gw1(bundle);
            B3(gw1Var, k97Var);
            presentFragment(gw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(svb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void N2() {
        if (this.f0 != null) {
            int E2 = E2();
            int i = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i < wl3VarArr.length) {
                    wl3 wl3Var = wl3VarArr[i];
                    if (wl3Var != null) {
                        tl3 tl3Var = wl3Var.a;
                        tl3Var.setPadding(0, tl3Var.h3, 0, E2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void N3(int i) {
        Object obj;
        TLRPC.User user;
        e4a e4aVar = this.D0.r0;
        if (i >= e4aVar.a0 && i < e4aVar.b0) {
            yfc G = e4aVar.G(i);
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
            String M0 = fg6.M0(2131754165, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.a0(null, null, 2131754164, "\"" + ijc.r(user) + "\"");
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.j(fg6.M0(2131745996, null), new j92(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        wl3[] wl3VarArr = this.f0;
        if (wl3VarArr != null && !this.U1) {
            for (wl3 wl3Var : wl3VarArr) {
                if (wl3Var.getVisibility() == 0) {
                    if (z) {
                        wj3 wj3Var = wl3Var.y;
                        wj3Var.D();
                        wj3Var.A = true;
                    }
                    wl3Var.b(z);
                    L2(wl3Var);
                }
            }
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null && ll3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void O2() {
        tb2 tb2Var = this.A1;
        if (tb2Var != null) {
            tb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + ul.M(9.0f) + ul.M(7.0f));
        }
    }

    public final void O3(wl3 wl3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof w95) {
            return;
        }
        boolean z = view instanceof sh3;
        if (z) {
            sh3 sh3Var = (sh3) view;
            if (sh3Var.n2) {
                i5(sh3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            D4(view, i, 0.0f, wl3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof ksb)) {
            wl3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = gu2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            gh5 gh5Var = new gh5(k);
            gh5Var.Z = new zj3(this);
            presentFragment(gh5Var);
            return;
        }
        if ((view instanceof wm3) && ((i2 = wl3Var.s) == 7 || i2 == 8)) {
            gm3 gm3Var = (gm3) wl3Var.d.N.get(0);
            if (gm3Var != null && gm3Var.a == 17) {
                tL_chatlists_chatlistUpdates = gm3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                wg7 wg7Var = getMessagesController().N[wl3Var.s - 7];
                if (wg7Var != null) {
                    int i5 = wg7Var.a;
                    ?? rz0Var = new rz0(this, false);
                    rz0Var.P1 = -1;
                    rz0Var.T1 = "";
                    rz0Var.U1 = new ArrayList();
                    rz0Var.W1 = "";
                    rz0Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    rz0Var.Z1 = arrayList;
                    rz0Var.q2 = -1;
                    rz0Var.t2 = -5;
                    rz0Var.P1 = i5;
                    rz0Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    rz0Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((wg7) arrayList2.get(i4)).a == i5) {
                                rz0Var.T1 = ((wg7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    rz0Var.V0();
                    showDialog(rz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((sh3) view).Y1;
            ul.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, wl3Var.d);
    }

    public final void O4(wl3 wl3Var) {
        int i;
        wn4 wn4Var;
        if (wl3Var.getVisibility() != 0) {
            return;
        }
        int i2 = wl3Var.d.w;
        if (wl3Var.s == 0 && x3() && wl3Var.a.getChildCount() == 0 && wl3Var.w == 2) {
            ((l96) wl3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        wl3Var.d.getClass();
        wl3Var.d.Q();
        int b = wl3Var.d.b();
        if (b == 1 && i2 == 1 && wl3Var.d.d(0) == 5) {
            wl3Var.b(true);
        } else {
            wl3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                wl3Var.E.b(i2);
            }
        }
        try {
            tl3 tl3Var = wl3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                wn4Var = wl3Var.x;
            } else {
                wn4Var = null;
            }
            tl3Var.setEmptyView(wn4Var);
        } catch (Exception e) {
            if4.g(e, true);
        }
        L2(wl3Var);
    }

    public final void P2() {
        int i;
        wl3 wl3Var;
        boolean z = true;
        float o3 = o3(true);
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            if (ll3Var.getAlpha() == o3) {
                z = false;
            }
            float T1 = ul.T1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(T1);
            this.A0.setScaleY(T1);
            ll3 ll3Var2 = this.A0;
            if (o3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ll3Var2.setVisibility(i);
            if (z && (wl3Var = this.f0[0]) != null) {
                wl3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void P3() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(fk7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.s(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (qh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(gu2.k("destroyAfterSelect", true)));
        }
    }

    public final void P4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -q3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(n63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Q2() {
        int i;
        int i2;
        float f = this.n.e;
        float T1 = ul.T1(0.2f, 1.0f, f);
        hk3 hk3Var = this.E1;
        int i3 = 8;
        if (hk3Var != null) {
            hk3Var.setScaleX(T1);
            this.E1.setScaleY(T1);
            this.E1.setAlpha(f);
            hk3 hk3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            hk3Var2.setVisibility(i2);
        }
        tb2 tb2Var = this.A1;
        if (tb2Var != null) {
            tb2Var.setAlpha(f);
            tb2 tb2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            tb2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Q3() {
        qh7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Q4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.Q4(int):void");
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        ct4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e)));
    }

    public final void R3(wd[] wdVarArr) {
        br2.e(wdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        int i;
        int i2;
        pk3 pk3Var = this.H3;
        if (pk3Var != null && pk3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -ul.M(81.0f);
        } else {
            i2 = 0;
        }
        wl3[] wl3VarArr = this.f0;
        if (z) {
            v07 v07Var = wl3VarArr[0].r;
            v07Var.b = 1;
            v07Var.o(i, i2, false, false);
            P4();
            return;
        }
        wl3VarArr[0].c.g1(i, i2);
        P4();
    }

    public final void S2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ct4.d(this.h0, pvb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(wd wdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            bu buVar = new bu(this, j, (byte) 14);
            Pattern pattern = xj.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = uic.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    qwb.X(textView, svb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (fg6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    uc0 uc0Var = new uc0((nvb) null);
                    uc0Var.s(ul.M(12.0f));
                    gf0 gf0Var = new gf0(parentActivity);
                    gf0Var.setRoundRadius(ul.M(20.0f));
                    if (fg6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(gf0Var, n0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    xg4.w(textView2, svb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (fg6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(fg6.M0(2131748992, null));
                    boolean z = fg6.a0;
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
                    frameLayout.addView(textView2, n0f.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (fg6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, n0f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (ijc.B(user)) {
                            uc0Var.p = 0.8f;
                            uc0Var.f(12);
                            gf0Var.n(null, null, uc0Var, user);
                        } else if (user.id == e2) {
                            uc0Var.p = 0.8f;
                            uc0Var.f(1);
                            gf0Var.n(null, null, uc0Var, user);
                        } else {
                            uc0Var.p = 1.0f;
                            uc0Var.q(user);
                            gf0Var.g(user, uc0Var);
                        }
                    } else {
                        uc0Var.p(chat);
                        gf0Var.g(chat, uc0Var);
                    }
                    textView.setText(ul.U2(str));
                    alertDialog$Builder.j(fg6.M0(2131749012, null), new m0(buVar, (byte) 9));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        xj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(yt7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        u3a u3aVar = this.Z;
        if (u3aVar != null) {
            u3aVar.b(true);
        }
        kl3 kl3Var = this.Y;
        if (kl3Var != null) {
            kl3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        float f;
        if (fma.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ct4.d(this.g0, pvb.C(f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void T3(float f, ValueAnimator valueAnimator) {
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

    public final void T4(float f) {
        wl3[] wl3VarArr;
        this.d0 = f;
        for (wl3 wl3Var : this.f0) {
            tl3 tl3Var = wl3Var.a;
            for (int i = 0; i < tl3Var.getChildCount(); i++) {
                View childAt = tl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= wl3Var.d.f + 1) {
                    childAt.setAlpha(f);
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
        ct4.d(this.k0, pvb.C(f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            mk3Var.invalidate();
        }
    }

    public final void U3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().i5(null);
            N4(false);
            return;
        }
        this.S3 = true;
    }

    public final void U4(boolean z, boolean z2) {
        if (this.f0 != null && this.U1 != z) {
            if (z) {
                this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            wl3 wl3Var = this.f0[0];
            wl3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = wl3Var.a.e0();
                wl3[] wl3VarArr = this.f0;
                if (e0) {
                    wl3VarArr[0].a.post(new vi3(this, (byte) 0));
                } else {
                    wl3VarArr[0].d.f();
                }
            }
        }
    }

    public final void V2() {
        ct4.d(this.m0, pvb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3(int i, sy5 sy5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            sy5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            rl3 rl3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            fk3 fk3Var = this.D1;
            if (fk3Var != null) {
                charSequence = fk3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            xl3 xl3Var = new xl3(this.arguments);
            xl3Var.E2 = rl3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    xl3Var.F2 = null;
                } else {
                    xl3Var.F2 = arrayList;
                    xl3Var.G2 = null;
                    xl3Var.O2 = false;
                    if (xl3Var.D1 != null) {
                        xl3Var.C2(charSequence);
                    } else {
                        xl3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                xl3Var.Y4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    xl3Var.H2 = null;
                } else {
                    xl3Var.H2 = charSequence2;
                    xl3Var.G2 = null;
                    xl3Var.F2 = null;
                    if (xl3Var.D1 != null) {
                        xl3Var.C2(charSequence);
                    } else {
                        xl3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(xl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        wl3 wl3Var;
        if (fma.o() > 1 && wc6.e(32768)) {
            wl3[] wl3VarArr = this.f0;
            if (z) {
                if (wl3VarArr != null && (wl3Var = wl3VarArr[0]) != null) {
                    wl3Var.setLayerType(2, null);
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
            if (wl3VarArr != null) {
                int i = 0;
                while (true) {
                    wl3[] wl3VarArr2 = this.f0;
                    if (i >= wl3VarArr2.length) {
                        break;
                    }
                    wl3 wl3Var2 = wl3VarArr2[i];
                    if (wl3Var2 != null) {
                        wl3Var2.setLayerType(0, null);
                        wl3Var2.setClipChildren(true);
                        wl3Var2.setClipToPadding(true);
                        wl3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            mk3 mk3Var = this.F0;
            if (mk3Var != null) {
                mk3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void W2() {
        boolean z;
        vb vbVar;
        if (!this.l2 && ((vbVar = this.L0) == null || vbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        pm4 pm4Var = this.K3;
        if (pm4Var != null) {
            ((wn6) pm4Var.a).F.a(z, true);
        }
    }

    public final void W3() {
        qh7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        wl3[] wl3VarArr = this.f0;
        int i = 0;
        if (wl3VarArr != null) {
            int paddingTop = wl3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i2 >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            z31 z31Var = this.q3;
            if (z31Var != null) {
                z31Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                rn rnVar = this.G3;
                float f2 = (int) f;
                float f3 = rnVar.f;
                rnVar.h = f2;
                rnVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(t1f.a(currentActionBarHeight, 0.0f, 1.0f));
                rn rnVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                rnVar2.setVisibility(i);
            }
            Z2();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        pk3 pk3Var;
        vb vbVar;
        ll3 ll3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((pk3Var = this.H3) == null || !pk3Var.c()) && (((vbVar = this.L0) == null || vbVar.getVisibility() != 0) && ((ll3Var = this.A0) == null || !ll3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ll3 ll3Var2 = this.A0;
                if (ll3Var2 != null && ll3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ll3 ll3Var3 = this.A0;
                if (ll3Var3 != null && ll3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                fma.m(this.currentAccount);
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

    public final void X2() {
        R2();
        ct4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final void X3() {
        if (this.h4.g()) {
            qh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            q5();
        }
    }

    public final void X4(float f) {
        this.z1 = f;
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (fma.o() != 0) {
            wc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        int i;
        if (s3() > 0.5f) {
            i = 2131745379;
        } else {
            i = 2131745486;
        }
        String M0 = fg6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().l0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            K4(arrayList, i, false, false, hashSet2);
            qh7 messagesController = getMessagesController();
            messagesController.l0 = false;
            messagesController.getNotificationCenter().k(yt7.r, Boolean.TRUE);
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
        K4(arrayList, i, false, false, null);
    }

    public final void Y4(CharSequence charSequence, String str) {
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

    public final void Z2() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - t1f.a(((-this.O) - q3()) / ul.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - s3()) * a);
        this.Y.setAlpha(max2);
        kl3 kl3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        kl3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        z3(false);
        if (i == 103 && se2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || se2.t0(chat2)) {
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
            U4(true, true);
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
                    xl3.this.J4(i, j, chat2, z, z2);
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
            U4(false, true);
        }
    }

    public final void Z4(float f) {
        if (fma.o() <= 0) {
            boolean z = j21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (fma.o() > 1 && wc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-ul.M(40.0f));
                mk3 mk3Var = this.F0;
                if (mk3Var != null) {
                    mk3Var.setTranslationX(f2);
                }
                kl3 kl3Var = this.Y;
                if (kl3Var != null) {
                    kl3Var.setTranslationX(f2);
                }
                pk3 pk3Var = this.H3;
                if (pk3Var != null && pk3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-ul.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            mk3 mk3Var2 = this.F0;
            if (mk3Var2 != null) {
                mk3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            kl3 kl3Var2 = this.Y;
            if (kl3Var2 != null) {
                kl3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            pk3 pk3Var2 = this.H3;
            if (pk3Var2 != null && pk3Var2.getFragmentView() != null) {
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
            float T1 = ul.T1(0.98f, 1.0f, f2);
            this.a0.setScaleX(T1);
            this.a0.setScaleY(T1);
            this.a0.setAlpha(f2);
            g3a g3aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            g3aVar.setVisibility(i2);
        }
        sqc sqcVar = this.b0;
        in0 in0Var = this.s;
        if (sqcVar != null) {
            float f3 = 1.0f - in0Var.e;
            sqcVar.setAlpha(f3);
            sqc sqcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            sqcVar2.setVisibility(i);
        }
        zk4 zk4Var = this.c0;
        if (zk4Var != null) {
            float f4 = in0Var.e;
            zk4Var.setAlpha(f4);
            zk4 zk4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            zk4Var2.setVisibility(i3);
        }
    }

    public final void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", uic.h(this.currentAccount).e());
        presentFragment(new gw1(bundle));
    }

    public final void a5(wl3 wl3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            wl3Var.a.setViewsOffset(f);
            tl3 tl3Var = wl3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            tl3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > ul.M(90.0f) && !this.V) {
                mk3 mk3Var = this.F0;
                ValueAnimator valueAnimator = mk3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    mk3Var.i(mk3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().s(new gj3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Xk));
        hashSet.add(Integer.valueOf(svb.Wk));
        hashSet.add(Integer.valueOf(svb.bl));
        hashSet.add(Integer.valueOf(svb.al));
        hashSet.add(Integer.valueOf(svb.Zk));
        hashSet.add(Integer.valueOf(svb.Yk));
        hashSet.add(Integer.valueOf(svb.Ri));
        hashSet.add(Integer.valueOf(svb.g8));
        hashSet.add(Integer.valueOf(svb.Ne));
        hashSet.add(Integer.valueOf(svb.Hj));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Me));
        hashSet.add(Integer.valueOf(svb.Le));
        hashSet.add(Integer.valueOf(svb.Ke));
        hashSet.add(Integer.valueOf(svb.Je));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.T8));
        hashSet.add(Integer.valueOf(svb.f9));
        hashSet.add(Integer.valueOf(svb.W8));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.S9));
        hashSet.add(Integer.valueOf(svb.R9));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.e9));
        hashSet.add(Integer.valueOf(svb.d9));
        hashSet.add(Integer.valueOf(svb.c9));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.M7));
        hashSet.add(Integer.valueOf(svb.N7));
        hashSet.add(Integer.valueOf(svb.h9));
        hashSet.add(Integer.valueOf(svb.n9));
        hashSet.add(Integer.valueOf(svb.l9));
        hashSet.add(Integer.valueOf(svb.Y8));
        hashSet.add(Integer.valueOf(svb.o9));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.k9));
        hashSet.add(Integer.valueOf(svb.L7));
        hashSet.add(Integer.valueOf(svb.b8));
        hashSet.add(Integer.valueOf(svb.a8));
        hashSet.add(Integer.valueOf(svb.Z7));
        hashSet.add(Integer.valueOf(svb.Y7));
        hashSet.add(Integer.valueOf(svb.X7));
        hashSet.add(Integer.valueOf(svb.W7));
        hashSet.add(Integer.valueOf(svb.V7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.K7));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.ok));
        hashSet.add(Integer.valueOf(svb.Z5));
        hashSet.add(Integer.valueOf(svb.B9));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.y9));
        hashSet.add(Integer.valueOf(svb.x9));
        hashSet.add(Integer.valueOf(svb.w9));
        hashSet.add(Integer.valueOf(svb.v9));
        hashSet.add(Integer.valueOf(svb.u9));
        hashSet.add(Integer.valueOf(svb.t9));
        hashSet.add(Integer.valueOf(svb.s9));
        hashSet.add(Integer.valueOf(svb.r9));
        hashSet.add(Integer.valueOf(svb.q9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.b9));
        hashSet.add(Integer.valueOf(svb.a9));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.U9));
        hashSet.add(Integer.valueOf(svb.T9));
        hashSet.add(Integer.valueOf(svb.wi));
        hashSet.add(Integer.valueOf(svb.I5));
        hashSet.add(Integer.valueOf(svb.E8));
        hashSet.add(Integer.valueOf(svb.G8));
    }

    public final void b3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = ul.n;
            int M = ul.M(this.a);
            int i4 = this.q4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.b0 != null) {
                i = ul.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            am3 am3Var = this.L1;
            if (am3Var != null) {
                i2 = (int) am3Var.c(ul.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            el3 el3Var = this.D0;
            SparseArray sparseArray = el3Var.h;
            el3Var.W0 = i7;
            el3Var.X0 = i3;
            j3a j3aVar = el3Var.b0;
            if (z) {
                j3aVar.x1(0, i7, 0, i3);
            } else {
                j3aVar.setPadding(0, i7, 0, i3);
            }
            el3Var.P0.j(el3Var.W0, el3Var.X0, z);
            d4a d4aVar = el3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d4aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = el3Var.W0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != el3Var.X0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = el3Var.X0;
                d4aVar.requestLayout();
            }
            q4a.Q(el3Var.i0, el3Var.l0, el3Var.W0, el3Var.X0, z);
            q4a.Q(el3Var.n0, el3Var.q0, el3Var.W0, el3Var.X0, z);
            q4a.Q(el3Var.u0, el3Var.x0, el3Var.W0, el3Var.X0, z);
            iq8 iq8Var = el3Var.s0;
            int i10 = el3Var.W0;
            int i11 = el3Var.X0;
            iq8Var.setClipToPadding(false);
            mhc mhcVar = iq8Var.c;
            iq8Var.K = z;
            iq8Var.setPadding(0, i10, 0, i11);
            if (z) {
                mhcVar.x1(0, i10, 0, i11);
            } else {
                mhcVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) mhcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            iq8Var.K = false;
            c3a c3aVar = el3Var.J0;
            if (c3aVar != null) {
                c3aVar.b(el3Var.W0, el3Var.X0, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof gk4) {
                    ((gk4) view).j(el3Var.W0, el3Var.X0, z);
                }
            }
            for (int i13 = 0; i13 < el3Var.getChildCount(); i13++) {
                if (el3Var.getChildAt(i13) instanceof gk4) {
                    ((gk4) el3Var.getChildAt(i13)).j(el3Var.W0, el3Var.X0, z);
                }
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        yw6 d0 = yw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new nc7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        qs qsVar = new qs(getParentActivity(), this.currentAccount, getResourceProvider(), new aj3(this, r1, (byte) 1), new hf3(r1, (byte) 2));
        qy0 i = er8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = qsVar;
        i.S0 = (byte) 49;
        i.show();
        qy0[] qy0VarArr = {i};
        i.H(svb.h5);
    }

    public final void c3() {
        if (this.L1 != null) {
            float T1 = ul.T1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(T1);
            this.L1.setScaleY(T1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = qh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new io0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean c5(defpackage.sh3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.c5(sh3):boolean");
    }

    @Override
    public final boolean canBeginSlide() {
        ll3 ll3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (ll3Var = this.A0) != null && ll3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            el3 el3Var = this.D0;
            if (el3Var != null) {
                el3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        a30 a30Var = new a30(this, context, this.resourceProvider, (byte) 1);
        a30Var.setAllowOverlayTitle(true);
        a30Var.H0 = true;
        if (a30Var.G0 == null) {
            b6 b6Var = new b6(a30Var.getContext(), (byte) 0);
            a30Var.G0 = b6Var;
            a30Var.addView(b6Var);
        }
        qwb.l(a30Var, 3, svb.t8, getResourceProvider());
        qwb.a(a30Var, svb.z8, getResourceProvider(), true);
        qwb.l(a30Var, 1, svb.v8, getResourceProvider());
        qwb.b(a30Var, svb.y8, getResourceProvider(), true);
        if (a30Var.A1 == null) {
            c6 c6Var = new c6(a30Var, a30Var.getContext(), a30Var.K0, a30Var.P0);
            a30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            a30Var.addView(a30Var.A1);
        }
        a30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(ul.M(4.0f));
        a30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-ul.M(3.0f));
        if (!this.inPreviewMode && (!ul.Q1() || this.Y2 == 0 || F3())) {
            return a30Var;
        }
        a30Var.setOccupyStatusBar(false);
        return a30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.createView(android.content.Context):android.view.View");
    }

    public boolean d3() {
        if (this.T0 == 10) {
            return true;
        }
        return false;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            s5d.a(getParentActivity(), new yt(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        }
    }

    public final void d5(boolean z) {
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
        t7 t7Var = this.n0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        t7 t7Var2 = this.n0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(t7Var2, property, f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new vk3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ay0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        if (ul.Q1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ay0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (!this.B0 && getMessagesController().N0 && getMessagesController().p3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                ul.f3(new vi3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.s(true);
            this.s3 = false;
            s5(true, true);
        }
    }

    public final void f4(float f, ValueAnimator valueAnimator) {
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

    public final void f5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.f5():void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
    }

    public final void g3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        s6 u = this.actionBar.u(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new je0(true));
            qwb.s(this.i1, svb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = svb.z8;
            qwb.R(imageView2, svb.f0(getThemedColor(i), 1, -1), null, qwb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new bj3(this, (byte) 5));
            u.addView(this.i1, n0f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(ul.o());
        this.j1.setTextColor(getThemedColor(svb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        u.addView(numberTextView2, n0f.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new i12((byte) 5));
        this.m1 = u.g(100, 2131232301, ul.M(48.0f));
        this.n1 = u.g(104, 2131232264, ul.M(48.0f));
        this.o1 = u.g(107, 2131232059, ul.M(48.0f));
        this.l1 = u.h(102, 2131232116, ul.M(48.0f), fg6.M0(2131751556, null));
        t7 h = u.h(0, 2131231250, ul.M(48.0f), fg6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), n0f.o(5, -1));
        this.s1 = h.e(105, 2131232059, fg6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, fg6.M0(2131751411, null));
        this.q1 = h.e(109, 2131232054, fg6.M0(2131750770, null));
        this.r1 = h.e(110, 2131232337, fg6.M0(2131750668, null));
        this.u1 = h.e(101, 2131232223, fg6.M0(2131748425, null));
        this.t1 = h.e(103, 2131232100, fg6.M0(2131752047, null));
        this.v1 = h.e(106, 2131232075, fg6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new fj3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final void g4() {
        presentFragment(new PrivacySettingsActivity());
        ul.h3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131749066, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = ul.U2(fg6.M0(2131749067, null));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder.j(fg6.M0(2131749297, null), new cj3(this, (byte) 5));
                    showDialog(wdVar, new xi3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final ap5 getBackButtonState() {
        if (!F3() && !this.H3.f) {
            return ap5.b;
        }
        return ap5.a;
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
        ofFloat2.addUpdateListener(new yi3(this, (byte) 1));
        this.g4.setInterpolator(n63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        int i;
        el3 el3Var = this.D0;
        if ((el3Var != null && el3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        el3 el3Var2 = new el3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new bu9(this, (byte) 24));
        this.D0 = el3Var2;
        this.glassEngine.c(el3Var2);
        ((ql3) this.fragmentView).addView(this.D0, this.C0);
        el3 el3Var3 = this.D0;
        el3Var3.e0.V = new gl3(this);
        el3Var3.l0.setOnItemClickListener(new cj3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new cj3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new dj3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new cj3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new cj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new zj3(this));
        this.D0.setFilteredSearchViewDelegate(new cj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void h4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void h5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.h5(long, android.view.View):void");
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new zk3(this, parentActivity);
                FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((ql3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        String str;
        z31 K;
        int i = -this.N3;
        this.N3 = i;
        ul.C3(i, view, null);
        by0.APP_ERROR.a();
        if (j >= 0) {
            str = ijc.r(qh7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = h41.b0(this).Q(2131624214, 36, ul.U2(fg6.a0(null, null, 2131743357, str)));
        } else {
            K = h41.b0(this).K(2131624214, ul.U2(fg6.a0(null, null, 2131743357, str)), fg6.M0(2131743356, null), new gj3(this, (byte) 3));
        }
        K.j();
    }

    @Override
    public final boolean isLightStatusBar() {
        pk3 pk3Var;
        if (!this.l2 && (pk3Var = this.H3) != null && pk3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (qo2.h(getThemedColor(svb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final q35 j() {
        return this.s4;
    }

    public final void j3(final long j, final long j2, boolean z, final l7c l7cVar) {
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
                        if (ai3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = fg6.M0(2131745269, null);
                                b0 = fg6.b0(this.h2, ijc.r(X1));
                                M02 = fg6.M0(2131745313, null);
                            } else {
                                return;
                            }
                        } else if (ai3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = fg6.M0(2131745269, null);
                                b0 = fg6.b0(this.i2, fg6.M0(2131745574, null));
                                M02 = fg6.M0(2131745313, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = fg6.M0(2131745269, null);
                                    b0 = fg6.b0(this.h2, ijc.r(X12));
                                    M02 = fg6.M0(2131745313, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0 && (f = getMessagesController().j4.f(M03.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.j2 != null) {
                                    M0 = fg6.M0(2131754359, null);
                                    b0 = fg6.b0(this.j2, str);
                                    M02 = fg6.M0(2131754479, null);
                                } else {
                                    M0 = fg6.M0(2131745269, null);
                                    b0 = fg6.b0(this.i2, str);
                                    M02 = fg6.M0(2131745313, null);
                                }
                            } else {
                                return;
                            }
                        }
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = ul.U2(b0);
                        alertDialog$Builder.j(M02, new td() {
                            @Override
                            public final void r(wd wdVar2, int i2) {
                                xl3.this.j3(j, j2, false, l7cVar);
                            }
                        });
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        if (showDialog(wdVar) == null) {
                            wdVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable pg2Var = new pg2(this, j, new q40(this, j, j2, l7cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        m5(getMessagesController().M0(Long.valueOf(-j)), pg2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = fg6.a0(null, null, 2131754059, ijc.k(X13, true), ijc.k(X14, true));
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = a0;
                    wdVar2.U = TextUtils.concat(ul.U2(fg6.a0(null, null, 2131754060, ijc.k(X13, true), ijc.k(X14, true))));
                    alertDialog$Builder2.j(fg6.a0("Send", null, 2131745313, new Object[0]), new yv2(pg2Var, (byte) 22));
                    alertDialog$Builder2.g(fg6.a0("Cancel", null, 2131752563, new Object[0]), new dma((byte) 0));
                    showDialog(wdVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(fk7.a(j, j2));
                    if (this.E2.s(this, arrayList, null, false, this.L2, this.M2, this.N2, l7cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (ai3.D(j)) {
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
                if (se2.N(M04) && se2.w(1, M04)) {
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
            wd wdVar3 = new wd(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new uj3(this, wdVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                wdVar3.t(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void j4() {
        qh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i < wl3VarArr.length) {
                    if (z) {
                        wl3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    public final void k3(Canvas canvas, int i) {
        fp5 fp5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (fp5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) fp5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void k4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    public final void k5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.k5(boolean, boolean, boolean, boolean):void");
    }

    public final void l3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i < wl3VarArr.length) {
                    int childCount = wl3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof sh3) {
                                sh3 sh3Var = (sh3) childAt;
                                if (sh3Var.getDialogId() == j) {
                                    sh3Var.d0(z, true);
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

    public final void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        qh7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !fma.w) {
            if (!this.L || this.F0.g()) {
                h8a[] h8aVarArr = new h8a[1];
                TLRPC.User f = uic.h(uic.t0).f();
                tta titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = ul.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - ul.M(16.0f);
                    i = ul.M(4.0f) + (rect.centerX() - ul.M(16.0f));
                    rn rnVar = this.G3;
                    if (rnVar != null) {
                        rnVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                qk3 qk3Var = new qk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), h8aVarArr);
                if (f != null && ai3.g(f.emoji_status) > 0) {
                    qk3Var.setExpireDateHint(ai3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    qk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof jm) {
                        l = Long.valueOf(((jm) drawable2).h());
                    } else {
                        l = null;
                    }
                    qk3Var.setSelected(l);
                }
                qk3Var.setSaveState(1);
                qk3Var.y(this.F3, titleTextView);
                rk3 rk3Var = new rk3(this, qk3Var);
                this.N0 = rk3Var;
                h8aVarArr[0] = rk3Var;
                rk3Var.showAsDropDown(this.actionBar, ul.M(16.0f), i2, 48);
                h8aVarArr[0].a();
            }
        }
    }

    public final void m4() {
        qh7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    public final void m5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.m5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList n3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.n3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void n4(rk0 rk0Var) {
        ArrayList arrayList = rk0Var.c;
        if (arrayList.size() == 1) {
            w15 w15Var = new w15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            w15Var.V0(true);
            showDialog(w15Var);
            return;
        }
        z05.a1(false, rk0Var);
    }

    public final void n5(boolean z) {
        wl3[] wl3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            wl3VarArr = this.f0;
            if (i2 >= wl3VarArr.length) {
                break;
            }
            wl3VarArr[i2].a.G0();
            i2++;
        }
        if (z && wl3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = wl3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            wg7 wg7Var = (wg7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = wg7Var.d();
            wl3[] wl3VarArr2 = this.f0;
            if (d) {
                wl3 wl3Var = wl3VarArr2[c];
                wl3Var.s = this.T0;
                tl3 tl3Var = wl3Var.a;
                int i4 = tl3.D3;
                tl3Var.K1();
            } else {
                if (wl3VarArr2[c ^ 1].s == 7) {
                    wl3VarArr2[c].s = 8;
                } else {
                    wl3VarArr2[c].s = 7;
                }
                wl3VarArr2[c].a.setScrollEnabled(true);
                qh7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                wg7[] wg7VarArr = messagesController.N;
                wg7 wg7Var2 = wg7VarArr[c2];
                if (wg7Var2 != wg7Var) {
                    wg7VarArr[c2] = wg7Var;
                    int i5 = c2 ^ 1;
                    if (wg7VarArr[i5] == wg7Var) {
                        wg7VarArr[i5] = null;
                    }
                    if (wg7VarArr[c2] == null) {
                        if (wg7Var2 != null) {
                            wg7Var2.k.clear();
                            wg7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            wl3[] wl3VarArr3 = this.f0;
            if (wl3VarArr3.length > 1) {
                wl3VarArr3[1].F = wg7Var.p;
            }
            wl3 wl3Var2 = wl3VarArr3[c];
            ck3 ck3Var = wl3Var2.d;
            ck3Var.h = wl3Var2.s;
            ck3Var.f();
            wl3 wl3Var3 = this.f0[c];
            yj3 yj3Var = wl3Var3.c;
            if (wl3Var3.s == 0 && x3() && this.f0[c].w == 2) {
                i = 1;
            }
            yj3Var.g1(i, (int) this.O);
            L2(this.f0[c]);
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

    public final void o4() {
        tk0 a = tk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        rk0 rk0Var = a.c;
        if (rk0Var != null && !set.contains(rk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = qh7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            yt7.f(i).k(yt7.l5, new Object[0]);
        }
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        z31 G = h41.b0(this).G(2131624034, 4, fg6.M0(2131753316, null));
        G.j = 5000;
        G.j();
    }

    public final void o5() {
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
        g3a g3aVar = this.a0;
        if (g3aVar != null && g3aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = ul.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + xg4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        kl3 kl3Var = this.Y;
        if (kl3Var != null && kl3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = ul.M(4.0f) * f5;
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            ll3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + ul.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        am3 am3Var = this.L1;
        if (am3Var != null) {
            float f14 = f6 - M;
            int i2 = -ul.M(3.0f);
            if (this.b0 == null) {
                i = ul.M(44.0f);
            } else {
                i = 0;
            }
            am3Var.setTranslationY(ul.T1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        zl3 zl3Var = this.M1;
        if (zl3Var != null) {
            zl3Var.setTranslationY(f13 - M);
            float W1 = ul.W1(Math.min(f9, f7), ul.M(7.0f), ul.M(50.0f));
            zl3 zl3Var2 = this.M1;
            float min = Math.min(ul.M(40.0f), (f10 + f8) - W1);
            Matrix matrix = zl3Var2.b;
            if (zl3Var2.e != W1 || zl3Var2.f != min) {
                zl3Var2.e = W1;
                zl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, W1);
                LinearGradient linearGradient = zl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                zl3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f7, f9));
        }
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
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.S();
                    return false;
                }
            }
        } else {
            sy5 sy5Var = this.M0;
            if (sy5Var != null) {
                if (z) {
                    sy5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                ll3 ll3Var = this.A0;
                if (ll3Var != null && ll3Var.n) {
                    if (z) {
                        ll3Var.setIsEditing(false);
                        d5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.C()) {
                        if (z) {
                            el3 el3Var2 = this.D0;
                            if (el3Var2 != null && el3Var2.getVisibility() == 0) {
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
                        ll3 ll3Var2 = this.A0;
                        if (ll3Var2 != null && ll3Var2.getVisibility() == 0 && !this.j3) {
                            ll3 ll3Var3 = this.A0;
                            if (!ll3Var3.Q && !this.o3) {
                                ArrayList arrayList = ll3Var3.h;
                                if (!arrayList.isEmpty() && ll3Var3.M != ((jj4) arrayList.get(0)).a) {
                                    if (z) {
                                        ll3 ll3Var4 = this.A0;
                                        ArrayList arrayList2 = ll3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            ll3Var4.i((jj4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        fk3 fk3Var = this.D1;
                        if (fk3Var != null && fk3Var.T0()) {
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else {
                            mk3 mk3Var = this.F0;
                            if (mk3Var.P == 0 && mk3Var.T.K0() != 0) {
                                mk3Var.h.C0(0);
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
        vb vbVar;
        ll3 ll3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (ll3Var = this.A0) != null && ll3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        W2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        uk5 uk5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = qh7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                qh7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (uk5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            uk5Var.w();
        }
        ul.f3(new gj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        wd wdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (wdVar = this.V1) != null && dialog == wdVar && getParentActivity() != null) {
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
            this.W1 = qh7.f1().getBoolean("askAboutContacts", true);
            fma.t();
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new zfa(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(yt7.n4);
            if (!this.n2) {
                this.L3.e(yt7.N4);
                this.L3.e(yt7.F4);
                this.L3.b(yt7.S2);
                this.L3.b(yt7.f2);
            }
            zfa zfaVar = this.L3;
            zfaVar.b(yt7.r);
            zfaVar.b(yt7.P2);
            zfaVar.b(yt7.Q2);
            zfaVar.b(yt7.R2);
            zfaVar.b(2);
            zfaVar.b(yt7.a0);
            zfaVar.b(yt7.N);
            zfaVar.b(yt7.J2);
            zfaVar.b(yt7.j0);
            zfaVar.b(yt7.h0);
            zfaVar.b(yt7.I);
            zfaVar.b(yt7.J);
            zfaVar.b(yt7.L);
            zfaVar.b(yt7.R0);
            zfaVar.b(yt7.u0);
            zfaVar.b(yt7.v5);
            zfaVar.b(yt7.U0);
            zfaVar.b(yt7.V1);
            zfaVar.b(yt7.g5);
            zfaVar.b(yt7.L2);
            zfaVar.b(yt7.f0);
            zfaVar.b(yt7.u1);
            zfaVar.b(yt7.d5);
            zfaVar.b(yt7.e5);
            zfaVar.b(yt7.M);
            zfaVar.b(yt7.r5);
            zfaVar.b(yt7.k5);
            this.L3.e(yt7.p0);
        }
        zfa zfaVar2 = this.L3;
        zfaVar2.b(yt7.v);
        zfaVar2.b(yt7.X4);
        zfaVar2.b(yt7.f5);
        zfaVar2.b(yt7.V);
        zfaVar2.b(yt7.Q4);
        zfaVar2.b(yt7.y5);
        zfaVar2.b(yt7.A5);
        zfaVar2.b(yt7.c3);
        zfaVar2.b(yt7.g3);
        zfaVar2.b(yt7.l5);
        zfaVar2.b(yt7.B3);
        zfaVar2.b(yt7.D3);
        zfaVar2.b(yt7.X5);
        zfaVar2.b(yt7.Y5);
        zfaVar2.b(yt7.T3);
        zfaVar2.b(yt7.U3);
        if (this.T0 == 0) {
            this.L3.b(yt7.E5);
            this.L3.b(yt7.R1);
        }
        x4(getAccountInstance());
        vdb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new zcb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            hb3 hb3Var = this.X3;
            if (hb3Var.getParent() != null) {
                ((ViewGroup) hb3Var.getParent()).removeView(hb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            vdb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            p0a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        tk0 a = tk0.a(this.currentAccount);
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
                boolean z2 = j21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new nf(a, (byte) 3));
            }
        }
        if (this.X) {
            i = ul.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = ul.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        ul.r(this.T3);
        ul.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        zfa zfaVar = this.L3;
        if (zfaVar != null) {
            zfaVar.a();
            this.L3 = null;
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.f1();
        }
        zla zlaVar = this.I2;
        if (zlaVar != null) {
            zlaVar.j();
        }
        aj3 aj3Var = this.J2;
        if (aj3Var != null) {
            ul.r(aj3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = z15.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            fk3 fk3Var = this.D1;
            int i = 0;
            if (fk3Var != null && fk3Var.T0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    wl3[] wl3VarArr = this.f0;
                    if (i >= wl3VarArr.length) {
                        break;
                    }
                    wl3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    z31 z31Var = this.q3;
                    if (z31Var != null) {
                        z31Var.l();
                    }
                }
                el3 el3Var = this.D0;
                if (el3Var != null) {
                    el3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                z31 z31Var2 = this.q3;
                if (z31Var2 != null) {
                    z31Var2.l();
                }
            }
            el3 el3Var2 = this.D0;
            if (el3Var2 != null) {
                el3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ul.r(this.Q3);
        this.P3.A();
        z31 z31Var = this.T;
        if (z31Var != null) {
            z31Var.b();
            this.T = null;
        }
        pk3 pk3Var = this.H3;
        if (pk3Var != null) {
            pk3Var.r = true;
            wk3 wk3Var = pk3Var.a;
            if (wk3Var != null) {
                wk3Var.onPause();
            }
        }
        sy5 sy5Var = this.M0;
        if (sy5Var != null) {
            sy5Var.v();
        }
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.h1();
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
            wl3[] wl3VarArr = this.f0;
            if (i < wl3VarArr.length) {
                wl3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dc0 dc0Var;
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
                                xv7.n(this.currentAccount).Y();
                                break;
                            } else {
                                hv7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                rr5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                ul.e3(new gj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = qh7.f1().edit();
                                this.W1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.B0) {
                this.B0 = false;
                e5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (dc0Var = FilesMigrationService.e) != null) {
                dc0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        xl3 xl3Var;
        wl3 wl3Var;
        ck3 ck3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        j4a j4aVar;
        vb vbVar;
        super.onResume();
        w4();
        mk3 mk3Var = this.F0;
        char c = 0;
        if (mk3Var != null) {
            ArrayList arrayList = mk3Var.y;
            vdb vdbVar = mk3Var.s;
            vdbVar.k(vdbVar.g);
            vdbVar.k(vdbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = vdbVar.x(((qi3) arrayList.get(i)).c);
                if (x != null) {
                    vdbVar.Z(x);
                }
            }
        }
        pk3 pk3Var = this.H3;
        if (pk3Var != null) {
            pk3Var.r = false;
            wk3 wk3Var = pk3Var.a;
            if (wk3Var != null) {
                wk3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i2 >= wl3VarArr.length) {
                    break;
                }
                wl3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    wl3[] wl3VarArr2 = this.f0;
                    if (i3 >= wl3VarArr2.length) {
                        break;
                    }
                    wl3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        fk3 fk3Var = this.D1;
        if (fk3Var != null) {
            fk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        el3 el3Var = this.D0;
        if (el3Var != null && (j4aVar = el3Var.e0) != null) {
            j4aVar.f();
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
                if ((i4 <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                xl3Var = this;
                xw2 xw2Var = new xw2(xl3Var, z4, z2, z3, parentActivity);
                if (xl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                ul.f3(xw2Var, j);
            } else {
                xl3Var = this;
            }
        } else {
            xl3Var = this;
            if (!xl3Var.n2 && xl3Var.Y2 == 0 && xl3Var.a3 == 0 && bcf.b() && !bcf.a()) {
                if (xl3Var.getParentActivity() != null) {
                    if (!qh7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
                        int i5 = svb.L5;
                        alertDialog$Builder.l(2131624119, 72, xl3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, xl3Var.getResourceProvider());
                        String M0 = fg6.M0(2131746973, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = M0;
                        alertDialog$Builder.j(fg6.M0(2131746975, null), new cj3(xl3Var, (byte) 8));
                        alertDialog$Builder.g(fg6.M0(2131751730, null), new hc3((byte) 17));
                        xl3Var.showDialog(wdVar);
                    }
                } else {
                    return;
                }
            } else if (xl3Var.Y2 == 0 && xl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (xl3Var.getParentActivity() != null) {
                    if (!qh7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xl3Var.getParentActivity());
                        int i6 = svb.L5;
                        alertDialog$Builder2.l(2131624119, 72, xl3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, xl3Var.getResourceProvider());
                        String M02 = fg6.M0(2131746989, null);
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.U = M02;
                        alertDialog$Builder2.j(fg6.M0(2131746975, null), new cj3(xl3Var, (byte) 9));
                        alertDialog$Builder2.g(fg6.M0(2131751730, null), new hc3((byte) 18));
                        xl3Var.showDialog(wdVar2);
                    }
                } else {
                    return;
                }
            }
        }
        xl3Var.e5();
        if (xl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                wl3[] wl3VarArr3 = xl3Var.f0;
                if (i7 >= wl3VarArr3.length) {
                    break;
                }
                wl3 wl3Var2 = wl3VarArr3[i7];
                if (wl3Var2.s == 0 && wl3Var2.w == 2 && wl3Var2.c.K0() == 0 && xl3Var.x3()) {
                    xl3Var.f0[i7].c.g1(1, (int) xl3Var.O);
                }
                wl3[] wl3VarArr4 = xl3Var.f0;
                if (i7 == 0) {
                    wl3VarArr4[i7].d.getClass();
                } else {
                    wl3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        xl3Var.g5();
        xl3Var.setBulletinDelegate(new yy(xl3Var, (byte) 9));
        if (xl3Var.s3) {
            ul.X2(xl3Var.getParentActivity(), xl3Var.classGuid);
        }
        xl3Var.G5(0, false);
        xl3Var.w5(false, true);
        xl3Var.E5(false);
        xl3Var.M2();
        xl3Var.W2();
        if (xl3Var.A0 != null && (wl3Var = xl3Var.f0[0]) != null && (ck3Var = wl3Var.d) != null) {
            int i8 = ck3Var.h;
            if (i8 == 7 || i8 == 8) {
                wg7[] wg7VarArr = xl3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                wg7 wg7Var = wg7VarArr[c];
                if (wg7Var != null) {
                    xl3Var.A0.k(wg7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (fma.o() <= 0) {
            boolean z2 = j21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(svb.d6));
            G2();
            r5();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vb vbVar;
        xl3 xl3Var;
        pk3 pk3Var = this.H3;
        if (pk3Var != null && pk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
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
        if (!z && (xl3Var = this.Z2) != null) {
            xl3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        pk3 pk3Var = this.H3;
        if (pk3Var != null && pk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            vb vbVar = this.L0;
            if (vbVar != null && vbVar.getVisibility() == 0) {
                vb vbVar2 = this.L0;
                if (z) {
                    vbVar2.setAlpha(1.0f - f);
                } else {
                    vbVar2.setAlpha(f);
                }
            }
        }
        W2();
    }

    public final int p3() {
        if (this.L) {
            return ul.M(48.0f) + ul.M(81.0f);
        }
        return ul.M(48.0f);
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            z31 I = h41.b0(this).I(2131624034, fg6.M0(2131746533, null), fg6.M0(2131746532, null));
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
            getMessagesStorage().m2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = fg6.M0(2131746529, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131746530, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                showDialog(wdVar);
                return;
            }
            return;
        }
        gu2.u(null, 2131743476, h41.b0(this), 2131624012, 36);
    }

    public final void p5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.p5(boolean):void");
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            V4(true);
            return;
        }
        this.g4 = null;
        this.f4 = false;
        V4(false);
        Z4(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                wl3[] wl3VarArr = this.f0;
                if (i >= wl3VarArr.length) {
                    break;
                }
                wl3VarArr[i].d.getClass();
                i++;
            }
        }
        uk5 uk5Var = this.q0;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = this.r0;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
        z31.e();
        return presentFragment;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            kl3 kl3Var = this.Y;
            in0 in0Var = this.b;
            kl3Var.setBlurredBackgroundVisibility(in0Var.e);
            float a = pte.a(in0Var.e);
            gf0 gf0Var = this.d3;
            if (gf0Var != null) {
                gf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                gf0 gf0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                gf0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float T1 = ul.T1(0.9f, 1.0f, a);
                this.w0.setScaleX(T1);
                this.w0.setScaleY(T1);
                this.w0.setAlpha(a);
                g61 g61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                g61Var.setVisibility(i2);
                this.x0.setAlpha(a);
                p02 p02Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                p02Var.setVisibility(i4);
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

    public final int q3() {
        if (this.L) {
            return ul.M(81.0f);
        }
        return 0;
    }

    public final void q4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new io0(this, Y1, tL_birthday2, (byte) 21), 1024);
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.q5():void");
    }

    public final wg7 r3(wl3 wl3Var) {
        char c;
        if (wl3Var != null) {
            int i = wl3Var.s;
            if (i == 7 || i == 8) {
                wg7[] wg7VarArr = getMessagesController().N;
                if (wl3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return wg7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void r4() {
        qh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        z31 K = h41.b0(this).K(2131623982, fg6.M0(2131753699, null), fg6.M0(2131745168, null), new vi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        j3a j3aVar;
        tl3 tl3Var;
        boolean z;
        int i;
        try {
            fk3 fk3Var = this.D1;
            if (fk3Var != null && fk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(svb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.y8));
            }
            ll3 ll3Var = this.A0;
            int i2 = 0;
            if (ll3Var != null && (ll3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = svb.vi;
                } else {
                    i = svb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(svb.Q8), false);
                    this.actionBar.P(getThemedColor(svb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(svb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    wl3[] wl3VarArr = this.f0;
                    if (i2 >= wl3VarArr.length) {
                        break;
                    }
                    wl3 wl3Var = wl3VarArr[i2];
                    if (wl3Var != null && (tl3Var = wl3Var.a) != null) {
                        tl3Var.setGlowColor(getThemedColor(svb.d6));
                    }
                    i2++;
                }
            }
            el3 el3Var = this.D0;
            if (el3Var != null && (j3aVar = el3Var.b0) != null) {
                j3aVar.setGlowColor(getThemedColor(svb.d6));
            }
            hk3 hk3Var = this.E1;
            if (hk3Var != null) {
                hk3Var.setScrimViewBackgroundColor(getThemedColor(svb.d6));
            }
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.i(getThemedColor(svb.uj));
            }
            uk5 uk5Var2 = this.r0;
            if (uk5Var2 != null) {
                uk5Var2.i(getThemedColor(svb.uj));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final float s3() {
        pk3 pk3Var = this.H3;
        if (pk3Var != null && pk3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void s4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        z31 G = h41.b0(this).G(2131624034, 4, fg6.M0(2131753316, null));
        G.j = 5000;
        G.j();
    }

    public final void s5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.s5(boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        mk3 mk3Var = this.F0;
        if (mk3Var != null) {
            if (this.H0 && !z) {
                mk3Var.setVisibility(0);
            } else {
                mk3Var.setVisibility(8);
            }
        }
        v5(true);
        q5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        return -ul.W1(this.b.e, ul.M(4.0f), ul.M(48.0f));
    }

    public final void t4() {
        qh7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    public final void t5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.t5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final vdb u3() {
        return getMessagesController().O1();
    }

    public final void u4() {
        String str;
        qh7 s1 = qh7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.w4(0L, str);
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.setTranslationY(f);
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.setTranslationY(f - ul.M(52.0f));
            uk5 uk5Var = this.q0;
            if (uk5Var != null) {
                uk5Var.setTranslationY(f - ul.M(52.0f));
            }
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
            ql3 ql3Var = (ql3) this.fragmentView;
            ql3Var.removeView(undoViewArr[0]);
            ql3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void v4() {
        qh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2;
        boolean z3 = this.n2;
        if ((!z3 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && ((!this.l2 || z3) && !this.a4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ct4 ct4Var = this.u0;
        if (ct4Var != null) {
            ct4Var.e(z2, z);
        }
        ct4 ct4Var2 = this.v0;
        if (ct4Var2 != null) {
            ct4Var2.e(z2, z);
        }
    }

    @Override
    public final void w() {
        R4(true, true);
    }

    public final wg7 w3() {
        wl3[] wl3VarArr = this.f0;
        if (wl3VarArr != null && wl3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (wg7) T0.get(i);
            }
        }
        return null;
    }

    public final void w4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.w4():void");
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            t7 t7Var = this.n0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((k97) getDownloadController().H.get(i2)).T0())) {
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
                c8 c8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748352;
                    } else {
                        i = 2131748351;
                    }
                } else {
                    i = 2131748350;
                }
                c8Var.setSubtext(fg6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final boolean x3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            qh7 messagesController = getMessagesController();
            messagesController.getClass();
            if (fma.l1 && messagesController.T.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void x5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = svb.v8;
            } else {
                i = svb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = svb.y8;
            aVar.L(qo2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(qo2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = svb.t8;
            } else {
                i2 = svb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(qo2.f(this.z1, themedColor2, getThemedColor(svb.z8)), false);
        }
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void y4(long j) {
        boolean z;
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j2);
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
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.C() || this.actionBar.D(null)) && H4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            U4(true, true);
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
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            qh7 messagesController = getMessagesController();
            gk7 messagesStorage = messagesController.getMessagesStorage();
            ue7 ue7Var = new ue7(messagesController, j2);
            ar3 ar3Var = messagesStorage.a;
            pg2 pg2Var = new pg2(messagesStorage, j2, ue7Var, (byte) 5);
            j2 = j2;
            ar3Var.b(pg2Var);
        }
        getMessagesController().w3(j2, 0L);
        qh7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        zla zlaVar;
        int i;
        fk3 fk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (fk3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            z5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750528;
                } else {
                    i = 2131745342;
                }
                String M0 = fg6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, n63.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.N0(false, false, false);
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
                    if (!this.c4 && (zlaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = fg6.M0(2131745102, null);
                        zlaVar.j();
                        zlaVar.G = M02;
                        ((tta) zlaVar.a[0].f).l(M02, false);
                        lx9 lx9Var = new lx9(zlaVar, (byte) 29);
                        zlaVar.H = lx9Var;
                        ul.f3(lx9Var, 1000L);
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
                        M1 = ai3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.H2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(fg6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(fg6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, n63.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            A3(arrayList.isEmpty());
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
            if (view instanceof sh3) {
                ((sh3) view).d0(false, true);
            } else if (view instanceof c29) {
                ((c29) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof sh3) {
            ((sh3) view).d0(true, true);
        } else if (view instanceof c29) {
            ((c29) view).x(true, true);
        }
        return true;
    }

    public final void z3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        je0 je0Var = this.g1;
        if (je0Var != null) {
            je0Var.c(true, 0.0f);
        }
        ll3 ll3Var = this.A0;
        if (ll3Var != null) {
            ll3Var.c(svb.K8, svb.I8, svb.J8, svb.L8, svb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-p3());
        int i2 = 0;
        while (true) {
            wl3[] wl3VarArr = this.f0;
            if (i2 >= wl3VarArr.length) {
                break;
            }
            wl3 wl3Var = wl3VarArr[i2];
            if (wl3Var != null) {
                wl3Var.a.N0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, ul.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new kj3(this, max, (byte) 1));
        this.x3.addListener(new yk3(this, max, (byte) 0));
        this.x3.setInterpolator(n63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                wg7 wg7Var = (wg7) arrayList.get(i3);
                vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, wg7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().y4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i4 = z2;
            while (true) {
                wl3[] wl3VarArr2 = this.f0;
                if (i4 >= wl3VarArr2.length) {
                    break;
                }
                wl3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = qh7.w5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        G5(196608 | i6, true);
    }

    public final boolean z4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl3.z4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void z5() {
        zla zlaVar = this.I2;
        if (zlaVar != null) {
            int i = this.currentAccount;
            zlaVar.h(i);
            zlaVar.d = uic.h(k5.a(i).a).e();
            ArrayList arrayList = zlaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            iy3 iy3Var = zlaVar.a[0];
            if (zlaVar.b == 1) {
                ((tta) iy3Var.e).l(zlaVar.c(iy3Var), false);
            }
        }
    }

    @Override
    public final void G() {
    }
}
