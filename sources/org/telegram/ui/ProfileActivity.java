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
import android.widget.EditText;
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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements nu7, ul3, xqa, kt5, spa, ap6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = am.M(16.0f);
    public ewb A0;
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
    public oz8 B6;
    public vs5 C0;
    public vn6 C1;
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
    public ai7 F6;
    public nm G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final i09 G5;
    public final SparseIntArray G6;
    public nm H;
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
    public l63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public l63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public m1a L;
    public boolean L0;
    public boolean L1;
    public vs5 L2;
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
    public vz8 N;
    public boolean N0;
    public boolean N1;
    public btb N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public sx8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final ez8 O5;
    public ca9 O6;
    public gbb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public xta Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final ky8 Q5;
    public float Q6;
    public wqa R;
    public xta R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final s45 R5;
    public CharSequence R6;
    public boolean S;
    public xta S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public e45 S5;
    public CharSequence S6;
    public p3b T;
    public xta T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public e45 T5;
    public boolean T6;
    public ly8 U;
    public xta U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public z99 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public z99 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public xl5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public u76 Y;
    public ImageView Y0;
    public m54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public f09 Y6;
    public f6a Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public jy8 Z4;
    public int Z5;
    public n09 Z6;
    public ux8 a;
    public sw8 a0;
    public i80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public xm0 a6;
    public xl5 a7;
    public ye9 b;
    public gi7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final tf8 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public wx8 c;
    public s29 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final my8 c6;
    public Boolean c7;
    public uz8 d;
    public j09 d0;
    public h09 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public xm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public e09 e;
    public xn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public dz8[] e6;
    public int e7;
    public ut1 f;
    public dy8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public q09 f6;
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
    public final on0 j6;
    public final r45 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public oy8 k6;
    public final tm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public am3 l5;
    public AnimatorSet l6;
    public nh0 l7;
    public a1c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public r02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public w09 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public ey8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public mz8 o5;
    public boolean o6;
    public Drawable o7;
    public wz8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final hy8 p5;
    public final hy8 p6;
    public Drawable p7;
    public zc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final qy8 q5;
    public View q6;
    public wo2 q7;
    public fy8 r;
    public lt5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public ca9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public bz8 s5;
    public int s6;
    public a1c t0;
    public boolean t1;
    public cs0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public j29 u0;
    public int u1;
    public dq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public gy8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final iy8 v6;
    public AnimatorSet w;
    public f29 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public t09 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final by8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public k09 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, wqa wqaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new by8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new vn6();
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
        this.p5 = new hy8(this, (byte) 0);
        this.q5 = new qy8(this);
        this.G5 = new i09();
        this.H5 = uma.n;
        this.N5 = new Paint();
        this.O5 = new ez8(this);
        this.Q5 = new ky8(this);
        this.R5 = new s45();
        this.b6 = new tf8(this, (byte) 5);
        this.c6 = new my8(this);
        this.i6 = 1.0f;
        this.j6 = new on0(0, new tw8(this, (byte) 8), r63.h, 380L, true);
        this.p6 = new hy8(this, (byte) 1);
        this.v6 = new iy8(this, (byte) 2);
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
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.k7 = tm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = wqaVar;
        tm0Var.g = new lg9(0, false);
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

    public static void G3(xta xtaVar, boolean z, boolean z2) {
        int i;
        if (zr8.A(xtaVar)) {
            xtaVar.Y(z, z2);
        } else if (xtaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            xtaVar.setVisibility(i);
        }
    }

    public static void L1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = s7;
            if (frc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                em0.b(new ic0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder V1(String str, int i, ewb ewbVar) {
        int w0 = jwb.w0(i, ewbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        wi4 wi4Var = new wi4(9);
        wi4Var.w = str;
        if (wi4Var.c != null) {
            wi4Var.c = null;
            wi4Var.a();
        }
        wi4Var.f = w0;
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, 0, spannableStringBuilder.length(), 0);
        wi4[] wi4VarArr = (wi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wi4.class);
        if (wi4VarArr != null) {
            for (wi4 wi4Var2 : wi4VarArr) {
                wi4Var2.getClass();
                wi4Var2.f = jwb.w0(i, ewbVar);
                wi4Var2.r = i;
                wi4Var2.s = ewbVar;
                wi4Var2.n = true;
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
        ce ceVar = new ce(3, null, activity);
        ceVar.j0 = false;
        ceVar.show();
        Utilities.e.b(new jx6(ceVar, z, activity, (byte) 16));
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        li7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return li7.Q2(userFull);
    }

    public final void B3(float f) {
        this.g6 = f;
        q09 q09Var = this.f6;
        if (q09Var != null) {
            q09Var.c(f);
        }
        h4();
    }

    public final boolean C2(aa2 aa2Var) {
        String str;
        r02 r02Var = this.m5;
        if (((r02Var instanceof hw1) && !((hw1) r02Var).x4) || !(aa2Var.getSubtitleTextView() instanceof kua)) {
            return false;
        }
        CharSequence text = ((kua) aa2Var.getSubtitleTextView()).getText();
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
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            sx8Var.setChatInfo(this.v2);
        }
        ey8 ey8Var = this.o0;
        if (ey8Var != null && !this.q1) {
            ey8Var.setChatInfo(this.v2);
        }
        gy8 gy8Var = this.v0;
        if (gy8Var != null && (chatFull3 = this.v2) != null) {
            gy8Var.setStories(chatFull3.stories);
        }
        f29 f29Var = this.w0;
        if (f29Var != null) {
            f29Var.c();
        }
        dy8 dy8Var = this.f0;
        if (dy8Var != null) {
            dy8Var.setHasStories(Y2());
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
            sw8 sw8Var = this.a0;
            if (sw8Var != null) {
                sw8Var.o(3, z);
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
                xl5 xl5Var = this.a7;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.c7 = null;
                    this.a7 = new xl5(getParentActivity(), 3);
                    this.b7 = jwb.v(tL_emojiStatusCollectible.center_color | (-16777216), jwb.r1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.a7.setPadding(am.M(4.0f), 0, am.M(4.0f), am.M(2.0f));
                    this.a7.k(jwb.r1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.a7, b1f.c(24.0f, -1));
                    this.a7.v(9.33f);
                    xl5 xl5Var2 = this.a7;
                    Typeface o = am.o();
                    xl5Var2.I.x(o);
                    xl5Var2.K.setTypeface(o);
                    this.a7.u(tL_emojiStatusCollectible.title);
                    xl5 xl5Var3 = this.a7;
                    xl5Var3.d = -1L;
                    xl5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    xl5 xl5Var4 = this.a7;
                    xl5Var4.getClass();
                    xl5Var4.E = am.O(4.0f);
                    xl5Var4.F = am.O(2.66f);
                    this.a7.s();
                    this.a7.r(16.0f);
                    this.a7.w();
                    this.a7.setOnClickListener(new ix8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < am.M(82.0f)) {
                        this.c7 = Boolean.FALSE;
                        this.a7.setAlpha(0.0f);
                    }
                    V3();
                    xl5 xl5Var5 = this.a7;
                    Objects.requireNonNull(xl5Var5);
                    am.g3(new nh(xl5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void E1() {
        ux8 ux8Var = this.a;
        if (ux8Var != null) {
            hxb.c0(ux8Var, true);
            sx8 sx8Var = this.O;
            if (sx8Var != null && sx8Var.getParent() != this.a) {
                hxb.c0(this.O, true);
                am.d0(this.O, new jn0((byte) 12));
            }
            am.e0(this.a, new jn0((byte) 12));
            this.a.invalidate();
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(this.X5);
            }
            fy8 fy8Var = this.r;
            if (fy8Var != null) {
                fy8Var.setTextColor(this.Y5);
            }
            X3();
            h4();
            u4();
            sx8 sx8Var2 = this.O;
            if (sx8Var2 != null) {
                zoa zoaVar = sx8Var2.L0;
                if (zoaVar != null) {
                    zoaVar.updateColors();
                }
                voa voaVar = sx8Var2.U0;
                if (voaVar != null) {
                    voaVar.updateColors();
                }
                dm3 dm3Var = sx8Var2.S0;
                if (dm3Var != null) {
                    dm3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                ru7.e().k(ru7.w4, Boolean.TRUE);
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
                gi7 gi7Var = new gi7(this.currentAccount, a());
                this.b0 = gi7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = gi7Var.c;
                    arrayList.clear();
                    gi7Var.b();
                    arrayList.add(0, gi7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.y().R0 == this.b0 && MediaController.y().I((ca7) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.y().j();
                z = false;
            }
            MediaController.y().R0 = this.b0;
            MediaController.y().S0.clear();
            MediaController.y().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.y().R((ca7) this.b0.c.get(0));
            }
            showDialog(new p30(getParentActivity(), this.A0));
        }
    }

    public final void E3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof qlc) {
            this.f0.w(null, null, t);
        } else if (t instanceof en) {
            en enVar = (en) t;
            this.f0.w(null, null, enVar);
            if (z) {
                enVar.f(this.f0);
            }
        } else {
            vs5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.O != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = am.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = era.y2;
            int x = xz6.x(6.666f, oh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            this.r6 = oh0.g(i) + currentActionBarHeight + x;
            boolean z = this.H5;
            if (z) {
                this.O.setPagesBackground(new fu8(this, (byte) 1));
            }
            this.O.m1(x, this.r6, oh0.g(this.i7), this.i7 + this.g7);
            if (!z) {
                currentActionBarHeight += am.M(44.0f);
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
                    if (ve2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new hw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!c2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new hw1(bundle2), false);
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
                kj9.A0(a(), this);
                return;
            case 9:
                W2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ce ceVar = new ce(3, this.A0, getParentActivity());
                ceVar.r(200L);
                li7.s1(this.currentAccount).O1().j(a(), new t75(this, ceVar, (byte) 24), true, this.A0);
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
                    uz5 K = uz5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232330, jh6.M0(2131746158, null), new rb6(this, (byte) 26), false);
                    K.b(2131232113, jh6.M0(2131746336, null), new ox8(f3, (byte) 0), false);
                    K.b(2131232126, jh6.M0(2131746278, null), new rb6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - am.M(8.0f), this.a0.getMeasuredHeight() - am.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new mja(null));
                return;
            default:
                return;
        }
    }

    public final int G1(int i, Boolean bool) {
        int i2;
        if (this.F6 != null) {
            int w0 = jwb.w0(jwb.s8, this.A0);
            int f = vo2.f(0.5f, this.F6.m(jwb.I.o()), this.F6.n(jwb.I.o()));
            if (!jwb.e1(w0)) {
                if (bool != null && !bool.booleanValue()) {
                    return jwb.a(-0.2f, 0.2f, jwb.r1(0.7f, f));
                }
                return f;
            }
            boolean o = jwb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = jwb.r1(0.7f, f);
            } else {
                i2 = f;
            }
            return jwb.C(o, w0, f, i, i2);
        }
        return i;
    }

    public final void G2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            wh1.K0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            wh1.L0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void H1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.n6);
            hy8 hy8Var = this.p6;
            hy8Var.getClass();
            hy8Var.a(aVar, valueOf);
            if (this.n6 <= 0.0f && this.l2 > 0.0f) {
                ut1 ut1Var = this.f;
                int i = -1;
                if (this.F6 != null) {
                    f = -1;
                } else {
                    f = vo2.f(this.l2, jwb.w0(jwb.ki, this.A0), -1);
                }
                ut1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 == null) {
                    i = vo2.f(this.l2, jwb.w0(jwb.v8, this.A0), -1);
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
            li7.s1(i).U(this.f5, j3);
        } else {
            li7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        k4(false, false);
        l31 l31Var = new l31(getParentActivity(), this.A0);
        l31Var.h(2131623982, new String[0]);
        l31Var.b.setText(jh6.M0(2131746062, null));
        m41.b0(this).b(l31Var, 1500).j();
    }

    public final void H3(mz8 mz8Var) {
        if (this.o5 == mz8Var) {
            return;
        }
        this.o5 = mz8Var;
        am.e0(this.a, new yw8(this, (byte) 0));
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
                    i = am.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - am.M(21.0f));
                this.c2 = am.U1(0.42f, this.w6[0], l);
                this.a2 = am.U1(this.C6, this.w6[1], l);
                this.b2 = am.U1(translationY, this.w6[2], l);
                this.d2 = am.U1(this.w6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                p3b p3bVar = this.T;
                if (p3bVar != null) {
                    p3bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                gy8 gy8Var = this.v0;
                if (gy8Var != null) {
                    gy8Var.invalidate();
                }
                f29 f29Var = this.w0;
                if (f29Var != null) {
                    f29Var.h = am.U1(0.0f, this.w6[4], f);
                    this.w0.n = am.U1(0.0f, this.w6[5], l);
                    f29 f29Var2 = this.w0;
                    f29Var2.r = true;
                    f29Var2.invalidate();
                }
                f09 f09Var = this.Y6;
                if (f09Var != null) {
                    f09Var.setAlpha((int) am.U1(0.0f, this.w6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * am.M(42.0f)) - am.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + am.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + am.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + am.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + am.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + am.M(24.0f) + M);
                float U1 = am.U1(t2(0), this.w6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = am.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (am.p * 21.0f)))) + am.M(1.3f);
                float O = am.O(22.7f) + floor;
                this.f2 = am.U1(floor, this.w6[8], l);
                this.h2 = am.U1(O, this.w6[9], l);
                float M2 = (this.C6 - am.M(109.0f)) + am.M(48.0f);
                float U12 = am.U1(u2(M2, 0, this.f), this.w6[12], l);
                float U13 = am.U1(u2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + U13);
                this.r.setTranslationY(this.h2);
                this.e2 = U12;
                this.g2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = am.U1(t2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                V3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = am.m;
                }
                b4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                a3((int) this.w6[10], l, true);
                sw8 sw8Var = this.a0;
                if (sw8Var != null) {
                    sw8Var.setAlpha(am.U1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void I2(ri2[] ri2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new vg2((byte) 4));
        ri2 ri2Var = ri2VarArr[0];
        if (ri2Var != null && ri2Var.b()) {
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
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(f);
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
        uz8 uz8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    tu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new vcc(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new ec(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                m41.A(this, z, null).j();
                a4();
                int i2 = this.R3;
                if (i2 >= 0 && (uz8Var = this.d) != null) {
                    uz8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                gw2 gw2Var = new gw2(bundle, this.A0);
                gw2Var.P = new px8(this, X13);
                presentFragment(gw2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) ck.f0(getParentActivity(), jh6.M0(2131751467, null), jh6.M0(2131751551, null), jh6.M0(2131751550, null), jh6.M0(2131751557, null), new yw8(this, (byte) 1), this.A0, false).d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = jh6.M0(2131745867, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745888, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ri2[] ri2VarArr = new ri2[1];
                if (M02 != null && ve2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ri2 ri2Var = new ri2(1, this.A0, getParentActivity());
                    ri2VarArr[0] = ri2Var;
                    ri2Var.setBackgroundDrawable(jwb.M0(false));
                    ri2VarArr[0].e(jh6.M0(2131753713, null), "", true, false, false);
                    ri2 ri2Var2 = ri2VarArr[0];
                    if (jh6.a0) {
                        M = am.M(16.0f);
                    } else {
                        M = am.M(8.0f);
                    }
                    if (jh6.a0) {
                        M2 = am.M(8.0f);
                    } else {
                        M2 = am.M(16.0f);
                    }
                    ri2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ri2VarArr[0], b1f.o(-1, -2));
                    ri2VarArr[0].setOnClickListener(new cf(ri2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(jh6.M0(2131745886, null), new ld8(this, ri2VarArr, (byte) 13));
                alertDialog$Builder.g(jh6.M0(2131752564, null), new dc8((byte) 9));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    hxb.X(textView2, jwb.q7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(ck.S(getParentActivity(), this.E2, this.A0).a);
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
                    lf4.g(e2, true);
                }
            } else if (i == this.V3) {
                j3();
            } else if (i == this.W3) {
                kj9.A0(a(), this);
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
                    showDialog(new wq2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new wq2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    pi6 pi6Var = new pi6(5);
                    pi6Var.m0 = -this.f1;
                    pi6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(pi6Var);
                }
            } else if (i == this.P4) {
                f3(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                zh2 zh2Var = new zh2(bundle3);
                zh2Var.C0(this.v2);
                presentFragment(zh2Var);
            } else if (i == this.B4) {
                presentFragment(new zv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                zh2 zh2Var2 = new zh2(bundle4);
                zh2Var2.C0(this.v2);
                presentFragment(zh2Var2);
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
                presentFragment(new cab(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                zh2 zh2Var3 = new zh2(bundle6);
                zh2Var3.C0(this.v2);
                presentFragment(zh2Var3);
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
                presentFragment(new ie6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(ck.R(this, this.A0));
            } else if (i == this.s3) {
                v11.u(getParentActivity(), jh6.M0(2131743812, null));
            } else if (i == this.t3) {
                v11.u(getParentActivity(), jh6.M0(2131746441, null));
            } else if (i == this.w3) {
                x3(getParentActivity(), false);
            } else if (i == this.x3) {
                x3(getParentActivity(), true);
            } else if (i == this.y3) {
                lf4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = jh6.M0(2131754105, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.U = M03;
                    ceVar2.S = jh6.M0(2131689472, null);
                    alertDialog$Builder2.j(jh6.M0(2131747489, null), new tw8(this, (byte) 2));
                    alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                    showDialog(ceVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new eg1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new w8(3));
            } else if (i == this.P2) {
                j3();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new t7b());
            } else if (i == this.h4) {
                presentFragment(new cqb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                d25.a1(false, zk0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                cs0 cs0Var = this.t2;
                if (cs0Var != null) {
                    cs0Var.k(!cs0Var.f(), new bk8(this, view, (byte) 21));
                }
            } else if (i == this.botPermissionBiometry) {
                dq0 dq0Var = this.u2;
                if (dq0Var != null) {
                    dq0Var.f = true;
                    dq0Var.e = !dq0Var.e;
                    dq0Var.i();
                    ((btb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                btb btbVar = (btb) view;
                btbVar.setChecked(!btbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = btbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new dr7(this, r1, (byte) 13));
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
                    presentFragment(new hw1(bundle7));
                }
            } else if (i == this.V2) {
                n09 n09Var = this.Z6;
                if ((n09Var == null || !n09Var.a()) && !Z1(i, view)) {
                    ltb ltbVar = (ltb) view;
                    if (ltbVar.d.getDrawable() != null) {
                        i3(ltbVar.getImageView());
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
        SharedPreferences e1 = li7.e1();
        if (!am.R1()) {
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
            i = am.m;
        } else {
            i = 0;
        }
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - am.M(21.0f));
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

    public final void K3(TLRPC.UserFull userFull, t09 t09Var, k09 k09Var) {
        boolean z;
        this.w2 = userFull;
        p3b p3bVar = this.T;
        if (p3bVar != null) {
            p3bVar.set(userFull.stars_rating);
        }
        gy8 gy8Var = this.v0;
        if (gy8Var != null) {
            gy8Var.setStories(this.w2.stories);
        }
        f29 f29Var = this.w0;
        if (f29Var != null) {
            f29Var.c();
        }
        dy8 dy8Var = this.f0;
        if (dy8Var != null) {
            dy8Var.setHasStories(Y2());
        }
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            sx8Var.setUserInfo(this.w2);
        }
        t09 t09Var2 = this.x2;
        if (t09Var2 == null) {
            this.x2 = t09Var;
        } else {
            t09Var = t09Var2;
        }
        if (t09Var == null) {
            t09Var = new t09(this.currentAccount);
            this.x2 = t09Var;
        }
        rb6 rb6Var = new rb6(this, (byte) 24);
        if (t09Var.c) {
            rb6Var.run();
        } else {
            t09Var.h.add(rb6Var);
        }
        this.x2.b(this.w2);
        k09 k09Var2 = this.z2;
        if (k09Var2 == null) {
            this.z2 = k09Var;
        } else {
            k09Var = k09Var2;
        }
        boolean z2 = true;
        if (k09Var == null) {
            k09Var = k09.c(this.currentAccount, this.w2, k09Var);
            this.z2 = k09Var;
            if (k09Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (k09Var != null) {
            rb6 rb6Var2 = new rb6(this, (byte) 20);
            if (k09Var.b) {
                rb6Var2.run();
            } else {
                k09Var.h.add(rb6Var2);
            }
        }
        xta xtaVar = this.T0;
        if (xtaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            xtaVar.Q(20, z2);
            boolean y2 = y2();
            xta xtaVar2 = this.T0;
            if (y2) {
                xtaVar2.S(44);
            } else {
                xtaVar2.u(44);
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
                    if (j != 0 && (e = pm.e(this.currentAccount, j)) != null && (h = m41.b0(this).h(e, 1, new yw8(this, (byte) 3))) != null) {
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
                    i = am.m;
                } else {
                    i = 0;
                }
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - e2()) + currentActionBarHeight + i, r63.h);
                return;
            }
            this.a.A0(0, view.getTop() - o2(), r63.h);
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
                this.a.A0(0, (int) (this.Q1 - e2()), r63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < e2() * 0.6f) {
                this.a.A0(0, (int) this.Q1, r63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, r63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - o2(), r63.h);
        }
    }

    public final void M1() {
        zf9 zf9Var;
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
                    zf9Var = null;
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
                    ux8 ux8Var = this.a;
                    View G = ux8Var.G(view);
                    if (G != null) {
                        zf9Var = ux8Var.U(G);
                    }
                    zf9Var = (ie9) zf9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (zf9Var != null) {
                    i = zf9Var.b();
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
                    a = i2f.a((-top) / am.M(12.0f), 0.0f, 1.0f);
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
                    ie9 ie9Var = (ie9) this.a.L(i4);
                    if (ie9Var != null && ie9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new ww8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    P1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.l6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.l6.setInterpolator(r63.f);
                    this.l6.addListener(new iy8(this, (byte) 1));
                    this.l6.setDuration(150L);
                    this.l6.start();
                    ru7.e().k(ru7.w4, Boolean.TRUE);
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
            TLRPC.PhotoSize x = gf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = gf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                gf4.H(this.currentAccount);
                File L = gf4.L(x, null, true, true);
                gf4.H(this.currentAccount);
                gf4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = gp9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                us5.z().P(l, gp9.l(sb2, x.location.local_id, "@50_50"), vs5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                gf4.H(this.currentAccount);
                new File(str).renameTo(gf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                gf4.H(this.currentAccount);
                File L2 = gf4.L(x2, null, true, true);
                gf4.H(this.currentAccount);
                gf4.L(this.K2, null, true, true).renameTo(L2);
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
        if (!am.R1() && !this.o2 && this.f0.getImageReceiver().E() && !am.D1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        ey8 ey8Var = this.o0;
        ey8Var.I0 = true;
        ey8Var.L0 = this.L2;
        ey8Var.r1 = null;
        ey8Var.s1 = null;
        ey8Var.setCreateThumbFromParent(false);
        p4(true);
        N3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(li7.w5));
        getNotificationCenter().k(ru7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void M3() {
        dz8[] dz8VarArr;
        tf8 tf8Var;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        q09 q09Var = new q09(this.glassEngine, baseSimpleGlass);
        this.f6 = q09Var;
        boolean z = this.H5;
        if (z && q09Var.l != (tf8Var = this.G5.r)) {
            q09Var.l = tf8Var;
            q09Var.b();
        }
        q09 q09Var2 = this.f6;
        float g2 = g2();
        if (q09Var2.o != g2) {
            q09Var2.o = g2;
            q09Var2.b();
        }
        my8 my8Var = this.c6;
        if (z) {
            sx8 sx8Var = this.O;
            tm0 tm0Var = this.f6.g;
            dm3 dm3Var = sx8Var.S0;
            zoa zoaVar = sx8Var.L0;
            if (zoaVar != null) {
                rm0 c = tm0Var.c(zoaVar, my8Var, false);
                c.s(am.M(18.0f));
                c.r(am.M(6.666f));
                zoaVar.setBlurredBackground(c);
                zoaVar.invalidate();
                if (dm3Var != null) {
                    rm0 c2 = tm0Var.c(dm3Var, my8Var, false);
                    c2.s(am.M(24.0f));
                    c2.r(am.M(7.0f));
                    dm3Var.setBlurredBackground(c2);
                    dm3Var.invalidate();
                }
                sx8Var.f2 = tm0Var;
                sx8Var.g2 = my8Var;
                aoa aoaVar = sx8Var.b0;
                if (aoaVar != null) {
                    aoaVar.k(tm0Var, my8Var);
                }
            }
        }
        if (z && (dz8VarArr = this.e6) != null) {
            for (dz8 dz8Var : dz8VarArr) {
                rm0 c3 = this.f6.g.c(dz8Var, my8Var, false);
                c3.r(am.M(8.0f));
                c3.s(am.M(22.0f));
                dz8Var.setBackground(c3);
            }
        }
        h09 h09Var = this.d1;
        if (h09Var != null) {
            q09 q09Var3 = this.f6;
            int i = h09Var.I;
            boolean z2 = h09Var.c;
            if (q09Var3.j != i || q09Var3.k != z2) {
                q09Var3.j = i;
                q09Var3.k = z2;
                q09Var3.b();
            }
        }
        this.f6.c(this.g6);
        sw8 sw8Var = this.a0;
        if (sw8Var != null) {
            sw8Var.setGlassFactory(this.f6.c);
        }
        s29 s29Var = this.c0;
        if (s29Var != null) {
            s29Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        qta qtaVar = this.simpleActionBar;
        q09 q09Var4 = this.f6;
        tm0 tm0Var2 = q09Var4.e;
        t45 t45Var = q09Var4.f;
        qtaVar.B0 = tm0Var2;
        qtaVar.C0 = t45Var;
        qtaVar.setBackground(null);
        this.a6 = o2e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        h4();
        baseSimpleGlass.p = this.l7;
        View view = new View(getParentActivity());
        this.q6 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new md(this, (byte) 7));
        this.O.f(this.q6);
        int w0 = jwb.w0(jwb.a7, this.A0);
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
        bz8 bz8Var = this.s5;
        bz8Var.addView(this.V5, bz8Var.indexOfChild(this.Z), b1f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new rb6(this, (byte) 23));
        F1();
        e4();
    }

    public final void N1() {
        int i;
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            if (!this.o6 && this.n6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            sx8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void N2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(vs5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                q4();
                uz8 uz8Var = this.d;
                if (uz8Var != null) {
                    uz8Var.f();
                }
                Z2(true);
            }
            ey8 ey8Var = this.o0;
            vs5 e = vs5.e(this.K2);
            this.L2 = e;
            ey8Var.A(e, vs5.e(this.J2));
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new dr7(this, str, (byte) 14));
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
            ih5 ih5Var = this.h0;
            if (z) {
                ih5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new uy8(this, z, (byte) 1));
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

    public final void O1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.Q6 = 0.0f;
        } else if (b == 2 && (!this.r5 || this.G1)) {
            fy8 fy8Var = this.r;
            if (fy8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = fy8Var.getAlpha();
            }
            this.Q6 = alpha;
        } else {
            int i = (this.e1 > djc.h(this.currentAccount).n ? 1 : (this.e1 == djc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        }
        if (this.e1 == djc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = am.M(28.0f) * this.Q6;
            fy8 fy8Var2 = this.r;
            if (fy8Var2 != null) {
                fy8Var2.setTranslationX(q2(this.U6, this.W6));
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
        f09 f09Var = this.Y6;
        if (f09Var != null) {
            f09Var.e = 1.0f - f;
            f09Var.invalidateSelf();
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
            e41 Q = m41.b0(this).Q(2131623990, 36, jh6.M0(2131746516, null));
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
                String M0 = jh6.M0(2131746512, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131746513, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                showDialog(ceVar);
                return;
            }
            return;
        }
        ku2.u(null, 2131743453, m41.b0(this), 2131624012, 36);
    }

    public final void O3() {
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
            vy0 i2 = zr8.i(getParentActivity(), false, 1, null);
            iy0 iy0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != djc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-am.M(14.0f));
            linearLayout.addView(limitPreviewView, b1f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, b1f.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                hc6[] hc6VarArr = new hc6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    k31 k31Var = new k31(parentActivity, null, (byte) 6);
                    hc6VarArr[i4] = k31Var;
                    k31Var.setGravity(17);
                    hc6VarArr[i4].setTextSize(1, 12.0f);
                    hxb.X(hc6VarArr[i4], jwb.y6, null);
                    hxb.G(hc6VarArr[i4], jwb.Xc, null);
                    frameLayout.addView(hc6VarArr[i4], b1f.e(-1, -1, 119));
                    hc6 hc6Var = hc6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    hc6Var.setAlpha(f);
                    hc6 hc6Var2 = hc6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    hc6Var2.setScaleX(f2);
                    hc6 hc6Var3 = hc6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    hc6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final vn7 vn7Var = new vn7(hc6VarArr, (byte) 19);
                if (a() == djc.h(this.currentAccount).e()) {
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
                    objArr = hc6VarArr;
                    vy0Var = i2;
                    hxb.X(hc6VarArr[b5], jwb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(am.V2(jh6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        EditText editText = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = fi3.k(djc.t0, a());
                        editText.setText(am.V2(jh6.a0(null, null, 2131744748, objArr2)));
                    }
                    iy0Var = iy0Var2;
                    b2 = b5;
                } else {
                    vy0Var = i2;
                    objArr = hc6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = jh6.H(',', "StarRatingFuture", max);
                    String H2 = jh6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    iy0Var = iy0Var2;
                    spannableStringBuilder.append((CharSequence) am.G2(am.Q2(jh6.M0(2131744762, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            vn7 vn7Var2 = vn7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    vn7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    vn7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            vn7 vn7Var2 = vn7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    vn7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    vn7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = jh6.H(',', "StarRatingFuturePreview1", max);
                String H4 = jh6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) am.G2(am.Q2(jh6.M0(2131744761, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        vn7 vn7Var2 = vn7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                vn7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                vn7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        vn7 vn7Var2 = vn7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                vn7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                vn7Var2.a(Boolean.FALSE);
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
            textView.setTypeface(am.o());
            textView.setGravity(17);
            textView.setText(jh6.M0(2131744743, null));
            textView.setTextSize(1, 20.0f);
            int i7 = jwb.G6;
            hxb.X(textView, i7, this.A0);
            linearLayout.addView(textView, b1f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == djc.h(this.currentAccount).e()) {
                textView2.setText(am.V2(jh6.M0(2131744744, null)));
                i = 1;
            } else {
                i = 1;
                gp9.r(null, null, 2131744774, new Object[]{fi3.k(djc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            hxb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, b1f.t(-1, -2, 17, 20, 0, 20, 12));
            ps8 ps8Var = new ps8(parentActivity, this.A0);
            ps8Var.a.l(jh6.M0(2131744742, null), false);
            String M0 = jh6.M0(2131744777, null);
            int i8 = jwb.Di;
            ps8Var.b.setText(jh6.V(null, null, 2131744773, V1(M0, i8, this.A0)));
            ps8Var.d.setVisibility(8);
            ImageView imageView = ps8Var.c;
            imageView.setImageResource(2131231835);
            ewb ewbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            hxb.s(imageView, i7, ewbVar, mode);
            linearLayout.addView(ps8Var, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ps8 ps8Var2 = new ps8(parentActivity, this.A0);
            ps8Var2.a.l(jh6.M0(2131744741, null), false);
            ps8Var2.b.setText(jh6.V(null, null, 2131744772, V1(jh6.M0(2131744777, null), i8, this.A0)));
            ps8Var2.d.setVisibility(8);
            ImageView imageView2 = ps8Var2.c;
            imageView2.setImageResource(2131231899);
            hxb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(ps8Var2, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ps8 ps8Var3 = new ps8(parentActivity, this.A0);
            ps8Var3.a.l(jh6.M0(2131744740, null), false);
            String M02 = jh6.M0(2131744775, null);
            if (jwb.I.o()) {
                w0 = vo2.f(0.25f, jwb.w0(jwb.m6, this.A0), -16777216);
            } else {
                w0 = jwb.w0(jwb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            wi4 wi4Var = new wi4(9);
            wi4Var.w = M02;
            if (wi4Var.c != null) {
                wi4Var.c = null;
                wi4Var.a();
            }
            wi4Var.f = w0;
            wi4Var.n = false;
            spannableStringBuilder3.setSpan(wi4Var, 0, spannableStringBuilder3.length(), 0);
            ps8Var3.b.setText(jh6.V(null, null, 2131744771, spannableStringBuilder3));
            ps8Var3.d.setVisibility(8);
            ImageView imageView3 = ps8Var3.c;
            imageView3.setImageResource(2131231883);
            hxb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(ps8Var3, b1f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            l61 l61Var = new l61(this.A0, parentActivity, true);
            l61Var.setOnClickListener(new g00(iy0Var, (byte) 1));
            l61Var.i(d3b.h2(jh6.M0(2131743462, null)), false, true);
            linearLayout.addView(l61Var, b1f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            vy0 vy0Var2 = vy0Var;
            vy0Var2.N = linearLayout;
            vy0Var2.show();
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(0.0f);
    }

    public final void P1() {
        boolean z;
        p3b p3bVar = this.T;
        if (p3bVar != null) {
            if (!this.o6 && this.u6) {
                z = true;
            } else {
                z = false;
            }
            p3bVar.setVisibility(z);
        }
    }

    public final boolean P2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        li7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (ve2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = x16.p1;
        x16.z0(parentActivity, this, m41.b0(this), z2);
        if (!z || this.P4 != -1) {
            q4();
            uz8 uz8Var = this.d;
            if (uz8Var != null) {
                uz8Var.f();
            }
        }
        if (eVar instanceof hw1) {
            ((hw1) eVar).Yb(false, true);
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
        u8a[] u8aVarArr = new u8a[1];
        Rect rect = am.Q;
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - am.M(i3);
        Point point = am.q;
        int min = (int) Math.min(am.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = i2f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        ny8 ny8Var = new ny8(this, this, parentActivity, valueOf, i2, this.A0, i3, u8aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            ny8Var.setExpireDateHint(fi3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            ny8Var.setSelected(l2);
        } else {
            nm nmVar = this.G;
            if (nmVar != null) {
                Drawable drawable = nmVar.f[0];
                if (drawable instanceof pm) {
                    l = Long.valueOf(((pm) drawable).h());
                    ny8Var.setSelected(l);
                }
            }
            l = null;
            ny8Var.setSelected(l);
        }
        ny8Var.setSaveState(3);
        ny8Var.y(this.G, this.f);
        oy8 oy8Var = new oy8(this, ny8Var);
        this.k6 = oy8Var;
        u8aVarArr[0] = oy8Var;
        int[] iArr = new int[2];
        ut1 ut1Var3 = this.f;
        if (ut1Var3 != null) {
            ut1Var3.getLocationOnScreen(iArr);
        }
        u8aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        u8aVarArr[0].a();
    }

    public final void Q1(int i) {
        boolean x0 = era.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            l61[] l61VarArr = this.C5;
            if (i > 0) {
                l61VarArr[0].i(jh6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                l61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && li7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(jh6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void Q2(TLRPC.User user, String str, boolean z, boolean z2) {
        asb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void Q3() {
        int i = 0;
        this.O.L0.setReordering(false);
        sx8 sx8Var = this.O;
        zoa zoaVar = sx8Var.L0;
        if (sx8Var.y1 != null && zoaVar != null) {
            boolean p0 = sx8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = zoaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = era.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(am.M(69.0f)).setDuration(180L).setInterpolator(r63.h).withEndAction(new rb6(this, (byte) 17)).start();
        m41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    @Override
    public final void R() {
        wqa wqaVar;
        sx8 sx8Var = this.O;
        if (sx8Var != null && (wqaVar = this.R) != null) {
            sx8Var.setNewMediaCounts(wqaVar.c);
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
        li7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void R3() {
        int w0;
        int w02;
        if (!this.q2) {
            fy8 fy8Var = this.r;
            if (fy8Var != null) {
                Object tag = fy8Var.getTag();
                boolean z = tag instanceof Integer;
                fy8 fy8Var2 = this.r;
                if (z) {
                    fy8Var2.setTextColor(G1(jwb.w0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    fy8Var2.setTextColor(G1(jwb.w0(jwb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = jwb.w0(jwb.gd, this.A0);
                }
                drawable.setColorFilter(w02, PorterDuff.Mode.MULTIPLY);
            }
            m1a m1aVar = this.L;
            if (m1aVar != null) {
                m1aVar.b(jwb.w0(jwb.h8, this.A0));
            }
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(jwb.w0(jwb.ki, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.F6 == null) {
                    i = jwb.w0(jwb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 != null) {
                    w0 = 553648127;
                } else {
                    w0 = jwb.w0(jwb.f8, this.A0);
                }
                aVar2.K(w0, false);
            }
        }
        X3();
        x4();
    }

    public final void S1(Context context) {
        int i;
        this.a1 = new i80(context, this.T0.getPopupLayout().getSwipeBack(), new tx8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int w0 = jwb.w0(jwb.n6, this.A0);
            i80 i80Var = this.a1;
            hc6 hc6Var = (hc6) i80Var.e;
            if (hc6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) jh6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) am.N2(jh6.M0(2131753833, null), w0, new tz(i80Var, (byte) 7)));
                hc6Var.setText(spannableStringBuilder);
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
        a1c a = a1c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, jh6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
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
            if (!this.o2 && !am.R1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = am.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    uz8 uz8Var = this.d;
                    if (i3 >= uz8Var.f.O2) {
                        break;
                    }
                    zf9 a = uz8Var.a(null, uz8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((o2() + i4) + i2));
                ux8 ux8Var = this.a;
                ux8Var.setPadding(0, ux8Var.getPaddingTop(), 0, max);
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
        u76 u76Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = am.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            sw8 sw8Var = this.a0;
            boolean z = this.G1;
            sw8Var.e = z;
            if (z && this.J1 == 2 && (u76Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * u76Var.getHeight());
                this.a0.setAlpha(this.T1);
                sw8 sw8Var2 = this.a0;
                sw8Var2.x = am.M(74.0f);
                sw8Var2.setTranslationY(this.a.getMeasuredWidth());
                sw8Var2.invalidate();
            } else {
                sw8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - am.M(f);
                float min = Math.min(am.M(74.0f), M - f2);
                sw8 sw8Var3 = this.a0;
                sw8Var3.x = min;
                sw8Var3.setTranslationY(M - min);
                sw8Var3.invalidate();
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
            n09 n09Var = this.Z6;
            if (n09Var != null) {
                n09Var.b(this.z2);
                this.Z6.invalidate();
                return;
            }
            n09 n09Var2 = new n09(this, this.z2);
            this.Z6 = n09Var2;
            ((FrameLayout) this.fragmentView).addView(n09Var2, b1f.e(-1, -1, 55));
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
        gy8 gy8Var = this.v0;
        if (gy8Var != null) {
            gy8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        fy8 fy8Var = this.r;
        if (!this.o6) {
            f4 = f2;
        }
        fy8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            xta xtaVar = this.U0;
            if (xtaVar.G.getWidth() != 0 && !xtaVar.e.isFocused()) {
                xtaVar.e.requestFocus();
                am.H3(xtaVar.e);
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
        xta xtaVar2 = this.T0;
        if (xtaVar2 != null) {
            xtaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.F(z2);
        xta xtaVar3 = this.T0;
        if (xtaVar3 != null) {
            xtaVar3.setAlpha(f2);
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
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            am.E2(qtaVar);
        }
        ty8 ty8Var = new ty8(this, context, this.A0);
        this.simpleActionBar = ty8Var;
        ty8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        qta qtaVar2 = this.simpleActionBar;
        if (z) {
            qtaVar2.setBackButtonImage(2131232511);
            this.simpleActionBar.setBackButtonContentDescription(jh6.M0(2131746158, null));
        } else {
            qtaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
        }
    }

    public final void U2() {
        hb7.b(getParentActivity(), this.currentAccount, a(), true, null, new rb6(this, (byte) 18), this.A0);
    }

    public final void U3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            sx8 sx8Var = this.O;
            if (sx8Var != null && sx8Var.isAttachedToWindow()) {
                M = am.M(232.0f) - (this.a.getMeasuredHeight() - this.O.getY());
            } else {
                M = am.M(72.0f);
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
            this.y5.setTranslationY(am.X1(f, am.M(60.0f), 0));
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
        am.f3(new kj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void V2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ut1 ut1Var) {
        vs5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            v11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        bt8 bt8Var = new bt8(this, this.currentAccount, user, null, null, this.A0);
        ut1Var.getLocationOnScreen(new int[2]);
        bt8Var.m2 = ut1Var.j0;
        bt8Var.n2 = ut1Var.k0;
        bt8Var.q2 = ut1Var.getScaleX();
        bt8Var.o2 = ut1Var.getLeft();
        bt8Var.p2 = ut1Var.getTop();
        bt8Var.r2 = ut1Var;
        Drawable rightDrawable = ut1Var.getRightDrawable();
        nm nmVar = this.G;
        if (rightDrawable == nmVar && nmVar != null) {
            Drawable drawable = nmVar.f[0];
            if (drawable instanceof pm) {
                bt8Var.q2 *= 0.98f;
                TLRPC.Document document = ((pm) drawable).e;
                if (document != null) {
                    lf0 lf0Var = new lf0(getParentActivity());
                    pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = vs5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && ca7.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = vs5.b(document);
                        str = "160_160";
                    }
                    vs5 vs5Var = b;
                    String str2 = str;
                    lf0Var.setLayerNum(7);
                    lf0Var.setRoundRadius(am.M(4.0f));
                    lf0Var.k(vs5Var, str2, vs5.c(x, document), "140_140", d, document);
                    if (((pm) this.G.f[0]).c()) {
                        lf0Var.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        bt8Var.t2 = ca7.j1(document);
                    } else {
                        bt8Var.t2 = ca7.j1(document);
                    }
                    bt8Var.s2 = lf0Var;
                    bt8Var.v2 = true;
                }
            }
        }
        showDialog(bt8Var);
    }

    public final void V3() {
        boolean z;
        xl5 xl5Var = this.a7;
        if (xl5Var != null) {
            float f = 0.0f;
            xl5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-xl5Var.getPaddingLeft()));
            float V1 = am.V1(this.m2, this.n2);
            xl5 xl5Var2 = this.a7;
            xl5Var2.setTranslationY(((this.f.getY() + (-xl5Var2.getPaddingBottom())) - am.M(24.0f)) + am.X1(V1, am.M(6.0f), -am.M(12.0f)));
            this.a7.i(vo2.f(V1, this.b7, 1342177280));
            if (this.Q1 >= am.M(82.0f)) {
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
            zr8.t(animate.alpha(f), r63.g, 200L);
        }
    }

    @Override
    public final void W() {
        int i;
        String str;
        int size;
        int i2;
        sx8 sx8Var = this.O;
        if (sx8Var != null && this.r != null) {
            int closestTab = sx8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        I3(jh6.M0(2131745059, null));
                    } else {
                        I3(jh6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        I3(jh6.G(i2, "Photos", new Object[0]) + ", " + jh6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    I3(jh6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    I3(jh6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    I3(jh6.M0(2131750785, null));
                } else {
                    I3(jh6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    I3(jh6.M0(2131743094, null));
                } else {
                    I3(jh6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    I3(jh6.M0(2131745061, null));
                } else {
                    I3(jh6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    I3(jh6.M0(2131748046, null));
                } else {
                    I3(jh6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    I3(jh6.M0(2131754875, null));
                } else {
                    I3(jh6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                I3(jh6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                I3(this.r.getText());
            } else if (closestTab != 8 && !era.x0(closestTab)) {
                if (closestTab == 13) {
                    I3(this.O.Q(true));
                } else if (closestTab == 9) {
                    I3(jh6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    lh7 L0 = li7.s1(this.currentAccount).L0(a());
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
                    I3(jh6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    b1a F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            a1a a1aVar = (a1a) arrayList.get(i10);
                            if (a1aVar.a == a) {
                                i = a1aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    I3(jh6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    aoa aoaVar = this.O.b0;
                    if (aoaVar != null) {
                        i3 = aoaVar.getGiftsCount();
                    }
                    I3(jh6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        I3(jh6.M0(2131745053, null));
                    } else {
                        I3(jh6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                sx8 sx8Var2 = this.O;
                if (z) {
                    I3(sx8Var2.Q(false));
                } else if (sx8Var2.Y(closestTab) > 0) {
                    I3(jh6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    I3(jh6.M0(2131746283, null));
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
        ofFloat.addUpdateListener(new ww8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.I6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.I6.addListener(new iy8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void W2(boolean z) {
        boolean z2;
        boolean c0 = ve2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ck.r(this, false, chat, null, false, z2, z, !c0, new tw8(this, (byte) 12));
    }

    public final void W3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231870);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231871);
            drawable.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.p7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232179);
            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new oc8(drawable, drawable2, am.M(1.0f), -am.M(1.0f)));
        }
    }

    public final void X1(Canvas canvas, ye9 ye9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float g2 = g2();
        if (g2 < 1.0f) {
            f5 = f2;
            ye9.T0(canvas, rectF, f, f5, (1.0f - g2) * f3, this.A0);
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
            ye9 ye9Var2 = ye9Var;
            float f7 = 0.0f;
            while (ye9Var2 != 0 && ye9Var2 != this.fragmentView) {
                f6 += ye9Var2.getX() - ye9Var2.getScrollX();
                f7 += ye9Var2.getY() - ye9Var2.getScrollY();
                if (ye9Var2.getParent() instanceof View) {
                    ye9Var2 = (View) ye9Var2.getParent();
                } else {
                    ye9Var2 = 0;
                }
            }
            float f8 = f3 * g2;
            float scrollX = f6 + ye9Var.getScrollX();
            float scrollY = f7 + ye9Var.getScrollY();
            i09 i09Var = this.G5;
            Matrix matrix = i09Var.g;
            r45 r45Var = i09Var.h;
            if (i09Var.b != null) {
                matrix.set(i09Var.f);
                matrix.postTranslate(-scrollX, -scrollY);
                r45Var.b.set(matrix);
                r45Var.a(f4, f5, f8, canvas2, rectF2);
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
        uz5 K = uz5.K(this, view);
        K.Z(this.a.a1(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232113, jh6.M0(2131751726, null), new rb6(this, (byte) 5), z);
        K.b(2131232126, jh6.M0(2131751294, null), new rb6(this, (byte) 6), false);
        K.b(2131232118, jh6.M0(2131745979, null), new jh7(this, i, (byte) 12), true);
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
        ai7 ai7Var = this.F6;
        if (ai7Var != null) {
            T0 = vo2.f(0.25f, ai7Var.m(jwb.I.o()), -1);
        } else {
            T0 = am.T0(this.n6, 1.0f, jwb.w0(jwb.oi, this.A0), jwb.w0(jwb.Dj, this.A0));
        }
        int i = jwb.Dj;
        int f2 = vo2.f(this.K5, jwb.w0(i, this.A0), -1);
        int f3 = vo2.f(Math.max(this.n6, this.U5), vo2.f(f, T0, -1), f2);
        nm nmVar = this.G;
        if (nmVar != null) {
            nmVar.k(Integer.valueOf(f3));
        }
        nm nmVar2 = this.H;
        if (nmVar2 != null) {
            nmVar2.k(Integer.valueOf(vo2.f(this.n6, vo2.f(f, T0, -1711276033), jwb.w0(i, this.A0))));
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
                String M0 = jh6.M0(2131751726, null);
                String M02 = jh6.M0(2131743766, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = c18.l0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = jh6.M0(2131746323, null);
                        M02 = jh6.M0(2131752736, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = jh6.M0(2131746318, null);
                        M02 = jh6.M0(2131752668, null);
                    } else if (i == this.M3) {
                        str = rjc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = jh6.M0(2131746336, null);
                        M02 = jh6.M0(2131743239, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = jh6.M0(2131746953, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.e0(this.w2.birthday);
                        M02 = jh6.M0(2131753702, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = jh6.M0(2131753707, null);
                    }
                }
                uz5 K = uz5.K(this, view);
                K.Z(this.a.a1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232430, jh6.M0(2131746314, null), new rb6(this, (byte) 7), false);
                    }
                    K.b(2131232223, jh6.M0(2131746316, null), new rb6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232113, M0, new p98(this, str, M02, (byte) 14), false);
                }
                if (i == this.P3) {
                    K.b(2131232126, jh6.M0(2131746322, null), new rb6(this, (byte) 10), false);
                    K.b(2131232118, jh6.M0(2131746321, null), new Runnable(this) {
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
                                    String M03 = jh6.M0(2131752737, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M03;
                                    ceVar.U = jh6.M0(2131752738, null);
                                    alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                        @Override
                                        public final void p(ce ceVar2, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fx8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fx8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    profileActivity.showDialog(ceVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = jh6.M0(2131752669, null);
                                    ce ceVar2 = alertDialog$Builder2.a;
                                    ceVar2.S = M04;
                                    ceVar2.U = jh6.M0(2131752670, null);
                                    alertDialog$Builder2.j(jh6.M0(2131745979, null), new ud() {
                                        @Override
                                        public final void p(ce ceVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fx8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fx8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                    profileActivity.showDialog(ceVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232126, jh6.M0(2131746317, null), new rb6(this, (byte) 11), false);
                    K.b(2131232118, jh6.M0(2131746315, null), new Runnable(this) {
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
                                    String M03 = jh6.M0(2131752737, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M03;
                                    ceVar.U = jh6.M0(2131752738, null);
                                    alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                        @Override
                                        public final void p(ce ceVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fx8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fx8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    profileActivity.showDialog(ceVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = jh6.M0(2131752669, null);
                                    ce ceVar2 = alertDialog$Builder2.a;
                                    ceVar2.S = M04;
                                    ceVar2.U = jh6.M0(2131752670, null);
                                    alertDialog$Builder2.j(jh6.M0(2131745979, null), new ud() {
                                        @Override
                                        public final void p(ce ceVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fx8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fx8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                    profileActivity.showDialog(ceVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232126, jh6.M0(2131746278, null), new rb6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231902, jh6.M0(2131746304, null), new rb6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232126, jh6.M0(2131746383, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) ck.l(profileActivity.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), userFull2.birthday, new t75(profileActivity, userFull2, (byte) 23), new rb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = jh6.M0(2131753703, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M03;
                                        ceVar.U = jh6.M0(2131753704, null);
                                        alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar2, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = jh6.M0(2131746340, null);
                                        ce ceVar2 = alertDialog$Builder2.a;
                                        ceVar2.S = M04;
                                        ceVar2.U = jh6.M0(2131746341, null);
                                        alertDialog$Builder2.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232118, jh6.M0(2131745979, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) ck.l(profileActivity.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), userFull2.birthday, new t75(profileActivity, userFull2, (byte) 23), new rb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = jh6.M0(2131753703, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M03;
                                        ceVar.U = jh6.M0(2131753704, null);
                                        alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = jh6.M0(2131746340, null);
                                        ce ceVar2 = alertDialog$Builder2.a;
                                        ceVar2.S = M04;
                                        ceVar2.U = jh6.M0(2131746341, null);
                                        alertDialog$Builder2.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && ve2.K(M03, false) != null) {
                            K.b(2131232113, jh6.M0(2131746339, null), new bk8(this, M03, (byte) 20), false);
                        }
                        K.b(2131232126, jh6.M0(2131746342, null), new rb6(this, (byte) 8), false);
                        K.b(2131232118, jh6.M0(2131745979, null), new Runnable(this) {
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
                                        profileActivity.showDialog((vy0) ck.l(profileActivity.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), userFull2.birthday, new t75(profileActivity, userFull2, (byte) 23), new rb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = jh6.M0(2131753703, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M032;
                                        ceVar.U = jh6.M0(2131753704, null);
                                        alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = jh6.M0(2131746340, null);
                                        ce ceVar2 = alertDialog$Builder2.a;
                                        ceVar2.S = M04;
                                        ceVar2.U = jh6.M0(2131746341, null);
                                        alertDialog$Builder2.j(jh6.M0(2131745979, null), new ud() {
                                            @Override
                                            public final void p(ce ceVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fx8(profileActivity2, (byte) 0));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fx8(profileActivity2, (byte) 3));
                                                        profileActivity2.k4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                        profileActivity.showDialog(ceVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232126, jh6.M0(2131746335, null), new rb6(this, (byte) 13), false);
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
        ut1 ut1Var;
        int w0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = am.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float J1 = J1();
        d4();
        ux8 ux8Var = this.a;
        if (ux8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ux8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        w4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            ux8 ux8Var2 = this.a;
            if (this.Q1 > o2() && this.Q1 < (e2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            ux8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            I1();
            return;
        }
        int o2 = o2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (ve2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            w4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = am.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (gp9.v(J1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - am.M(21.0f));
            if (!this.G1) {
                j29 j29Var = this.u0;
                if (j29Var != null) {
                    f12 = -am.M(29.0f);
                    cu7 cu7Var = j29Var.n;
                    if (cu7Var != null && cu7Var.c) {
                        f12 = cu7Var.e.centerY();
                    }
                } else {
                    f12 = -am.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = am.m;
                } else {
                    i6 = 0;
                }
                this.b2 = am.U1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - am.M(21.0f)), J1);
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
                float w = xz6.w(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - p2(), 1.0f, 0.0f);
                this.i2 = w;
                f3 = 18.0f;
                this.c2 = (am.U1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                gy8 gy8Var = this.v0;
                if (gy8Var != null) {
                    gy8Var.invalidate();
                }
                f29 f29Var = this.w0;
                if (f29Var != null) {
                    f29Var.invalidate();
                }
                float min = Math.min(am.O(2000.0f), Math.max(am.O(1100.0f), Math.abs(this.j2))) / am.O(1100.0f);
                e2();
                boolean z3 = this.p2;
                int i8 = ru7.w4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean B2 = B2();
                            xta xtaVar = this.T0;
                            if (!B2) {
                                xtaVar.S(21);
                            } else {
                                xtaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        xta xtaVar2 = this.U0;
                        if (xtaVar2 != null) {
                            xtaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        ru7.e().k(i8, Boolean.TRUE);
                        i4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = am.V1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        gy8 gy8Var2 = this.v0;
                        if (gy8Var2 != null && !gy8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new eb4((byte) 1));
                            this.k2.setDuration((((1.0f - V12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(r63.j);
                            this.k2.setDuration(((1.0f - V12) * 250.0f) / min);
                        }
                        this.k2.addListener(new iy8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = am.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - e2()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                            f4 = (-(1.0f - this.T1)) * am.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(am.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - e2()) - am.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(q2(am.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(r2((((f14 - e2()) - am.O(10.0f)) - this.r.getBottom()) + f4));
                        V3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        ru7.e().k(i8, Boolean.TRUE);
                        i4(true);
                        xta xtaVar3 = this.T0;
                        if (xtaVar3 != null) {
                            xtaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        xta xtaVar4 = this.U0;
                        if (xtaVar4 != null) {
                            xtaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = am.V1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(r63.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((V1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(jwb.w0(jwb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof qlc;
                            dy8 dy8Var = this.f0;
                            if (z5) {
                                dy8Var.b0 = false;
                            } else {
                                dy8Var.b0 = true;
                                dy8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new iy8(this, (byte) 6));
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
                    i5 = am.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (am.p * 21.0f));
                this.f.setPivotY(ut1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = am.X1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                gy8 gy8Var3 = this.v0;
                if (gy8Var3 != null) {
                    gy8Var3.setExpandProgress(1.0f);
                }
                f29 f29Var2 = this.w0;
                if (f29Var2 != null) {
                    f29Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) am.U1(w2(), 0.0f, this.T1));
                this.Y.setTranslationX(am.U1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(am.U1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - am.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + am.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + am.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + am.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + am.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + am.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + am.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + am.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + am.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                dy8 dy8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                dy8Var2.I = f16;
                dy8Var2.J = f17;
                dy8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = jwb.w0(jwb.v8, this.A0);
                }
                aVar.L(vo2.f(this.T1, w0, -1), false);
                m1a m1aVar = this.L;
                if (m1aVar != null) {
                    m1aVar.b(vo2.f(this.T1, jwb.w0(jwb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.F6 == null) {
                        i11 = vo2.f(this.T1, jwb.w0(jwb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                l63 l63Var = this.J;
                if (l63Var != null) {
                    l63Var.a(this.T1);
                    this.f.invalidate();
                }
                l63 l63Var2 = this.K;
                if (l63Var2 != null) {
                    l63Var2.a(this.T1);
                    this.f.invalidate();
                }
                Y3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) am.U1(am.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) am.U1(am.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                V3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = am.X1(J1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    j29 j29Var2 = this.u0;
                    if (j29Var2 != null) {
                        f5 = j29Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = am.U1(f5, 96.0f, J1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - J1;
                }
                sw8 sw8Var = this.a0;
                if (sw8Var != null) {
                    if (this.G1) {
                        sw8Var.setAlpha(this.T1);
                    } else {
                        sw8Var.setAlpha(f6);
                    }
                }
                gy8 gy8Var4 = this.v0;
                if (gy8Var4 != null) {
                    gy8Var4.invalidate();
                }
                f29 f29Var3 = this.w0;
                if (f29Var3 != null) {
                    f29Var3.r = this.G1;
                    float l = Utilities.l((J1 - 0.3f) / 0.7f);
                    if (f29Var3.n != l) {
                        f29Var3.n = l;
                        f29Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = am.U1(t2(0), 1.12f, J1);
                } else {
                    f7 = (0.12f * J1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    iy8 iy8Var = this.v6;
                    valueAnimator4.removeListener(iy8Var);
                    this.k2.addListener(iy8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    d2();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M = (((this.c2 * 100.0f) / 42.0f) * am.M(42.0f)) - am.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + am.M(16.0f) + M);
                    this.i0.setTranslationY(this.Y.getY() + am.M(-10.0f) + M);
                    this.j0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                    this.j0.setTranslationY(this.Y.getY() + am.M(26.5f) + M);
                    this.k0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                    this.k0.setTranslationY(this.Y.getY() + am.M(24.0f) + M);
                    this.l0.setTranslationX(this.Y.getX() + am.M(28.0f) + M);
                    this.l0.setTranslationY(this.Y.getY() + am.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = am.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight());
                if (this.G1) {
                    f8 = this.T1;
                } else {
                    f8 = J1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = ah4.A(1.0f, this.T1, 0.0f, (am.M(7.0f) * J1) + am.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(am.p * 11.0f)) * J1) + f18 + am.M(24.0f);
                if (this.G1) {
                    f9 = (this.C6 - am.M(109.0f)) + am.M(48.0f);
                } else {
                    f9 = -am.O(46.0f);
                }
                f09 f09Var = this.Y6;
                if (f09Var != null) {
                    f09Var.setAlpha((int) (255.0f * J1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = am.U1(t2(1), 1.0f, J1);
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
                    min2 = am.U1(u2(f9, 0, this.f), min2, J1);
                    min3 = am.U1(u2(f9, 1, this.r), min3, J1);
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
                if (am.R1()) {
                    i4 = am.M(490.0f);
                } else {
                    i4 = am.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - am.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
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
        zf9 zf9Var;
        View view;
        if ((this.J0 || (!am.R1() && !this.o2)) && this.f0.getImageReceiver().E() && !am.D1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                zf9Var = null;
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
                ux8 ux8Var = this.a;
                View G = ux8Var.G(view);
                if (G != null) {
                    zf9Var = ux8Var.U(G);
                }
                if (zf9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(zf9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), r63.h);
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
        if (!this.q1 && ve2.c0(this.F2)) {
            pw7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new sg2(notificationsController, -this.f1, new lx8(this, (byte) 0), (byte) 6));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.K6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.ji));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.h8));
        hashSet.add(Integer.valueOf(jwb.qi));
        hashSet.add(Integer.valueOf(jwb.ki));
        hashSet.add(Integer.valueOf(jwb.gd));
        hashSet.add(Integer.valueOf(jwb.f8));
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
        vz8 vz8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((vz8Var = this.N) != null && (valueAnimator = vz8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        h09 h09Var = this.d1;
        if (h09Var != null) {
            h09Var.F.setTranslate(0.0f, this.b2 - h09Var.y);
            h09 h09Var2 = this.d1;
            RadialGradient radialGradient = h09Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(h09Var2.F);
            }
            this.d1.invalidate();
        }
        Z3();
        S3();
        l4();
    }

    public final boolean c2() {
        iq5 iq5Var;
        if (this.J1 != 0 && (iq5Var = this.parentLayout) != null && iq5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof hw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void c3(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !li7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new rb6(this, (byte) 28), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ck.r(this, false, chat, X1, z2, true, false, true, new px8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                }
            } else if (this.l1) {
                ck.g0(this, this.e1, X1, null, this.E2, false, null, new ig1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = jh6.M0(2131753678, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.a0("AreYouSureBlockContact2", null, 2131754104, px2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(jh6.M0(2131753679, null), new tw8(this, (byte) 11));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, this.A0);
                }
            }
        }
    }

    public final void c4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        j29 j29Var = this.u0;
        float f = 1.0f;
        if (z) {
            j29Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            j29 j29Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            j29Var2.setVisibility(i);
        } else {
            j29Var.setHideProgress(this.d2);
        }
        gy8 gy8Var = this.v0;
        if (gy8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = am.U1(1.0f, 0.0f, am.A1(f2, 0.0f, 0.5f));
            }
            gy8Var.setAlpha(f);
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
    public final ye9 d() {
        return this.a;
    }

    public final void d2() {
        if (this.a == null) {
            return;
        }
        float h = kq1.h(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = h;
        if (this.G1) {
            h = am.U1(this.C6, h, this.T1);
            this.a2 = h;
        }
        this.Y.setTranslationX(h);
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
                gtc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            te2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    p16.y0(getParentActivity(), -chat.id, accountInstance, new zb8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            gtc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void d4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float J1 = 1.0f - ((1.0f - J1()) * this.simpleActionBar.getActionModeFactor());
            f6a f6aVar = this.Z;
            if (f6aVar != null && this.R1 != J1) {
                this.R1 = J1;
                f6aVar.invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        uz8 uz8Var;
        boolean z;
        iq5 iq5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        ux8 ux8Var;
        ux8 ux8Var2;
        ie9 ie9Var;
        if (i != ru7.G5 && i != ru7.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = li7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        p4(true);
                    }
                    if ((intValue & 1024) != 0 && (ux8Var2 = this.a) != null && (ie9Var = (ie9) ux8Var2.M(this.H3, false)) != null) {
                        this.d.t(ie9Var, this.H3);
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
                    if (objArr3 != null && (ux8Var = this.a) != null) {
                        int childCount = ux8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof ajc) {
                                ((ajc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == ru7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    n4(true);
                    p4(false);
                }
            } else if (i != ru7.N && i != ru7.d1) {
                if (i == ru7.c0) {
                    if (this.j1) {
                        am.f3(new bk8(this, objArr, (byte) 26));
                    }
                } else if (i == ru7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        k4(false, false);
                        m54 m54Var = this.Y1;
                        if (m54Var != null) {
                            m54Var.i();
                        }
                    }
                } else if (i == ru7.i0) {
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
                } else if (i == ru7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && ve2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = li7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            sx8 sx8Var = this.O;
                            if (sx8Var != null) {
                                sx8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    R1(false);
                                }
                            }
                            gy8 gy8Var = this.v0;
                            if (gy8Var != null && (chatFull3 = this.v2) != null) {
                                gy8Var.setStories(chatFull3.stories);
                            }
                            f29 f29Var = this.w0;
                            if (f29Var != null) {
                                f29Var.c();
                            }
                            dy8 dy8Var = this.f0;
                            if (dy8Var != null) {
                                dy8Var.setHasStories(Y2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = o21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                sw8 sw8Var = this.a0;
                                if (sw8Var != null) {
                                    sw8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == ru7.V) {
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
                        ey8 ey8Var = this.o0;
                        if (ey8Var != null && !this.q1) {
                            ey8Var.setChatInfo(this.v2);
                        }
                        k4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            R1(true);
                        }
                        m54 m54Var2 = this.Y1;
                        if (m54Var2 != null) {
                            m54Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            i2(true);
                        }
                        T3();
                        v4();
                        gy8 gy8Var2 = this.v0;
                        if (gy8Var2 != null && (chatFull = this.v2) != null) {
                            gy8Var2.setStories(chatFull.stories);
                        }
                        f29 f29Var2 = this.w0;
                        if (f29Var2 != null) {
                            f29Var2.c();
                        }
                        dy8 dy8Var2 = this.f0;
                        if (dy8Var2 != null) {
                            dy8Var2.setHasStories(Y2());
                        }
                        sx8 sx8Var2 = this.O;
                        if (sx8Var2 != null) {
                            sx8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == ru7.s) {
                    removeSelfFromStack(true);
                } else if (i == ru7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (iq5Var = this.parentLayout) != null && iq5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == ru7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        k4(false, false);
                    }
                } else if (i == ru7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        p3b p3bVar = this.T;
                        if (p3bVar != null) {
                            p3bVar.set(userFull.stars_rating);
                        }
                        gy8 gy8Var3 = this.v0;
                        if (gy8Var3 != null) {
                            gy8Var3.setStories(this.w2.stories);
                        }
                        f29 f29Var3 = this.w0;
                        if (f29Var3 != null) {
                            f29Var3.c();
                        }
                        dy8 dy8Var3 = this.f0;
                        if (dy8Var3 != null) {
                            dy8Var3.setHasStories(Y2());
                        }
                        sx8 sx8Var3 = this.O;
                        if (sx8Var3 != null) {
                            sx8Var3.setUserInfo(this.w2);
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
                            sx8 sx8Var4 = this.O;
                            if (sx8Var4 != null) {
                                sx8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                wqa wqaVar = this.R;
                                if (wqaVar == null || wqaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    Z2(true);
                                }
                            }
                        }
                        T3();
                        v4();
                        if (this.x2 == null && !D2()) {
                            t09 t09Var = new t09(this.currentAccount);
                            this.x2 = t09Var;
                            rb6 rb6Var = new rb6(this, (byte) 19);
                            if (t09Var.c) {
                                rb6Var.run();
                            } else {
                                t09Var.h.add(rb6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!D2()) {
                            k09 k09Var = this.z2;
                            k09 c = k09.c(this.currentAccount, this.w2, k09Var);
                            this.z2 = c;
                            if (c != k09Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                rb6 rb6Var2 = new rb6(this, (byte) 20);
                                if (c.b) {
                                    rb6Var2.run();
                                } else {
                                    c.h.add(rb6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean y2 = y2();
                            xta xtaVar = this.T0;
                            if (y2) {
                                xtaVar.S(44);
                            } else {
                                xtaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != ru7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                ca7 ca7Var = (ca7) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = ca7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (uz8Var = this.d) != null) {
                                        uz8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == ru7.n4) {
                        ux8 ux8Var3 = this.a;
                        if (ux8Var3 != null) {
                            ux8Var3.m1();
                        }
                    } else if (i == ru7.C4) {
                        k4(false, false);
                    } else if (i == ru7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        q4();
                        uz8 uz8Var2 = this.d;
                        if (uz8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                uz8Var2.f();
                            }
                        }
                    } else if (i == ru7.v5) {
                        if (this.q1) {
                            p4(false);
                        }
                    } else if (i == ru7.F1) {
                        e09 e09Var = this.e;
                        if (e09Var != null) {
                            e09Var.c = e09.I(this);
                            this.e.w.clear();
                            this.e.K();
                            e09 e09Var2 = this.e;
                            e09Var2.J(e09Var2.E);
                        }
                    } else if (i == ru7.e0) {
                        p4(false);
                    } else if (i != ru7.A5 && i != ru7.K5) {
                        if (i == ru7.l3) {
                            xta xtaVar2 = this.T0;
                            if (xtaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                xtaVar2.Q(20, z3);
                            }
                            W3();
                        } else if (i == ru7.k5) {
                            W3();
                        } else if (i == ru7.B3) {
                            k4(false, false);
                        } else if (i == ru7.F3) {
                            k4(false, false);
                        } else if (i == ru7.G3) {
                            k4(false, false);
                        } else if (i == ru7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                iq5 iq5Var2 = this.parentLayout;
                                if (iq5Var2 != null && iq5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == ru7.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                q4();
                                W();
                                uz8 uz8Var3 = this.d;
                                if (uz8Var3 != null) {
                                    uz8Var3.f();
                                }
                            }
                        } else if (i == ru7.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !D2()) {
                                if (this.N4 < 0) {
                                    q4();
                                    W();
                                    uz8 uz8Var4 = this.d;
                                    if (uz8Var4 != null) {
                                        uz8Var4.f();
                                    }
                                    am.f3(new rb6(this, (byte) 21));
                                    return;
                                }
                                sx8 sx8Var5 = this.O;
                                if (sx8Var5 != null) {
                                    sx8Var5.S1(true);
                                }
                            }
                        } else if (i == ru7.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                q4();
                                W();
                                ux8 ux8Var4 = this.a;
                                if (ux8Var4 != null && ux8Var4.e0()) {
                                    this.a.post(new rb6(this, (byte) 22));
                                    return;
                                }
                                uz8 uz8Var5 = this.d;
                                if (uz8Var5 != null) {
                                    uz8Var5.f();
                                }
                            }
                        } else if (i == ru7.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                vn6 vn6Var = this.C1;
                                if (vn6Var != null && (chatParticipant = (TLRPC.ChatParticipant) vn6Var.f(longValue5)) != null) {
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
                                        am.Y3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        dy8 dy8Var4 = this.f0;
                        if (dy8Var4 != null) {
                            dy8Var4.setHasStories(Y2());
                            this.f0.setRoundRadiusForExpand((int) am.U1(w2(), 0.0f, this.l2));
                        }
                        gy8 gy8Var4 = this.v0;
                        if (gy8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                gy8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                gy8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                R1(true);
            }
        } else if (ve2.R(li7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new jn0((byte) 21), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        lt5 lt5Var = this.r0;
        if (lt5Var != null && lt5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        lt5 lt5Var = this.r0;
        if ((lt5Var == null || dialog != lt5Var.c) && super.dismissDialogOnPause(dialog)) {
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
        return am.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void e3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && rjc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                j10.v(jh6.a0(null, null, 2131743316, fi3.s(a())), m41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            zl5.h.a();
        }
        showDialog(new a35(getParentActivity(), this.currentAccount, a(), null, null));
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
                a = i2f.a(1.0f - (this.Q1 / e2), 0.0f, 1.0f);
            } else {
                a = i2f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            fy8 fy8Var = this.r;
            if (fy8Var != null) {
                fy8Var.setTextColor(this.Y5);
            }
            X3();
            if (z3) {
                ru7.e().k(ru7.w4, Boolean.TRUE);
            }
            h09 h09Var = this.d1;
            if (h09Var != null) {
                h09Var.invalidate();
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
        if (imageReceiver.t() instanceof qlc) {
            return ((qlc) imageReceiver.t()).a.a();
        }
        return am.p(this.f0.getImageReceiver().n());
    }

    public final void f3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new jx6(this, z, zArr, (byte) 15), new tg(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        ru7.e().k(ru7.N4, new Object[0]);
    }

    public final void f4() {
        int i;
        sx8 sx8Var = this.O;
        if (sx8Var != null && this.s6 != 0) {
            int i2 = 0;
            if (sx8Var.isAttachedToWindow()) {
                if (this.H5) {
                    i = am.M(44.0f);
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
                    if (ve2.T(this.F2)) {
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
                        z10 = ve2.w(4, this.F2);
                        if (ve2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && ve2.h(this.F2)) {
                            z11 = true;
                        }
                        if (ve2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!ve2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((ve2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && ve2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!ve2.h(chat) && (!z7 || !ve2.w(25, this.F2))) {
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
                        uw8 uw8Var = new uw8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof ye9) {
                            drawable = ((ye9) view.getParent()).a1(view, false);
                        } else {
                            drawable = null;
                        }
                        uz5 K = uz5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232123, jh6.M0(2131745251, null), new vw8(this, X1, (byte) 0), !z4);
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
                        K.l(i4, jh6.M0(i2, null), new s37(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751263;
                        } else {
                            i3 = 2131745197;
                        }
                        K.l(2131232059, jh6.M0(i3, null), new ok8(uw8Var, (byte) 17), z10);
                        K.l(2131232286, jh6.M0(2131752515, null), new w78(this, channelParticipant2, chatParticipant, X1, uw8Var, (byte) 9), z12);
                        K.m(2131232338, new bk8(this, chatParticipant, (byte) 19), jh6.M0(2131748785, null), z13, true);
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
                int w0 = jwb.w0(jwb.a7, this.A0);
                float g2 = g2();
                if (g2 > 0.0f) {
                    Bitmap bitmap = this.G5.a;
                    if (bitmap == null) {
                        pixel = 0;
                    } else {
                        pixel = bitmap.getPixel(bitmap.getWidth() / 2, 0);
                    }
                    w0 = vo2.f(g2, w0, pixel);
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
            sx8 sx8Var = this.O;
            z = (sx8Var != null && sx8Var.getParent() == this.a && this.O.isAttachedToWindow()) ? false : false;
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
    public final vk8 getCloseIntoObject() {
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
    public final ewb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        b20 b20Var = new b20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            arrayList.addAll(sx8Var.getThemeDescriptions());
        }
        arrayList.add(new jxb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        arrayList.add(new jxb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (ixb) null, jwb.d8));
        arrayList.add(new jxb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.li));
        arrayList.add(new jxb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.mi));
        arrayList.add(new jxb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ni));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.x6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.o6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.u6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.v6));
        arrayList.add(new jxb(this.a, 0, new Class[]{zja.class}, new String[]{"detailTextView"}, (Drawable[]) null, (ixb) null, jwb.z6));
        int i = jwb.Hi;
        arrayList.add(new jxb(this.a, 0, new Class[]{zja.class}, new String[]{"yesButton"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.Di;
        arrayList.add(new jxb(this.a, 131072, new Class[]{zja.class}, new String[]{"yesButton"}, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.Fi;
        arrayList.add(new jxb(this.a, 196608, new Class[]{zja.class}, new String[]{"yesButton"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.a, 0, new Class[]{zja.class}, new String[]{"noButton"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.a, 131072, new Class[]{zja.class}, new String[]{"noButton"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.a, 196608, new Class[]{zja.class}, new String[]{"noButton"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        arrayList.add(new jxb(this.a, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, jwb.n6));
        boolean z = this.o6;
        ut1 ut1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new jxb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (ixb) null, jwb.Dj));
            arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (ixb) null, jwb.d6));
            return arrayList;
        }
        arrayList.add(new jxb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (ixb) null, jwb.pi));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (ixb) null, jwb.oi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return jwb.w0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        ewb ewbVar = this.A0;
        if (ewbVar != null) {
            drawable = ewbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final nm h2(long j) {
        if (this.H == null) {
            nm nmVar = new nm(am.M(17.0f), 2, this.f, false);
            this.H = nmVar;
            int M = am.M(1.0f);
            nmVar.J = 0;
            nmVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nm nmVar2 = this.H;
        if (i != 0) {
            nmVar2.j(j, false);
        } else {
            nmVar2.g(null, false);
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
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, rjc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", rjc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, ve2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", ve2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, jh6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void h4() {
        if (this.simpleActionBar != null && this.a6 != null) {
            q09 q09Var = this.f6;
            if (q09Var != null) {
                float n2 = n2();
                if (q09Var.n != n2) {
                    q09Var.n = n2;
                    q09Var.b();
                }
                q09 q09Var2 = this.f6;
                float g2 = g2();
                if (q09Var2.o != g2) {
                    q09Var2.o = g2;
                    q09Var2.b();
                }
            }
            int f = vo2.f(Math.max(this.U5, this.n6), this.W5, j2(jwb.G6));
            if (this.Z5 != f) {
                this.Z5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int b2 = this.b6.b2();
            if (this.h6 != b2) {
                this.h6 = b2;
                this.simpleActionBar.h0();
            }
        }
    }

    public final void i2(boolean z) {
        vn6 vn6Var;
        final int i;
        if (!this.B1 && (vn6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (vn6Var.m() != 0 && z) {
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
                    am.g3(new xw8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
            presentFragment(new r79(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (rjc.c(this.w2)) {
                j10.v(jh6.a0(null, null, 2131743316, fi3.s(this.e1)), m41.b0(this), 2131624012, 36);
            } else {
                showDialog(new a35(getParentActivity(), this.currentAccount, this.e1, null, null));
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
        sx8 sx8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.o6 && ((sx8Var = this.O) == null || !sx8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            xta xtaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            G3(xtaVar, z3, z);
            xta xtaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            G3(xtaVar2, z4, z);
            xta xtaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            G3(xtaVar3, z5, z);
            sx8 sx8Var2 = this.O;
            if (sx8Var2 != null && sx8Var2.J != null && sx8Var2.h0(sx8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            xta xtaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            G3(xtaVar4, z2, z7);
            sx8 sx8Var3 = this.O;
            if (sx8Var3 != null) {
                boolean z10 = this.o6;
                if (z && !z6) {
                    z8 = true;
                }
                if (sx8Var3.v2 != z10) {
                    sx8Var3.v2 = z10;
                    sx8Var3.C(z, z8);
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
        int w0;
        if (!this.q2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                w0 = jwb.w0(jwb.w8, this.A0);
            } else if (!this.L5 || g2() <= 0.5f) {
                if (!this.o6 && this.U5 <= 0.5f) {
                    ai7 ai7Var = this.F6;
                    if (ai7Var != null) {
                        w0 = ai7Var.d(jwb.I.o());
                    } else {
                        w0 = jwb.w0(jwb.s8, this.A0);
                    }
                } else {
                    w0 = jwb.w0(jwb.d6, this.A0);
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

    public final int j2(int i) {
        int i2;
        int w0 = jwb.w0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i != jwb.G6 && i != jwb.j5 && i != jwb.n6 && i != jwb.o6 && i != jwb.p6 && i != jwb.q6 && i != jwb.r6 && i != jwb.s6 && i != jwb.t6 && i != jwb.u6 && i != jwb.v6 && i != jwb.X8 && i != jwb.J6 && i != jwb.v8 && i != jwb.V6 && i != jwb.ui && i != jwb.Xc && i != jwb.Xl && i != jwb.zi && i != jwb.xi && i != jwb.u7 && i != jwb.t7 && i != jwb.w7 && i != jwb.Wl) {
                i2 = -922746881;
                if (i != jwb.o9 && i != jwb.p9 && i != jwb.m9 && i != jwb.x7) {
                    if (i != jwb.ji && i != jwb.ce && i != jwb.Ji) {
                        if (i != jwb.Ce && i != jwb.K6) {
                            if (i == jwb.M6) {
                                i2 = 1090519039;
                            } else if (i == jwb.c7) {
                                i2 = 452984831;
                            } else if (i == jwb.yi) {
                                i2 = 352321535;
                            } else if (i == jwb.e7) {
                                i2 = 268435455;
                            } else if (i == jwb.ti) {
                                i2 = -1275068417;
                            } else if (i == jwb.l8) {
                                i2 = -4655688;
                            } else if (i == jwb.p7) {
                                i2 = -18248;
                            } else if (i != jwb.L6 && i != jwb.I6) {
                                if (i != jwb.y6 && i != jwb.z6 && i != jwb.A6 && i != jwb.B6 && i != jwb.C6 && i != jwb.D6 && i != jwb.E6 && i != jwb.F6 && i != jwb.H6 && i != jwb.m6 && i != jwb.p5 && i != jwb.q5 && i != jwb.r5 && i != jwb.g9 && i != jwb.q9 && i != jwb.f7) {
                                    if (i == jwb.d7) {
                                        i2 = 620756991;
                                    } else if (i != jwb.i6 && i != jwb.j6) {
                                        if (i != jwb.G8 && i != jwb.Ai) {
                                            if (i == jwb.a6) {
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

    public final void j3() {
        boolean z;
        z99 z99Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = djc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    lt5 lt5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lt5Var.n(z, new rb6(this, (byte) 25), new uh8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    sw8 sw8Var = this.a0;
                    if (sw8Var != null) {
                        pw8 i = sw8.i(14, sw8Var.a);
                        if (i != null && (z99Var = i.k) != null) {
                            z99Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    btb btbVar = this.N2;
                    if (btbVar != null) {
                        btbVar.getImageView().d();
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
            if (rjc.p(X1) != null) {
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
                i2 = 2131746278;
            } else {
                i2 = 2131746277;
            }
            c8Var2.setText(jh6.M0(i2, null));
            c8 c8Var3 = this.W0;
            if (rjc.p(X1) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final nm k2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            nm nmVar = new nm(am.M(24.0f), 2, this.f, false);
            this.G = nmVar;
            if (this.H0) {
                nmVar.a();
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
        Bundle k = ku2.k("addToGroup", true);
        k.putLong("chatId", this.F2.id);
        ei5 ei5Var = new ei5(k);
        TLRPC.ChatFull chatFull = this.v2;
        ei5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            vn6 vn6Var = new vn6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                vn6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ei5Var.K = vn6Var;
        }
        ei5Var.y = new tw8(this, (byte) 9);
        presentFragment(ei5Var);
    }

    public final void k4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                n4(false);
            }
            q4();
        } else if (!z2 && this.a.isInLayout()) {
            ux8 ux8Var = this.a;
            if (!ux8Var.H) {
                return;
            }
            ux8Var.post(new cb8((byte) 2, this, z));
        } else {
            fz8 fz8Var = new fz8(this);
            fz8Var.a = this.O2;
            fz8Var.e(fz8Var.b);
            ArrayList arrayList = fz8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = fz8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            fz8Var.f = this.x4;
            fz8Var.g = this.y4;
            if (z) {
                n4(false);
            }
            u3();
            q4();
            fz8Var.e(fz8Var.c);
            try {
                m58.a(fz8Var, true).c(this.d);
            } catch (Exception e) {
                lf4.g(e, true);
                this.d.f();
            }
            int i = this.J6;
            if (i >= 0) {
                this.c.g1(i, this.K6 - this.a.getPaddingTop());
            }
            am.Y3(this.a);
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
                i = am.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.G1;
            if (z && this.J1 == 2 && this.Y != null) {
                this.c0.setAlpha(this.T1);
                this.c0.f(am.M(74.0f) + this.a.getMeasuredWidth(), e2() - am.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + am.M(74.0f);
            float min = Math.min(e2(), M - f);
            this.c0.f(M - min, min - am.M(74.0f));
        }
    }

    public final int m2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = am.m;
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
                if (!am.R1() && z) {
                    ru7 notificationCenter = getNotificationCenter();
                    int i = ru7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                hw1 hw1Var = new hw1(bundle);
                rx6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                hw1Var.ea = document;
                hw1Var.fa = false;
                presentFragment(hw1Var, z);
                if (am.R1() && !this.J0) {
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
                presentFragment(new hw1(bundle));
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
                i2 = ah4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = ah4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new cp1(arrayList, (byte) 1))));
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            am.Y3(this.a);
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
                vy8 vy8Var = new vy8(3, (byte) 0);
                vy8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                vy8Var.V0 = false;
                vy8Var.H0(new ca7(djc.t0, tL_message, false, false));
                presentFragment(vy8Var);
                return;
            }
            boolean z2 = o21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void o4() {
        CharSequence charSequence;
        fy8 fy8Var = this.r;
        if (fy8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (fy8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                Z2(false);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        sx8 sx8Var;
        zoa zoaVar;
        if (super.onBackPressed(z)) {
            sx8 sx8Var2 = this.O;
            if (sx8Var2 != null && (zoaVar = sx8Var2.L0) != null && zoaVar.p0) {
                if (z) {
                    Q3();
                    return false;
                }
            } else if (sx8Var2 != null && sx8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = jh6.M0(2131745934, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131745935, null);
                            alertDialog$Builder.j(jh6.M0(2131751365, null), new tw8(this, (byte) 7));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (sx8Var = this.O) != null && sx8Var.F1) {
                if (z) {
                    sx8Var.F(true);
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
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            sx8Var.onConfigurationChanged(configuration);
        }
        z2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - o2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 9));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ux8 ux8Var = this.a;
        if (ux8Var != null) {
            ux8Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            sx8Var.P0();
        }
        wqa wqaVar = this.R;
        if (wqaVar != null) {
            wqaVar.b(this);
        }
        wqa wqaVar2 = this.R;
        if (wqaVar2 != null) {
            wqaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.s);
        getNotificationCenter().n(this, ru7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ru7.v5);
        getNotificationCenter().n(this, ru7.F1);
        getNotificationCenter().n(this, ru7.e0);
        getNotificationCenter().n(this, ru7.A5);
        getNotificationCenter().n(this, ru7.K5);
        getNotificationCenter().n(this, ru7.l3);
        getNotificationCenter().n(this, ru7.k5);
        getNotificationCenter().n(this, ru7.B3);
        getNotificationCenter().n(this, ru7.F3);
        getNotificationCenter().n(this, ru7.G3);
        getNotificationCenter().n(this, ru7.A1);
        getNotificationCenter().n(this, ru7.i3);
        getNotificationCenter().n(this, ru7.J3);
        getNotificationCenter().n(this, ru7.Z3);
        getNotificationCenter().n(this, ru7.a4);
        ru7.e().n(this, ru7.n4);
        ey8 ey8Var = this.o0;
        if (ey8Var != null) {
            ey8Var.K();
        }
        w09 w09Var = this.n0;
        if (w09Var != null) {
            w09Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, ru7.u1);
            getNotificationCenter().n(this, ru7.N);
            getNotificationCenter().n(this, ru7.c0);
            getNotificationCenter().n(this, ru7.a0);
            getNotificationCenter().n(this, ru7.i0);
            getNotificationCenter().n(this, ru7.F0);
            getNotificationCenter().n(this, ru7.G0);
            getNotificationCenter().n(this, ru7.m0);
            ru7.e().n(this, ru7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            ru7.e().n(this, ru7.G5);
            getNotificationCenter().n(this, ru7.s3);
            getNotificationCenter().n(this, ru7.V);
            getNotificationCenter().n(this, ru7.i1);
            getNotificationCenter().n(this, ru7.x2);
            getNotificationCenter().n(this, ru7.d1);
        }
        dy8 dy8Var = this.f0;
        if (dy8Var != null) {
            dy8Var.setImageDrawable(null);
        }
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.c();
        }
        jy8 jy8Var = this.Z4;
        if (jy8Var != null) {
            jy8Var.c();
        }
        k09 k09Var = this.z2;
        if (k09Var != null && this.y2) {
            k09Var.b(true);
            this.z2 = null;
        }
        s71 s71Var = this.D5;
        if (s71Var != null) {
            this.D5 = null;
            am.f3(s71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        kpa kpaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.i();
        }
        m54 m54Var = this.Y1;
        if (m54Var != null) {
            m54Var.g();
        }
        sx8 sx8Var = this.O;
        if (sx8Var != null && (kpaVar = sx8Var.W) != null) {
            kpaVar.e = false;
            if (kpaVar.c != null) {
                kpaVar.a.onPause();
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
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.j(i, strArr, iArr);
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
                    te2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    gtc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                gtc.h(getParentActivity(), null, i);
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
            gtc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        gtc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        ly8 ly8Var;
        super.onResume();
        sx8 sx8Var = this.O;
        if (sx8Var != null) {
            sx8Var.e1 = true;
            jpa jpaVar = sx8Var.K;
            if (jpaVar != null) {
                jpaVar.f();
            }
            rqa rqaVar = sx8Var.N;
            if (rqaVar != null) {
                rqaVar.f();
            }
            sqa sqaVar = sx8Var.M;
            if (sqaVar != null) {
                sqaVar.X(false);
            }
            for (int i = 0; i < sx8Var.n0.length; i++) {
                sx8Var.P(i);
            }
            kpa kpaVar = sx8Var.W;
            if (kpaVar != null) {
                kpaVar.e = true;
                if (kpaVar.c != null) {
                    kpaVar.a.onResume();
                }
            }
        }
        z2();
        uz8 uz8Var = this.d;
        if (uz8Var != null) {
            this.X4 = true;
            uz8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (ly8Var = this.U) != null && ly8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.k();
            setParentActivityTitle(jh6.M0(2131745145, null));
        }
        p4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 9));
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
        m54 m54Var = this.Y1;
        if (m54Var != null) {
            m54Var.a();
        }
        j4();
        Z2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(jwb.w0(jwb.i6, this.A0));
            R3();
            u4();
            H1();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        qta qtaVar;
        if (z && (qtaVar = this.simpleActionBar) != null) {
            qtaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        p3b p3bVar = this.T;
                        if (p3bVar != null) {
                            p3bVar.setParentExpanded(0.0f);
                        }
                        sw8 sw8Var = this.a0;
                        if (sw8Var != null) {
                            sw8Var.setParentExpanded(0.0f);
                        }
                        B3(0.0f);
                        s29 s29Var = this.c0;
                        if (s29Var != null) {
                            s29Var.setParentExpanded(0.0f);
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
            ly8 ly8Var = this.U;
            if (ly8Var != null && ly8Var.getVisibility() == 0) {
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
        ly8 ly8Var = this.U;
        if (ly8Var != null && ly8Var.getVisibility() == 0) {
            ly8 ly8Var2 = this.U;
            if (z) {
                ly8Var2.setAlpha(1.0f - f);
            } else {
                ly8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        f09 f09Var;
        ImageView imageView;
        sw8 sw8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (sw8Var = this.a0) != null) {
            ArrayList arrayList = sw8Var.a;
            if (sw8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    pw8 pw8Var = (pw8) arrayList.get(i);
                    z99 z99Var = pw8Var.k;
                    if (z99Var != null) {
                        if (pw8Var.a == 15) {
                            z99Var.I(14);
                        } else {
                            z99Var.I(0);
                        }
                        pw8Var.k.start();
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
                    sw8 sw8Var2 = this.a0;
                    if (sw8Var2 != null) {
                        this.w6[3] = sw8Var2.getAlpha();
                    }
                    f29 f29Var = this.w0;
                    if (f29Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = f29Var.h;
                        fArr2[5] = f29Var.n;
                    }
                    if (this.Y6 != null) {
                        this.w6[6] = f09Var.getAlpha();
                    }
                    this.w6[7] = this.f.getScaleX();
                    this.w6[8] = this.f.getTranslationY();
                    this.w6[9] = this.r.getTranslationY();
                    this.w6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.w6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.w6[13] = this.r.getTranslationX();
                    xl5 xl5Var = this.a7;
                    if (xl5Var != null) {
                        xl5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{ru7.r, ru7.s, ru7.Y, ru7.Z, ru7.G0, ru7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{ru7.r, ru7.s, ru7.Y, ru7.Z, ru7.w4}, this.T4, true);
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
            return am.M(168.0f);
        }
        return am.M(152.0f);
    }

    public final void p3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        py8 py8Var = new py8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        py8Var.Y0 = new ry8(this, i, chatParticipant, z, zArr);
        presentFragment(py8Var);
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
        p3b p3bVar = this.T;
        if (p3bVar != null) {
            f4 = p3bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (v2() + this.u5) * l) + ah4.A(1.0f, l, f2 * f4, f);
    }

    public final void q3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof hw1) {
                    finishFragment();
                    ((hw1) eVar).a0.K1(null, str, false, false);
                }
            }
        } else {
            am3 am3Var = new am3(null);
            am3Var.p2 = str;
            presentFragment(am3Var);
        }
    }

    public final void q4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.q4():void");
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
            f3 = this.T.getVisibilityFactor() * am.M(3.0f);
        }
        return ah4.A(1.0f, l, f3, f);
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
        ye9 ye9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ye9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        f29 f29Var = this.w0;
        if (f29Var != null) {
            f29Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        gy8 gy8Var = this.v0;
        if (gy8Var != null) {
            gy8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        xta xtaVar = this.T0;
        if (xtaVar != null) {
            xtaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        gy8 gy8Var2 = this.v0;
        if (gy8Var2 != null) {
            gy8Var2.setAlpha(1.0f);
        }
        f29 f29Var2 = this.w0;
        if (f29Var2 != null) {
            f29Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        fy8 fy8Var = this.r;
        if (this.o6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fy8Var.setAlpha(f);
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
        lt5 lt5Var = this.r0;
        if (lt5Var != null) {
            lt5Var.f = bundle.getString("path");
        }
    }

    public final l63 s2() {
        l63 l63Var = this.K;
        if (l63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232317).mutate();
            this.E = mutate;
            mutate.setColorFilter(jwb.w0(jwb.oi, this.A0), PorterDuff.Mode.MULTIPLY);
            l63 l63Var2 = new l63(this.E, getParentActivity().getDrawable(2131232320).mutate());
            this.K = l63Var2;
            return l63Var2;
        }
        return l63Var;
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
            i = am.m;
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
        lt5 lt5Var = this.r0;
        if (lt5Var != null && (str = lt5Var.f) != null) {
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
        O1();
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(am.U1(u2(am.M(2.0f), 2, this.actionBar.getBackButton()), am.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            sw8 sw8Var = this.a0;
            if (sw8Var != null) {
                sw8Var.setParentExpanded(f);
            }
            B3(f);
            s29 s29Var = this.c0;
            if (s29Var != null) {
                s29Var.setParentExpanded(f);
            }
            p3b p3bVar = this.T;
            if (p3bVar != null) {
                p3bVar.setParentExpanded(f);
            }
            S3();
            l4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(am.M(48.0f) - (am.M(48.0f) * f));
        if (this.J1 != 2 || (w0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (ve2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            ewb ewbVar = this.A0;
            int[][] iArr = zc0.L;
            w0 = jwb.w0(jwb.a7, ewbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = jwb.w0(jwb.s8, this.A0);
        }
        this.d1.setBackgroundColor(vo2.f(f, vo2.o(i2, 0), w0));
        a1c a1cVar = this.m0;
        int f2 = vo2.f(f, i2, w0);
        a1cVar.k = true;
        a1cVar.b.setColor(f2);
        int i3 = -1;
        if (this.F6 != null) {
            w02 = -1;
        } else {
            if (this.e1 == 0) {
                if (ve2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            ewb ewbVar2 = this.A0;
            int[][] iArr2 = zc0.L;
            w02 = jwb.w0(jwb.g8, ewbVar2);
        }
        this.actionBar.L(vo2.f(this.T1, jwb.w0(jwb.v8, this.A0), w02), false);
        if (this.F6 == null) {
            i3 = jwb.w0(jwb.ki, this.A0);
        }
        int w04 = jwb.w0(jwb.A8, this.A0);
        ut1 ut1Var = this.f;
        if (ut1Var != null && this.J1 != 2) {
            ut1Var.setTextColor(vo2.f(f, w04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            w03 = jwb.w0(jwb.qi, this.A0);
        } else {
            if (this.e1 == 0) {
                if (ve2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            ewb ewbVar3 = this.A0;
            int[][] iArr3 = zc0.L;
            w03 = jwb.w0(jwb.h8, ewbVar3);
        }
        if (zArr[0]) {
            i = jwb.pa;
        } else {
            i = jwb.B8;
        }
        int w05 = jwb.w0(i, this.A0);
        fy8 fy8Var = this.r;
        if (fy8Var != null && this.J1 != 2) {
            fy8Var.setTextColor(vo2.f(f, w05, G1(w03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        ewb ewbVar4 = this.A0;
        int[][] iArr4 = zc0.L;
        int w06 = jwb.w0(jwb.p8[zc0.d(j)], ewbVar4);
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
        Z2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        oz8 oz8Var = this.B6;
        if (oz8Var != null) {
            oz8Var.invalidate();
        }
        if (a() > 0) {
            dy8 dy8Var = this.f0;
            if (dy8Var != null) {
                dy8Var.setProgressToStoriesInsets(this.T1);
            }
            gy8 gy8Var = this.v0;
            if (gy8Var != null) {
                gy8Var.setProgressToStoriesInsets(this.T1);
            }
            f29 f29Var = this.w0;
            if (f29Var != null) {
                f29Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(iq5 iq5Var) {
        super.setParentLayout(iq5Var);
        m54 m54Var = this.Y1;
        if (m54Var != null) {
            m54Var.g();
            this.Y1 = null;
        }
        if (iq5Var != null && iq5Var.getParentActivity() != null) {
            this.Y1 = new m54(iq5Var.getParentActivity().getWindow(), new tw8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        long j = ((yk7) arrayList.get(0)).a;
        Bundle k = ku2.k("scrollToTopOnResume", true);
        if (fi3.B(j)) {
            k.putInt("enc_id", (int) (4294967295L & j));
        } else if (fi3.D(j)) {
            k.putLong("user_id", j);
        } else if (fi3.y(j)) {
            k.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(k, am3Var, null, null)) {
            return false;
        }
        ru7 notificationCenter = getNotificationCenter();
        int i3 = ru7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new hw1(k), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(gfa.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            ifa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float t2(int i) {
        View subtitleTextView;
        kua kuaVar;
        r02 r02Var = this.m5;
        if (r02Var != null && !(r02Var instanceof hw1) && r02Var.r() != null) {
            aa2 r = this.m5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                kuaVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                kuaVar = this.r;
            }
            float textSize = kuaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof kua) && textSize > 0.0f) {
                return ((kua) subtitleTextView).getPaint().getTextSize() / textSize;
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
            U1 = j10.z(f, 72.0f, 24.0f, 42.0f);
        } else {
            U1 = am.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = am.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((am.O(8.0f) + (am.M(42.0f) * U1)) * f) + ((float) Math.floor(translationY + (gp9.v(f, 1.0f, currentActionBarHeight, i) - (am.p * 21.0f))));
        this.f2 = (am.M(7.0f) * f) + am.M(1.3f) + O;
        this.h2 = (((float) Math.floor(am.p * 11.0f)) * f) + O + am.M(24.0f);
    }

    public final void t4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.v0 != null || this.w0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = am.m;
            } else {
                f = 0.0f;
            }
            int M = am.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            gy8 gy8Var = this.v0;
            boolean z3 = false;
            if (gy8Var != null) {
                float y = kq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - gy8Var.g0) <= 0.1f && Math.abs(menuPillLeft - gy8Var.h0) <= 0.1f && Math.abs(y - gy8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                gy8Var.g0 = right;
                gy8Var.h0 = menuPillLeft;
                if (z) {
                    gy8Var.n0.e(true, menuPillLeft);
                }
                gy8Var.i0 = y;
                if (z2) {
                    gy8Var.invalidate();
                }
            }
            f29 f29Var = this.w0;
            if (f29Var != null) {
                float y2 = kq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int p2 = p2();
                if (Math.abs(right - f29Var.w) > 0.1f || Math.abs(menuPillLeft - f29Var.x) > 0.1f || Math.abs(y2 - f29Var.y) > 0.1f) {
                    z3 = true;
                }
                f29Var.w = right;
                f29Var.x = menuPillLeft;
                if (z) {
                    f29Var.G.e(true, menuPillLeft);
                }
                f29Var.y = y2;
                f29Var.F = p2 + y2;
                if (z3) {
                    f29Var.invalidate();
                }
            }
        }
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    public final float u2(float f, int i, View view) {
        View D;
        float left;
        int paddingLeft;
        r02 r02Var = this.m5;
        if (r02Var != null && !(r02Var instanceof hw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            aa2 r = this.m5.r();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (r != null) {
                    view2 = r.getTitleTextView();
                }
            } else if (i == 1) {
                if (r != null) {
                    view2 = r.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                am3 am3Var = this.l5;
                if (am3Var != null && am3Var.getFragmentView() != null) {
                    D = this.l5.getFragmentView();
                } else {
                    D = this.m5.D();
                }
                RectF rectF = this.D6;
                if (frc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (frc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        ux8 ux8Var = this.a;
        if (ux8Var != null && this.c != null && ux8Var.getChildCount() > 0 && !this.L6) {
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
                if (this.J6 == 0 && !this.p2 && top > o2()) {
                    this.K6 = o2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void u4() {
        try {
            ly8 ly8Var = this.U;
            if (ly8Var != null && (ly8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(vo2.o(jwb.w0(jwb.d6, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int T0 = am.T0(f, 1.0f, jwb.w0(jwb.oi, this.A0), jwb.w0(jwb.Dj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int j2 = j2(jwb.V6);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (j2 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(j2, mode2));
                }
                iArr[3] = j2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int j22 = j2(jwb.v8);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (j22 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(j22, mode3));
                }
                iArr[4] = j22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int w0 = jwb.w0(jwb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (w0 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(w0, mode4));
                }
                iArr[5] = w0;
            }
            wo2 wo2Var = this.q7;
            if (wo2Var != null) {
                wo2Var.y = jwb.w0(jwb.lk, this.A0);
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
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean v() {
        return this.A6;
    }

    public final float v2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * am.M(22.0f);
        }
        return 0.0f;
    }

    public final void v3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                ra6 ra6Var = new ra6(getParentActivity(), 2, 0.6f);
                ra6Var.a = this.N4;
                ra6Var.p = -this.a.getPaddingTop();
                this.c.v0(ra6Var);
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
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && ve2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        am.W3(this.Y0, z, 0.8f, true, this.r5);
    }

    @Override
    public final void w() {
        this.a.C0(0);
    }

    public final int w2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && ve2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (Y2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return am.M(f);
        }
        return am.M(50.0f);
    }

    public final ValueAnimator w3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            am.Y2(getParentActivity(), this.classGuid);
            am.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        f29 f29Var = this.w0;
        if (f29Var != null) {
            f29Var.setActive(!z);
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
        aVar.F(z2);
        int i2 = 8;
        if (this.V1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        xta xtaVar = this.T0;
        if (xtaVar != null) {
            xtaVar.setVisibility(i);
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
        ofFloat.addListener(new uy8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            u3();
            am.X2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(r63.f);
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
        ca9 ca9Var = this.s;
        if (ca9Var != null && ca9Var.getVisibility() != 8) {
            ca9 ca9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = am.m;
            } else {
                i2 = 0;
            }
            ca9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - am.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (ve2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    ca9 ca9Var3 = this.s;
                    if (z3) {
                        ca9Var3.setTag(null);
                    } else {
                        ca9Var3.setTag(0);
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
                        this.w.addListener(new iy8(this, (byte) 3));
                        this.w.start();
                    } else {
                        ca9 ca9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        ca9Var4.setScaleX(f);
                        ca9 ca9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        ca9Var5.setScaleY(f2);
                        ca9 ca9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        ca9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        gy8 gy8Var = this.v0;
        if (gy8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - am.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = am.m;
            } else {
                i = 0;
            }
            gy8Var.j0 = measuredWidth;
            gy8Var.l0 = z3;
            gy8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            gy8Var.invalidate();
        }
        f29 f29Var = this.w0;
        if (f29Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = am.m;
            }
            f29Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final l63 x2() {
        int i;
        float f;
        l63 l63Var = this.J;
        if (l63Var == null) {
            this.y = jwb.Q1.getConstantState().newDrawable().mutate();
            this.I = jwb.R1.getConstantState().newDrawable().mutate();
            ai7 ai7Var = this.F6;
            if (ai7Var != null) {
                boolean o = ai7Var.o(jwb.I.o());
                ai7 ai7Var2 = this.F6;
                if (o) {
                    i = ai7Var2.k();
                } else {
                    i = ai7Var2.i();
                }
                if (jwb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = jwb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int T0 = am.T0(this.n6, 1.0f, a, jwb.w0(jwb.Dj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(T0, mode);
                this.I.setColorFilter(am.T0(this.n6, 1.0f, -1, jwb.w0(jwb.d6, this.A0)), mode);
            }
            l63 l63Var2 = new l63(new zo2(this.y, this.I), getParentActivity().getDrawable(2131232828));
            this.J = l63Var2;
            return l63Var2;
        }
        return l63Var;
    }

    public final void x4() {
        aoa aoaVar;
        zoa zoaVar;
        hc6 hc6Var;
        int w0;
        int w02;
        int w03;
        int i;
        int w04;
        int w05;
        int w06;
        this.G6.clear();
        h09 h09Var = this.d1;
        if (h09Var != null) {
            h09Var.a(this.F6, true);
        }
        fy8 fy8Var = this.r;
        if (fy8Var != null) {
            if (fy8Var.getTag() instanceof Integer) {
                w06 = jwb.w0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                w06 = jwb.w0(jwb.B8, this.A0);
            }
            this.r.setTextColor(vo2.f(this.l2, G1(w06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        f09 f09Var = this.Y6;
        float f = -0.1f;
        if (f09Var != null) {
            f09Var.a(vo2.f(this.l2, jwb.r1(0.5f, jwb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.F6 != null) {
                w04 = -1;
            } else {
                w04 = jwb.w0(jwb.v8, this.A0);
            }
            aVar.L(vo2.f(this.n6, w04, jwb.w0(jwb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ai7 ai7Var = this.F6;
            if (ai7Var != null) {
                w05 = 1090519039;
            } else if (ai7Var != null) {
                w05 = 553648127;
            } else {
                w05 = jwb.w0(jwb.f8, this.A0);
            }
            aVar2.K(vo2.f(this.n6, w05, jwb.w0(jwb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ai7 ai7Var2 = this.F6;
            if (ai7Var2 != null) {
                int g = ai7Var2.g();
                boolean o = this.F6.o(jwb.I.o());
                ai7 ai7Var3 = this.F6;
                if (o) {
                    i = ai7Var3.k();
                } else {
                    i = ai7Var3.i();
                }
                int f2 = vo2.f(0.4f, g, i);
                if (!jwb.I.o()) {
                    f = -0.08f;
                }
                w03 = jwb.a(0.1f, f, f2);
            } else {
                w03 = jwb.w0(jwb.oi, this.A0);
            }
            this.y.setColorFilter(am.T0(this.n6, 1.0f, w03, jwb.w0(jwb.Dj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.F6 != null) {
                w02 = -1;
            } else {
                w02 = jwb.w0(jwb.pi, this.A0);
            }
            this.I.setColorFilter(am.T0(this.n6, 1.0f, w02, jwb.w0(jwb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            if (this.F6 != null) {
                w0 = -1;
            } else {
                w0 = jwb.w0(jwb.ki, this.A0);
            }
            ut1Var.setTextColor(vo2.f(this.l2, vo2.f(this.n6, w0, jwb.w0(jwb.Dj, this.A0)), -1));
        }
        i80 i80Var = this.a1;
        if (i80Var != null && (hc6Var = (hc6) i80Var.e) != null) {
            hc6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.F6 == null) {
                i2 = vo2.f(this.T1, jwb.w0(jwb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        s29 s29Var = this.c0;
        if (s29Var != null) {
            s29Var.setColor(this.F6);
        }
        am.e0(this.a, new yw8(this, (byte) 2));
        sx8 sx8Var = this.O;
        if (sx8Var != null && (zoaVar = sx8Var.L0) != null) {
            zoaVar.updateColors();
        }
        sx8 sx8Var2 = this.O;
        if (sx8Var2 != null && (aoaVar = sx8Var2.b0) != null) {
            aoaVar.p();
        }
        y4();
        X3();
        gy8 gy8Var = this.v0;
        if (gy8Var != null) {
            gy8Var.f(true, true);
        }
        f29 f29Var = this.w0;
        if (f29Var != null) {
            f29Var.c();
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
        sw8 sw8Var = this.a0;
        if (sw8Var != null) {
            if (this.s1) {
                sw8Var.F = (byte) 6;
            } else if (this.q1) {
                sw8Var.F = (byte) 5;
            } else if (this.s2) {
                sw8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                sw8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (ve2.T(M0)) {
                    boolean n0 = ve2.n0(M0);
                    sw8 sw8Var2 = this.a0;
                    if (n0) {
                        sw8Var2.F = (byte) 3;
                        return;
                    } else if (ve2.c0(M0)) {
                        sw8Var2.F = (byte) 4;
                        return;
                    } else {
                        sw8Var2.F = (byte) 1;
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
                int w0 = jwb.w0(jwb.mi, this.A0);
                int w02 = jwb.w0(jwb.ni, this.A0);
                int w03 = jwb.w0(jwb.li, this.A0);
                if (this.F6 != null && jwb.e1(w0)) {
                    w0 = jwb.a(0.05f, -0.04f, this.F6.c(false));
                    ai7 ai7Var = this.F6;
                    if (ai7Var != null) {
                        int d = ai7Var.d(jwb.I.o());
                        w02 = jwb.C(jwb.I.o(), jwb.w0(jwb.v6, this.A0), d, w02, d);
                    }
                    w03 = -1;
                }
                ca9 ca9Var = this.O6;
                ca9 ca9Var2 = this.s;
                int[] iArr = this.P6;
                if (ca9Var != ca9Var2 || iArr[0] != w0 || iArr[1] != w02 || iArr[2] != w03) {
                    this.O6 = ca9Var2;
                    iArr[0] = w0;
                    iArr[1] = w02;
                    iArr[2] = w03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    zo2 zo2Var = new zo2(mutate, jwb.h0(am.M(56.0f), w0, w02), 0, 0);
                    int M = am.M(56.0f);
                    int M2 = am.M(56.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.s.setBackground(zo2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(w03, mode));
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
    public final void G() {
    }

    @Override
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
