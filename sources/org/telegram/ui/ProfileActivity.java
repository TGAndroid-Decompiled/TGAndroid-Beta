package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Comparator$CC;
import j$.util.Comparator$EL;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements nt7, ll3, upa, as5, roa, pn6 {
    public static final RectF a7 = new RectF();
    public static final int b7 = pl.M(16.0f);
    public hvb A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public SpannableStringBuilder A5;
    public CharSequence A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public SpannableStringBuilder B5;
    public boolean B6;
    public lr5 C0;
    public lm6 C1;
    public int C2;
    public int C3;
    public int C4;
    public b61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public i71 D5;
    public float D6;
    public Drawable E;
    public int E0;
    public long E1;
    public TLRPC.EncryptedChat E2;
    public int E3;
    public int E4;
    public FrameLayout E5;
    public float E6;
    public Long F;
    public int F0;
    public float F1;
    public TLRPC.Chat F2;
    public int F3;
    public int F4;
    public b61 F5;
    public float F6;
    public cm G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public yy8 G6;
    public cm H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public fz8 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public ok5 I6;
    public d63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public int J6;
    public d63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public Boolean K6;
    public p0a L;
    public boolean L0;
    public boolean L1;
    public lr5 L2;
    public int L3;
    public boolean L4;
    public int L5;
    public TLRPC.TL_emojiStatusCollectible L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public mm0 M5;
    public int M6;
    public ny8 N;
    public boolean N0;
    public boolean N1;
    public dsb N2;
    public int N3;
    public int N4;
    public final vp8 N5;
    public boolean N6;
    public wx8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public iz8 O5;
    public int O6;
    public gab P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public usa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public int Q6;
    public tpa R;
    public usa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final g35 R6;
    public boolean S;
    public usa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final dn0 S5;
    public final jm0 S6;
    public p2b T;
    public usa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public hx8 T5;
    public ch0 T6;
    public fx8 U;
    public usa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public final Paint U6;
    public u89 V;
    public b8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public u89 W;
    public b8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public ok5 X;
    public b8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public Drawable X6;
    public k66 Y;
    public ImageView Y0;
    public g54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final ex8 Y5;
    public no2 Y6;
    public fu Z;
    public b8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public dx8 Z4;
    public View Z5;
    public final int[] Z6;
    public pw8 a;
    public rv8 a0;
    public y70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public td9 b;
    public fh7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public rw8 c;
    public l19 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public my8 d;
    public bz8 d0;
    public az8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public xy8 e;
    public mn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final cx8 e6;
    public ot1 f;
    public yw8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public float[] f6;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public float g6;
    public String h;
    public yf5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public float h6;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public String i5;
    public boolean i6;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public gy8 j6;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public float k6;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public rl3 l5;
    public final RectF l6;
    public e0c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public l02 m5;
    public float m6;
    public String n;
    public oz8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public ah7 n6;
    public zw8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public ey8 o5;
    public final SparseIntArray o6;
    public oy8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final ex8 p5;
    public int p6;
    public pc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final lx8 q5;
    public AnimatorSet q6;
    public ax8 r;
    public bs5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public x89 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public ux8 s5;
    public int s6;
    public e0c t0;
    public boolean t1;
    public rr0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public c19 u0;
    public int u1;
    public sp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public bx8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public boolean v6;
    public AnimatorSet w;
    public y09 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public x89 w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public lz8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public final int[] x6;
    public Drawable y;
    public final xw8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public cz8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, tpa tpaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new xw8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new lm6();
        this.M1 = true;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.R1 = 1.0f;
        this.Z1 = new HashMap();
        this.n2 = new float[]{0.0f, 1.0f};
        this.r2 = new Paint();
        this.C2 = -1;
        this.M2 = new Rect();
        this.U4 = new ArrayList();
        this.V4 = new ArrayList();
        this.W4 = (byte) 0;
        this.X4 = true;
        this.Y4 = true;
        this.c5 = 0;
        this.d5 = 0;
        this.e5 = 0;
        this.f5 = 0L;
        this.n5 = new HashSet();
        this.p5 = new ex8(this, (byte) 0);
        this.q5 = new lx8(this);
        this.N5 = new vp8(this, (byte) 2);
        this.R5 = 1.0f;
        this.S5 = new dn0(0, new sv8(this, (byte) 7), j63.h, 380L, true);
        this.Y5 = new ex8(this, (byte) 1);
        this.e6 = new cx8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.x6 = new int[3];
        this.y6 = -1.0f;
        g35 g35Var = new g35();
        this.R6 = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.S6 = jm0Var;
        this.U6 = new Paint();
        this.Z6 = new int[7];
        this.R = tpaVar;
        jm0Var.g = new gf9(0, false);
    }

    public static void F1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = a7;
            if (pqc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                sl0.b(new ks0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void M2(String str, StringBuilder sb) {
        String[] supportedTypes;
        ArrayList arrayList;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= supportedTypes.length) {
                            break;
                        } else if (supportedTypes[i2].equals(str)) {
                            if (codecInfoAt.isEncoder()) {
                                arrayList = arrayList3;
                            } else {
                                arrayList = arrayList2;
                            }
                            arrayList.add(Integer.valueOf(i));
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                sb.append("\n");
                sb.append(arrayList2.size());
                sb.append("+");
                sb.append(arrayList3.size());
                sb.append(" ");
                sb.append(str.substring(6));
                sb.append(" codecs:\n");
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(((Integer) arrayList2.get(i3)).intValue());
                    sb.append("{d} ");
                    sb.append(codecInfoAt2.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt2.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt2.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt2.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType.getMaxSupportedInstances());
                    sb.append(")");
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    if (i4 > 0 || !arrayList2.isEmpty()) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt3 = MediaCodecList.getCodecInfoAt(((Integer) arrayList3.get(i4)).intValue());
                    sb.append("{e} ");
                    sb.append(codecInfoAt3.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt3.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt3.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt3.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt3.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType2.getMaxSupportedInstances());
                    sb.append(")");
                }
                sb.append("\n");
            }
        } catch (Exception unused) {
        }
    }

    public static SpannableStringBuilder P1(String str, int i, hvb hvbVar) {
        int v0 = lvb.v0(i, hvbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        pi4 pi4Var = new pi4(9);
        pi4Var.w = str;
        if (pi4Var.c != null) {
            pi4Var.c = null;
            pi4Var.a();
        }
        pi4Var.f = v0;
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, 0, spannableStringBuilder.length(), 0);
        pi4[] pi4VarArr = (pi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pi4.class);
        if (pi4VarArr != null) {
            for (pi4 pi4Var2 : pi4VarArr) {
                pi4Var2.getClass();
                pi4Var2.f = lvb.v0(i, hvbVar);
                pi4Var2.r = i;
                pi4Var2.s = hvbVar;
                pi4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static ProfileActivity Q2(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void m3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        qd qdVar = new qd(3, null, activity);
        qdVar.j0 = false;
        qdVar.show();
        Utilities.e.b(new dw6(qdVar, z, activity, (byte) 16));
    }

    public static void p3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(b7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public static void u3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void v3(usa usaVar, boolean z, boolean z2) {
        int i;
        if (xq8.A(usaVar)) {
            usaVar.Y(z, z2);
        } else if (usaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            usaVar.setVisibility(i);
        }
    }

    public final int A1(int i, Boolean bool) {
        int i2;
        if (this.n6 != null) {
            int v0 = lvb.v0(lvb.s8, this.A0);
            int f = mo2.f(0.5f, this.n6.m(lvb.I.o()), this.n6.n(lvb.I.o()));
            if (!lvb.c1(v0)) {
                if (bool != null && !bool.booleanValue()) {
                    return lvb.a(-0.2f, 0.2f, lvb.p1(0.7f, f));
                }
                return f;
            }
            boolean o = lvb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = lvb.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return lvb.C(o, v0, f, i, i2);
        }
        return i;
    }

    public final void A2() {
        TLRPC.Document e;
        u31 h;
        if (this.K2 == null) {
            int i = 0;
            if (this.q1 && !getMessagesController().N3()) {
                ArrayList l = getMessagesController().j4.l(this.f1);
                if (l != null) {
                    TLRPC.TL_forumTopic tL_forumTopic = null;
                    while (tL_forumTopic == null) {
                        if (i < l.size()) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i);
                            if (tL_forumTopic2 != null && tL_forumTopic2.id == this.g1) {
                                tL_forumTopic = tL_forumTopic2;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                    long j = tL_forumTopic.icon_emoji_id;
                    if (j != 0 && (e = em.e(this.currentAccount, j)) != null && (h = c41.b0(this).h(e, 1, new xv8(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (T1()) {
            } else {
                a3(false);
            }
        }
    }

    public final void A3(View view, float f) {
        boolean z;
        int i;
        if (this.p2) {
            if (this.q2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = pl.m;
                } else {
                    i = 0;
                }
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - X1()) + currentActionBarHeight + i, j63.h);
                return;
            }
            this.a.A0(0, view.getTop() - d2(), j63.h);
            return;
        }
        if (X1() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < d2() * 0.6f || f < -1000.0f) && this.Q1 > X1() * 0.6f)) {
                this.a.A0(0, (int) (this.Q1 - X1()), j63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < X1() * 0.6f) {
                this.a.A0(0, (int) this.Q1, j63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, j63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - d2(), j63.h);
        }
    }

    @Override
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.W5);
            ex8 ex8Var = this.Y5;
            ex8Var.getClass();
            ex8Var.a(aVar, valueOf);
            if (this.W5 <= 0.0f && this.l2 > 0.0f) {
                ot1 ot1Var = this.f;
                int i = -1;
                if (this.n6 != null) {
                    f = -1;
                } else {
                    f = mo2.f(this.l2, lvb.v0(lvb.mi, this.A0), -1);
                }
                ot1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 == null) {
                    i = mo2.f(this.l2, lvb.v0(lvb.v8, this.A0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void B2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize y;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                }
                getMessagesController().j4(X1, false, false);
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = ze4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = ze4.y(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.J2 != null) {
                ze4.H(this.currentAccount);
                File L = ze4.L(x, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = io9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                kr5.z().P(k, io9.k(sb2, x.location.local_id, "@50_50"), lr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                ze4.H(this.currentAccount);
                new File(str).renameTo(ze4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                ze4.H(this.currentAccount);
                File L2 = ze4.L(x2, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().m2(Y1, false);
            }
        }
        if (!pl.Q1() && !this.o2 && this.f0.getImageReceiver().E() && !pl.C1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        zw8 zw8Var = this.o0;
        zw8Var.I0 = true;
        zw8Var.L0 = this.L2;
        zw8Var.r1 = null;
        zw8Var.s1 = null;
        zw8Var.setCreateThumbFromParent(false);
        e4(true);
        C3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(kh7.u5));
        getNotificationCenter().k(rt7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void B3() {
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        iz8 iz8Var = new iz8(this.glassEngine, baseSimpleGlass);
        this.O5 = iz8Var;
        az8 az8Var = this.d1;
        if (az8Var != null) {
            int i = az8Var.I;
            boolean z = az8Var.c;
            if (iz8Var.i != i || iz8Var.j != z) {
                iz8Var.i = i;
                iz8Var.j = z;
                iz8Var.a();
            }
        }
        this.O5.b(this.P5);
        rv8 rv8Var = this.a0;
        if (rv8Var != null) {
            rv8Var.setGlassFactory(this.O5.c);
        }
        l19 l19Var = this.c0;
        if (l19Var != null) {
            l19Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        nsa nsaVar = this.simpleActionBar;
        iz8 iz8Var2 = this.O5;
        jm0 jm0Var = iz8Var2.e;
        i35 i35Var = iz8Var2.f;
        nsaVar.B0 = jm0Var;
        nsaVar.C0 = i35Var;
        nsaVar.setBackground(null);
        this.M5 = x1e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        W3();
        baseSimpleGlass.o = this.T6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new et1(this, (byte) 5));
        this.O.f(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        ux8 ux8Var = this.s5;
        ux8Var.addView(this.H5, ux8Var.indexOfChild(this.Z), j0f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new ha6(this, (byte) 22));
        z1();
        T3();
    }

    public final void C1() {
        int i;
        int i2;
        if (this.f6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                int i3 = 0;
                if (this.actionBar.getOccupyStatusBar()) {
                    i = pl.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - pl.M(21.0f));
                this.c2 = pl.T1(0.42f, this.f6[0], l);
                this.a2 = pl.T1(this.k6, this.f6[1], l);
                this.b2 = pl.T1(translationY, this.f6[2], l);
                this.d2 = pl.T1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                p2b p2bVar = this.T;
                if (p2bVar != null) {
                    p2bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                bx8 bx8Var = this.v0;
                if (bx8Var != null) {
                    bx8Var.invalidate();
                }
                y09 y09Var = this.w0;
                if (y09Var != null) {
                    y09Var.e = pl.T1(0.0f, this.f6[4], f);
                    this.w0.f = pl.T1(0.0f, this.f6[5], l);
                    y09 y09Var2 = this.w0;
                    y09Var2.h = true;
                    y09Var2.invalidate();
                }
                yy8 yy8Var = this.G6;
                if (yy8Var != null) {
                    yy8Var.setAlpha((int) pl.T1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * pl.M(42.0f)) - pl.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                float T1 = pl.T1(j2(0), this.f6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = pl.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (pl.p * 21.0f)))) + pl.M(1.3f);
                float O = pl.O(22.7f) + floor;
                this.f2 = pl.T1(floor, this.f6[8], l);
                this.h2 = pl.T1(O, this.f6[9], l);
                float M2 = (this.k6 - pl.M(109.0f)) + pl.M(48.0f);
                float T12 = pl.T1(k2(M2, 0, this.f), this.f6[12], l);
                float T13 = pl.T1(k2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(T12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + T13);
                this.r.setTranslationY(this.h2);
                this.e2 = T12;
                this.g2 = T13;
                this.f.setScaleX(T1);
                this.f.setScaleY(T1);
                float T14 = pl.T1(j2(1), 1.0f, l);
                this.r.setScaleX(T14);
                this.r.setScaleY(T14);
                K3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = pl.m;
                }
                Q3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                P2((int) this.f6[10], l, true);
                rv8 rv8Var = this.a0;
                if (rv8Var != null) {
                    rv8Var.setAlpha(pl.T1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final void C2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(lr5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                f4();
                my8 my8Var = this.d;
                if (my8Var != null) {
                    my8Var.f();
                }
                O2(true);
            }
            zw8 zw8Var = this.o0;
            lr5 e = lr5.e(this.K2);
            this.L2 = e;
            zw8Var.A(e, lr5.e(this.J2));
            C3(true, false);
        } else if (this.J2 == null) {
            return;
        } else {
            TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tL_photos_uploadProfilePhoto.file = inputFile;
                tL_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_photos_uploadProfilePhoto.video = inputFile2;
                int i = tL_photos_uploadProfilePhoto.flags;
                tL_photos_uploadProfilePhoto.video_start_ts = d;
                tL_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tL_photos_uploadProfilePhoto.flags |= 16;
            }
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new cq7(this, str, (byte) 14));
        }
        this.actionBar.w().requestLayout();
    }

    public final void C3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g0 = animatorSet2;
            yf5 yf5Var = this.h0;
            if (z) {
                yf5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(yf5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new nx8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        yf5 yf5Var2 = this.h0;
        if (z) {
            yf5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        yf5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final float D1() {
        return Utilities.l((this.Q1 - X1()) / e2());
    }

    public final void D2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            u31 Q = c41.b0(this).Q(2131623990, 36, ag6.M0(2131746532, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = userFull.flags2;
        if (tL_birthday == null) {
            userFull.flags2 = i & (-33);
        } else {
            userFull.flags2 = i | 32;
        }
        userFull.birthday = tL_birthday;
        getMessagesStorage().m2(userFull, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ag6.M0(2131746528, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131746529, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                showDialog(qdVar);
                return;
            }
            return;
        }
        zt2.u(null, 2131743475, c41.b0(this), 2131624012, 36);
    }

    public final void D3() {
        boolean z;
        ly0 ly0Var;
        yx0 yx0Var;
        int i;
        int v0;
        byte b;
        long j;
        Object[] objArr;
        final byte b2;
        float f;
        float f2;
        float f3;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull != null && userFull.stars_rating != null) {
            byte b3 = 0;
            ly0 i2 = xq8.i(getParentActivity(), false, 1, null);
            yx0 yx0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != nic.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-pl.M(14.0f));
            linearLayout.addView(limitPreviewView, j0f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, j0f.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                ya6[] ya6VarArr = new ya6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    a31 a31Var = new a31(parentActivity, null, (byte) 6);
                    ya6VarArr[i4] = a31Var;
                    a31Var.setGravity(17);
                    ya6VarArr[i4].setTextSize(1, 12.0f);
                    jwb.X(ya6VarArr[i4], lvb.y6, null);
                    jwb.G(ya6VarArr[i4], lvb.Xc, null);
                    frameLayout.addView(ya6VarArr[i4], j0f.e(-1, -1, 119));
                    ya6 ya6Var = ya6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ya6Var.setAlpha(f);
                    ya6 ya6Var2 = ya6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    ya6Var2.setScaleX(f2);
                    ya6 ya6Var3 = ya6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    ya6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final wm7 wm7Var = new wm7(ya6VarArr, (byte) 19);
                if (a() == nic.h(this.currentAccount).e()) {
                    b = 1;
                } else {
                    b = b5;
                }
                long j2 = userFull.stars_rating.stars;
                TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
                byte b6 = b;
                if (tl_starsRating != null) {
                    j = tl_starsRating.stars - j2;
                } else {
                    j = 0;
                }
                long j3 = (-j2) - j;
                int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
                long j4 = userFull.stars_my_pending_rating.stars;
                long j5 = userFull.stars_rating.stars;
                long j6 = j4 - j5;
                if ((j5 < 0 && b6 == 0) || (b6 != 0 && j3 > 0)) {
                    objArr = ya6VarArr;
                    ly0Var = i2;
                    jwb.X(ya6VarArr[b5], lvb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(pl.U2(ag6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        CheckBox checkBox = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = uh3.k(nic.t0, a());
                        checkBox.setText(pl.U2(ag6.a0(null, null, 2131744770, objArr2)));
                    }
                    yx0Var = yx0Var2;
                    b2 = b5;
                } else {
                    ly0Var = i2;
                    objArr = ya6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = ag6.H(',', "StarRatingFuture", max);
                    String H2 = ag6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    yx0Var = yx0Var2;
                    spannableStringBuilder.append((CharSequence) pl.F2(pl.P2(ag6.M0(2131744784, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b8 = b5;
                            wm7 wm7Var2 = wm7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b8) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    wm7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    wm7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b8 = b2;
                            wm7 wm7Var2 = wm7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b8) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    wm7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    wm7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = ag6.H(',', "StarRatingFuturePreview1", max);
                String H4 = ag6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) pl.F2(pl.P2(ag6.M0(2131744783, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b8 = b5;
                        wm7 wm7Var2 = wm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                wm7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                wm7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b8 = b2;
                        wm7 wm7Var2 = wm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                wm7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                wm7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                ly0Var = i2;
                yx0Var = yx0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(pl.o());
            textView.setGravity(17);
            textView.setText(ag6.M0(2131744765, null));
            textView.setTextSize(1, 20.0f);
            int i7 = lvb.G6;
            jwb.X(textView, i7, this.A0);
            linearLayout.addView(textView, j0f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == nic.h(this.currentAccount).e()) {
                textView2.setText(pl.U2(ag6.M0(2131744766, null)));
                i = 1;
            } else {
                i = 1;
                io9.q(null, null, 2131744796, new Object[]{uh3.k(nic.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            jwb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, j0f.t(-1, -2, 17, 20, 0, 20, 12));
            nr8 nr8Var = new nr8(parentActivity, this.A0);
            nr8Var.a.l(ag6.M0(2131744764, null), false);
            String M0 = ag6.M0(2131744799, null);
            int i8 = lvb.Fi;
            nr8Var.b.setText(ag6.V(null, null, 2131744795, P1(M0, i8, this.A0)));
            nr8Var.d.setVisibility(8);
            ImageView imageView = nr8Var.c;
            imageView.setImageResource(2131231834);
            hvb hvbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            jwb.s(imageView, i7, hvbVar, mode);
            linearLayout.addView(nr8Var, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            nr8 nr8Var2 = new nr8(parentActivity, this.A0);
            nr8Var2.a.l(ag6.M0(2131744763, null), false);
            nr8Var2.b.setText(ag6.V(null, null, 2131744794, P1(ag6.M0(2131744799, null), i8, this.A0)));
            nr8Var2.d.setVisibility(8);
            ImageView imageView2 = nr8Var2.c;
            imageView2.setImageResource(2131231898);
            jwb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(nr8Var2, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            nr8 nr8Var3 = new nr8(parentActivity, this.A0);
            nr8Var3.a.l(ag6.M0(2131744762, null), false);
            String M02 = ag6.M0(2131744797, null);
            if (lvb.I.o()) {
                v0 = mo2.f(0.25f, lvb.v0(lvb.m6, this.A0), -16777216);
            } else {
                v0 = lvb.v0(lvb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            pi4 pi4Var = new pi4(9);
            pi4Var.w = M02;
            if (pi4Var.c != null) {
                pi4Var.c = null;
                pi4Var.a();
            }
            pi4Var.f = v0;
            pi4Var.n = false;
            spannableStringBuilder3.setSpan(pi4Var, 0, spannableStringBuilder3.length(), 0);
            nr8Var3.b.setText(ag6.V(null, null, 2131744793, spannableStringBuilder3));
            nr8Var3.d.setVisibility(8);
            ImageView imageView3 = nr8Var3.c;
            imageView3.setImageResource(2131231882);
            jwb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(nr8Var3, j0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            b61 b61Var = new b61(this.A0, parentActivity, true);
            b61Var.setOnClickListener(new wz(yx0Var, (byte) 1));
            b61Var.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
            linearLayout.addView(b61Var, j0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            ly0 ly0Var2 = ly0Var;
            ly0Var2.N = linearLayout;
            ly0Var2.show();
        }
    }

    public final void E1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - pl.M(21.0f));
        this.c2 = 1.38f;
        float f = 0.0f;
        this.d2 = 0.0f;
        W1();
        h3();
        P2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        float measuredWidth = this.a.getMeasuredWidth() / 2.0f;
        int i3 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
        if (!this.v5) {
            i2 = this.r.getPaddingLeft();
        }
        this.g2 = measuredWidth - ((this.r.getExactWidth() * 0.5f) + (i3 + i2));
        if (!this.v5) {
            f = this.r.getPaddingLeft();
        }
        this.D6 = f;
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final boolean E2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        kh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (ne2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = q06.p1;
        q06.z0(parentActivity, this, c41.b0(this), z2);
        if (!z || this.P4 != -1) {
            f4();
            my8 my8Var = this.d;
            if (my8Var != null) {
                my8Var.f();
            }
        }
        if (eVar instanceof bw1) {
            ((bw1) eVar).Xb(false, true);
        }
        return false;
    }

    public final void E3() {
        int i;
        int i2;
        Long l;
        if (this.T5 != null) {
            return;
        }
        w7a[] w7aVarArr = new w7a[1];
        Rect rect = pl.Q;
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            Drawable rightDrawable = ot1Var.getRightDrawable();
            ot1 ot1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ot1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ot1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        if (this.f.getScaleX() < 1.5f) {
            i = 16;
        } else {
            i = 32;
        }
        int i3 = i;
        int M = (-(this.Z.getHeight() - rect.centerY())) - pl.M(i3);
        Point point = pl.q;
        int min = (int) Math.min(pl.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = p1f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        gx8 gx8Var = new gx8(this, this, parentActivity, valueOf, i2, this.A0, i3, w7aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            gx8Var.setExpireDateHint(uh3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            gx8Var.setSelected(l2);
        } else {
            cm cmVar = this.G;
            if (cmVar != null) {
                Drawable drawable = cmVar.f[0];
                if (drawable instanceof em) {
                    l = Long.valueOf(((em) drawable).h());
                    gx8Var.setSelected(l);
                }
            }
            l = null;
            gx8Var.setSelected(l);
        }
        gx8Var.setSaveState(3);
        gx8Var.y(this.G, this.f);
        hx8 hx8Var = new hx8(this, gx8Var);
        this.T5 = hx8Var;
        w7aVarArr[0] = hx8Var;
        int[] iArr = new int[2];
        ot1 ot1Var3 = this.f;
        if (ot1Var3 != null) {
            ot1Var3.getLocationOnScreen(iArr);
        }
        w7aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        w7aVarArr[0].a();
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F2(TLRPC.User user, String str, boolean z, boolean z2) {
        crb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void F3() {
        int i = 0;
        this.O.L0.setReordering(false);
        wx8 wx8Var = this.O;
        zna znaVar = wx8Var.L0;
        if (wx8Var.y1 != null && znaVar != null) {
            boolean p0 = wx8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = znaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = bqa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(pl.M(69.0f)).setDuration(180L).setInterpolator(j63.h).withEndAction(new ha6(this, (byte) 17)).start();
        c41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void G1() {
        ue9 ue9Var;
        View view;
        int top;
        int i;
        int i2;
        float a;
        boolean z;
        if (this.a.getVisibility() == 0) {
            if (this.Q) {
                this.O.setVisibleHeight(this.a.getMeasuredHeight() - this.O.getTop());
            }
            if (this.a.getChildCount() > 0 && !this.G1) {
                boolean z2 = false;
                int i3 = 0;
                while (true) {
                    ue9Var = null;
                    if (i3 < this.a.getChildCount()) {
                        if (RecyclerView.S(this.a.getChildAt(i3)) == 0) {
                            view = this.a.getChildAt(i3);
                            break;
                        }
                        i3++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null) {
                    pw8 pw8Var = this.a;
                    View G = pw8Var.G(view);
                    if (G != null) {
                        ue9Var = pw8Var.U(G);
                    }
                    ue9Var = (dd9) ue9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (ue9Var != null) {
                    i = ue9Var.b();
                } else {
                    i = -1;
                }
                if (top >= 0 && i == 0) {
                    i2 = top;
                } else {
                    i2 = 0;
                }
                float f = 1.0f;
                if (view == null) {
                    a = 1.0f;
                } else {
                    a = p1f.a((-top) / pl.M(12.0f), 0.0f, 1.0f);
                }
                if (this.R5 != a) {
                    this.R5 = a;
                    V3();
                }
                if (this.r0 == null && this.actionBar.o0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.N4;
                if (i4 != -1 && !z) {
                    dd9 dd9Var = (dd9) this.a.L(i4);
                    if (dd9Var != null && dd9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.X5 != z) {
                    this.X5 = z;
                    H1();
                    AnimatorSet animatorSet = this.U5;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.V5;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    X3(true);
                    d4();
                    i4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.Y5, f));
                    this.O.L0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                    }
                    if (this.v0 != null || this.w0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new fw8(this, (byte) 1));
                        arrayList.add(ofFloat);
                    }
                    J1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.U5 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.U5.setInterpolator(j63.f);
                    this.U5.addListener(new cx8(this, (byte) 1));
                    this.U5.setDuration(150L);
                    this.U5.start();
                    rt7.e().k(rt7.w4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.Q1 != f2 && !this.H1) {
                    this.Q1 = f2;
                    this.d1.invalidate();
                    if (this.J1 != 0) {
                        if (this.Q1 > X1()) {
                            z2 = true;
                        }
                        this.M1 = z2;
                    }
                    O2(true);
                }
            }
        }
    }

    public final void G2() {
        kh7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void G3() {
        int v0;
        int v02;
        if (!this.q2) {
            ax8 ax8Var = this.r;
            if (ax8Var != null) {
                Object tag = ax8Var.getTag();
                boolean z = tag instanceof Integer;
                ax8 ax8Var2 = this.r;
                if (z) {
                    ax8Var2.setTextColor(A1(lvb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    ax8Var2.setTextColor(A1(lvb.v0(lvb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = lvb.v0(lvb.gd, this.A0);
                }
                drawable.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            }
            p0a p0aVar = this.L;
            if (p0aVar != null) {
                p0aVar.b(lvb.v0(lvb.h8, this.A0));
            }
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(lvb.v0(lvb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.n6 == null) {
                    i = lvb.v0(lvb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 != null) {
                    v0 = 553648127;
                } else {
                    v0 = lvb.v0(lvb.f8, this.A0);
                }
                aVar2.K(v0, false);
            }
        }
        M3();
        m4();
    }

    public final void H1() {
        int i;
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            if (!this.X5 && this.W5 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            wx8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void H2(TLRPC.User user) {
        int i;
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                f4();
                this.d.f();
            } else {
                Z3(false, false);
            }
        }
        if (this.N4 == -1) {
            if (!this.o2 && !pl.Q1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = pl.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    my8 my8Var = this.d;
                    if (i3 >= my8Var.e.O2) {
                        break;
                    }
                    ue9 a = my8Var.a(null, my8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((d2() + i4) + i2));
                pw8 pw8Var = this.a;
                pw8Var.setPadding(0, pw8Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, d2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                o3(1.0f);
                this.Q1 = d2();
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void H3() {
        int i;
        float f;
        k66 k66Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            rv8 rv8Var = this.a0;
            boolean z = this.G1;
            rv8Var.e = z;
            if (z && this.J1 == 2 && (k66Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * k66Var.getHeight());
                this.a0.setAlpha(this.T1);
                rv8 rv8Var2 = this.a0;
                rv8Var2.x = pl.M(74.0f);
                rv8Var2.setTranslationY(this.a.getMeasuredWidth());
                rv8Var2.invalidate();
            } else {
                rv8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - pl.M(f);
                float min = Math.min(pl.M(74.0f), M - f2);
                rv8 rv8Var3 = this.a0;
                rv8Var3.x = min;
                rv8Var3.setTranslationY(M - min);
                rv8Var3.invalidate();
            }
            ImageView imageView = this.P0;
            if (imageView != null && imageView.getTag() != null) {
                this.a0.getClass();
                if (this.P0.getVisibility() == 0) {
                    this.P0.setVisibility(8);
                }
                if (this.P0.getTag() instanceof s7) {
                    ((s7) this.P0.getTag()).setAlpha(1.0f);
                }
            }
        }
    }

    @Override
    public final void I(float f) {
        yf5 yf5Var = this.h0;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void I1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.y6 = 0.0f;
        } else if (b == 2 && (!this.r5 || this.G1)) {
            ax8 ax8Var = this.r;
            if (ax8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = ax8Var.getAlpha();
            }
            this.y6 = alpha;
        } else {
            int i = (this.e1 > nic.h(this.currentAccount).n ? 1 : (this.e1 == nic.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.y6 = (1.0f - f3) * f2;
            } else {
                this.y6 = f2 * f3;
            }
        }
        if (this.e1 == nic.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = pl.M(28.0f) * this.y6;
            ax8 ax8Var2 = this.r;
            if (ax8Var2 != null) {
                ax8Var2.setTranslationX(g2(this.C6, this.E6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.y6;
        }
        yy8 yy8Var = this.G6;
        if (yy8Var != null) {
            yy8Var.e = 1.0f - f;
            yy8Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.B6 = z2;
        d4();
    }

    public final void I2(ValueAnimator valueAnimator, float f, boolean z) {
        int i;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.V1 = floatValue;
        float f2 = (floatValue - 0.5f) / 0.5f;
        float f3 = (0.5f - floatValue) / 0.5f;
        float f4 = 0.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f5 = -f;
        this.U1 = (int) ((1.0f - floatValue) * f5);
        this.b.setTranslationY(floatValue * f);
        this.P.setTranslationY(f * this.V1);
        this.a.setTranslationY((1.0f - this.V1) * f5);
        this.a.setScaleX(1.0f - ((1.0f - this.V1) * 0.01f));
        this.a.setScaleY(1.0f - ((1.0f - this.V1) * 0.01f));
        this.a.setAlpha(this.V1);
        boolean z2 = true;
        O2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        ax8 ax8Var = this.r;
        if (!this.X5) {
            f4 = f2;
        }
        ax8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            usa usaVar = this.U0;
            if (usaVar.G.getWidth() != 0 && !usaVar.e.isFocused()) {
                usaVar.e.requestFocus();
                pl.G3(usaVar.e);
            }
        }
        FrameLayout searchContainer = this.U0.getSearchContainer();
        int i2 = 8;
        if (this.V1 < 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        searchContainer.setVisibility(i);
        if (this.V1 > 0.5f) {
            i2 = 0;
        }
        usa usaVar2 = this.T0;
        if (usaVar2 != null) {
            usaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.F(z2);
        usa usaVar3 = this.T0;
        if (usaVar3 != null) {
            usaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void I3() {
        int i;
        if (this.Z0 != null && this.a1 != null) {
            TLRPC.UserFull userFull = this.w2;
            if (userFull == null && this.v2 == null) {
                i = 0;
            } else if (userFull != null) {
                i = userFull.ttl_period;
            } else {
                i = this.v2.ttl_period;
            }
            this.t0.b(i);
            this.a1.u(i);
        }
    }

    public final void J1() {
        boolean z;
        p2b p2bVar = this.T;
        if (p2bVar != null) {
            if (!this.X5 && this.d6) {
                z = true;
            } else {
                z = false;
            }
            p2bVar.setVisibility(z);
        }
    }

    public final void J2() {
        ia7.b(getParentActivity(), this.currentAccount, a(), true, null, new ha6(this, (byte) 24), this.A0);
    }

    public final void J3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            wx8 wx8Var = this.O;
            if (wx8Var != null && wx8Var.isAttachedToWindow()) {
                M = pl.M(232.0f) - (this.a.getMeasuredHeight() - this.O.getY());
            } else {
                M = pl.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            dn0 dn0Var = this.S5;
            dn0Var.a(z, true);
            float f = dn0Var.e;
            this.y5.setTranslationY(pl.W1(f, pl.M(60.0f), 0));
            this.y5.setAlpha(f);
            FrameLayout frameLayout = this.y5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            u31 u31Var = u31.x;
            if (u31Var != null) {
                u31Var.l();
            }
        }
    }

    @Override
    public final void K() {
        k3(false);
    }

    public final void K1(int i) {
        boolean x0 = bqa.x0(this.O.getClosestTab());
        if (i == this.M6 && x0 == this.N6) {
            return;
        }
        this.M6 = i;
        this.N6 = x0;
        if (x0) {
            b61[] b61VarArr = this.C5;
            if (i > 0) {
                b61VarArr[0].i(ag6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                b61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && kh7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(ag6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void K2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ot1 ot1Var) {
        lr5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            l11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        zr8 zr8Var = new zr8(this, this.currentAccount, user, null, null, this.A0);
        ot1Var.getLocationOnScreen(new int[2]);
        zr8Var.m2 = ot1Var.j0;
        zr8Var.n2 = ot1Var.k0;
        zr8Var.q2 = ot1Var.getScaleX();
        zr8Var.o2 = ot1Var.getLeft();
        zr8Var.p2 = ot1Var.getTop();
        zr8Var.r2 = ot1Var;
        Drawable rightDrawable = ot1Var.getRightDrawable();
        cm cmVar = this.G;
        if (rightDrawable == cmVar && cmVar != null) {
            Drawable drawable = cmVar.f[0];
            if (drawable instanceof em) {
                zr8Var.q2 *= 0.98f;
                TLRPC.Document document = ((em) drawable).e;
                if (document != null) {
                    bf0 bf0Var = new bf0(getParentActivity());
                    pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = lr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && e97.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = lr5.b(document);
                        str = "160_160";
                    }
                    lr5 lr5Var = b;
                    String str2 = str;
                    bf0Var.setLayerNum(7);
                    bf0Var.setRoundRadius(pl.M(4.0f));
                    bf0Var.k(lr5Var, str2, lr5.c(x, document), "140_140", d, document);
                    if (((em) this.G.f[0]).c()) {
                        bf0Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        zr8Var.t2 = e97.j1(document);
                    } else {
                        zr8Var.t2 = e97.j1(document);
                    }
                    zr8Var.s2 = bf0Var;
                    zr8Var.v2 = true;
                }
            }
        }
        showDialog(zr8Var);
    }

    public final void K3() {
        boolean z;
        ok5 ok5Var = this.I6;
        if (ok5Var != null) {
            float f = 0.0f;
            ok5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ok5Var.getPaddingLeft()));
            float U1 = pl.U1(this.m2, this.n2);
            ok5 ok5Var2 = this.I6;
            ok5Var2.setTranslationY(((this.f.getY() + (-ok5Var2.getPaddingBottom())) - pl.M(24.0f)) + pl.W1(U1, pl.M(6.0f), -pl.M(12.0f)));
            this.I6.i(mo2.f(U1, this.J6, 1342177280));
            if (this.Q1 >= pl.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.K6;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.I6.animate();
            this.K6 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            xq8.t(animate.alpha(f), j63.g, 200L);
        }
    }

    public final void L1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.L1(boolean):void");
    }

    public final void L2(boolean z) {
        boolean z2;
        boolean c0 = ne2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        rj.r(this, false, chat, null, false, z2, z, !c0, new sv8(this, (byte) 11));
    }

    public final void L3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231869);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231870);
            drawable.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.X6 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232177);
            drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new lb8(drawable, drawable2, pl.M(1.0f), -pl.M(1.0f)));
        }
    }

    public final void M1(Context context) {
        int i;
        this.a1 = new y70(context, this.T0.getPopupLayout().getSwipeBack(), new qj4(this, (byte) 29), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = lvb.v0(lvb.n6, this.A0);
            y70 y70Var = this.a1;
            ya6 ya6Var = (ya6) y70Var.e;
            if (ya6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ag6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pl.M2(ag6.M0(2131753832, null), v0, new f00(y70Var, (byte) 6)));
                ya6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            if (chatFull != null) {
                i = chatFull.ttl_period;
            } else {
                i = 0;
            }
        } else {
            i = userFull.ttl_period;
        }
        e0c a = e0c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, ag6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        I3();
    }

    public final void M3() {
        N3(this.m6);
    }

    public final void N1() {
        if (this.fragmentView != null && this.v6 && this.z2 != null && getParentActivity() != null) {
            fz8 fz8Var = this.H6;
            if (fz8Var != null) {
                fz8Var.b(this.z2);
                this.H6.invalidate();
                return;
            }
            fz8 fz8Var2 = new fz8(this, this.z2);
            this.H6 = fz8Var2;
            ((FrameLayout) this.fragmentView).addView(fz8Var2, j0f.e(-1, -1, 55));
        }
    }

    public final boolean N2() {
        if (getMessagesController().O1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void N3(float f) {
        int S0;
        ah7 ah7Var = this.n6;
        if (ah7Var != null) {
            S0 = mo2.f(0.25f, ah7Var.m(lvb.I.o()), -1);
        } else {
            S0 = pl.S0(this.W5, 1.0f, lvb.v0(lvb.qi, this.A0), lvb.v0(lvb.Fj, this.A0));
        }
        int f2 = mo2.f(f, S0, -1);
        int i = lvb.Fj;
        int f3 = mo2.f(Math.max(this.W5, this.G5), f2, lvb.v0(i, this.A0));
        cm cmVar = this.G;
        if (cmVar != null) {
            cmVar.k(Integer.valueOf(f3));
        }
        cm cmVar2 = this.H;
        if (cmVar2 != null) {
            cmVar2.k(Integer.valueOf(mo2.f(this.W5, mo2.f(f, S0, -1711276033), lvb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    public final void O1(Context context) {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            pl.D2(nsaVar);
        }
        mx8 mx8Var = new mx8(this, context, this.A0);
        this.simpleActionBar = mx8Var;
        mx8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wg0(this, (byte) 5));
        boolean z = this.J0;
        nsa nsaVar2 = this.simpleActionBar;
        if (z) {
            nsaVar2.setBackButtonImage(2131232509);
            this.simpleActionBar.setBackButtonContentDescription(ag6.M0(2131746174, null));
        } else {
            nsaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
        }
    }

    public final void O2(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float U1;
        bf0 currentItemView;
        float f4;
        float U12;
        int i3;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        FrameLayout.LayoutParams layoutParams;
        float f11;
        int i4;
        int i5;
        ot1 ot1Var;
        int v0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float D1 = D1();
        S3();
        pw8 pw8Var = this.a;
        if (pw8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pw8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        l4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            pw8 pw8Var2 = this.a;
            if (this.Q1 > d2() && this.Q1 < (X1() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            pw8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            C1();
            return;
        }
        int d2 = d2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (ne2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            l4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = pl.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (io9.u(D1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - pl.M(21.0f));
            if (!this.G1) {
                c19 c19Var = this.u0;
                if (c19Var != null) {
                    f12 = -pl.M(29.0f);
                    ct7 ct7Var = c19Var.n;
                    if (ct7Var != null && ct7Var.c) {
                        f12 = ct7Var.e.centerY();
                    }
                } else {
                    f12 = -pl.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = pl.m;
                } else {
                    i6 = 0;
                }
                this.b2 = pl.T1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - pl.M(21.0f)), D1);
            } else {
                this.b2 = translationY;
            }
            if (this.G1) {
                f = this.S1;
            } else {
                f = this.Q1;
            }
            float f13 = d2;
            if (f <= f13 && !this.q2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float x = wx6.x(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - e2(), 1.0f, 0.0f);
                this.i2 = x;
                f3 = 18.0f;
                this.c2 = (pl.T1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                bx8 bx8Var = this.v0;
                if (bx8Var != null) {
                    bx8Var.invalidate();
                }
                y09 y09Var = this.w0;
                if (y09Var != null) {
                    y09Var.invalidate();
                }
                float min = Math.min(pl.O(2000.0f), Math.max(pl.O(1100.0f), Math.abs(this.j2))) / pl.O(1100.0f);
                X1();
                boolean z3 = this.p2;
                int i8 = rt7.w4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean q2 = q2();
                            usa usaVar = this.T0;
                            if (!q2) {
                                usaVar.S(21);
                            } else {
                                usaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        usa usaVar2 = this.U0;
                        if (usaVar2 != null) {
                            usaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        rt7.e().k(i8, Boolean.TRUE);
                        X3(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = pl.U1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        bx8 bx8Var2 = this.v0;
                        if (bx8Var2 != null && !bx8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new xa4((byte) 1));
                            this.k2.setDuration((((1.0f - U12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(j63.j);
                            this.k2.setDuration(((1.0f - U12) * 250.0f) / min);
                        }
                        this.k2.addListener(new cx8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = pl.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - X1()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.g6 = this.f.getTranslationY();
                        this.h6 = this.r.getTranslationY();
                        this.k2.start();
                        this.o0.setAlpha(0.0f);
                        this.o0.setVisibility(0);
                        try {
                            this.Y.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                    ViewGroup.LayoutParams layoutParams3 = this.o0.getLayoutParams();
                    int i9 = layoutParams3.height;
                    layoutParams3.width = this.a.getMeasuredWidth();
                    float f14 = currentActionBarHeight + f;
                    int i10 = (int) f14;
                    layoutParams3.height = i10;
                    if (i9 != i10) {
                        this.o0.requestLayout();
                    }
                    if (!this.k2.isRunning()) {
                        if (this.G1 && this.J1 == 2) {
                            f4 = (-(1.0f - this.T1)) * pl.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(pl.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - X1()) - pl.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(g2(pl.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(h2((((f14 - X1()) - pl.O(10.0f)) - this.r.getBottom()) + f4));
                        K3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        rt7.e().k(i8, Boolean.TRUE);
                        X3(true);
                        usa usaVar3 = this.T0;
                        if (usaVar3 != null) {
                            usaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        usa usaVar4 = this.U0;
                        if (usaVar4 != null) {
                            usaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = pl.U1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(j63.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((U1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(lvb.v0(lvb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof ykc;
                            yw8 yw8Var = this.f0;
                            if (z5) {
                                yw8Var.b0 = false;
                            } else {
                                yw8Var.b0 = true;
                                yw8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new cx8(this, (byte) 5));
                        this.f0.setForegroundAlpha(1.0f);
                        this.Y.setVisibility(0);
                        this.o0.setAlpha(0.0f);
                        this.k2.start();
                        this.P1 = false;
                        try {
                            this.Y.performHapticFeedback(3, 1);
                        } catch (Exception unused2) {
                        }
                    }
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    W1();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        h3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(g2(this.g2, this.D6));
                        this.r.setTranslationY(h2(this.h2));
                        K3();
                    }
                }
            }
            boolean z6 = this.G1;
            if (z6 && this.J1 == 2) {
                float f15 = this.k6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = pl.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (pl.p * 21.0f));
                this.f.setPivotY(ot1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = pl.W1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                bx8 bx8Var3 = this.v0;
                if (bx8Var3 != null) {
                    bx8Var3.setExpandProgress(1.0f);
                }
                y09 y09Var2 = this.w0;
                if (y09Var2 != null) {
                    y09Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, this.T1));
                this.Y.setTranslationX(pl.T1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(pl.T1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - pl.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                yw8 yw8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                yw8Var2.I = f16;
                yw8Var2.J = f17;
                yw8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = lvb.v0(lvb.v8, this.A0);
                }
                aVar.L(mo2.f(this.T1, v0, -1), false);
                p0a p0aVar = this.L;
                if (p0aVar != null) {
                    p0aVar.b(mo2.f(this.T1, lvb.v0(lvb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.n6 == null) {
                        i11 = mo2.f(this.T1, lvb.v0(lvb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                d63 d63Var = this.J;
                if (d63Var != null) {
                    d63Var.a(this.T1);
                    this.f.invalidate();
                }
                d63 d63Var2 = this.K;
                if (d63Var2 != null) {
                    d63Var2.a(this.T1);
                    this.f.invalidate();
                }
                N3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) pl.T1(pl.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) pl.T1(pl.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                K3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = pl.W1(D1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    c19 c19Var2 = this.u0;
                    if (c19Var2 != null) {
                        f5 = c19Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = pl.T1(f5, 96.0f, D1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - D1;
                }
                rv8 rv8Var = this.a0;
                if (rv8Var != null) {
                    if (this.G1) {
                        rv8Var.setAlpha(this.T1);
                    } else {
                        rv8Var.setAlpha(f6);
                    }
                }
                bx8 bx8Var4 = this.v0;
                if (bx8Var4 != null) {
                    bx8Var4.invalidate();
                }
                y09 y09Var3 = this.w0;
                if (y09Var3 != null) {
                    y09Var3.h = this.G1;
                    float l = Utilities.l((D1 - 0.3f) / 0.7f);
                    if (y09Var3.f != l) {
                        y09Var3.f = l;
                        y09Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = pl.T1(j2(0), 1.12f, D1);
                } else {
                    f7 = (0.12f * D1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    cx8 cx8Var = this.e6;
                    valueAnimator4.removeListener(cx8Var);
                    this.k2.addListener(cx8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    W1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M = (((this.c2 * 100.0f) / 42.0f) * pl.M(42.0f)) - pl.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + M);
                    this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + M);
                    this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                    this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + M);
                    this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                    this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                    this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                    this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = pl.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight());
                if (this.G1) {
                    f8 = this.T1;
                } else {
                    f8 = D1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = tg4.A(1.0f, this.T1, 0.0f, (pl.M(7.0f) * D1) + pl.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(pl.p * 11.0f)) * D1) + f18 + pl.M(24.0f);
                if (this.G1) {
                    f9 = (this.k6 - pl.M(109.0f)) + pl.M(48.0f);
                } else {
                    f9 = -pl.O(46.0f);
                }
                yy8 yy8Var = this.G6;
                if (yy8Var != null) {
                    yy8Var.setAlpha((int) (255.0f * D1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = pl.T1(j2(1), 1.0f, D1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                P2(0, D1, false);
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f19 = measuredWidth2 / f2;
                float min2 = f19 - (((Math.min(this.f.getExactWidth(), layoutParams5.width) * f7) * 0.5f) + layoutParams5.leftMargin);
                float f20 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                if (!this.v5 && this.r.getExactWidth() <= (f20 - this.r.getPaddingLeft()) - this.r.getPaddingRight()) {
                    f11 = this.r.getPaddingLeft();
                } else {
                    f11 = 0.0f;
                }
                float min3 = f19 - ((Math.min(this.r.getExactWidth(), f20) * 0.5f) + (layoutParams.leftMargin + f11));
                this.e2 = min2;
                this.g2 = min3;
                this.D6 = f11;
                if (this.G1) {
                    min2 = pl.T1(k2(f9, 0, this.f), min2, D1);
                    min3 = pl.T1(k2(f9, 1, this.r), min3, D1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(g2(min3, this.D6 * D1));
                    this.r.setTranslationY(h2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (pl.Q1()) {
                    i4 = pl.M(490.0f);
                } else {
                    i4 = pl.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - pl.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                K3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                P2(0, D1, true);
            }
        }
        Q3(currentActionBarHeight);
        if (D1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void O3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    @Override
    public final void P(boolean z, boolean z2) {
        yf5 yf5Var = this.h0;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(0.0f);
    }

    public final void P2(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.P2(int, float, boolean):void");
    }

    public final void P3() {
        if (!this.q1 && ne2.c0(this.F2)) {
            qv7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new kg2(notificationsController, -this.f1, new kw8(this, (byte) 0), (byte) 6));
        }
    }

    public final void Q1(float f) {
        boolean z;
        ValueAnimator ofFloat;
        long j;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.q6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.q6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new fw8(this, (byte) 2));
        this.q6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.q6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.q6.addListener(new cx8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void Q3(float f) {
        ny8 ny8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((ny8Var = this.N) != null && (valueAnimator = ny8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        az8 az8Var = this.d1;
        if (az8Var != null) {
            az8Var.F.setTranslate(0.0f, this.b2 - az8Var.y);
            az8 az8Var2 = this.d1;
            RadialGradient radialGradient = az8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(az8Var2.F);
            }
            this.d1.invalidate();
        }
        O3();
        H3();
        a4();
    }

    @Override
    public final void R() {
        tpa tpaVar;
        wx8 wx8Var = this.O;
        if (wx8Var != null && (tpaVar = this.R) != null) {
            wx8Var.setNewMediaCounts(tpaVar.c);
        }
        if (this.d != null) {
            Z3(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void R1(int i, View view) {
        boolean z;
        ny5 K = ny5.K(this, view);
        K.Z(this.a.Z0(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232111, ag6.M0(2131751724, null), new ha6(this, (byte) 5), z);
        K.b(2131232124, ag6.M0(2131751292, null), new ha6(this, (byte) 6), false);
        K.b(2131232116, ag6.M0(2131745995, null), new yi7(this, i, (byte) 11), true);
        K.c0();
    }

    public final void R2(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !kh7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new ha6(this, (byte) 26), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rj.r(this, false, chat, X1, z2, true, false, true, new mw8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (c41.a(this)) {
                    c41.d(this, false).j();
                }
            } else if (this.l1) {
                rj.g0(this, this.e1, X1, null, this.E2, false, null, new ag1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ag6.M0(2131753677, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(ag6.a0("AreYouSureBlockContact2", null, 2131754104, ix2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ag6.M0(2131753678, null), new sv8(this, (byte) 10));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, this.A0);
                }
            }
        }
    }

    public final void R3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        c19 c19Var = this.u0;
        float f = 1.0f;
        if (z) {
            c19Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            c19 c19Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            c19Var2.setVisibility(i);
        } else {
            c19Var.setHideProgress(this.d2);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = pl.T1(1.0f, 0.0f, pl.z1(f2, 0.0f, 0.5f));
            }
            bx8Var.setAlpha(f);
        }
        T3();
    }

    public final boolean S1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = ag6.M0(2131751724, null);
                String M02 = ag6.M0(2131743788, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = b08.k0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = ag6.M0(2131746339, null);
                        M02 = ag6.M0(2131752734, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = ag6.M0(2131746334, null);
                        M02 = ag6.M0(2131752666, null);
                    } else if (i == this.M3) {
                        str = bjc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = ag6.M0(2131746352, null);
                        M02 = ag6.M0(2131743261, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = ag6.M0(2131746969, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.d0(this.w2.birthday);
                        M02 = ag6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = ag6.M0(2131753706, null);
                    }
                }
                ny5 K = ny5.K(this, view);
                K.Z(this.a.Z0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232428, ag6.M0(2131746330, null), new ha6(this, (byte) 7), false);
                    }
                    K.b(2131232221, ag6.M0(2131746332, null), new ha6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232111, M0, new bc8(this, str, M02, (byte) 12), false);
                }
                if (i == this.P3) {
                    K.b(2131232124, ag6.M0(2131746338, null), new ha6(this, (byte) 10), false);
                    K.b(2131232116, ag6.M0(2131746337, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131752736, null);
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                        @Override
                                        public final void n(qd qdVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131752668, null);
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() {
                                        @Override
                                        public final void n(qd qdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232124, ag6.M0(2131746333, null), new ha6(this, (byte) 11), false);
                    K.b(2131232116, ag6.M0(2131746331, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131752736, null);
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                        @Override
                                        public final void n(qd qdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131752668, null);
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() {
                                        @Override
                                        public final void n(qd qdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232124, ag6.M0(2131746294, null), new ha6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231901, ag6.M0(2131746320, null), new ha6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232124, ag6.M0(2131746399, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.a7;
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ag6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M03;
                                        qdVar.U = ag6.M0(2131753703, null);
                                        alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ag6.M0(2131746356, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = ag6.M0(2131746357, null);
                                        alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232116, ag6.M0(2131745995, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.a7;
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ag6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M03;
                                        qdVar.U = ag6.M0(2131753703, null);
                                        alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ag6.M0(2131746356, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = ag6.M0(2131746357, null);
                                        alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && ne2.K(M03, false) != null) {
                            K.b(2131232111, ag6.M0(2131746355, null), new ro8(this, M03, (byte) 18), false);
                        }
                        K.b(2131232124, ag6.M0(2131746358, null), new ha6(this, (byte) 8), false);
                        K.b(2131232116, ag6.M0(2131745995, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.a7;
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = ag6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M032;
                                        qdVar.U = ag6.M0(2131753703, null);
                                        alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ag6.M0(2131746356, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = ag6.M0(2131746357, null);
                                        alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() {
                                            @Override
                                            public final void n(qd qdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.a7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232124, ag6.M0(2131746351, null), new ha6(this, (byte) 13), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void S2(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                psc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            le2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    i06.y0(getParentActivity(), -chat.id, accountInstance, new wa8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            psc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void S3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float D1 = 1.0f - ((1.0f - D1()) * this.simpleActionBar.getActionModeFactor());
            fu fuVar = this.Z;
            if (fuVar != null && this.R1 != D1) {
                this.R1 = D1;
                fuVar.invalidate();
            }
        }
    }

    public final boolean T1() {
        ue9 ue9Var;
        View view;
        if ((this.J0 || (!pl.Q1() && !this.o2)) && this.f0.getImageReceiver().E() && !pl.C1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                ue9Var = null;
                if (i < this.a.getChildCount()) {
                    if (RecyclerView.S(this.a.getChildAt(i)) == 0) {
                        view = this.a.getChildAt(i);
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                pw8 pw8Var = this.a;
                View G = pw8Var.G(view);
                if (G != null) {
                    ue9Var = pw8Var.U(G);
                }
                if (ue9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(ue9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), j63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void T2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && bjc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                a10.v(ag6.a0(null, null, 2131743338, uh3.s(a())), c41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            qk5.h.a();
        }
        showDialog(new q15(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void T3() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int X1 = X1();
            if (X1 > 0) {
                a = p1f.a(1.0f - (this.Q1 / X1), 0.0f, 1.0f);
            } else {
                a = p1f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.G5;
        if (f2 != f) {
            if (f2 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.G5 = f;
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(this.J5);
            }
            ax8 ax8Var = this.r;
            if (ax8Var != null) {
                ax8Var.setTextColor(this.K5);
            }
            M3();
            if (z3) {
                rt7.e().k(rt7.w4, Boolean.TRUE);
            }
            az8 az8Var = this.d1;
            if (az8Var != null) {
                az8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        W3();
        V3();
    }

    public final void U1() {
        TLRPC.Chat chat = this.F2;
        if (chat != null && chat.megagroup) {
            TLRPC.ChatFull chatFull = this.v2;
            if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants != null) {
                for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = this.v2.participants.participants.get(i);
                    this.C1.k(chatParticipant.user_id, chatParticipant);
                }
            }
        }
    }

    public final void U2(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new dw6(this, z, zArr, (byte) 15), new ig(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        rt7.e().k(rt7.N4, new Object[0]);
    }

    public final void U3() {
        wx8 wx8Var = this.O;
        if (wx8Var != null && this.b6 != 0) {
            int topPanelShift = wx8Var.getTopPanelShift();
            int i = 0;
            if (topPanelShift > 0 && this.O.isAttachedToWindow()) {
                if (this.O.getParent() == this.a) {
                    topPanelShift = Math.max(0, topPanelShift - Math.max(0, (int) this.O.getY()));
                }
                i = topPanelShift;
            }
            int i2 = this.b6 + i;
            u3(i2, this.H5);
            u3(i2, this.Z5);
        }
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean V1() {
        zo5 zo5Var;
        if (this.J1 != 0 && (zo5Var = this.parentLayout) != null && zo5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof bw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void V2(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.V2(android.view.View, float, float, boolean):void");
    }

    public final void V3() {
        boolean z;
        float f;
        if (this.H5 != null && this.Z5 != null) {
            wx8 wx8Var = this.O;
            int i = 0;
            if (wx8Var != null && wx8Var.getParent() == this.a && this.O.isAttachedToWindow()) {
                z = true;
            } else {
                z = false;
            }
            float max = Math.max(Math.min(this.G5, this.R5), this.W5);
            View view = this.H5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.H5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.Z5;
            if (!z) {
                max = 0.0f;
            }
            view2.setAlpha(max);
            if (z) {
                this.Z5.setTranslationY(-(this.O.getY() + this.a.getY()));
            }
        }
    }

    @Override
    public final void W() {
        int i;
        String str;
        int size;
        int i2;
        wx8 wx8Var = this.O;
        if (wx8Var != null && this.r != null) {
            int closestTab = wx8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        x3(ag6.M0(2131745081, null));
                    } else {
                        x3(ag6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        x3(ag6.G(i2, "Photos", new Object[0]) + ", " + ag6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    x3(ag6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    x3(ag6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    x3(ag6.M0(2131750783, null));
                } else {
                    x3(ag6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    x3(ag6.M0(2131743116, null));
                } else {
                    x3(ag6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    x3(ag6.M0(2131745083, null));
                } else {
                    x3(ag6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    x3(ag6.M0(2131748062, null));
                } else {
                    x3(ag6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    x3(ag6.M0(2131754875, null));
                } else {
                    x3(ag6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                x3(ag6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                x3(this.r.getText());
            } else if (closestTab != 8 && !bqa.x0(closestTab)) {
                if (closestTab == 13) {
                    x3(this.O.Q(true));
                } else if (closestTab == 9) {
                    x3(ag6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    mg7 L0 = kh7.s1(this.currentAccount).L0(a());
                    if (this.s2) {
                        str = "Bots";
                    } else {
                        str = "Channels";
                    }
                    if (L0 == null) {
                        size = 0;
                    } else {
                        size = L0.b.size() + L0.c;
                    }
                    x3(ag6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    e0a F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            d0a d0aVar = (d0a) arrayList.get(i10);
                            if (d0aVar.a == a) {
                                i = d0aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    x3(ag6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    ana anaVar = this.O.b0;
                    if (anaVar != null) {
                        i3 = anaVar.getGiftsCount();
                    }
                    x3(ag6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        x3(ag6.M0(2131745075, null));
                    } else {
                        x3(ag6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                wx8 wx8Var2 = this.O;
                if (z) {
                    x3(wx8Var2.Q(false));
                } else if (wx8Var2.Y(closestTab) > 0) {
                    x3(ag6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    x3(ag6.M0(2131746299, null));
                }
            }
        }
    }

    public final void W1() {
        if (this.a == null) {
            return;
        }
        float g = cq1.g(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = g;
        if (this.G1) {
            g = pl.T1(this.k6, g, this.T1);
            this.a2 = g;
        }
        this.Y.setTranslationX(g);
    }

    public final void W2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, bjc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", bjc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, ne2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", ne2.K(M0, false));
                    }
                } else {
                    return;
                }
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            startActivityForResult(Intent.createChooser(intent, ag6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void W3() {
        if (this.simpleActionBar != null && this.M5 != null) {
            iz8 iz8Var = this.O5;
            if (iz8Var != null) {
                float f2 = f2();
                if (iz8Var.l != f2) {
                    iz8Var.l = f2;
                    iz8Var.a();
                }
            }
            int f = mo2.f(f2(), this.I5, lvb.v0(lvb.G6, this.A0));
            if (this.L5 != f) {
                this.L5 = f;
                this.simpleActionBar.c0(f, false);
            }
            int Q1 = this.N5.Q1();
            if (this.Q5 != Q1) {
                this.Q5 = Q1;
                this.simpleActionBar.g0();
            }
        }
    }

    public final int X1() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return pl.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void X2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new l69(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (bjc.c(this.w2)) {
                a10.v(ag6.a0(null, null, 2131743338, uh3.s(this.e1)), c41.b0(this), 2131624012, 36);
            } else {
                showDialog(new q15(getParentActivity(), this.currentAccount, this.e1, null, null));
            }
        }
    }

    public final void X3(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        wx8 wx8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.X5 && ((wx8Var = this.O) == null || !wx8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            usa usaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            v3(usaVar, z3, z);
            usa usaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            v3(usaVar2, z4, z);
            usa usaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            v3(usaVar3, z5, z);
            wx8 wx8Var2 = this.O;
            if (wx8Var2 != null && wx8Var2.J != null && wx8Var2.h0(wx8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            usa usaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            v3(usaVar4, z2, z7);
            wx8 wx8Var3 = this.O;
            if (wx8Var3 != null) {
                boolean z10 = this.X5;
                if (z && !z6) {
                    z8 = true;
                }
                if (wx8Var3.s2 != z10) {
                    wx8Var3.s2 = z10;
                    wx8Var3.C(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean Y() {
        return this.A1;
    }

    public final int Y1(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof ykc) {
            return ((ykc) imageReceiver.t()).a.a();
        }
        return pl.p(this.f0.getImageReceiver().n());
    }

    public final void Y2() {
        boolean z;
        u89 u89Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = nic.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    bs5 bs5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bs5Var.n(z, new ha6(this, (byte) 25), new rg8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    rv8 rv8Var = this.a0;
                    if (rv8Var != null) {
                        ov8 i = rv8.i(14, rv8Var.a);
                        if (i != null && (u89Var = i.k) != null) {
                            u89Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    dsb dsbVar = this.N2;
                    if (dsbVar != null) {
                        dsbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            b3();
            return;
        }
        c3();
    }

    public final void Y3() {
        TLRPC.User X1;
        boolean z;
        int i;
        int i2;
        if (this.s1 && this.X0 != null && this.W0 != null && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
            int i3 = 0;
            if (bjc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            b8 b8Var = this.X0;
            if (z) {
                i = 2131231916;
            } else {
                i = 2131231917;
            }
            b8Var.setIcon(i);
            b8 b8Var2 = this.X0;
            if (z) {
                i2 = 2131746294;
            } else {
                i2 = 2131746293;
            }
            b8Var2.setText(ag6.M0(i2, null));
            b8 b8Var3 = this.W0;
            if (bjc.p(X1) == null) {
                i3 = 8;
            }
            b8Var3.setVisibility(i3);
        }
    }

    public final cm Z1(long j) {
        if (this.H == null) {
            cm cmVar = new cm(pl.M(17.0f), 2, this.f, false);
            this.H = cmVar;
            int M = pl.M(1.0f);
            cmVar.J = 0;
            cmVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar2 = this.H;
        if (i != 0) {
            cmVar2.j(j, false);
        } else {
            cmVar2.g(null, false);
        }
        M3();
        return this.H;
    }

    public final void Z2() {
        Bundle l = zt2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        ug5 ug5Var = new ug5(l);
        TLRPC.ChatFull chatFull = this.v2;
        ug5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            lm6 lm6Var = new lm6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                lm6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ug5Var.K = lm6Var;
        }
        ug5Var.y = new sv8(this, (byte) 9);
        presentFragment(ug5Var);
    }

    public final void Z3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                c4(false);
            }
            f4();
        } else if (!z2 && this.a.isInLayout()) {
            pw8 pw8Var = this.a;
            if (!pw8Var.H) {
                return;
            }
            pw8Var.post(new z98((byte) 2, this, z));
        } else {
            zx8 zx8Var = new zx8(this);
            zx8Var.a = this.O2;
            zx8Var.e(zx8Var.b);
            ArrayList arrayList = zx8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = zx8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            zx8Var.f = this.x4;
            zx8Var.g = this.y4;
            if (z) {
                c4(false);
            }
            j3();
            f4();
            zx8Var.e(zx8Var.c);
            try {
                j48.a(zx8Var, true).c(this.d);
            } catch (Exception e) {
                ef4.g(e, true);
                this.d.f();
            }
            int i = this.r6;
            if (i >= 0) {
                this.c.g1(i, this.s6 - this.a.getPaddingTop());
            }
            pl.X3(this.a);
        }
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        if (j2 != 0) {
            return j2;
        }
        return -this.f1;
    }

    public final void a2(boolean z) {
        lm6 lm6Var;
        final int i;
        if (!this.B1 && (lm6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (lm6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
            tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            if (!z) {
                i2 = this.C1.m();
            }
            tL_channels_getParticipants.offset = i2;
            tL_channels_getParticipants.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.a7;
                    pl.f3(new vv8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void a3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.a3(boolean):void");
    }

    public final void a4() {
        int i;
        if (this.c0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.G1;
            if (z && this.J1 == 2 && this.Y != null) {
                this.c0.setAlpha(this.T1);
                this.c0.f(pl.M(74.0f) + this.a.getMeasuredWidth(), X1() - pl.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + pl.M(74.0f);
            float min = Math.min(X1(), M - f);
            this.c0.f(M - min, min - pl.M(74.0f));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.li));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.h8));
        hashSet.add(Integer.valueOf(lvb.si));
        hashSet.add(Integer.valueOf(lvb.mi));
        hashSet.add(Integer.valueOf(lvb.gd));
        hashSet.add(Integer.valueOf(lvb.f8));
    }

    public final cm b2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            cm cmVar = new cm(pl.M(24.0f), 2, this.f, false);
            this.G = cmVar;
            if (this.H0) {
                cmVar.a();
            }
        }
        if (this.G.d()) {
            z = false;
        }
        this.F = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(i2(), z);
                this.G.m(false, z);
            } else {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(i2(), z);
                this.G.m(false, z);
            } else {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            }
        } else {
            this.G.g(i2(), z);
            this.G.m(false, z);
        }
        M3();
        return this.G;
    }

    public final void b3() {
        TLRPC.User X1;
        if (this.e1 != 0 && !V1() && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && !(X1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.e1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!pl.Q1() && z) {
                    rt7 notificationCenter = getNotificationCenter();
                    int i = rt7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                bw1 bw1Var = new bw1(bundle);
                sw6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                bw1Var.aa = document;
                bw1Var.ba = false;
                presentFragment(bw1Var, z);
                if (pl.Q1() && !this.J0) {
                    finishFragment();
                }
            }
        }
    }

    public final void b4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.b4(boolean):void");
    }

    public final int c2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void c3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.v2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new bw1(bundle));
            }
        }
    }

    public final void c4(boolean z) {
        int i;
        TLRPC.UserStatus userStatus;
        boolean z2;
        int i2 = 0;
        this.C2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.D2.clear();
        TLRPC.ChatFull chatFull = this.v2;
        if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z2 = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
            if (z2 && chatFull.participants_count > 200) {
                this.C2 = chatFull.online_count;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < this.v2.participants.participants.size()) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.v2.participants.participants.get(i2).user_id));
            if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == getUserConfig().e()) && X1.status.expires > 10000)) {
                this.C2++;
            }
            this.D2.add(Integer.valueOf(i2));
            if (X1 != null) {
                if (X1.bot) {
                    i = -110;
                } else if (X1.self) {
                    i = 50000 + currentTime;
                } else {
                    TLRPC.UserStatus userStatus2 = X1.status;
                    if (userStatus2 != null) {
                        i = userStatus2.expires;
                    }
                }
                i2 = tg4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = tg4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new uo1(arrayList, (byte) 1))));
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            pl.X3(this.a);
        }
        if (this.O != null && this.N4 != -1) {
            if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
                this.O.l1(this.D2, this.v2);
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.O.y0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final void clearViews() {
        this.n6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(android.content.Context r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createActionBar(android.content.Context):org.telegram.ui.ActionBar.a");
    }

    @Override
    public final android.view.View createView(android.content.Context r54) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final int d2() {
        return X1() + e2();
    }

    public final void d3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                ox8 ox8Var = new ox8(3, (byte) 0);
                ox8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                ox8Var.V0 = false;
                ox8Var.G0(new e97(nic.t0, tL_message, false, false));
                presentFragment(ox8Var);
                return;
            }
            boolean z2 = e21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final void d4() {
        CharSequence charSequence;
        ax8 ax8Var = this.r;
        if (ax8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.B6 || (charSequence = this.A6) == null)) {
                charSequence = this.z6;
            }
            if (ax8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                O2(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        my8 my8Var;
        boolean z;
        zo5 zo5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        pw8 pw8Var;
        pw8 pw8Var2;
        dd9 dd9Var;
        if (i != rt7.G5 && i != rt7.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = kh7.u5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        e4(true);
                    }
                    if ((intValue & 1024) != 0 && (pw8Var2 = this.a) != null && (dd9Var = (dd9) pw8Var2.M(this.H3, false)) != null) {
                        this.d.t(dd9Var, this.H3);
                    }
                } else if (this.f1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            Z3(true, false);
                        } else {
                            c4(true);
                        }
                        e4(true);
                    }
                    if (objArr3 != null && (pw8Var = this.a) != null) {
                        int childCount = pw8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof kic) {
                                ((kic) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == rt7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    c4(true);
                    e4(false);
                }
            } else if (i != rt7.N && i != rt7.d1) {
                if (i == rt7.c0) {
                    if (this.j1) {
                        pl.e3(new ro8(this, objArr, (byte) 22));
                    }
                } else if (i == rt7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        Z3(false, false);
                        g54 g54Var = this.Y1;
                        if (g54Var != null) {
                            g54Var.i();
                        }
                    }
                } else if (i == rt7.i0) {
                    boolean z5 = this.k1;
                    if (getMessagesController().z0.indexOfKey(this.e1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.k1 = z2;
                    if (z5 != z2) {
                        L1(true);
                        Z3(false, false);
                    }
                } else if (i == rt7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && ne2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = kh7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            wx8 wx8Var = this.O;
                            if (wx8Var != null) {
                                wx8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    L1(false);
                                }
                            }
                            bx8 bx8Var = this.v0;
                            if (bx8Var != null && (chatFull3 = this.v2) != null) {
                                bx8Var.setStories(chatFull3.stories);
                            }
                            y09 y09Var = this.w0;
                            if (y09Var != null) {
                                y09Var.a();
                            }
                            yw8 yw8Var = this.f0;
                            if (yw8Var != null) {
                                yw8Var.setHasStories(N2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = e21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                rv8 rv8Var = this.a0;
                                if (rv8Var != null) {
                                    rv8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == rt7.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                        Z3(true, false);
                    }
                    TLRPC.Chat chat3 = this.F2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        Z3(true, false);
                    }
                    if (chatFull6.id == this.f1) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        TLRPC.ChatFull chatFull7 = this.v2;
                        if ((chatFull7 instanceof TLRPC.TL_channelFull) && chatFull6.participants == null) {
                            chatFull6.participants = chatFull7.participants;
                        }
                        if (chatFull7 == null && (chatFull6 instanceof TLRPC.TL_channelFull)) {
                            objArr2 = 1;
                        } else {
                            objArr2 = null;
                        }
                        this.v2 = chatFull6;
                        if (this.m1 == 0) {
                            long j = chatFull6.migrated_from_chat_id;
                            if (j != 0) {
                                this.m1 = -j;
                                getMediaDataController().f0(0, this.classGuid, this.m1, this.g1, true);
                            }
                        }
                        U1();
                        zw8 zw8Var = this.o0;
                        if (zw8Var != null && !this.q1) {
                            zw8Var.setChatInfo(this.v2);
                        }
                        Z3(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            L1(true);
                        }
                        g54 g54Var2 = this.Y1;
                        if (g54Var2 != null) {
                            g54Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            a2(true);
                        }
                        I3();
                        k4();
                        bx8 bx8Var2 = this.v0;
                        if (bx8Var2 != null && (chatFull = this.v2) != null) {
                            bx8Var2.setStories(chatFull.stories);
                        }
                        y09 y09Var2 = this.w0;
                        if (y09Var2 != null) {
                            y09Var2.a();
                        }
                        yw8 yw8Var2 = this.f0;
                        if (yw8Var2 != null) {
                            yw8Var2.setHasStories(N2());
                        }
                        wx8 wx8Var2 = this.O;
                        if (wx8Var2 != null) {
                            wx8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == rt7.s) {
                    removeSelfFromStack(true);
                } else if (i == rt7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (zo5Var = this.parentLayout) != null && zo5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == rt7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        Z3(false, false);
                    }
                } else if (i == rt7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        p2b p2bVar = this.T;
                        if (p2bVar != null) {
                            p2bVar.set(userFull.stars_rating);
                        }
                        bx8 bx8Var3 = this.v0;
                        if (bx8Var3 != null) {
                            bx8Var3.setStories(this.w2.stories);
                        }
                        y09 y09Var3 = this.w0;
                        if (y09Var3 != null) {
                            y09Var3.a();
                        }
                        yw8 yw8Var3 = this.f0;
                        if (yw8Var3 != null) {
                            yw8Var3.setHasStories(N2());
                        }
                        wx8 wx8Var3 = this.O;
                        if (wx8Var3 != null) {
                            wx8Var3.setUserInfo(this.w2);
                        }
                        if (this.r0 != null) {
                            if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                                this.d.g(this.X2);
                            }
                            if (this.s1) {
                                Z3(false, false);
                            }
                        } else {
                            if (!this.G1 && !this.L0) {
                                L1(true);
                            } else {
                                this.I1 = true;
                            }
                            Z3(false, false);
                            wx8 wx8Var4 = this.O;
                            if (wx8Var4 != null) {
                                wx8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                tpa tpaVar = this.R;
                                if (tpaVar == null || tpaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    O2(true);
                                }
                            }
                        }
                        I3();
                        k4();
                        if (this.x2 == null && !s2()) {
                            lz8 lz8Var = new lz8(this.currentAccount);
                            this.x2 = lz8Var;
                            ha6 ha6Var = new ha6(this, (byte) 18);
                            if (lz8Var.c) {
                                ha6Var.run();
                            } else {
                                lz8Var.h.add(ha6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!s2()) {
                            cz8 cz8Var = this.z2;
                            cz8 c = cz8.c(this.currentAccount, this.w2, cz8Var);
                            this.z2 = c;
                            if (c != cz8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                ha6 ha6Var2 = new ha6(this, (byte) 19);
                                if (c.b) {
                                    ha6Var2.run();
                                } else {
                                    c.h.add(ha6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean o2 = o2();
                            usa usaVar = this.T0;
                            if (o2) {
                                usaVar.S(44);
                            } else {
                                usaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != rt7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                e97 e97Var = (e97) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = e97Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (my8Var = this.d) != null) {
                                        my8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == rt7.n4) {
                        pw8 pw8Var3 = this.a;
                        if (pw8Var3 != null) {
                            pw8Var3.l1();
                        }
                    } else if (i == rt7.C4) {
                        Z3(false, false);
                    } else if (i == rt7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        f4();
                        my8 my8Var2 = this.d;
                        if (my8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                my8Var2.f();
                            }
                        }
                    } else if (i == rt7.v5) {
                        if (this.q1) {
                            e4(false);
                        }
                    } else if (i == rt7.F1) {
                        xy8 xy8Var = this.e;
                        if (xy8Var != null) {
                            xy8Var.c = xy8.I(this);
                            this.e.w.clear();
                            this.e.K();
                            xy8 xy8Var2 = this.e;
                            xy8Var2.J(xy8Var2.E);
                        }
                    } else if (i == rt7.e0) {
                        e4(false);
                    } else if (i != rt7.A5 && i != rt7.K5) {
                        if (i == rt7.l3) {
                            usa usaVar2 = this.T0;
                            if (usaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                usaVar2.Q(20, z3);
                            }
                            L3();
                        } else if (i == rt7.k5) {
                            L3();
                        } else if (i == rt7.B3) {
                            Z3(false, false);
                        } else if (i == rt7.F3) {
                            Z3(false, false);
                        } else if (i == rt7.G3) {
                            Z3(false, false);
                        } else if (i == rt7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                zo5 zo5Var2 = this.parentLayout;
                                if (zo5Var2 != null && zo5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == rt7.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                f4();
                                W();
                                my8 my8Var3 = this.d;
                                if (my8Var3 != null) {
                                    my8Var3.f();
                                }
                            }
                        } else if (i == rt7.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !s2()) {
                                if (this.N4 < 0) {
                                    f4();
                                    W();
                                    my8 my8Var4 = this.d;
                                    if (my8Var4 != null) {
                                        my8Var4.f();
                                    }
                                    pl.e3(new ha6(this, (byte) 20));
                                    return;
                                }
                                wx8 wx8Var5 = this.O;
                                if (wx8Var5 != null) {
                                    wx8Var5.S1(true);
                                }
                            }
                        } else if (i == rt7.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                f4();
                                W();
                                pw8 pw8Var4 = this.a;
                                if (pw8Var4 != null && pw8Var4.e0()) {
                                    this.a.post(new ha6(this, (byte) 21));
                                    return;
                                }
                                my8 my8Var5 = this.d;
                                if (my8Var5 != null) {
                                    my8Var5.f();
                                }
                            }
                        } else if (i == rt7.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                lm6 lm6Var = this.C1;
                                if (lm6Var != null && (chatParticipant = (TLRPC.ChatParticipant) lm6Var.f(longValue5)) != null) {
                                    chatParticipant.setRank(longValue5, str);
                                }
                                TLRPC.ChannelParticipant channelParticipant = this.H2;
                                if (channelParticipant != null && channelParticipant.user_id == longValue5) {
                                    channelParticipant.rank = str;
                                }
                                while (true) {
                                    ArrayList arrayList2 = this.U4;
                                    if (i3 < arrayList2.size()) {
                                        ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                                        i3++;
                                    } else {
                                        pl.X3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        yw8 yw8Var4 = this.f0;
                        if (yw8Var4 != null) {
                            yw8Var4.setHasStories(N2());
                            this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, this.l2));
                        }
                        bx8 bx8Var4 = this.v0;
                        if (bx8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                bx8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                bx8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                L1(true);
            }
        } else if (ne2.R(kh7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new zm0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        bs5 bs5Var = this.r0;
        if (bs5Var != null && bs5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        bs5 bs5Var = this.r0;
        if ((bs5Var == null || dialog != bs5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final td9 e() {
        return this.a;
    }

    public final int e2() {
        if (X1() == 0) {
            return pl.M(168.0f);
        }
        return pl.M(152.0f);
    }

    public final void e3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        ix8 ix8Var = new ix8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        ix8Var.Y0 = new jx8(this, i, chatParticipant, z, zArr);
        presentFragment(ix8Var);
    }

    public final void e4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.e4(boolean):void");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2() {
        return Math.max(this.G5, this.W5);
    }

    public final void f3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof bw1) {
                    finishFragment();
                    ((bw1) eVar).a0.K1(null, str, false, false);
                }
            }
        } else {
            rl3 rl3Var = new rl3(null);
            rl3Var.p2 = str;
            presentFragment(rl3Var);
        }
    }

    public final void f4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.f4():void");
    }

    @Override
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        TLRPC.Chat chat;
        boolean z12;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z13;
        boolean z14;
        Drawable drawable;
        int i;
        int i2;
        int i3;
        if (getParentActivity() != null) {
            if (z) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                if (X1 != null) {
                    long j = chatParticipant.user_id;
                    this.B2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ne2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z8 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z8 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z4 = z3;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z10 = ne2.w(4, this.F2);
                        if (ne2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && ne2.h(this.F2)) {
                            z11 = true;
                        }
                        if (ne2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        chat = this.F2;
                        z5 = true;
                        if (chat.gigagroup) {
                            z12 = false;
                        } else {
                            z12 = z9;
                        }
                        z6 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    } else {
                        z4 = z3;
                        z5 = true;
                        str = chatParticipant.rank;
                        z6 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        if (!z6 && !(chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z8 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        TLRPC.Chat chat2 = this.F2;
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!ne2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((ne2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && ne2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!ne2.h(chat) && (!z7 || !ne2.w(25, this.F2))) {
                            z10 = false;
                            z12 = false;
                            z13 = false;
                        } else {
                            z10 = false;
                            z12 = false;
                            z13 = false;
                            z11 = z5;
                        }
                    } else {
                        z13 = z9;
                    }
                    if (!z10 && !z11 && !z12 && !z13) {
                        z14 = false;
                    } else {
                        z14 = z5;
                    }
                    if (!z2 && z14) {
                        TLRPC.ChannelParticipant channelParticipant2 = channelParticipant;
                        boolean z15 = z6;
                        tv8 tv8Var = new tv8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof td9) {
                            drawable = ((td9) view.getParent()).Z0(view, false);
                        } else {
                            drawable = null;
                        }
                        ny5 K = ny5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232121, ag6.M0(2131745273, null), new uv8(this, X1, (byte) 0), !z4);
                        if (!z4 && (z10 || z11 || z12 || z13)) {
                            K.k();
                        }
                        if (!z7 && TextUtils.isEmpty(str2)) {
                            i = 2131231907;
                        } else {
                            i = 2131231905;
                        }
                        int i4 = i;
                        if (z7) {
                            i2 = 2131751259;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751232;
                        }
                        K.l(i4, ag6.M0(i2, null), new u27(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751261;
                        } else {
                            i3 = 2131745219;
                        }
                        K.l(2131232057, ag6.M0(i3, null), new vj8(tv8Var, (byte) 14), z10);
                        K.l(2131232284, ag6.M0(2131752513, null), new kv7(this, channelParticipant2, chatParticipant, X1, tv8Var, (byte) 10), z12);
                        K.m(2131232336, new ro8(this, chatParticipant, (byte) 16), ag6.M0(2131748801, null), z13, true);
                        K.i0 = 190;
                        K.c0();
                        return z5;
                    }
                    return z14;
                }
            } else if (chatParticipant.user_id != getUserConfig().e()) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", chatParticipant.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
        }
        return false;
    }

    public final float g2(float f, float f2) {
        float f3;
        float f4;
        this.C6 = f;
        this.E6 = f2;
        byte b = this.J1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.T1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.l2;
        }
        float l = Utilities.l(f3);
        p2b p2bVar = this.T;
        if (p2bVar != null) {
            f4 = p2bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (l2() + this.u5) * l) + tg4.A(1.0f, l, f2 * f4, f);
    }

    public final boolean g3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.g3(float, float, int, android.view.View):boolean");
    }

    public final void g4(boolean z) {
        int i;
        int i2;
        float f;
        int i3 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.a.setVisibility(i);
        td9 td9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        td9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        usa usaVar = this.T0;
        if (usaVar != null) {
            usaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        bx8 bx8Var2 = this.v0;
        if (bx8Var2 != null) {
            bx8Var2.setAlpha(1.0f);
        }
        y09 y09Var2 = this.w0;
        if (y09Var2 != null) {
            y09Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        ax8 ax8Var = this.r;
        if (this.X5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ax8Var.setAlpha(f);
        this.U0.setAlpha(1.0f);
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.P.setAlpha(1.0f);
        if (z) {
            this.b.setEmptyView(this.P);
        } else {
            this.P.setVisibility(8);
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final hvb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        s10 s10Var = new s10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            arrayList.addAll(wx8Var.getThemeDescriptions());
        }
        arrayList.add(new lwb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        arrayList.add(new lwb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (kwb) null, lvb.d8));
        arrayList.add(new lwb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ni));
        arrayList.add(new lwb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.oi));
        arrayList.add(new lwb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.pi));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.x6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.o6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.u6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.v6));
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"detailTextView"}, (Drawable[]) null, (kwb) null, lvb.z6));
        int i = lvb.Ji;
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.Fi;
        arrayList.add(new lwb(this.a, 131072, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i2));
        int i3 = lvb.Hi;
        arrayList.add(new lwb(this.a, 196608, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.a, 131072, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.a, 196608, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
        arrayList.add(new lwb(this.a, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s10Var, lvb.n6));
        boolean z = this.X5;
        ot1 ot1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new lwb(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (kwb) null, lvb.Fj));
            arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (kwb) null, lvb.d6));
            return arrayList;
        }
        arrayList.add(new lwb(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (kwb) null, lvb.ri));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (kwb) null, lvb.qi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return lvb.v0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        hvb hvbVar = this.A0;
        if (hvbVar != null) {
            drawable = hvbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final float h2(float f) {
        float f2;
        this.F6 = f;
        byte b = this.J1;
        float f3 = 0.0f;
        if (b == 2) {
            f2 = 1.0f;
        } else if (this.T1 < 1.0f && b != 0) {
            f2 = 0.0f;
        } else {
            f2 = this.l2;
        }
        float l = Utilities.l(f2);
        if (this.T != null) {
            f3 = this.T.getVisibilityFactor() * pl.M(3.0f);
        }
        return tg4.A(1.0f, l, f3, f);
    }

    public final void h3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.q2 && (valueAnimator = this.k2) != null && valueAnimator.isRunning()) {
            this.f2 = this.g6;
            this.h2 = this.h6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        i3(D1(), currentActionBarHeight + i);
    }

    public final void h4() {
        ImageView imageView;
        TLRPC.Chat chat;
        if (this.k0 != null && (imageView = this.l0) != null) {
            if (this.L1 && (chat = this.F2) != null && (chat.flags2 & 2048) != 0) {
                imageView.setTag(1);
                this.l0.setVisibility(0);
                this.k0.setTag(1);
                this.k0.setVisibility(0);
                return;
            }
            imageView.setTag(null);
            this.l0.setVisibility(8);
            this.k0.setTag(null);
            this.k0.setVisibility(8);
        }
    }

    public final d63 i2() {
        d63 d63Var = this.K;
        if (d63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232315).mutate();
            this.E = mutate;
            mutate.setColorFilter(lvb.v0(lvb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
            d63 d63Var2 = new d63(this.E, getParentActivity().getDrawable(2131232318).mutate());
            this.K = d63Var2;
            return d63Var2;
        }
        return d63Var;
    }

    public final void i3(float f, float f2) {
        float T1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - d2()) / ((this.a.getMeasuredWidth() - f2) - e2())));
        if (this.Q1 < d2() && max < 0.33f) {
            T1 = a10.z(f, 72.0f, 24.0f, 42.0f);
        } else {
            T1 = pl.T1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((pl.O(8.0f) + (pl.M(42.0f) * T1)) * f) + ((float) Math.floor(translationY + (io9.u(f, 1.0f, currentActionBarHeight, i) - (pl.p * 21.0f))));
        this.f2 = (pl.M(7.0f) * f) + pl.M(1.3f) + O;
        this.h2 = (((float) Math.floor(pl.p * 11.0f)) * f) + O + pl.M(24.0f);
    }

    public final void i4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.v0 != null || this.w0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = pl.m;
            } else {
                f = 0.0f;
            }
            int M = pl.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            bx8 bx8Var = this.v0;
            boolean z3 = false;
            if (bx8Var != null) {
                float y = cq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - bx8Var.g0) <= 0.1f && Math.abs(menuPillLeft - bx8Var.h0) <= 0.1f && Math.abs(y - bx8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                bx8Var.g0 = right;
                bx8Var.h0 = menuPillLeft;
                if (z) {
                    bx8Var.n0.e(true, menuPillLeft);
                }
                bx8Var.i0 = y;
                if (z2) {
                    bx8Var.invalidate();
                }
            }
            y09 y09Var = this.w0;
            if (y09Var != null) {
                float y2 = cq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int e2 = e2();
                if (Math.abs(right - y09Var.r) > 0.1f || Math.abs(menuPillLeft - y09Var.s) > 0.1f || Math.abs(y2 - y09Var.w) > 0.1f) {
                    z3 = true;
                }
                y09Var.r = right;
                y09Var.s = menuPillLeft;
                if (z) {
                    y09Var.E.e(true, menuPillLeft);
                }
                y09Var.w = y2;
                y09Var.y = e2 + y2;
                if (z3) {
                    y09Var.invalidate();
                }
            }
        }
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override
    public final boolean isLightStatusBar() {
        int v0;
        if (!this.q2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                v0 = lvb.v0(lvb.w8, this.A0);
            } else if (!this.X5 && this.G5 <= 0.5f) {
                ah7 ah7Var = this.n6;
                if (ah7Var != null) {
                    v0 = ah7Var.d(lvb.I.o());
                } else {
                    v0 = lvb.v0(lvb.s8, this.A0);
                }
            } else {
                v0 = lvb.v0(lvb.d6, this.A0);
            }
            if (mo2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.isSwipeBackEnabled(android.view.MotionEvent):boolean");
    }

    @Override
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final float j2(int i) {
        View subtitleTextView;
        gta gtaVar;
        l02 l02Var = this.m5;
        if (l02Var != null && !(l02Var instanceof bw1) && l02Var.q() != null) {
            t92 q = this.m5.q();
            if (i == 0) {
                subtitleTextView = q.getTitleTextView();
                gtaVar = this.f;
            } else {
                subtitleTextView = q.getSubtitleTextView();
                gtaVar = this.r;
            }
            float textSize = gtaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof gta) && textSize > 0.0f) {
                return ((gta) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void j3() {
        pw8 pw8Var = this.a;
        if (pw8Var != null && this.c != null && pw8Var.getChildCount() > 0 && !this.t6) {
            View view = null;
            int i = Integer.MAX_VALUE;
            int i2 = -1;
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                int S = RecyclerView.S(this.a.getChildAt(i3));
                View childAt = this.a.getChildAt(i3);
                if (S != -1 && childAt.getTop() < i) {
                    i = childAt.getTop();
                    i2 = S;
                    view = childAt;
                }
            }
            if (view != null) {
                this.r6 = i2;
                int top = view.getTop();
                this.s6 = top;
                if (this.r6 == 0 && !this.p2 && top > d2()) {
                    this.s6 = d2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void j4() {
        try {
            fx8 fx8Var = this.U;
            if (fx8Var != null && (fx8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(mo2.o(lvb.v0(lvb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Z6;
            if (drawable != null) {
                int S0 = pl.S0(f, 1.0f, lvb.v0(lvb.qi, this.A0), lvb.v0(lvb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.V6;
            if (drawable2 != null) {
                int v0 = lvb.v0(lvb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.W6;
            if (drawable3 != null) {
                int v02 = lvb.v0(lvb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.X6;
            if (drawable4 != null) {
                int v03 = lvb.v0(lvb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            no2 no2Var = this.Y6;
            if (no2Var != null) {
                no2Var.y = lvb.v0(lvb.nk, this.A0);
                if (this.a != null) {
                    for (int i5 = 0; i5 < this.a.getChildCount(); i5++) {
                        View childAt = this.a.getChildAt(i5);
                        if (childAt != null) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final float k2(float f, int i, View view) {
        View D;
        float left;
        int paddingLeft;
        l02 l02Var = this.m5;
        if (l02Var != null && !(l02Var instanceof bw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            t92 q = this.m5.q();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (q != null) {
                    view2 = q.getTitleTextView();
                }
            } else if (i == 1) {
                if (q != null) {
                    view2 = q.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                rl3 rl3Var = this.l5;
                if (rl3Var != null && rl3Var.getFragmentView() != null) {
                    D = this.l5.getFragmentView();
                } else {
                    D = this.m5.D();
                }
                RectF rectF = this.l6;
                if (pqc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (pqc.c((View) view.getParent(), this.fragmentView, rectF)) {
                        if (i == 2) {
                            left = rectF.left;
                            paddingLeft = view.getLeft();
                        } else {
                            f2 += view2.getPaddingLeft();
                            left = rectF.left + view.getLeft();
                            paddingLeft = view.getPaddingLeft();
                        }
                        return f2 - (left + paddingLeft);
                    }
                }
            }
        }
        return f;
    }

    public final void k3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                i96 i96Var = new i96(getParentActivity(), 2, 0.6f);
                i96Var.a = this.N4;
                i96Var.p = -this.a.getPaddingTop();
                this.c.v0(i96Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void k4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && ne2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        pl.V3(this.Y0, z, 0.8f, true, this.r5);
    }

    public final float l2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * pl.M(22.0f);
        }
        return 0.0f;
    }

    public final ValueAnimator l3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            pl.X2(getParentActivity(), this.classGuid);
            pl.i3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.setActive(!z);
        }
        float f2 = this.V1;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        final float f3 = this.Q1;
        this.b.setTranslationY(f3);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        O2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        aVar.F(z2);
        int i2 = 8;
        if (this.V1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        usa usaVar = this.T0;
        if (usaVar != null) {
            usaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (this.V1 <= 0.5f) {
            i2 = 0;
        }
        searchContainer.setVisibility(i2);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.a7;
                ProfileActivity.this.I2(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new nx8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            j3();
            pl.W2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(j63.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void l4(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        float f;
        TLRPC.ChatFull chatFull;
        float f2 = 0.2f;
        int i3 = (D1() > 0.2f ? 1 : (D1() == 0.2f ? 0 : -1));
        int i4 = 0;
        if (i3 > 0 && !this.X1 && (this.r0 == null || this.P2 == -1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d6 = z2;
        J1();
        x89 x89Var = this.s;
        if (x89Var != null && x89Var.getVisibility() != 8) {
            x89 x89Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = pl.m;
            } else {
                i2 = 0;
            }
            x89Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - pl.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (ne2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (!this.G1) {
                if (this.s.getTag() == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 != z4) {
                    x89 x89Var3 = this.s;
                    if (z3) {
                        x89Var3.setTag(null);
                    } else {
                        x89Var3.setTag(0);
                    }
                    AnimatorSet animatorSet = this.w;
                    if (animatorSet != null) {
                        this.w = null;
                        animatorSet.cancel();
                    }
                    float f3 = 0.0f;
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.w = animatorSet2;
                        if (z3) {
                            animatorSet2.setInterpolator(new DecelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new cx8(this, (byte) 3));
                        this.w.start();
                    } else {
                        x89 x89Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        x89Var4.setScaleX(f);
                        x89 x89Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        x89Var5.setScaleY(f2);
                        x89 x89Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        x89Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - pl.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            bx8Var.j0 = measuredWidth;
            bx8Var.l0 = z3;
            bx8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            bx8Var.invalidate();
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = pl.m;
            }
            y09Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final int m2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && ne2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (N2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return pl.M(f);
        }
        return pl.M(50.0f);
    }

    public final void m4() {
        ana anaVar;
        zna znaVar;
        ya6 ya6Var;
        int v0;
        int v02;
        int v03;
        int i;
        int v04;
        int v05;
        int v06;
        this.o6.clear();
        az8 az8Var = this.d1;
        if (az8Var != null) {
            az8Var.a(this.n6, true);
        }
        ax8 ax8Var = this.r;
        if (ax8Var != null) {
            if (ax8Var.getTag() instanceof Integer) {
                v06 = lvb.v0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                v06 = lvb.v0(lvb.B8, this.A0);
            }
            this.r.setTextColor(mo2.f(this.l2, A1(v06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        yy8 yy8Var = this.G6;
        float f = -0.1f;
        if (yy8Var != null) {
            yy8Var.a(mo2.f(this.l2, lvb.p1(0.5f, lvb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.n6 != null) {
                v04 = -1;
            } else {
                v04 = lvb.v0(lvb.v8, this.A0);
            }
            aVar.L(mo2.f(this.W5, v04, lvb.v0(lvb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ah7 ah7Var = this.n6;
            if (ah7Var != null) {
                v05 = 1090519039;
            } else if (ah7Var != null) {
                v05 = 553648127;
            } else {
                v05 = lvb.v0(lvb.f8, this.A0);
            }
            aVar2.K(mo2.f(this.W5, v05, lvb.v0(lvb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ah7 ah7Var2 = this.n6;
            if (ah7Var2 != null) {
                int g = ah7Var2.g();
                boolean o = this.n6.o(lvb.I.o());
                ah7 ah7Var3 = this.n6;
                if (o) {
                    i = ah7Var3.k();
                } else {
                    i = ah7Var3.i();
                }
                int f2 = mo2.f(0.4f, g, i);
                if (!lvb.I.o()) {
                    f = -0.08f;
                }
                v03 = lvb.a(0.1f, f, f2);
            } else {
                v03 = lvb.v0(lvb.qi, this.A0);
            }
            this.y.setColorFilter(pl.S0(this.W5, 1.0f, v03, lvb.v0(lvb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.n6 != null) {
                v02 = -1;
            } else {
                v02 = lvb.v0(lvb.ri, this.A0);
            }
            this.I.setColorFilter(pl.S0(this.W5, 1.0f, v02, lvb.v0(lvb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            if (this.n6 != null) {
                v0 = -1;
            } else {
                v0 = lvb.v0(lvb.mi, this.A0);
            }
            ot1Var.setTextColor(mo2.f(this.l2, mo2.f(this.W5, v0, lvb.v0(lvb.Fj, this.A0)), -1));
        }
        y70 y70Var = this.a1;
        if (y70Var != null && (ya6Var = (ya6) y70Var.e) != null) {
            ya6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.n6 == null) {
                i2 = mo2.f(this.T1, lvb.v0(lvb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        l19 l19Var = this.c0;
        if (l19Var != null) {
            l19Var.setColor(this.n6);
        }
        pl.e0(this.a, new xv8(this, (byte) 2));
        wx8 wx8Var = this.O;
        if (wx8Var != null && (znaVar = wx8Var.L0) != null) {
            znaVar.updateColors();
        }
        wx8 wx8Var2 = this.O;
        if (wx8Var2 != null && (anaVar = wx8Var2.b0) != null) {
            anaVar.o();
        }
        n4();
        M3();
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.f(true, true);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
    }

    public final d63 n2() {
        int i;
        float f;
        d63 d63Var = this.J;
        if (d63Var == null) {
            this.y = lvb.Q1.getConstantState().newDrawable().mutate();
            this.I = lvb.R1.getConstantState().newDrawable().mutate();
            ah7 ah7Var = this.n6;
            if (ah7Var != null) {
                boolean o = ah7Var.o(lvb.I.o());
                ah7 ah7Var2 = this.n6;
                if (o) {
                    i = ah7Var2.k();
                } else {
                    i = ah7Var2.i();
                }
                if (lvb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = lvb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int S0 = pl.S0(this.W5, 1.0f, a, lvb.v0(lvb.Fj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(S0, mode);
                this.I.setColorFilter(pl.S0(this.W5, 1.0f, -1, lvb.v0(lvb.d6, this.A0)), mode);
            }
            d63 d63Var2 = new d63(new qo2(this.y, this.I), getParentActivity().getDrawable(2131232825));
            this.J = d63Var2;
            return d63Var2;
        }
        return d63Var;
    }

    public final void n3() {
        rv8 rv8Var = this.a0;
        if (rv8Var != null) {
            if (this.s1) {
                rv8Var.F = (byte) 6;
            } else if (this.q1) {
                rv8Var.F = (byte) 5;
            } else if (this.s2) {
                rv8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                rv8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (ne2.T(M0)) {
                    boolean n0 = ne2.n0(M0);
                    rv8 rv8Var2 = this.a0;
                    if (n0) {
                        rv8Var2.F = (byte) 3;
                        return;
                    } else if (ne2.c0(M0)) {
                        rv8Var2.F = (byte) 4;
                        return;
                    } else {
                        rv8Var2.F = (byte) 1;
                        return;
                    }
                }
                this.a0.F = (byte) 3;
            }
        }
    }

    public final void n4() {
        if (this.s != null) {
            try {
                int v0 = lvb.v0(lvb.oi, this.A0);
                int v02 = lvb.v0(lvb.pi, this.A0);
                int v03 = lvb.v0(lvb.ni, this.A0);
                if (this.n6 != null && lvb.c1(v0)) {
                    v0 = lvb.a(0.05f, -0.04f, this.n6.c(false));
                    ah7 ah7Var = this.n6;
                    if (ah7Var != null) {
                        int d = ah7Var.d(lvb.I.o());
                        v02 = lvb.C(lvb.I.o(), lvb.v0(lvb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                x89 x89Var = this.w6;
                x89 x89Var2 = this.s;
                int[] iArr = this.x6;
                if (x89Var != x89Var2 || iArr[0] != v0 || iArr[1] != v02 || iArr[2] != v03) {
                    this.w6 = x89Var2;
                    iArr[0] = v0;
                    iArr[1] = v02;
                    iArr[2] = v03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    qo2 qo2Var = new qo2(mutate, lvb.h0(pl.M(56.0f), v0, v02), 0, 0);
                    int M = pl.M(56.0f);
                    int M2 = pl.M(56.0f);
                    qo2Var.e = M;
                    qo2Var.f = M2;
                    this.s.setBackground(qo2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(v03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.J1 == 0) {
            return true;
        }
        return false;
    }

    public final boolean o2() {
        TLRPC.UserFull userFull;
        TL_bots.BotInfo botInfo;
        int i = 0;
        if (!this.s2 || (userFull = this.w2) == null || (botInfo = userFull.bot_info) == null) {
            return false;
        }
        if (botInfo.privacy_policy_url == null) {
            ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.BotCommand botCommand = arrayList.get(i);
                i++;
                if ("privacy".equals(botCommand.command)) {
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    public final void o3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.o3(float):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        wx8 wx8Var;
        zna znaVar;
        if (super.onBackPressed(z)) {
            wx8 wx8Var2 = this.O;
            if (wx8Var2 != null && (znaVar = wx8Var2.L0) != null && znaVar.o0) {
                if (z) {
                    F3();
                    return false;
                }
            } else if (wx8Var2 != null && wx8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = ag6.M0(2131745950, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            qdVar.U = ag6.M0(2131745951, null);
                            alertDialog$Builder.j(ag6.M0(2131751363, null), new sv8(this, (byte) 6));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (wx8Var = this.O) != null && wx8Var.F1) {
                if (z) {
                    wx8Var.F(true);
                }
            } else {
                return this.actionBar.isEnabled();
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        super.onBecomeFullyHidden();
        this.v6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        n4();
        this.v6 = true;
        N1();
        if (this.J0 && !this.r5 && (view = this.fragmentView) != null) {
            this.r5 = true;
            this.Y4 = true;
            view.requestLayout();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.onConfigurationChanged(configuration);
        }
        p2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - d2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        pw8 pw8Var = this.a;
        if (pw8Var != null) {
            pw8Var.l1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.P0();
        }
        tpa tpaVar = this.R;
        if (tpaVar != null) {
            tpaVar.b(this);
        }
        tpa tpaVar2 = this.R;
        if (tpaVar2 != null) {
            tpaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.s);
        getNotificationCenter().n(this, rt7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rt7.v5);
        getNotificationCenter().n(this, rt7.F1);
        getNotificationCenter().n(this, rt7.e0);
        getNotificationCenter().n(this, rt7.A5);
        getNotificationCenter().n(this, rt7.K5);
        getNotificationCenter().n(this, rt7.l3);
        getNotificationCenter().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.B3);
        getNotificationCenter().n(this, rt7.F3);
        getNotificationCenter().n(this, rt7.G3);
        getNotificationCenter().n(this, rt7.A1);
        getNotificationCenter().n(this, rt7.i3);
        getNotificationCenter().n(this, rt7.J3);
        getNotificationCenter().n(this, rt7.Z3);
        getNotificationCenter().n(this, rt7.a4);
        rt7.e().n(this, rt7.n4);
        zw8 zw8Var = this.o0;
        if (zw8Var != null) {
            zw8Var.K();
        }
        oz8 oz8Var = this.n0;
        if (oz8Var != null) {
            oz8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, rt7.u1);
            getNotificationCenter().n(this, rt7.N);
            getNotificationCenter().n(this, rt7.c0);
            getNotificationCenter().n(this, rt7.a0);
            getNotificationCenter().n(this, rt7.i0);
            getNotificationCenter().n(this, rt7.F0);
            getNotificationCenter().n(this, rt7.G0);
            getNotificationCenter().n(this, rt7.m0);
            rt7.e().n(this, rt7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            rt7.e().n(this, rt7.G5);
            getNotificationCenter().n(this, rt7.s3);
            getNotificationCenter().n(this, rt7.V);
            getNotificationCenter().n(this, rt7.i1);
            getNotificationCenter().n(this, rt7.x2);
            getNotificationCenter().n(this, rt7.d1);
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setImageDrawable(null);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.c();
        }
        dx8 dx8Var = this.Z4;
        if (dx8Var != null) {
            dx8Var.c();
        }
        cz8 cz8Var = this.z2;
        if (cz8Var != null && this.y2) {
            cz8Var.b(true);
            this.z2 = null;
        }
        i71 i71Var = this.D5;
        if (i71Var != null) {
            this.D5 = null;
            pl.e3(i71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        koa koaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.i();
        }
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
        }
        wx8 wx8Var = this.O;
        if (wx8Var != null && (koaVar = wx8Var.W) != null) {
            koaVar.e = false;
            if (koaVar.c != null) {
                koaVar.a.onPause();
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.j(i, strArr, iArr);
        }
        if (i != 101 && i != 102) {
            if (i == 103 && this.F2 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 < iArr.length) {
                        if (iArr[i2] != 0) {
                            z4 = false;
                            break;
                        }
                        i2++;
                    } else {
                        z4 = true;
                        break;
                    }
                }
                if (iArr.length > 0 && z4) {
                    le2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    psc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                psc.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            if (i3 < iArr.length) {
                if (iArr[i3] != 0) {
                    z = false;
                    break;
                }
                i3++;
            } else {
                z = true;
                break;
            }
        }
        if (iArr.length > 0 && z) {
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.UserFull userFull = this.w2;
            if (userFull != null && userFull.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            psc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        psc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        fx8 fx8Var;
        super.onResume();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.e1 = true;
            joa joaVar = wx8Var.K;
            if (joaVar != null) {
                joaVar.f();
            }
            opa opaVar = wx8Var.N;
            if (opaVar != null) {
                opaVar.f();
            }
            ppa ppaVar = wx8Var.M;
            if (ppaVar != null) {
                ppaVar.X(false);
            }
            for (int i = 0; i < wx8Var.n0.length; i++) {
                wx8Var.P(i);
            }
            koa koaVar = wx8Var.W;
            if (koaVar != null) {
                koaVar.e = true;
                if (koaVar.c != null) {
                    koaVar.a.onResume();
                }
            }
        }
        p2();
        my8 my8Var = this.d;
        if (my8Var != null) {
            this.X4 = true;
            my8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (fx8Var = this.U) != null && fx8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.k();
            setParentActivityTitle(ag6.M0(2131745167, null));
        }
        e4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
        }
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            setParentActivityTitle(ot1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= d2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            o3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = d2();
            this.p2 = false;
            this.c.g1(0, d2() - this.a.getPaddingTop());
        }
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.a();
        }
        Y3();
        O2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(lvb.v0(lvb.i6, this.A0));
            G3();
            j4();
            B1();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        nsa nsaVar;
        if (z && (nsaVar = this.simpleActionBar) != null) {
            nsaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        p2b p2bVar = this.T;
                        if (p2bVar != null) {
                            p2bVar.setParentExpanded(0.0f);
                        }
                        rv8 rv8Var = this.a0;
                        if (rv8Var != null) {
                            rv8Var.setParentExpanded(0.0f);
                        }
                        q3(0.0f);
                        l19 l19Var = this.c0;
                        if (l19Var != null) {
                            l19Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    G1();
                    if (this.I1) {
                        L1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            fx8 fx8Var = this.U;
            if (fx8Var != null && fx8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        I1();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        fx8 fx8Var = this.U;
        if (fx8Var != null && fx8Var.getVisibility() == 0) {
            fx8 fx8Var2 = this.U;
            if (z) {
                fx8Var2.setAlpha(1.0f - f);
            } else {
                fx8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        yy8 yy8Var;
        ImageView imageView;
        rv8 rv8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (rv8Var = this.a0) != null) {
            ArrayList arrayList = rv8Var.a;
            if (rv8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ov8 ov8Var = (ov8) arrayList.get(i);
                    u89 u89Var = ov8Var.k;
                    if (u89Var != null) {
                        if (ov8Var.a == 15) {
                            u89Var.I(14);
                        } else {
                            u89Var.I(0);
                        }
                        ov8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof s7)) {
            ((s7) this.P0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.J1 != 0 && this.M1 && !this.q2) {
                this.G1 = true;
                if (!z) {
                    float[] fArr = this.f6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.f6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.f6[1] = this.Y.getTranslationX();
                    this.f6[2] = this.Y.getTranslationY();
                    rv8 rv8Var2 = this.a0;
                    if (rv8Var2 != null) {
                        this.f6[3] = rv8Var2.getAlpha();
                    }
                    y09 y09Var = this.w0;
                    if (y09Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = y09Var.e;
                        fArr2[5] = y09Var.f;
                    }
                    if (this.G6 != null) {
                        this.f6[6] = yy8Var.getAlpha();
                    }
                    this.f6[7] = this.f.getScaleX();
                    this.f6[8] = this.f.getTranslationY();
                    this.f6[9] = this.r.getTranslationY();
                    this.f6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.f6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.f6[13] = this.r.getTranslationX();
                    ok5 ok5Var = this.I6;
                    if (ok5Var != null) {
                        ok5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{rt7.r, rt7.s, rt7.Y, rt7.Z, rt7.G0, rt7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{rt7.r, rt7.s, rt7.Y, rt7.Z, rt7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        I1();
    }

    public final void p2() {
        boolean z;
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        this.o2 = z;
    }

    public final boolean q2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        kh7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return kh7.Q2(userFull);
    }

    public final void q3(float f) {
        this.P5 = f;
        iz8 iz8Var = this.O5;
        if (iz8Var != null) {
            iz8Var.b(f);
        }
        W3();
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        long j = ((zj7) arrayList.get(0)).a;
        Bundle l = zt2.l("scrollToTopOnResume", true);
        if (uh3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (uh3.D(j)) {
            l.putLong("user_id", j);
        } else if (uh3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, rl3Var, null, null)) {
            return false;
        }
        rt7 notificationCenter = getNotificationCenter();
        int i3 = rt7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new bw1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(iea.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            kea.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean r2(t92 t92Var) {
        String str;
        l02 l02Var = this.m5;
        if (((l02Var instanceof bw1) && !((bw1) l02Var).x4) || !(t92Var.getSubtitleTextView() instanceof gta)) {
            return false;
        }
        CharSequence text = ((gta) t92Var.getSubtitleTextView()).getText();
        String str2 = null;
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        if (this.r.getText() != null) {
            str2 = this.r.getText().toString();
        }
        return !TextUtils.equals(str, str2);
    }

    public final void r3(TLRPC.ChatFull chatFull) {
        boolean z;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.v2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.m1 == 0) {
                this.m1 = -j;
                getMediaDataController().g0(this.m1, this.classGuid, this.g1);
            }
        }
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.setChatInfo(this.v2);
        }
        zw8 zw8Var = this.o0;
        if (zw8Var != null && !this.q1) {
            zw8Var.setChatInfo(this.v2);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null && (chatFull3 = this.v2) != null) {
            bx8Var.setStories(chatFull3.stories);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setHasStories(N2());
        }
        U1();
        if (this.f1 != 0) {
            boolean z2 = e21.a;
            if (!getMessagesController().O3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                rv8Var.o(3, z);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
    }

    public final boolean s2() {
        if (this.r0 != null && !this.s1) {
            return true;
        }
        return false;
    }

    public final void s3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z != null && (tL_emojiStatusCollectible2 = this.L6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.L6 = tL_emojiStatusCollectible;
                ok5 ok5Var = this.I6;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.K6 = null;
                    this.I6 = new ok5(getParentActivity(), 3);
                    this.J6 = lvb.v(tL_emojiStatusCollectible.center_color | (-16777216), lvb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.I6.setPadding(pl.M(4.0f), 0, pl.M(4.0f), pl.M(2.0f));
                    this.I6.k(lvb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.I6, j0f.c(24.0f, -1));
                    this.I6.v(9.33f);
                    ok5 ok5Var2 = this.I6;
                    Typeface o = pl.o();
                    ok5Var2.I.x(o);
                    ok5Var2.K.setTypeface(o);
                    this.I6.u(tL_emojiStatusCollectible.title);
                    ok5 ok5Var3 = this.I6;
                    ok5Var3.d = -1L;
                    ok5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    ok5 ok5Var4 = this.I6;
                    ok5Var4.getClass();
                    ok5Var4.E = pl.O(4.0f);
                    ok5Var4.F = pl.O(2.66f);
                    this.I6.s();
                    this.I6.r(16.0f);
                    this.I6.w();
                    this.I6.setOnClickListener(new gw8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < pl.M(82.0f)) {
                        this.K6 = Boolean.FALSE;
                        this.I6.setAlpha(0.0f);
                    }
                    K3();
                    ok5 ok5Var5 = this.I6;
                    Objects.requireNonNull(ok5Var5);
                    pl.f3(new ch(ok5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.r0;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
    }

    public void setAvatarAnimationProgress(float f) {
        int v0;
        int v02;
        int v03;
        int i;
        this.l2 = f;
        this.T1 = f;
        I1();
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pl.T1(k2(pl.M(2.0f), 2, this.actionBar.getBackButton()), pl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                rv8Var.setParentExpanded(f);
            }
            q3(f);
            l19 l19Var = this.c0;
            if (l19Var != null) {
                l19Var.setParentExpanded(f);
            }
            p2b p2bVar = this.T;
            if (p2bVar != null) {
                p2bVar.setParentExpanded(f);
            }
            H3();
            a4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pl.M(48.0f) - (pl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            hvb hvbVar = this.A0;
            int[][] iArr = pc0.L;
            v0 = lvb.v0(lvb.a7, hvbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = lvb.v0(lvb.s8, this.A0);
        }
        this.d1.setBackgroundColor(mo2.f(f, mo2.o(i2, 0), v0));
        e0c e0cVar = this.m0;
        int f2 = mo2.f(f, i2, v0);
        e0cVar.k = true;
        e0cVar.b.setColor(f2);
        int i3 = -1;
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            hvb hvbVar2 = this.A0;
            int[][] iArr2 = pc0.L;
            v02 = lvb.v0(lvb.g8, hvbVar2);
        }
        this.actionBar.L(mo2.f(this.T1, lvb.v0(lvb.v8, this.A0), v02), false);
        if (this.n6 == null) {
            i3 = lvb.v0(lvb.mi, this.A0);
        }
        int v04 = lvb.v0(lvb.A8, this.A0);
        ot1 ot1Var = this.f;
        if (ot1Var != null && this.J1 != 2) {
            ot1Var.setTextColor(mo2.f(f, v04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = lvb.v0(lvb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            hvb hvbVar3 = this.A0;
            int[][] iArr3 = pc0.L;
            v03 = lvb.v0(lvb.h8, hvbVar3);
        }
        if (zArr[0]) {
            i = lvb.pa;
        } else {
            i = lvb.B8;
        }
        int v05 = lvb.v0(i, this.A0);
        ax8 ax8Var = this.r;
        if (ax8Var != null && this.J1 != 2) {
            ax8Var.setTextColor(mo2.f(f, v05, A1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        hvb hvbVar4 = this.A0;
        int[][] iArr4 = pc0.L;
        int v06 = lvb.v0(lvb.p8[pc0.d(j)], hvbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = pc0.c(j2);
        if (v06 != c) {
            this.q0.g(mo2.f(f, c, v06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(mo2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        O2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        gy8 gy8Var = this.j6;
        if (gy8Var != null) {
            gy8Var.invalidate();
        }
        if (a() > 0) {
            yw8 yw8Var = this.f0;
            if (yw8Var != null) {
                yw8Var.setProgressToStoriesInsets(this.T1);
            }
            bx8 bx8Var = this.v0;
            if (bx8Var != null) {
                bx8Var.setProgressToStoriesInsets(this.T1);
            }
            y09 y09Var = this.w0;
            if (y09Var != null) {
                y09Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(zo5 zo5Var) {
        super.setParentLayout(zo5Var);
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
            this.Y1 = null;
        }
        if (zo5Var != null && zo5Var.getParentActivity() != null) {
            this.Y1 = new g54(zo5Var.getParentActivity().getWindow(), new sv8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public final void t2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                fh7 fh7Var = new fh7(this.currentAccount, a());
                this.b0 = fh7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = fh7Var.c;
                    arrayList.clear();
                    fh7Var.b();
                    arrayList.add(0, fh7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((e97) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().V((e97) this.b0.c.get(0));
            }
            showDialog(new g30(getParentActivity(), this.A0));
        }
    }

    public final void t3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof ykc) {
            this.f0.w(null, null, t);
        } else if (t instanceof tm) {
            tm tmVar = (tm) t;
            this.f0.w(null, null, tmVar);
            if (z) {
                tmVar.f(this.f0);
            }
        } else {
            lr5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    @Override
    public final boolean u() {
        return this.i6;
    }

    public final void u2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (z) {
                    if (z) {
                        V1();
                        return;
                    }
                    return;
                } else if (this.e1 != 0) {
                    b3();
                    return;
                } else if (this.f1 != 0) {
                    if (ne2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new bw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!V1()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new bw1(bundle2), false);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                V2(this.a0, f, f2, true);
                return;
            case 2:
                c3();
                return;
            case 3:
                T2();
                return;
            case 4:
                W2();
                return;
            case 5:
            case 10:
            case 11:
                S2(false);
                return;
            case 6:
                S2(true);
                return;
            case 7:
                U2(true);
                return;
            case 8:
                di9.A0(a(), this);
                return;
            case 9:
                L2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                qd qdVar = new qd(3, this.A0, getParentActivity());
                qdVar.q(200L);
                kh7.s1(this.currentAccount).O1().j(a(), new d75(this, qdVar, (byte) 22), true, this.A0);
                return;
            case 13:
                R2(true);
                return;
            case 14:
                Y2();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    ny5 K = ny5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232328, ag6.M0(2131746174, null), new ha6(this, (byte) 27), false);
                    K.b(2131232111, ag6.M0(2131746352, null), new nw8(f3, (byte) 0), false);
                    K.b(2131232124, ag6.M0(2131746294, null), new ha6(this, (byte) 28), false);
                    K.n0 = true;
                    K.d0(f - pl.M(8.0f), this.a0.getMeasuredHeight() - pl.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new nia(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        this.a.C0(0);
    }

    public final void v2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            oh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            oh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void w2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            if (j2 != 0) {
                j = -j2;
            } else {
                j = this.i1;
            }
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            kh7.s1(i).U(this.f5, j3);
        } else {
            kh7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Z3(false, false);
        b31 b31Var = new b31(getParentActivity(), this.A0);
        b31Var.h(2131623982, new String[0]);
        b31Var.b.setText(ag6.M0(2131746078, null));
        c41.b0(this).b(b31Var, 1500).j();
    }

    public final void w3(ey8 ey8Var) {
        if (this.o5 == ey8Var) {
            return;
        }
        this.o5 = ey8Var;
        pl.e0(this.a, new xv8(this, (byte) 0));
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x2(ii2[] ii2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new ng2((byte) 4));
        ii2 ii2Var = ii2VarArr[0];
        if (ii2Var != null && ii2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        Z3(false, false);
        c41.b0(this).E(this.A0).j();
    }

    public final void x3(CharSequence charSequence) {
        this.c6 = charSequence;
        d4();
    }

    public final void y2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        my8 my8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    ju0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new bcc(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new cc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                c41.A(this, z, null).j();
                P3();
                int i2 = this.R3;
                if (i2 >= 0 && (my8Var = this.d) != null) {
                    my8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                yv2 yv2Var = new yv2(bundle, this.A0);
                yv2Var.P = new mw8(this, X13);
                presentFragment(yv2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) rj.f0(getParentActivity(), ag6.M0(2131751465, null), ag6.M0(2131751549, null), ag6.M0(2131751548, null), ag6.M0(2131751555, null), new xv8(this, (byte) 1), this.A0, false).c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ag6.M0(2131745883, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131745904, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ii2[] ii2VarArr = new ii2[1];
                if (M02 != null && ne2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ii2 ii2Var = new ii2(1, this.A0, getParentActivity());
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackgroundDrawable(lvb.L0(false));
                    ii2VarArr[0].e(ag6.M0(2131753712, null), "", true, false, false);
                    ii2 ii2Var2 = ii2VarArr[0];
                    if (ag6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (ag6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ii2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ii2VarArr[0], j0f.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new re(ii2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ag6.M0(2131745902, null), new ue8(this, ii2VarArr, (byte) 12));
                alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8((byte) 9));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    jwb.X(textView2, lvb.q7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(rj.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                V2(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (c41.a(this)) {
                    c41.d(this, false).j();
                }
            } else if (i == this.b4) {
                ir0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            } else if (i == this.V3) {
                Y2();
            } else if (i == this.W3) {
                di9.A0(a(), this);
            } else if (i >= this.x4 && i < this.y4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                if (!isEmpty) {
                    chatParticipant = chatFull.participants.participants.get(((Integer) this.D2.get(i - this.x4)).intValue());
                } else {
                    chatParticipant = chatFull.participants.participants.get(i - this.x4);
                }
                g(chatParticipant, false, false, view);
            } else if (i == this.z4) {
                Z2();
            } else if (i == this.M3) {
                g3(f, f2, i, view);
            } else if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new oq2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new oq2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    gh6 gh6Var = new gh6(5);
                    gh6Var.m0 = -this.f1;
                    gh6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(gh6Var);
                }
            } else if (i == this.P4) {
                U2(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                rh2 rh2Var = new rh2(bundle3);
                rh2Var.B0(this.v2);
                presentFragment(rh2Var);
            } else if (i == this.B4) {
                presentFragment(new pv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                rh2 rh2Var2 = new rh2(bundle4);
                rh2Var2.B0(this.v2);
                presentFragment(rh2Var2);
            } else if (i == this.D4) {
                this.S0.performClick();
            } else if (i == this.E4) {
                presentFragment(new zt0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new zt0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new c9b(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                rh2 rh2Var3 = new rh2(bundle6);
                rh2Var3.B0(this.v2);
                presentFragment(rh2Var3);
            } else if (i == this.g3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.i3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.I2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.B0();
                }
                presentFragment(privacySettingsActivity);
            } else if (i == this.j3) {
                presentFragment(new DataSettingsActivity());
            } else if (i == this.k3) {
                presentFragment(new ThemeActivity(0));
            } else if (i == this.l3) {
                presentFragment(new FiltersSetupActivity());
            } else if (i == this.n3) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.m3) {
                presentFragment(new zc6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(rj.R(this, this.A0));
            } else if (i == this.s3) {
                l11.u(getParentActivity(), ag6.M0(2131743834, null));
            } else if (i == this.t3) {
                l11.u(getParentActivity(), ag6.M0(2131746457, null));
            } else if (i == this.w3) {
                m3(getParentActivity(), false);
            } else if (i == this.x3) {
                m3(getParentActivity(), true);
            } else if (i == this.y3) {
                ef4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = ag6.M0(2131754105, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.U = M03;
                    qdVar2.S = ag6.M0(2131689472, null);
                    alertDialog$Builder2.j(ag6.M0(2131747505, null), new sv8(this, (byte) 2));
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                    showDialog(qdVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new wf1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new v8(3));
            } else if (i == this.P2) {
                Y2();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new t6b());
            } else if (i == this.h4) {
                presentFragment(new cpb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                t05.a1(false, ok0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                rr0 rr0Var = this.t2;
                if (rr0Var != null) {
                    rr0Var.k(!rr0Var.f(), new ro8(this, view, (byte) 17));
                }
            } else if (i == this.botPermissionBiometry) {
                sp0 sp0Var = this.u2;
                if (sp0Var != null) {
                    sp0Var.f = true;
                    sp0Var.e = !sp0Var.e;
                    sp0Var.i();
                    ((dsb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                dsb dsbVar = (dsb) view;
                dsbVar.setChecked(!dsbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = dsbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new cq7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.P3) {
                this.R4 = !this.R4;
                j3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.r6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.s6 - this.a.getPaddingTop());
                }
            } else if (i == this.Q3) {
                d3(false);
            } else if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new bw1(bundle7));
                }
            } else if (i == this.V2) {
                fz8 fz8Var = this.H6;
                if ((fz8Var == null || !fz8Var.a()) && !S1(i, view)) {
                    nsb nsbVar = (nsb) view;
                    if (nsbVar.d.getDrawable() != null) {
                        X2(nsbVar.getImageView());
                    }
                }
            } else if (i == this.I3) {
                R1(i, view);
            } else {
                g3(f, f2, i, view);
            }
        }
    }

    public final void y3(int i) {
        boolean z;
        SharedPreferences e1 = kh7.e1();
        if (!pl.Q1()) {
            boolean z2 = false;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            this.K1 = z;
            if (i != 0) {
                z2 = true;
            }
            this.L1 = z2;
            h4();
            if (e1.getBoolean("view_animations", true)) {
                this.J1 = i;
            } else if (i == 2) {
                this.n1 = true;
            }
        }
    }

    public final void z1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.O != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = bqa.v2;
            int y = wx6.y(6.666f, dh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = dh0.g(i) + currentActionBarHeight + y;
            this.a6 = g;
            this.O.m1(y, g, dh0.g(this.Q6), this.Q6 + this.O6);
            this.b6 = pl.M(44.0f) + currentActionBarHeight;
            U3();
            H1();
        }
    }

    public final void z2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.z2(int):void");
    }

    public final void z3(TLRPC.UserFull userFull, lz8 lz8Var, cz8 cz8Var) {
        boolean z;
        this.w2 = userFull;
        p2b p2bVar = this.T;
        if (p2bVar != null) {
            p2bVar.set(userFull.stars_rating);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setStories(this.w2.stories);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setHasStories(N2());
        }
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.setUserInfo(this.w2);
        }
        lz8 lz8Var2 = this.x2;
        if (lz8Var2 == null) {
            this.x2 = lz8Var;
        } else {
            lz8Var = lz8Var2;
        }
        if (lz8Var == null) {
            lz8Var = new lz8(this.currentAccount);
            this.x2 = lz8Var;
        }
        ha6 ha6Var = new ha6(this, (byte) 23);
        if (lz8Var.c) {
            ha6Var.run();
        } else {
            lz8Var.h.add(ha6Var);
        }
        this.x2.b(this.w2);
        cz8 cz8Var2 = this.z2;
        if (cz8Var2 == null) {
            this.z2 = cz8Var;
        } else {
            cz8Var = cz8Var2;
        }
        boolean z2 = true;
        if (cz8Var == null) {
            cz8Var = cz8.c(this.currentAccount, this.w2, cz8Var);
            this.z2 = cz8Var;
            if (cz8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (cz8Var != null) {
            ha6 ha6Var2 = new ha6(this, (byte) 19);
            if (cz8Var.b) {
                ha6Var2.run();
            } else {
                cz8Var.h.add(ha6Var2);
            }
        }
        usa usaVar = this.T0;
        if (usaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            usaVar.Q(20, z2);
            boolean o2 = o2();
            usa usaVar2 = this.T0;
            if (o2) {
                usaVar2.S(44);
            } else {
                usaVar2.u(44);
            }
        }
    }

    @Override
    public final void G() {
    }

    @Override
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
