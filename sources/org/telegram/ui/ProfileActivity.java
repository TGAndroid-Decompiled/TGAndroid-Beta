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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements qv7, im3, msa, ku5, hra, aq6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = bm.M(16.0f);
    public cyb A0;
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
    public v09 B6;
    public vt5 C0;
    public wo6 C1;
    public int C2;
    public int C3;
    public int C4;
    public o61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public v71 D5;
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
    public o61 F5;
    public dj7 F6;
    public om G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final q19 G5;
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
    public z63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public z63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public y2a L;
    public boolean L0;
    public boolean L1;
    public vt5 L2;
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
    public d19 N;
    public boolean N0;
    public boolean N1;
    public avb N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public zy8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final n09 O5;
    public jb9 O6;
    public zcb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public lva Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final rz8 Q5;
    public float Q6;
    public lsa R;
    public lva R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final l55 R5;
    public CharSequence R6;
    public boolean S;
    public lva S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public u45 S5;
    public CharSequence S6;
    public h5b T;
    public lva T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public u45 T5;
    public boolean T6;
    public sz8 U;
    public lva U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public gb9 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public gb9 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public xm5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public v86 Y;
    public ImageView Y0;
    public d64 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public n19 Y6;
    public p7a Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public qz8 Z4;
    public int Z5;
    public v19 Z6;
    public bz8 a;
    public yx8 a0;
    public j80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public xm0 a6;
    public xm5 a7;
    public gg9 b;
    public jj7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final nx8 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public dz8 c;
    public b49 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final tz8 c6;
    public Boolean c7;
    public b19 d;
    public r19 d0;
    public p19 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public xm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public m19 e;
    public yn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public m09[] e6;
    public int e7;
    public ut1 f;
    public kz8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public y19 f6;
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
    public ii5 h0;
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
    public final on0 j6;
    public final k55 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public vz8 k6;
    public final tm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public om3 l5;
    public AnimatorSet l6;
    public nh0 l7;
    public d3c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public r02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public e29 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public lz8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public t09 o5;
    public boolean o6;
    public Drawable o7;
    public e19 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final oz8 p5;
    public final oz8 p6;
    public Drawable p7;
    public ad0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final xz8 q5;
    public View q6;
    public ip2 q7;
    public mz8 r;
    public lu5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public jb9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public k09 s5;
    public int s6;
    public d3c t0;
    public boolean t1;
    public cs0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public s39 u0;
    public int u1;
    public dq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public nz8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final pz8 v6;
    public AnimatorSet w;
    public o39 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public b29 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final iz8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public s19 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, lsa lsaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new iz8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new wo6();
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
        this.p5 = new oz8(this, (byte) 0);
        this.q5 = new xz8(this);
        this.G5 = new q19();
        this.H5 = joa.n;
        this.N5 = new Paint();
        this.O5 = new n09(this);
        this.Q5 = new rz8(this);
        this.R5 = new l55();
        this.b6 = new nx8(this, (byte) 1);
        this.c6 = new tz8(this);
        this.i6 = 1.0f;
        this.j6 = new on0(0, new zx8(this, (byte) 8), f73.h, 380L, true);
        this.p6 = new oz8(this, (byte) 1);
        this.v6 = new pz8(this, (byte) 2);
        this.w6 = null;
        this.z6 = new float[2];
        this.D6 = new RectF();
        this.G6 = new SparseIntArray();
        this.I6 = null;
        this.J6 = -1;
        this.P6 = new int[3];
        this.Q6 = -1.0f;
        k55 k55Var = new k55();
        this.j7 = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.k7 = tm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = lsaVar;
        tm0Var.g = new th9(0, false);
    }

    public static void A2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void A3(FrameLayout frameLayout, float f) {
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

    public static void F3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void G3(lva lvaVar, boolean z, boolean z2) {
        int i;
        if (ft8.B(lvaVar)) {
            lvaVar.Y(z, z2);
        } else if (lvaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lvaVar.setVisibility(i);
        }
    }

    public static void L1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = s7;
            if (ktc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                em0.b(new jc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder V1(String str, int i, cyb cybVar) {
        int u0 = gyb.u0(i, cybVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        lj4 lj4Var = new lj4(9);
        lj4Var.w = str;
        if (lj4Var.c != null) {
            lj4Var.c = null;
            lj4Var.a();
        }
        lj4Var.f = u0;
        lj4Var.n = false;
        spannableStringBuilder.setSpan(lj4Var, 0, spannableStringBuilder.length(), 0);
        lj4[] lj4VarArr = (lj4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lj4.class);
        if (lj4VarArr != null) {
            for (lj4 lj4Var2 : lj4VarArr) {
                lj4Var2.getClass();
                lj4Var2.f = gyb.u0(i, cybVar);
                lj4Var2.r = i;
                lj4Var2.s = cybVar;
                lj4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void X2(String str, StringBuilder sb) {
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

    public static ProfileActivity b3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void x3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        de deVar = new de(3, null, activity);
        deVar.j0 = false;
        deVar.show();
        Utilities.e.b(new ky6(deVar, z, activity, (byte) 16));
    }

    @Override
    public final p55 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        oj7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return oj7.Q2(userFull);
    }

    public final void B3(float f) {
        this.g6 = f;
        y19 y19Var = this.f6;
        if (y19Var != null) {
            y19Var.c(f);
        }
        h4();
    }

    public final boolean C2(aa2 aa2Var) {
        String str;
        r02 r02Var = this.m5;
        if (((r02Var instanceof gw1) && !((gw1) r02Var).x4) || !(aa2Var.getSubtitleTextView() instanceof yva)) {
            return false;
        }
        CharSequence text = ((yva) aa2Var.getSubtitleTextView()).getText();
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

    public final void C3(TLRPC.ChatFull chatFull) {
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
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            zy8Var.setChatInfo(this.v2);
        }
        lz8 lz8Var = this.o0;
        if (lz8Var != null && !this.q1) {
            lz8Var.setChatInfo(this.v2);
        }
        nz8 nz8Var = this.v0;
        if (nz8Var != null && (chatFull3 = this.v2) != null) {
            nz8Var.setStories(chatFull3.stories);
        }
        o39 o39Var = this.w0;
        if (o39Var != null) {
            o39Var.c();
        }
        kz8 kz8Var = this.f0;
        if (kz8Var != null) {
            kz8Var.setHasStories(Y2());
        }
        b2();
        if (this.f1 != 0) {
            boolean z2 = o21.a;
            if (!getMessagesController().O3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            yx8 yx8Var = this.a0;
            if (yx8Var != null) {
                yx8Var.o(3, z);
            }
        }
    }

    public final boolean D2() {
        if (this.r0 != null && !this.s1) {
            return true;
        }
        return false;
    }

    public final void D3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z != null && (tL_emojiStatusCollectible2 = this.d7) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.d7 = tL_emojiStatusCollectible;
                xm5 xm5Var = this.a7;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.c7 = null;
                    this.a7 = new xm5(getParentActivity(), 3);
                    this.b7 = gyb.s(tL_emojiStatusCollectible.center_color | (-16777216), gyb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.a7.setPadding(bm.M(4.0f), 0, bm.M(4.0f), bm.M(2.0f));
                    this.a7.k(gyb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.a7, l3f.c(24.0f, -1));
                    this.a7.v(9.33f);
                    xm5 xm5Var2 = this.a7;
                    Typeface o = bm.o();
                    xm5Var2.I.x(o);
                    xm5Var2.K.setTypeface(o);
                    this.a7.u(tL_emojiStatusCollectible.title);
                    xm5 xm5Var3 = this.a7;
                    xm5Var3.d = -1L;
                    xm5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    xm5 xm5Var4 = this.a7;
                    xm5Var4.getClass();
                    xm5Var4.E = bm.O(4.0f);
                    xm5Var4.F = bm.O(2.66f);
                    this.a7.s();
                    this.a7.r(16.0f);
                    this.a7.w();
                    this.a7.setOnClickListener(new py8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < bm.M(82.0f)) {
                        this.c7 = Boolean.FALSE;
                        this.a7.setAlpha(0.0f);
                    }
                    V3();
                    xm5 xm5Var5 = this.a7;
                    Objects.requireNonNull(xm5Var5);
                    bm.g3(new oh(xm5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void E1() {
        bz8 bz8Var = this.a;
        if (bz8Var != null) {
            izb.c0(bz8Var, true);
            zy8 zy8Var = this.O;
            if (zy8Var != null && zy8Var.getParent() != this.a) {
                izb.c0(this.O, true);
                bm.d0(this.O, new jn0((byte) 12));
            }
            bm.e0(this.a, new jn0((byte) 12));
            this.a.invalidate();
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(this.X5);
            }
            mz8 mz8Var = this.r;
            if (mz8Var != null) {
                mz8Var.setTextColor(this.Y5);
            }
            X3();
            h4();
            u4();
            zy8 zy8Var2 = this.O;
            if (zy8Var2 != null) {
                oqa oqaVar = zy8Var2.L0;
                if (oqaVar != null) {
                    oqaVar.updateColors();
                }
                kqa kqaVar = zy8Var2.U0;
                if (kqaVar != null) {
                    kqaVar.updateColors();
                }
                rm3 rm3Var = zy8Var2.S0;
                if (rm3Var != null) {
                    rm3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                uv7.e().k(uv7.w4, Boolean.TRUE);
            }
        }
    }

    public final void E2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.y().R0 != null && MediaController.y().R0.a == this.currentAccount && MediaController.y().R0.b == a()) {
                this.b0 = MediaController.y().R0;
            } else {
                jj7 jj7Var = new jj7(this.currentAccount, a());
                this.b0 = jj7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = jj7Var.c;
                    arrayList.clear();
                    jj7Var.b();
                    arrayList.add(0, jj7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.y().R0 == this.b0 && MediaController.y().H((db7) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.y().j();
                z = false;
            }
            MediaController.y().R0 = this.b0;
            MediaController.y().S0.clear();
            MediaController.y().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.y().Q((db7) this.b0.c.get(0));
            }
            showDialog(new p30(getParentActivity(), this.A0));
        }
    }

    public final void E3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof vnc) {
            this.f0.w(null, null, t);
        } else if (t instanceof fn) {
            fn fnVar = (fn) t;
            this.f0.w(null, null, fnVar);
            if (z) {
                fnVar.f(this.f0);
            }
        } else {
            vt5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    public final void F1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.O != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = tsa.y2;
            int x = g37.x(6.666f, oh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            this.r6 = oh0.g(i) + currentActionBarHeight + x;
            boolean z = this.H5;
            if (z) {
                this.O.setPagesBackground(new c09(this, (byte) 0));
            }
            this.O.m1(x, this.r6, oh0.g(this.i7), this.i7 + this.g7);
            if (!z) {
                currentActionBarHeight += bm.M(44.0f);
            }
            this.s6 = currentActionBarHeight;
            f4();
            N1();
        }
    }

    public final void F2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (z) {
                    if (z) {
                        c2();
                        return;
                    }
                    return;
                } else if (this.e1 != 0) {
                    m3();
                    return;
                } else if (this.f1 != 0) {
                    if (bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new gw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!c2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new gw1(bundle2), false);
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
                g3(this.a0, f, f2, true);
                return;
            case 2:
                n3();
                return;
            case 3:
                e3();
                return;
            case 4:
                h3();
                return;
            case 5:
            case 10:
            case 11:
                d3(false);
                return;
            case 6:
                d3(true);
                return;
            case 7:
                f3(true);
                return;
            case 8:
                rk9.A0(a(), this);
                return;
            case 9:
                W2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                de deVar = new de(3, this.A0, getParentActivity());
                deVar.r(200L);
                oj7.s1(this.currentAccount).O1().j(a(), new o85(this, deVar, (byte) 24), true, this.A0);
                return;
            case 13:
                c3(true);
                return;
            case 14:
                j3();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    v06 K = v06.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232330, ki6.M0(2131746142, null), new sc6(this, (byte) 26), false);
                    K.b(2131232113, ki6.M0(2131746320, null), new vy8(f3, (byte) 0), false);
                    K.b(2131232126, ki6.M0(2131746262, null), new sc6(this, (byte) 27), false);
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
                presentFragment(new cla(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean G() {
        return false;
    }

    public final int G1(int i, Boolean bool) {
        int i2;
        if (this.F6 != null) {
            int u0 = gyb.u0(gyb.m8, this.A0);
            int f = hp2.f(0.5f, this.F6.m(gyb.I.o()), this.F6.n(gyb.I.o()));
            if (!gyb.c1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return gyb.a(-0.2f, 0.2f, gyb.p1(0.7f, f));
                }
                return f;
            }
            boolean o = gyb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = gyb.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return gyb.z(o, u0, f, i, i2);
        }
        return i;
    }

    public final void G2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            zh1.K0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            zh1.L0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void H1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.n6);
            oz8 oz8Var = this.p6;
            oz8Var.getClass();
            oz8Var.a(aVar, valueOf);
            if (this.n6 <= 0.0f && this.l2 > 0.0f) {
                ut1 ut1Var = this.f;
                int i = -1;
                if (this.F6 != null) {
                    f = -1;
                } else {
                    f = hp2.f(this.l2, gyb.u0(gyb.ei, this.A0), -1);
                }
                ut1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 == null) {
                    i = hp2.f(this.l2, gyb.u0(gyb.p8, this.A0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void H2(Boolean bool) {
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
            oj7.s1(i).U(this.f5, j3);
        } else {
            oj7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        k4(false, false);
        l31 l31Var = new l31(getParentActivity(), this.A0);
        l31Var.h(2131623982, new String[0]);
        l31Var.b.setText(ki6.M0(2131746046, null));
        m41.b0(this).b(l31Var, 1500).j();
    }

    public final void H3(t09 t09Var) {
        if (this.o5 == t09Var) {
            return;
        }
        this.o5 = t09Var;
        bm.e0(this.a, new ey8(this, (byte) 0));
    }

    public final void I1() {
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
                h5b h5bVar = this.T;
                if (h5bVar != null) {
                    h5bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                nz8 nz8Var = this.v0;
                if (nz8Var != null) {
                    nz8Var.invalidate();
                }
                o39 o39Var = this.w0;
                if (o39Var != null) {
                    o39Var.h = bm.U1(0.0f, this.w6[4], f);
                    this.w0.n = bm.U1(0.0f, this.w6[5], l);
                    o39 o39Var2 = this.w0;
                    o39Var2.r = true;
                    o39Var2.invalidate();
                }
                n19 n19Var = this.Y6;
                if (n19Var != null) {
                    n19Var.setAlpha((int) bm.U1(0.0f, this.w6[6], l));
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
                float U1 = bm.U1(t2(0), this.w6[7], l);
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
                float U12 = bm.U1(u2(M2, 0, this.f), this.w6[12], l);
                float U13 = bm.U1(u2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + U13);
                this.r.setTranslationY(this.h2);
                this.e2 = U12;
                this.g2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = bm.U1(t2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                V3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = bm.m;
                }
                b4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                a3((int) this.w6[10], l, true);
                yx8 yx8Var = this.a0;
                if (yx8Var != null) {
                    yx8Var.setAlpha(bm.U1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void I2(dj2[] dj2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new eh2((byte) 4));
        dj2 dj2Var = dj2VarArr[0];
        if (dj2Var != null && dj2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        k4(false, false);
        m41.b0(this).E(this.A0).j();
    }

    public final void I3(CharSequence charSequence) {
        this.t6 = charSequence;
        o4();
    }

    @Override
    public final void J(float f) {
        ii5 ii5Var = this.h0;
        if (ii5Var == null) {
            return;
        }
        ii5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final float J1() {
        return Utilities.l((this.Q1 - e2()) / p2());
    }

    public final void J2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        b19 b19Var;
        if (getParentActivity() != null) {
            this.a.H0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    tu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new zec(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new fc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                m41.A(this, z, null).j();
                a4();
                int i2 = this.R3;
                if (i2 >= 0 && (b19Var = this.d) != null) {
                    b19Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                tw2 tw2Var = new tw2(bundle, this.A0);
                tw2Var.P = new wy8(this, X13);
                presentFragment(tw2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) dk.f0(getParentActivity(), ki6.M0(2131751467, null), ki6.M0(2131751551, null), ki6.M0(2131751550, null), ki6.M0(2131751557, null), new ey8(this, (byte) 1), this.A0, false).d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ki6.M0(2131745851, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131745872, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                dj2[] dj2VarArr = new dj2[1];
                if (M02 != null && bf2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    dj2 dj2Var = new dj2(1, this.A0, getParentActivity());
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackgroundDrawable(gyb.K0(false));
                    dj2VarArr[0].e(ki6.M0(2131753713, null), "", true, false, false);
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (ki6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(dj2VarArr[0], l3f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ki6.M0(2131745870, null), new se8(this, dj2VarArr, (byte) 14));
                alertDialog$Builder.g(ki6.M0(2131752564, null), new ld8((byte) 10));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    izb.X(textView2, gyb.k7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(dk.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                g3(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                }
            } else if (i == this.b4) {
                tr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            } else if (i == this.V3) {
                j3();
            } else if (i == this.W3) {
                rk9.A0(a(), this);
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
                k3();
            } else if (i == this.M3) {
                r3(f, f2, i, view);
            } else if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new ir2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new ir2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    qj6 qj6Var = new qj6(5);
                    qj6Var.m0 = -this.f1;
                    qj6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(qj6Var);
                }
            } else if (i == this.P4) {
                f3(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                ji2 ji2Var = new ji2(bundle3);
                ji2Var.C0(this.v2);
                presentFragment(ji2Var);
            } else if (i == this.B4) {
                presentFragment(new zv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                ji2 ji2Var2 = new ji2(bundle4);
                ji2Var2.C0(this.v2);
                presentFragment(ji2Var2);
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
                presentFragment(new vbb(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                ji2 ji2Var3 = new ji2(bundle6);
                ji2Var3.C0(this.v2);
                presentFragment(ji2Var3);
            } else if (i == this.g3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.i3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.I2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.C0();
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
                presentFragment(new jf6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(dk.R(this, this.A0));
            } else if (i == this.s3) {
                v11.u(getParentActivity(), ki6.M0(2131743796, null));
            } else if (i == this.t3) {
                v11.u(getParentActivity(), ki6.M0(2131746425, null));
            } else if (i == this.w3) {
                x3(getParentActivity(), false);
            } else if (i == this.x3) {
                x3(getParentActivity(), true);
            } else if (i == this.y3) {
                cg4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = ki6.M0(2131754105, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M03;
                    deVar2.S = ki6.M0(2131689472, null);
                    alertDialog$Builder2.j(ki6.M0(2131747473, null), new zx8(this, (byte) 2));
                    alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                    showDialog(deVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new ig1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new x8(3));
            } else if (i == this.P2) {
                j3();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new m9b());
            } else if (i == this.h4) {
                presentFragment(new bsb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                w25.a1(false, zk0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                cs0 cs0Var = this.t2;
                if (cs0Var != null) {
                    cs0Var.k(!cs0Var.f(), new hl8(this, view, (byte) 22));
                }
            } else if (i == this.botPermissionBiometry) {
                dq0 dq0Var = this.u2;
                if (dq0Var != null) {
                    dq0Var.f = true;
                    dq0Var.e = !dq0Var.e;
                    dq0Var.i();
                    ((avb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                avb avbVar = (avb) view;
                avbVar.setChecked(!avbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = avbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new fs7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.P3) {
                this.R4 = !this.R4;
                u3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.J6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.K6 - this.a.getPaddingTop());
                }
            } else if (i == this.Q3) {
                o3(false);
            } else if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new gw1(bundle7));
                }
            } else if (i == this.V2) {
                v19 v19Var = this.Z6;
                if ((v19Var == null || !v19Var.a()) && !Z1(i, view)) {
                    kvb kvbVar = (kvb) view;
                    if (kvbVar.d.getDrawable() != null) {
                        i3(kvbVar.getImageView());
                    }
                }
            } else if (i == this.I3) {
                Y1(i, view);
            } else {
                r3(f, f2, i, view);
            }
        }
    }

    public final void J3(int i) {
        boolean z;
        SharedPreferences e1 = oj7.e1();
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
            s4();
            if (e1.getBoolean("view_animations", true)) {
                this.J1 = i;
            } else if (i == 2) {
                this.n1 = true;
            }
        }
    }

    @Override
    public final void K() {
        v3(false);
    }

    public final void K1() {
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
        d2();
        s3();
        a3(0, 1.0f, true);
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

    public final void K2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.K2(int):void");
    }

    public final void K3(TLRPC.UserFull userFull, b29 b29Var, s19 s19Var) {
        boolean z;
        this.w2 = userFull;
        h5b h5bVar = this.T;
        if (h5bVar != null) {
            h5bVar.set(userFull.stars_rating);
        }
        nz8 nz8Var = this.v0;
        if (nz8Var != null) {
            nz8Var.setStories(this.w2.stories);
        }
        o39 o39Var = this.w0;
        if (o39Var != null) {
            o39Var.c();
        }
        kz8 kz8Var = this.f0;
        if (kz8Var != null) {
            kz8Var.setHasStories(Y2());
        }
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            zy8Var.setUserInfo(this.w2);
        }
        b29 b29Var2 = this.x2;
        if (b29Var2 == null) {
            this.x2 = b29Var;
        } else {
            b29Var = b29Var2;
        }
        if (b29Var == null) {
            b29Var = new b29(this.currentAccount);
            this.x2 = b29Var;
        }
        sc6 sc6Var = new sc6(this, (byte) 24);
        if (b29Var.c) {
            sc6Var.run();
        } else {
            b29Var.h.add(sc6Var);
        }
        this.x2.b(this.w2);
        s19 s19Var2 = this.z2;
        if (s19Var2 == null) {
            this.z2 = s19Var;
        } else {
            s19Var = s19Var2;
        }
        boolean z2 = true;
        if (s19Var == null) {
            s19Var = s19.c(this.currentAccount, this.w2, s19Var);
            this.z2 = s19Var;
            if (s19Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (s19Var != null) {
            sc6 sc6Var2 = new sc6(this, (byte) 20);
            if (s19Var.b) {
                sc6Var2.run();
            } else {
                s19Var.h.add(sc6Var2);
            }
        }
        lva lvaVar = this.T0;
        if (lvaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            lvaVar.Q(20, z2);
            boolean y2 = y2();
            lva lvaVar2 = this.T0;
            if (y2) {
                lvaVar2.S(44);
            } else {
                lvaVar2.u(44);
            }
        }
    }

    public final void L2() {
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
                    if (j != 0 && (e = qm.e(this.currentAccount, j)) != null && (h = m41.b0(this).h(e, 1, new ey8(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (a2()) {
            } else {
                l3(false);
            }
        }
    }

    public final void L3(View view, float f) {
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
                this.a.B0(0, ((view.getTop() - this.a.getMeasuredWidth()) - e2()) + currentActionBarHeight + i, f73.h);
                return;
            }
            this.a.B0(0, view.getTop() - o2(), f73.h);
            return;
        }
        if (e2() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < o2() * 0.6f || f < -1000.0f) && this.Q1 > e2() * 0.6f)) {
                this.a.B0(0, (int) (this.Q1 - e2()), f73.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < e2() * 0.6f) {
                this.a.B0(0, (int) this.Q1, f73.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.B0(0, (int) f4, f73.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.B0(0, view.getTop() - o2(), f73.h);
        }
    }

    public final void M1() {
        hh9 hh9Var;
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
                    hh9Var = null;
                    if (i3 < this.a.getChildCount()) {
                        if (RecyclerView.T(this.a.getChildAt(i3)) == 0) {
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
                    bz8 bz8Var = this.a;
                    View H = bz8Var.H(view);
                    if (H != null) {
                        hh9Var = bz8Var.V(H);
                    }
                    hh9Var = (qf9) hh9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (hh9Var != null) {
                    i = hh9Var.b();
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
                    a = q4f.a((-top) / bm.M(12.0f), 0.0f, 1.0f);
                }
                if (this.i6 != a) {
                    this.i6 = a;
                    g4();
                }
                if (this.r0 == null && this.actionBar.o0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.N4;
                if (i4 != -1 && !z) {
                    qf9 qf9Var = (qf9) this.a.M(i4);
                    if (qf9Var != null && qf9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.o6 != z) {
                    this.o6 = z;
                    N1();
                    AnimatorSet animatorSet = this.l6;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.m6;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    i4(true);
                    o4();
                    t4(false);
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
                        ofFloat.addUpdateListener(new cy8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    P1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.l6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.l6.setInterpolator(f73.f);
                    this.l6.addListener(new pz8(this, (byte) 1));
                    this.l6.setDuration(150L);
                    this.l6.start();
                    uv7.e().k(uv7.w4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.Q1 != f2 && !this.H1) {
                    this.Q1 = f2;
                    this.d1.invalidate();
                    if (this.J1 != 0) {
                        if (this.Q1 > e2()) {
                            z2 = true;
                        }
                        this.M1 = z2;
                    }
                    Z2(true);
                }
            }
        }
    }

    public final void M2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = xf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = xf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                xf4.H(this.currentAccount);
                File L = xf4.L(x, null, true, true);
                xf4.H(this.currentAccount);
                xf4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = ss9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                ut5.z().P(k, ss9.k(sb2, x.location.local_id, "@50_50"), vt5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                xf4.H(this.currentAccount);
                new File(str).renameTo(xf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                xf4.H(this.currentAccount);
                File L2 = xf4.L(x2, null, true, true);
                xf4.H(this.currentAccount);
                xf4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(Y1, false);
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
        lz8 lz8Var = this.o0;
        lz8Var.I0 = true;
        lz8Var.L0 = this.L2;
        lz8Var.r1 = null;
        lz8Var.s1 = null;
        lz8Var.setCreateThumbFromParent(false);
        p4(true);
        N3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(oj7.w5));
        getNotificationCenter().k(uv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void M3() {
        m09[] m09VarArr;
        nx8 nx8Var;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        y19 y19Var = new y19(this.glassEngine, baseSimpleGlass);
        this.f6 = y19Var;
        boolean z = this.H5;
        if (z && y19Var.l != (nx8Var = this.G5.r)) {
            y19Var.l = nx8Var;
            y19Var.b();
        }
        y19 y19Var2 = this.f6;
        float g2 = g2();
        if (y19Var2.o != g2) {
            y19Var2.o = g2;
            y19Var2.b();
        }
        tz8 tz8Var = this.c6;
        if (z) {
            zy8 zy8Var = this.O;
            tm0 tm0Var = this.f6.g;
            rm3 rm3Var = zy8Var.S0;
            oqa oqaVar = zy8Var.L0;
            if (oqaVar != null) {
                rm0 c = tm0Var.c(oqaVar, tz8Var, false);
                c.s(bm.M(18.0f));
                c.r(bm.M(6.666f));
                oqaVar.setBlurredBackground(c);
                oqaVar.invalidate();
                if (rm3Var != null) {
                    rm0 c2 = tm0Var.c(rm3Var, tz8Var, false);
                    c2.s(bm.M(24.0f));
                    c2.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(c2);
                    rm3Var.invalidate();
                }
                zy8Var.f2 = tm0Var;
                zy8Var.g2 = tz8Var;
                opa opaVar = zy8Var.b0;
                if (opaVar != null) {
                    opaVar.k(tm0Var, tz8Var);
                }
            }
        }
        if (z && (m09VarArr = this.e6) != null) {
            for (m09 m09Var : m09VarArr) {
                rm0 c3 = this.f6.g.c(m09Var, tz8Var, false);
                c3.r(bm.M(8.0f));
                c3.s(bm.M(22.0f));
                m09Var.setBackground(c3);
            }
        }
        p19 p19Var = this.d1;
        if (p19Var != null) {
            y19 y19Var3 = this.f6;
            int i = p19Var.I;
            boolean z2 = p19Var.c;
            if (y19Var3.j != i || y19Var3.k != z2) {
                y19Var3.j = i;
                y19Var3.k = z2;
                y19Var3.b();
            }
        }
        this.f6.c(this.g6);
        yx8 yx8Var = this.a0;
        if (yx8Var != null) {
            yx8Var.setGlassFactory(this.f6.c);
        }
        b49 b49Var = this.c0;
        if (b49Var != null) {
            b49Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        eva evaVar = this.simpleActionBar;
        y19 y19Var4 = this.f6;
        tm0 tm0Var2 = y19Var4.e;
        m55 m55Var = y19Var4.f;
        evaVar.B0 = tm0Var2;
        evaVar.C0 = m55Var;
        evaVar.setBackground(null);
        this.a6 = u4e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        h4();
        baseSimpleGlass.p = this.l7;
        View view = new View(getParentActivity());
        this.q6 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new nd(this, (byte) 7));
        this.O.f(this.q6);
        int u0 = gyb.u0(gyb.U6, this.A0);
        l55 l55Var = this.R5;
        l55Var.a(u0);
        u45 b = baseSimpleGlass.b(this.q6);
        this.T5 = b;
        if (z) {
            b.H = l55Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.q6.setBackground(this.T5);
        View view2 = new View(getParentActivity());
        this.V5 = view2;
        u45 b2 = baseSimpleGlass.b(view2);
        this.S5 = b2;
        if (z) {
            b2.H = l55Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.V5.setBackground(this.S5);
        k09 k09Var = this.s5;
        k09Var.addView(this.V5, k09Var.indexOfChild(this.Z), l3f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new sc6(this, (byte) 23));
        F1();
        e4();
    }

    public final void N1() {
        int i;
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            if (!this.o6 && this.n6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            zy8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void N2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(vt5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                q4();
                b19 b19Var = this.d;
                if (b19Var != null) {
                    b19Var.f();
                }
                Z2(true);
            }
            lz8 lz8Var = this.o0;
            vt5 e = vt5.e(this.K2);
            this.L2 = e;
            lz8Var.A(e, vt5.e(this.J2));
            N3(true, false);
        } else if (this.J2 == null) {
            return;
        } else {
            if (photoSize != null) {
                this.J2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.K2 = photoSize2.location;
            }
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new fs7(this, str, (byte) 14));
        }
        this.actionBar.x().requestLayout();
    }

    public final void N3(boolean z, boolean z2) {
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
            ii5 ii5Var = this.h0;
            if (z) {
                ii5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ii5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new d09(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        ii5 ii5Var2 = this.h0;
        if (z) {
            ii5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        ii5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final void O1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.Q6 = 0.0f;
        } else if (b == 2 && (!this.r5 || this.G1)) {
            mz8 mz8Var = this.r;
            if (mz8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = mz8Var.getAlpha();
            }
            this.Q6 = alpha;
        } else {
            int i = (this.e1 > ilc.h(this.currentAccount).n ? 1 : (this.e1 == ilc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        }
        if (this.e1 == ilc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = bm.M(28.0f) * this.Q6;
            mz8 mz8Var2 = this.r;
            if (mz8Var2 != null) {
                mz8Var2.setTranslationX(q2(this.U6, this.W6));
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
        n19 n19Var = this.Y6;
        if (n19Var != null) {
            n19Var.e = 1.0f - f;
            n19Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.T6 = z2;
        o4();
    }

    public final void O2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 Q = m41.b0(this).Q(2131623990, 36, ki6.M0(2131746500, null));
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
        getMessagesStorage().p2(userFull, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ki6.M0(2131746496, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131746497, null);
                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        zu2.u(null, 2131743437, m41.b0(this), 2131624012, 36);
    }

    public final void O3() {
        boolean z;
        vy0 vy0Var;
        iy0 iy0Var;
        int i;
        int u0;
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
            vy0 i2 = ft8.i(getParentActivity(), false, 1, null);
            iy0 iy0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != ilc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-bm.M(14.0f));
            linearLayout.addView(limitPreviewView, l3f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, l3f.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                id6[] id6VarArr = new id6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    k31 k31Var = new k31(parentActivity, null, (byte) 6);
                    id6VarArr[i4] = k31Var;
                    k31Var.setGravity(17);
                    id6VarArr[i4].setTextSize(1, 12.0f);
                    izb.X(id6VarArr[i4], gyb.s6, null);
                    izb.G(id6VarArr[i4], gyb.Rc, null);
                    frameLayout.addView(id6VarArr[i4], l3f.e(-1, -1, 119));
                    id6 id6Var = id6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    id6Var.setAlpha(f);
                    id6 id6Var2 = id6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    id6Var2.setScaleX(f2);
                    id6 id6Var3 = id6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    id6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final ob7 ob7Var = new ob7(id6VarArr, (byte) 21);
                if (a() == ilc.h(this.currentAccount).e()) {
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
                    objArr = id6VarArr;
                    vy0Var = i2;
                    izb.X(id6VarArr[b5], gyb.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(bm.V2(ki6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        Chronometer chronometer = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = si3.k(ilc.t0, a());
                        chronometer.setText(bm.V2(ki6.a0(null, null, 2131744732, objArr2)));
                    }
                    iy0Var = iy0Var2;
                    b2 = b5;
                } else {
                    vy0Var = i2;
                    objArr = id6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = ki6.H(',', "StarRatingFuture", max);
                    String H2 = ki6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    iy0Var = iy0Var2;
                    spannableStringBuilder.append((CharSequence) bm.G2(bm.Q2(ki6.M0(2131744746, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            ob7 ob7Var2 = ob7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    ob7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    ob7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            ob7 ob7Var2 = ob7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    ob7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    ob7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = ki6.H(',', "StarRatingFuturePreview1", max);
                String H4 = ki6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) bm.G2(bm.Q2(ki6.M0(2131744745, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        ob7 ob7Var2 = ob7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                ob7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                ob7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        ob7 ob7Var2 = ob7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                ob7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                ob7Var2.a(Boolean.FALSE);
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
            textView.setText(ki6.M0(2131744727, null));
            textView.setTextSize(1, 20.0f);
            int i7 = gyb.A6;
            izb.X(textView, i7, this.A0);
            linearLayout.addView(textView, l3f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == ilc.h(this.currentAccount).e()) {
                textView2.setText(bm.V2(ki6.M0(2131744728, null)));
                i = 1;
            } else {
                i = 1;
                ss9.q(null, null, 2131744758, new Object[]{si3.k(ilc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            izb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, l3f.t(-1, -2, 17, 20, 0, 20, 12));
            vt8 vt8Var = new vt8(parentActivity, this.A0);
            vt8Var.a.l(ki6.M0(2131744726, null), false);
            String M0 = ki6.M0(2131744761, null);
            int i8 = gyb.xi;
            vt8Var.b.setText(ki6.V(null, null, 2131744757, V1(M0, i8, this.A0)));
            vt8Var.d.setVisibility(8);
            ImageView imageView = vt8Var.c;
            imageView.setImageResource(2131231835);
            cyb cybVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            izb.s(imageView, i7, cybVar, mode);
            linearLayout.addView(vt8Var, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            vt8 vt8Var2 = new vt8(parentActivity, this.A0);
            vt8Var2.a.l(ki6.M0(2131744725, null), false);
            vt8Var2.b.setText(ki6.V(null, null, 2131744756, V1(ki6.M0(2131744761, null), i8, this.A0)));
            vt8Var2.d.setVisibility(8);
            ImageView imageView2 = vt8Var2.c;
            imageView2.setImageResource(2131231899);
            izb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(vt8Var2, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            vt8 vt8Var3 = new vt8(parentActivity, this.A0);
            vt8Var3.a.l(ki6.M0(2131744724, null), false);
            String M02 = ki6.M0(2131744759, null);
            if (gyb.I.o()) {
                u0 = hp2.f(0.25f, gyb.u0(gyb.g6, this.A0), -16777216);
            } else {
                u0 = gyb.u0(gyb.s6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            lj4 lj4Var = new lj4(9);
            lj4Var.w = M02;
            if (lj4Var.c != null) {
                lj4Var.c = null;
                lj4Var.a();
            }
            lj4Var.f = u0;
            lj4Var.n = false;
            spannableStringBuilder3.setSpan(lj4Var, 0, spannableStringBuilder3.length(), 0);
            vt8Var3.b.setText(ki6.V(null, null, 2131744755, spannableStringBuilder3));
            vt8Var3.d.setVisibility(8);
            ImageView imageView3 = vt8Var3.c;
            imageView3.setImageResource(2131231883);
            izb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(vt8Var3, l3f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            o61 o61Var = new o61(this.A0, parentActivity, true);
            o61Var.setOnClickListener(new h00(iy0Var, (byte) 1));
            o61Var.i(v4b.g2(ki6.M0(2131743446, null)), false, true);
            linearLayout.addView(o61Var, l3f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            vy0 vy0Var2 = vy0Var;
            vy0Var2.N = linearLayout;
            vy0Var2.show();
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        ii5 ii5Var = this.h0;
        if (ii5Var == null) {
            return;
        }
        ii5Var.setProgress(0.0f);
    }

    public final void P1() {
        boolean z;
        h5b h5bVar = this.T;
        if (h5bVar != null) {
            if (!this.o6 && this.u6) {
                z = true;
            } else {
                z = false;
            }
            h5bVar.setVisibility(z);
        }
    }

    public final boolean P2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        oj7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (bf2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = y26.p1;
        y26.z0(parentActivity, this, m41.b0(this), z2);
        if (!z || this.P4 != -1) {
            q4();
            b19 b19Var = this.d;
            if (b19Var != null) {
                b19Var.f();
            }
        }
        if (eVar instanceof gw1) {
            ((gw1) eVar).Vb(false, true);
        }
        return false;
    }

    public final void P3() {
        int i;
        int i2;
        Long l;
        if (this.k6 != null) {
            return;
        }
        eaa[] eaaVarArr = new eaa[1];
        Rect rect = bm.Q;
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            Drawable rightDrawable = ut1Var.getRightDrawable();
            ut1 ut1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ut1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ut1Var2.getRightDrawable().getBounds());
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
        int b = q4f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        uz8 uz8Var = new uz8(this, this, parentActivity, valueOf, i2, this.A0, i3, eaaVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            uz8Var.setExpireDateHint(si3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            uz8Var.setSelected(l2);
        } else {
            om omVar = this.G;
            if (omVar != null) {
                Drawable drawable = omVar.f[0];
                if (drawable instanceof qm) {
                    l = Long.valueOf(((qm) drawable).h());
                    uz8Var.setSelected(l);
                }
            }
            l = null;
            uz8Var.setSelected(l);
        }
        uz8Var.setSaveState(3);
        uz8Var.y(this.G, this.f);
        vz8 vz8Var = new vz8(this, uz8Var);
        this.k6 = vz8Var;
        eaaVarArr[0] = vz8Var;
        int[] iArr = new int[2];
        ut1 ut1Var3 = this.f;
        if (ut1Var3 != null) {
            ut1Var3.getLocationOnScreen(iArr);
        }
        eaaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        eaaVarArr[0].a();
    }

    public final void Q1(int i) {
        boolean x0 = tsa.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            o61[] o61VarArr = this.C5;
            if (i > 0) {
                o61VarArr[0].i(ki6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                o61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && oj7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(ki6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void Q2(TLRPC.User user, String str, boolean z, boolean z2) {
        ztb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void Q3() {
        int i = 0;
        this.O.L0.setReordering(false);
        zy8 zy8Var = this.O;
        oqa oqaVar = zy8Var.L0;
        if (zy8Var.y1 != null && oqaVar != null) {
            boolean p0 = zy8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = oqaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = tsa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(bm.M(69.0f)).setDuration(180L).setInterpolator(f73.h).withEndAction(new sc6(this, (byte) 17)).start();
        m41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    @Override
    public final void R() {
        lsa lsaVar;
        zy8 zy8Var = this.O;
        if (zy8Var != null && (lsaVar = this.R) != null) {
            zy8Var.setNewMediaCounts(lsaVar.c);
        }
        if (this.d != null) {
            k4(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void R1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.R1(boolean):void");
    }

    public final void R2() {
        oj7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void R3() {
        int u0;
        int u02;
        if (!this.q2) {
            mz8 mz8Var = this.r;
            if (mz8Var != null) {
                Object tag = mz8Var.getTag();
                boolean z = tag instanceof Integer;
                mz8 mz8Var2 = this.r;
                if (z) {
                    mz8Var2.setTextColor(G1(gyb.u0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    mz8Var2.setTextColor(G1(gyb.u0(gyb.v8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.F6 != null) {
                    u02 = -1;
                } else {
                    u02 = gyb.u0(gyb.ad, this.A0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            y2a y2aVar = this.L;
            if (y2aVar != null) {
                y2aVar.b(gyb.u0(gyb.b8, this.A0));
            }
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(gyb.u0(gyb.ei, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.F6 == null) {
                    i = gyb.u0(gyb.p8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = gyb.u0(gyb.Z7, this.A0);
                }
                aVar2.K(u0, false);
            }
        }
        X3();
        x4();
    }

    public final void S1(Context context) {
        int i;
        this.a1 = new j80(context, this.T0.getPopupLayout().getSwipeBack(), new az8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int u0 = gyb.u0(gyb.h6, this.A0);
            j80 j80Var = this.a1;
            id6 id6Var = (id6) j80Var.e;
            if (id6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ki6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) bm.N2(ki6.M0(2131753833, null), u0, new uz(j80Var, (byte) 7)));
                id6Var.setText(spannableStringBuilder);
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
        d3c a = d3c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, ki6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        T3();
    }

    public final void S2(TLRPC.User user) {
        int i;
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                q4();
                this.d.f();
            } else {
                k4(false, false);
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
                    b19 b19Var = this.d;
                    if (i3 >= b19Var.f.O2) {
                        break;
                    }
                    hh9 a = b19Var.a(null, b19Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((o2() + i4) + i2));
                bz8 bz8Var = this.a;
                bz8Var.setPadding(0, bz8Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, o2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                z3(1.0f);
                this.Q1 = o2();
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void S3() {
        int i;
        float f;
        v86 v86Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            yx8 yx8Var = this.a0;
            boolean z = this.G1;
            yx8Var.e = z;
            if (z && this.J1 == 2 && (v86Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * v86Var.getHeight());
                this.a0.setAlpha(this.T1);
                yx8 yx8Var2 = this.a0;
                yx8Var2.x = bm.M(74.0f);
                yx8Var2.setTranslationY(this.a.getMeasuredWidth());
                yx8Var2.invalidate();
            } else {
                yx8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - bm.M(f);
                float min = Math.min(bm.M(74.0f), M - f2);
                yx8 yx8Var3 = this.a0;
                yx8Var3.x = min;
                yx8Var3.setTranslationY(M - min);
                yx8Var3.invalidate();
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

    public final void T1() {
        if (this.fragmentView != null && this.N6 && this.z2 != null && getParentActivity() != null) {
            v19 v19Var = this.Z6;
            if (v19Var != null) {
                v19Var.b(this.z2);
                this.Z6.invalidate();
                return;
            }
            v19 v19Var2 = new v19(this, this.z2);
            this.Z6 = v19Var2;
            ((FrameLayout) this.fragmentView).addView(v19Var2, l3f.e(-1, -1, 55));
        }
    }

    public final void T2(ValueAnimator valueAnimator, float f, boolean z) {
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
        Z2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        nz8 nz8Var = this.v0;
        if (nz8Var != null) {
            nz8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        mz8 mz8Var = this.r;
        if (!this.o6) {
            f4 = f2;
        }
        mz8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            lva lvaVar = this.U0;
            if (lvaVar.G.getWidth() != 0 && !lvaVar.e.isFocused()) {
                lvaVar.e.requestFocus();
                bm.H3(lvaVar.e);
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
        lva lvaVar2 = this.T0;
        if (lvaVar2 != null) {
            lvaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        lva lvaVar3 = this.T0;
        if (lvaVar3 != null) {
            lvaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void T3() {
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

    public final void U1(Context context) {
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            bm.E2(evaVar);
        }
        b09 b09Var = new b09(this, context, this.A0);
        this.simpleActionBar = b09Var;
        b09Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        eva evaVar2 = this.simpleActionBar;
        if (z) {
            evaVar2.setBackButtonImage(2131232511);
            this.simpleActionBar.setBackButtonContentDescription(ki6.M0(2131746142, null));
        } else {
            evaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
        }
    }

    public final void U2() {
        ic7.b(getParentActivity(), this.currentAccount, a(), true, null, new sc6(this, (byte) 18), this.A0);
    }

    public final void U3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            zy8 zy8Var = this.O;
            if (zy8Var != null && zy8Var.isAttachedToWindow()) {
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
            on0 on0Var = this.j6;
            on0Var.a(z, true);
            float f = on0Var.e;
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

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void V2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ut1 ut1Var) {
        vt5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            v11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        hu8 hu8Var = new hu8(this, this.currentAccount, user, null, null, this.A0);
        ut1Var.getLocationOnScreen(new int[2]);
        hu8Var.m2 = ut1Var.j0;
        hu8Var.n2 = ut1Var.k0;
        hu8Var.q2 = ut1Var.getScaleX();
        hu8Var.o2 = ut1Var.getLeft();
        hu8Var.p2 = ut1Var.getTop();
        hu8Var.r2 = ut1Var;
        Drawable rightDrawable = ut1Var.getRightDrawable();
        om omVar = this.G;
        if (rightDrawable == omVar && omVar != null) {
            Drawable drawable = omVar.f[0];
            if (drawable instanceof qm) {
                hu8Var.q2 *= 0.98f;
                TLRPC.Document document = ((qm) drawable).e;
                if (document != null) {
                    mf0 mf0Var = new mf0(getParentActivity());
                    nqb d = ls3.d(document.thumbs, gyb.g6, 0.2f, false);
                    TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = vt5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && db7.M2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = vt5.b(document);
                        str = "160_160";
                    }
                    vt5 vt5Var = b;
                    String str2 = str;
                    mf0Var.setLayerNum(7);
                    mf0Var.setRoundRadius(bm.M(4.0f));
                    mf0Var.k(vt5Var, str2, vt5.c(x, document), "140_140", d, document);
                    if (((qm) this.G.f[0]).c()) {
                        mf0Var.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.p6, this.A0), PorterDuff.Mode.SRC_IN));
                        hu8Var.t2 = db7.j1(document);
                    } else {
                        hu8Var.t2 = db7.j1(document);
                    }
                    hu8Var.s2 = mf0Var;
                    hu8Var.v2 = true;
                }
            }
        }
        showDialog(hu8Var);
    }

    public final void V3() {
        boolean z;
        xm5 xm5Var = this.a7;
        if (xm5Var != null) {
            float f = 0.0f;
            xm5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-xm5Var.getPaddingLeft()));
            float V1 = bm.V1(this.m2, this.n2);
            xm5 xm5Var2 = this.a7;
            xm5Var2.setTranslationY(((this.f.getY() + (-xm5Var2.getPaddingBottom())) - bm.M(24.0f)) + bm.X1(V1, bm.M(6.0f), -bm.M(12.0f)));
            this.a7.i(hp2.f(V1, this.b7, 1342177280));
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
            ft8.u(animate.alpha(f), f73.g, 200L);
        }
    }

    @Override
    public final void W() {
        int i;
        String str;
        int size;
        int i2;
        zy8 zy8Var = this.O;
        if (zy8Var != null && this.r != null) {
            int closestTab = zy8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        I3(ki6.M0(2131745043, null));
                    } else {
                        I3(ki6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        I3(ki6.G(i2, "Photos", new Object[0]) + ", " + ki6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    I3(ki6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    I3(ki6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    I3(ki6.M0(2131750785, null));
                } else {
                    I3(ki6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    I3(ki6.M0(2131743078, null));
                } else {
                    I3(ki6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    I3(ki6.M0(2131745045, null));
                } else {
                    I3(ki6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    I3(ki6.M0(2131748030, null));
                } else {
                    I3(ki6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    I3(ki6.M0(2131754875, null));
                } else {
                    I3(ki6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                I3(ki6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                I3(this.r.getText());
            } else if (closestTab != 8 && !tsa.x0(closestTab)) {
                if (closestTab == 13) {
                    I3(this.O.Q(true));
                } else if (closestTab == 9) {
                    I3(ki6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    oi7 L0 = oj7.s1(this.currentAccount).L0(a());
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
                    I3(ki6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    n2a F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            m2a m2aVar = (m2a) arrayList.get(i10);
                            if (m2aVar.a == a) {
                                i = m2aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    I3(ki6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    opa opaVar = this.O.b0;
                    if (opaVar != null) {
                        i3 = opaVar.getGiftsCount();
                    }
                    I3(ki6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        I3(ki6.M0(2131745037, null));
                    } else {
                        I3(ki6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                zy8 zy8Var2 = this.O;
                if (z) {
                    I3(zy8Var2.Q(false));
                } else if (zy8Var2.Y(closestTab) > 0) {
                    I3(ki6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    I3(ki6.M0(2131746267, null));
                }
            }
        }
    }

    public final void W1(float f) {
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
        ofFloat.addUpdateListener(new cy8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.I6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.I6.addListener(new pz8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void W2(boolean z) {
        boolean z2;
        boolean c0 = bf2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        dk.r(this, false, chat, null, false, z2, z, !c0, new zx8(this, (byte) 12));
    }

    public final void W3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231870);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231871);
            drawable.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.z8, this.A0), PorterDuff.Mode.SRC_IN));
            this.p7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232179);
            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new wd8(drawable, drawable2, bm.M(1.0f), -bm.M(1.0f)));
        }
    }

    public final void X1(Canvas canvas, gg9 gg9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float g2 = g2();
        if (g2 < 1.0f) {
            f5 = f2;
            gg9.U0(canvas, rectF, f, f5, (1.0f - g2) * f3, this.A0);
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
        if (g2 > 0.0f && this.fragmentView != null) {
            gg9 gg9Var2 = gg9Var;
            float f7 = 0.0f;
            while (gg9Var2 != 0 && gg9Var2 != this.fragmentView) {
                f6 += gg9Var2.getX() - gg9Var2.getScrollX();
                f7 += gg9Var2.getY() - gg9Var2.getScrollY();
                if (gg9Var2.getParent() instanceof View) {
                    gg9Var2 = (View) gg9Var2.getParent();
                } else {
                    gg9Var2 = 0;
                }
            }
            float f8 = f3 * g2;
            float scrollX = f6 + gg9Var.getScrollX();
            float scrollY = f7 + gg9Var.getScrollY();
            q19 q19Var = this.G5;
            Matrix matrix = q19Var.g;
            k55 k55Var = q19Var.h;
            if (q19Var.b != null) {
                matrix.set(q19Var.f);
                matrix.postTranslate(-scrollX, -scrollY);
                k55Var.d(matrix);
                k55Var.a(f4, f5, f8, canvas2, rectF2);
            }
        }
    }

    public final void X3() {
        Y3(this.E6);
    }

    @Override
    public final boolean Y() {
        return this.A1;
    }

    public final void Y1(int i, View view) {
        boolean z;
        v06 K = v06.K(this, view);
        K.Z(this.a.b1(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232113, ki6.M0(2131751726, null), new sc6(this, (byte) 5), z);
        K.b(2131232126, ki6.M0(2131751294, null), new sc6(this, (byte) 6), false);
        K.b(2131232118, ki6.M0(2131745963, null), new mi7(this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean Y2() {
        if (getMessagesController().O1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void Y3(float f) {
        int T0;
        dj7 dj7Var = this.F6;
        if (dj7Var != null) {
            T0 = hp2.f(0.25f, dj7Var.m(gyb.I.o()), -1);
        } else {
            T0 = bm.T0(this.n6, 1.0f, gyb.u0(gyb.ii, this.A0), gyb.u0(gyb.xj, this.A0));
        }
        int i = gyb.xj;
        int f2 = hp2.f(this.K5, gyb.u0(i, this.A0), -1);
        int f3 = hp2.f(Math.max(this.n6, this.U5), hp2.f(f, T0, -1), f2);
        om omVar = this.G;
        if (omVar != null) {
            omVar.k(Integer.valueOf(f3));
        }
        om omVar2 = this.H;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(this.n6, hp2.f(f, T0, -1711276033), gyb.u0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.E6 = f;
    }

    public final boolean Z1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = ki6.M0(2131751726, null);
                String M02 = ki6.M0(2131743750, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = m28.l0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = ki6.M0(2131746307, null);
                        M02 = ki6.M0(2131752736, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = ki6.M0(2131746302, null);
                        M02 = ki6.M0(2131752668, null);
                    } else if (i == this.M3) {
                        str = wlc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = ki6.M0(2131746320, null);
                        M02 = ki6.M0(2131743223, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = ki6.M0(2131746937, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.e0(this.w2.birthday);
                        M02 = ki6.M0(2131753702, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = ki6.M0(2131753707, null);
                    }
                }
                v06 K = v06.K(this, view);
                K.Z(this.a.b1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232430, ki6.M0(2131746298, null), new sc6(this, (byte) 7), false);
                    }
                    K.b(2131232223, ki6.M0(2131746300, null), new sc6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232113, M0, new xa8(this, str, M02, (byte) 16), false);
                }
                if (i == this.P3) {
                    K.b(2131232126, ki6.M0(2131746306, null), new sc6(this, (byte) 10), false);
                    K.b(2131232118, ki6.M0(2131746305, null), new Runnable(this) {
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
                                    String M03 = ki6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = ki6.M0(2131752738, null);
                                    alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                        @Override
                                        public final void o(de deVar2, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new my8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new my8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ki6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = ki6.M0(2131752670, null);
                                    alertDialog$Builder2.j(ki6.M0(2131745963, null), new vd() {
                                        @Override
                                        public final void o(de deVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new my8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new my8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232126, ki6.M0(2131746301, null), new sc6(this, (byte) 11), false);
                    K.b(2131232118, ki6.M0(2131746299, null), new Runnable(this) {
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
                                    String M03 = ki6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = ki6.M0(2131752738, null);
                                    alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                        @Override
                                        public final void o(de deVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new my8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new my8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ki6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = ki6.M0(2131752670, null);
                                    alertDialog$Builder2.j(ki6.M0(2131745963, null), new vd() {
                                        @Override
                                        public final void o(de deVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new my8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new my8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232126, ki6.M0(2131746262, null), new sc6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231902, ki6.M0(2131746288, null), new sc6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232126, ki6.M0(2131746367, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), userFull2.birthday, new o85(profileActivity, userFull2, (byte) 23), new sc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ki6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = ki6.M0(2131753704, null);
                                        alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar2, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746324, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = ki6.M0(2131746325, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232118, ki6.M0(2131745963, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), userFull2.birthday, new o85(profileActivity, userFull2, (byte) 23), new sc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ki6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = ki6.M0(2131753704, null);
                                        alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746324, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = ki6.M0(2131746325, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && bf2.K(M03, false) != null) {
                            K.b(2131232113, ki6.M0(2131746323, null), new hl8(this, M03, (byte) 21), false);
                        }
                        K.b(2131232126, ki6.M0(2131746326, null), new sc6(this, (byte) 8), false);
                        K.b(2131232118, ki6.M0(2131745963, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), userFull2.birthday, new o85(profileActivity, userFull2, (byte) 23), new sc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = ki6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = ki6.M0(2131753704, null);
                                        alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746324, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = ki6.M0(2131746325, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745963, null), new vd() {
                                            @Override
                                            public final void o(de deVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new my8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new my8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232126, ki6.M0(2131746319, null), new sc6(this, (byte) 13), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void Z2(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float V1;
        mf0 currentItemView;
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
        ut1 ut1Var;
        int u0;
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
        float J1 = J1();
        d4();
        bz8 bz8Var = this.a;
        if (bz8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bz8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        w4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            bz8 bz8Var2 = this.a;
            if (this.Q1 > o2() && this.Q1 < (e2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            bz8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            I1();
            return;
        }
        int o2 = o2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (bf2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            w4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (ss9.u(J1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - bm.M(21.0f));
            if (!this.G1) {
                s39 s39Var = this.u0;
                if (s39Var != null) {
                    f12 = -bm.M(29.0f);
                    ev7 ev7Var = s39Var.n;
                    if (ev7Var != null && ev7Var.c) {
                        f12 = ev7Var.e.centerY();
                    }
                } else {
                    f12 = -bm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = bm.m;
                } else {
                    i6 = 0;
                }
                this.b2 = bm.U1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - bm.M(21.0f)), J1);
            } else {
                this.b2 = translationY;
            }
            if (this.G1) {
                f = this.S1;
            } else {
                f = this.Q1;
            }
            float f13 = o2;
            if (f <= f13 && !this.q2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float d = g37.d(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - p2(), 1.0f, 0.0f);
                this.i2 = d;
                f3 = 18.0f;
                this.c2 = (bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, d * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                nz8 nz8Var = this.v0;
                if (nz8Var != null) {
                    nz8Var.invalidate();
                }
                o39 o39Var = this.w0;
                if (o39Var != null) {
                    o39Var.invalidate();
                }
                float min = Math.min(bm.O(2000.0f), Math.max(bm.O(1100.0f), Math.abs(this.j2))) / bm.O(1100.0f);
                e2();
                boolean z3 = this.p2;
                int i8 = uv7.w4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean B2 = B2();
                            lva lvaVar = this.T0;
                            if (!B2) {
                                lvaVar.S(21);
                            } else {
                                lvaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        lva lvaVar2 = this.U0;
                        if (lvaVar2 != null) {
                            lvaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        uv7.e().k(i8, Boolean.TRUE);
                        i4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = bm.V1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        nz8 nz8Var2 = this.v0;
                        if (nz8Var2 != null && !nz8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new vb4((byte) 1));
                            this.k2.setDuration((((1.0f - V12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(f73.j);
                            this.k2.setDuration(((1.0f - V12) * 250.0f) / min);
                        }
                        this.k2.addListener(new pz8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = bm.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.C0(((m.getTop() - this.a.getMeasuredWidth()) - e2()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        this.f.setTranslationY((((f14 - e2()) - bm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(q2(bm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(r2((((f14 - e2()) - bm.O(10.0f)) - this.r.getBottom()) + f4));
                        V3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        uv7.e().k(i8, Boolean.TRUE);
                        i4(true);
                        lva lvaVar3 = this.T0;
                        if (lvaVar3 != null) {
                            lvaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        lva lvaVar4 = this.U0;
                        if (lvaVar4 != null) {
                            lvaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = bm.V1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(f73.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((V1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(gyb.u0(gyb.U6, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof vnc;
                            kz8 kz8Var = this.f0;
                            if (z5) {
                                kz8Var.b0 = false;
                            } else {
                                kz8Var.b0 = true;
                                kz8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new pz8(this, (byte) 6));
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
                    d2();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        s3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(q2(this.g2, this.V6));
                        this.r.setTranslationY(r2(this.h2));
                        V3();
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
                this.f.setPivotY(ut1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = bm.X1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                nz8 nz8Var3 = this.v0;
                if (nz8Var3 != null) {
                    nz8Var3.setExpandProgress(1.0f);
                }
                o39 o39Var2 = this.w0;
                if (o39Var2 != null) {
                    o39Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) bm.U1(w2(), 0.0f, this.T1));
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
                kz8 kz8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                kz8Var2.I = f16;
                kz8Var2.J = f17;
                kz8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.F6 != null) {
                    u0 = -1;
                } else {
                    u0 = gyb.u0(gyb.p8, this.A0);
                }
                aVar.L(hp2.f(this.T1, u0, -1), false);
                y2a y2aVar = this.L;
                if (y2aVar != null) {
                    y2aVar.b(hp2.f(this.T1, gyb.u0(gyb.b8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.F6 == null) {
                        i11 = hp2.f(this.T1, gyb.u0(gyb.ad, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                z63 z63Var = this.J;
                if (z63Var != null) {
                    z63Var.a(this.T1);
                    this.f.invalidate();
                }
                z63 z63Var2 = this.K;
                if (z63Var2 != null) {
                    z63Var2.a(this.T1);
                    this.f.invalidate();
                }
                Y3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                V3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = bm.X1(J1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    s39 s39Var2 = this.u0;
                    if (s39Var2 != null) {
                        f5 = s39Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = bm.U1(f5, 96.0f, J1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - J1;
                }
                yx8 yx8Var = this.a0;
                if (yx8Var != null) {
                    if (this.G1) {
                        yx8Var.setAlpha(this.T1);
                    } else {
                        yx8Var.setAlpha(f6);
                    }
                }
                nz8 nz8Var4 = this.v0;
                if (nz8Var4 != null) {
                    nz8Var4.invalidate();
                }
                o39 o39Var3 = this.w0;
                if (o39Var3 != null) {
                    o39Var3.r = this.G1;
                    float l = Utilities.l((J1 - 0.3f) / 0.7f);
                    if (o39Var3.n != l) {
                        o39Var3.n = l;
                        o39Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = bm.U1(t2(0), 1.12f, J1);
                } else {
                    f7 = (0.12f * J1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    pz8 pz8Var = this.v6;
                    valueAnimator4.removeListener(pz8Var);
                    this.k2.addListener(pz8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    d2();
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
                    f8 = J1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = jo4.z(1.0f, this.T1, 0.0f, (bm.M(7.0f) * J1) + bm.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(bm.p * 11.0f)) * J1) + f18 + bm.M(24.0f);
                if (this.G1) {
                    f9 = (this.C6 - bm.M(109.0f)) + bm.M(48.0f);
                } else {
                    f9 = -bm.O(46.0f);
                }
                n19 n19Var = this.Y6;
                if (n19Var != null) {
                    n19Var.setAlpha((int) (255.0f * J1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = bm.U1(t2(1), 1.0f, J1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                a3(0, J1, false);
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
                    min2 = bm.U1(u2(f9, 0, this.f), min2, J1);
                    min3 = bm.U1(u2(f9, 1, this.r), min3, J1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(q2(min3, this.V6 * J1));
                    this.r.setTranslationY(r2(this.h2));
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
                V3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                a3(0, J1, true);
            }
        }
        b4(currentActionBarHeight);
        if (J1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void Z3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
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

    public final boolean a2() {
        hh9 hh9Var;
        View view;
        if ((this.J0 || (!bm.R1() && !this.o2)) && this.f0.getImageReceiver().E() && !bm.D1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                hh9Var = null;
                if (i < this.a.getChildCount()) {
                    if (RecyclerView.T(this.a.getChildAt(i)) == 0) {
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
                bz8 bz8Var = this.a;
                View H = bz8Var.H(view);
                if (H != null) {
                    hh9Var = bz8Var.V(H);
                }
                if (hh9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(hh9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.B0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), f73.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.a3(int, float, boolean):void");
    }

    public final void a4() {
        if (!this.q1 && bf2.c0(this.F2)) {
            sx7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new bh2(notificationsController, -this.f1, new sy8(this, (byte) 0), (byte) 6));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.E6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.pj));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.di));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.b8));
        hashSet.add(Integer.valueOf(gyb.ki));
        hashSet.add(Integer.valueOf(gyb.ei));
        hashSet.add(Integer.valueOf(gyb.ad));
        hashSet.add(Integer.valueOf(gyb.Z7));
    }

    public final void b2() {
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

    public final void b4(float f) {
        d19 d19Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((d19Var = this.N) != null && (valueAnimator = d19Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        p19 p19Var = this.d1;
        if (p19Var != null) {
            p19Var.F.setTranslate(0.0f, this.b2 - p19Var.y);
            p19 p19Var2 = this.d1;
            RadialGradient radialGradient = p19Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(p19Var2.F);
            }
            this.d1.invalidate();
        }
        Z3();
        S3();
        l4();
    }

    public final boolean c2() {
        ir5 ir5Var;
        if (this.J1 != 0 && (ir5Var = this.parentLayout) != null && ir5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof gw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void c3(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !oj7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new sc6(this, (byte) 28), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dk.r(this, false, chat, X1, z2, true, false, true, new wy8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                }
            } else if (this.l1) {
                dk.g0(this, this.e1, X1, null, this.E2, false, null, new mg1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ki6.M0(2131753678, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(ki6.a0("AreYouSureBlockContact2", null, 2131754104, by2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ki6.M0(2131753679, null), new zx8(this, (byte) 11));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, this.A0);
                }
            }
        }
    }

    public final void c4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        s39 s39Var = this.u0;
        float f = 1.0f;
        if (z) {
            s39Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            s39 s39Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            s39Var2.setVisibility(i);
        } else {
            s39Var.setHideProgress(this.d2);
        }
        nz8 nz8Var = this.v0;
        if (nz8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = bm.U1(1.0f, 0.0f, bm.A1(f2, 0.0f, 0.5f));
            }
            nz8Var.setAlpha(f);
        }
        e4();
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
    public final gg9 d() {
        return this.a;
    }

    public final void d2() {
        if (this.a == null) {
            return;
        }
        float i = ds1.i(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = i;
        if (this.G1) {
            i = bm.U1(this.C6, i, this.T1);
            this.a2 = i;
        }
        this.Y.setTranslationX(i);
    }

    public final void d3(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                lvc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            ze2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    q26.y0(getParentActivity(), -chat.id, accountInstance, new hd8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            lvc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void d4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float J1 = 1.0f - ((1.0f - J1()) * this.simpleActionBar.getActionModeFactor());
            p7a p7aVar = this.Z;
            if (p7aVar != null && this.R1 != J1) {
                this.R1 = J1;
                p7aVar.invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        b19 b19Var;
        boolean z;
        ir5 ir5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        bz8 bz8Var;
        bz8 bz8Var2;
        qf9 qf9Var;
        if (i != uv7.G5 && i != uv7.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = oj7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        p4(true);
                    }
                    if ((intValue & 1024) != 0 && (bz8Var2 = this.a) != null && (qf9Var = (qf9) bz8Var2.N(this.H3, false)) != null) {
                        this.d.t(qf9Var, this.H3);
                    }
                } else if (this.f1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            k4(true, false);
                        } else {
                            n4(true);
                        }
                        p4(true);
                    }
                    if (objArr3 != null && (bz8Var = this.a) != null) {
                        int childCount = bz8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof elc) {
                                ((elc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == uv7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    n4(true);
                    p4(false);
                }
            } else if (i != uv7.N && i != uv7.d1) {
                if (i == uv7.c0) {
                    if (this.j1) {
                        bm.f3(new hl8(this, objArr, (byte) 27));
                    }
                } else if (i == uv7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        k4(false, false);
                        d64 d64Var = this.Y1;
                        if (d64Var != null) {
                            d64Var.i();
                        }
                    }
                } else if (i == uv7.i0) {
                    boolean z5 = this.k1;
                    if (getMessagesController().z0.indexOfKey(this.e1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.k1 = z2;
                    if (z5 != z2) {
                        R1(true);
                        k4(false, false);
                    }
                } else if (i == uv7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && bf2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = oj7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            zy8 zy8Var = this.O;
                            if (zy8Var != null) {
                                zy8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    R1(false);
                                }
                            }
                            nz8 nz8Var = this.v0;
                            if (nz8Var != null && (chatFull3 = this.v2) != null) {
                                nz8Var.setStories(chatFull3.stories);
                            }
                            o39 o39Var = this.w0;
                            if (o39Var != null) {
                                o39Var.c();
                            }
                            kz8 kz8Var = this.f0;
                            if (kz8Var != null) {
                                kz8Var.setHasStories(Y2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = o21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                yx8 yx8Var = this.a0;
                                if (yx8Var != null) {
                                    yx8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == uv7.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                        k4(true, false);
                    }
                    TLRPC.Chat chat3 = this.F2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        k4(true, false);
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
                        b2();
                        lz8 lz8Var = this.o0;
                        if (lz8Var != null && !this.q1) {
                            lz8Var.setChatInfo(this.v2);
                        }
                        k4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            R1(true);
                        }
                        d64 d64Var2 = this.Y1;
                        if (d64Var2 != null) {
                            d64Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            i2(true);
                        }
                        T3();
                        v4();
                        nz8 nz8Var2 = this.v0;
                        if (nz8Var2 != null && (chatFull = this.v2) != null) {
                            nz8Var2.setStories(chatFull.stories);
                        }
                        o39 o39Var2 = this.w0;
                        if (o39Var2 != null) {
                            o39Var2.c();
                        }
                        kz8 kz8Var2 = this.f0;
                        if (kz8Var2 != null) {
                            kz8Var2.setHasStories(Y2());
                        }
                        zy8 zy8Var2 = this.O;
                        if (zy8Var2 != null) {
                            zy8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == uv7.s) {
                    removeSelfFromStack(true);
                } else if (i == uv7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (ir5Var = this.parentLayout) != null && ir5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == uv7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        k4(false, false);
                    }
                } else if (i == uv7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        h5b h5bVar = this.T;
                        if (h5bVar != null) {
                            h5bVar.set(userFull.stars_rating);
                        }
                        nz8 nz8Var3 = this.v0;
                        if (nz8Var3 != null) {
                            nz8Var3.setStories(this.w2.stories);
                        }
                        o39 o39Var3 = this.w0;
                        if (o39Var3 != null) {
                            o39Var3.c();
                        }
                        kz8 kz8Var3 = this.f0;
                        if (kz8Var3 != null) {
                            kz8Var3.setHasStories(Y2());
                        }
                        zy8 zy8Var3 = this.O;
                        if (zy8Var3 != null) {
                            zy8Var3.setUserInfo(this.w2);
                        }
                        if (this.r0 != null) {
                            if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                                this.d.g(this.X2);
                            }
                            if (this.s1) {
                                k4(false, false);
                            }
                        } else {
                            if (!this.G1 && !this.L0) {
                                R1(true);
                            } else {
                                this.I1 = true;
                            }
                            k4(false, false);
                            zy8 zy8Var4 = this.O;
                            if (zy8Var4 != null) {
                                zy8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                lsa lsaVar = this.R;
                                if (lsaVar == null || lsaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    Z2(true);
                                }
                            }
                        }
                        T3();
                        v4();
                        if (this.x2 == null && !D2()) {
                            b29 b29Var = new b29(this.currentAccount);
                            this.x2 = b29Var;
                            sc6 sc6Var = new sc6(this, (byte) 19);
                            if (b29Var.c) {
                                sc6Var.run();
                            } else {
                                b29Var.h.add(sc6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!D2()) {
                            s19 s19Var = this.z2;
                            s19 c = s19.c(this.currentAccount, this.w2, s19Var);
                            this.z2 = c;
                            if (c != s19Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                sc6 sc6Var2 = new sc6(this, (byte) 20);
                                if (c.b) {
                                    sc6Var2.run();
                                } else {
                                    c.h.add(sc6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean y2 = y2();
                            lva lvaVar = this.T0;
                            if (y2) {
                                lvaVar.S(44);
                            } else {
                                lvaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != uv7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                db7 db7Var = (db7) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = db7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (b19Var = this.d) != null) {
                                        b19Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == uv7.n4) {
                        bz8 bz8Var3 = this.a;
                        if (bz8Var3 != null) {
                            bz8Var3.m1();
                        }
                    } else if (i == uv7.C4) {
                        k4(false, false);
                    } else if (i == uv7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        q4();
                        b19 b19Var2 = this.d;
                        if (b19Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                b19Var2.f();
                            }
                        }
                    } else if (i == uv7.v5) {
                        if (this.q1) {
                            p4(false);
                        }
                    } else if (i == uv7.F1) {
                        m19 m19Var = this.e;
                        if (m19Var != null) {
                            m19Var.c = m19.I(this);
                            this.e.w.clear();
                            this.e.K();
                            m19 m19Var2 = this.e;
                            m19Var2.J(m19Var2.E);
                        }
                    } else if (i == uv7.e0) {
                        p4(false);
                    } else if (i != uv7.A5 && i != uv7.K5) {
                        if (i == uv7.l3) {
                            lva lvaVar2 = this.T0;
                            if (lvaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                lvaVar2.Q(20, z3);
                            }
                            W3();
                        } else if (i == uv7.k5) {
                            W3();
                        } else if (i == uv7.B3) {
                            k4(false, false);
                        } else if (i == uv7.F3) {
                            k4(false, false);
                        } else if (i == uv7.G3) {
                            k4(false, false);
                        } else if (i == uv7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                ir5 ir5Var2 = this.parentLayout;
                                if (ir5Var2 != null && ir5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == uv7.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                q4();
                                W();
                                b19 b19Var3 = this.d;
                                if (b19Var3 != null) {
                                    b19Var3.f();
                                }
                            }
                        } else if (i == uv7.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !D2()) {
                                if (this.N4 < 0) {
                                    q4();
                                    W();
                                    b19 b19Var4 = this.d;
                                    if (b19Var4 != null) {
                                        b19Var4.f();
                                    }
                                    bm.f3(new sc6(this, (byte) 21));
                                    return;
                                }
                                zy8 zy8Var5 = this.O;
                                if (zy8Var5 != null) {
                                    zy8Var5.S1(true);
                                }
                            }
                        } else if (i == uv7.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                q4();
                                W();
                                bz8 bz8Var4 = this.a;
                                if (bz8Var4 != null && bz8Var4.f0()) {
                                    this.a.post(new sc6(this, (byte) 22));
                                    return;
                                }
                                b19 b19Var5 = this.d;
                                if (b19Var5 != null) {
                                    b19Var5.f();
                                }
                            }
                        } else if (i == uv7.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                wo6 wo6Var = this.C1;
                                if (wo6Var != null && (chatParticipant = (TLRPC.ChatParticipant) wo6Var.f(longValue5)) != null) {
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
                        kz8 kz8Var4 = this.f0;
                        if (kz8Var4 != null) {
                            kz8Var4.setHasStories(Y2());
                            this.f0.setRoundRadiusForExpand((int) bm.U1(w2(), 0.0f, this.l2));
                        }
                        nz8 nz8Var4 = this.v0;
                        if (nz8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                nz8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                nz8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                R1(true);
            }
        } else if (bf2.R(oj7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new jn0((byte) 21), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        lu5 lu5Var = this.r0;
        if (lu5Var != null && lu5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        lu5 lu5Var = this.r0;
        if ((lu5Var == null || dialog != lu5Var.c) && super.dismissDialogOnPause(dialog)) {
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

    public final int e2() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return bm.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void e3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && wlc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                o40.w(ki6.a0(null, null, 2131743300, si3.s(a())), m41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            zm5.h.a();
        }
        showDialog(new s35(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void e4() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int e2 = e2();
            if (e2 > 0) {
                a = q4f.a(1.0f - (this.Q1 / e2), 0.0f, 1.0f);
            } else {
                a = q4f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(this.X5);
            }
            mz8 mz8Var = this.r;
            if (mz8Var != null) {
                mz8Var.setTextColor(this.Y5);
            }
            X3();
            if (z3) {
                uv7.e().k(uv7.w4, Boolean.TRUE);
            }
            p19 p19Var = this.d1;
            if (p19Var != null) {
                p19Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        h4();
        g4();
    }

    @Override
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final int f2(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof vnc) {
            return ((vnc) imageReceiver.t()).a.a();
        }
        return bm.p(this.f0.getImageReceiver().n());
    }

    public final void f3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new ky6(this, z, zArr, (byte) 15), new ug(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        uv7.e().k(uv7.N4, new Object[0]);
    }

    public final void f4() {
        int i;
        zy8 zy8Var = this.O;
        if (zy8Var != null && this.s6 != 0) {
            int i2 = 0;
            if (zy8Var.isAttachedToWindow()) {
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
            F3(i3, this.V5);
            F3(i3, this.q6);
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
                    if (bf2.T(this.F2)) {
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
                        z10 = bf2.w(4, this.F2);
                        if (bf2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && bf2.h(this.F2)) {
                            z11 = true;
                        }
                        if (bf2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!bf2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((bf2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && bf2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!bf2.h(chat) && (!z7 || !bf2.w(25, this.F2))) {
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
                        ay8 ay8Var = new ay8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof gg9) {
                            drawable = ((gg9) view.getParent()).b1(view, false);
                        } else {
                            drawable = null;
                        }
                        v06 K = v06.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232123, ki6.M0(2131745235, null), new by8(this, X1, (byte) 0), !z4);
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
                            i2 = 2131751261;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751234;
                        }
                        K.l(i4, ki6.M0(i2, null), new u47(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751263;
                        } else {
                            i3 = 2131745181;
                        }
                        K.l(2131232059, ki6.M0(i3, null), new il8(ay8Var, (byte) 20), z10);
                        K.l(2131232286, ki6.M0(2131752515, null), new e98(this, channelParticipant2, chatParticipant, X1, ay8Var, (byte) 9), z12);
                        K.m(2131232338, new hl8(this, chatParticipant, (byte) 20), ki6.M0(2131748776, null), z13, true);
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

    public final float g2() {
        if (this.G5.a != null) {
            return this.I5;
        }
        return 0.0f;
    }

    public final void g3(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.g3(android.view.View, float, float, boolean):void");
    }

    public final void g4() {
        float f;
        int pixel;
        if (this.V5 != null && this.q6 != null) {
            boolean z = true;
            int i = 0;
            float f2 = 0.0f;
            if (this.H5) {
                int u0 = gyb.u0(gyb.U6, this.A0);
                float g2 = g2();
                if (g2 > 0.0f) {
                    Bitmap bitmap = this.G5.a;
                    if (bitmap == null) {
                        pixel = 0;
                    } else {
                        pixel = bitmap.getPixel(bitmap.getWidth() / 2, 0);
                    }
                    u0 = hp2.f(g2, u0, pixel);
                }
                l55 l55Var = this.R5;
                if (l55Var.b != u0) {
                    l55Var.a(u0);
                    u45[] u45VarArr = {this.S5, this.T5};
                    for (int i2 = 0; i2 < 2; i2++) {
                        u45 u45Var = u45VarArr[i2];
                        if (u45Var != null) {
                            u45Var.updateColors();
                            u45Var.invalidateSelf();
                        }
                    }
                }
            }
            zy8 zy8Var = this.O;
            z = (zy8Var != null && zy8Var.getParent() == this.a && this.O.isAttachedToWindow()) ? false : false;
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

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final jm0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final cyb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        b20 b20Var = new b20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            arrayList.addAll(zy8Var.getThemeDescriptions());
        }
        arrayList.add(new kzb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.U6));
        arrayList.add(new kzb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (jzb) null, gyb.X7));
        arrayList.add(new kzb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.fi));
        arrayList.add(new kzb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.gi));
        arrayList.add(new kzb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.hi));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.r6));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.j7));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.i6));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.o6));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.p6));
        arrayList.add(new kzb(this.a, 0, new Class[]{pla.class}, new String[]{"detailTextView"}, (Drawable[]) null, (jzb) null, gyb.t6));
        int i = gyb.Bi;
        arrayList.add(new kzb(this.a, 0, new Class[]{pla.class}, new String[]{"yesButton"}, (Drawable[]) null, (jzb) null, i));
        int i2 = gyb.xi;
        arrayList.add(new kzb(this.a, 131072, new Class[]{pla.class}, new String[]{"yesButton"}, (Drawable[]) null, (jzb) null, i2));
        int i3 = gyb.zi;
        arrayList.add(new kzb(this.a, 196608, new Class[]{pla.class}, new String[]{"yesButton"}, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.a, 0, new Class[]{pla.class}, new String[]{"noButton"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.a, 131072, new Class[]{pla.class}, new String[]{"noButton"}, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.a, 196608, new Class[]{pla.class}, new String[]{"noButton"}, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.a, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.a, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.a, 0, new Class[]{elc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, gyb.h6));
        boolean z = this.o6;
        ut1 ut1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new kzb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (jzb) null, gyb.xj));
            arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (jzb) null, gyb.X5));
            return arrayList;
        }
        arrayList.add(new kzb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (jzb) null, gyb.ji));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (jzb) null, gyb.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return gyb.u0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        cyb cybVar = this.A0;
        if (cybVar != null) {
            drawable = cybVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final om h2(long j) {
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
        X3();
        return this.H;
    }

    public final void h3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, wlc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", wlc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, bf2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", bf2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, ki6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void h4() {
        if (this.simpleActionBar != null && this.a6 != null) {
            y19 y19Var = this.f6;
            if (y19Var != null) {
                float n2 = n2();
                if (y19Var.n != n2) {
                    y19Var.n = n2;
                    y19Var.b();
                }
                y19 y19Var2 = this.f6;
                float g2 = g2();
                if (y19Var2.o != g2) {
                    y19Var2.o = g2;
                    y19Var2.b();
                }
            }
            int f = hp2.f(Math.max(this.U5, this.n6), this.W5, j2(gyb.A6));
            if (this.Z5 != f) {
                this.Z5 = f;
                this.simpleActionBar.c0(f, false);
            }
            int K1 = this.b6.K1();
            if (this.h6 != K1) {
                this.h6 = K1;
                this.simpleActionBar.g0();
            }
        }
    }

    public final void i2(boolean z) {
        wo6 wo6Var;
        final int i;
        if (!this.B1 && (wo6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (wo6Var.m() != 0 && z) {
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
                    bm.g3(new dy8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void i3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new y89(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (wlc.c(this.w2)) {
                o40.w(ki6.a0(null, null, 2131743300, si3.s(this.e1)), m41.b0(this), 2131624012, 36);
            } else {
                showDialog(new s35(getParentActivity(), this.currentAccount, this.e1, null, null));
            }
        }
    }

    public final void i4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        zy8 zy8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.o6 && ((zy8Var = this.O) == null || !zy8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            lva lvaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            G3(lvaVar, z3, z);
            lva lvaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            G3(lvaVar2, z4, z);
            lva lvaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            G3(lvaVar3, z5, z);
            zy8 zy8Var2 = this.O;
            if (zy8Var2 != null && zy8Var2.J != null && zy8Var2.h0(zy8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            lva lvaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            G3(lvaVar4, z2, z7);
            zy8 zy8Var3 = this.O;
            if (zy8Var3 != null) {
                boolean z10 = this.o6;
                if (z && !z6) {
                    z8 = true;
                }
                if (zy8Var3.v2 != z10) {
                    zy8Var3.v2 = z10;
                    zy8Var3.C(z, z8);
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
        int u0;
        if (!this.q2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                u0 = gyb.u0(gyb.q8, this.A0);
            } else if (!this.L5 || g2() <= 0.5f) {
                if (!this.o6 && this.U5 <= 0.5f) {
                    dj7 dj7Var = this.F6;
                    if (dj7Var != null) {
                        u0 = dj7Var.d(gyb.I.o());
                    } else {
                        u0 = gyb.u0(gyb.m8, this.A0);
                    }
                } else {
                    u0 = gyb.u0(gyb.X5, this.A0);
                }
            } else {
                return false;
            }
            if (hp2.h(u0) > 0.699999988079071d) {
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
    public final p55 j() {
        return getBaseSimpleGlass().e();
    }

    public final int j2(int i) {
        int i2;
        int u0 = gyb.u0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i != gyb.A6 && i != gyb.d5 && i != gyb.h6 && i != gyb.i6 && i != gyb.j6 && i != gyb.k6 && i != gyb.l6 && i != gyb.m6 && i != gyb.n6 && i != gyb.o6 && i != gyb.p6 && i != gyb.R8 && i != gyb.D6 && i != gyb.p8 && i != gyb.P6 && i != gyb.oi && i != gyb.Rc && i != gyb.Rl && i != gyb.ti && i != gyb.ri && i != gyb.o7 && i != gyb.n7 && i != gyb.q7 && i != gyb.Ql) {
                i2 = -922746881;
                if (i != gyb.i9 && i != gyb.j9 && i != gyb.g9 && i != gyb.r7) {
                    if (i != gyb.di && i != gyb.Wd && i != gyb.Di) {
                        if (i != gyb.we && i != gyb.E6) {
                            if (i == gyb.G6) {
                                i2 = 1090519039;
                            } else if (i == gyb.W6) {
                                i2 = 452984831;
                            } else if (i == gyb.si) {
                                i2 = 352321535;
                            } else if (i == gyb.Y6) {
                                i2 = 268435455;
                            } else if (i == gyb.ni) {
                                i2 = -1275068417;
                            } else if (i == gyb.f8) {
                                i2 = -4655688;
                            } else if (i == gyb.j7) {
                                i2 = -18248;
                            } else if (i != gyb.F6 && i != gyb.C6) {
                                if (i != gyb.s6 && i != gyb.t6 && i != gyb.u6 && i != gyb.v6 && i != gyb.w6 && i != gyb.x6 && i != gyb.y6 && i != gyb.z6 && i != gyb.B6 && i != gyb.g6 && i != gyb.j5 && i != gyb.k5 && i != gyb.l5 && i != gyb.a9 && i != gyb.k9 && i != gyb.Z6) {
                                    if (i == gyb.X6) {
                                        i2 = 620756991;
                                    } else if (i != gyb.c6 && i != gyb.d6) {
                                        if (i != gyb.A8 && i != gyb.ui) {
                                            if (i == gyb.U5) {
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
            return hp2.f(f, u0, i2);
        }
        return u0;
    }

    public final void j3() {
        boolean z;
        gb9 gb9Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = oj7.s1(this.currentAccount).X1(Long.valueOf(ilc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = ilc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    lu5 lu5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lu5Var.n(z, new sc6(this, (byte) 25), new bj8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    yx8 yx8Var = this.a0;
                    if (yx8Var != null) {
                        vx8 i = yx8.i(14, yx8Var.a);
                        if (i != null && (gb9Var = i.k) != null) {
                            gb9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    avb avbVar = this.N2;
                    if (avbVar != null) {
                        avbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            m3();
            return;
        }
        n3();
    }

    public final void j4() {
        TLRPC.User X1;
        boolean z;
        int i;
        int i2;
        if (this.s1 && this.X0 != null && this.W0 != null && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
            int i3 = 0;
            if (wlc.p(X1) != null) {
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
                i2 = 2131746262;
            } else {
                i2 = 2131746261;
            }
            c8Var2.setText(ki6.M0(i2, null));
            c8 c8Var3 = this.W0;
            if (wlc.p(X1) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final om k2(TLRPC.EmojiStatus emojiStatus, boolean z) {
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
                this.G.g(s2(), z);
                this.G.m(false, z);
            } else {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(s2(), z);
                this.G.m(false, z);
            } else {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            }
        } else {
            this.G.g(s2(), z);
            this.G.m(false, z);
        }
        X3();
        return this.G;
    }

    public final void k3() {
        Bundle j = zu2.j("addToGroup", true);
        j.putLong("chatId", this.F2.id);
        ej5 ej5Var = new ej5(j);
        TLRPC.ChatFull chatFull = this.v2;
        ej5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            wo6 wo6Var = new wo6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                wo6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ej5Var.K = wo6Var;
        }
        ej5Var.y = new zx8(this, (byte) 9);
        presentFragment(ej5Var);
    }

    public final void k4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                n4(false);
            }
            q4();
        } else if (!z2 && this.a.isInLayout()) {
            bz8 bz8Var = this.a;
            if (!bz8Var.H) {
                return;
            }
            bz8Var.post(new kc8((byte) 2, this, z));
        } else {
            o09 o09Var = new o09(this);
            o09Var.a = this.O2;
            o09Var.e(o09Var.b);
            ArrayList arrayList = o09Var.d;
            arrayList.clear();
            ArrayList arrayList2 = o09Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            o09Var.f = this.x4;
            o09Var.g = this.y4;
            if (z) {
                n4(false);
            }
            u3();
            q4();
            o09Var.e(o09Var.c);
            try {
                t68.a(o09Var, true).c(this.d);
            } catch (Exception e) {
                cg4.g(e, true);
                this.d.f();
            }
            int i = this.J6;
            if (i >= 0) {
                this.c.g1(i, this.K6 - this.a.getPaddingTop());
            }
            bm.Y3(this.a);
        }
    }

    public final void l2(float[] fArr) {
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

    public final void l3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l3(boolean):void");
    }

    public final void l4() {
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
                this.c0.f(bm.M(74.0f) + this.a.getMeasuredWidth(), e2() - bm.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + bm.M(74.0f);
            float min = Math.min(e2(), M - f);
            this.c0.f(M - min, min - bm.M(74.0f));
        }
    }

    public final int m2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void m3() {
        TLRPC.User X1;
        if (this.e1 != 0 && !c2() && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && !(X1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.e1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!bm.R1() && z) {
                    uv7 notificationCenter = getNotificationCenter();
                    int i = uv7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                gw1 gw1Var = new gw1(bundle);
                sy6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                gw1Var.da = document;
                gw1Var.ea = false;
                presentFragment(gw1Var, z);
                if (bm.R1() && !this.J0) {
                    finishFragment();
                }
            }
        }
    }

    public final void m4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.m4(boolean):void");
    }

    public final float n2() {
        return (1.0f - g2()) * Math.max(this.U5, this.n6);
    }

    public final void n3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.v2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new gw1(bundle));
            }
        }
    }

    public final void n4(boolean z) {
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
                i2 = jo4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = jo4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new ap1(arrayList, (byte) 1))));
        } catch (Exception e) {
            cg4.g(e, true);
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

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.J1 == 0) {
            return true;
        }
        return false;
    }

    public final int o2() {
        return e2() + p2();
    }

    public final void o3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                e09 e09Var = new e09(3, (byte) 0);
                e09Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                e09Var.V0 = false;
                e09Var.H0(new db7(ilc.t0, tL_message, false, false));
                presentFragment(e09Var);
                return;
            }
            boolean z2 = o21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final void o4() {
        CharSequence charSequence;
        mz8 mz8Var = this.r;
        if (mz8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (mz8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                Z2(false);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zy8 zy8Var;
        oqa oqaVar;
        if (super.onBackPressed(z)) {
            zy8 zy8Var2 = this.O;
            if (zy8Var2 != null && (oqaVar = zy8Var2.L0) != null && oqaVar.p0) {
                if (z) {
                    Q3();
                    return false;
                }
            } else if (zy8Var2 != null && zy8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = ki6.M0(2131745918, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = ki6.M0(2131745919, null);
                            alertDialog$Builder.j(ki6.M0(2131751365, null), new zx8(this, (byte) 7));
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                izb.X(textView, gyb.k7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (zy8Var = this.O) != null && zy8Var.F1) {
                if (z) {
                    zy8Var.F(true);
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
        y4();
        this.N6 = true;
        T1();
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
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            zy8Var.onConfigurationChanged(configuration);
        }
        z2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - o2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        bz8 bz8Var = this.a;
        if (bz8Var != null) {
            bz8Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            zy8Var.P0();
        }
        lsa lsaVar = this.R;
        if (lsaVar != null) {
            lsaVar.b(this);
        }
        lsa lsaVar2 = this.R;
        if (lsaVar2 != null) {
            lsaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.s);
        getNotificationCenter().n(this, uv7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, uv7.v5);
        getNotificationCenter().n(this, uv7.F1);
        getNotificationCenter().n(this, uv7.e0);
        getNotificationCenter().n(this, uv7.A5);
        getNotificationCenter().n(this, uv7.K5);
        getNotificationCenter().n(this, uv7.l3);
        getNotificationCenter().n(this, uv7.k5);
        getNotificationCenter().n(this, uv7.B3);
        getNotificationCenter().n(this, uv7.F3);
        getNotificationCenter().n(this, uv7.G3);
        getNotificationCenter().n(this, uv7.A1);
        getNotificationCenter().n(this, uv7.i3);
        getNotificationCenter().n(this, uv7.J3);
        getNotificationCenter().n(this, uv7.Z3);
        getNotificationCenter().n(this, uv7.a4);
        uv7.e().n(this, uv7.n4);
        lz8 lz8Var = this.o0;
        if (lz8Var != null) {
            lz8Var.K();
        }
        e29 e29Var = this.n0;
        if (e29Var != null) {
            e29Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, uv7.u1);
            getNotificationCenter().n(this, uv7.N);
            getNotificationCenter().n(this, uv7.c0);
            getNotificationCenter().n(this, uv7.a0);
            getNotificationCenter().n(this, uv7.i0);
            getNotificationCenter().n(this, uv7.F0);
            getNotificationCenter().n(this, uv7.G0);
            getNotificationCenter().n(this, uv7.m0);
            uv7.e().n(this, uv7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            uv7.e().n(this, uv7.G5);
            getNotificationCenter().n(this, uv7.s3);
            getNotificationCenter().n(this, uv7.V);
            getNotificationCenter().n(this, uv7.i1);
            getNotificationCenter().n(this, uv7.x2);
            getNotificationCenter().n(this, uv7.d1);
        }
        kz8 kz8Var = this.f0;
        if (kz8Var != null) {
            kz8Var.setImageDrawable(null);
        }
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.c();
        }
        qz8 qz8Var = this.Z4;
        if (qz8Var != null) {
            qz8Var.c();
        }
        s19 s19Var = this.z2;
        if (s19Var != null && this.y2) {
            s19Var.b(true);
            this.z2 = null;
        }
        v71 v71Var = this.D5;
        if (v71Var != null) {
            this.D5 = null;
            bm.f3(v71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        zqa zqaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.i();
        }
        d64 d64Var = this.Y1;
        if (d64Var != null) {
            d64Var.g();
        }
        zy8 zy8Var = this.O;
        if (zy8Var != null && (zqaVar = zy8Var.W) != null) {
            zqaVar.e = false;
            if (zqaVar.c != null) {
                zqaVar.a.onPause();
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
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.j(i, strArr, iArr);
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
                    ze2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    lvc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                lvc.h(getParentActivity(), null, i);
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
            lvc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        lvc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        sz8 sz8Var;
        super.onResume();
        zy8 zy8Var = this.O;
        if (zy8Var != null) {
            zy8Var.e1 = true;
            yqa yqaVar = zy8Var.K;
            if (yqaVar != null) {
                yqaVar.f();
            }
            gsa gsaVar = zy8Var.N;
            if (gsaVar != null) {
                gsaVar.f();
            }
            hsa hsaVar = zy8Var.M;
            if (hsaVar != null) {
                hsaVar.X(false);
            }
            for (int i = 0; i < zy8Var.n0.length; i++) {
                zy8Var.P(i);
            }
            zqa zqaVar = zy8Var.W;
            if (zqaVar != null) {
                zqaVar.e = true;
                if (zqaVar.c != null) {
                    zqaVar.a.onResume();
                }
            }
        }
        z2();
        b19 b19Var = this.d;
        if (b19Var != null) {
            this.X4 = true;
            b19Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (sz8Var = this.U) != null && sz8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.k();
            setParentActivityTitle(ki6.M0(2131745129, null));
        }
        p4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            setParentActivityTitle(ut1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= o2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            z3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = o2();
            this.p2 = false;
            this.c.g1(0, o2() - this.a.getPaddingTop());
        }
        d64 d64Var = this.Y1;
        if (d64Var != null) {
            d64Var.a();
        }
        j4();
        Z2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(gyb.u0(gyb.c6, this.A0));
            R3();
            u4();
            H1();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        eva evaVar;
        if (z && (evaVar = this.simpleActionBar) != null) {
            evaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        h5b h5bVar = this.T;
                        if (h5bVar != null) {
                            h5bVar.setParentExpanded(0.0f);
                        }
                        yx8 yx8Var = this.a0;
                        if (yx8Var != null) {
                            yx8Var.setParentExpanded(0.0f);
                        }
                        B3(0.0f);
                        b49 b49Var = this.c0;
                        if (b49Var != null) {
                            b49Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    M1();
                    if (this.I1) {
                        R1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            sz8 sz8Var = this.U;
            if (sz8Var != null && sz8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        O1();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sz8 sz8Var = this.U;
        if (sz8Var != null && sz8Var.getVisibility() == 0) {
            sz8 sz8Var2 = this.U;
            if (z) {
                sz8Var2.setAlpha(1.0f - f);
            } else {
                sz8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        n19 n19Var;
        ImageView imageView;
        yx8 yx8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (yx8Var = this.a0) != null) {
            ArrayList arrayList = yx8Var.a;
            if (yx8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    vx8 vx8Var = (vx8) arrayList.get(i);
                    gb9 gb9Var = vx8Var.k;
                    if (gb9Var != null) {
                        if (vx8Var.a == 15) {
                            gb9Var.I(14);
                        } else {
                            gb9Var.I(0);
                        }
                        vx8Var.k.start();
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
                    yx8 yx8Var2 = this.a0;
                    if (yx8Var2 != null) {
                        this.w6[3] = yx8Var2.getAlpha();
                    }
                    o39 o39Var = this.w0;
                    if (o39Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = o39Var.h;
                        fArr2[5] = o39Var.n;
                    }
                    if (this.Y6 != null) {
                        this.w6[6] = n19Var.getAlpha();
                    }
                    this.w6[7] = this.f.getScaleX();
                    this.w6[8] = this.f.getTranslationY();
                    this.w6[9] = this.r.getTranslationY();
                    this.w6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.w6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.w6[13] = this.r.getTranslationX();
                    xm5 xm5Var = this.a7;
                    if (xm5Var != null) {
                        xm5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{uv7.r, uv7.s, uv7.Y, uv7.Z, uv7.G0, uv7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{uv7.r, uv7.s, uv7.Y, uv7.Z, uv7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        O1();
    }

    public final int p2() {
        if (e2() == 0) {
            return bm.M(168.0f);
        }
        return bm.M(152.0f);
    }

    public final void p3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        wz8 wz8Var = new wz8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        wz8Var.Y0 = new yz8(this, i, chatParticipant, z, zArr);
        presentFragment(wz8Var);
    }

    public final void p4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.p4(boolean):void");
    }

    public final float q2(float f, float f2) {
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
        h5b h5bVar = this.T;
        if (h5bVar != null) {
            f4 = h5bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (v2() + this.u5) * l) + jo4.z(1.0f, l, f2 * f4, f);
    }

    public final void q3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof gw1) {
                    finishFragment();
                    ((gw1) eVar).a0.K1(null, str, false, false);
                }
            }
        } else {
            om3 om3Var = new om3(null);
            om3Var.p2 = str;
            presentFragment(om3Var);
        }
    }

    public final void q4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.q4():void");
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        long j = ((bm7) arrayList.get(0)).a;
        Bundle j2 = zu2.j("scrollToTopOnResume", true);
        if (si3.B(j)) {
            j2.putInt("enc_id", (int) (4294967295L & j));
        } else if (si3.D(j)) {
            j2.putLong("user_id", j);
        } else if (si3.y(j)) {
            j2.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(j2, om3Var, null, null)) {
            return false;
        }
        uv7 notificationCenter = getNotificationCenter();
        int i3 = uv7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new gw1(j2), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(rga.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            tga.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float r2(float f) {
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
        return jo4.z(1.0f, l, f3, f);
    }

    public final boolean r3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.r3(float, float, int, android.view.View):boolean");
    }

    public final void r4(boolean z) {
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
        gg9 gg9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        gg9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        o39 o39Var = this.w0;
        if (o39Var != null) {
            o39Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.Y.setVisibility(i);
        nz8 nz8Var = this.v0;
        if (nz8Var != null) {
            nz8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        lva lvaVar = this.T0;
        if (lvaVar != null) {
            lvaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        nz8 nz8Var2 = this.v0;
        if (nz8Var2 != null) {
            nz8Var2.setAlpha(1.0f);
        }
        o39 o39Var2 = this.w0;
        if (o39Var2 != null) {
            o39Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        mz8 mz8Var = this.r;
        if (this.o6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        mz8Var.setAlpha(f);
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
    public final void restoreSelfArgs(Bundle bundle) {
        lu5 lu5Var = this.r0;
        if (lu5Var != null) {
            lu5Var.f = bundle.getString("path");
        }
    }

    public final z63 s2() {
        z63 z63Var = this.K;
        if (z63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232317).mutate();
            this.E = mutate;
            mutate.setColorFilter(gyb.u0(gyb.ii, this.A0), PorterDuff.Mode.MULTIPLY);
            z63 z63Var2 = new z63(this.E, getParentActivity().getDrawable(2131232320).mutate());
            this.K = z63Var2;
            return z63Var2;
        }
        return z63Var;
    }

    public final void s3() {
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
        t3(J1(), currentActionBarHeight + i);
    }

    public final void s4() {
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
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        lu5 lu5Var = this.r0;
        if (lu5Var != null && (str = lu5Var.f) != null) {
            bundle.putString("path", str);
        }
    }

    public void setAvatarAnimationProgress(float f) {
        int u0;
        int u02;
        int u03;
        int i;
        this.l2 = f;
        this.T1 = f;
        O1();
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(bm.U1(u2(bm.M(2.0f), 2, this.actionBar.getBackButton()), bm.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            yx8 yx8Var = this.a0;
            if (yx8Var != null) {
                yx8Var.setParentExpanded(f);
            }
            B3(f);
            b49 b49Var = this.c0;
            if (b49Var != null) {
                b49Var.setParentExpanded(f);
            }
            h5b h5bVar = this.T;
            if (h5bVar != null) {
                h5bVar.setParentExpanded(f);
            }
            S3();
            l4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(bm.M(48.0f) - (bm.M(48.0f) * f));
        if (this.J1 != 2 || (u0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            cyb cybVar = this.A0;
            int[][] iArr = ad0.L;
            u0 = gyb.u0(gyb.U6, cybVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = gyb.u0(gyb.m8, this.A0);
        }
        this.d1.setBackgroundColor(hp2.f(f, hp2.o(i2, 0), u0));
        d3c d3cVar = this.m0;
        int f2 = hp2.f(f, i2, u0);
        d3cVar.k = true;
        d3cVar.b.setColor(f2);
        int i3 = -1;
        if (this.F6 != null) {
            u02 = -1;
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            cyb cybVar2 = this.A0;
            int[][] iArr2 = ad0.L;
            u02 = gyb.u0(gyb.a8, cybVar2);
        }
        this.actionBar.L(hp2.f(this.T1, gyb.u0(gyb.p8, this.A0), u02), false);
        if (this.F6 == null) {
            i3 = gyb.u0(gyb.ei, this.A0);
        }
        int u04 = gyb.u0(gyb.u8, this.A0);
        ut1 ut1Var = this.f;
        if (ut1Var != null && this.J1 != 2) {
            ut1Var.setTextColor(hp2.f(f, u04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            u03 = gyb.u0(gyb.ki, this.A0);
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            cyb cybVar3 = this.A0;
            int[][] iArr3 = ad0.L;
            u03 = gyb.u0(gyb.b8, cybVar3);
        }
        if (zArr[0]) {
            i = gyb.ja;
        } else {
            i = gyb.v8;
        }
        int u05 = gyb.u0(i, this.A0);
        mz8 mz8Var = this.r;
        if (mz8Var != null && this.J1 != 2) {
            mz8Var.setTextColor(hp2.f(f, u05, G1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        cyb cybVar4 = this.A0;
        int[][] iArr4 = ad0.L;
        int u06 = gyb.u0(gyb.j8[ad0.d(j)], cybVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = ad0.c(j2);
        if (u06 != c) {
            this.q0.g(hp2.f(f, c, u06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(hp2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Z2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        v09 v09Var = this.B6;
        if (v09Var != null) {
            v09Var.invalidate();
        }
        if (a() > 0) {
            kz8 kz8Var = this.f0;
            if (kz8Var != null) {
                kz8Var.setProgressToStoriesInsets(this.T1);
            }
            nz8 nz8Var = this.v0;
            if (nz8Var != null) {
                nz8Var.setProgressToStoriesInsets(this.T1);
            }
            o39 o39Var = this.w0;
            if (o39Var != null) {
                o39Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(ir5 ir5Var) {
        super.setParentLayout(ir5Var);
        d64 d64Var = this.Y1;
        if (d64Var != null) {
            d64Var.g();
            this.Y1 = null;
        }
        if (ir5Var != null && ir5Var.getParentActivity() != null) {
            this.Y1 = new d64(ir5Var.getParentActivity().getWindow(), new zx8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t() {
        return this.A6;
    }

    public final float t2(int i) {
        View subtitleTextView;
        yva yvaVar;
        r02 r02Var = this.m5;
        if (r02Var != null && !(r02Var instanceof gw1) && r02Var.q() != null) {
            aa2 q = this.m5.q();
            if (i == 0) {
                subtitleTextView = q.getTitleTextView();
                yvaVar = this.f;
            } else {
                subtitleTextView = q.getSubtitleTextView();
                yvaVar = this.r;
            }
            float textSize = yvaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof yva) && textSize > 0.0f) {
                return ((yva) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void t3(float f, float f2) {
        float U1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - o2()) / ((this.a.getMeasuredWidth() - f2) - p2())));
        if (this.Q1 < o2() && max < 0.33f) {
            U1 = o40.A(f, 72.0f, 24.0f, 42.0f);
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
        float O = ((bm.O(8.0f) + (bm.M(42.0f) * U1)) * f) + ((float) Math.floor(translationY + (ss9.u(f, 1.0f, currentActionBarHeight, i) - (bm.p * 21.0f))));
        this.f2 = (bm.M(7.0f) * f) + bm.M(1.3f) + O;
        this.h2 = (((float) Math.floor(bm.p * 11.0f)) * f) + O + bm.M(24.0f);
    }

    public final void t4(boolean z) {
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
            nz8 nz8Var = this.v0;
            boolean z3 = false;
            if (nz8Var != null) {
                float y = ds1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - nz8Var.g0) <= 0.1f && Math.abs(menuPillLeft - nz8Var.h0) <= 0.1f && Math.abs(y - nz8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                nz8Var.g0 = right;
                nz8Var.h0 = menuPillLeft;
                if (z) {
                    nz8Var.n0.e(true, menuPillLeft);
                }
                nz8Var.i0 = y;
                if (z2) {
                    nz8Var.invalidate();
                }
            }
            o39 o39Var = this.w0;
            if (o39Var != null) {
                float y2 = ds1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int p2 = p2();
                if (Math.abs(right - o39Var.w) > 0.1f || Math.abs(menuPillLeft - o39Var.x) > 0.1f || Math.abs(y2 - o39Var.y) > 0.1f) {
                    z3 = true;
                }
                o39Var.w = right;
                o39Var.x = menuPillLeft;
                if (z) {
                    o39Var.G.e(true, menuPillLeft);
                }
                o39Var.y = y2;
                o39Var.F = p2 + y2;
                if (z3) {
                    o39Var.invalidate();
                }
            }
        }
    }

    public final float u2(float f, int i, View view) {
        View D;
        float left;
        int paddingLeft;
        r02 r02Var = this.m5;
        if (r02Var != null && !(r02Var instanceof gw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            aa2 q = this.m5.q();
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
                om3 om3Var = this.l5;
                if (om3Var != null && om3Var.getFragmentView() != null) {
                    D = this.l5.getFragmentView();
                } else {
                    D = this.m5.D();
                }
                RectF rectF = this.D6;
                if (ktc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (ktc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void u3() {
        bz8 bz8Var = this.a;
        if (bz8Var != null && this.c != null && bz8Var.getChildCount() > 0 && !this.L6) {
            View view = null;
            int i = Integer.MAX_VALUE;
            int i2 = -1;
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                int T = RecyclerView.T(this.a.getChildAt(i3));
                View childAt = this.a.getChildAt(i3);
                if (T != -1 && childAt.getTop() < i) {
                    i = childAt.getTop();
                    i2 = T;
                    view = childAt;
                }
            }
            if (view != null) {
                this.J6 = i2;
                int top = view.getTop();
                this.K6 = top;
                if (this.J6 == 0 && !this.p2 && top > o2()) {
                    this.K6 = o2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void u4() {
        try {
            sz8 sz8Var = this.U;
            if (sz8Var != null && (sz8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(hp2.o(gyb.u0(gyb.X5, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int T0 = bm.T0(f, 1.0f, gyb.u0(gyb.ii, this.A0), gyb.u0(gyb.xj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int j2 = j2(gyb.P6);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (j2 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(j2, mode2));
                }
                iArr[3] = j2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int j22 = j2(gyb.p8);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (j22 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(j22, mode3));
                }
                iArr[4] = j22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int u0 = gyb.u0(gyb.z8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u0 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u0, mode4));
                }
                iArr[5] = u0;
            }
            ip2 ip2Var = this.q7;
            if (ip2Var != null) {
                ip2Var.y = gyb.u0(gyb.fk, this.A0);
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
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    public final float v2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * bm.M(22.0f);
        }
        return 0.0f;
    }

    public final void v3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                sb6 sb6Var = new sb6(getParentActivity(), 2, 0.6f);
                sb6Var.a = this.N4;
                sb6Var.p = -this.a.getPaddingTop();
                this.c.v0(sb6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void v4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && bf2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        bm.W3(this.Y0, z, 0.8f, true, this.r5);
    }

    @Override
    public final void w() {
        this.a.D0(0);
    }

    public final int w2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (Y2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return bm.M(f);
        }
        return bm.M(50.0f);
    }

    public final ValueAnimator w3(final boolean z) {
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
        o39 o39Var = this.w0;
        if (o39Var != null) {
            o39Var.setActive(!z);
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
        Z2(true);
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
        lva lvaVar = this.T0;
        if (lvaVar != null) {
            lvaVar.setVisibility(i);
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
                ProfileActivity.this.T2(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new d09(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            u3();
            bm.X2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(f73.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void w4(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        float f;
        TLRPC.ChatFull chatFull;
        float f2 = 0.2f;
        int i3 = (J1() > 0.2f ? 1 : (J1() == 0.2f ? 0 : -1));
        int i4 = 0;
        if (i3 > 0 && !this.X1 && (this.r0 == null || this.P2 == -1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u6 = z2;
        P1();
        jb9 jb9Var = this.s;
        if (jb9Var != null && jb9Var.getVisibility() != 8) {
            jb9 jb9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            jb9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - bm.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (bf2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    jb9 jb9Var3 = this.s;
                    if (z3) {
                        jb9Var3.setTag(null);
                    } else {
                        jb9Var3.setTag(0);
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
                        this.w.addListener(new pz8(this, (byte) 3));
                        this.w.start();
                    } else {
                        jb9 jb9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        jb9Var4.setScaleX(f);
                        jb9 jb9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        jb9Var5.setScaleY(f2);
                        jb9 jb9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        jb9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        nz8 nz8Var = this.v0;
        if (nz8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - bm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            nz8Var.j0 = measuredWidth;
            nz8Var.l0 = z3;
            nz8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            nz8Var.invalidate();
        }
        o39 o39Var = this.w0;
        if (o39Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = bm.m;
            }
            o39Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final z63 x2() {
        int i;
        float f;
        z63 z63Var = this.J;
        if (z63Var == null) {
            this.y = gyb.O1.getConstantState().newDrawable().mutate();
            this.I = gyb.P1.getConstantState().newDrawable().mutate();
            dj7 dj7Var = this.F6;
            if (dj7Var != null) {
                boolean o = dj7Var.o(gyb.I.o());
                dj7 dj7Var2 = this.F6;
                if (o) {
                    i = dj7Var2.k();
                } else {
                    i = dj7Var2.i();
                }
                if (gyb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = gyb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int T0 = bm.T0(this.n6, 1.0f, a, gyb.u0(gyb.xj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(T0, mode);
                this.I.setColorFilter(bm.T0(this.n6, 1.0f, -1, gyb.u0(gyb.X5, this.A0)), mode);
            }
            z63 z63Var2 = new z63(new lp2(this.y, this.I), getParentActivity().getDrawable(2131232828));
            this.J = z63Var2;
            return z63Var2;
        }
        return z63Var;
    }

    public final void x4() {
        opa opaVar;
        oqa oqaVar;
        id6 id6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.G6.clear();
        p19 p19Var = this.d1;
        if (p19Var != null) {
            p19Var.a(this.F6, true);
        }
        mz8 mz8Var = this.r;
        if (mz8Var != null) {
            if (mz8Var.getTag() instanceof Integer) {
                u06 = gyb.u0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                u06 = gyb.u0(gyb.v8, this.A0);
            }
            this.r.setTextColor(hp2.f(this.l2, G1(u06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        n19 n19Var = this.Y6;
        float f = -0.1f;
        if (n19Var != null) {
            n19Var.a(hp2.f(this.l2, gyb.p1(0.5f, gyb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.F6 != null) {
                u04 = -1;
            } else {
                u04 = gyb.u0(gyb.p8, this.A0);
            }
            aVar.L(hp2.f(this.n6, u04, gyb.u0(gyb.s8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            dj7 dj7Var = this.F6;
            if (dj7Var != null) {
                u05 = 1090519039;
            } else if (dj7Var != null) {
                u05 = 553648127;
            } else {
                u05 = gyb.u0(gyb.Z7, this.A0);
            }
            aVar2.K(hp2.f(this.n6, u05, gyb.u0(gyb.t8, this.A0)), false);
        }
        if (this.y != null) {
            dj7 dj7Var2 = this.F6;
            if (dj7Var2 != null) {
                int g = dj7Var2.g();
                boolean o = this.F6.o(gyb.I.o());
                dj7 dj7Var3 = this.F6;
                if (o) {
                    i = dj7Var3.k();
                } else {
                    i = dj7Var3.i();
                }
                int f2 = hp2.f(0.4f, g, i);
                if (!gyb.I.o()) {
                    f = -0.08f;
                }
                u03 = gyb.a(0.1f, f, f2);
            } else {
                u03 = gyb.u0(gyb.ii, this.A0);
            }
            this.y.setColorFilter(bm.T0(this.n6, 1.0f, u03, gyb.u0(gyb.xj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.F6 != null) {
                u02 = -1;
            } else {
                u02 = gyb.u0(gyb.ji, this.A0);
            }
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, u02, gyb.u0(gyb.X5, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            if (this.F6 != null) {
                u0 = -1;
            } else {
                u0 = gyb.u0(gyb.ei, this.A0);
            }
            ut1Var.setTextColor(hp2.f(this.l2, hp2.f(this.n6, u0, gyb.u0(gyb.xj, this.A0)), -1));
        }
        j80 j80Var = this.a1;
        if (j80Var != null && (id6Var = (id6) j80Var.e) != null) {
            id6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.F6 == null) {
                i2 = hp2.f(this.T1, gyb.u0(gyb.ad, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        b49 b49Var = this.c0;
        if (b49Var != null) {
            b49Var.setColor(this.F6);
        }
        bm.e0(this.a, new ey8(this, (byte) 2));
        zy8 zy8Var = this.O;
        if (zy8Var != null && (oqaVar = zy8Var.L0) != null) {
            oqaVar.updateColors();
        }
        zy8 zy8Var2 = this.O;
        if (zy8Var2 != null && (opaVar = zy8Var2.b0) != null) {
            opaVar.p();
        }
        y4();
        X3();
        nz8 nz8Var = this.v0;
        if (nz8Var != null) {
            nz8Var.f(true, true);
        }
        o39 o39Var = this.w0;
        if (o39Var != null) {
            o39Var.c();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final boolean y2() {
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

    public final void y3() {
        yx8 yx8Var = this.a0;
        if (yx8Var != null) {
            if (this.s1) {
                yx8Var.F = (byte) 6;
            } else if (this.q1) {
                yx8Var.F = (byte) 5;
            } else if (this.s2) {
                yx8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                yx8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (bf2.T(M0)) {
                    boolean n0 = bf2.n0(M0);
                    yx8 yx8Var2 = this.a0;
                    if (n0) {
                        yx8Var2.F = (byte) 3;
                        return;
                    } else if (bf2.c0(M0)) {
                        yx8Var2.F = (byte) 4;
                        return;
                    } else {
                        yx8Var2.F = (byte) 1;
                        return;
                    }
                }
                this.a0.F = (byte) 3;
            }
        }
    }

    public final void y4() {
        if (this.s != null) {
            try {
                int u0 = gyb.u0(gyb.gi, this.A0);
                int u02 = gyb.u0(gyb.hi, this.A0);
                int u03 = gyb.u0(gyb.fi, this.A0);
                if (this.F6 != null && gyb.c1(u0)) {
                    u0 = gyb.a(0.05f, -0.04f, this.F6.c(false));
                    dj7 dj7Var = this.F6;
                    if (dj7Var != null) {
                        int d = dj7Var.d(gyb.I.o());
                        u02 = gyb.z(gyb.I.o(), gyb.u0(gyb.p6, this.A0), d, u02, d);
                    }
                    u03 = -1;
                }
                jb9 jb9Var = this.O6;
                jb9 jb9Var2 = this.s;
                int[] iArr = this.P6;
                if (jb9Var != jb9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.O6 = jb9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    lp2 lp2Var = new lp2(mutate, gyb.f0(bm.M(56.0f), u0, u02), 0, 0);
                    int M = bm.M(56.0f);
                    int M2 = bm.M(56.0f);
                    lp2Var.e = M;
                    lp2Var.f = M2;
                    this.s.setBackground(lp2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void z2() {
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

    public final void z3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.z3(float):void");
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
