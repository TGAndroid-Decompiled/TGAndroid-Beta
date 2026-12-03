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
import android.widget.DigitalClock;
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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements as7, ml3, noa, tr5, jna, fn6 {
    public static final RectF a7 = new RectF();
    public static final int b7 = pl.M(16.0f);
    public stb A0;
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
    public er5 C0;
    public bm6 C1;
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
    public rx8 G6;
    public cm H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public yx8 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public gk5 I6;
    public e63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public int J6;
    public e63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public Boolean K6;
    public iz9 L;
    public boolean L0;
    public boolean L1;
    public er5 L2;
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
    public hx8 N;
    public boolean N0;
    public boolean N1;
    public qqb N2;
    public int N3;
    public int N4;
    public final yt8 N5;
    public boolean N6;
    public qw8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public by8 O5;
    public int O6;
    public t8b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public ira Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public int Q6;
    public moa R;
    public ira R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final y25 R6;
    public boolean S;
    public ira S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final dn0 S5;
    public final jm0 S6;
    public c1b T;
    public ira T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public aw8 T5;
    public ch0 T6;
    public yv8 U;
    public ira U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public final Paint U6;
    public l79 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public l79 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public gk5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public Drawable X6;
    public b66 Y;
    public ImageView Y0;
    public g54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final xv8 Y5;
    public no2 Y6;
    public fu Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public wv8 Z4;
    public View Z5;
    public final int[] Z6;
    public iv8 a;
    public ku8 a0;
    public y70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public mc9 b;
    public vg7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public kv8 c;
    public e09 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public gx8 d;
    public ux8 d0;
    public tx8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public qx8 e;
    public mn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final vv8 e6;
    public pt1 f;
    public rv8 f0;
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
    public rf5 h0;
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
    public ax8 j6;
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
    public sl3 l5;
    public final RectF l6;
    public oyb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public m02 m5;
    public float m6;
    public String n;
    public hy8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public qg7 n6;
    public sv8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public yw8 o5;
    public final SparseIntArray o6;
    public ix8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final xv8 p5;
    public int p6;
    public pc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final ew8 q5;
    public AnimatorSet q6;
    public tv8 r;
    public ur5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public o79 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public ow8 s5;
    public int s6;
    public oyb t0;
    public boolean t1;
    public rr0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public vz8 u0;
    public int u1;
    public sp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public uv8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public boolean v6;
    public AnimatorSet w;
    public rz8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public o79 w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public ey8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public final int[] x6;
    public Drawable y;
    public final qv8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public vx8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, moa moaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new qv8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new bm6();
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
        this.p5 = new xv8(this, (byte) 0);
        this.q5 = new ew8(this);
        this.N5 = new yt8(this, (byte) 1);
        this.R5 = 1.0f;
        this.S5 = new dn0(0, new lu8(this, (byte) 7), k63.h, 380L, true);
        this.Y5 = new xv8(this, (byte) 1);
        this.e6 = new vv8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.x6 = new int[3];
        this.y6 = -1.0f;
        y25 y25Var = new y25();
        this.R6 = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.S6 = jm0Var;
        this.U6 = new Paint();
        this.Z6 = new int[7];
        this.R = moaVar;
        jm0Var.g = new be9(0, false);
    }

    public static void F1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = a7;
            if (zoc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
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

    public static SpannableStringBuilder P1(String str, int i, stb stbVar) {
        int v0 = wtb.v0(i, stbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        fi4 fi4Var = new fi4(9);
        fi4Var.w = str;
        if (fi4Var.c != null) {
            fi4Var.c = null;
            fi4Var.a();
        }
        fi4Var.f = v0;
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, 0, spannableStringBuilder.length(), 0);
        fi4[] fi4VarArr = (fi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi4.class);
        if (fi4VarArr != null) {
            for (fi4 fi4Var2 : fi4VarArr) {
                fi4Var2.getClass();
                fi4Var2.f = wtb.v0(i, stbVar);
                fi4Var2.r = i;
                fi4Var2.s = stbVar;
                fi4Var2.n = true;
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
        Utilities.e.b(new tv6(qdVar, z, activity, (byte) 16));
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

    public static void v3(ira iraVar, boolean z, boolean z2) {
        int i;
        if (op8.A(iraVar)) {
            iraVar.Y(z, z2);
        } else if (iraVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iraVar.setVisibility(i);
        }
    }

    @Override
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A1(int i, Boolean bool) {
        int i2;
        if (this.n6 != null) {
            int v0 = wtb.v0(wtb.s8, this.A0);
            int f = mo2.f(0.5f, this.n6.m(wtb.I.o()), this.n6.n(wtb.I.o()));
            if (!wtb.c1(v0)) {
                if (bool != null && !bool.booleanValue()) {
                    return wtb.a(-0.2f, 0.2f, wtb.p1(0.7f, f));
                }
                return f;
            }
            boolean o = wtb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = wtb.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return wtb.C(o, v0, f, i, i2);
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
                    if (j != 0 && (e = em.e(this.currentAccount, j)) != null && (h = c41.b0(this).h(e, 1, new qu8(this, (byte) 3))) != null) {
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
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - X1()) + currentActionBarHeight + i, k63.h);
                return;
            }
            this.a.A0(0, view.getTop() - d2(), k63.h);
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
                this.a.A0(0, (int) (this.Q1 - X1()), k63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < X1() * 0.6f) {
                this.a.A0(0, (int) this.Q1, k63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, k63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - d2(), k63.h);
        }
    }

    public final void B1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.W5);
            xv8 xv8Var = this.Y5;
            xv8Var.getClass();
            xv8Var.a(aVar, valueOf);
            if (this.W5 <= 0.0f && this.l2 > 0.0f) {
                pt1 pt1Var = this.f;
                int i = -1;
                if (this.n6 != null) {
                    f = -1;
                } else {
                    f = mo2.f(this.l2, wtb.v0(wtb.mi, this.A0), -1);
                }
                pt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 == null) {
                    i = mo2.f(this.l2, wtb.v0(wtb.v8, this.A0), -1);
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
            TLRPC.PhotoSize x = qe4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = qe4.y(1000, tL_photos_photo.photo.video_sizes);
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
                qe4.H(this.currentAccount);
                File L = qe4.L(x, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = ep9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                dr5.z().P(k, ep9.k(sb2, x.location.local_id, "@50_50"), er5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                qe4.H(this.currentAccount);
                new File(str).renameTo(qe4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                qe4.H(this.currentAccount);
                File L2 = qe4.L(x2, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.K2, null, true, true).renameTo(L2);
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
        sv8 sv8Var = this.o0;
        sv8Var.I0 = true;
        sv8Var.L0 = this.L2;
        sv8Var.r1 = null;
        sv8Var.s1 = null;
        sv8Var.setCreateThumbFromParent(false);
        e4(true);
        C3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ah7.u5));
        getNotificationCenter().k(es7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void B3() {
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        by8 by8Var = new by8(this.glassEngine, baseSimpleGlass);
        this.O5 = by8Var;
        tx8 tx8Var = this.d1;
        if (tx8Var != null) {
            int i = tx8Var.I;
            boolean z = tx8Var.c;
            if (by8Var.i != i || by8Var.j != z) {
                by8Var.i = i;
                by8Var.j = z;
                by8Var.a();
            }
        }
        this.O5.b(this.P5);
        ku8 ku8Var = this.a0;
        if (ku8Var != null) {
            ku8Var.setGlassFactory(this.O5.c);
        }
        e09 e09Var = this.c0;
        if (e09Var != null) {
            e09Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        bra braVar = this.simpleActionBar;
        by8 by8Var2 = this.O5;
        jm0 jm0Var = by8Var2.e;
        a35 a35Var = by8Var2.f;
        braVar.B0 = jm0Var;
        braVar.C0 = a35Var;
        braVar.setBackground(null);
        this.M5 = h0e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        W3();
        baseSimpleGlass.o = this.T6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new ft1(this, (byte) 5));
        this.O.f(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        ow8 ow8Var = this.s5;
        ow8Var.addView(this.H5, ow8Var.indexOfChild(this.Z), sye.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new x96(this, (byte) 22));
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
                c1b c1bVar = this.T;
                if (c1bVar != null) {
                    c1bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                uv8 uv8Var = this.v0;
                if (uv8Var != null) {
                    uv8Var.invalidate();
                }
                rz8 rz8Var = this.w0;
                if (rz8Var != null) {
                    rz8Var.e = pl.T1(0.0f, this.f6[4], f);
                    this.w0.f = pl.T1(0.0f, this.f6[5], l);
                    rz8 rz8Var2 = this.w0;
                    rz8Var2.h = true;
                    rz8Var2.invalidate();
                }
                rx8 rx8Var = this.G6;
                if (rx8Var != null) {
                    rx8Var.setAlpha((int) pl.T1(0.0f, this.f6[6], l));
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
                ku8 ku8Var = this.a0;
                if (ku8Var != null) {
                    ku8Var.setAlpha(pl.T1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final void C2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(er5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                f4();
                gx8 gx8Var = this.d;
                if (gx8Var != null) {
                    gx8Var.f();
                }
                O2(true);
            }
            sv8 sv8Var = this.o0;
            er5 e = er5.e(this.K2);
            this.L2 = e;
            sv8Var.A(e, er5.e(this.J2));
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new rp7(this, str, (byte) 14));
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
            rf5 rf5Var = this.h0;
            if (z) {
                rf5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(rf5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new hw8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        rf5 rf5Var2 = this.h0;
        if (z) {
            rf5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        rf5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final float D1() {
        return Utilities.l((this.Q1 - X1()) / e2());
    }

    public final void D2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            u31 Q = c41.b0(this).Q(2131623990, 36, qf6.M0(2131746572, null));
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
                String M0 = qf6.M0(2131746568, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131746569, null);
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                showDialog(qdVar);
                return;
            }
            return;
        }
        zt2.v(null, 2131743518, c41.b0(this), 2131624012, 36);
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
            ly0 i2 = op8.i(getParentActivity(), false, 1, null);
            yx0 yx0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != ygc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-pl.M(14.0f));
            linearLayout.addView(limitPreviewView, sye.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, sye.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                oa6[] oa6VarArr = new oa6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    a31 a31Var = new a31(parentActivity, null, (byte) 6);
                    oa6VarArr[i4] = a31Var;
                    a31Var.setGravity(17);
                    oa6VarArr[i4].setTextSize(1, 12.0f);
                    uub.X(oa6VarArr[i4], wtb.y6, null);
                    uub.G(oa6VarArr[i4], wtb.Xc, null);
                    frameLayout.addView(oa6VarArr[i4], sye.e(-1, -1, 119));
                    oa6 oa6Var = oa6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    oa6Var.setAlpha(f);
                    oa6 oa6Var2 = oa6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    oa6Var2.setScaleX(f2);
                    oa6 oa6Var3 = oa6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    oa6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final lm7 lm7Var = new lm7(oa6VarArr, (byte) 20);
                if (a() == ygc.h(this.currentAccount).e()) {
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
                    objArr = oa6VarArr;
                    ly0Var = i2;
                    uub.X(oa6VarArr[b5], wtb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(pl.U2(qf6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        DigitalClock digitalClock = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = vh3.k(ygc.t0, a());
                        digitalClock.setText(pl.U2(qf6.a0(null, null, 2131744813, objArr2)));
                    }
                    yx0Var = yx0Var2;
                    b2 = b5;
                } else {
                    ly0Var = i2;
                    objArr = oa6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = qf6.H(',', "StarRatingFuture", max);
                    String H2 = qf6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    yx0Var = yx0Var2;
                    spannableStringBuilder.append((CharSequence) pl.F2(pl.P2(qf6.M0(2131744827, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b8 = b5;
                            lm7 lm7Var2 = lm7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b8) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    lm7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    lm7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b8 = b2;
                            lm7 lm7Var2 = lm7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b8) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    lm7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    lm7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = qf6.H(',', "StarRatingFuturePreview1", max);
                String H4 = qf6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) pl.F2(pl.P2(qf6.M0(2131744826, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b8 = b5;
                        lm7 lm7Var2 = lm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lm7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lm7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b8 = b2;
                        lm7 lm7Var2 = lm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lm7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lm7Var2.a(Boolean.FALSE);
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
            textView.setText(qf6.M0(2131744808, null));
            textView.setTextSize(1, 20.0f);
            int i7 = wtb.G6;
            uub.X(textView, i7, this.A0);
            linearLayout.addView(textView, sye.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == ygc.h(this.currentAccount).e()) {
                textView2.setText(pl.U2(qf6.M0(2131744809, null)));
                i = 1;
            } else {
                i = 1;
                ep9.q(null, null, 2131744839, new Object[]{vh3.k(ygc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            uub.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, sye.t(-1, -2, 17, 20, 0, 20, 12));
            eq8 eq8Var = new eq8(parentActivity, this.A0);
            eq8Var.a.l(qf6.M0(2131744807, null), false);
            String M0 = qf6.M0(2131744842, null);
            int i8 = wtb.Fi;
            eq8Var.b.setText(qf6.V(null, null, 2131744838, P1(M0, i8, this.A0)));
            eq8Var.d.setVisibility(8);
            ImageView imageView = eq8Var.c;
            imageView.setImageResource(2131231834);
            stb stbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            uub.s(imageView, i7, stbVar, mode);
            linearLayout.addView(eq8Var, sye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            eq8 eq8Var2 = new eq8(parentActivity, this.A0);
            eq8Var2.a.l(qf6.M0(2131744806, null), false);
            eq8Var2.b.setText(qf6.V(null, null, 2131744837, P1(qf6.M0(2131744842, null), i8, this.A0)));
            eq8Var2.d.setVisibility(8);
            ImageView imageView2 = eq8Var2.c;
            imageView2.setImageResource(2131231898);
            uub.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(eq8Var2, sye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            eq8 eq8Var3 = new eq8(parentActivity, this.A0);
            eq8Var3.a.l(qf6.M0(2131744805, null), false);
            String M02 = qf6.M0(2131744840, null);
            if (wtb.I.o()) {
                v0 = mo2.f(0.25f, wtb.v0(wtb.m6, this.A0), -16777216);
            } else {
                v0 = wtb.v0(wtb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            fi4 fi4Var = new fi4(9);
            fi4Var.w = M02;
            if (fi4Var.c != null) {
                fi4Var.c = null;
                fi4Var.a();
            }
            fi4Var.f = v0;
            fi4Var.n = false;
            spannableStringBuilder3.setSpan(fi4Var, 0, spannableStringBuilder3.length(), 0);
            eq8Var3.b.setText(qf6.V(null, null, 2131744836, spannableStringBuilder3));
            eq8Var3.d.setVisibility(8);
            ImageView imageView3 = eq8Var3.c;
            imageView3.setImageResource(2131231882);
            uub.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(eq8Var3, sye.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            b61 b61Var = new b61(this.A0, parentActivity, true);
            b61Var.setOnClickListener(new wz(yx0Var, (byte) 1));
            b61Var.i(q0b.f2(qf6.M0(2131743527, null)), false, true);
            linearLayout.addView(b61Var, sye.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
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
        ah7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (oe2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = h06.p1;
        h06.z0(parentActivity, this, c41.b0(this), z2);
        if (!z || this.P4 != -1) {
            f4();
            gx8 gx8Var = this.d;
            if (gx8Var != null) {
                gx8Var.f();
            }
        }
        if (eVar instanceof cw1) {
            ((cw1) eVar).Wb(false, true);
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
        o6a[] o6aVarArr = new o6a[1];
        Rect rect = pl.Q;
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            Drawable rightDrawable = pt1Var.getRightDrawable();
            pt1 pt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(pt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(pt1Var2.getRightDrawable().getBounds());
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
        int b = yze.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        zv8 zv8Var = new zv8(this, this, parentActivity, valueOf, i2, this.A0, i3, o6aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            zv8Var.setExpireDateHint(vh3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            zv8Var.setSelected(l2);
        } else {
            cm cmVar = this.G;
            if (cmVar != null) {
                Drawable drawable = cmVar.f[0];
                if (drawable instanceof em) {
                    l = Long.valueOf(((em) drawable).h());
                    zv8Var.setSelected(l);
                }
            }
            l = null;
            zv8Var.setSelected(l);
        }
        zv8Var.setSaveState(3);
        zv8Var.y(this.G, this.f);
        aw8 aw8Var = new aw8(this, zv8Var);
        this.T5 = aw8Var;
        o6aVarArr[0] = aw8Var;
        int[] iArr = new int[2];
        pt1 pt1Var3 = this.f;
        if (pt1Var3 != null) {
            pt1Var3.getLocationOnScreen(iArr);
        }
        o6aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        o6aVarArr[0].a();
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F2(TLRPC.User user, String str, boolean z, boolean z2) {
        ppb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void F3() {
        int i = 0;
        this.O.L0.setReordering(false);
        qw8 qw8Var = this.O;
        rma rmaVar = qw8Var.L0;
        if (qw8Var.y1 != null && rmaVar != null) {
            boolean p0 = qw8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = rmaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = uoa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(pl.M(69.0f)).setDuration(180L).setInterpolator(k63.h).withEndAction(new x96(this, (byte) 17)).start();
        c41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void G1() {
        pd9 pd9Var;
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
                    pd9Var = null;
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
                    iv8 iv8Var = this.a;
                    View G = iv8Var.G(view);
                    if (G != null) {
                        pd9Var = iv8Var.U(G);
                    }
                    pd9Var = (wb9) pd9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (pd9Var != null) {
                    i = pd9Var.b();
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
                    a = yze.a((-top) / pl.M(12.0f), 0.0f, 1.0f);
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
                    wb9 wb9Var = (wb9) this.a.L(i4);
                    if (wb9Var != null && wb9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new yu8(this, (byte) 1));
                        arrayList.add(ofFloat);
                    }
                    J1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.U5 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.U5.setInterpolator(k63.f);
                    this.U5.addListener(new vv8(this, (byte) 1));
                    this.U5.setDuration(150L);
                    this.U5.start();
                    es7.e().k(es7.u4, Boolean.TRUE);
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
        ah7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void G3() {
        int v0;
        int v02;
        if (!this.q2) {
            tv8 tv8Var = this.r;
            if (tv8Var != null) {
                Object tag = tv8Var.getTag();
                boolean z = tag instanceof Integer;
                tv8 tv8Var2 = this.r;
                if (z) {
                    tv8Var2.setTextColor(A1(wtb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    tv8Var2.setTextColor(A1(wtb.v0(wtb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = wtb.v0(wtb.gd, this.A0);
                }
                drawable.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            }
            iz9 iz9Var = this.L;
            if (iz9Var != null) {
                iz9Var.b(wtb.v0(wtb.h8, this.A0));
            }
            pt1 pt1Var = this.f;
            if (pt1Var != null) {
                pt1Var.setTextColor(wtb.v0(wtb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.n6 == null) {
                    i = wtb.v0(wtb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 != null) {
                    v0 = 553648127;
                } else {
                    v0 = wtb.v0(wtb.f8, this.A0);
                }
                aVar2.K(v0, false);
            }
        }
        M3();
        m4();
    }

    public final void H1() {
        int i;
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            if (!this.X5 && this.W5 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            qw8Var.setPagesVisibleOverscanTop(i);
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
                    gx8 gx8Var = this.d;
                    if (i3 >= gx8Var.e.O2) {
                        break;
                    }
                    pd9 a = gx8Var.a(null, gx8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((d2() + i4) + i2));
                iv8 iv8Var = this.a;
                iv8Var.setPadding(0, iv8Var.getPaddingTop(), 0, max);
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
        b66 b66Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            ku8 ku8Var = this.a0;
            boolean z = this.G1;
            ku8Var.e = z;
            if (z && this.J1 == 2 && (b66Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * b66Var.getHeight());
                this.a0.setAlpha(this.T1);
                ku8 ku8Var2 = this.a0;
                ku8Var2.x = pl.M(74.0f);
                ku8Var2.setTranslationY(this.a.getMeasuredWidth());
                ku8Var2.invalidate();
            } else {
                ku8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - pl.M(f);
                float min = Math.min(pl.M(74.0f), M - f2);
                ku8 ku8Var3 = this.a0;
                ku8Var3.x = min;
                ku8Var3.setTranslationY(M - min);
                ku8Var3.invalidate();
            }
            ImageView imageView = this.P0;
            if (imageView != null && imageView.getTag() != null) {
                this.a0.getClass();
                if (this.P0.getVisibility() == 0) {
                    this.P0.setVisibility(8);
                }
                if (this.P0.getTag() instanceof r7) {
                    ((r7) this.P0.getTag()).setAlpha(1.0f);
                }
            }
        }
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
            tv8 tv8Var = this.r;
            if (tv8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = tv8Var.getAlpha();
            }
            this.y6 = alpha;
        } else {
            int i = (this.e1 > ygc.h(this.currentAccount).n ? 1 : (this.e1 == ygc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.y6 = (1.0f - f3) * f2;
            } else {
                this.y6 = f2 * f3;
            }
        }
        if (this.e1 == ygc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = pl.M(28.0f) * this.y6;
            tv8 tv8Var2 = this.r;
            if (tv8Var2 != null) {
                tv8Var2.setTranslationX(g2(this.C6, this.E6));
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
        rx8 rx8Var = this.G6;
        if (rx8Var != null) {
            rx8Var.e = 1.0f - f;
            rx8Var.invalidateSelf();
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
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        tv8 tv8Var = this.r;
        if (!this.X5) {
            f4 = f2;
        }
        tv8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            ira iraVar = this.U0;
            if (iraVar.G.getWidth() != 0 && !iraVar.e.isFocused()) {
                iraVar.e.requestFocus();
                pl.G3(iraVar.e);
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
        ira iraVar2 = this.T0;
        if (iraVar2 != null) {
            iraVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.F(z2);
        ira iraVar3 = this.T0;
        if (iraVar3 != null) {
            iraVar3.setAlpha(f2);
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

    @Override
    public final void J(float f) {
        rf5 rf5Var = this.h0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void J1() {
        boolean z;
        c1b c1bVar = this.T;
        if (c1bVar != null) {
            if (!this.X5 && this.d6) {
                z = true;
            } else {
                z = false;
            }
            c1bVar.setVisibility(z);
        }
    }

    public final void J2() {
        y97.b(getParentActivity(), this.currentAccount, a(), true, null, new x96(this, (byte) 24), this.A0);
    }

    public final void J3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            qw8 qw8Var = this.O;
            if (qw8Var != null && qw8Var.isAttachedToWindow()) {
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
        boolean x0 = uoa.x0(this.O.getClosestTab());
        if (i == this.M6 && x0 == this.N6) {
            return;
        }
        this.M6 = i;
        this.N6 = x0;
        if (x0) {
            b61[] b61VarArr = this.C5;
            if (i > 0) {
                b61VarArr[0].i(qf6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                b61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && ah7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(qf6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void K2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, pt1 pt1Var) {
        er5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            l11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        qq8 qq8Var = new qq8(this, this.currentAccount, user, null, null, this.A0);
        pt1Var.getLocationOnScreen(new int[2]);
        qq8Var.m2 = pt1Var.i0;
        qq8Var.n2 = pt1Var.j0;
        qq8Var.q2 = pt1Var.getScaleX();
        qq8Var.o2 = pt1Var.getLeft();
        qq8Var.p2 = pt1Var.getTop();
        qq8Var.r2 = pt1Var;
        Drawable rightDrawable = pt1Var.getRightDrawable();
        cm cmVar = this.G;
        if (rightDrawable == cmVar && cmVar != null) {
            Drawable drawable = cmVar.f[0];
            if (drawable instanceof em) {
                qq8Var.q2 *= 0.98f;
                TLRPC.Document document = ((em) drawable).e;
                if (document != null) {
                    bf0 bf0Var = new bf0(getParentActivity());
                    cmb d = nr3.d(document.thumbs, wtb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = er5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && u87.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = er5.b(document);
                        str = "160_160";
                    }
                    er5 er5Var = b;
                    String str2 = str;
                    bf0Var.setLayerNum(7);
                    bf0Var.setRoundRadius(pl.M(4.0f));
                    bf0Var.k(er5Var, str2, er5.c(x, document), "140_140", d, document);
                    if (((em) this.G.f[0]).c()) {
                        bf0Var.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        qq8Var.t2 = u87.j1(document);
                    } else {
                        qq8Var.t2 = u87.j1(document);
                    }
                    qq8Var.s2 = bf0Var;
                    qq8Var.v2 = true;
                }
            }
        }
        showDialog(qq8Var);
    }

    public final void K3() {
        boolean z;
        gk5 gk5Var = this.I6;
        if (gk5Var != null) {
            float f = 0.0f;
            gk5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-gk5Var.getPaddingLeft()));
            float U1 = pl.U1(this.m2, this.n2);
            gk5 gk5Var2 = this.I6;
            gk5Var2.setTranslationY(((this.f.getY() + (-gk5Var2.getPaddingBottom())) - pl.M(24.0f)) + pl.W1(U1, pl.M(6.0f), -pl.M(12.0f)));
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
            op8.t(animate.alpha(f), k63.g, 200L);
        }
    }

    public final void L1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.L1(boolean):void");
    }

    public final void L2(boolean z) {
        boolean z2;
        boolean c0 = oe2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        rj.r(this, false, chat, null, false, z2, z, !c0, new lu8(this, (byte) 11));
    }

    public final void L3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231869);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231870);
            drawable.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.X6 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232177);
            drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new ca8(drawable, drawable2, pl.M(1.0f), -pl.M(1.0f)));
        }
    }

    public final void M1(Context context) {
        int i;
        this.a1 = new y70(context, this.T0.getPopupLayout().getSwipeBack(), new gw8(this, (byte) 0), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = wtb.v0(wtb.n6, this.A0);
            y70 y70Var = this.a1;
            oa6 oa6Var = (oa6) y70Var.e;
            if (oa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) qf6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pl.M2(qf6.M0(2131753832, null), v0, new f00(y70Var, (byte) 6)));
                oa6Var.setText(spannableStringBuilder);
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
        oyb a = oyb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, qf6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        I3();
    }

    public final void M3() {
        N3(this.m6);
    }

    public final void N1() {
        if (this.fragmentView != null && this.v6 && this.z2 != null && getParentActivity() != null) {
            yx8 yx8Var = this.H6;
            if (yx8Var != null) {
                yx8Var.b(this.z2);
                this.H6.invalidate();
                return;
            }
            yx8 yx8Var2 = new yx8(this, this.z2);
            this.H6 = yx8Var2;
            ((FrameLayout) this.fragmentView).addView(yx8Var2, sye.e(-1, -1, 55));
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
        qg7 qg7Var = this.n6;
        if (qg7Var != null) {
            S0 = mo2.f(0.25f, qg7Var.m(wtb.I.o()), -1);
        } else {
            S0 = pl.S0(this.W5, 1.0f, wtb.v0(wtb.qi, this.A0), wtb.v0(wtb.Fj, this.A0));
        }
        int f2 = mo2.f(f, S0, -1);
        int i = wtb.Fj;
        int f3 = mo2.f(Math.max(this.W5, this.G5), f2, wtb.v0(i, this.A0));
        cm cmVar = this.G;
        if (cmVar != null) {
            cmVar.k(Integer.valueOf(f3));
        }
        cm cmVar2 = this.H;
        if (cmVar2 != null) {
            cmVar2.k(Integer.valueOf(mo2.f(this.W5, mo2.f(f, S0, -1711276033), wtb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    public final void O1(Context context) {
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            pl.D2(braVar);
        }
        fw8 fw8Var = new fw8(this, context, this.A0);
        this.simpleActionBar = fw8Var;
        fw8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wg0(this, (byte) 5));
        boolean z = this.J0;
        bra braVar2 = this.simpleActionBar;
        if (z) {
            braVar2.setBackButtonImage(2131232505);
            this.simpleActionBar.setBackButtonContentDescription(qf6.M0(2131746214, null));
        } else {
            braVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 3));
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
        pt1 pt1Var;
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
        iv8 iv8Var = this.a;
        if (iv8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        l4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            iv8 iv8Var2 = this.a;
            if (this.Q1 > d2() && this.Q1 < (X1() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            iv8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            C1();
            return;
        }
        int d2 = d2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (oe2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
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
            float translationY = this.actionBar.getTranslationY() + (ep9.u(D1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - pl.M(21.0f));
            if (!this.G1) {
                vz8 vz8Var = this.u0;
                if (vz8Var != null) {
                    f12 = -pl.M(29.0f);
                    pr7 pr7Var = vz8Var.n;
                    if (pr7Var != null && pr7Var.c) {
                        f12 = pr7Var.e.centerY();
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
                float d = x07.d(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - e2(), 1.0f, 0.0f);
                this.i2 = d;
                f3 = 18.0f;
                this.c2 = (pl.T1(2.2857144f, 3.2857144f, Math.min(1.0f, d * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                uv8 uv8Var = this.v0;
                if (uv8Var != null) {
                    uv8Var.invalidate();
                }
                rz8 rz8Var = this.w0;
                if (rz8Var != null) {
                    rz8Var.invalidate();
                }
                float min = Math.min(pl.O(2000.0f), Math.max(pl.O(1100.0f), Math.abs(this.j2))) / pl.O(1100.0f);
                X1();
                boolean z3 = this.p2;
                int i8 = es7.u4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean q2 = q2();
                            ira iraVar = this.T0;
                            if (!q2) {
                                iraVar.S(21);
                            } else {
                                iraVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        ira iraVar2 = this.U0;
                        if (iraVar2 != null) {
                            iraVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        es7.e().k(i8, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = pl.U1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        uv8 uv8Var2 = this.v0;
                        if (uv8Var2 != null && !uv8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new ya4((byte) 1));
                            this.k2.setDuration((((1.0f - U12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(k63.j);
                            this.k2.setDuration(((1.0f - U12) * 250.0f) / min);
                        }
                        this.k2.addListener(new vv8(this, (byte) 4));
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
                        es7.e().k(i8, Boolean.TRUE);
                        ira iraVar3 = this.T0;
                        if (iraVar3 != null) {
                            iraVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        ira iraVar4 = this.U0;
                        if (iraVar4 != null) {
                            iraVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = pl.U1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(k63.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((U1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(wtb.v0(wtb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof jjc;
                            rv8 rv8Var = this.f0;
                            if (z5) {
                                rv8Var.b0 = false;
                            } else {
                                rv8Var.b0 = true;
                                rv8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new vv8(this, (byte) 5));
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
                this.f.setPivotY(pt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = pl.W1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                uv8 uv8Var3 = this.v0;
                if (uv8Var3 != null) {
                    uv8Var3.setExpandProgress(1.0f);
                }
                rz8 rz8Var2 = this.w0;
                if (rz8Var2 != null) {
                    rz8Var2.setExpandProgress(1.0f);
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
                rv8 rv8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                rv8Var2.I = f16;
                rv8Var2.J = f17;
                rv8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = wtb.v0(wtb.v8, this.A0);
                }
                aVar.L(mo2.f(this.T1, v0, -1), false);
                iz9 iz9Var = this.L;
                if (iz9Var != null) {
                    iz9Var.b(mo2.f(this.T1, wtb.v0(wtb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.n6 == null) {
                        i11 = mo2.f(this.T1, wtb.v0(wtb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                e63 e63Var = this.J;
                if (e63Var != null) {
                    e63Var.a(this.T1);
                    this.f.invalidate();
                }
                e63 e63Var2 = this.K;
                if (e63Var2 != null) {
                    e63Var2.a(this.T1);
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
                    vz8 vz8Var2 = this.u0;
                    if (vz8Var2 != null) {
                        f5 = vz8Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = pl.T1(f5, 96.0f, D1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - D1;
                }
                ku8 ku8Var = this.a0;
                if (ku8Var != null) {
                    if (this.G1) {
                        ku8Var.setAlpha(this.T1);
                    } else {
                        ku8Var.setAlpha(f6);
                    }
                }
                uv8 uv8Var4 = this.v0;
                if (uv8Var4 != null) {
                    uv8Var4.invalidate();
                }
                rz8 rz8Var3 = this.w0;
                if (rz8Var3 != null) {
                    rz8Var3.h = this.G1;
                    float l = Utilities.l((D1 - 0.3f) / 0.7f);
                    if (rz8Var3.f != l) {
                        rz8Var3.f = l;
                        rz8Var3.invalidate();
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
                    vv8 vv8Var = this.e6;
                    valueAnimator4.removeListener(vv8Var);
                    this.k2.addListener(vv8Var);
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
                this.f2 = en4.z(1.0f, this.T1, 0.0f, (pl.M(7.0f) * D1) + pl.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(pl.p * 11.0f)) * D1) + f18 + pl.M(24.0f);
                if (this.G1) {
                    f9 = (this.k6 - pl.M(109.0f)) + pl.M(48.0f);
                } else {
                    f9 = -pl.O(46.0f);
                }
                rx8 rx8Var = this.G6;
                if (rx8Var != null) {
                    rx8Var.setAlpha((int) (255.0f * D1));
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
        rf5 rf5Var = this.h0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(0.0f);
    }

    public final void P2(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.P2(int, float, boolean):void");
    }

    public final void P3() {
        if (!this.q1 && oe2.c0(this.F2)) {
            fu7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new lg2(notificationsController, -this.f1, new dv8(this, (byte) 0), (byte) 6));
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
        ofFloat.addUpdateListener(new yu8(this, (byte) 2));
        this.q6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.q6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.q6.addListener(new vv8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void Q3(float f) {
        hx8 hx8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((hx8Var = this.N) != null && (valueAnimator = hx8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        tx8 tx8Var = this.d1;
        if (tx8Var != null) {
            tx8Var.F.setTranslate(0.0f, this.b2 - tx8Var.y);
            tx8 tx8Var2 = this.d1;
            RadialGradient radialGradient = tx8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(tx8Var2.F);
            }
            this.d1.invalidate();
        }
        O3();
        H3();
        a4();
    }

    @Override
    public final void R() {
        moa moaVar;
        qw8 qw8Var = this.O;
        if (qw8Var != null && (moaVar = this.R) != null) {
            qw8Var.setNewMediaCounts(moaVar.c);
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
        dy5 K = dy5.K(this, view);
        K.Z(this.a.Z0(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232111, qf6.M0(2131751724, null), new x96(this, (byte) 5), z);
        K.b(2131232124, qf6.M0(2131751292, null), new x96(this, (byte) 6), false);
        K.b(2131232116, qf6.M0(2131746035, null), new oi7(this, i, (byte) 9), true);
        K.c0();
    }

    public final void R2(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !ah7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new x96(this, (byte) 26), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rj.r(this, false, chat, X1, z2, true, false, true, new fv8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (c41.a(this)) {
                    c41.d(this, false).j();
                }
            } else if (this.l1) {
                rj.g0(this, this.e1, X1, null, this.E2, false, null, new bg1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = qf6.M0(2131753677, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(qf6.a0("AreYouSureBlockContact2", null, 2131754104, jx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(qf6.M0(2131753678, null), new lu8(this, (byte) 10));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, this.A0);
                }
            }
        }
    }

    public final void R3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        vz8 vz8Var = this.u0;
        float f = 1.0f;
        if (z) {
            vz8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            vz8 vz8Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            vz8Var2.setVisibility(i);
        } else {
            vz8Var.setHideProgress(this.d2);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = pl.T1(1.0f, 0.0f, pl.z1(f2, 0.0f, 0.5f));
            }
            uv8Var.setAlpha(f);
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
                String M0 = qf6.M0(2131751724, null);
                String M02 = qf6.M0(2131743831, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = ty7.k0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = qf6.M0(2131746379, null);
                        M02 = qf6.M0(2131752734, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = qf6.M0(2131746374, null);
                        M02 = qf6.M0(2131752666, null);
                    } else if (i == this.M3) {
                        str = mhc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = qf6.M0(2131746392, null);
                        M02 = qf6.M0(2131743304, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = qf6.M0(2131747009, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.d0(this.w2.birthday);
                        M02 = qf6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = qf6.M0(2131753706, null);
                    }
                }
                dy5 K = dy5.K(this, view);
                K.Z(this.a.Z0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232428, qf6.M0(2131746370, null), new x96(this, (byte) 7), false);
                    }
                    K.b(2131232221, qf6.M0(2131746372, null), new x96(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232111, M0, new bb8(this, str, M02, (byte) 11), false);
                }
                if (i == this.P3) {
                    K.b(2131232124, qf6.M0(2131746378, null), new x96(this, (byte) 10), false);
                    K.b(2131232116, qf6.M0(2131746377, null), new Runnable(this) {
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
                                    String M03 = qf6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = qf6.M0(2131752736, null);
                                    alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = qf6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = qf6.M0(2131752668, null);
                                    alertDialog$Builder2.j(qf6.M0(2131746035, null), new nd() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232124, qf6.M0(2131746373, null), new x96(this, (byte) 11), false);
                    K.b(2131232116, qf6.M0(2131746371, null), new Runnable(this) {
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
                                    String M03 = qf6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = qf6.M0(2131752736, null);
                                    alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = qf6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = qf6.M0(2131752668, null);
                                    alertDialog$Builder2.j(qf6.M0(2131746035, null), new nd() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232124, qf6.M0(2131746334, null), new x96(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231901, qf6.M0(2131746360, null), new x96(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232124, qf6.M0(2131746439, null), new Runnable(this) {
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
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), userFull2.birthday, new v65(profileActivity, userFull2, (byte) 21), new x96(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = qf6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M03;
                                        qdVar.U = qf6.M0(2131753703, null);
                                        alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qf6.M0(2131746396, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = qf6.M0(2131746397, null);
                                        alertDialog$Builder2.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232116, qf6.M0(2131746035, null), new Runnable(this) {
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
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), userFull2.birthday, new v65(profileActivity, userFull2, (byte) 21), new x96(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = qf6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M03;
                                        qdVar.U = qf6.M0(2131753703, null);
                                        alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qf6.M0(2131746396, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = qf6.M0(2131746397, null);
                                        alertDialog$Builder2.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && oe2.K(M03, false) != null) {
                            K.b(2131232111, qf6.M0(2131746395, null), new ns8(this, M03, (byte) 8), false);
                        }
                        K.b(2131232124, qf6.M0(2131746398, null), new x96(this, (byte) 8), false);
                        K.b(2131232116, qf6.M0(2131746035, null), new Runnable(this) {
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
                                        profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), userFull2.birthday, new v65(profileActivity, userFull2, (byte) 21), new x96(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = qf6.M0(2131753702, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M032;
                                        qdVar.U = qf6.M0(2131753703, null);
                                        alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.a7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qf6.M0(2131746396, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.S = M04;
                                        qdVar2.U = qf6.M0(2131746397, null);
                                        alertDialog$Builder2.j(qf6.M0(2131746035, null), new nd() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.a7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 3));
                                                        profileActivity2.Z3(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                        profileActivity.showDialog(qdVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232124, qf6.M0(2131746391, null), new x96(this, (byte) 13), false);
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
                brc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            me2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    zz5.y0(getParentActivity(), -chat.id, accountInstance, new o98(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            brc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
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
        pd9 pd9Var;
        View view;
        if ((this.J0 || (!pl.Q1() && !this.o2)) && this.f0.getImageReceiver().E() && !pl.C1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                pd9Var = null;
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
                iv8 iv8Var = this.a;
                View G = iv8Var.G(view);
                if (G != null) {
                    pd9Var = iv8Var.U(G);
                }
                if (pd9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(pd9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), k63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void T2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && mhc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                a10.v(qf6.a0(null, null, 2131743381, vh3.s(a())), c41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            ik5.h.a();
        }
        showDialog(new i15(getParentActivity(), this.currentAccount, a(), null, null));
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
                a = yze.a(1.0f - (this.Q1 / X1), 0.0f, 1.0f);
            } else {
                a = yze.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            pt1 pt1Var = this.f;
            if (pt1Var != null) {
                pt1Var.setTextColor(this.J5);
            }
            tv8 tv8Var = this.r;
            if (tv8Var != null) {
                tv8Var.setTextColor(this.K5);
            }
            M3();
            if (z3) {
                es7.e().k(es7.u4, Boolean.TRUE);
            }
            tx8 tx8Var = this.d1;
            if (tx8Var != null) {
                tx8Var.invalidate();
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
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new tv6(this, z, zArr, (byte) 15), new ig(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        es7.e().k(es7.L4, new Object[0]);
    }

    public final void U3() {
        qw8 qw8Var = this.O;
        if (qw8Var != null && this.b6 != 0) {
            int topPanelShift = qw8Var.getTopPanelShift();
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
        pl.e3(new aj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean V1() {
        so5 so5Var;
        if (this.J1 != 0 && (so5Var = this.parentLayout) != null && so5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof cw1)) {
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
            qw8 qw8Var = this.O;
            int i = 0;
            if (qw8Var != null && qw8Var.getParent() == this.a && this.O.isAttachedToWindow()) {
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
        qw8 qw8Var = this.O;
        if (qw8Var != null && this.r != null) {
            int closestTab = qw8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        x3(qf6.M0(2131745122, null));
                    } else {
                        x3(qf6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        x3(qf6.G(i2, "Photos", new Object[0]) + ", " + qf6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    x3(qf6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    x3(qf6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    x3(qf6.M0(2131750783, null));
                } else {
                    x3(qf6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    x3(qf6.M0(2131743159, null));
                } else {
                    x3(qf6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    x3(qf6.M0(2131745124, null));
                } else {
                    x3(qf6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    x3(qf6.M0(2131748062, null));
                } else {
                    x3(qf6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    x3(qf6.M0(2131754875, null));
                } else {
                    x3(qf6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                x3(qf6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                x3(this.r.getText());
            } else if (closestTab != 8 && !uoa.x0(closestTab)) {
                if (closestTab == 13) {
                    x3(this.O.Q(true));
                } else if (closestTab == 9) {
                    x3(qf6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    cg7 L0 = ah7.s1(this.currentAccount).L0(a());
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
                    x3(qf6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    xy9 F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            wy9 wy9Var = (wy9) arrayList.get(i10);
                            if (wy9Var.a == a) {
                                i = wy9Var.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    x3(qf6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    sla slaVar = this.O.b0;
                    if (slaVar != null) {
                        i3 = slaVar.getGiftsCount();
                    }
                    x3(qf6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        x3(qf6.M0(2131745116, null));
                    } else {
                        x3(qf6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                qw8 qw8Var2 = this.O;
                if (z) {
                    x3(qw8Var2.Q(false));
                } else if (qw8Var2.Y(closestTab) > 0) {
                    x3(qf6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    x3(qf6.M0(2131746339, null));
                }
            }
        }
    }

    public final void W1() {
        if (this.a == null) {
            return;
        }
        float v = dq1.v(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = v;
        if (this.G1) {
            v = pl.T1(this.k6, v, this.T1);
            this.a2 = v;
        }
        this.Y.setTranslationX(v);
    }

    public final void W2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, mhc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", mhc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, oe2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", oe2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, qf6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void W3() {
        if (this.simpleActionBar != null && this.M5 != null) {
            by8 by8Var = this.O5;
            if (by8Var != null) {
                float f2 = f2();
                if (by8Var.l != f2) {
                    by8Var.l = f2;
                    by8Var.a();
                }
            }
            int f = mo2.f(f2(), this.I5, wtb.v0(wtb.G6, this.A0));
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
            presentFragment(new c59(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (mhc.c(this.w2)) {
                a10.v(qf6.a0(null, null, 2131743381, vh3.s(this.e1)), c41.b0(this), 2131624012, 36);
            } else {
                showDialog(new i15(getParentActivity(), this.currentAccount, this.e1, null, null));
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
        qw8 qw8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.X5 && ((qw8Var = this.O) == null || !qw8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            ira iraVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            v3(iraVar, z3, z);
            ira iraVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            v3(iraVar2, z4, z);
            ira iraVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            v3(iraVar3, z5, z);
            qw8 qw8Var2 = this.O;
            if (qw8Var2 != null && qw8Var2.J != null && qw8Var2.h0(qw8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            ira iraVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            v3(iraVar4, z2, z7);
            qw8 qw8Var3 = this.O;
            if (qw8Var3 != null) {
                boolean z10 = this.X5;
                if (z && !z6) {
                    z8 = true;
                }
                if (qw8Var3.s2 != z10) {
                    qw8Var3.s2 = z10;
                    qw8Var3.C(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean Y() {
        return this.A1;
    }

    public final int Y1(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof jjc) {
            return ((jjc) imageReceiver.t()).a.a();
        }
        return pl.p(this.f0.getImageReceiver().n());
    }

    public final void Y2() {
        boolean z;
        l79 l79Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = ygc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    ur5 ur5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ur5Var.n(z, new x96(this, (byte) 25), new jf8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    ku8 ku8Var = this.a0;
                    if (ku8Var != null) {
                        hu8 i = ku8.i(14, ku8Var.a);
                        if (i != null && (l79Var = i.k) != null) {
                            l79Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    qqb qqbVar = this.N2;
                    if (qqbVar != null) {
                        qqbVar.getImageView().d();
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
            if (mhc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            a8 a8Var = this.X0;
            if (z) {
                i = 2131231916;
            } else {
                i = 2131231917;
            }
            a8Var.setIcon(i);
            a8 a8Var2 = this.X0;
            if (z) {
                i2 = 2131746334;
            } else {
                i2 = 2131746333;
            }
            a8Var2.setText(qf6.M0(i2, null));
            a8 a8Var3 = this.W0;
            if (mhc.p(X1) == null) {
                i3 = 8;
            }
            a8Var3.setVisibility(i3);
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
        Bundle k = zt2.k("addToGroup", true);
        k.putLong("chatId", this.F2.id);
        ng5 ng5Var = new ng5(k);
        TLRPC.ChatFull chatFull = this.v2;
        ng5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            bm6 bm6Var = new bm6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                bm6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ng5Var.K = bm6Var;
        }
        ng5Var.y = new lu8(this, (byte) 9);
        presentFragment(ng5Var);
    }

    public final void Z3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                c4(false);
            }
            f4();
        } else if (!z2 && this.a.isInLayout()) {
            iv8 iv8Var = this.a;
            if (!iv8Var.H) {
                return;
            }
            iv8Var.post(new r88((byte) 2, this, z));
        } else {
            tw8 tw8Var = new tw8(this);
            tw8Var.a = this.O2;
            tw8Var.e(tw8Var.b);
            ArrayList arrayList = tw8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = tw8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            tw8Var.f = this.x4;
            tw8Var.g = this.y4;
            if (z) {
                c4(false);
            }
            j3();
            f4();
            tw8Var.e(tw8Var.c);
            try {
                b38.a(tw8Var, true).c(this.d);
            } catch (Exception e) {
                ve4.g(e, true);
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
        bm6 bm6Var;
        final int i;
        if (!this.B1 && (bm6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (bm6Var.m() != 0 && z) {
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
                    pl.f3(new ou8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.K6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.li));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.h8));
        hashSet.add(Integer.valueOf(wtb.si));
        hashSet.add(Integer.valueOf(wtb.mi));
        hashSet.add(Integer.valueOf(wtb.gd));
        hashSet.add(Integer.valueOf(wtb.f8));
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
                    es7 notificationCenter = getNotificationCenter();
                    int i = es7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                cw1 cw1Var = new cw1(bundle);
                iw6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                cw1Var.aa = document;
                cw1Var.ba = false;
                presentFragment(cw1Var, z);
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
                presentFragment(new cw1(bundle));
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
                i2 = en4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = en4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new vo1(arrayList, (byte) 1))));
        } catch (Exception e) {
            ve4.g(e, true);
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
    public final android.view.View createView(android.content.Context r57) {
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
                iw8 iw8Var = new iw8(3, (byte) 0);
                iw8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                iw8Var.V0 = false;
                iw8Var.G0(new u87(ygc.t0, tL_message, false, false));
                presentFragment(iw8Var);
                return;
            }
            boolean z2 = e21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void d4() {
        CharSequence charSequence;
        tv8 tv8Var = this.r;
        if (tv8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.B6 || (charSequence = this.A6) == null)) {
                charSequence = this.z6;
            }
            if (tv8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                O2(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        gx8 gx8Var;
        boolean z;
        so5 so5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        iv8 iv8Var;
        iv8 iv8Var2;
        wb9 wb9Var;
        if (i != es7.E5 && i != es7.q3) {
            boolean z3 = true;
            int i3 = 0;
            r3 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = ah7.u5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        e4(true);
                    }
                    if ((intValue & 1024) != 0 && (iv8Var2 = this.a) != null && (wb9Var = (wb9) iv8Var2.M(this.H3, false)) != null) {
                        this.d.t(wb9Var, this.H3);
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
                    if (objArr3 != null && (iv8Var = this.a) != null) {
                        int childCount = iv8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof vgc) {
                                ((vgc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == es7.g1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    c4(true);
                    e4(false);
                }
            } else if (i != es7.N && i != es7.b1) {
                if (i == es7.a0) {
                    if (this.j1) {
                        pl.e3(new ns8(this, objArr, (byte) 12));
                    }
                } else if (i == es7.Y) {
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
                } else if (i == es7.g0) {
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
                } else if (i == es7.v2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && oe2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = ah7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            qw8 qw8Var = this.O;
                            if (qw8Var != null) {
                                qw8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    L1(false);
                                }
                            }
                            uv8 uv8Var = this.v0;
                            if (uv8Var != null && (chatFull3 = this.v2) != null) {
                                uv8Var.setStories(chatFull3.stories);
                            }
                            rz8 rz8Var = this.w0;
                            if (rz8Var != null) {
                                rz8Var.a();
                            }
                            rv8 rv8Var = this.f0;
                            if (rv8Var != null) {
                                rv8Var.setHasStories(N2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = e21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                ku8 ku8Var = this.a0;
                                if (ku8Var != null) {
                                    ku8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == es7.T) {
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
                        sv8 sv8Var = this.o0;
                        if (sv8Var != null && !this.q1) {
                            sv8Var.setChatInfo(this.v2);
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
                        uv8 uv8Var2 = this.v0;
                        if (uv8Var2 != null && (chatFull = this.v2) != null) {
                            uv8Var2.setStories(chatFull.stories);
                        }
                        rz8 rz8Var2 = this.w0;
                        if (rz8Var2 != null) {
                            rz8Var2.a();
                        }
                        rv8 rv8Var2 = this.f0;
                        if (rv8Var2 != null) {
                            rv8Var2.setHasStories(N2());
                        }
                        qw8 qw8Var2 = this.O;
                        if (qw8Var2 != null) {
                            qw8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == es7.s) {
                    removeSelfFromStack(true);
                } else if (i == es7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (so5Var = this.parentLayout) != null && so5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == es7.D0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        Z3(false, false);
                    }
                } else if (i == es7.E0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        c1b c1bVar = this.T;
                        if (c1bVar != null) {
                            c1bVar.set(userFull.stars_rating);
                        }
                        uv8 uv8Var3 = this.v0;
                        if (uv8Var3 != null) {
                            uv8Var3.setStories(this.w2.stories);
                        }
                        rz8 rz8Var3 = this.w0;
                        if (rz8Var3 != null) {
                            rz8Var3.a();
                        }
                        rv8 rv8Var3 = this.f0;
                        if (rv8Var3 != null) {
                            rv8Var3.setHasStories(N2());
                        }
                        qw8 qw8Var3 = this.O;
                        if (qw8Var3 != null) {
                            qw8Var3.setUserInfo(this.w2);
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
                            qw8 qw8Var4 = this.O;
                            if (qw8Var4 != null) {
                                qw8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                moa moaVar = this.R;
                                if (moaVar == null || moaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    O2(true);
                                }
                            }
                        }
                        I3();
                        k4();
                        if (this.x2 == null && !s2()) {
                            ey8 ey8Var = new ey8(this.currentAccount);
                            this.x2 = ey8Var;
                            x96 x96Var = new x96(this, (byte) 18);
                            if (ey8Var.c) {
                                x96Var.run();
                            } else {
                                ey8Var.h.add(x96Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!s2()) {
                            vx8 vx8Var = this.z2;
                            vx8 c = vx8.c(this.currentAccount, this.w2, vx8Var);
                            this.z2 = c;
                            if (c != vx8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                x96 x96Var2 = new x96(this, (byte) 19);
                                if (c.b) {
                                    x96Var2.run();
                                } else {
                                    c.h.add(x96Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean o2 = o2();
                            ira iraVar = this.T0;
                            if (o2) {
                                iraVar.S(44);
                            } else {
                                iraVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != es7.k0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                u87 u87Var = (u87) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = u87Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (gx8Var = this.d) != null) {
                                        gx8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == es7.l4) {
                        iv8 iv8Var3 = this.a;
                        if (iv8Var3 != null) {
                            iv8Var3.m1();
                        }
                    } else if (i == es7.A4) {
                        Z3(false, false);
                    } else if (i == es7.s1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        f4();
                        gx8 gx8Var2 = this.d;
                        if (gx8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                gx8Var2.f();
                            }
                        }
                    } else if (i == es7.t5) {
                        if (this.q1) {
                            e4(false);
                        }
                    } else if (i == es7.D1) {
                        qx8 qx8Var = this.e;
                        if (qx8Var != null) {
                            qx8Var.c = qx8.I(this);
                            this.e.w.clear();
                            this.e.K();
                            qx8 qx8Var2 = this.e;
                            qx8Var2.J(qx8Var2.E);
                        }
                    } else if (i == es7.c0) {
                        e4(false);
                    } else if (i != es7.y5 && i != es7.I5) {
                        if (i == es7.j3) {
                            ira iraVar2 = this.T0;
                            if (iraVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                iraVar2.Q(20, z3);
                            }
                            L3();
                        } else if (i == es7.i5) {
                            L3();
                        } else if (i == es7.z3) {
                            Z3(false, false);
                        } else if (i == es7.D3) {
                            Z3(false, false);
                        } else if (i == es7.E3) {
                            Z3(false, false);
                        } else if (i == es7.y1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                so5 so5Var2 = this.parentLayout;
                                if (so5Var2 != null && so5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == es7.g3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                f4();
                                W();
                                gx8 gx8Var3 = this.d;
                                if (gx8Var3 != null) {
                                    gx8Var3.f();
                                }
                            }
                        } else if (i == es7.H3) {
                            if (((Long) objArr[0]).longValue() == a() && !s2()) {
                                if (this.N4 < 0) {
                                    f4();
                                    W();
                                    gx8 gx8Var4 = this.d;
                                    if (gx8Var4 != null) {
                                        gx8Var4.f();
                                    }
                                    pl.e3(new x96(this, (byte) 20));
                                    return;
                                }
                                qw8 qw8Var5 = this.O;
                                if (qw8Var5 != null) {
                                    qw8Var5.S1(true);
                                }
                            }
                        } else if (i == es7.X3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                f4();
                                W();
                                iv8 iv8Var4 = this.a;
                                if (iv8Var4 != null && iv8Var4.e0()) {
                                    this.a.post(new x96(this, (byte) 21));
                                    return;
                                }
                                gx8 gx8Var5 = this.d;
                                if (gx8Var5 != null) {
                                    gx8Var5.f();
                                }
                            }
                        } else if (i == es7.Y3) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                bm6 bm6Var = this.C1;
                                if (bm6Var != null && (chatParticipant = (TLRPC.ChatParticipant) bm6Var.f(longValue5)) != null) {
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
                        rv8 rv8Var4 = this.f0;
                        if (rv8Var4 != null) {
                            rv8Var4.setHasStories(N2());
                            this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, this.l2));
                        }
                        uv8 uv8Var4 = this.v0;
                        if (uv8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                uv8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                uv8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                L1(true);
            }
        } else if (oe2.R(ah7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new zm0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        ur5 ur5Var = this.r0;
        if (ur5Var != null && ur5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ur5 ur5Var = this.r0;
        if ((ur5Var == null || dialog != ur5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final mc9 e() {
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
        bw8 bw8Var = new bw8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        bw8Var.Y0 = new cw8(this, i, chatParticipant, z, zArr);
        presentFragment(bw8Var);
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
                if (eVar instanceof cw1) {
                    finishFragment();
                    ((cw1) eVar).a0.K1(null, str, false, false);
                }
            }
        } else {
            sl3 sl3Var = new sl3(null);
            sl3Var.p2 = str;
            presentFragment(sl3Var);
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
                    if (oe2.T(this.F2)) {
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
                        z10 = oe2.w(4, this.F2);
                        if (oe2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && oe2.h(this.F2)) {
                            z11 = true;
                        }
                        if (oe2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!oe2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((oe2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && oe2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!oe2.h(chat) && (!z7 || !oe2.w(25, this.F2))) {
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
                        mu8 mu8Var = new mu8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof mc9) {
                            drawable = ((mc9) view.getParent()).Z0(view, false);
                        } else {
                            drawable = null;
                        }
                        dy5 K = dy5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232121, qf6.M0(2131745314, null), new nu8(this, X1, (byte) 0), !z4);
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
                        K.l(i4, qf6.M0(i2, null), new k27(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751261;
                        } else {
                            i3 = 2131745260;
                        }
                        K.l(2131232057, qf6.M0(i3, null), new rj8(mu8Var, (byte) 10), z10);
                        K.l(2131232284, qf6.M0(2131752513, null), new zt7(this, channelParticipant2, chatParticipant, X1, mu8Var, (byte) 10), z12);
                        K.m(2131232336, new ns8(this, chatParticipant, (byte) 6), qf6.M0(2131748801, null), z13, true);
                        K.d0 = 190;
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
        c1b c1bVar = this.T;
        if (c1bVar != null) {
            f4 = c1bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (l2() + this.u5) * l) + en4.z(1.0f, l, f2 * f4, f);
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
        mc9 mc9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        mc9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            rz8Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        ira iraVar = this.T0;
        if (iraVar != null) {
            iraVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        uv8 uv8Var2 = this.v0;
        if (uv8Var2 != null) {
            uv8Var2.setAlpha(1.0f);
        }
        rz8 rz8Var2 = this.w0;
        if (rz8Var2 != null) {
            rz8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        tv8 tv8Var = this.r;
        if (this.X5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        tv8Var.setAlpha(f);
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
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final stb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        s10 s10Var = new s10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            arrayList.addAll(qw8Var.getThemeDescriptions());
        }
        arrayList.add(new wub(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        arrayList.add(new wub(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (vub) null, wtb.d8));
        arrayList.add(new wub(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ni));
        arrayList.add(new wub(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.oi));
        arrayList.add(new wub(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.pi));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.x6));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.o6));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.u6));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.v6));
        arrayList.add(new wub(this.a, 0, new Class[]{tha.class}, new String[]{"detailTextView"}, (Drawable[]) null, (vub) null, wtb.z6));
        int i = wtb.Ji;
        arrayList.add(new wub(this.a, 0, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.Fi;
        arrayList.add(new wub(this.a, 131072, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.Hi;
        arrayList.add(new wub(this.a, 196608, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.a, 0, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.a, 131072, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.a, 196608, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.a, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s10Var, wtb.n6));
        boolean z = this.X5;
        pt1 pt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new wub(pt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (vub) null, wtb.Fj));
            arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (vub) null, wtb.d6));
            return arrayList;
        }
        arrayList.add(new wub(pt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (vub) null, wtb.ri));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (vub) null, wtb.qi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return wtb.v0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        stb stbVar = this.A0;
        if (stbVar != null) {
            drawable = stbVar.getDrawable(str);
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
        return en4.z(1.0f, l, f3, f);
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

    public final e63 i2() {
        e63 e63Var = this.K;
        if (e63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232315).mutate();
            this.E = mutate;
            mutate.setColorFilter(wtb.v0(wtb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
            e63 e63Var2 = new e63(this.E, getParentActivity().getDrawable(2131232318).mutate());
            this.K = e63Var2;
            return e63Var2;
        }
        return e63Var;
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
        float O = ((pl.O(8.0f) + (pl.M(42.0f) * T1)) * f) + ((float) Math.floor(translationY + (ep9.u(f, 1.0f, currentActionBarHeight, i) - (pl.p * 21.0f))));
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
            uv8 uv8Var = this.v0;
            boolean z3 = false;
            if (uv8Var != null) {
                float z4 = dq1.z(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - uv8Var.g0) <= 0.1f && Math.abs(menuPillLeft - uv8Var.h0) <= 0.1f && Math.abs(z4 - uv8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                uv8Var.g0 = right;
                uv8Var.h0 = menuPillLeft;
                if (z) {
                    uv8Var.n0.e(true, menuPillLeft);
                }
                uv8Var.i0 = z4;
                if (z2) {
                    uv8Var.invalidate();
                }
            }
            rz8 rz8Var = this.w0;
            if (rz8Var != null) {
                float z5 = dq1.z(this.actionBar.getHeight(), f, 2.0f, f);
                int e2 = e2();
                if (Math.abs(right - rz8Var.r) > 0.1f || Math.abs(menuPillLeft - rz8Var.s) > 0.1f || Math.abs(z5 - rz8Var.w) > 0.1f) {
                    z3 = true;
                }
                rz8Var.r = right;
                rz8Var.s = menuPillLeft;
                if (z) {
                    rz8Var.E.e(true, menuPillLeft);
                }
                rz8Var.w = z5;
                rz8Var.y = e2 + z5;
                if (z3) {
                    rz8Var.invalidate();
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
            if (aVar != null && aVar.B()) {
                v0 = wtb.v0(wtb.w8, this.A0);
            } else if (!this.X5 && this.G5 <= 0.5f) {
                qg7 qg7Var = this.n6;
                if (qg7Var != null) {
                    v0 = qg7Var.d(wtb.I.o());
                } else {
                    v0 = wtb.v0(wtb.s8, this.A0);
                }
            } else {
                v0 = wtb.v0(wtb.d6, this.A0);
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
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final float j2(int i) {
        View subtitleTextView;
        ura uraVar;
        m02 m02Var = this.m5;
        if (m02Var != null && !(m02Var instanceof cw1) && m02Var.q() != null) {
            u92 q = this.m5.q();
            if (i == 0) {
                subtitleTextView = q.getTitleTextView();
                uraVar = this.f;
            } else {
                subtitleTextView = q.getSubtitleTextView();
                uraVar = this.r;
            }
            float textSize = uraVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof ura) && textSize > 0.0f) {
                return ((ura) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void j3() {
        iv8 iv8Var = this.a;
        if (iv8Var != null && this.c != null && iv8Var.getChildCount() > 0 && !this.t6) {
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
            yv8 yv8Var = this.U;
            if (yv8Var != null && (yv8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(mo2.o(wtb.v0(wtb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Z6;
            if (drawable != null) {
                int S0 = pl.S0(f, 1.0f, wtb.v0(wtb.qi, this.A0), wtb.v0(wtb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.V6;
            if (drawable2 != null) {
                int v0 = wtb.v0(wtb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.W6;
            if (drawable3 != null) {
                int v02 = wtb.v0(wtb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.X6;
            if (drawable4 != null) {
                int v03 = wtb.v0(wtb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            no2 no2Var = this.Y6;
            if (no2Var != null) {
                no2Var.y = wtb.v0(wtb.nk, this.A0);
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
            ve4.g(e, true);
        }
    }

    public final float k2(float f, int i, View view) {
        View C;
        float left;
        int paddingLeft;
        m02 m02Var = this.m5;
        if (m02Var != null && !(m02Var instanceof cw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            u92 q = this.m5.q();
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
                sl3 sl3Var = this.l5;
                if (sl3Var != null && sl3Var.getFragmentView() != null) {
                    C = this.l5.getFragmentView();
                } else {
                    C = this.m5.C();
                }
                RectF rectF = this.l6;
                if (zoc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (zoc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
                y86 y86Var = new y86(getParentActivity(), 2, 0.6f);
                y86Var.a = this.N4;
                y86Var.p = -this.a.getPaddingTop();
                this.c.v0(y86Var);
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
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && oe2.y(13, this.F2) && this.v2.ttl_period > 0))) {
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
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            rz8Var.setActive(!z);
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
        ira iraVar = this.T0;
        if (iraVar != null) {
            iraVar.setVisibility(i);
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
        ofFloat.addListener(new hw8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            j3();
            pl.W2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(k63.f);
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
        o79 o79Var = this.s;
        if (o79Var != null && o79Var.getVisibility() != 8) {
            o79 o79Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = pl.m;
            } else {
                i2 = 0;
            }
            o79Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - pl.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (oe2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    o79 o79Var3 = this.s;
                    if (z3) {
                        o79Var3.setTag(null);
                    } else {
                        o79Var3.setTag(0);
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
                        this.w.addListener(new vv8(this, (byte) 3));
                        this.w.start();
                    } else {
                        o79 o79Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        o79Var4.setScaleX(f);
                        o79 o79Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        o79Var5.setScaleY(f2);
                        o79 o79Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        o79Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - pl.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = pl.m;
            } else {
                i = 0;
            }
            uv8Var.j0 = measuredWidth;
            uv8Var.l0 = z3;
            uv8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            uv8Var.invalidate();
        }
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = pl.m;
            }
            rz8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final int m2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && oe2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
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
        sla slaVar;
        rma rmaVar;
        oa6 oa6Var;
        int v0;
        int v02;
        int v03;
        int i;
        int v04;
        int v05;
        int v06;
        this.o6.clear();
        tx8 tx8Var = this.d1;
        if (tx8Var != null) {
            tx8Var.a(this.n6, true);
        }
        tv8 tv8Var = this.r;
        if (tv8Var != null) {
            if (tv8Var.getTag() instanceof Integer) {
                v06 = wtb.v0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                v06 = wtb.v0(wtb.B8, this.A0);
            }
            this.r.setTextColor(mo2.f(this.l2, A1(v06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        rx8 rx8Var = this.G6;
        float f = -0.1f;
        if (rx8Var != null) {
            rx8Var.a(mo2.f(this.l2, wtb.p1(0.5f, wtb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.n6 != null) {
                v04 = -1;
            } else {
                v04 = wtb.v0(wtb.v8, this.A0);
            }
            aVar.L(mo2.f(this.W5, v04, wtb.v0(wtb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            qg7 qg7Var = this.n6;
            if (qg7Var != null) {
                v05 = 1090519039;
            } else if (qg7Var != null) {
                v05 = 553648127;
            } else {
                v05 = wtb.v0(wtb.f8, this.A0);
            }
            aVar2.K(mo2.f(this.W5, v05, wtb.v0(wtb.z8, this.A0)), false);
        }
        if (this.y != null) {
            qg7 qg7Var2 = this.n6;
            if (qg7Var2 != null) {
                int g = qg7Var2.g();
                boolean o = this.n6.o(wtb.I.o());
                qg7 qg7Var3 = this.n6;
                if (o) {
                    i = qg7Var3.k();
                } else {
                    i = qg7Var3.i();
                }
                int f2 = mo2.f(0.4f, g, i);
                if (!wtb.I.o()) {
                    f = -0.08f;
                }
                v03 = wtb.a(0.1f, f, f2);
            } else {
                v03 = wtb.v0(wtb.qi, this.A0);
            }
            this.y.setColorFilter(pl.S0(this.W5, 1.0f, v03, wtb.v0(wtb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.n6 != null) {
                v02 = -1;
            } else {
                v02 = wtb.v0(wtb.ri, this.A0);
            }
            this.I.setColorFilter(pl.S0(this.W5, 1.0f, v02, wtb.v0(wtb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            if (this.n6 != null) {
                v0 = -1;
            } else {
                v0 = wtb.v0(wtb.mi, this.A0);
            }
            pt1Var.setTextColor(mo2.f(this.l2, mo2.f(this.W5, v0, wtb.v0(wtb.Fj, this.A0)), -1));
        }
        y70 y70Var = this.a1;
        if (y70Var != null && (oa6Var = (oa6) y70Var.e) != null) {
            oa6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.n6 == null) {
                i2 = mo2.f(this.T1, wtb.v0(wtb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        e09 e09Var = this.c0;
        if (e09Var != null) {
            e09Var.setColor(this.n6);
        }
        pl.e0(this.a, new qu8(this, (byte) 2));
        qw8 qw8Var = this.O;
        if (qw8Var != null && (rmaVar = qw8Var.L0) != null) {
            rmaVar.updateColors();
        }
        qw8 qw8Var2 = this.O;
        if (qw8Var2 != null && (slaVar = qw8Var2.b0) != null) {
            slaVar.o();
        }
        n4();
        M3();
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.f(true, true);
        }
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            rz8Var.a();
        }
    }

    public final e63 n2() {
        int i;
        float f;
        e63 e63Var = this.J;
        if (e63Var == null) {
            this.y = wtb.Q1.getConstantState().newDrawable().mutate();
            this.I = wtb.R1.getConstantState().newDrawable().mutate();
            qg7 qg7Var = this.n6;
            if (qg7Var != null) {
                boolean o = qg7Var.o(wtb.I.o());
                qg7 qg7Var2 = this.n6;
                if (o) {
                    i = qg7Var2.k();
                } else {
                    i = qg7Var2.i();
                }
                if (wtb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = wtb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int S0 = pl.S0(this.W5, 1.0f, a, wtb.v0(wtb.Fj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(S0, mode);
                this.I.setColorFilter(pl.S0(this.W5, 1.0f, -1, wtb.v0(wtb.d6, this.A0)), mode);
            }
            e63 e63Var2 = new e63(new qo2(this.y, this.I), getParentActivity().getDrawable(2131232821));
            this.J = e63Var2;
            return e63Var2;
        }
        return e63Var;
    }

    public final void n3() {
        ku8 ku8Var = this.a0;
        if (ku8Var != null) {
            if (this.s1) {
                ku8Var.F = (byte) 6;
            } else if (this.q1) {
                ku8Var.F = (byte) 5;
            } else if (this.s2) {
                ku8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                ku8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (oe2.T(M0)) {
                    boolean n0 = oe2.n0(M0);
                    ku8 ku8Var2 = this.a0;
                    if (n0) {
                        ku8Var2.F = (byte) 3;
                        return;
                    } else if (oe2.c0(M0)) {
                        ku8Var2.F = (byte) 4;
                        return;
                    } else {
                        ku8Var2.F = (byte) 1;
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
                int v0 = wtb.v0(wtb.oi, this.A0);
                int v02 = wtb.v0(wtb.pi, this.A0);
                int v03 = wtb.v0(wtb.ni, this.A0);
                if (this.n6 != null && wtb.c1(v0)) {
                    v0 = wtb.a(0.05f, -0.04f, this.n6.c(false));
                    qg7 qg7Var = this.n6;
                    if (qg7Var != null) {
                        int d = qg7Var.d(wtb.I.o());
                        v02 = wtb.C(wtb.I.o(), wtb.v0(wtb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                o79 o79Var = this.w6;
                o79 o79Var2 = this.s;
                int[] iArr = this.x6;
                if (o79Var != o79Var2 || iArr[0] != v0 || iArr[1] != v02 || iArr[2] != v03) {
                    this.w6 = o79Var2;
                    iArr[0] = v0;
                    iArr[1] = v02;
                    iArr[2] = v03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    qo2 qo2Var = new qo2(mutate, wtb.h0(pl.M(56.0f), v0, v02), 0, 0);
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
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qw8 qw8Var;
        rma rmaVar;
        if (super.onBackPressed(z)) {
            qw8 qw8Var2 = this.O;
            if (qw8Var2 != null && (rmaVar = qw8Var2.L0) != null && rmaVar.o0) {
                if (z) {
                    F3();
                    return false;
                }
            } else if (qw8Var2 != null && qw8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = qf6.M0(2131745990, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            qdVar.U = qf6.M0(2131745991, null);
                            alertDialog$Builder.j(qf6.M0(2131751363, null), new lu8(this, (byte) 6));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (qw8Var = this.O) != null && qw8Var.F1) {
                if (z) {
                    qw8Var.F(true);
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
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.onConfigurationChanged(configuration);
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
        iv8 iv8Var = this.a;
        if (iv8Var != null) {
            iv8Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.P0();
        }
        moa moaVar = this.R;
        if (moaVar != null) {
            moaVar.b(this);
        }
        moa moaVar2 = this.R;
        if (moaVar2 != null) {
            moaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.s);
        getNotificationCenter().n(this, es7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, es7.t5);
        getNotificationCenter().n(this, es7.D1);
        getNotificationCenter().n(this, es7.c0);
        getNotificationCenter().n(this, es7.y5);
        getNotificationCenter().n(this, es7.I5);
        getNotificationCenter().n(this, es7.j3);
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.z3);
        getNotificationCenter().n(this, es7.D3);
        getNotificationCenter().n(this, es7.E3);
        getNotificationCenter().n(this, es7.y1);
        getNotificationCenter().n(this, es7.g3);
        getNotificationCenter().n(this, es7.H3);
        getNotificationCenter().n(this, es7.X3);
        getNotificationCenter().n(this, es7.Y3);
        es7.e().n(this, es7.l4);
        sv8 sv8Var = this.o0;
        if (sv8Var != null) {
            sv8Var.K();
        }
        hy8 hy8Var = this.n0;
        if (hy8Var != null) {
            hy8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, es7.s1);
            getNotificationCenter().n(this, es7.N);
            getNotificationCenter().n(this, es7.a0);
            getNotificationCenter().n(this, es7.Y);
            getNotificationCenter().n(this, es7.g0);
            getNotificationCenter().n(this, es7.D0);
            getNotificationCenter().n(this, es7.E0);
            getNotificationCenter().n(this, es7.k0);
            es7.e().n(this, es7.A4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            es7.e().n(this, es7.E5);
            getNotificationCenter().n(this, es7.q3);
            getNotificationCenter().n(this, es7.T);
            getNotificationCenter().n(this, es7.g1);
            getNotificationCenter().n(this, es7.v2);
            getNotificationCenter().n(this, es7.b1);
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setImageDrawable(null);
        }
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.c();
        }
        wv8 wv8Var = this.Z4;
        if (wv8Var != null) {
            wv8Var.c();
        }
        vx8 vx8Var = this.z2;
        if (vx8Var != null && this.y2) {
            vx8Var.b(true);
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
        cna cnaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.i();
        }
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
        }
        qw8 qw8Var = this.O;
        if (qw8Var != null && (cnaVar = qw8Var.W) != null) {
            cnaVar.e = false;
            if (cnaVar.c != null) {
                cnaVar.a.onPause();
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
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.j(i, strArr, iArr);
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
                    me2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    brc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                brc.h(getParentActivity(), null, i);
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
            brc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        brc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        yv8 yv8Var;
        super.onResume();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.e1 = true;
            bna bnaVar = qw8Var.K;
            if (bnaVar != null) {
                bnaVar.f();
            }
            hoa hoaVar = qw8Var.N;
            if (hoaVar != null) {
                hoaVar.f();
            }
            ioa ioaVar = qw8Var.M;
            if (ioaVar != null) {
                ioaVar.X(false);
            }
            for (int i = 0; i < qw8Var.n0.length; i++) {
                qw8Var.P(i);
            }
            cna cnaVar = qw8Var.W;
            if (cnaVar != null) {
                cnaVar.e = true;
                if (cnaVar.c != null) {
                    cnaVar.a.onResume();
                }
            }
        }
        p2();
        gx8 gx8Var = this.d;
        if (gx8Var != null) {
            this.X4 = true;
            gx8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (yv8Var = this.U) != null && yv8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.k();
            setParentActivityTitle(qf6.M0(2131745208, null));
        }
        e4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
        }
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            setParentActivityTitle(pt1Var.getText());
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
            this.z0.setColor(wtb.v0(wtb.i6, this.A0));
            G3();
            j4();
            B1();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        bra braVar;
        if (z && (braVar = this.simpleActionBar) != null) {
            braVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        c1b c1bVar = this.T;
                        if (c1bVar != null) {
                            c1bVar.setParentExpanded(0.0f);
                        }
                        ku8 ku8Var = this.a0;
                        if (ku8Var != null) {
                            ku8Var.setParentExpanded(0.0f);
                        }
                        q3(0.0f);
                        e09 e09Var = this.c0;
                        if (e09Var != null) {
                            e09Var.setParentExpanded(0.0f);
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
            yv8 yv8Var = this.U;
            if (yv8Var != null && yv8Var.getVisibility() == 0) {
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
        yv8 yv8Var = this.U;
        if (yv8Var != null && yv8Var.getVisibility() == 0) {
            yv8 yv8Var2 = this.U;
            if (z) {
                yv8Var2.setAlpha(1.0f - f);
            } else {
                yv8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        rx8 rx8Var;
        ImageView imageView;
        ku8 ku8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (ku8Var = this.a0) != null) {
            ArrayList arrayList = ku8Var.a;
            if (ku8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    hu8 hu8Var = (hu8) arrayList.get(i);
                    l79 l79Var = hu8Var.k;
                    if (l79Var != null) {
                        if (hu8Var.a == 15) {
                            l79Var.I(14);
                        } else {
                            l79Var.I(0);
                        }
                        hu8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof r7)) {
            ((r7) this.P0.getTag()).setAlpha(1.0f);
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
                    ku8 ku8Var2 = this.a0;
                    if (ku8Var2 != null) {
                        this.f6[3] = ku8Var2.getAlpha();
                    }
                    rz8 rz8Var = this.w0;
                    if (rz8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = rz8Var.e;
                        fArr2[5] = rz8Var.f;
                    }
                    if (this.G6 != null) {
                        this.f6[6] = rx8Var.getAlpha();
                    }
                    this.f6[7] = this.f.getScaleX();
                    this.f6[8] = this.f.getTranslationY();
                    this.f6[9] = this.r.getTranslationY();
                    this.f6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.f6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.f6[13] = this.r.getTranslationX();
                    gk5 gk5Var = this.I6;
                    if (gk5Var != null) {
                        gk5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{es7.r, es7.s, es7.W, es7.X, es7.E0, es7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{es7.r, es7.s, es7.W, es7.X, es7.u4}, this.T4, true);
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
        ah7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ah7.Q2(userFull);
    }

    public final void q3(float f) {
        this.P5 = f;
        by8 by8Var = this.O5;
        if (by8Var != null) {
            by8Var.b(f);
        }
        W3();
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        long j = ((oj7) arrayList.get(0)).a;
        Bundle k = zt2.k("scrollToTopOnResume", true);
        if (vh3.B(j)) {
            k.putInt("enc_id", (int) (4294967295L & j));
        } else if (vh3.D(j)) {
            k.putLong("user_id", j);
        } else if (vh3.y(j)) {
            k.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(k, sl3Var, null, null)) {
            return false;
        }
        es7 notificationCenter = getNotificationCenter();
        int i3 = es7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new cw1(k), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(bda.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            dda.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean r2(u92 u92Var) {
        String str;
        m02 m02Var = this.m5;
        if (((m02Var instanceof cw1) && !((cw1) m02Var).x4) || !(u92Var.getSubtitleTextView() instanceof ura)) {
            return false;
        }
        CharSequence text = ((ura) u92Var.getSubtitleTextView()).getText();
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
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.setChatInfo(this.v2);
        }
        sv8 sv8Var = this.o0;
        if (sv8Var != null && !this.q1) {
            sv8Var.setChatInfo(this.v2);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null && (chatFull3 = this.v2) != null) {
            uv8Var.setStories(chatFull3.stories);
        }
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            rz8Var.a();
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setHasStories(N2());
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
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                ku8Var.o(3, z);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ur5 ur5Var = this.r0;
        if (ur5Var != null) {
            ur5Var.f = bundle.getString("path");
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
                gk5 gk5Var = this.I6;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.K6 = null;
                    this.I6 = new gk5(getParentActivity(), 3);
                    this.J6 = wtb.v(tL_emojiStatusCollectible.center_color | (-16777216), wtb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.I6.setPadding(pl.M(4.0f), 0, pl.M(4.0f), pl.M(2.0f));
                    this.I6.k(wtb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.I6, sye.c(24.0f, -1));
                    this.I6.v(9.33f);
                    gk5 gk5Var2 = this.I6;
                    Typeface o = pl.o();
                    gk5Var2.I.x(o);
                    gk5Var2.K.setTypeface(o);
                    this.I6.u(tL_emojiStatusCollectible.title);
                    gk5 gk5Var3 = this.I6;
                    gk5Var3.d = -1L;
                    gk5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    gk5 gk5Var4 = this.I6;
                    gk5Var4.getClass();
                    gk5Var4.E = pl.O(4.0f);
                    gk5Var4.F = pl.O(2.66f);
                    this.I6.s();
                    this.I6.r(16.0f);
                    this.I6.w();
                    this.I6.setOnClickListener(new zu8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < pl.M(82.0f)) {
                        this.K6 = Boolean.FALSE;
                        this.I6.setAlpha(0.0f);
                    }
                    K3();
                    gk5 gk5Var5 = this.I6;
                    Objects.requireNonNull(gk5Var5);
                    pl.f3(new ch(gk5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ur5 ur5Var = this.r0;
        if (ur5Var != null && (str = ur5Var.f) != null) {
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
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pl.T1(k2(pl.M(2.0f), 2, this.actionBar.getBackButton()), pl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                ku8Var.setParentExpanded(f);
            }
            q3(f);
            e09 e09Var = this.c0;
            if (e09Var != null) {
                e09Var.setParentExpanded(f);
            }
            c1b c1bVar = this.T;
            if (c1bVar != null) {
                c1bVar.setParentExpanded(f);
            }
            H3();
            a4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pl.M(48.0f) - (pl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (oe2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            stb stbVar = this.A0;
            int[][] iArr = pc0.L;
            v0 = wtb.v0(wtb.a7, stbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = wtb.v0(wtb.s8, this.A0);
        }
        this.d1.setBackgroundColor(mo2.f(f, mo2.o(i2, 0), v0));
        oyb oybVar = this.m0;
        int f2 = mo2.f(f, i2, v0);
        oybVar.k = true;
        oybVar.b.setColor(f2);
        int i3 = -1;
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (oe2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            stb stbVar2 = this.A0;
            int[][] iArr2 = pc0.L;
            v02 = wtb.v0(wtb.g8, stbVar2);
        }
        this.actionBar.L(mo2.f(this.T1, wtb.v0(wtb.v8, this.A0), v02), false);
        if (this.n6 == null) {
            i3 = wtb.v0(wtb.mi, this.A0);
        }
        int v04 = wtb.v0(wtb.A8, this.A0);
        pt1 pt1Var = this.f;
        if (pt1Var != null && this.J1 != 2) {
            pt1Var.setTextColor(mo2.f(f, v04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = wtb.v0(wtb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (oe2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            stb stbVar3 = this.A0;
            int[][] iArr3 = pc0.L;
            v03 = wtb.v0(wtb.h8, stbVar3);
        }
        if (zArr[0]) {
            i = wtb.pa;
        } else {
            i = wtb.B8;
        }
        int v05 = wtb.v0(i, this.A0);
        tv8 tv8Var = this.r;
        if (tv8Var != null && this.J1 != 2) {
            tv8Var.setTextColor(mo2.f(f, v05, A1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        stb stbVar4 = this.A0;
        int[][] iArr4 = pc0.L;
        int v06 = wtb.v0(wtb.p8[pc0.d(j)], stbVar4);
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
        ax8 ax8Var = this.j6;
        if (ax8Var != null) {
            ax8Var.invalidate();
        }
        if (a() > 0) {
            rv8 rv8Var = this.f0;
            if (rv8Var != null) {
                rv8Var.setProgressToStoriesInsets(this.T1);
            }
            uv8 uv8Var = this.v0;
            if (uv8Var != null) {
                uv8Var.setProgressToStoriesInsets(this.T1);
            }
            rz8 rz8Var = this.w0;
            if (rz8Var != null) {
                rz8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(so5 so5Var) {
        super.setParentLayout(so5Var);
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
            this.Y1 = null;
        }
        if (so5Var != null && so5Var.getParentActivity() != null) {
            this.Y1 = new g54(so5Var.getParentActivity().getWindow(), new lu8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
    }

    public final void t2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                vg7 vg7Var = new vg7(this.currentAccount, a());
                this.b0 = vg7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = vg7Var.c;
                    arrayList.clear();
                    vg7Var.b();
                    arrayList.add(0, vg7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((u87) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().V((u87) this.b0.c.get(0));
            }
            showDialog(new g30(getParentActivity(), this.A0));
        }
    }

    public final void t3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof jjc) {
            this.f0.w(null, null, t);
        } else if (t instanceof tm) {
            tm tmVar = (tm) t;
            this.f0.w(null, null, tmVar);
            if (z) {
                tmVar.f(this.f0);
            }
        } else {
            er5 D = this.o0.D(0);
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
                    if (oe2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new cw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!V1()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new cw1(bundle2), false);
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
                yg9.A0(a(), this);
                return;
            case 9:
                L2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                qd qdVar = new qd(3, this.A0, getParentActivity());
                qdVar.q(200L);
                ah7.s1(this.currentAccount).O1().j(a(), new v65(this, qdVar, (byte) 22), true, this.A0);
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
                    dy5 K = dy5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232328, qf6.M0(2131746214, null), new x96(this, (byte) 27), false);
                    K.b(2131232111, qf6.M0(2131746392, null), new gv8(f3, (byte) 0), false);
                    K.b(2131232124, qf6.M0(2131746334, null), new x96(this, (byte) 28), false);
                    K.h0 = true;
                    K.d0(f - pl.M(8.0f), this.a0.getMeasuredHeight() - pl.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new gha(null));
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
            ph1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            ph1.K0(context, i, connectedbotstarref, j, this.A0);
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
            ah7.s1(i).U(this.f5, j3);
        } else {
            ah7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Z3(false, false);
        b31 b31Var = new b31(getParentActivity(), this.A0);
        b31Var.h(2131623982, new String[0]);
        b31Var.b.setText(qf6.M0(2131746118, null));
        c41.b0(this).b(b31Var, 1500).j();
    }

    public final void w3(yw8 yw8Var) {
        if (this.o5 == yw8Var) {
            return;
        }
        this.o5 = yw8Var;
        pl.e0(this.a, new qu8(this, (byte) 0));
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x2(ji2[] ji2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new og2((byte) 4));
        ji2 ji2Var = ji2VarArr[0];
        if (ji2Var != null && ji2Var.b()) {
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
        gx8 gx8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    ju0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new oac(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new cc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                c41.A(this, z, null).j();
                P3();
                int i2 = this.R3;
                if (i2 >= 0 && (gx8Var = this.d) != null) {
                    gx8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                zv2 zv2Var = new zv2(bundle, this.A0);
                zv2Var.P = new fv8(this, X13);
                presentFragment(zv2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) rj.f0(getParentActivity(), qf6.M0(2131751465, null), qf6.M0(2131751549, null), qf6.M0(2131751548, null), qf6.M0(2131751555, null), new qu8(this, (byte) 1), this.A0, false).c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = qf6.M0(2131745923, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131745944, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ji2[] ji2VarArr = new ji2[1];
                if (M02 != null && oe2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ji2 ji2Var = new ji2(1, this.A0, getParentActivity());
                    ji2VarArr[0] = ji2Var;
                    ji2Var.setBackgroundDrawable(wtb.L0(false));
                    ji2VarArr[0].e(qf6.M0(2131753712, null), "", true, false, false);
                    ji2 ji2Var2 = ji2VarArr[0];
                    if (qf6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (qf6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ji2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ji2VarArr[0], sye.o(-1, -2));
                    ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(qf6.M0(2131745942, null), new md8(this, ji2VarArr, (byte) 12));
                alertDialog$Builder.g(qf6.M0(2131752562, null), new zf8((byte) 4));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    uub.X(textView2, wtb.q7, null);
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
                    ve4.g(e2, true);
                }
            } else if (i == this.V3) {
                Y2();
            } else if (i == this.W3) {
                yg9.A0(a(), this);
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
                    wg6 wg6Var = new wg6(5);
                    wg6Var.m0 = -this.f1;
                    wg6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(wg6Var);
                }
            } else if (i == this.P4) {
                U2(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                sh2 sh2Var = new sh2(bundle3);
                sh2Var.B0(this.v2);
                presentFragment(sh2Var);
            } else if (i == this.B4) {
                presentFragment(new pv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                sh2 sh2Var2 = new sh2(bundle4);
                sh2Var2.B0(this.v2);
                presentFragment(sh2Var2);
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
                presentFragment(new p7b(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                sh2 sh2Var3 = new sh2(bundle6);
                sh2Var3.B0(this.v2);
                presentFragment(sh2Var3);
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
                presentFragment(new pc6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(rj.R(this, this.A0));
            } else if (i == this.s3) {
                l11.u(getParentActivity(), qf6.M0(2131743877, null));
            } else if (i == this.t3) {
                l11.u(getParentActivity(), qf6.M0(2131746497, null));
            } else if (i == this.w3) {
                m3(getParentActivity(), false);
            } else if (i == this.x3) {
                m3(getParentActivity(), true);
            } else if (i == this.y3) {
                ve4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = qf6.M0(2131754105, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.U = M03;
                    qdVar2.S = qf6.M0(2131689472, null);
                    alertDialog$Builder2.j(qf6.M0(2131747545, null), new lu8(this, (byte) 2));
                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                    showDialog(qdVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new xf1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new u8(3));
            } else if (i == this.P2) {
                Y2();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new f5b());
            } else if (i == this.h4) {
                presentFragment(new pnb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                l05.a1(false, ok0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                rr0 rr0Var = this.t2;
                if (rr0Var != null) {
                    rr0Var.k(!rr0Var.f(), new ns8(this, view, (byte) 7));
                }
            } else if (i == this.botPermissionBiometry) {
                sp0 sp0Var = this.u2;
                if (sp0Var != null) {
                    sp0Var.f = true;
                    sp0Var.e = !sp0Var.e;
                    sp0Var.i();
                    ((qqb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                qqb qqbVar = (qqb) view;
                qqbVar.setChecked(!qqbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = qqbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new rp7(this, r0, (byte) 13));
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
                    presentFragment(new cw1(bundle7));
                }
            } else if (i == this.V2) {
                yx8 yx8Var = this.H6;
                if ((yx8Var == null || !yx8Var.a()) && !S1(i, view)) {
                    arb arbVar = (arb) view;
                    if (arbVar.d.getDrawable() != null) {
                        X2(arbVar.getImageView());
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
        SharedPreferences e1 = ah7.e1();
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
            int[] iArr = uoa.v2;
            int x = x07.x(6.666f, dh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = dh0.g(i) + currentActionBarHeight + x;
            this.a6 = g;
            this.O.m1(x, g, dh0.g(this.Q6), this.Q6 + this.O6);
            this.b6 = pl.M(44.0f) + currentActionBarHeight;
            U3();
            H1();
        }
    }

    public final void z2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.z2(int):void");
    }

    public final void z3(TLRPC.UserFull userFull, ey8 ey8Var, vx8 vx8Var) {
        boolean z;
        this.w2 = userFull;
        c1b c1bVar = this.T;
        if (c1bVar != null) {
            c1bVar.set(userFull.stars_rating);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setStories(this.w2.stories);
        }
        rz8 rz8Var = this.w0;
        if (rz8Var != null) {
            rz8Var.a();
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setHasStories(N2());
        }
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.setUserInfo(this.w2);
        }
        ey8 ey8Var2 = this.x2;
        if (ey8Var2 == null) {
            this.x2 = ey8Var;
        } else {
            ey8Var = ey8Var2;
        }
        if (ey8Var == null) {
            ey8Var = new ey8(this.currentAccount);
            this.x2 = ey8Var;
        }
        x96 x96Var = new x96(this, (byte) 23);
        if (ey8Var.c) {
            x96Var.run();
        } else {
            ey8Var.h.add(x96Var);
        }
        this.x2.b(this.w2);
        vx8 vx8Var2 = this.z2;
        if (vx8Var2 == null) {
            this.z2 = vx8Var;
        } else {
            vx8Var = vx8Var2;
        }
        boolean z2 = true;
        if (vx8Var == null) {
            vx8Var = vx8.c(this.currentAccount, this.w2, vx8Var);
            this.z2 = vx8Var;
            if (vx8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (vx8Var != null) {
            x96 x96Var2 = new x96(this, (byte) 19);
            if (vx8Var.b) {
                x96Var2.run();
            } else {
                vx8Var.h.add(x96Var2);
            }
        }
        ira iraVar = this.T0;
        if (iraVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            iraVar.Q(20, z2);
            boolean o2 = o2();
            ira iraVar2 = this.T0;
            if (o2) {
                iraVar2.S(44);
            } else {
                iraVar2.u(44);
            }
        }
    }

    @Override
    public final void H() {
    }

    @Override
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
