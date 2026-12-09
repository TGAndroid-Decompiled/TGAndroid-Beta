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
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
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
import android.widget.Chronometer;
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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements zu7, vl3, dra, lt5, ypa, bp6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = bm.M(16.0f);
    public iwb A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public SpannableStringBuilder A5;
    public boolean A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public SpannableStringBuilder B5;
    public xz8 B6;
    public ws5 C0;
    public wn6 C1;
    public int C2;
    public int C3;
    public int C4;
    public l61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public s71 D5;
    public final RectF D6;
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
    public l61 F5;
    public ni7 F6;
    public om G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final s09 G5;
    public final SparseIntArray G6;
    public om H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public final boolean H5;
    public int H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public float I5;
    public AnimatorSet I6;
    public n63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public n63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public v1a L;
    public boolean L0;
    public boolean L1;
    public ws5 L2;
    public int L3;
    public boolean L4;
    public boolean L5;
    public boolean L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public ValueAnimator M5;
    public boolean M6;
    public e09 N;
    public boolean N0;
    public boolean N1;
    public gtb N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public by8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final nz8 O5;
    public la9 O6;
    public kbb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public eua Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final ty8 Q5;
    public float Q6;
    public cra R;
    public eua R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final s45 R5;
    public CharSequence R6;
    public boolean S;
    public eua S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public e45 S5;
    public CharSequence S6;
    public t3b T;
    public eua T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public e45 T5;
    public boolean T6;
    public uy8 U;
    public eua U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public ia9 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public ia9 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public yl5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public i46 Y;
    public ImageView Y0;
    public o54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public p09 Y6;
    public pu Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public sy8 Z4;
    public int Z5;
    public x09 Z6;
    public dy8 a;
    public bx8 a0;
    public i80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public wm0 a6;
    public yl5 a7;
    public hf9 b;
    public si7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final wl8 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public fy8 c;
    public d39 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final vy8 c6;
    public Boolean c7;
    public d09 d;
    public t09 d0;
    public r09 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public wm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public o09 e;
    public yn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public mz8[] e6;
    public int e7;
    public xt1 f;
    public my8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public a19 f6;
    public boolean f7;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public float g6;
    public int g7;
    public String h;
    public ih5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public int h6;
    public int h7;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public String i5;
    public float i6;
    public int i7;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public final nn0 j6;
    public final r45 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public xy8 k6;
    public final sm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public bm3 l5;
    public AnimatorSet l6;
    public mh0 l7;
    public f1c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public u02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public g19 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public ny8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public vz8 o5;
    public boolean o6;
    public Drawable o7;
    public g09 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final qy8 p5;
    public final qy8 p6;
    public Drawable p7;
    public zc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final zy8 q5;
    public View q6;
    public wo2 q7;
    public oy8 r;
    public mt5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public la9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public kz8 s5;
    public int s6;
    public f1c t0;
    public boolean t1;
    public bs0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public u29 u0;
    public int u1;
    public cq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public py8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final ry8 v6;
    public AnimatorSet w;
    public q29 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public d19 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final ky8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public u09 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, cra craVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ky8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new wn6();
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
        this.p5 = new qy8(this, (byte) 0);
        this.q5 = new zy8(this);
        this.G5 = new s09();
        this.H5 = bna.n;
        this.N5 = new Paint();
        this.O5 = new nz8(this);
        this.Q5 = new ty8(this);
        this.R5 = new s45();
        this.b6 = new wl8(this, (byte) 2);
        this.c6 = new vy8(this);
        this.i6 = 1.0f;
        this.j6 = new nn0(0, new cx8(this, (byte) 8), t63.h, 380L, true);
        this.p6 = new qy8(this, (byte) 1);
        this.v6 = new ry8(this, (byte) 2);
        this.w6 = null;
        this.z6 = new float[2];
        this.D6 = new RectF();
        this.G6 = new SparseIntArray();
        this.I6 = null;
        this.J6 = -1;
        this.P6 = new int[3];
        this.Q6 = -1.0f;
        r45 r45Var = new r45();
        this.j7 = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.k7 = sm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = craVar;
        sm0Var.g = new ug9(0, false);
    }

    public static void E3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void F3(eua euaVar, boolean z, boolean z2) {
        int i;
        if (js8.A(euaVar)) {
            euaVar.Y(z, z2);
        } else if (euaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            euaVar.setVisibility(i);
        }
    }

    public static void K1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = s7;
            if (prc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                dm0.b(new us0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder U1(String str, int i, iwb iwbVar) {
        int w0 = nwb.w0(i, iwbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        xi4 xi4Var = new xi4(9);
        xi4Var.w = str;
        if (xi4Var.c != null) {
            xi4Var.c = null;
            xi4Var.a();
        }
        xi4Var.f = w0;
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, 0, spannableStringBuilder.length(), 0);
        xi4[] xi4VarArr = (xi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xi4.class);
        if (xi4VarArr != null) {
            for (xi4 xi4Var2 : xi4VarArr) {
                xi4Var2.getClass();
                xi4Var2.f = nwb.w0(i, iwbVar);
                xi4Var2.r = i;
                xi4Var2.s = iwbVar;
                xi4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void W2(String str, StringBuilder sb) {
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

    public static ProfileActivity a3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void w3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        de deVar = new de(3, null, activity);
        deVar.j0 = false;
        deVar.show();
        Utilities.e.b(new ox6(deVar, z, activity, (byte) 17));
    }

    public static void z2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                z2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void z3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(t7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public final boolean A2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        xi7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return xi7.Q2(userFull);
    }

    public final void A3(float f) {
        this.g6 = f;
        a19 a19Var = this.f6;
        if (a19Var != null) {
            a19Var.c(f);
        }
        g4();
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2(ca2 ca2Var) {
        String str;
        u02 u02Var = this.m5;
        if (((u02Var instanceof kw1) && !((kw1) u02Var).x4) || !(ca2Var.getSubtitleTextView() instanceof qua)) {
            return false;
        }
        CharSequence text = ((qua) ca2Var.getSubtitleTextView()).getText();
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

    public final void B3(TLRPC.ChatFull chatFull) {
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
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.setChatInfo(this.v2);
        }
        ny8 ny8Var = this.o0;
        if (ny8Var != null && !this.q1) {
            ny8Var.setChatInfo(this.v2);
        }
        py8 py8Var = this.v0;
        if (py8Var != null && (chatFull3 = this.v2) != null) {
            py8Var.setStories(chatFull3.stories);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setHasStories(X2());
        }
        a2();
        if (this.f1 != 0) {
            boolean z2 = o21.a;
            if (!getMessagesController().O3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                bx8Var.o(3, z);
            }
        }
    }

    public final boolean C2() {
        if (this.r0 != null && !this.s1) {
            return true;
        }
        return false;
    }

    public final void C3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z != null && (tL_emojiStatusCollectible2 = this.d7) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.d7 = tL_emojiStatusCollectible;
                yl5 yl5Var = this.a7;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.c7 = null;
                    this.a7 = new yl5(getParentActivity(), 3);
                    this.b7 = nwb.v(tL_emojiStatusCollectible.center_color | (-16777216), nwb.r1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.a7.setPadding(bm.M(4.0f), 0, bm.M(4.0f), bm.M(2.0f));
                    this.a7.k(nwb.r1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.a7, k1f.c(24.0f, -1));
                    this.a7.v(9.33f);
                    yl5 yl5Var2 = this.a7;
                    Typeface o = bm.o();
                    yl5Var2.I.x(o);
                    yl5Var2.K.setTypeface(o);
                    this.a7.u(tL_emojiStatusCollectible.title);
                    yl5 yl5Var3 = this.a7;
                    yl5Var3.d = -1L;
                    yl5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    yl5 yl5Var4 = this.a7;
                    yl5Var4.getClass();
                    yl5Var4.E = bm.O(4.0f);
                    yl5Var4.F = bm.O(2.66f);
                    this.a7.s();
                    this.a7.r(16.0f);
                    this.a7.w();
                    this.a7.setOnClickListener(new rx8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < bm.M(82.0f)) {
                        this.c7 = Boolean.FALSE;
                        this.a7.setAlpha(0.0f);
                    }
                    U3();
                    yl5 yl5Var5 = this.a7;
                    Objects.requireNonNull(yl5Var5);
                    bm.g3(new oh(yl5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void D1() {
        dy8 dy8Var = this.a;
        if (dy8Var != null) {
            lxb.c0(dy8Var, true);
            by8 by8Var = this.O;
            if (by8Var != null && by8Var.getParent() != this.a) {
                lxb.c0(this.O, true);
                bm.d0(this.O, new jn0((byte) 12));
            }
            bm.e0(this.a, new jn0((byte) 12));
            this.a.invalidate();
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(this.X5);
            }
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                oy8Var.setTextColor(this.Y5);
            }
            W3();
            g4();
            t4();
            by8 by8Var2 = this.O;
            if (by8Var2 != null) {
                gpa gpaVar = by8Var2.L0;
                if (gpaVar != null) {
                    gpaVar.updateColors();
                }
                cpa cpaVar = by8Var2.U0;
                if (cpaVar != null) {
                    cpaVar.updateColors();
                }
                em3 em3Var = by8Var2.S0;
                if (em3Var != null) {
                    em3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                dv7.e().k(dv7.w4, Boolean.TRUE);
            }
        }
    }

    public final void D2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                si7 si7Var = new si7(this.currentAccount, a());
                this.b0 = si7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = si7Var.c;
                    arrayList.clear();
                    si7Var.b();
                    arrayList.add(0, si7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((pa7) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().V((pa7) this.b0.c.get(0));
            }
            showDialog(new q30(getParentActivity(), this.A0));
        }
    }

    public final void D3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof zlc) {
            this.f0.w(null, null, t);
        } else if (t instanceof fn) {
            fn fnVar = (fn) t;
            this.f0.w(null, null, fnVar);
            if (z) {
                fnVar.f(this.f0);
            }
        } else {
            ws5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    public final void E1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.O != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = kra.y2;
            int x = j07.x(6.666f, nh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            this.r6 = nh0.g(i) + currentActionBarHeight + x;
            boolean z = this.H5;
            if (z) {
                this.O.setPagesBackground(new so4(this, (byte) 29));
            }
            this.O.m1(x, this.r6, nh0.g(this.i7), this.i7 + this.g7);
            if (!z) {
                currentActionBarHeight += bm.M(44.0f);
            }
            this.s6 = currentActionBarHeight;
            e4();
            M1();
        }
    }

    public final void E2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (z) {
                    if (z) {
                        b2();
                        return;
                    }
                    return;
                } else if (this.e1 != 0) {
                    l3();
                    return;
                } else if (this.f1 != 0) {
                    if (we2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new kw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!b2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new kw1(bundle2), false);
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
                f3(this.a0, f, f2, true);
                return;
            case 2:
                m3();
                return;
            case 3:
                d3();
                return;
            case 4:
                g3();
                return;
            case 5:
            case 10:
            case 11:
                c3(false);
                return;
            case 6:
                c3(true);
                return;
            case 7:
                e3(true);
                return;
            case 8:
                tj9.A0(a(), this);
                return;
            case 9:
                V2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                de deVar = new de(3, this.A0, getParentActivity());
                deVar.r(200L);
                xi7.s1(this.currentAccount).O1().j(a(), new u75(this, deVar, (byte) 23), true, this.A0);
                return;
            case 13:
                b3(true);
                return;
            case 14:
                i3();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    wz5 K = wz5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232330, kh6.M0(2131746166, null), new sb6(this, (byte) 26), false);
                    K.b(2131232113, kh6.M0(2131746344, null), new xx8(f3, (byte) 0), false);
                    K.b(2131232126, kh6.M0(2131746286, null), new sb6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - bm.M(8.0f), this.a0.getMeasuredHeight() - bm.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new tja(null));
                return;
            default:
                return;
        }
    }

    public final int F1(int i, Boolean bool) {
        int i2;
        if (this.F6 != null) {
            int w0 = nwb.w0(nwb.s8, this.A0);
            int f = vo2.f(0.5f, this.F6.m(nwb.I.o()), this.F6.n(nwb.I.o()));
            if (!nwb.e1(w0)) {
                if (bool != null && !bool.booleanValue()) {
                    return nwb.a(-0.2f, 0.2f, nwb.r1(0.7f, f));
                }
                return f;
            }
            boolean o = nwb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = nwb.r1(0.7f, f);
            } else {
                i2 = f;
            }
            return nwb.C(o, w0, f, i, i2);
        }
        return i;
    }

    public final void F2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            yh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            yh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    @Override
    public final boolean G() {
        return false;
    }

    public final void G1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.n6);
            qy8 qy8Var = this.p6;
            qy8Var.getClass();
            qy8Var.a(aVar, valueOf);
            if (this.n6 <= 0.0f && this.l2 > 0.0f) {
                xt1 xt1Var = this.f;
                int i = -1;
                if (this.F6 != null) {
                    f = -1;
                } else {
                    f = vo2.f(this.l2, nwb.w0(nwb.ki, this.A0), -1);
                }
                xt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 == null) {
                    i = vo2.f(this.l2, nwb.w0(nwb.v8, this.A0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void G2(Boolean bool) {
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
            xi7.s1(i).U(this.f5, j3);
        } else {
            xi7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        j4(false, false);
        l31 l31Var = new l31(getParentActivity(), this.A0);
        l31Var.h(2131623982, new String[0]);
        l31Var.b.setText(kh6.M0(2131746070, null));
        m41.b0(this).b(l31Var, 1500).j();
    }

    public final void G3(vz8 vz8Var) {
        if (this.o5 == vz8Var) {
            return;
        }
        this.o5 = vz8Var;
        bm.e0(this.a, new hx8(this, (byte) 0));
    }

    public final void H1() {
        int i;
        int i2;
        if (this.w6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                int i3 = 0;
                if (this.actionBar.getOccupyStatusBar()) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - bm.M(21.0f));
                this.c2 = bm.U1(0.42f, this.w6[0], l);
                this.a2 = bm.U1(this.C6, this.w6[1], l);
                this.b2 = bm.U1(translationY, this.w6[2], l);
                this.d2 = bm.U1(this.w6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                t3b t3bVar = this.T;
                if (t3bVar != null) {
                    t3bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                py8 py8Var = this.v0;
                if (py8Var != null) {
                    py8Var.invalidate();
                }
                q29 q29Var = this.w0;
                if (q29Var != null) {
                    q29Var.h = bm.U1(0.0f, this.w6[4], f);
                    this.w0.n = bm.U1(0.0f, this.w6[5], l);
                    q29 q29Var2 = this.w0;
                    q29Var2.r = true;
                    q29Var2.invalidate();
                }
                p09 p09Var = this.Y6;
                if (p09Var != null) {
                    p09Var.setAlpha((int) bm.U1(0.0f, this.w6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * bm.M(42.0f)) - bm.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                float U1 = bm.U1(s2(0), this.w6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = bm.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (bm.p * 21.0f)))) + bm.M(1.3f);
                float O = bm.O(22.7f) + floor;
                this.f2 = bm.U1(floor, this.w6[8], l);
                this.h2 = bm.U1(O, this.w6[9], l);
                float M2 = (this.C6 - bm.M(109.0f)) + bm.M(48.0f);
                float U12 = bm.U1(t2(M2, 0, this.f), this.w6[12], l);
                float U13 = bm.U1(t2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + U13);
                this.r.setTranslationY(this.h2);
                this.e2 = U12;
                this.g2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = bm.U1(s2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                U3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = bm.m;
                }
                a4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                Z2((int) this.w6[10], l, true);
                bx8 bx8Var = this.a0;
                if (bx8Var != null) {
                    bx8Var.setAlpha(bm.U1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void H2(ri2[] ri2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new wg2((byte) 4));
        ri2 ri2Var = ri2VarArr[0];
        if (ri2Var != null && ri2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        j4(false, false);
        m41.b0(this).E(this.A0).j();
    }

    public final void H3(CharSequence charSequence) {
        this.t6 = charSequence;
        n4();
    }

    public final float I1() {
        return Utilities.l((this.Q1 - d2()) / o2());
    }

    public final void I2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        d09 d09Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    tu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new bdc(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new fc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                m41.A(this, z, null).j();
                Z3();
                int i2 = this.R3;
                if (i2 >= 0 && (d09Var = this.d) != null) {
                    d09Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                iw2 iw2Var = new iw2(bundle, this.A0);
                iw2Var.P = new yx8(this, X13);
                presentFragment(iw2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) dk.f0(getParentActivity(), kh6.M0(2131751466, null), kh6.M0(2131751550, null), kh6.M0(2131751549, null), kh6.M0(2131751556, null), new hx8(this, (byte) 1), this.A0, false).d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = kh6.M0(2131745875, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745896, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ri2[] ri2VarArr = new ri2[1];
                if (M02 != null && we2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ri2 ri2Var = new ri2(1, this.A0, getParentActivity());
                    ri2VarArr[0] = ri2Var;
                    ri2Var.setBackgroundDrawable(nwb.M0(false));
                    ri2VarArr[0].e(kh6.M0(2131753712, null), "", true, false, false);
                    ri2 ri2Var2 = ri2VarArr[0];
                    if (kh6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (kh6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    ri2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ri2VarArr[0], k1f.o(-1, -2));
                    ri2VarArr[0].setOnClickListener(new df(ri2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(kh6.M0(2131745894, null), new gg8(this, ri2VarArr, (byte) 12));
                alertDialog$Builder.g(kh6.M0(2131752563, null), new mc8((byte) 9));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    lxb.X(textView2, nwb.q7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(dk.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                f3(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                }
            } else if (i == this.b4) {
                sr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            } else if (i == this.V3) {
                i3();
            } else if (i == this.W3) {
                tj9.A0(a(), this);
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
                j3();
            } else if (i == this.M3) {
                q3(f, f2, i, view);
            } else if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new xq2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new xq2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    qi6 qi6Var = new qi6(5);
                    qi6Var.m0 = -this.f1;
                    qi6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(qi6Var);
                }
            } else if (i == this.P4) {
                e3(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                ai2 ai2Var = new ai2(bundle3);
                ai2Var.B0(this.v2);
                presentFragment(ai2Var);
            } else if (i == this.B4) {
                presentFragment(new zv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                ai2 ai2Var2 = new ai2(bundle4);
                ai2Var2.B0(this.v2);
                presentFragment(ai2Var2);
            } else if (i == this.D4) {
                this.S0.performClick();
            } else if (i == this.E4) {
                presentFragment(new ju0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new ju0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new hab(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                ai2 ai2Var3 = new ai2(bundle6);
                ai2Var3.B0(this.v2);
                presentFragment(ai2Var3);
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
                presentFragment(new je6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(dk.R(this, this.A0));
            } else if (i == this.s3) {
                v11.u(getParentActivity(), kh6.M0(2131743826, null));
            } else if (i == this.t3) {
                v11.u(getParentActivity(), kh6.M0(2131746449, null));
            } else if (i == this.w3) {
                w3(getParentActivity(), false);
            } else if (i == this.x3) {
                w3(getParentActivity(), true);
            } else if (i == this.y3) {
                mf4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = kh6.M0(2131754105, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M03;
                    deVar2.S = kh6.M0(2131689472, null);
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), new cx8(this, (byte) 2));
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                    showDialog(deVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new gg1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new w8(3));
            } else if (i == this.P2) {
                i3();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new y7b());
            } else if (i == this.h4) {
                presentFragment(new gqb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                d25.a1(false, yk0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                bs0 bs0Var = this.t2;
                if (bs0Var != null) {
                    bs0Var.k(!bs0Var.f(), new kk8(this, view, (byte) 21));
                }
            } else if (i == this.botPermissionBiometry) {
                cq0 cq0Var = this.u2;
                if (cq0Var != null) {
                    cq0Var.f = true;
                    cq0Var.e = !cq0Var.e;
                    cq0Var.i();
                    ((gtb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                gtb gtbVar = (gtb) view;
                gtbVar.setChecked(!gtbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = gtbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new qr7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.P3) {
                this.R4 = !this.R4;
                t3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.J6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.K6 - this.a.getPaddingTop());
                }
            } else if (i == this.Q3) {
                n3(false);
            } else if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new kw1(bundle7));
                }
            } else if (i == this.V2) {
                x09 x09Var = this.Z6;
                if ((x09Var == null || !x09Var.a()) && !Y1(i, view)) {
                    qtb qtbVar = (qtb) view;
                    if (qtbVar.d.getDrawable() != null) {
                        h3(qtbVar.getImageView());
                    }
                }
            } else if (i == this.I3) {
                X1(i, view);
            } else {
                q3(f, f2, i, view);
            }
        }
    }

    public final void I3(int i) {
        boolean z;
        SharedPreferences e1 = xi7.e1();
        if (!bm.R1()) {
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
            r4();
            if (e1.getBoolean("view_animations", true)) {
                this.J1 = i;
            } else if (i == 2) {
                this.n1 = true;
            }
        }
    }

    @Override
    public final void J(float f) {
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void J1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - bm.M(21.0f));
        this.c2 = 1.38f;
        float f = 0.0f;
        this.d2 = 0.0f;
        c2();
        r3();
        Z2(0, 1.0f, true);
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
        this.V6 = f;
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final void J2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.J2(int):void");
    }

    public final void J3(TLRPC.UserFull userFull, d19 d19Var, u09 u09Var) {
        boolean z;
        this.w2 = userFull;
        t3b t3bVar = this.T;
        if (t3bVar != null) {
            t3bVar.set(userFull.stars_rating);
        }
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setStories(this.w2.stories);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setHasStories(X2());
        }
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.setUserInfo(this.w2);
        }
        d19 d19Var2 = this.x2;
        if (d19Var2 == null) {
            this.x2 = d19Var;
        } else {
            d19Var = d19Var2;
        }
        if (d19Var == null) {
            d19Var = new d19(this.currentAccount);
            this.x2 = d19Var;
        }
        sb6 sb6Var = new sb6(this, (byte) 24);
        if (d19Var.c) {
            sb6Var.run();
        } else {
            d19Var.h.add(sb6Var);
        }
        this.x2.b(this.w2);
        u09 u09Var2 = this.z2;
        if (u09Var2 == null) {
            this.z2 = u09Var;
        } else {
            u09Var = u09Var2;
        }
        boolean z2 = true;
        if (u09Var == null) {
            u09Var = u09.c(this.currentAccount, this.w2, u09Var);
            this.z2 = u09Var;
            if (u09Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (u09Var != null) {
            sb6 sb6Var2 = new sb6(this, (byte) 20);
            if (u09Var.b) {
                sb6Var2.run();
            } else {
                u09Var.h.add(sb6Var2);
            }
        }
        eua euaVar = this.T0;
        if (euaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            euaVar.Q(20, z2);
            boolean x2 = x2();
            eua euaVar2 = this.T0;
            if (x2) {
                euaVar2.S(44);
            } else {
                euaVar2.u(44);
            }
        }
    }

    @Override
    public final void K() {
        u3(false);
    }

    public final void K2() {
        TLRPC.Document e;
        e41 h;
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
                    if (j != 0 && (e = qm.e(this.currentAccount, j)) != null && (h = m41.b0(this).h(e, 1, new hx8(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (Z1()) {
            } else {
                k3(false);
            }
        }
    }

    public final void K3(View view, float f) {
        boolean z;
        int i;
        if (this.p2) {
            if (this.q2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - d2()) + currentActionBarHeight + i, t63.h);
                return;
            }
            this.a.A0(0, view.getTop() - n2(), t63.h);
            return;
        }
        if (d2() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < n2() * 0.6f || f < -1000.0f) && this.Q1 > d2() * 0.6f)) {
                this.a.A0(0, (int) (this.Q1 - d2()), t63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < d2() * 0.6f) {
                this.a.A0(0, (int) this.Q1, t63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, t63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - n2(), t63.h);
        }
    }

    public final void L1() {
        ig9 ig9Var;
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
                    ig9Var = null;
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
                    dy8 dy8Var = this.a;
                    View G = dy8Var.G(view);
                    if (G != null) {
                        ig9Var = dy8Var.U(G);
                    }
                    ig9Var = (re9) ig9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (ig9Var != null) {
                    i = ig9Var.b();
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
                    a = r2f.a((-top) / bm.M(12.0f), 0.0f, 1.0f);
                }
                if (this.i6 != a) {
                    this.i6 = a;
                    f4();
                }
                if (this.r0 == null && this.actionBar.o0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.N4;
                if (i4 != -1 && !z) {
                    re9 re9Var = (re9) this.a.L(i4);
                    if (re9Var != null && re9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.o6 != z) {
                    this.o6 = z;
                    M1();
                    AnimatorSet animatorSet = this.l6;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.m6;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    h4(true);
                    n4();
                    s4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.p6, f));
                    this.O.L0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                    }
                    if (this.v0 != null || this.w0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new fx8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    O1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.l6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.l6.setInterpolator(t63.f);
                    this.l6.addListener(new ry8(this, (byte) 1));
                    this.l6.setDuration(150L);
                    this.l6.start();
                    dv7.e().k(dv7.w4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.Q1 != f2 && !this.H1) {
                    this.Q1 = f2;
                    this.d1.invalidate();
                    if (this.J1 != 0) {
                        if (this.Q1 > d2()) {
                            z2 = true;
                        }
                        this.M1 = z2;
                    }
                    Y2(true);
                }
            }
        }
    }

    public final void L2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = hf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = hf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                hf4.H(this.currentAccount);
                File L = hf4.L(x, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = op9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                vs5.z().P(l, op9.l(sb2, x.location.local_id, "@50_50"), ws5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                hf4.H(this.currentAccount);
                new File(str).renameTo(hf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                hf4.H(this.currentAccount);
                File L2 = hf4.L(x2, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.K2, null, true, true).renameTo(L2);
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
        if (!bm.R1() && !this.o2 && this.f0.getImageReceiver().E() && !bm.D1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        ny8 ny8Var = this.o0;
        ny8Var.I0 = true;
        ny8Var.L0 = this.L2;
        ny8Var.r1 = null;
        ny8Var.s1 = null;
        ny8Var.setCreateThumbFromParent(false);
        o4(true);
        M3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(xi7.w5));
        getNotificationCenter().k(dv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void L3() {
        mz8[] mz8VarArr;
        wl8 wl8Var;
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        a19 a19Var = new a19(this.glassEngine, baseSimpleGlass);
        this.f6 = a19Var;
        boolean z = this.H5;
        if (z && a19Var.l != (wl8Var = this.G5.r)) {
            a19Var.l = wl8Var;
            a19Var.b();
        }
        a19 a19Var2 = this.f6;
        float f2 = f2();
        if (a19Var2.o != f2) {
            a19Var2.o = f2;
            a19Var2.b();
        }
        vy8 vy8Var = this.c6;
        if (z) {
            by8 by8Var = this.O;
            sm0 sm0Var = this.f6.g;
            em3 em3Var = by8Var.S0;
            gpa gpaVar = by8Var.L0;
            if (gpaVar != null) {
                qm0 c = sm0Var.c(gpaVar, vy8Var, false);
                c.s(bm.M(18.0f));
                c.r(bm.M(6.666f));
                gpaVar.setBlurredBackground(c);
                gpaVar.invalidate();
                if (em3Var != null) {
                    qm0 c2 = sm0Var.c(em3Var, vy8Var, false);
                    c2.s(bm.M(24.0f));
                    c2.r(bm.M(7.0f));
                    em3Var.setBlurredBackground(c2);
                    em3Var.invalidate();
                }
                by8Var.f2 = sm0Var;
                by8Var.g2 = vy8Var;
                goa goaVar = by8Var.b0;
                if (goaVar != null) {
                    goaVar.k(sm0Var, vy8Var);
                }
            }
        }
        if (z && (mz8VarArr = this.e6) != null) {
            for (mz8 mz8Var : mz8VarArr) {
                qm0 c3 = this.f6.g.c(mz8Var, vy8Var, false);
                c3.r(bm.M(8.0f));
                c3.s(bm.M(22.0f));
                mz8Var.setBackground(c3);
            }
        }
        r09 r09Var = this.d1;
        if (r09Var != null) {
            a19 a19Var3 = this.f6;
            int i = r09Var.I;
            boolean z2 = r09Var.c;
            if (a19Var3.j != i || a19Var3.k != z2) {
                a19Var3.j = i;
                a19Var3.k = z2;
                a19Var3.b();
            }
        }
        this.f6.c(this.g6);
        bx8 bx8Var = this.a0;
        if (bx8Var != null) {
            bx8Var.setGlassFactory(this.f6.c);
        }
        d39 d39Var = this.c0;
        if (d39Var != null) {
            d39Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        xta xtaVar = this.simpleActionBar;
        a19 a19Var4 = this.f6;
        sm0 sm0Var2 = a19Var4.e;
        t45 t45Var = a19Var4.f;
        xtaVar.B0 = sm0Var2;
        xtaVar.C0 = t45Var;
        xtaVar.setBackground(null);
        this.a6 = v2e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        g4();
        baseSimpleGlass.p = this.l7;
        View view = new View(getParentActivity());
        this.q6 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new nd(this, (byte) 7));
        this.O.f(this.q6);
        int w0 = nwb.w0(nwb.a7, this.A0);
        s45 s45Var = this.R5;
        s45Var.a(w0);
        e45 b = baseSimpleGlass.b(this.q6);
        this.T5 = b;
        if (z) {
            b.H = s45Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.q6.setBackground(this.T5);
        View view2 = new View(getParentActivity());
        this.V5 = view2;
        e45 b2 = baseSimpleGlass.b(view2);
        this.S5 = b2;
        if (z) {
            b2.H = s45Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.V5.setBackground(this.S5);
        kz8 kz8Var = this.s5;
        kz8Var.addView(this.V5, kz8Var.indexOfChild(this.Z), k1f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new sb6(this, (byte) 23));
        E1();
        d4();
    }

    public final void M1() {
        int i;
        by8 by8Var = this.O;
        if (by8Var != null) {
            if (!this.o6 && this.n6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            by8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void M2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(ws5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                p4();
                d09 d09Var = this.d;
                if (d09Var != null) {
                    d09Var.f();
                }
                Y2(true);
            }
            ny8 ny8Var = this.o0;
            ws5 e = ws5.e(this.K2);
            this.L2 = e;
            ny8Var.A(e, ws5.e(this.J2));
            M3(true, false);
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new qr7(this, str, (byte) 14));
        }
        this.actionBar.x().requestLayout();
    }

    public final void M3(boolean z, boolean z2) {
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
            ih5 ih5Var = this.h0;
            if (z) {
                ih5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new dz8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        ih5 ih5Var2 = this.h0;
        if (z) {
            ih5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        ih5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final void N1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.Q6 = 0.0f;
        } else if (b == 2 && (!this.r5 || this.G1)) {
            oy8 oy8Var = this.r;
            if (oy8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = oy8Var.getAlpha();
            }
            this.Q6 = alpha;
        } else {
            int i = (this.e1 > njc.h(this.currentAccount).n ? 1 : (this.e1 == njc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        }
        if (this.e1 == njc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = bm.M(28.0f) * this.Q6;
            oy8 oy8Var2 = this.r;
            if (oy8Var2 != null) {
                oy8Var2.setTranslationX(p2(this.U6, this.W6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.Q6;
        }
        p09 p09Var = this.Y6;
        if (p09Var != null) {
            p09Var.e = 1.0f - f;
            p09Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.T6 = z2;
        n4();
    }

    public final void N2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 Q = m41.b0(this).Q(2131623990, 36, kh6.M0(2131746524, null));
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
                String M0 = kh6.M0(2131746520, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131746521, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        lu2.u(null, 2131743467, m41.b0(this), 2131624012, 36);
    }

    public final void N3() {
        boolean z;
        vy0 vy0Var;
        iy0 iy0Var;
        int i;
        int w0;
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
            vy0 i2 = js8.i(getParentActivity(), false, 1, null);
            iy0 iy0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != njc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-bm.M(14.0f));
            linearLayout.addView(limitPreviewView, k1f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, k1f.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                ic6[] ic6VarArr = new ic6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    k31 k31Var = new k31(parentActivity, null, (byte) 6);
                    ic6VarArr[i4] = k31Var;
                    k31Var.setGravity(17);
                    ic6VarArr[i4].setTextSize(1, 12.0f);
                    lxb.X(ic6VarArr[i4], nwb.y6, null);
                    lxb.G(ic6VarArr[i4], nwb.Xc, null);
                    frameLayout.addView(ic6VarArr[i4], k1f.e(-1, -1, 119));
                    ic6 ic6Var = ic6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ic6Var.setAlpha(f);
                    ic6 ic6Var2 = ic6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    ic6Var2.setScaleX(f2);
                    ic6 ic6Var3 = ic6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    ic6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final io7 io7Var = new io7(ic6VarArr, (byte) 19);
                if (a() == njc.h(this.currentAccount).e()) {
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
                    objArr = ic6VarArr;
                    vy0Var = i2;
                    lxb.X(ic6VarArr[b5], nwb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(bm.V2(kh6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        Chronometer chronometer = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = gi3.k(njc.t0, a());
                        chronometer.setText(bm.V2(kh6.a0(null, null, 2131744762, objArr2)));
                    }
                    iy0Var = iy0Var2;
                    b2 = b5;
                } else {
                    vy0Var = i2;
                    objArr = ic6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = kh6.H(',', "StarRatingFuture", max);
                    String H2 = kh6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    iy0Var = iy0Var2;
                    spannableStringBuilder.append((CharSequence) bm.G2(bm.Q2(kh6.M0(2131744776, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            io7 io7Var2 = io7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    io7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    io7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            io7 io7Var2 = io7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    io7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    io7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = kh6.H(',', "StarRatingFuturePreview1", max);
                String H4 = kh6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) bm.G2(bm.Q2(kh6.M0(2131744775, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        io7 io7Var2 = io7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                io7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                io7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        io7 io7Var2 = io7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                io7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                io7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                vy0Var = i2;
                iy0Var = iy0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(kh6.M0(2131744757, null));
            textView.setTextSize(1, 20.0f);
            int i7 = nwb.G6;
            lxb.X(textView, i7, this.A0);
            linearLayout.addView(textView, k1f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == njc.h(this.currentAccount).e()) {
                textView2.setText(bm.V2(kh6.M0(2131744758, null)));
                i = 1;
            } else {
                i = 1;
                op9.r(null, null, 2131744788, new Object[]{gi3.k(njc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            lxb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, k1f.t(-1, -2, 17, 20, 0, 20, 12));
            zs8 zs8Var = new zs8(parentActivity, this.A0);
            zs8Var.a.l(kh6.M0(2131744756, null), false);
            String M0 = kh6.M0(2131744791, null);
            int i8 = nwb.Di;
            zs8Var.b.setText(kh6.V(null, null, 2131744787, U1(M0, i8, this.A0)));
            zs8Var.d.setVisibility(8);
            ImageView imageView = zs8Var.c;
            imageView.setImageResource(2131231835);
            iwb iwbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            lxb.s(imageView, i7, iwbVar, mode);
            linearLayout.addView(zs8Var, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            zs8 zs8Var2 = new zs8(parentActivity, this.A0);
            zs8Var2.a.l(kh6.M0(2131744755, null), false);
            zs8Var2.b.setText(kh6.V(null, null, 2131744786, U1(kh6.M0(2131744791, null), i8, this.A0)));
            zs8Var2.d.setVisibility(8);
            ImageView imageView2 = zs8Var2.c;
            imageView2.setImageResource(2131231899);
            lxb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(zs8Var2, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            zs8 zs8Var3 = new zs8(parentActivity, this.A0);
            zs8Var3.a.l(kh6.M0(2131744754, null), false);
            String M02 = kh6.M0(2131744789, null);
            if (nwb.I.o()) {
                w0 = vo2.f(0.25f, nwb.w0(nwb.m6, this.A0), -16777216);
            } else {
                w0 = nwb.w0(nwb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            xi4 xi4Var = new xi4(9);
            xi4Var.w = M02;
            if (xi4Var.c != null) {
                xi4Var.c = null;
                xi4Var.a();
            }
            xi4Var.f = w0;
            xi4Var.n = false;
            spannableStringBuilder3.setSpan(xi4Var, 0, spannableStringBuilder3.length(), 0);
            zs8Var3.b.setText(kh6.V(null, null, 2131744785, spannableStringBuilder3));
            zs8Var3.d.setVisibility(8);
            ImageView imageView3 = zs8Var3.c;
            imageView3.setImageResource(2131231883);
            lxb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(zs8Var3, k1f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            l61 l61Var = new l61(this.A0, parentActivity, true);
            l61Var.setOnClickListener(new h00(iy0Var, (byte) 1));
            l61Var.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
            linearLayout.addView(l61Var, k1f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            vy0 vy0Var2 = vy0Var;
            vy0Var2.N = linearLayout;
            vy0Var2.show();
        }
    }

    public final void O1() {
        boolean z;
        t3b t3bVar = this.T;
        if (t3bVar != null) {
            if (!this.o6 && this.u6) {
                z = true;
            } else {
                z = false;
            }
            t3bVar.setVisibility(z);
        }
    }

    public final boolean O2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        xi7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (we2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = z16.p1;
        z16.z0(parentActivity, this, m41.b0(this), z2);
        if (!z || this.P4 != -1) {
            p4();
            d09 d09Var = this.d;
            if (d09Var != null) {
                d09Var.f();
            }
        }
        if (eVar instanceof kw1) {
            ((kw1) eVar).Xb(false, true);
        }
        return false;
    }

    public final void O3() {
        int i;
        int i2;
        Long l;
        if (this.k6 != null) {
            return;
        }
        c9a[] c9aVarArr = new c9a[1];
        Rect rect = bm.Q;
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            Drawable rightDrawable = xt1Var.getRightDrawable();
            xt1 xt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(xt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(xt1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - bm.M(i3);
        Point point = bm.q;
        int min = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = r2f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        wy8 wy8Var = new wy8(this, this, parentActivity, valueOf, i2, this.A0, i3, c9aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            wy8Var.setExpireDateHint(gi3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            wy8Var.setSelected(l2);
        } else {
            om omVar = this.G;
            if (omVar != null) {
                Drawable drawable = omVar.f[0];
                if (drawable instanceof qm) {
                    l = Long.valueOf(((qm) drawable).h());
                    wy8Var.setSelected(l);
                }
            }
            l = null;
            wy8Var.setSelected(l);
        }
        wy8Var.setSaveState(3);
        wy8Var.y(this.G, this.f);
        xy8 xy8Var = new xy8(this, wy8Var);
        this.k6 = xy8Var;
        c9aVarArr[0] = xy8Var;
        int[] iArr = new int[2];
        xt1 xt1Var3 = this.f;
        if (xt1Var3 != null) {
            xt1Var3.getLocationOnScreen(iArr);
        }
        c9aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        c9aVarArr[0].a();
    }

    @Override
    public final void P(boolean z, boolean z2) {
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(0.0f);
    }

    public final void P1(int i) {
        boolean x0 = kra.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            l61[] l61VarArr = this.C5;
            if (i > 0) {
                l61VarArr[0].i(kh6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                l61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && xi7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(kh6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void P2(TLRPC.User user, String str, boolean z, boolean z2) {
        esb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void P3() {
        int i = 0;
        this.O.L0.setReordering(false);
        by8 by8Var = this.O;
        gpa gpaVar = by8Var.L0;
        if (by8Var.y1 != null && gpaVar != null) {
            boolean p0 = by8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = gpaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = kra.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(bm.M(69.0f)).setDuration(180L).setInterpolator(t63.h).withEndAction(new sb6(this, (byte) 17)).start();
        m41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void Q1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Q1(boolean):void");
    }

    public final void Q2() {
        xi7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void Q3() {
        int w0;
        int w02;
        if (!this.q2) {
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                Object tag = oy8Var.getTag();
                boolean z = tag instanceof Integer;
                oy8 oy8Var2 = this.r;
                if (z) {
                    oy8Var2.setTextColor(F1(nwb.w0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    oy8Var2.setTextColor(F1(nwb.w0(nwb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = nwb.w0(nwb.gd, this.A0);
                }
                drawable.setColorFilter(w02, PorterDuff.Mode.MULTIPLY);
            }
            v1a v1aVar = this.L;
            if (v1aVar != null) {
                v1aVar.b(nwb.w0(nwb.h8, this.A0));
            }
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(nwb.w0(nwb.ki, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.F6 == null) {
                    i = nwb.w0(nwb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 != null) {
                    w0 = 553648127;
                } else {
                    w0 = nwb.w0(nwb.f8, this.A0);
                }
                aVar2.K(w0, false);
            }
        }
        W3();
        w4();
    }

    @Override
    public final void R() {
        cra craVar;
        by8 by8Var = this.O;
        if (by8Var != null && (craVar = this.R) != null) {
            by8Var.setNewMediaCounts(craVar.c);
        }
        if (this.d != null) {
            j4(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void R1(Context context) {
        int i;
        this.a1 = new i80(context, this.T0.getPopupLayout().getSwipeBack(), new cy8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int w0 = nwb.w0(nwb.n6, this.A0);
            i80 i80Var = this.a1;
            ic6 ic6Var = (ic6) i80Var.e;
            if (ic6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) kh6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) bm.N2(kh6.M0(2131753832, null), w0, new bz(i80Var, (byte) 8)));
                ic6Var.setText(spannableStringBuilder);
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
        f1c a = f1c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, kh6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        S3();
    }

    public final void R2(TLRPC.User user) {
        int i;
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                p4();
                this.d.f();
            } else {
                j4(false, false);
            }
        }
        if (this.N4 == -1) {
            if (!this.o2 && !bm.R1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    d09 d09Var = this.d;
                    if (i3 >= d09Var.f.O2) {
                        break;
                    }
                    ig9 a = d09Var.a(null, d09Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((n2() + i4) + i2));
                dy8 dy8Var = this.a;
                dy8Var.setPadding(0, dy8Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, n2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                y3(1.0f);
                this.Q1 = n2();
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void R3() {
        int i;
        float f;
        i46 i46Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            bx8 bx8Var = this.a0;
            boolean z = this.G1;
            bx8Var.e = z;
            if (z && this.J1 == 2 && (i46Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * i46Var.getHeight());
                this.a0.setAlpha(this.T1);
                bx8 bx8Var2 = this.a0;
                bx8Var2.x = bm.M(74.0f);
                bx8Var2.setTranslationY(this.a.getMeasuredWidth());
                bx8Var2.invalidate();
            } else {
                bx8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - bm.M(f);
                float min = Math.min(bm.M(74.0f), M - f2);
                bx8 bx8Var3 = this.a0;
                bx8Var3.x = min;
                bx8Var3.setTranslationY(M - min);
                bx8Var3.invalidate();
            }
            ImageView imageView = this.P0;
            if (imageView != null && imageView.getTag() != null) {
                this.a0.getClass();
                if (this.P0.getVisibility() == 0) {
                    this.P0.setVisibility(8);
                }
                if (this.P0.getTag() instanceof t7) {
                    ((t7) this.P0.getTag()).setAlpha(1.0f);
                }
            }
        }
    }

    public final void S1() {
        if (this.fragmentView != null && this.N6 && this.z2 != null && getParentActivity() != null) {
            x09 x09Var = this.Z6;
            if (x09Var != null) {
                x09Var.b(this.z2);
                this.Z6.invalidate();
                return;
            }
            x09 x09Var2 = new x09(this, this.z2);
            this.Z6 = x09Var2;
            ((FrameLayout) this.fragmentView).addView(x09Var2, k1f.e(-1, -1, 55));
        }
    }

    public final void S2(ValueAnimator valueAnimator, float f, boolean z) {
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
        Y2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        oy8 oy8Var = this.r;
        if (!this.o6) {
            f4 = f2;
        }
        oy8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            eua euaVar = this.U0;
            if (euaVar.G.getWidth() != 0 && !euaVar.e.isFocused()) {
                euaVar.e.requestFocus();
                bm.H3(euaVar.e);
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
        eua euaVar2 = this.T0;
        if (euaVar2 != null) {
            euaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        eua euaVar3 = this.T0;
        if (euaVar3 != null) {
            euaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void S3() {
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

    public final void T1(Context context) {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            bm.E2(xtaVar);
        }
        cz8 cz8Var = new cz8(this, context, this.A0);
        this.simpleActionBar = cz8Var;
        cz8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        xta xtaVar2 = this.simpleActionBar;
        if (z) {
            xtaVar2.setBackButtonImage(2131232511);
            this.simpleActionBar.setBackButtonContentDescription(kh6.M0(2131746166, null));
        } else {
            xtaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
        }
    }

    public final void T2() {
        tb7.b(getParentActivity(), this.currentAccount, a(), true, null, new sb6(this, (byte) 18), this.A0);
    }

    public final void T3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            by8 by8Var = this.O;
            if (by8Var != null && by8Var.isAttachedToWindow()) {
                M = bm.M(232.0f) - (this.a.getMeasuredHeight() - this.O.getY());
            } else {
                M = bm.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            nn0 nn0Var = this.j6;
            nn0Var.a(z, true);
            float f = nn0Var.e;
            this.y5.setTranslationY(bm.X1(f, bm.M(60.0f), 0));
            this.y5.setAlpha(f);
            FrameLayout frameLayout = this.y5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            e41 e41Var = e41.x;
            if (e41Var != null) {
                e41Var.l();
            }
        }
    }

    public final void U2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, xt1 xt1Var) {
        ws5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            v11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        lt8 lt8Var = new lt8(this, this.currentAccount, user, null, null, this.A0);
        xt1Var.getLocationOnScreen(new int[2]);
        lt8Var.m2 = xt1Var.j0;
        lt8Var.n2 = xt1Var.k0;
        lt8Var.q2 = xt1Var.getScaleX();
        lt8Var.o2 = xt1Var.getLeft();
        lt8Var.p2 = xt1Var.getTop();
        lt8Var.r2 = xt1Var;
        Drawable rightDrawable = xt1Var.getRightDrawable();
        om omVar = this.G;
        if (rightDrawable == omVar && omVar != null) {
            Drawable drawable = omVar.f[0];
            if (drawable instanceof qm) {
                lt8Var.q2 *= 0.98f;
                TLRPC.Document document = ((qm) drawable).e;
                if (document != null) {
                    lf0 lf0Var = new lf0(getParentActivity());
                    tob d = vr3.d(document.thumbs, nwb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = ws5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && pa7.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = ws5.b(document);
                        str = "160_160";
                    }
                    ws5 ws5Var = b;
                    String str2 = str;
                    lf0Var.setLayerNum(7);
                    lf0Var.setRoundRadius(bm.M(4.0f));
                    lf0Var.k(ws5Var, str2, ws5.c(x, document), "140_140", d, document);
                    if (((qm) this.G.f[0]).c()) {
                        lf0Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        lt8Var.t2 = pa7.j1(document);
                    } else {
                        lt8Var.t2 = pa7.j1(document);
                    }
                    lt8Var.s2 = lf0Var;
                    lt8Var.v2 = true;
                }
            }
        }
        showDialog(lt8Var);
    }

    public final void U3() {
        boolean z;
        yl5 yl5Var = this.a7;
        if (yl5Var != null) {
            float f = 0.0f;
            yl5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-yl5Var.getPaddingLeft()));
            float V1 = bm.V1(this.m2, this.n2);
            yl5 yl5Var2 = this.a7;
            yl5Var2.setTranslationY(((this.f.getY() + (-yl5Var2.getPaddingBottom())) - bm.M(24.0f)) + bm.X1(V1, bm.M(6.0f), -bm.M(12.0f)));
            this.a7.i(vo2.f(V1, this.b7, 1342177280));
            if (this.Q1 >= bm.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.c7;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.a7.animate();
            this.c7 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            js8.t(animate.alpha(f), t63.g, 200L);
        }
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final void V1(float f) {
        boolean z;
        ValueAnimator ofFloat;
        long j;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.I6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.I6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new fx8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.I6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.I6.addListener(new ry8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void V2(boolean z) {
        boolean z2;
        boolean c0 = we2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        dk.r(this, false, chat, null, false, z2, z, !c0, new cx8(this, (byte) 12));
    }

    public final void V3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231870);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231871);
            drawable.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.p7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232179);
            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new xc8(drawable, drawable2, bm.M(1.0f), -bm.M(1.0f)));
        }
    }

    @Override
    public final void W() {
        int i;
        String str;
        int size;
        int i2;
        by8 by8Var = this.O;
        if (by8Var != null && this.r != null) {
            int closestTab = by8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        H3(kh6.M0(2131745073, null));
                    } else {
                        H3(kh6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        H3(kh6.G(i2, "Photos", new Object[0]) + ", " + kh6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    H3(kh6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    H3(kh6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    H3(kh6.M0(2131750784, null));
                } else {
                    H3(kh6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    H3(kh6.M0(2131743108, null));
                } else {
                    H3(kh6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    H3(kh6.M0(2131745075, null));
                } else {
                    H3(kh6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    H3(kh6.M0(2131748054, null));
                } else {
                    H3(kh6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    H3(kh6.M0(2131754875, null));
                } else {
                    H3(kh6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                H3(kh6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                H3(this.r.getText());
            } else if (closestTab != 8 && !kra.x0(closestTab)) {
                if (closestTab == 13) {
                    H3(this.O.Q(true));
                } else if (closestTab == 9) {
                    H3(kh6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    zh7 L0 = xi7.s1(this.currentAccount).L0(a());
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
                    H3(kh6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    k1a F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            j1a j1aVar = (j1a) arrayList.get(i10);
                            if (j1aVar.a == a) {
                                i = j1aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    H3(kh6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    goa goaVar = this.O.b0;
                    if (goaVar != null) {
                        i3 = goaVar.getGiftsCount();
                    }
                    H3(kh6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        H3(kh6.M0(2131745067, null));
                    } else {
                        H3(kh6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                by8 by8Var2 = this.O;
                if (z) {
                    H3(by8Var2.Q(false));
                } else if (by8Var2.Y(closestTab) > 0) {
                    H3(kh6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    H3(kh6.M0(2131746291, null));
                }
            }
        }
    }

    public final void W1(Canvas canvas, hf9 hf9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float f22 = f2();
        if (f22 < 1.0f) {
            f5 = f2;
            hf9.T0(canvas, rectF, f, f5, (1.0f - f22) * f3, this.A0);
            canvas2 = canvas;
            rectF2 = rectF;
            f4 = f;
        } else {
            canvas2 = canvas;
            f4 = f;
            f5 = f2;
            rectF2 = rectF;
        }
        float f6 = 0.0f;
        if (f22 > 0.0f && this.fragmentView != null) {
            hf9 hf9Var2 = hf9Var;
            float f7 = 0.0f;
            while (hf9Var2 != 0 && hf9Var2 != this.fragmentView) {
                f6 += hf9Var2.getX() - hf9Var2.getScrollX();
                f7 += hf9Var2.getY() - hf9Var2.getScrollY();
                if (hf9Var2.getParent() instanceof View) {
                    hf9Var2 = (View) hf9Var2.getParent();
                } else {
                    hf9Var2 = 0;
                }
            }
            float f8 = f3 * f22;
            float scrollX = f6 + hf9Var.getScrollX();
            float scrollY = f7 + hf9Var.getScrollY();
            s09 s09Var = this.G5;
            Matrix matrix = s09Var.g;
            r45 r45Var = s09Var.h;
            if (s09Var.b != null) {
                matrix.set(s09Var.f);
                matrix.postTranslate(-scrollX, -scrollY);
                r45Var.b.set(matrix);
                r45Var.a(f4, f5, f8, canvas2, rectF2);
            }
        }
    }

    public final void W3() {
        X3(this.E6);
    }

    public final void X1(int i, View view) {
        boolean z;
        wz5 K = wz5.K(this, view);
        K.Z(this.a.a1(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232113, kh6.M0(2131751725, null), new sb6(this, (byte) 5), z);
        K.b(2131232126, kh6.M0(2131751293, null), new sb6(this, (byte) 6), false);
        K.b(2131232118, kh6.M0(2131745987, null), new xh7(this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean X2() {
        if (getMessagesController().O1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void X3(float f) {
        int T0;
        ni7 ni7Var = this.F6;
        if (ni7Var != null) {
            T0 = vo2.f(0.25f, ni7Var.m(nwb.I.o()), -1);
        } else {
            T0 = bm.T0(this.n6, 1.0f, nwb.w0(nwb.oi, this.A0), nwb.w0(nwb.Dj, this.A0));
        }
        int i = nwb.Dj;
        int f2 = vo2.f(this.K5, nwb.w0(i, this.A0), -1);
        int f3 = vo2.f(Math.max(this.n6, this.U5), vo2.f(f, T0, -1), f2);
        om omVar = this.G;
        if (omVar != null) {
            omVar.k(Integer.valueOf(f3));
        }
        om omVar2 = this.H;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(vo2.f(this.n6, vo2.f(f, T0, -1711276033), nwb.w0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.E6 = f;
    }

    @Override
    public final boolean Y() {
        return this.A1;
    }

    public final boolean Y1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = kh6.M0(2131751725, null);
                String M02 = kh6.M0(2131743780, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = n18.k0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = kh6.M0(2131746331, null);
                        M02 = kh6.M0(2131752735, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = kh6.M0(2131746326, null);
                        M02 = kh6.M0(2131752667, null);
                    } else if (i == this.M3) {
                        str = bkc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = kh6.M0(2131746344, null);
                        M02 = kh6.M0(2131743253, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = kh6.M0(2131746961, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.d0(this.w2.birthday);
                        M02 = kh6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = kh6.M0(2131753706, null);
                    }
                }
                wz5 K = wz5.K(this, view);
                K.Z(this.a.a1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232430, kh6.M0(2131746322, null), new sb6(this, (byte) 7), false);
                    }
                    K.b(2131232223, kh6.M0(2131746324, null), new sb6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232113, M0, new wd8(this, str, M02, (byte) 12), false);
                }
                if (i == this.P3) {
                    K.b(2131232126, kh6.M0(2131746330, null), new sb6(this, (byte) 10), false);
                    K.b(2131232118, kh6.M0(2131746329, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131752736, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131752737, null);
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                        @Override
                                        public final void m(de deVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131752668, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131752669, null);
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() {
                                        @Override
                                        public final void m(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232126, kh6.M0(2131746325, null), new sb6(this, (byte) 11), false);
                    K.b(2131232118, kh6.M0(2131746323, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131752736, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131752737, null);
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                        @Override
                                        public final void m(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131752668, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131752669, null);
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() {
                                        @Override
                                        public final void m(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232126, kh6.M0(2131746286, null), new sb6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231902, kh6.M0(2131746312, null), new sb6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232126, kh6.M0(2131746391, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.s7;
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = kh6.M0(2131753702, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = kh6.M0(2131753703, null);
                                        alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = kh6.M0(2131746348, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = kh6.M0(2131746349, null);
                                        alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232118, kh6.M0(2131745987, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.s7;
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = kh6.M0(2131753702, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = kh6.M0(2131753703, null);
                                        alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = kh6.M0(2131746348, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = kh6.M0(2131746349, null);
                                        alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && we2.K(M03, false) != null) {
                            K.b(2131232113, kh6.M0(2131746347, null), new kk8(this, M03, (byte) 20), false);
                        }
                        K.b(2131232126, kh6.M0(2131746350, null), new sb6(this, (byte) 8), false);
                        K.b(2131232118, kh6.M0(2131745987, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.s7;
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = kh6.M0(2131753702, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = kh6.M0(2131753703, null);
                                        alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = kh6.M0(2131746348, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = kh6.M0(2131746349, null);
                                        alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() {
                                            @Override
                                            public final void m(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.s7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232126, kh6.M0(2131746343, null), new sb6(this, (byte) 13), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void Y2(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float V1;
        lf0 currentItemView;
        float f4;
        float V12;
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
        xt1 xt1Var;
        int w0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float I1 = I1();
        c4();
        dy8 dy8Var = this.a;
        if (dy8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dy8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        v4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            dy8 dy8Var2 = this.a;
            if (this.Q1 > n2() && this.Q1 < (d2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            dy8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            H1();
            return;
        }
        int n2 = n2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (we2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            v4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (op9.v(I1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - bm.M(21.0f));
            if (!this.G1) {
                u29 u29Var = this.u0;
                if (u29Var != null) {
                    f12 = -bm.M(29.0f);
                    ou7 ou7Var = u29Var.n;
                    if (ou7Var != null && ou7Var.c) {
                        f12 = ou7Var.e.centerY();
                    }
                } else {
                    f12 = -bm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = bm.m;
                } else {
                    i6 = 0;
                }
                this.b2 = bm.U1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - bm.M(21.0f)), I1);
            } else {
                this.b2 = translationY;
            }
            if (this.G1) {
                f = this.S1;
            } else {
                f = this.Q1;
            }
            float f13 = n2;
            if (f <= f13 && !this.q2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float w = j07.w(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - o2(), 1.0f, 0.0f);
                this.i2 = w;
                f3 = 18.0f;
                this.c2 = (bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                py8 py8Var = this.v0;
                if (py8Var != null) {
                    py8Var.invalidate();
                }
                q29 q29Var = this.w0;
                if (q29Var != null) {
                    q29Var.invalidate();
                }
                float min = Math.min(bm.O(2000.0f), Math.max(bm.O(1100.0f), Math.abs(this.j2))) / bm.O(1100.0f);
                d2();
                boolean z3 = this.p2;
                int i8 = dv7.w4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean A2 = A2();
                            eua euaVar = this.T0;
                            if (!A2) {
                                euaVar.S(21);
                            } else {
                                euaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        eua euaVar2 = this.U0;
                        if (euaVar2 != null) {
                            euaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        dv7.e().k(i8, Boolean.TRUE);
                        h4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = bm.V1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        py8 py8Var2 = this.v0;
                        if (py8Var2 != null && !py8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new fb4((byte) 1));
                            this.k2.setDuration((((1.0f - V12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(t63.j);
                            this.k2.setDuration(((1.0f - V12) * 250.0f) / min);
                        }
                        this.k2.addListener(new ry8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = bm.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - d2()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.x6 = this.f.getTranslationY();
                        this.y6 = this.r.getTranslationY();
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
                            f4 = (-(1.0f - this.T1)) * bm.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(bm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - d2()) - bm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(p2(bm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(q2((((f14 - d2()) - bm.O(10.0f)) - this.r.getBottom()) + f4));
                        U3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        dv7.e().k(i8, Boolean.TRUE);
                        h4(true);
                        eua euaVar3 = this.T0;
                        if (euaVar3 != null) {
                            euaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        eua euaVar4 = this.U0;
                        if (euaVar4 != null) {
                            euaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = bm.V1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(t63.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((V1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(nwb.w0(nwb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof zlc;
                            my8 my8Var = this.f0;
                            if (z5) {
                                my8Var.b0 = false;
                            } else {
                                my8Var.b0 = true;
                                my8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new ry8(this, (byte) 6));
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
                    c2();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        r3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(p2(this.g2, this.V6));
                        this.r.setTranslationY(q2(this.h2));
                        U3();
                    }
                }
            }
            boolean z6 = this.G1;
            if (z6 && this.J1 == 2) {
                float f15 = this.C6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = bm.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (bm.p * 21.0f));
                this.f.setPivotY(xt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = bm.X1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                py8 py8Var3 = this.v0;
                if (py8Var3 != null) {
                    py8Var3.setExpandProgress(1.0f);
                }
                q29 q29Var2 = this.w0;
                if (q29Var2 != null) {
                    q29Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) bm.U1(v2(), 0.0f, this.T1));
                this.Y.setTranslationX(bm.U1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(bm.U1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - bm.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                my8 my8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                my8Var2.I = f16;
                my8Var2.J = f17;
                my8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = nwb.w0(nwb.v8, this.A0);
                }
                aVar.L(vo2.f(this.T1, w0, -1), false);
                v1a v1aVar = this.L;
                if (v1aVar != null) {
                    v1aVar.b(vo2.f(this.T1, nwb.w0(nwb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.F6 == null) {
                        i11 = vo2.f(this.T1, nwb.w0(nwb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                n63 n63Var = this.J;
                if (n63Var != null) {
                    n63Var.a(this.T1);
                    this.f.invalidate();
                }
                n63 n63Var2 = this.K;
                if (n63Var2 != null) {
                    n63Var2.a(this.T1);
                    this.f.invalidate();
                }
                X3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                U3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = bm.X1(I1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    u29 u29Var2 = this.u0;
                    if (u29Var2 != null) {
                        f5 = u29Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = bm.U1(f5, 96.0f, I1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - I1;
                }
                bx8 bx8Var = this.a0;
                if (bx8Var != null) {
                    if (this.G1) {
                        bx8Var.setAlpha(this.T1);
                    } else {
                        bx8Var.setAlpha(f6);
                    }
                }
                py8 py8Var4 = this.v0;
                if (py8Var4 != null) {
                    py8Var4.invalidate();
                }
                q29 q29Var3 = this.w0;
                if (q29Var3 != null) {
                    q29Var3.r = this.G1;
                    float l = Utilities.l((I1 - 0.3f) / 0.7f);
                    if (q29Var3.n != l) {
                        q29Var3.n = l;
                        q29Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = bm.U1(s2(0), 1.12f, I1);
                } else {
                    f7 = (0.12f * I1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    ry8 ry8Var = this.v6;
                    valueAnimator4.removeListener(ry8Var);
                    this.k2.addListener(ry8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    c2();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M = (((this.c2 * 100.0f) / 42.0f) * bm.M(42.0f)) - bm.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + M);
                    this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + M);
                    this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                    this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + M);
                    this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                    this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                    this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                    this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = bm.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight());
                if (this.G1) {
                    f8 = this.T1;
                } else {
                    f8 = I1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = bh4.A(1.0f, this.T1, 0.0f, (bm.M(7.0f) * I1) + bm.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(bm.p * 11.0f)) * I1) + f18 + bm.M(24.0f);
                if (this.G1) {
                    f9 = (this.C6 - bm.M(109.0f)) + bm.M(48.0f);
                } else {
                    f9 = -bm.O(46.0f);
                }
                p09 p09Var = this.Y6;
                if (p09Var != null) {
                    p09Var.setAlpha((int) (255.0f * I1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = bm.U1(s2(1), 1.0f, I1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                Z2(0, I1, false);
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
                this.V6 = f11;
                if (this.G1) {
                    min2 = bm.U1(t2(f9, 0, this.f), min2, I1);
                    min3 = bm.U1(t2(f9, 1, this.r), min3, I1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(p2(min3, this.V6 * I1));
                    this.r.setTranslationY(q2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (bm.R1()) {
                    i4 = bm.M(490.0f);
                } else {
                    i4 = bm.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - bm.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                U3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                Z2(0, I1, true);
            }
        }
        a4(currentActionBarHeight);
        if (I1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void Y3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final boolean Z1() {
        ig9 ig9Var;
        View view;
        if ((this.J0 || (!bm.R1() && !this.o2)) && this.f0.getImageReceiver().E() && !bm.D1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                ig9Var = null;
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
                dy8 dy8Var = this.a;
                View G = dy8Var.G(view);
                if (G != null) {
                    ig9Var = dy8Var.U(G);
                }
                if (ig9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(ig9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Z2(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Z2(int, float, boolean):void");
    }

    public final void Z3() {
        if (!this.q1 && we2.c0(this.F2)) {
            cx7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new tg2(notificationsController, -this.f1, new ux8(this, (byte) 0), (byte) 6));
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

    public final void a2() {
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

    public final void a4(float f) {
        e09 e09Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((e09Var = this.N) != null && (valueAnimator = e09Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        r09 r09Var = this.d1;
        if (r09Var != null) {
            r09Var.F.setTranslate(0.0f, this.b2 - r09Var.y);
            r09 r09Var2 = this.d1;
            RadialGradient radialGradient = r09Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(r09Var2.F);
            }
            this.d1.invalidate();
        }
        Y3();
        R3();
        k4();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.ji));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.h8));
        hashSet.add(Integer.valueOf(nwb.qi));
        hashSet.add(Integer.valueOf(nwb.ki));
        hashSet.add(Integer.valueOf(nwb.gd));
        hashSet.add(Integer.valueOf(nwb.f8));
    }

    public final boolean b2() {
        jq5 jq5Var;
        if (this.J1 != 0 && (jq5Var = this.parentLayout) != null && jq5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof kw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void b3(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !xi7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new sb6(this, (byte) 28), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dk.r(this, false, chat, X1, z2, true, false, true, new yx8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                }
            } else if (this.l1) {
                dk.g0(this, this.e1, X1, null, this.E2, false, null, new kg1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = kh6.M0(2131753677, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(kh6.a0("AreYouSureBlockContact2", null, 2131754104, sx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(kh6.M0(2131753678, null), new cx8(this, (byte) 11));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, this.A0);
                }
            }
        }
    }

    public final void b4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        u29 u29Var = this.u0;
        float f = 1.0f;
        if (z) {
            u29Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            u29 u29Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            u29Var2.setVisibility(i);
        } else {
            u29Var.setHideProgress(this.d2);
        }
        py8 py8Var = this.v0;
        if (py8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = bm.U1(1.0f, 0.0f, bm.A1(f2, 0.0f, 0.5f));
            }
            py8Var.setAlpha(f);
        }
        d4();
    }

    public final void c2() {
        if (this.a == null) {
            return;
        }
        float h = nq1.h(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = h;
        if (this.G1) {
            h = bm.U1(this.C6, h, this.T1);
            this.a2 = h;
        }
        this.Y.setTranslationX(h);
    }

    public final void c3(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                ptc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            ue2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    r16.y0(getParentActivity(), -chat.id, accountInstance, new ic8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            ptc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void c4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float I1 = 1.0f - ((1.0f - I1()) * this.simpleActionBar.getActionModeFactor());
            pu puVar = this.Z;
            if (puVar != null && this.R1 != I1) {
                this.R1 = I1;
                puVar.invalidate();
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
        this.F6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(android.content.Context r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createActionBar(android.content.Context):org.telegram.ui.ActionBar.a");
    }

    @Override
    public final android.view.View createView(android.content.Context r49) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final hf9 d() {
        return this.a;
    }

    public final int d2() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return bm.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void d3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && bkc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                k10.v(kh6.a0(null, null, 2131743330, gi3.s(a())), m41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            am5.h.a();
        }
        showDialog(new a35(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void d4() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int d2 = d2();
            if (d2 > 0) {
                a = r2f.a(1.0f - (this.Q1 / d2), 0.0f, 1.0f);
            } else {
                a = r2f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.U5;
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
            this.U5 = f;
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(this.X5);
            }
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                oy8Var.setTextColor(this.Y5);
            }
            W3();
            if (z3) {
                dv7.e().k(dv7.w4, Boolean.TRUE);
            }
            r09 r09Var = this.d1;
            if (r09Var != null) {
                r09Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        g4();
        f4();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        d09 d09Var;
        boolean z;
        jq5 jq5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        dy8 dy8Var;
        dy8 dy8Var2;
        re9 re9Var;
        if (i != dv7.G5 && i != dv7.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = xi7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        o4(true);
                    }
                    if ((intValue & 1024) != 0 && (dy8Var2 = this.a) != null && (re9Var = (re9) dy8Var2.M(this.H3, false)) != null) {
                        this.d.t(re9Var, this.H3);
                    }
                } else if (this.f1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            j4(true, false);
                        } else {
                            m4(true);
                        }
                        o4(true);
                    }
                    if (objArr3 != null && (dy8Var = this.a) != null) {
                        int childCount = dy8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof kjc) {
                                ((kjc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == dv7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    m4(true);
                    o4(false);
                }
            } else if (i != dv7.N && i != dv7.d1) {
                if (i == dv7.c0) {
                    if (this.j1) {
                        bm.f3(new kk8(this, objArr, (byte) 26));
                    }
                } else if (i == dv7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        j4(false, false);
                        o54 o54Var = this.Y1;
                        if (o54Var != null) {
                            o54Var.i();
                        }
                    }
                } else if (i == dv7.i0) {
                    boolean z5 = this.k1;
                    if (getMessagesController().z0.indexOfKey(this.e1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.k1 = z2;
                    if (z5 != z2) {
                        Q1(true);
                        j4(false, false);
                    }
                } else if (i == dv7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && we2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = xi7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            by8 by8Var = this.O;
                            if (by8Var != null) {
                                by8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Q1(false);
                                }
                            }
                            py8 py8Var = this.v0;
                            if (py8Var != null && (chatFull3 = this.v2) != null) {
                                py8Var.setStories(chatFull3.stories);
                            }
                            q29 q29Var = this.w0;
                            if (q29Var != null) {
                                q29Var.c();
                            }
                            my8 my8Var = this.f0;
                            if (my8Var != null) {
                                my8Var.setHasStories(X2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = o21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                bx8 bx8Var = this.a0;
                                if (bx8Var != null) {
                                    bx8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == dv7.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                        j4(true, false);
                    }
                    TLRPC.Chat chat3 = this.F2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        j4(true, false);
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
                        a2();
                        ny8 ny8Var = this.o0;
                        if (ny8Var != null && !this.q1) {
                            ny8Var.setChatInfo(this.v2);
                        }
                        j4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            Q1(true);
                        }
                        o54 o54Var2 = this.Y1;
                        if (o54Var2 != null) {
                            o54Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            h2(true);
                        }
                        S3();
                        u4();
                        py8 py8Var2 = this.v0;
                        if (py8Var2 != null && (chatFull = this.v2) != null) {
                            py8Var2.setStories(chatFull.stories);
                        }
                        q29 q29Var2 = this.w0;
                        if (q29Var2 != null) {
                            q29Var2.c();
                        }
                        my8 my8Var2 = this.f0;
                        if (my8Var2 != null) {
                            my8Var2.setHasStories(X2());
                        }
                        by8 by8Var2 = this.O;
                        if (by8Var2 != null) {
                            by8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == dv7.s) {
                    removeSelfFromStack(true);
                } else if (i == dv7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (jq5Var = this.parentLayout) != null && jq5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == dv7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        j4(false, false);
                    }
                } else if (i == dv7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        t3b t3bVar = this.T;
                        if (t3bVar != null) {
                            t3bVar.set(userFull.stars_rating);
                        }
                        py8 py8Var3 = this.v0;
                        if (py8Var3 != null) {
                            py8Var3.setStories(this.w2.stories);
                        }
                        q29 q29Var3 = this.w0;
                        if (q29Var3 != null) {
                            q29Var3.c();
                        }
                        my8 my8Var3 = this.f0;
                        if (my8Var3 != null) {
                            my8Var3.setHasStories(X2());
                        }
                        by8 by8Var3 = this.O;
                        if (by8Var3 != null) {
                            by8Var3.setUserInfo(this.w2);
                        }
                        if (this.r0 != null) {
                            if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                                this.d.g(this.X2);
                            }
                            if (this.s1) {
                                j4(false, false);
                            }
                        } else {
                            if (!this.G1 && !this.L0) {
                                Q1(true);
                            } else {
                                this.I1 = true;
                            }
                            j4(false, false);
                            by8 by8Var4 = this.O;
                            if (by8Var4 != null) {
                                by8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                cra craVar = this.R;
                                if (craVar == null || craVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    Y2(true);
                                }
                            }
                        }
                        S3();
                        u4();
                        if (this.x2 == null && !C2()) {
                            d19 d19Var = new d19(this.currentAccount);
                            this.x2 = d19Var;
                            sb6 sb6Var = new sb6(this, (byte) 19);
                            if (d19Var.c) {
                                sb6Var.run();
                            } else {
                                d19Var.h.add(sb6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!C2()) {
                            u09 u09Var = this.z2;
                            u09 c = u09.c(this.currentAccount, this.w2, u09Var);
                            this.z2 = c;
                            if (c != u09Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                sb6 sb6Var2 = new sb6(this, (byte) 20);
                                if (c.b) {
                                    sb6Var2.run();
                                } else {
                                    c.h.add(sb6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean x2 = x2();
                            eua euaVar = this.T0;
                            if (x2) {
                                euaVar.S(44);
                            } else {
                                euaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != dv7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                pa7 pa7Var = (pa7) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = pa7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (d09Var = this.d) != null) {
                                        d09Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == dv7.n4) {
                        dy8 dy8Var3 = this.a;
                        if (dy8Var3 != null) {
                            dy8Var3.m1();
                        }
                    } else if (i == dv7.C4) {
                        j4(false, false);
                    } else if (i == dv7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        p4();
                        d09 d09Var2 = this.d;
                        if (d09Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                d09Var2.f();
                            }
                        }
                    } else if (i == dv7.v5) {
                        if (this.q1) {
                            o4(false);
                        }
                    } else if (i == dv7.F1) {
                        o09 o09Var = this.e;
                        if (o09Var != null) {
                            o09Var.c = o09.I(this);
                            this.e.w.clear();
                            this.e.K();
                            o09 o09Var2 = this.e;
                            o09Var2.J(o09Var2.E);
                        }
                    } else if (i == dv7.e0) {
                        o4(false);
                    } else if (i != dv7.A5 && i != dv7.K5) {
                        if (i == dv7.l3) {
                            eua euaVar2 = this.T0;
                            if (euaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                euaVar2.Q(20, z3);
                            }
                            V3();
                        } else if (i == dv7.k5) {
                            V3();
                        } else if (i == dv7.B3) {
                            j4(false, false);
                        } else if (i == dv7.F3) {
                            j4(false, false);
                        } else if (i == dv7.G3) {
                            j4(false, false);
                        } else if (i == dv7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                jq5 jq5Var2 = this.parentLayout;
                                if (jq5Var2 != null && jq5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == dv7.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                p4();
                                W();
                                d09 d09Var3 = this.d;
                                if (d09Var3 != null) {
                                    d09Var3.f();
                                }
                            }
                        } else if (i == dv7.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !C2()) {
                                if (this.N4 < 0) {
                                    p4();
                                    W();
                                    d09 d09Var4 = this.d;
                                    if (d09Var4 != null) {
                                        d09Var4.f();
                                    }
                                    bm.f3(new sb6(this, (byte) 21));
                                    return;
                                }
                                by8 by8Var5 = this.O;
                                if (by8Var5 != null) {
                                    by8Var5.S1(true);
                                }
                            }
                        } else if (i == dv7.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                p4();
                                W();
                                dy8 dy8Var4 = this.a;
                                if (dy8Var4 != null && dy8Var4.e0()) {
                                    this.a.post(new sb6(this, (byte) 22));
                                    return;
                                }
                                d09 d09Var5 = this.d;
                                if (d09Var5 != null) {
                                    d09Var5.f();
                                }
                            }
                        } else if (i == dv7.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                wn6 wn6Var = this.C1;
                                if (wn6Var != null && (chatParticipant = (TLRPC.ChatParticipant) wn6Var.f(longValue5)) != null) {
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
                                        bm.Y3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        my8 my8Var4 = this.f0;
                        if (my8Var4 != null) {
                            my8Var4.setHasStories(X2());
                            this.f0.setRoundRadiusForExpand((int) bm.U1(v2(), 0.0f, this.l2));
                        }
                        py8 py8Var4 = this.v0;
                        if (py8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                py8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                py8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Q1(true);
            }
        } else if (we2.R(xi7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new jn0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        mt5 mt5Var = this.r0;
        if (mt5Var != null && mt5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        mt5 mt5Var = this.r0;
        if ((mt5Var == null || dialog != mt5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final int e2(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof zlc) {
            return ((zlc) imageReceiver.t()).a.a();
        }
        return bm.p(this.f0.getImageReceiver().n());
    }

    public final void e3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new ox6(this, z, zArr, (byte) 16), new ug(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        dv7.e().k(dv7.N4, new Object[0]);
    }

    public final void e4() {
        int i;
        by8 by8Var = this.O;
        if (by8Var != null && this.s6 != 0) {
            int i2 = 0;
            if (by8Var.isAttachedToWindow()) {
                if (this.H5) {
                    i = bm.M(44.0f);
                } else {
                    i = 0;
                }
                int max = Math.max(0, this.O.getTopPanelShift()) + i;
                if (this.O.getParent() == this.a) {
                    i2 = Math.max(0, max - Math.max(0, (int) this.O.getY()));
                } else {
                    i2 = max;
                }
            }
            int i3 = this.s6 + i2;
            E3(i3, this.V5);
            E3(i3, this.q6);
        }
    }

    @Override
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2() {
        if (this.G5.a != null) {
            return this.I5;
        }
        return 0.0f;
    }

    public final void f3(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.f3(android.view.View, float, float, boolean):void");
    }

    public final void f4() {
        float f;
        int pixel;
        if (this.V5 != null && this.q6 != null) {
            boolean z = true;
            int i = 0;
            float f2 = 0.0f;
            if (this.H5) {
                int w0 = nwb.w0(nwb.a7, this.A0);
                float f22 = f2();
                if (f22 > 0.0f) {
                    Bitmap bitmap = this.G5.a;
                    if (bitmap == null) {
                        pixel = 0;
                    } else {
                        pixel = bitmap.getPixel(bitmap.getWidth() / 2, 0);
                    }
                    w0 = vo2.f(f22, w0, pixel);
                }
                s45 s45Var = this.R5;
                if (s45Var.b != w0) {
                    s45Var.a(w0);
                    e45[] e45VarArr = {this.S5, this.T5};
                    for (int i2 = 0; i2 < 2; i2++) {
                        e45 e45Var = e45VarArr[i2];
                        if (e45Var != null) {
                            e45Var.updateColors();
                            e45Var.invalidateSelf();
                        }
                    }
                }
            }
            by8 by8Var = this.O;
            z = (by8Var != null && by8Var.getParent() == this.a && this.O.isAttachedToWindow()) ? false : false;
            float max = Math.max(Math.min(this.U5, this.i6), this.n6);
            View view = this.V5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.V5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.q6;
            if (z) {
                f2 = max;
            }
            view2.setAlpha(f2);
            if (z) {
                this.q6.setTranslationY(-(this.O.getY() + this.a.getY()));
            }
        }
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
                    if (we2.T(this.F2)) {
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
                        z10 = we2.w(4, this.F2);
                        if (we2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && we2.h(this.F2)) {
                            z11 = true;
                        }
                        if (we2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!we2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((we2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && we2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!we2.h(chat) && (!z7 || !we2.w(25, this.F2))) {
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
                        dx8 dx8Var = new dx8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof hf9) {
                            drawable = ((hf9) view.getParent()).a1(view, false);
                        } else {
                            drawable = null;
                        }
                        wz5 K = wz5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232123, kh6.M0(2131745265, null), new ex8(this, X1, (byte) 0), !z4);
                        if (!z4 && (z10 || z11 || z12 || z13)) {
                            K.k();
                        }
                        if (!z7 && TextUtils.isEmpty(str2)) {
                            i = 2131231908;
                        } else {
                            i = 2131231906;
                        }
                        int i4 = i;
                        if (z7) {
                            i2 = 2131751260;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751233;
                        }
                        K.l(i4, kh6.M0(i2, null), new e47(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751262;
                        } else {
                            i3 = 2131745211;
                        }
                        K.l(2131232059, kh6.M0(i3, null), new mk8(dx8Var, (byte) 19), z10);
                        K.l(2131232286, kh6.M0(2131752514, null), new ww7(this, channelParticipant2, chatParticipant, X1, dx8Var, (byte) 10), z12);
                        K.m(2131232338, new kk8(this, chatParticipant, (byte) 19), kh6.M0(2131748793, null), z13, true);
                        K.j0 = 190;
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

    public final om g2(long j) {
        if (this.H == null) {
            om omVar = new om(bm.M(17.0f), 2, this.f, false);
            this.H = omVar;
            int M = bm.M(1.0f);
            omVar.J = 0;
            omVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar2 = this.H;
        if (i != 0) {
            omVar2.j(j, false);
        } else {
            omVar2.g(null, false);
        }
        W3();
        return this.H;
    }

    public final void g3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, bkc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", bkc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, we2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", we2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, kh6.M0(2131752956, null)), 500);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void g4() {
        if (this.simpleActionBar != null && this.a6 != null) {
            a19 a19Var = this.f6;
            if (a19Var != null) {
                float m2 = m2();
                if (a19Var.n != m2) {
                    a19Var.n = m2;
                    a19Var.b();
                }
                a19 a19Var2 = this.f6;
                float f2 = f2();
                if (a19Var2.o != f2) {
                    a19Var2.o = f2;
                    a19Var2.b();
                }
            }
            int f = vo2.f(Math.max(this.U5, this.n6), this.W5, i2(nwb.G6));
            if (this.Z5 != f) {
                this.Z5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int Z1 = this.b6.Z1();
            if (this.h6 != Z1) {
                this.h6 = Z1;
                this.simpleActionBar.h0();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final im0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final iwb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        c20 c20Var = new c20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        by8 by8Var = this.O;
        if (by8Var != null) {
            arrayList.addAll(by8Var.getThemeDescriptions());
        }
        arrayList.add(new nxb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        arrayList.add(new nxb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (mxb) null, nwb.d8));
        arrayList.add(new nxb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.li));
        arrayList.add(new nxb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.mi));
        arrayList.add(new nxb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ni));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.x6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.o6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.u6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.v6));
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"detailTextView"}, (Drawable[]) null, (mxb) null, nwb.z6));
        int i = nwb.Hi;
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.Di;
        arrayList.add(new nxb(this.a, 131072, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.Fi;
        arrayList.add(new nxb(this.a, 196608, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.a, 131072, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.a, 196608, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        arrayList.add(new nxb(this.a, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, c20Var, nwb.n6));
        boolean z = this.o6;
        xt1 xt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new nxb(xt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (mxb) null, nwb.Dj));
            arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (mxb) null, nwb.d6));
            return arrayList;
        }
        arrayList.add(new nxb(xt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (mxb) null, nwb.pi));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (mxb) null, nwb.oi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return nwb.w0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        iwb iwbVar = this.A0;
        if (iwbVar != null) {
            drawable = iwbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final void h2(boolean z) {
        wn6 wn6Var;
        final int i;
        if (!this.B1 && (wn6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (wn6Var.m() != 0 && z) {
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
                    RectF rectF = ProfileActivity.s7;
                    bm.g3(new gx8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void h3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new a89(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (bkc.c(this.w2)) {
                k10.v(kh6.a0(null, null, 2131743330, gi3.s(this.e1)), m41.b0(this), 2131624012, 36);
            } else {
                showDialog(new a35(getParentActivity(), this.currentAccount, this.e1, null, null));
            }
        }
    }

    public final void h4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        by8 by8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.o6 && ((by8Var = this.O) == null || !by8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            eua euaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            F3(euaVar, z3, z);
            eua euaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            F3(euaVar2, z4, z);
            eua euaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            F3(euaVar3, z5, z);
            by8 by8Var2 = this.O;
            if (by8Var2 != null && by8Var2.J != null && by8Var2.h0(by8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            eua euaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            F3(euaVar4, z2, z7);
            by8 by8Var3 = this.O;
            if (by8Var3 != null) {
                boolean z10 = this.o6;
                if (z && !z6) {
                    z8 = true;
                }
                if (by8Var3.v2 != z10) {
                    by8Var3.v2 = z10;
                    by8Var3.C(z, z8);
                }
            }
        }
    }

    public final int i2(int i) {
        int i2;
        int w0 = nwb.w0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i != nwb.G6 && i != nwb.j5 && i != nwb.n6 && i != nwb.o6 && i != nwb.p6 && i != nwb.q6 && i != nwb.r6 && i != nwb.s6 && i != nwb.t6 && i != nwb.u6 && i != nwb.v6 && i != nwb.X8 && i != nwb.J6 && i != nwb.v8 && i != nwb.V6 && i != nwb.ui && i != nwb.Xc && i != nwb.Xl && i != nwb.zi && i != nwb.xi && i != nwb.u7 && i != nwb.t7 && i != nwb.w7 && i != nwb.Wl) {
                i2 = -922746881;
                if (i != nwb.o9 && i != nwb.p9 && i != nwb.m9 && i != nwb.x7) {
                    if (i != nwb.ji && i != nwb.ce && i != nwb.Ji) {
                        if (i != nwb.Ce && i != nwb.K6) {
                            if (i == nwb.M6) {
                                i2 = 1090519039;
                            } else if (i == nwb.c7) {
                                i2 = 452984831;
                            } else if (i == nwb.yi) {
                                i2 = 352321535;
                            } else if (i == nwb.e7) {
                                i2 = 268435455;
                            } else if (i == nwb.ti) {
                                i2 = -1275068417;
                            } else if (i == nwb.l8) {
                                i2 = -4655688;
                            } else if (i == nwb.p7) {
                                i2 = -18248;
                            } else if (i != nwb.L6 && i != nwb.I6) {
                                if (i != nwb.y6 && i != nwb.z6 && i != nwb.A6 && i != nwb.B6 && i != nwb.C6 && i != nwb.D6 && i != nwb.E6 && i != nwb.F6 && i != nwb.H6 && i != nwb.m6 && i != nwb.p5 && i != nwb.q5 && i != nwb.r5 && i != nwb.g9 && i != nwb.q9 && i != nwb.f7) {
                                    if (i == nwb.d7) {
                                        i2 = 620756991;
                                    } else if (i != nwb.i6 && i != nwb.j6) {
                                        if (i != nwb.G8 && i != nwb.Ai) {
                                            if (i == nwb.a6) {
                                                i2 = 0;
                                            }
                                        } else {
                                            i2 = 184549375;
                                        }
                                    } else {
                                        i2 = 536870911;
                                    }
                                }
                            }
                        } else {
                            i2 = 872415231;
                        }
                    }
                    i2 = -1627389953;
                }
            } else {
                i2 = -1;
            }
            if (f >= 1.0f) {
                return i2;
            }
            return vo2.f(f, w0, i2);
        }
        return w0;
    }

    public final void i3() {
        boolean z;
        ia9 ia9Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = njc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    mt5 mt5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mt5Var.n(z, new sb6(this, (byte) 25), new di8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    bx8 bx8Var = this.a0;
                    if (bx8Var != null) {
                        yw8 i = bx8.i(14, bx8Var.a);
                        if (i != null && (ia9Var = i.k) != null) {
                            ia9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    gtb gtbVar = this.N2;
                    if (gtbVar != null) {
                        gtbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            l3();
            return;
        }
        m3();
    }

    public final void i4() {
        TLRPC.User X1;
        boolean z;
        int i;
        int i2;
        if (this.s1 && this.X0 != null && this.W0 != null && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
            int i3 = 0;
            if (bkc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            c8 c8Var = this.X0;
            if (z) {
                i = 2131231917;
            } else {
                i = 2131231918;
            }
            c8Var.setIcon(i);
            c8 c8Var2 = this.X0;
            if (z) {
                i2 = 2131746286;
            } else {
                i2 = 2131746285;
            }
            c8Var2.setText(kh6.M0(i2, null));
            c8 c8Var3 = this.W0;
            if (bkc.p(X1) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override
    public final boolean isLightStatusBar() {
        int w0;
        if (!this.q2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                w0 = nwb.w0(nwb.w8, this.A0);
            } else if (!this.L5 || f2() <= 0.5f) {
                if (!this.o6 && this.U5 <= 0.5f) {
                    ni7 ni7Var = this.F6;
                    if (ni7Var != null) {
                        w0 = ni7Var.d(nwb.I.o());
                    } else {
                        w0 = nwb.w0(nwb.s8, this.A0);
                    }
                } else {
                    w0 = nwb.w0(nwb.d6, this.A0);
                }
            } else {
                return false;
            }
            if (vo2.h(w0) > 0.699999988079071d) {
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
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final om j2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            om omVar = new om(bm.M(24.0f), 2, this.f, false);
            this.G = omVar;
            if (this.H0) {
                omVar.a();
            }
        }
        if (this.G.d()) {
            z = false;
        }
        this.F = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(r2(), z);
                this.G.m(false, z);
            } else {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(r2(), z);
                this.G.m(false, z);
            } else {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            }
        } else {
            this.G.g(r2(), z);
            this.G.m(false, z);
        }
        W3();
        return this.G;
    }

    public final void j3() {
        Bundle k = lu2.k("addToGroup", true);
        k.putLong("chatId", this.F2.id);
        ei5 ei5Var = new ei5(k);
        TLRPC.ChatFull chatFull = this.v2;
        ei5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            wn6 wn6Var = new wn6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                wn6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ei5Var.K = wn6Var;
        }
        ei5Var.y = new cx8(this, (byte) 9);
        presentFragment(ei5Var);
    }

    public final void j4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                m4(false);
            }
            p4();
        } else if (!z2 && this.a.isInLayout()) {
            dy8 dy8Var = this.a;
            if (!dy8Var.H) {
                return;
            }
            dy8Var.post(new lb8((byte) 2, this, z));
        } else {
            oz8 oz8Var = new oz8(this);
            oz8Var.a = this.O2;
            oz8Var.e(oz8Var.b);
            ArrayList arrayList = oz8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = oz8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            oz8Var.f = this.x4;
            oz8Var.g = this.y4;
            if (z) {
                m4(false);
            }
            t3();
            p4();
            oz8Var.e(oz8Var.c);
            try {
                x58.a(oz8Var, true).c(this.d);
            } catch (Exception e) {
                mf4.g(e, true);
                this.d.f();
            }
            int i = this.J6;
            if (i >= 0) {
                this.c.g1(i, this.K6 - this.a.getPaddingTop());
            }
            bm.Y3(this.a);
        }
    }

    public final void k2(float[] fArr) {
        View view = this.w0;
        float f = 0.0f;
        float f2 = 0.0f;
        while (view != null && view != this.fragmentView) {
            f += view.getX();
            f2 += view.getY();
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            f -= view.getScrollX();
            f2 -= view.getScrollY();
        }
        fArr[0] = f;
        fArr[1] = f2;
    }

    public final void k3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.k3(boolean):void");
    }

    public final void k4() {
        int i;
        if (this.c0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.G1;
            if (z && this.J1 == 2 && this.Y != null) {
                this.c0.setAlpha(this.T1);
                this.c0.f(bm.M(74.0f) + this.a.getMeasuredWidth(), d2() - bm.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + bm.M(74.0f);
            float min = Math.min(d2(), M - f);
            this.c0.f(M - min, min - bm.M(74.0f));
        }
    }

    public final int l2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void l3() {
        TLRPC.User X1;
        if (this.e1 != 0 && !b2() && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && !(X1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.e1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!bm.R1() && z) {
                    dv7 notificationCenter = getNotificationCenter();
                    int i = dv7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                kw1 kw1Var = new kw1(bundle);
                dy6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                kw1Var.aa = document;
                kw1Var.ba = false;
                presentFragment(kw1Var, z);
                if (bm.R1() && !this.J0) {
                    finishFragment();
                }
            }
        }
    }

    public final void l4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l4(boolean):void");
    }

    public final float m2() {
        return (1.0f - f2()) * Math.max(this.U5, this.n6);
    }

    public final void m3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.v2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new kw1(bundle));
            }
        }
    }

    public final void m4(boolean z) {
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
                i2 = bh4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = bh4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new fp1(arrayList, (byte) 1))));
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            bm.Y3(this.a);
        }
        if (this.O != null && this.N4 != -1) {
            if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
                this.O.l1(this.D2, this.v2);
            }
        }
    }

    public final int n2() {
        return d2() + o2();
    }

    public final void n3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                ez8 ez8Var = new ez8(3, (byte) 0);
                ez8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                ez8Var.V0 = false;
                ez8Var.G0(new pa7(njc.t0, tL_message, false, false));
                presentFragment(ez8Var);
                return;
            }
            boolean z2 = o21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void n4() {
        CharSequence charSequence;
        oy8 oy8Var = this.r;
        if (oy8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (oy8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                Y2(false);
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

    public final int o2() {
        if (d2() == 0) {
            return bm.M(168.0f);
        }
        return bm.M(152.0f);
    }

    public final void o3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        yy8 yy8Var = new yy8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        yy8Var.Y0 = new az8(this, i, chatParticipant, z, zArr);
        presentFragment(yy8Var);
    }

    public final void o4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.o4(boolean):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        by8 by8Var;
        gpa gpaVar;
        if (super.onBackPressed(z)) {
            by8 by8Var2 = this.O;
            if (by8Var2 != null && (gpaVar = by8Var2.L0) != null && gpaVar.o0) {
                if (z) {
                    P3();
                    return false;
                }
            } else if (by8Var2 != null && by8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = kh6.M0(2131745942, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = kh6.M0(2131745943, null);
                            alertDialog$Builder.j(kh6.M0(2131751364, null), new cx8(this, (byte) 7));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (by8Var = this.O) != null && by8Var.F1) {
                if (z) {
                    by8Var.F(true);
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
        this.N6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        x4();
        this.N6 = true;
        S1();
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
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.onConfigurationChanged(configuration);
        }
        y2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - n2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        dy8 dy8Var = this.a;
        if (dy8Var != null) {
            dy8Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.P0();
        }
        cra craVar = this.R;
        if (craVar != null) {
            craVar.b(this);
        }
        cra craVar2 = this.R;
        if (craVar2 != null) {
            craVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.s);
        getNotificationCenter().n(this, dv7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.v5);
        getNotificationCenter().n(this, dv7.F1);
        getNotificationCenter().n(this, dv7.e0);
        getNotificationCenter().n(this, dv7.A5);
        getNotificationCenter().n(this, dv7.K5);
        getNotificationCenter().n(this, dv7.l3);
        getNotificationCenter().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.B3);
        getNotificationCenter().n(this, dv7.F3);
        getNotificationCenter().n(this, dv7.G3);
        getNotificationCenter().n(this, dv7.A1);
        getNotificationCenter().n(this, dv7.i3);
        getNotificationCenter().n(this, dv7.J3);
        getNotificationCenter().n(this, dv7.Z3);
        getNotificationCenter().n(this, dv7.a4);
        dv7.e().n(this, dv7.n4);
        ny8 ny8Var = this.o0;
        if (ny8Var != null) {
            ny8Var.K();
        }
        g19 g19Var = this.n0;
        if (g19Var != null) {
            g19Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, dv7.u1);
            getNotificationCenter().n(this, dv7.N);
            getNotificationCenter().n(this, dv7.c0);
            getNotificationCenter().n(this, dv7.a0);
            getNotificationCenter().n(this, dv7.i0);
            getNotificationCenter().n(this, dv7.F0);
            getNotificationCenter().n(this, dv7.G0);
            getNotificationCenter().n(this, dv7.m0);
            dv7.e().n(this, dv7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            dv7.e().n(this, dv7.G5);
            getNotificationCenter().n(this, dv7.s3);
            getNotificationCenter().n(this, dv7.V);
            getNotificationCenter().n(this, dv7.i1);
            getNotificationCenter().n(this, dv7.x2);
            getNotificationCenter().n(this, dv7.d1);
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setImageDrawable(null);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.c();
        }
        sy8 sy8Var = this.Z4;
        if (sy8Var != null) {
            sy8Var.c();
        }
        u09 u09Var = this.z2;
        if (u09Var != null && this.y2) {
            u09Var.b(true);
            this.z2 = null;
        }
        s71 s71Var = this.D5;
        if (s71Var != null) {
            this.D5 = null;
            bm.f3(s71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        rpa rpaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.i();
        }
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.g();
        }
        by8 by8Var = this.O;
        if (by8Var != null && (rpaVar = by8Var.W) != null) {
            rpaVar.e = false;
            if (rpaVar.c != null) {
                rpaVar.a.onPause();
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
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.j(i, strArr, iArr);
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
                    ue2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ptc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                ptc.h(getParentActivity(), null, i);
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
            ptc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        ptc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        uy8 uy8Var;
        super.onResume();
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.e1 = true;
            qpa qpaVar = by8Var.K;
            if (qpaVar != null) {
                qpaVar.f();
            }
            xqa xqaVar = by8Var.N;
            if (xqaVar != null) {
                xqaVar.f();
            }
            yqa yqaVar = by8Var.M;
            if (yqaVar != null) {
                yqaVar.X(false);
            }
            for (int i = 0; i < by8Var.n0.length; i++) {
                by8Var.P(i);
            }
            rpa rpaVar = by8Var.W;
            if (rpaVar != null) {
                rpaVar.e = true;
                if (rpaVar.c != null) {
                    rpaVar.a.onResume();
                }
            }
        }
        y2();
        d09 d09Var = this.d;
        if (d09Var != null) {
            this.X4 = true;
            d09Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (uy8Var = this.U) != null && uy8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.k();
            setParentActivityTitle(kh6.M0(2131745159, null));
        }
        o4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
        }
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            setParentActivityTitle(xt1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= n2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            y3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = n2();
            this.p2 = false;
            this.c.g1(0, n2() - this.a.getPaddingTop());
        }
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.a();
        }
        i4();
        Y2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(nwb.w0(nwb.i6, this.A0));
            Q3();
            t4();
            G1();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xta xtaVar;
        if (z && (xtaVar = this.simpleActionBar) != null) {
            xtaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        t3b t3bVar = this.T;
                        if (t3bVar != null) {
                            t3bVar.setParentExpanded(0.0f);
                        }
                        bx8 bx8Var = this.a0;
                        if (bx8Var != null) {
                            bx8Var.setParentExpanded(0.0f);
                        }
                        A3(0.0f);
                        d39 d39Var = this.c0;
                        if (d39Var != null) {
                            d39Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    L1();
                    if (this.I1) {
                        Q1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            uy8 uy8Var = this.U;
            if (uy8Var != null && uy8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        N1();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        uy8 uy8Var = this.U;
        if (uy8Var != null && uy8Var.getVisibility() == 0) {
            uy8 uy8Var2 = this.U;
            if (z) {
                uy8Var2.setAlpha(1.0f - f);
            } else {
                uy8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        p09 p09Var;
        ImageView imageView;
        bx8 bx8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (bx8Var = this.a0) != null) {
            ArrayList arrayList = bx8Var.a;
            if (bx8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    yw8 yw8Var = (yw8) arrayList.get(i);
                    ia9 ia9Var = yw8Var.k;
                    if (ia9Var != null) {
                        if (yw8Var.a == 15) {
                            ia9Var.I(14);
                        } else {
                            ia9Var.I(0);
                        }
                        yw8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof t7)) {
            ((t7) this.P0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.J1 != 0 && this.M1 && !this.q2) {
                this.G1 = true;
                if (!z) {
                    float[] fArr = this.w6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.w6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.w6[1] = this.Y.getTranslationX();
                    this.w6[2] = this.Y.getTranslationY();
                    bx8 bx8Var2 = this.a0;
                    if (bx8Var2 != null) {
                        this.w6[3] = bx8Var2.getAlpha();
                    }
                    q29 q29Var = this.w0;
                    if (q29Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = q29Var.h;
                        fArr2[5] = q29Var.n;
                    }
                    if (this.Y6 != null) {
                        this.w6[6] = p09Var.getAlpha();
                    }
                    this.w6[7] = this.f.getScaleX();
                    this.w6[8] = this.f.getTranslationY();
                    this.w6[9] = this.r.getTranslationY();
                    this.w6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.w6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.w6[13] = this.r.getTranslationX();
                    yl5 yl5Var = this.a7;
                    if (yl5Var != null) {
                        yl5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{dv7.r, dv7.s, dv7.Y, dv7.Z, dv7.G0, dv7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{dv7.r, dv7.s, dv7.Y, dv7.Z, dv7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        N1();
    }

    public final float p2(float f, float f2) {
        float f3;
        float f4;
        this.U6 = f;
        this.W6 = f2;
        byte b = this.J1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.T1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.l2;
        }
        float l = Utilities.l(f3);
        t3b t3bVar = this.T;
        if (t3bVar != null) {
            f4 = t3bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (u2() + this.u5) * l) + bh4.A(1.0f, l, f2 * f4, f);
    }

    public final void p3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof kw1) {
                    finishFragment();
                    ((kw1) eVar).a0.K1(null, str, false, false);
                }
            }
        } else {
            bm3 bm3Var = new bm3(null);
            bm3Var.p2 = str;
            presentFragment(bm3Var);
        }
    }

    public final void p4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.p4():void");
    }

    public final float q2(float f) {
        float f2;
        this.X6 = f;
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
            f3 = this.T.getVisibilityFactor() * bm.M(3.0f);
        }
        return bh4.A(1.0f, l, f3, f);
    }

    public final boolean q3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.q3(float, float, int, android.view.View):boolean");
    }

    public final void q4(boolean z) {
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
        hf9 hf9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        hf9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.Y.setVisibility(i);
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        eua euaVar = this.T0;
        if (euaVar != null) {
            euaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        py8 py8Var2 = this.v0;
        if (py8Var2 != null) {
            py8Var2.setAlpha(1.0f);
        }
        q29 q29Var2 = this.w0;
        if (q29Var2 != null) {
            q29Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        oy8 oy8Var = this.r;
        if (this.o6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        oy8Var.setAlpha(f);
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

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        long j = ((ll7) arrayList.get(0)).a;
        Bundle k = lu2.k("scrollToTopOnResume", true);
        if (gi3.B(j)) {
            k.putInt("enc_id", (int) (4294967295L & j));
        } else if (gi3.D(j)) {
            k.putLong("user_id", j);
        } else if (gi3.y(j)) {
            k.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(k, bm3Var, null, null)) {
            return false;
        }
        dv7 notificationCenter = getNotificationCenter();
        int i3 = dv7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new kw1(k), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(ofa.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            qfa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final n63 r2() {
        n63 n63Var = this.K;
        if (n63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232317).mutate();
            this.E = mutate;
            mutate.setColorFilter(nwb.w0(nwb.oi, this.A0), PorterDuff.Mode.MULTIPLY);
            n63 n63Var2 = new n63(this.E, getParentActivity().getDrawable(2131232320).mutate());
            this.K = n63Var2;
            return n63Var2;
        }
        return n63Var;
    }

    public final void r3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.q2 && (valueAnimator = this.k2) != null && valueAnimator.isRunning()) {
            this.f2 = this.x6;
            this.h2 = this.y6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        s3(I1(), currentActionBarHeight + i);
    }

    public final void r4() {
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

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
        }
    }

    public final float s2(int i) {
        View subtitleTextView;
        qua quaVar;
        u02 u02Var = this.m5;
        if (u02Var != null && !(u02Var instanceof kw1) && u02Var.q() != null) {
            ca2 q = this.m5.q();
            if (i == 0) {
                subtitleTextView = q.getTitleTextView();
                quaVar = this.f;
            } else {
                subtitleTextView = q.getSubtitleTextView();
                quaVar = this.r;
            }
            float textSize = quaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof qua) && textSize > 0.0f) {
                return ((qua) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void s3(float f, float f2) {
        float U1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - n2()) / ((this.a.getMeasuredWidth() - f2) - o2())));
        if (this.Q1 < n2() && max < 0.33f) {
            U1 = k10.z(f, 72.0f, 24.0f, 42.0f);
        } else {
            U1 = bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((bm.O(8.0f) + (bm.M(42.0f) * U1)) * f) + ((float) Math.floor(translationY + (op9.v(f, 1.0f, currentActionBarHeight, i) - (bm.p * 21.0f))));
        this.f2 = (bm.M(7.0f) * f) + bm.M(1.3f) + O;
        this.h2 = (((float) Math.floor(bm.p * 11.0f)) * f) + O + bm.M(24.0f);
    }

    public final void s4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.v0 != null || this.w0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = bm.m;
            } else {
                f = 0.0f;
            }
            int M = bm.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            py8 py8Var = this.v0;
            boolean z3 = false;
            if (py8Var != null) {
                float y = nq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - py8Var.g0) <= 0.1f && Math.abs(menuPillLeft - py8Var.h0) <= 0.1f && Math.abs(y - py8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                py8Var.g0 = right;
                py8Var.h0 = menuPillLeft;
                if (z) {
                    py8Var.n0.e(true, menuPillLeft);
                }
                py8Var.i0 = y;
                if (z2) {
                    py8Var.invalidate();
                }
            }
            q29 q29Var = this.w0;
            if (q29Var != null) {
                float y2 = nq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int o2 = o2();
                if (Math.abs(right - q29Var.w) > 0.1f || Math.abs(menuPillLeft - q29Var.x) > 0.1f || Math.abs(y2 - q29Var.y) > 0.1f) {
                    z3 = true;
                }
                q29Var.w = right;
                q29Var.x = menuPillLeft;
                if (z) {
                    q29Var.G.e(true, menuPillLeft);
                }
                q29Var.y = y2;
                q29Var.F = o2 + y2;
                if (z3) {
                    q29Var.invalidate();
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.r0;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
    }

    public void setAvatarAnimationProgress(float f) {
        int w0;
        int w02;
        int w03;
        int i;
        this.l2 = f;
        this.T1 = f;
        N1();
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(bm.U1(t2(bm.M(2.0f), 2, this.actionBar.getBackButton()), bm.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                bx8Var.setParentExpanded(f);
            }
            A3(f);
            d39 d39Var = this.c0;
            if (d39Var != null) {
                d39Var.setParentExpanded(f);
            }
            t3b t3bVar = this.T;
            if (t3bVar != null) {
                t3bVar.setParentExpanded(f);
            }
            R3();
            k4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(bm.M(48.0f) - (bm.M(48.0f) * f));
        if (this.J1 != 2 || (w0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            iwb iwbVar = this.A0;
            int[][] iArr = zc0.L;
            w0 = nwb.w0(nwb.a7, iwbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = nwb.w0(nwb.s8, this.A0);
        }
        this.d1.setBackgroundColor(vo2.f(f, vo2.o(i2, 0), w0));
        f1c f1cVar = this.m0;
        int f2 = vo2.f(f, i2, w0);
        f1cVar.k = true;
        f1cVar.b.setColor(f2);
        int i3 = -1;
        if (this.F6 != null) {
            w02 = -1;
        } else {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            iwb iwbVar2 = this.A0;
            int[][] iArr2 = zc0.L;
            w02 = nwb.w0(nwb.g8, iwbVar2);
        }
        this.actionBar.L(vo2.f(this.T1, nwb.w0(nwb.v8, this.A0), w02), false);
        if (this.F6 == null) {
            i3 = nwb.w0(nwb.ki, this.A0);
        }
        int w04 = nwb.w0(nwb.A8, this.A0);
        xt1 xt1Var = this.f;
        if (xt1Var != null && this.J1 != 2) {
            xt1Var.setTextColor(vo2.f(f, w04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            w03 = nwb.w0(nwb.qi, this.A0);
        } else {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            iwb iwbVar3 = this.A0;
            int[][] iArr3 = zc0.L;
            w03 = nwb.w0(nwb.h8, iwbVar3);
        }
        if (zArr[0]) {
            i = nwb.pa;
        } else {
            i = nwb.B8;
        }
        int w05 = nwb.w0(i, this.A0);
        oy8 oy8Var = this.r;
        if (oy8Var != null && this.J1 != 2) {
            oy8Var.setTextColor(vo2.f(f, w05, F1(w03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        iwb iwbVar4 = this.A0;
        int[][] iArr4 = zc0.L;
        int w06 = nwb.w0(nwb.p8[zc0.d(j)], iwbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = zc0.c(j2);
        if (w06 != c) {
            this.q0.g(vo2.f(f, c, w06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(vo2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Y2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        xz8 xz8Var = this.B6;
        if (xz8Var != null) {
            xz8Var.invalidate();
        }
        if (a() > 0) {
            my8 my8Var = this.f0;
            if (my8Var != null) {
                my8Var.setProgressToStoriesInsets(this.T1);
            }
            py8 py8Var = this.v0;
            if (py8Var != null) {
                py8Var.setProgressToStoriesInsets(this.T1);
            }
            q29 q29Var = this.w0;
            if (q29Var != null) {
                q29Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(jq5 jq5Var) {
        super.setParentLayout(jq5Var);
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.g();
            this.Y1 = null;
        }
        if (jq5Var != null && jq5Var.getParentActivity() != null) {
            this.Y1 = new o54(jq5Var.getParentActivity().getWindow(), new cx8(this, (byte) 0));
        }
    }

    public final float t2(float f, int i, View view) {
        View E;
        float left;
        int paddingLeft;
        u02 u02Var = this.m5;
        if (u02Var != null && !(u02Var instanceof kw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            ca2 q = this.m5.q();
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
                bm3 bm3Var = this.l5;
                if (bm3Var != null && bm3Var.getFragmentView() != null) {
                    E = this.l5.getFragmentView();
                } else {
                    E = this.m5.E();
                }
                RectF rectF = this.D6;
                if (prc.c(view2, E, rectF)) {
                    float f2 = rectF.left;
                    if (prc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void t3() {
        dy8 dy8Var = this.a;
        if (dy8Var != null && this.c != null && dy8Var.getChildCount() > 0 && !this.L6) {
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
                this.J6 = i2;
                int top = view.getTop();
                this.K6 = top;
                if (this.J6 == 0 && !this.p2 && top > n2()) {
                    this.K6 = n2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void t4() {
        try {
            uy8 uy8Var = this.U;
            if (uy8Var != null && (uy8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(vo2.o(nwb.w0(nwb.d6, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int T0 = bm.T0(f, 1.0f, nwb.w0(nwb.oi, this.A0), nwb.w0(nwb.Dj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int i2 = i2(nwb.V6);
                int i3 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (i2 != i3) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode2));
                }
                iArr[3] = i2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int i22 = i2(nwb.v8);
                int i4 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (i22 != i4) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(i22, mode3));
                }
                iArr[4] = i22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int w0 = nwb.w0(nwb.F8, this.A0);
                int i5 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (w0 != i5) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(w0, mode4));
                }
                iArr[5] = w0;
            }
            wo2 wo2Var = this.q7;
            if (wo2Var != null) {
                wo2Var.y = nwb.w0(nwb.lk, this.A0);
                if (this.a != null) {
                    for (int i6 = 0; i6 < this.a.getChildCount(); i6++) {
                        View childAt = this.a.getChildAt(i6);
                        if (childAt != null) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public final float u2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * bm.M(22.0f);
        }
        return 0.0f;
    }

    public final void u3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                ta6 ta6Var = new ta6(getParentActivity(), 2, 0.6f);
                ta6Var.a = this.N4;
                ta6Var.p = -this.a.getPaddingTop();
                this.c.v0(ta6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void u4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && we2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        bm.W3(this.Y0, z, 0.8f, true, this.r5);
    }

    @Override
    public final boolean v() {
        return this.A6;
    }

    public final int v2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && we2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (X2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return bm.M(f);
        }
        return bm.M(50.0f);
    }

    public final ValueAnimator v3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.setActive(!z);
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
        Y2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        aVar.G(z2);
        int i2 = 8;
        if (this.V1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        eua euaVar = this.T0;
        if (euaVar != null) {
            euaVar.setVisibility(i);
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
                RectF rectF = ProfileActivity.s7;
                ProfileActivity.this.S2(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new dz8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            t3();
            bm.X2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t63.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void v4(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        float f;
        TLRPC.ChatFull chatFull;
        float f2 = 0.2f;
        int i3 = (I1() > 0.2f ? 1 : (I1() == 0.2f ? 0 : -1));
        int i4 = 0;
        if (i3 > 0 && !this.X1 && (this.r0 == null || this.P2 == -1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u6 = z2;
        O1();
        la9 la9Var = this.s;
        if (la9Var != null && la9Var.getVisibility() != 8) {
            la9 la9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            la9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - bm.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (we2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    la9 la9Var3 = this.s;
                    if (z3) {
                        la9Var3.setTag(null);
                    } else {
                        la9Var3.setTag(0);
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
                        this.w.addListener(new ry8(this, (byte) 3));
                        this.w.start();
                    } else {
                        la9 la9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        la9Var4.setScaleX(f);
                        la9 la9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        la9Var5.setScaleY(f2);
                        la9 la9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        la9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        py8 py8Var = this.v0;
        if (py8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - bm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            py8Var.j0 = measuredWidth;
            py8Var.l0 = z3;
            py8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            py8Var.invalidate();
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = bm.m;
            }
            q29Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    @Override
    public final void w() {
        this.a.C0(0);
    }

    public final n63 w2() {
        int i;
        float f;
        n63 n63Var = this.J;
        if (n63Var == null) {
            this.y = nwb.Q1.getConstantState().newDrawable().mutate();
            this.I = nwb.R1.getConstantState().newDrawable().mutate();
            ni7 ni7Var = this.F6;
            if (ni7Var != null) {
                boolean o = ni7Var.o(nwb.I.o());
                ni7 ni7Var2 = this.F6;
                if (o) {
                    i = ni7Var2.k();
                } else {
                    i = ni7Var2.i();
                }
                if (nwb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = nwb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int T0 = bm.T0(this.n6, 1.0f, a, nwb.w0(nwb.Dj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(T0, mode);
                this.I.setColorFilter(bm.T0(this.n6, 1.0f, -1, nwb.w0(nwb.d6, this.A0)), mode);
            }
            n63 n63Var2 = new n63(new zo2(this.y, this.I), getParentActivity().getDrawable(2131232828));
            this.J = n63Var2;
            return n63Var2;
        }
        return n63Var;
    }

    public final void w4() {
        goa goaVar;
        gpa gpaVar;
        ic6 ic6Var;
        int w0;
        int w02;
        int w03;
        int i;
        int w04;
        int w05;
        int w06;
        this.G6.clear();
        r09 r09Var = this.d1;
        if (r09Var != null) {
            r09Var.a(this.F6, true);
        }
        oy8 oy8Var = this.r;
        if (oy8Var != null) {
            if (oy8Var.getTag() instanceof Integer) {
                w06 = nwb.w0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                w06 = nwb.w0(nwb.B8, this.A0);
            }
            this.r.setTextColor(vo2.f(this.l2, F1(w06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        p09 p09Var = this.Y6;
        float f = -0.1f;
        if (p09Var != null) {
            p09Var.a(vo2.f(this.l2, nwb.r1(0.5f, nwb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.F6 != null) {
                w04 = -1;
            } else {
                w04 = nwb.w0(nwb.v8, this.A0);
            }
            aVar.L(vo2.f(this.n6, w04, nwb.w0(nwb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ni7 ni7Var = this.F6;
            if (ni7Var != null) {
                w05 = 1090519039;
            } else if (ni7Var != null) {
                w05 = 553648127;
            } else {
                w05 = nwb.w0(nwb.f8, this.A0);
            }
            aVar2.K(vo2.f(this.n6, w05, nwb.w0(nwb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ni7 ni7Var2 = this.F6;
            if (ni7Var2 != null) {
                int g = ni7Var2.g();
                boolean o = this.F6.o(nwb.I.o());
                ni7 ni7Var3 = this.F6;
                if (o) {
                    i = ni7Var3.k();
                } else {
                    i = ni7Var3.i();
                }
                int f2 = vo2.f(0.4f, g, i);
                if (!nwb.I.o()) {
                    f = -0.08f;
                }
                w03 = nwb.a(0.1f, f, f2);
            } else {
                w03 = nwb.w0(nwb.oi, this.A0);
            }
            this.y.setColorFilter(bm.T0(this.n6, 1.0f, w03, nwb.w0(nwb.Dj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.F6 != null) {
                w02 = -1;
            } else {
                w02 = nwb.w0(nwb.pi, this.A0);
            }
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, w02, nwb.w0(nwb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            if (this.F6 != null) {
                w0 = -1;
            } else {
                w0 = nwb.w0(nwb.ki, this.A0);
            }
            xt1Var.setTextColor(vo2.f(this.l2, vo2.f(this.n6, w0, nwb.w0(nwb.Dj, this.A0)), -1));
        }
        i80 i80Var = this.a1;
        if (i80Var != null && (ic6Var = (ic6) i80Var.e) != null) {
            ic6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.F6 == null) {
                i2 = vo2.f(this.T1, nwb.w0(nwb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        d39 d39Var = this.c0;
        if (d39Var != null) {
            d39Var.setColor(this.F6);
        }
        bm.e0(this.a, new hx8(this, (byte) 2));
        by8 by8Var = this.O;
        if (by8Var != null && (gpaVar = by8Var.L0) != null) {
            gpaVar.updateColors();
        }
        by8 by8Var2 = this.O;
        if (by8Var2 != null && (goaVar = by8Var2.b0) != null) {
            goaVar.p();
        }
        x4();
        W3();
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.f(true, true);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
    }

    public final boolean x2() {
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

    public final void x3() {
        bx8 bx8Var = this.a0;
        if (bx8Var != null) {
            if (this.s1) {
                bx8Var.F = (byte) 6;
            } else if (this.q1) {
                bx8Var.F = (byte) 5;
            } else if (this.s2) {
                bx8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                bx8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (we2.T(M0)) {
                    boolean n0 = we2.n0(M0);
                    bx8 bx8Var2 = this.a0;
                    if (n0) {
                        bx8Var2.F = (byte) 3;
                        return;
                    } else if (we2.c0(M0)) {
                        bx8Var2.F = (byte) 4;
                        return;
                    } else {
                        bx8Var2.F = (byte) 1;
                        return;
                    }
                }
                this.a0.F = (byte) 3;
            }
        }
    }

    public final void x4() {
        if (this.s != null) {
            try {
                int w0 = nwb.w0(nwb.mi, this.A0);
                int w02 = nwb.w0(nwb.ni, this.A0);
                int w03 = nwb.w0(nwb.li, this.A0);
                if (this.F6 != null && nwb.e1(w0)) {
                    w0 = nwb.a(0.05f, -0.04f, this.F6.c(false));
                    ni7 ni7Var = this.F6;
                    if (ni7Var != null) {
                        int d = ni7Var.d(nwb.I.o());
                        w02 = nwb.C(nwb.I.o(), nwb.w0(nwb.v6, this.A0), d, w02, d);
                    }
                    w03 = -1;
                }
                la9 la9Var = this.O6;
                la9 la9Var2 = this.s;
                int[] iArr = this.P6;
                if (la9Var != la9Var2 || iArr[0] != w0 || iArr[1] != w02 || iArr[2] != w03) {
                    this.O6 = la9Var2;
                    iArr[0] = w0;
                    iArr[1] = w02;
                    iArr[2] = w03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    zo2 zo2Var = new zo2(mutate, nwb.h0(bm.M(56.0f), w0, w02), 0, 0);
                    int M = bm.M(56.0f);
                    int M2 = bm.M(56.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.s.setBackground(zo2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(w03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final void y2() {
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

    public final void y3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.y3(float):void");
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
