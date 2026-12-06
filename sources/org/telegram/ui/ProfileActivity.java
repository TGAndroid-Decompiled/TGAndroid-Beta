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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ut7, rl3, hqa, hs5, dpa, vn6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = ul.M(16.0f);
    public nvb A0;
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
    public py8 B6;
    public sr5 C0;
    public qm6 C1;
    public int C2;
    public int C3;
    public int C4;
    public g61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public n71 D5;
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
    public g61 F5;
    public gh7 F6;
    public hm G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final kz8 G5;
    public final SparseIntArray G6;
    public hm H;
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
    public h63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public h63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public a1a L;
    public boolean L0;
    public boolean L1;
    public sr5 L2;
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
    public wy8 N;
    public boolean N0;
    public boolean N1;
    public ksb N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public vw8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final hy8 O5;
    public g99 O6;
    public pab P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public hta Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final nx8 Q5;
    public float Q6;
    public gqa R;
    public hta R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final n35 R5;
    public CharSequence R6;
    public boolean S;
    public hta S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public z25 S5;
    public CharSequence S6;
    public y2b T;
    public hta T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public z25 T5;
    public boolean T6;
    public ox8 U;
    public hta U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public d99 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public d99 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public uk5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public p66 Y;
    public ImageView Y0;
    public k54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public hz8 Y6;
    public ku Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public mx8 Z4;
    public int Z5;
    public pz8 Z6;
    public xw8 a;
    public wv8 a0;
    public d80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public rm0 a6;
    public uk5 a7;
    public ce9 b;
    public lh7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final kt4 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public zw8 c;
    public u19 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final px8 c6;
    public Boolean c7;
    public vy8 d;
    public lz8 d0;
    public jz8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public rm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public gz8 e;
    public rn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public gy8[] e6;
    public int e7;
    public tt1 f;
    public gx8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public sz8 f6;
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
    public eg5 h0;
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
    public final in0 j6;
    public final m35 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public rx8 k6;
    public final nm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public xl3 l5;
    public AnimatorSet l6;
    public gh0 l7;
    public l0c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public q02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public yz8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public hx8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public ny8 o5;
    public boolean o6;
    public Drawable o7;
    public xy8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final kx8 p5;
    public final kx8 p6;
    public Drawable p7;
    public uc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final tx8 q5;
    public View q6;
    public ro2 q7;
    public ix8 r;
    public is5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public g99 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public ey8 s5;
    public int s6;
    public l0c t0;
    public boolean t1;
    public wr0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public l19 u0;
    public int u1;
    public xp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public jx8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final lx8 v6;
    public AnimatorSet w;
    public h19 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public vz8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final ex8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public mz8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, gqa gqaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ex8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new qm6();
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
        this.p5 = new kx8(this, (byte) 0);
        this.q5 = new tx8(this);
        this.G5 = new kz8();
        this.H5 = fma.n;
        this.N5 = new Paint();
        this.O5 = new hy8(this);
        this.Q5 = new nx8(this);
        this.R5 = new n35();
        this.b6 = new kt4(this, (byte) 28);
        this.c6 = new px8(this);
        this.i6 = 1.0f;
        this.j6 = new in0(0, new xv8(this, (byte) 8), n63.h, 380L, true);
        this.p6 = new kx8(this, (byte) 1);
        this.v6 = new lx8(this, (byte) 2);
        this.w6 = null;
        this.z6 = new float[2];
        this.D6 = new RectF();
        this.G6 = new SparseIntArray();
        this.I6 = null;
        this.J6 = -1;
        this.P6 = new int[3];
        this.Q6 = -1.0f;
        m35 m35Var = new m35();
        this.j7 = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.k7 = nm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = gqaVar;
        nm0Var.g = new qf9(0, false);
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

    public static void F3(hta htaVar, boolean z, boolean z2) {
        int i;
        if (er8.A(htaVar)) {
            htaVar.Y(z, z2);
        } else if (htaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            htaVar.setVisibility(i);
        }
    }

    public static void K1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = s7;
            if (wqc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                yl0.b(new ps0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder U1(String str, int i, nvb nvbVar) {
        int w0 = svb.w0(i, nvbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ti4 ti4Var = new ti4(9);
        ti4Var.w = str;
        if (ti4Var.c != null) {
            ti4Var.c = null;
            ti4Var.a();
        }
        ti4Var.f = w0;
        ti4Var.n = false;
        spannableStringBuilder.setSpan(ti4Var, 0, spannableStringBuilder.length(), 0);
        ti4[] ti4VarArr = (ti4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ti4.class);
        if (ti4VarArr != null) {
            for (ti4 ti4Var2 : ti4VarArr) {
                ti4Var2.getClass();
                ti4Var2.f = svb.w0(i, nvbVar);
                ti4Var2.r = i;
                ti4Var2.s = nvbVar;
                ti4Var2.n = true;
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
        wd wdVar = new wd(3, null, activity);
        wdVar.j0 = false;
        wdVar.show();
        Utilities.e.b(new jw6(wdVar, z, activity, (byte) 17));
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
        qh7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return qh7.Q2(userFull);
    }

    public final void A3(float f) {
        this.g6 = f;
        sz8 sz8Var = this.f6;
        if (sz8Var != null) {
            sz8Var.c(f);
        }
        g4();
    }

    @Override
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2(y92 y92Var) {
        String str;
        q02 q02Var = this.m5;
        if (((q02Var instanceof gw1) && !((gw1) q02Var).x4) || !(y92Var.getSubtitleTextView() instanceof tta)) {
            return false;
        }
        CharSequence text = ((tta) y92Var.getSubtitleTextView()).getText();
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
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            vw8Var.setChatInfo(this.v2);
        }
        hx8 hx8Var = this.o0;
        if (hx8Var != null && !this.q1) {
            hx8Var.setChatInfo(this.v2);
        }
        jx8 jx8Var = this.v0;
        if (jx8Var != null && (chatFull3 = this.v2) != null) {
            jx8Var.setStories(chatFull3.stories);
        }
        h19 h19Var = this.w0;
        if (h19Var != null) {
            h19Var.c();
        }
        gx8 gx8Var = this.f0;
        if (gx8Var != null) {
            gx8Var.setHasStories(X2());
        }
        a2();
        if (this.f1 != 0) {
            boolean z2 = j21.a;
            if (!getMessagesController().O3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            wv8 wv8Var = this.a0;
            if (wv8Var != null) {
                wv8Var.o(3, z);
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
                uk5 uk5Var = this.a7;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.c7 = null;
                    this.a7 = new uk5(getParentActivity(), 3);
                    this.b7 = svb.v(tL_emojiStatusCollectible.center_color | (-16777216), svb.r1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.a7.setPadding(ul.M(4.0f), 0, ul.M(4.0f), ul.M(2.0f));
                    this.a7.k(svb.r1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.a7, n0f.c(24.0f, -1));
                    this.a7.v(9.33f);
                    uk5 uk5Var2 = this.a7;
                    Typeface o = ul.o();
                    uk5Var2.I.x(o);
                    uk5Var2.K.setTypeface(o);
                    this.a7.u(tL_emojiStatusCollectible.title);
                    uk5 uk5Var3 = this.a7;
                    uk5Var3.d = -1L;
                    uk5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    uk5 uk5Var4 = this.a7;
                    uk5Var4.getClass();
                    uk5Var4.E = ul.O(4.0f);
                    uk5Var4.F = ul.O(2.66f);
                    this.a7.s();
                    this.a7.r(16.0f);
                    this.a7.w();
                    this.a7.setOnClickListener(new lw8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < ul.M(82.0f)) {
                        this.c7 = Boolean.FALSE;
                        this.a7.setAlpha(0.0f);
                    }
                    U3();
                    uk5 uk5Var5 = this.a7;
                    Objects.requireNonNull(uk5Var5);
                    ul.f3(new ih(uk5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void D1() {
        xw8 xw8Var = this.a;
        if (xw8Var != null) {
            qwb.c0(xw8Var, true);
            vw8 vw8Var = this.O;
            if (vw8Var != null && vw8Var.getParent() != this.a) {
                qwb.c0(this.O, true);
                ul.d0(this.O, new en0((byte) 12));
            }
            ul.e0(this.a, new en0((byte) 12));
            this.a.invalidate();
            tt1 tt1Var = this.f;
            if (tt1Var != null) {
                tt1Var.setTextColor(this.X5);
            }
            ix8 ix8Var = this.r;
            if (ix8Var != null) {
                ix8Var.setTextColor(this.Y5);
            }
            W3();
            g4();
            t4();
            vw8 vw8Var2 = this.O;
            if (vw8Var2 != null) {
                loa loaVar = vw8Var2.L0;
                if (loaVar != null) {
                    loaVar.updateColors();
                }
                hoa hoaVar = vw8Var2.U0;
                if (hoaVar != null) {
                    hoaVar.updateColors();
                }
                am3 am3Var = vw8Var2.S0;
                if (am3Var != null) {
                    am3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                yt7.e().k(yt7.w4, Boolean.TRUE);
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
                lh7 lh7Var = new lh7(this.currentAccount, a());
                this.b0 = lh7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = lh7Var.c;
                    arrayList.clear();
                    lh7Var.b();
                    arrayList.add(0, lh7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((k97) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().V((k97) this.b0.c.get(0));
            }
            showDialog(new l30(getParentActivity(), this.A0));
        }
    }

    public final void D3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof flc) {
            this.f0.w(null, null, t);
        } else if (t instanceof ym) {
            ym ymVar = (ym) t;
            this.f0.w(null, null, ymVar);
            if (z) {
                ymVar.f(this.f0);
            }
        } else {
            sr5 D = this.o0.D(0);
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
                i = ul.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = oqa.y2;
            int x = ez6.x(6.666f, hh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            this.r6 = hh0.g(i) + currentActionBarHeight + x;
            boolean z = this.H5;
            if (z) {
                this.O.setPagesBackground(new xu4(this, (byte) 26));
            }
            this.O.m1(x, this.r6, hh0.g(this.i7), this.i7 + this.g7);
            if (!z) {
                currentActionBarHeight += ul.M(44.0f);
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
                    if (se2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new gw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!b2()) {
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
                oi9.A0(a(), this);
                return;
            case 9:
                V2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                wd wdVar = new wd(3, this.A0, getParentActivity());
                wdVar.t(200L);
                qh7.s1(this.currentAccount).O1().j(a(), new j75(this, wdVar, (byte) 22), true, this.A0);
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
                    sy5 K = sy5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232328, fg6.M0(2131746175, null), new ma6(this, (byte) 26), false);
                    K.b(2131232111, fg6.M0(2131746353, null), new rw8(f3, (byte) 0), false);
                    K.b(2131232124, fg6.M0(2131746295, null), new ma6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - ul.M(8.0f), this.a0.getMeasuredHeight() - ul.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new yia(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final int F1(int i, Boolean bool) {
        int i2;
        if (this.F6 != null) {
            int w0 = svb.w0(svb.s8, this.A0);
            int f = qo2.f(0.5f, this.F6.m(svb.I.o()), this.F6.n(svb.I.o()));
            if (!svb.e1(w0)) {
                if (bool != null && !bool.booleanValue()) {
                    return svb.a(-0.2f, 0.2f, svb.r1(0.7f, f));
                }
                return f;
            }
            boolean o = svb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = svb.r1(0.7f, f);
            } else {
                i2 = f;
            }
            return svb.C(o, w0, f, i, i2);
        }
        return i;
    }

    public final void F2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            uh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            uh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void G1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            float f2 = this.n6;
            kx8 kx8Var = this.p6;
            kx8Var.getClass();
            kx8Var.b(aVar, f2);
            if (this.n6 <= 0.0f && this.l2 > 0.0f) {
                tt1 tt1Var = this.f;
                int i = -1;
                if (this.F6 != null) {
                    f = -1;
                } else {
                    f = qo2.f(this.l2, svb.w0(svb.ki, this.A0), -1);
                }
                tt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 == null) {
                    i = qo2.f(this.l2, svb.w0(svb.v8, this.A0), -1);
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
            qh7.s1(i).U(this.f5, j3);
        } else {
            qh7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        j4(false, false);
        g31 g31Var = new g31(getParentActivity(), this.A0);
        g31Var.h(2131623982, new String[0]);
        g31Var.b.setText(fg6.M0(2131746079, null));
        h41.b0(this).b(g31Var, 1500).j();
    }

    public final void G3(ny8 ny8Var) {
        if (this.o5 == ny8Var) {
            return;
        }
        this.o5 = ny8Var;
        ul.e0(this.a, new cw8(this, (byte) 0));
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
                    i = ul.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - ul.M(21.0f));
                this.c2 = ul.T1(0.42f, this.w6[0], l);
                this.a2 = ul.T1(this.C6, this.w6[1], l);
                this.b2 = ul.T1(translationY, this.w6[2], l);
                this.d2 = ul.T1(this.w6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                y2b y2bVar = this.T;
                if (y2bVar != null) {
                    y2bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                jx8 jx8Var = this.v0;
                if (jx8Var != null) {
                    jx8Var.invalidate();
                }
                h19 h19Var = this.w0;
                if (h19Var != null) {
                    h19Var.h = ul.T1(0.0f, this.w6[4], f);
                    this.w0.n = ul.T1(0.0f, this.w6[5], l);
                    h19 h19Var2 = this.w0;
                    h19Var2.r = true;
                    h19Var2.invalidate();
                }
                hz8 hz8Var = this.Y6;
                if (hz8Var != null) {
                    hz8Var.setAlpha((int) ul.T1(0.0f, this.w6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * ul.M(42.0f)) - ul.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + ul.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + ul.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + ul.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + ul.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + ul.M(24.0f) + M);
                float T1 = ul.T1(s2(0), this.w6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = ul.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (ul.p * 21.0f)))) + ul.M(1.3f);
                float O = ul.O(22.7f) + floor;
                this.f2 = ul.T1(floor, this.w6[8], l);
                this.h2 = ul.T1(O, this.w6[9], l);
                float M2 = (this.C6 - ul.M(109.0f)) + ul.M(48.0f);
                float T12 = ul.T1(t2(M2, 0, this.f), this.w6[12], l);
                float T13 = ul.T1(t2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(T12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + T13);
                this.r.setTranslationY(this.h2);
                this.e2 = T12;
                this.g2 = T13;
                this.f.setScaleX(T1);
                this.f.setScaleY(T1);
                float T14 = ul.T1(s2(1), 1.0f, l);
                this.r.setScaleX(T14);
                this.r.setScaleY(T14);
                U3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = ul.m;
                }
                a4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                Z2((int) this.w6[10], l, true);
                wv8 wv8Var = this.a0;
                if (wv8Var != null) {
                    wv8Var.setAlpha(ul.T1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void H2(ni2[] ni2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new sg2((byte) 4));
        ni2 ni2Var = ni2VarArr[0];
        if (ni2Var != null && ni2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        j4(false, false);
        h41.b0(this).E(this.A0).j();
    }

    public final void H3(CharSequence charSequence) {
        this.t6 = charSequence;
        n4();
    }

    @Override
    public final void I(float f) {
        eg5 eg5Var = this.h0;
        if (eg5Var == null) {
            return;
        }
        eg5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final float I1() {
        return Utilities.l((this.Q1 - d2()) / o2());
    }

    public final void I2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        vy8 vy8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    ou0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new hcc(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new ec(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                h41.A(this, z, null).j();
                Z3();
                int i2 = this.R3;
                if (i2 >= 0 && (vy8Var = this.d) != null) {
                    vy8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                dw2 dw2Var = new dw2(bundle, this.A0);
                dw2Var.P = new sw8(this, X13);
                presentFragment(dw2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) xj.f0(getParentActivity(), fg6.M0(2131751466, null), fg6.M0(2131751550, null), fg6.M0(2131751549, null), fg6.M0(2131751556, null), new cw8(this, (byte) 1), this.A0, false).f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = fg6.M0(2131745884, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131745905, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ni2[] ni2VarArr = new ni2[1];
                if (M02 != null && se2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ni2 ni2Var = new ni2(1, this.A0, getParentActivity());
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackgroundDrawable(svb.M0(false));
                    ni2VarArr[0].e(fg6.M0(2131753712, null), "", true, false, false);
                    ni2 ni2Var2 = ni2VarArr[0];
                    if (fg6.a0) {
                        M = ul.M(16.0f);
                    } else {
                        M = ul.M(8.0f);
                    }
                    if (fg6.a0) {
                        M2 = ul.M(8.0f);
                    } else {
                        M2 = ul.M(16.0f);
                    }
                    ni2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ni2VarArr[0], n0f.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fg6.M0(2131745903, null), new bf8(this, ni2VarArr, (byte) 12));
                alertDialog$Builder.g(fg6.M0(2131752563, null), new hb8((byte) 9));
                TextView textView2 = (TextView) alertDialog$Builder.o().f(-1);
                if (textView2 != null) {
                    qwb.X(textView2, svb.q7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(xj.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                f3(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (h41.a(this)) {
                    h41.d(this, false).j();
                }
            } else if (i == this.b4) {
                nr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            } else if (i == this.V3) {
                i3();
            } else if (i == this.W3) {
                oi9.A0(a(), this);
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
                    showDialog(new sq2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new sq2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    lh6 lh6Var = new lh6(5);
                    lh6Var.m0 = -this.f1;
                    lh6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(lh6Var);
                }
            } else if (i == this.P4) {
                e3(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                wh2 wh2Var = new wh2(bundle3);
                wh2Var.B0(this.v2);
                presentFragment(wh2Var);
            } else if (i == this.B4) {
                presentFragment(new uv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                wh2 wh2Var2 = new wh2(bundle4);
                wh2Var2.B0(this.v2);
                presentFragment(wh2Var2);
            } else if (i == this.D4) {
                this.S0.performClick();
            } else if (i == this.E4) {
                presentFragment(new eu0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new eu0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new l9b(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                wh2 wh2Var3 = new wh2(bundle6);
                wh2Var3.B0(this.v2);
                presentFragment(wh2Var3);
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
                presentFragment(new ed6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(xj.R(this, this.A0));
            } else if (i == this.s3) {
                q11.u(getParentActivity(), fg6.M0(2131743835, null));
            } else if (i == this.t3) {
                q11.u(getParentActivity(), fg6.M0(2131746458, null));
            } else if (i == this.w3) {
                w3(getParentActivity(), false);
            } else if (i == this.x3) {
                w3(getParentActivity(), true);
            } else if (i == this.y3) {
                if4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = fg6.M0(2131754105, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.U = M03;
                    wdVar2.S = fg6.M0(2131689472, null);
                    alertDialog$Builder2.j(fg6.M0(2131747506, null), new xv8(this, (byte) 2));
                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                    showDialog(wdVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new cg1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new w8(3));
            } else if (i == this.P2) {
                i3();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new c7b());
            } else if (i == this.h4) {
                presentFragment(new kpb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                z05.a1(false, tk0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                wr0 wr0Var = this.t2;
                if (wr0Var != null) {
                    wr0Var.k(!wr0Var.f(), new yo8(this, view, (byte) 18));
                }
            } else if (i == this.botPermissionBiometry) {
                xp0 xp0Var = this.u2;
                if (xp0Var != null) {
                    xp0Var.f = true;
                    xp0Var.e = !xp0Var.e;
                    xp0Var.i();
                    ((ksb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                ksb ksbVar = (ksb) view;
                ksbVar.setChecked(!ksbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = ksbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new iq7(this, r0, (byte) 13));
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
                    presentFragment(new gw1(bundle7));
                }
            } else if (i == this.V2) {
                pz8 pz8Var = this.Z6;
                if ((pz8Var == null || !pz8Var.a()) && !Y1(i, view)) {
                    usb usbVar = (usb) view;
                    if (usbVar.d.getDrawable() != null) {
                        h3(usbVar.getImageView());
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
        SharedPreferences e1 = qh7.e1();
        if (!ul.Q1()) {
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

    public final void J1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = ul.m;
        } else {
            i = 0;
        }
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - ul.M(21.0f));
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

    public final void J3(TLRPC.UserFull userFull, vz8 vz8Var, mz8 mz8Var) {
        boolean z;
        this.w2 = userFull;
        y2b y2bVar = this.T;
        if (y2bVar != null) {
            y2bVar.set(userFull.stars_rating);
        }
        jx8 jx8Var = this.v0;
        if (jx8Var != null) {
            jx8Var.setStories(this.w2.stories);
        }
        h19 h19Var = this.w0;
        if (h19Var != null) {
            h19Var.c();
        }
        gx8 gx8Var = this.f0;
        if (gx8Var != null) {
            gx8Var.setHasStories(X2());
        }
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            vw8Var.setUserInfo(this.w2);
        }
        vz8 vz8Var2 = this.x2;
        if (vz8Var2 == null) {
            this.x2 = vz8Var;
        } else {
            vz8Var = vz8Var2;
        }
        if (vz8Var == null) {
            vz8Var = new vz8(this.currentAccount);
            this.x2 = vz8Var;
        }
        ma6 ma6Var = new ma6(this, (byte) 24);
        if (vz8Var.c) {
            ma6Var.run();
        } else {
            vz8Var.h.add(ma6Var);
        }
        this.x2.b(this.w2);
        mz8 mz8Var2 = this.z2;
        if (mz8Var2 == null) {
            this.z2 = mz8Var;
        } else {
            mz8Var = mz8Var2;
        }
        boolean z2 = true;
        if (mz8Var == null) {
            mz8Var = mz8.c(this.currentAccount, this.w2, mz8Var);
            this.z2 = mz8Var;
            if (mz8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (mz8Var != null) {
            ma6 ma6Var2 = new ma6(this, (byte) 20);
            if (mz8Var.b) {
                ma6Var2.run();
            } else {
                mz8Var.h.add(ma6Var2);
            }
        }
        hta htaVar = this.T0;
        if (htaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            htaVar.Q(20, z2);
            boolean x2 = x2();
            hta htaVar2 = this.T0;
            if (x2) {
                htaVar2.S(44);
            } else {
                htaVar2.u(44);
            }
        }
    }

    @Override
    public final void K() {
        u3(false);
    }

    public final void K2() {
        TLRPC.Document e;
        z31 h;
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
                    if (j != 0 && (e = jm.e(this.currentAccount, j)) != null && (h = h41.b0(this).h(e, 1, new cw8(this, (byte) 3))) != null) {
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
                    i = ul.m;
                } else {
                    i = 0;
                }
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - d2()) + currentActionBarHeight + i, n63.h);
                return;
            }
            this.a.A0(0, view.getTop() - n2(), n63.h);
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
                this.a.A0(0, (int) (this.Q1 - d2()), n63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < d2() * 0.6f) {
                this.a.A0(0, (int) this.Q1, n63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, n63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - n2(), n63.h);
        }
    }

    public final void L1() {
        ef9 ef9Var;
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
                    ef9Var = null;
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
                    xw8 xw8Var = this.a;
                    View G = xw8Var.G(view);
                    if (G != null) {
                        ef9Var = xw8Var.U(G);
                    }
                    ef9Var = (md9) ef9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (ef9Var != null) {
                    i = ef9Var.b();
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
                    a = t1f.a((-top) / ul.M(12.0f), 0.0f, 1.0f);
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
                    md9 md9Var = (md9) this.a.L(i4);
                    if (md9Var != null && md9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new aw8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    O1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.l6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.l6.setInterpolator(n63.f);
                    this.l6.addListener(new lx8(this, (byte) 1));
                    this.l6.setDuration(150L);
                    this.l6.start();
                    yt7.e().k(yt7.w4, Boolean.TRUE);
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
            TLRPC.PhotoSize x = df4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = df4.y(1000, tL_photos_photo.photo.video_sizes);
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
                df4.H(this.currentAccount);
                File L = df4.L(x, null, true, true);
                df4.H(this.currentAccount);
                df4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = to9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                rr5.z().P(l, to9.l(sb2, x.location.local_id, "@50_50"), sr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                df4.H(this.currentAccount);
                new File(str).renameTo(df4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                df4.H(this.currentAccount);
                File L2 = df4.L(x2, null, true, true);
                df4.H(this.currentAccount);
                df4.L(this.K2, null, true, true).renameTo(L2);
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
        if (!ul.Q1() && !this.o2 && this.f0.getImageReceiver().E() && !ul.C1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        hx8 hx8Var = this.o0;
        hx8Var.I0 = true;
        hx8Var.L0 = this.L2;
        hx8Var.r1 = null;
        hx8Var.s1 = null;
        hx8Var.setCreateThumbFromParent(false);
        o4(true);
        M3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(qh7.w5));
        getNotificationCenter().k(yt7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void L3() {
        gy8[] gy8VarArr;
        kt4 kt4Var;
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        sz8 sz8Var = new sz8(this.glassEngine, baseSimpleGlass);
        this.f6 = sz8Var;
        boolean z = this.H5;
        if (z && sz8Var.l != (kt4Var = this.G5.r)) {
            sz8Var.l = kt4Var;
            sz8Var.b();
        }
        sz8 sz8Var2 = this.f6;
        float f2 = f2();
        if (sz8Var2.o != f2) {
            sz8Var2.o = f2;
            sz8Var2.b();
        }
        px8 px8Var = this.c6;
        if (z) {
            vw8 vw8Var = this.O;
            nm0 nm0Var = this.f6.g;
            am3 am3Var = vw8Var.S0;
            loa loaVar = vw8Var.L0;
            if (loaVar != null) {
                lm0 c = nm0Var.c(loaVar, px8Var, false);
                c.s(ul.M(18.0f));
                c.r(ul.M(6.666f));
                loaVar.setBlurredBackground(c);
                loaVar.invalidate();
                if (am3Var != null) {
                    lm0 c2 = nm0Var.c(am3Var, px8Var, false);
                    c2.s(ul.M(24.0f));
                    c2.r(ul.M(7.0f));
                    am3Var.setBlurredBackground(c2);
                    am3Var.invalidate();
                }
                vw8Var.f2 = nm0Var;
                vw8Var.g2 = px8Var;
                mna mnaVar = vw8Var.b0;
                if (mnaVar != null) {
                    mnaVar.k(nm0Var, px8Var);
                }
            }
        }
        if (z && (gy8VarArr = this.e6) != null) {
            for (gy8 gy8Var : gy8VarArr) {
                lm0 c3 = this.f6.g.c(gy8Var, px8Var, false);
                c3.r(ul.M(8.0f));
                c3.s(ul.M(22.0f));
                gy8Var.setBackground(c3);
            }
        }
        jz8 jz8Var = this.d1;
        if (jz8Var != null) {
            sz8 sz8Var3 = this.f6;
            int i = jz8Var.I;
            boolean z2 = jz8Var.c;
            if (sz8Var3.j != i || sz8Var3.k != z2) {
                sz8Var3.j = i;
                sz8Var3.k = z2;
                sz8Var3.b();
            }
        }
        this.f6.c(this.g6);
        wv8 wv8Var = this.a0;
        if (wv8Var != null) {
            wv8Var.setGlassFactory(this.f6.c);
        }
        u19 u19Var = this.c0;
        if (u19Var != null) {
            u19Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        ata ataVar = this.simpleActionBar;
        sz8 sz8Var4 = this.f6;
        nm0 nm0Var2 = sz8Var4.e;
        o35 o35Var = sz8Var4.f;
        ataVar.B0 = nm0Var2;
        ataVar.C0 = o35Var;
        ataVar.setBackground(null);
        this.a6 = c2e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        g4();
        baseSimpleGlass.o = this.l7;
        View view = new View(getParentActivity());
        this.q6 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new od(this, (byte) 6));
        this.O.f(this.q6);
        int w0 = svb.w0(svb.a7, this.A0);
        n35 n35Var = this.R5;
        n35Var.a(w0);
        z25 b = baseSimpleGlass.b(this.q6);
        this.T5 = b;
        if (z) {
            b.H = n35Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.q6.setBackground(this.T5);
        View view2 = new View(getParentActivity());
        this.V5 = view2;
        z25 b2 = baseSimpleGlass.b(view2);
        this.S5 = b2;
        if (z) {
            b2.H = n35Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.V5.setBackground(this.S5);
        ey8 ey8Var = this.s5;
        ey8Var.addView(this.V5, ey8Var.indexOfChild(this.Z), n0f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new ma6(this, (byte) 23));
        E1();
        d4();
    }

    public final void M1() {
        int i;
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            if (!this.o6 && this.n6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            vw8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void M2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(sr5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                p4();
                vy8 vy8Var = this.d;
                if (vy8Var != null) {
                    vy8Var.f();
                }
                Y2(true);
            }
            hx8 hx8Var = this.o0;
            sr5 e = sr5.e(this.K2);
            this.L2 = e;
            hx8Var.A(e, sr5.e(this.J2));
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new iq7(this, str, (byte) 14));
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
            eg5 eg5Var = this.h0;
            if (z) {
                eg5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(eg5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new xx8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        eg5 eg5Var2 = this.h0;
        if (z) {
            eg5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        eg5Var2.setAlpha(0.0f);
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
            ix8 ix8Var = this.r;
            if (ix8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = ix8Var.getAlpha();
            }
            this.Q6 = alpha;
        } else {
            int i = (this.e1 > uic.h(this.currentAccount).n ? 1 : (this.e1 == uic.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        }
        if (this.e1 == uic.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = ul.M(28.0f) * this.Q6;
            ix8 ix8Var2 = this.r;
            if (ix8Var2 != null) {
                ix8Var2.setTranslationX(p2(this.U6, this.W6));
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
        hz8 hz8Var = this.Y6;
        if (hz8Var != null) {
            hz8Var.e = 1.0f - f;
            hz8Var.invalidateSelf();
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
            z31 Q = h41.b0(this).Q(2131623990, 36, fg6.M0(2131746533, null));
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

    public final void N3() {
        boolean z;
        qy0 qy0Var;
        dy0 dy0Var;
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
            qy0 i2 = er8.i(getParentActivity(), false, 1, null);
            dy0 dy0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != uic.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-ul.M(14.0f));
            linearLayout.addView(limitPreviewView, n0f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, n0f.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                db6[] db6VarArr = new db6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    f31 f31Var = new f31(parentActivity, null, (byte) 6);
                    db6VarArr[i4] = f31Var;
                    f31Var.setGravity(17);
                    db6VarArr[i4].setTextSize(1, 12.0f);
                    qwb.X(db6VarArr[i4], svb.y6, null);
                    qwb.G(db6VarArr[i4], svb.Xc, null);
                    frameLayout.addView(db6VarArr[i4], n0f.e(-1, -1, 119));
                    db6 db6Var = db6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    db6Var.setAlpha(f);
                    db6 db6Var2 = db6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    db6Var2.setScaleX(f2);
                    db6 db6Var3 = db6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    db6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final cn7 cn7Var = new cn7(db6VarArr, (byte) 19);
                if (a() == uic.h(this.currentAccount).e()) {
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
                    objArr = db6VarArr;
                    qy0Var = i2;
                    qwb.X(db6VarArr[b5], svb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(ul.U2(fg6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        Chronometer chronometer = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = ai3.k(uic.t0, a());
                        chronometer.setText(ul.U2(fg6.a0(null, null, 2131744771, objArr2)));
                    }
                    dy0Var = dy0Var2;
                    b2 = b5;
                } else {
                    qy0Var = i2;
                    objArr = db6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = fg6.H(',', "StarRatingFuture", max);
                    String H2 = fg6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    dy0Var = dy0Var2;
                    spannableStringBuilder.append((CharSequence) ul.F2(ul.P2(fg6.M0(2131744785, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            cn7 cn7Var2 = cn7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    cn7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    cn7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            cn7 cn7Var2 = cn7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    cn7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    cn7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = fg6.H(',', "StarRatingFuturePreview1", max);
                String H4 = fg6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) ul.F2(ul.P2(fg6.M0(2131744784, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        cn7 cn7Var2 = cn7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                cn7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                cn7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        cn7 cn7Var2 = cn7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                cn7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                cn7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                qy0Var = i2;
                dy0Var = dy0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(ul.o());
            textView.setGravity(17);
            textView.setText(fg6.M0(2131744766, null));
            textView.setTextSize(1, 20.0f);
            int i7 = svb.G6;
            qwb.X(textView, i7, this.A0);
            linearLayout.addView(textView, n0f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == uic.h(this.currentAccount).e()) {
                textView2.setText(ul.U2(fg6.M0(2131744767, null)));
                i = 1;
            } else {
                i = 1;
                to9.r(null, null, 2131744797, new Object[]{ai3.k(uic.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            qwb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, n0f.t(-1, -2, 17, 20, 0, 20, 12));
            ur8 ur8Var = new ur8(parentActivity, this.A0);
            ur8Var.a.l(fg6.M0(2131744765, null), false);
            String M0 = fg6.M0(2131744800, null);
            int i8 = svb.Di;
            ur8Var.b.setText(fg6.V(null, null, 2131744796, U1(M0, i8, this.A0)));
            ur8Var.d.setVisibility(8);
            ImageView imageView = ur8Var.c;
            imageView.setImageResource(2131231834);
            nvb nvbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            qwb.s(imageView, i7, nvbVar, mode);
            linearLayout.addView(ur8Var, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ur8 ur8Var2 = new ur8(parentActivity, this.A0);
            ur8Var2.a.l(fg6.M0(2131744764, null), false);
            ur8Var2.b.setText(fg6.V(null, null, 2131744795, U1(fg6.M0(2131744800, null), i8, this.A0)));
            ur8Var2.d.setVisibility(8);
            ImageView imageView2 = ur8Var2.c;
            imageView2.setImageResource(2131231898);
            qwb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(ur8Var2, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ur8 ur8Var3 = new ur8(parentActivity, this.A0);
            ur8Var3.a.l(fg6.M0(2131744763, null), false);
            String M02 = fg6.M0(2131744798, null);
            if (svb.I.o()) {
                w0 = qo2.f(0.25f, svb.w0(svb.m6, this.A0), -16777216);
            } else {
                w0 = svb.w0(svb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            ti4 ti4Var = new ti4(9);
            ti4Var.w = M02;
            if (ti4Var.c != null) {
                ti4Var.c = null;
                ti4Var.a();
            }
            ti4Var.f = w0;
            ti4Var.n = false;
            spannableStringBuilder3.setSpan(ti4Var, 0, spannableStringBuilder3.length(), 0);
            ur8Var3.b.setText(fg6.V(null, null, 2131744794, spannableStringBuilder3));
            ur8Var3.d.setVisibility(8);
            ImageView imageView3 = ur8Var3.c;
            imageView3.setImageResource(2131231882);
            qwb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(ur8Var3, n0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            g61 g61Var = new g61(this.A0, parentActivity, true);
            g61Var.setOnClickListener(new b00(dy0Var, (byte) 1));
            g61Var.i(m2b.f2(fg6.M0(2131743485, null)), false, true);
            linearLayout.addView(g61Var, n0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            qy0 qy0Var2 = qy0Var;
            qy0Var2.N = linearLayout;
            qy0Var2.show();
        }
    }

    public final void O1() {
        boolean z;
        y2b y2bVar = this.T;
        if (y2bVar != null) {
            if (!this.o6 && this.u6) {
                z = true;
            } else {
                z = false;
            }
            y2bVar.setVisibility(z);
        }
    }

    public final boolean O2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        qh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (se2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = v06.p1;
        v06.z0(parentActivity, this, h41.b0(this), z2);
        if (!z || this.P4 != -1) {
            p4();
            vy8 vy8Var = this.d;
            if (vy8Var != null) {
                vy8Var.f();
            }
        }
        if (eVar instanceof gw1) {
            ((gw1) eVar).Xb(false, true);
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
        h8a[] h8aVarArr = new h8a[1];
        Rect rect = ul.Q;
        tt1 tt1Var = this.f;
        if (tt1Var != null) {
            Drawable rightDrawable = tt1Var.getRightDrawable();
            tt1 tt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(tt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(tt1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - ul.M(i3);
        Point point = ul.q;
        int min = (int) Math.min(ul.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = t1f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        qx8 qx8Var = new qx8(this, this, parentActivity, valueOf, i2, this.A0, i3, h8aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            qx8Var.setExpireDateHint(ai3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            qx8Var.setSelected(l2);
        } else {
            hm hmVar = this.G;
            if (hmVar != null) {
                Drawable drawable = hmVar.f[0];
                if (drawable instanceof jm) {
                    l = Long.valueOf(((jm) drawable).h());
                    qx8Var.setSelected(l);
                }
            }
            l = null;
            qx8Var.setSelected(l);
        }
        qx8Var.setSaveState(3);
        qx8Var.y(this.G, this.f);
        rx8 rx8Var = new rx8(this, qx8Var);
        this.k6 = rx8Var;
        h8aVarArr[0] = rx8Var;
        int[] iArr = new int[2];
        tt1 tt1Var3 = this.f;
        if (tt1Var3 != null) {
            tt1Var3.getLocationOnScreen(iArr);
        }
        h8aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        h8aVarArr[0].a();
    }

    @Override
    public final void P(boolean z, boolean z2) {
        eg5 eg5Var = this.h0;
        if (eg5Var == null) {
            return;
        }
        eg5Var.setProgress(0.0f);
    }

    public final void P1(int i) {
        boolean x0 = oqa.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            g61[] g61VarArr = this.C5;
            if (i > 0) {
                g61VarArr[0].i(fg6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                g61VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && qh7.s1(this.currentAccount).l5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(fg6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void P2(TLRPC.User user, String str, boolean z, boolean z2) {
        jrb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void P3() {
        int i = 0;
        this.O.L0.setReordering(false);
        vw8 vw8Var = this.O;
        loa loaVar = vw8Var.L0;
        if (vw8Var.y1 != null && loaVar != null) {
            boolean p0 = vw8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = loaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = oqa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(ul.M(69.0f)).setDuration(180L).setInterpolator(n63.h).withEndAction(new ma6(this, (byte) 17)).start();
        h41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void Q1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Q1(boolean):void");
    }

    public final void Q2() {
        qh7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void Q3() {
        int w0;
        int w02;
        if (!this.q2) {
            ix8 ix8Var = this.r;
            if (ix8Var != null) {
                Object tag = ix8Var.getTag();
                boolean z = tag instanceof Integer;
                ix8 ix8Var2 = this.r;
                if (z) {
                    ix8Var2.setTextColor(F1(svb.w0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    ix8Var2.setTextColor(F1(svb.w0(svb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = svb.w0(svb.gd, this.A0);
                }
                drawable.setColorFilter(w02, PorterDuff.Mode.MULTIPLY);
            }
            a1a a1aVar = this.L;
            if (a1aVar != null) {
                a1aVar.b(svb.w0(svb.h8, this.A0));
            }
            tt1 tt1Var = this.f;
            if (tt1Var != null) {
                tt1Var.setTextColor(svb.w0(svb.ki, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.F6 == null) {
                    i = svb.w0(svb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.F6 != null) {
                    w0 = 553648127;
                } else {
                    w0 = svb.w0(svb.f8, this.A0);
                }
                aVar2.K(w0, false);
            }
        }
        W3();
        w4();
    }

    @Override
    public final void R() {
        gqa gqaVar;
        vw8 vw8Var = this.O;
        if (vw8Var != null && (gqaVar = this.R) != null) {
            vw8Var.setNewMediaCounts(gqaVar.c);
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
        this.a1 = new d80(context, this.T0.getPopupLayout().getSwipeBack(), new ww8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int w0 = svb.w0(svb.n6, this.A0);
            d80 d80Var = this.a1;
            db6 db6Var = (db6) d80Var.e;
            if (db6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fg6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) ul.M2(fg6.M0(2131753832, null), w0, new k00(d80Var, (byte) 6)));
                db6Var.setText(spannableStringBuilder);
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
        l0c a = l0c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, fg6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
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
            if (!this.o2 && !ul.Q1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = ul.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    vy8 vy8Var = this.d;
                    if (i3 >= vy8Var.f.O2) {
                        break;
                    }
                    ef9 a = vy8Var.a(null, vy8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((n2() + i4) + i2));
                xw8 xw8Var = this.a;
                xw8Var.setPadding(0, xw8Var.getPaddingTop(), 0, max);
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
        p66 p66Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = ul.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            wv8 wv8Var = this.a0;
            boolean z = this.G1;
            wv8Var.e = z;
            if (z && this.J1 == 2 && (p66Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * p66Var.getHeight());
                this.a0.setAlpha(this.T1);
                wv8 wv8Var2 = this.a0;
                wv8Var2.x = ul.M(74.0f);
                wv8Var2.setTranslationY(this.a.getMeasuredWidth());
                wv8Var2.invalidate();
            } else {
                wv8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - ul.M(f);
                float min = Math.min(ul.M(74.0f), M - f2);
                wv8 wv8Var3 = this.a0;
                wv8Var3.x = min;
                wv8Var3.setTranslationY(M - min);
                wv8Var3.invalidate();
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
            pz8 pz8Var = this.Z6;
            if (pz8Var != null) {
                pz8Var.b(this.z2);
                this.Z6.invalidate();
                return;
            }
            pz8 pz8Var2 = new pz8(this, this.z2);
            this.Z6 = pz8Var2;
            ((FrameLayout) this.fragmentView).addView(pz8Var2, n0f.e(-1, -1, 55));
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
        jx8 jx8Var = this.v0;
        if (jx8Var != null) {
            jx8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        ix8 ix8Var = this.r;
        if (!this.o6) {
            f4 = f2;
        }
        ix8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            hta htaVar = this.U0;
            if (htaVar.G.getWidth() != 0 && !htaVar.e.isFocused()) {
                htaVar.e.requestFocus();
                ul.G3(htaVar.e);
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
        hta htaVar2 = this.T0;
        if (htaVar2 != null) {
            htaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.F(z2);
        hta htaVar3 = this.T0;
        if (htaVar3 != null) {
            htaVar3.setAlpha(f2);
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
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ul.D2(ataVar);
        }
        wx8 wx8Var = new wx8(this, context, this.A0);
        this.simpleActionBar = wx8Var;
        wx8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new bh0(this, (byte) 5));
        boolean z = this.J0;
        ata ataVar2 = this.simpleActionBar;
        if (z) {
            ataVar2.setBackButtonImage(2131232509);
            this.simpleActionBar.setBackButtonContentDescription(fg6.M0(2131746175, null));
        } else {
            ataVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
        }
    }

    public final void T2() {
        oa7.b(getParentActivity(), this.currentAccount, a(), true, null, new ma6(this, (byte) 18), this.A0);
    }

    public final void T3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            vw8 vw8Var = this.O;
            if (vw8Var != null && vw8Var.isAttachedToWindow()) {
                M = ul.M(232.0f) - (this.a.getMeasuredHeight() - this.O.getY());
            } else {
                M = ul.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            in0 in0Var = this.j6;
            in0Var.a(z, true);
            float f = in0Var.e;
            this.y5.setTranslationY(ul.W1(f, ul.M(60.0f), 0));
            this.y5.setAlpha(f);
            FrameLayout frameLayout = this.y5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            z31 z31Var = z31.x;
            if (z31Var != null) {
                z31Var.l();
            }
        }
    }

    public final void U2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, tt1 tt1Var) {
        sr5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            q11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        gs8 gs8Var = new gs8(this, this.currentAccount, user, null, null, this.A0);
        tt1Var.getLocationOnScreen(new int[2]);
        gs8Var.m2 = tt1Var.j0;
        gs8Var.n2 = tt1Var.k0;
        gs8Var.q2 = tt1Var.getScaleX();
        gs8Var.o2 = tt1Var.getLeft();
        gs8Var.p2 = tt1Var.getTop();
        gs8Var.r2 = tt1Var;
        Drawable rightDrawable = tt1Var.getRightDrawable();
        hm hmVar = this.G;
        if (rightDrawable == hmVar && hmVar != null) {
            Drawable drawable = hmVar.f[0];
            if (drawable instanceof jm) {
                gs8Var.q2 *= 0.98f;
                TLRPC.Document document = ((jm) drawable).e;
                if (document != null) {
                    gf0 gf0Var = new gf0(getParentActivity());
                    xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = sr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && k97.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = sr5.b(document);
                        str = "160_160";
                    }
                    sr5 sr5Var = b;
                    String str2 = str;
                    gf0Var.setLayerNum(7);
                    gf0Var.setRoundRadius(ul.M(4.0f));
                    gf0Var.k(sr5Var, str2, sr5.c(x, document), "140_140", d, document);
                    if (((jm) this.G.f[0]).c()) {
                        gf0Var.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        gs8Var.t2 = k97.j1(document);
                    } else {
                        gs8Var.t2 = k97.j1(document);
                    }
                    gs8Var.s2 = gf0Var;
                    gs8Var.v2 = true;
                }
            }
        }
        showDialog(gs8Var);
    }

    public final void U3() {
        boolean z;
        uk5 uk5Var = this.a7;
        if (uk5Var != null) {
            float f = 0.0f;
            uk5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-uk5Var.getPaddingLeft()));
            float U1 = ul.U1(this.m2, this.n2);
            uk5 uk5Var2 = this.a7;
            uk5Var2.setTranslationY(((this.f.getY() + (-uk5Var2.getPaddingBottom())) - ul.M(24.0f)) + ul.W1(U1, ul.M(6.0f), -ul.M(12.0f)));
            this.a7.i(qo2.f(U1, this.b7, 1342177280));
            if (this.Q1 >= ul.M(82.0f)) {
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
            er8.t(animate.alpha(f), n63.g, 200L);
        }
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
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
        ofFloat.addUpdateListener(new aw8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.I6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.I6.addListener(new lx8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void V2(boolean z) {
        boolean z2;
        boolean c0 = se2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        xj.r(this, false, chat, null, false, z2, z, !c0, new xv8(this, (byte) 12));
    }

    public final void V3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231869);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231870);
            drawable.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.p7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232177);
            drawable2.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new sb8(drawable, drawable2, ul.M(1.0f), -ul.M(1.0f)));
        }
    }

    @Override
    public final void W() {
        int i;
        String str;
        int size;
        int i2;
        vw8 vw8Var = this.O;
        if (vw8Var != null && this.r != null) {
            int closestTab = vw8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        H3(fg6.M0(2131745082, null));
                    } else {
                        H3(fg6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        H3(fg6.G(i2, "Photos", new Object[0]) + ", " + fg6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    H3(fg6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    H3(fg6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    H3(fg6.M0(2131750784, null));
                } else {
                    H3(fg6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    H3(fg6.M0(2131743117, null));
                } else {
                    H3(fg6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    H3(fg6.M0(2131745084, null));
                } else {
                    H3(fg6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    H3(fg6.M0(2131748063, null));
                } else {
                    H3(fg6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    H3(fg6.M0(2131754875, null));
                } else {
                    H3(fg6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                H3(fg6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                H3(this.r.getText());
            } else if (closestTab != 8 && !oqa.x0(closestTab)) {
                if (closestTab == 13) {
                    H3(this.O.Q(true));
                } else if (closestTab == 9) {
                    H3(fg6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    sg7 L0 = qh7.s1(this.currentAccount).L0(a());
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
                    H3(fg6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    p0a F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            o0a o0aVar = (o0a) arrayList.get(i10);
                            if (o0aVar.a == a) {
                                i = o0aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    H3(fg6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    mna mnaVar = this.O.b0;
                    if (mnaVar != null) {
                        i3 = mnaVar.getGiftsCount();
                    }
                    H3(fg6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        H3(fg6.M0(2131745076, null));
                    } else {
                        H3(fg6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                vw8 vw8Var2 = this.O;
                if (z) {
                    H3(vw8Var2.Q(false));
                } else if (vw8Var2.Y(closestTab) > 0) {
                    H3(fg6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    H3(fg6.M0(2131746300, null));
                }
            }
        }
    }

    public final void W1(Canvas canvas, ce9 ce9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float f22 = f2();
        if (f22 < 1.0f) {
            f5 = f2;
            ce9.T0(canvas, rectF, f, f5, (1.0f - f22) * f3, this.A0);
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
            ce9 ce9Var2 = ce9Var;
            float f7 = 0.0f;
            while (ce9Var2 != 0 && ce9Var2 != this.fragmentView) {
                f6 += ce9Var2.getX() - ce9Var2.getScrollX();
                f7 += ce9Var2.getY() - ce9Var2.getScrollY();
                if (ce9Var2.getParent() instanceof View) {
                    ce9Var2 = (View) ce9Var2.getParent();
                } else {
                    ce9Var2 = 0;
                }
            }
            float f8 = f3 * f22;
            float scrollX = f6 + ce9Var.getScrollX();
            float scrollY = f7 + ce9Var.getScrollY();
            kz8 kz8Var = this.G5;
            Matrix matrix = kz8Var.g;
            m35 m35Var = kz8Var.h;
            if (kz8Var.b != null) {
                matrix.set(kz8Var.f);
                matrix.postTranslate(-scrollX, -scrollY);
                m35Var.b.set(matrix);
                m35Var.a(f4, f5, f8, canvas2, rectF2);
            }
        }
    }

    public final void W3() {
        X3(this.E6);
    }

    public final void X1(int i, View view) {
        boolean z;
        sy5 K = sy5.K(this, view);
        K.Z(this.a.a1(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232111, fg6.M0(2131751725, null), new ma6(this, (byte) 5), z);
        K.b(2131232124, fg6.M0(2131751293, null), new ma6(this, (byte) 6), false);
        K.b(2131232116, fg6.M0(2131745996, null), new ej7(this, i, (byte) 11), true);
        K.c0();
    }

    public final boolean X2() {
        if (getMessagesController().O1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void X3(float f) {
        int S0;
        gh7 gh7Var = this.F6;
        if (gh7Var != null) {
            S0 = qo2.f(0.25f, gh7Var.m(svb.I.o()), -1);
        } else {
            S0 = ul.S0(this.n6, 1.0f, svb.w0(svb.oi, this.A0), svb.w0(svb.Dj, this.A0));
        }
        int i = svb.Dj;
        int f2 = qo2.f(this.K5, svb.w0(i, this.A0), -1);
        int f3 = qo2.f(Math.max(this.n6, this.U5), qo2.f(f, S0, -1), f2);
        hm hmVar = this.G;
        if (hmVar != null) {
            hmVar.k(Integer.valueOf(f3));
        }
        hm hmVar2 = this.H;
        if (hmVar2 != null) {
            hmVar2.k(Integer.valueOf(qo2.f(this.n6, qo2.f(f, S0, -1711276033), svb.w0(i, this.A0))));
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
                String M0 = fg6.M0(2131751725, null);
                String M02 = fg6.M0(2131743789, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = i08.k0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = fg6.M0(2131746340, null);
                        M02 = fg6.M0(2131752735, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = fg6.M0(2131746335, null);
                        M02 = fg6.M0(2131752667, null);
                    } else if (i == this.M3) {
                        str = ijc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = fg6.M0(2131746353, null);
                        M02 = fg6.M0(2131743262, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = fg6.M0(2131746970, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.d0(this.w2.birthday);
                        M02 = fg6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = fg6.M0(2131753706, null);
                    }
                }
                sy5 K = sy5.K(this, view);
                K.Z(this.a.a1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232428, fg6.M0(2131746331, null), new ma6(this, (byte) 7), false);
                    }
                    K.b(2131232221, fg6.M0(2131746333, null), new ma6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232111, M0, new ic8(this, str, M02, (byte) 13), false);
                }
                if (i == this.P3) {
                    K.b(2131232124, fg6.M0(2131746339, null), new ma6(this, (byte) 10), false);
                    K.b(2131232116, fg6.M0(2131746338, null), new Runnable(this) {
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
                                    String M03 = fg6.M0(2131752736, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M03;
                                    wdVar.U = fg6.M0(2131752737, null);
                                    alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                        @Override
                                        public final void r(wd wdVar2, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new jw8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new jw8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    profileActivity.showDialog(wdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fg6.M0(2131752668, null);
                                    wd wdVar2 = alertDialog$Builder2.a;
                                    wdVar2.S = M04;
                                    wdVar2.U = fg6.M0(2131752669, null);
                                    alertDialog$Builder2.j(fg6.M0(2131745996, null), new td() {
                                        @Override
                                        public final void r(wd wdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new jw8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new jw8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                    profileActivity.showDialog(wdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232124, fg6.M0(2131746334, null), new ma6(this, (byte) 11), false);
                    K.b(2131232116, fg6.M0(2131746332, null), new Runnable(this) {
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
                                    String M03 = fg6.M0(2131752736, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M03;
                                    wdVar.U = fg6.M0(2131752737, null);
                                    alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                        @Override
                                        public final void r(wd wdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new jw8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new jw8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    profileActivity.showDialog(wdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fg6.M0(2131752668, null);
                                    wd wdVar2 = alertDialog$Builder2.a;
                                    wdVar2.S = M04;
                                    wdVar2.U = fg6.M0(2131752669, null);
                                    alertDialog$Builder2.j(fg6.M0(2131745996, null), new td() {
                                        @Override
                                        public final void r(wd wdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new jw8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new jw8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.r(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                    profileActivity.showDialog(wdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232124, fg6.M0(2131746295, null), new ma6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231901, fg6.M0(2131746321, null), new ma6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232124, fg6.M0(2131746400, null), new Runnable(this) {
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
                                        profileActivity.showDialog((qy0) xj.l(profileActivity.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), userFull2.birthday, new j75(profileActivity, userFull2, (byte) 21), new ma6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = fg6.M0(2131753702, null);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.S = M03;
                                        wdVar.U = fg6.M0(2131753703, null);
                                        alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar2, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fg6.M0(2131746357, null);
                                        wd wdVar2 = alertDialog$Builder2.a;
                                        wdVar2.S = M04;
                                        wdVar2.U = fg6.M0(2131746358, null);
                                        alertDialog$Builder2.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232116, fg6.M0(2131745996, null), new Runnable(this) {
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
                                        profileActivity.showDialog((qy0) xj.l(profileActivity.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), userFull2.birthday, new j75(profileActivity, userFull2, (byte) 21), new ma6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = fg6.M0(2131753702, null);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.S = M03;
                                        wdVar.U = fg6.M0(2131753703, null);
                                        alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fg6.M0(2131746357, null);
                                        wd wdVar2 = alertDialog$Builder2.a;
                                        wdVar2.S = M04;
                                        wdVar2.U = fg6.M0(2131746358, null);
                                        alertDialog$Builder2.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && se2.K(M03, false) != null) {
                            K.b(2131232111, fg6.M0(2131746356, null), new yo8(this, M03, (byte) 17), false);
                        }
                        K.b(2131232124, fg6.M0(2131746359, null), new ma6(this, (byte) 8), false);
                        K.b(2131232116, fg6.M0(2131745996, null), new Runnable(this) {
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
                                        profileActivity.showDialog((qy0) xj.l(profileActivity.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), userFull2.birthday, new j75(profileActivity, userFull2, (byte) 21), new ma6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = fg6.M0(2131753702, null);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.S = M032;
                                        wdVar.U = fg6.M0(2131753703, null);
                                        alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.s7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fg6.M0(2131746357, null);
                                        wd wdVar2 = alertDialog$Builder2.a;
                                        wdVar2.S = M04;
                                        wdVar2.U = fg6.M0(2131746358, null);
                                        alertDialog$Builder2.j(fg6.M0(2131745996, null), new td() {
                                            @Override
                                            public final void r(wd wdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new jw8(profileActivity2, (byte) 0));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.s7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new jw8(profileActivity2, (byte) 3));
                                                        profileActivity2.j4(false, false);
                                                        profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                        profileActivity.showDialog(wdVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232124, fg6.M0(2131746352, null), new ma6(this, (byte) 13), false);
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
        float U1;
        gf0 currentItemView;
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
        tt1 tt1Var;
        int w0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = ul.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float I1 = I1();
        c4();
        xw8 xw8Var = this.a;
        if (xw8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xw8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        v4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            xw8 xw8Var2 = this.a;
            if (this.Q1 > n2() && this.Q1 < (d2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            xw8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            H1();
            return;
        }
        int n2 = n2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (se2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            v4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = ul.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (to9.v(I1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - ul.M(21.0f));
            if (!this.G1) {
                l19 l19Var = this.u0;
                if (l19Var != null) {
                    f12 = -ul.M(29.0f);
                    jt7 jt7Var = l19Var.n;
                    if (jt7Var != null && jt7Var.c) {
                        f12 = jt7Var.e.centerY();
                    }
                } else {
                    f12 = -ul.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = ul.m;
                } else {
                    i6 = 0;
                }
                this.b2 = ul.T1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - ul.M(21.0f)), I1);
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
                float w = ez6.w(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - o2(), 1.0f, 0.0f);
                this.i2 = w;
                f3 = 18.0f;
                this.c2 = (ul.T1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                jx8 jx8Var = this.v0;
                if (jx8Var != null) {
                    jx8Var.invalidate();
                }
                h19 h19Var = this.w0;
                if (h19Var != null) {
                    h19Var.invalidate();
                }
                float min = Math.min(ul.O(2000.0f), Math.max(ul.O(1100.0f), Math.abs(this.j2))) / ul.O(1100.0f);
                d2();
                boolean z3 = this.p2;
                int i8 = yt7.w4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean A2 = A2();
                            hta htaVar = this.T0;
                            if (!A2) {
                                htaVar.S(21);
                            } else {
                                htaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        hta htaVar2 = this.U0;
                        if (htaVar2 != null) {
                            htaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        yt7.e().k(i8, Boolean.TRUE);
                        h4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = ul.U1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        jx8 jx8Var2 = this.v0;
                        if (jx8Var2 != null && !jx8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new bb4((byte) 1));
                            this.k2.setDuration((((1.0f - U12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(n63.j);
                            this.k2.setDuration(((1.0f - U12) * 250.0f) / min);
                        }
                        this.k2.addListener(new lx8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = ul.m;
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
                            f4 = (-(1.0f - this.T1)) * ul.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(ul.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - d2()) - ul.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(p2(ul.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(q2((((f14 - d2()) - ul.O(10.0f)) - this.r.getBottom()) + f4));
                        U3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        yt7.e().k(i8, Boolean.TRUE);
                        h4(true);
                        hta htaVar3 = this.T0;
                        if (htaVar3 != null) {
                            htaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        hta htaVar4 = this.U0;
                        if (htaVar4 != null) {
                            htaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = ul.U1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(n63.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((U1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(svb.w0(svb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof flc;
                            gx8 gx8Var = this.f0;
                            if (z5) {
                                gx8Var.b0 = false;
                            } else {
                                gx8Var.b0 = true;
                                gx8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new lx8(this, (byte) 6));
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
                    i5 = ul.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (ul.p * 21.0f));
                this.f.setPivotY(tt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = ul.W1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                jx8 jx8Var3 = this.v0;
                if (jx8Var3 != null) {
                    jx8Var3.setExpandProgress(1.0f);
                }
                h19 h19Var2 = this.w0;
                if (h19Var2 != null) {
                    h19Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) ul.T1(v2(), 0.0f, this.T1));
                this.Y.setTranslationX(ul.T1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(ul.T1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - ul.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + ul.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + ul.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + ul.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + ul.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + ul.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + ul.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + ul.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + ul.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                gx8 gx8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                gx8Var2.I = f16;
                gx8Var2.J = f17;
                gx8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = svb.w0(svb.v8, this.A0);
                }
                aVar.L(qo2.f(this.T1, w0, -1), false);
                a1a a1aVar = this.L;
                if (a1aVar != null) {
                    a1aVar.b(qo2.f(this.T1, svb.w0(svb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.F6 == null) {
                        i11 = qo2.f(this.T1, svb.w0(svb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                h63 h63Var = this.J;
                if (h63Var != null) {
                    h63Var.a(this.T1);
                    this.f.invalidate();
                }
                h63 h63Var2 = this.K;
                if (h63Var2 != null) {
                    h63Var2.a(this.T1);
                    this.f.invalidate();
                }
                X3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) ul.T1(ul.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) ul.T1(ul.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                U3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = ul.W1(I1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    l19 l19Var2 = this.u0;
                    if (l19Var2 != null) {
                        f5 = l19Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = ul.T1(f5, 96.0f, I1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - I1;
                }
                wv8 wv8Var = this.a0;
                if (wv8Var != null) {
                    if (this.G1) {
                        wv8Var.setAlpha(this.T1);
                    } else {
                        wv8Var.setAlpha(f6);
                    }
                }
                jx8 jx8Var4 = this.v0;
                if (jx8Var4 != null) {
                    jx8Var4.invalidate();
                }
                h19 h19Var3 = this.w0;
                if (h19Var3 != null) {
                    h19Var3.r = this.G1;
                    float l = Utilities.l((I1 - 0.3f) / 0.7f);
                    if (h19Var3.n != l) {
                        h19Var3.n = l;
                        h19Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = ul.T1(s2(0), 1.12f, I1);
                } else {
                    f7 = (0.12f * I1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    lx8 lx8Var = this.v6;
                    valueAnimator4.removeListener(lx8Var);
                    this.k2.addListener(lx8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    c2();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M = (((this.c2 * 100.0f) / 42.0f) * ul.M(42.0f)) - ul.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + ul.M(16.0f) + M);
                    this.i0.setTranslationY(this.Y.getY() + ul.M(-10.0f) + M);
                    this.j0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                    this.j0.setTranslationY(this.Y.getY() + ul.M(26.5f) + M);
                    this.k0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                    this.k0.setTranslationY(this.Y.getY() + ul.M(24.0f) + M);
                    this.l0.setTranslationX(this.Y.getX() + ul.M(28.0f) + M);
                    this.l0.setTranslationY(this.Y.getY() + ul.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = ul.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight());
                if (this.G1) {
                    f8 = this.T1;
                } else {
                    f8 = I1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = xg4.A(1.0f, this.T1, 0.0f, (ul.M(7.0f) * I1) + ul.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(ul.p * 11.0f)) * I1) + f18 + ul.M(24.0f);
                if (this.G1) {
                    f9 = (this.C6 - ul.M(109.0f)) + ul.M(48.0f);
                } else {
                    f9 = -ul.O(46.0f);
                }
                hz8 hz8Var = this.Y6;
                if (hz8Var != null) {
                    hz8Var.setAlpha((int) (255.0f * I1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = ul.T1(s2(1), 1.0f, I1);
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
                    min2 = ul.T1(t2(f9, 0, this.f), min2, I1);
                    min3 = ul.T1(t2(f9, 1, this.r), min3, I1);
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
                if (ul.Q1()) {
                    i4 = ul.M(490.0f);
                } else {
                    i4 = ul.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - ul.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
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
        ef9 ef9Var;
        View view;
        if ((this.J0 || (!ul.Q1() && !this.o2)) && this.f0.getImageReceiver().E() && !ul.C1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                ef9Var = null;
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
                xw8 xw8Var = this.a;
                View G = xw8Var.G(view);
                if (G != null) {
                    ef9Var = xw8Var.U(G);
                }
                if (ef9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(ef9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), n63.h);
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
        if (!this.q1 && se2.c0(this.F2)) {
            xv7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new pg2(notificationsController, -this.f1, new ow8(this, (byte) 0), (byte) 6));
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
        wy8 wy8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((wy8Var = this.N) != null && (valueAnimator = wy8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        jz8 jz8Var = this.d1;
        if (jz8Var != null) {
            jz8Var.F.setTranslate(0.0f, this.b2 - jz8Var.y);
            jz8 jz8Var2 = this.d1;
            RadialGradient radialGradient = jz8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(jz8Var2.F);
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
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.K6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.ji));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.h8));
        hashSet.add(Integer.valueOf(svb.qi));
        hashSet.add(Integer.valueOf(svb.ki));
        hashSet.add(Integer.valueOf(svb.gd));
        hashSet.add(Integer.valueOf(svb.f8));
    }

    public final boolean b2() {
        fp5 fp5Var;
        if (this.J1 != 0 && (fp5Var = this.parentLayout) != null && fp5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof gw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void b3(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !qh7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().u5(new ma6(this, (byte) 28), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xj.r(this, false, chat, X1, z2, true, false, true, new sw8(this, X1));
            } else if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (h41.a(this)) {
                    h41.d(this, false).j();
                }
            } else if (this.l1) {
                xj.g0(this, this.e1, X1, null, this.E2, false, null, new gg1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = fg6.M0(2131753677, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = ul.U2(fg6.a0("AreYouSureBlockContact2", null, 2131754104, nx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(fg6.M0(2131753678, null), new xv8(this, (byte) 11));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, this.A0);
                }
            }
        }
    }

    public final void b4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        l19 l19Var = this.u0;
        float f = 1.0f;
        if (z) {
            l19Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            l19 l19Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            l19Var2.setVisibility(i);
        } else {
            l19Var.setHideProgress(this.d2);
        }
        jx8 jx8Var = this.v0;
        if (jx8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = ul.T1(1.0f, 0.0f, ul.z1(f2, 0.0f, 0.5f));
            }
            jx8Var.setAlpha(f);
        }
        d4();
    }

    public final void c2() {
        if (this.a == null) {
            return;
        }
        float h = iq1.h(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = h;
        if (this.G1) {
            h = ul.T1(this.C6, h, this.T1);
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
                xsc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            qe2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    n06.y0(getParentActivity(), -chat.id, accountInstance, new db8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            xsc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void c4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float I1 = 1.0f - ((1.0f - I1()) * this.simpleActionBar.getActionModeFactor());
            ku kuVar = this.Z;
            if (kuVar != null && this.R1 != I1) {
                this.R1 = I1;
                kuVar.invalidate();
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
    public final ce9 d() {
        return this.a;
    }

    public final int d2() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return ul.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void d3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && ijc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                f10.v(fg6.a0(null, null, 2131743339, ai3.s(a())), h41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            wk5.h.a();
        }
        showDialog(new w15(getParentActivity(), this.currentAccount, a(), null, null));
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
                a = t1f.a(1.0f - (this.Q1 / d2), 0.0f, 1.0f);
            } else {
                a = t1f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            tt1 tt1Var = this.f;
            if (tt1Var != null) {
                tt1Var.setTextColor(this.X5);
            }
            ix8 ix8Var = this.r;
            if (ix8Var != null) {
                ix8Var.setTextColor(this.Y5);
            }
            W3();
            if (z3) {
                yt7.e().k(yt7.w4, Boolean.TRUE);
            }
            jz8 jz8Var = this.d1;
            if (jz8Var != null) {
                jz8Var.invalidate();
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
        vy8 vy8Var;
        boolean z;
        fp5 fp5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        xw8 xw8Var;
        xw8 xw8Var2;
        md9 md9Var;
        if (i != yt7.G5 && i != yt7.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = qh7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        o4(true);
                    }
                    if ((intValue & 1024) != 0 && (xw8Var2 = this.a) != null && (md9Var = (md9) xw8Var2.M(this.H3, false)) != null) {
                        this.d.t(md9Var, this.H3);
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
                    if (objArr3 != null && (xw8Var = this.a) != null) {
                        int childCount = xw8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof ric) {
                                ((ric) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == yt7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    m4(true);
                    o4(false);
                }
            } else if (i != yt7.N && i != yt7.d1) {
                if (i == yt7.c0) {
                    if (this.j1) {
                        ul.e3(new yo8(this, objArr, (byte) 23));
                    }
                } else if (i == yt7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        j4(false, false);
                        k54 k54Var = this.Y1;
                        if (k54Var != null) {
                            k54Var.i();
                        }
                    }
                } else if (i == yt7.i0) {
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
                } else if (i == yt7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && se2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = qh7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            vw8 vw8Var = this.O;
                            if (vw8Var != null) {
                                vw8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Q1(false);
                                }
                            }
                            jx8 jx8Var = this.v0;
                            if (jx8Var != null && (chatFull3 = this.v2) != null) {
                                jx8Var.setStories(chatFull3.stories);
                            }
                            h19 h19Var = this.w0;
                            if (h19Var != null) {
                                h19Var.c();
                            }
                            gx8 gx8Var = this.f0;
                            if (gx8Var != null) {
                                gx8Var.setHasStories(X2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = j21.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                wv8 wv8Var = this.a0;
                                if (wv8Var != null) {
                                    wv8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == yt7.V) {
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
                        hx8 hx8Var = this.o0;
                        if (hx8Var != null && !this.q1) {
                            hx8Var.setChatInfo(this.v2);
                        }
                        j4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            Q1(true);
                        }
                        k54 k54Var2 = this.Y1;
                        if (k54Var2 != null) {
                            k54Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            h2(true);
                        }
                        S3();
                        u4();
                        jx8 jx8Var2 = this.v0;
                        if (jx8Var2 != null && (chatFull = this.v2) != null) {
                            jx8Var2.setStories(chatFull.stories);
                        }
                        h19 h19Var2 = this.w0;
                        if (h19Var2 != null) {
                            h19Var2.c();
                        }
                        gx8 gx8Var2 = this.f0;
                        if (gx8Var2 != null) {
                            gx8Var2.setHasStories(X2());
                        }
                        vw8 vw8Var2 = this.O;
                        if (vw8Var2 != null) {
                            vw8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == yt7.s) {
                    removeSelfFromStack(true);
                } else if (i == yt7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (fp5Var = this.parentLayout) != null && fp5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == yt7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        j4(false, false);
                    }
                } else if (i == yt7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        y2b y2bVar = this.T;
                        if (y2bVar != null) {
                            y2bVar.set(userFull.stars_rating);
                        }
                        jx8 jx8Var3 = this.v0;
                        if (jx8Var3 != null) {
                            jx8Var3.setStories(this.w2.stories);
                        }
                        h19 h19Var3 = this.w0;
                        if (h19Var3 != null) {
                            h19Var3.c();
                        }
                        gx8 gx8Var3 = this.f0;
                        if (gx8Var3 != null) {
                            gx8Var3.setHasStories(X2());
                        }
                        vw8 vw8Var3 = this.O;
                        if (vw8Var3 != null) {
                            vw8Var3.setUserInfo(this.w2);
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
                            vw8 vw8Var4 = this.O;
                            if (vw8Var4 != null) {
                                vw8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                W();
                                gqa gqaVar = this.R;
                                if (gqaVar == null || gqaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    Y2(true);
                                }
                            }
                        }
                        S3();
                        u4();
                        if (this.x2 == null && !C2()) {
                            vz8 vz8Var = new vz8(this.currentAccount);
                            this.x2 = vz8Var;
                            ma6 ma6Var = new ma6(this, (byte) 19);
                            if (vz8Var.c) {
                                ma6Var.run();
                            } else {
                                vz8Var.h.add(ma6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!C2()) {
                            mz8 mz8Var = this.z2;
                            mz8 c = mz8.c(this.currentAccount, this.w2, mz8Var);
                            this.z2 = c;
                            if (c != mz8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                ma6 ma6Var2 = new ma6(this, (byte) 20);
                                if (c.b) {
                                    ma6Var2.run();
                                } else {
                                    c.h.add(ma6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean x2 = x2();
                            hta htaVar = this.T0;
                            if (x2) {
                                htaVar.S(44);
                            } else {
                                htaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != yt7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                k97 k97Var = (k97) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = k97Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (vy8Var = this.d) != null) {
                                        vy8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == yt7.n4) {
                        xw8 xw8Var3 = this.a;
                        if (xw8Var3 != null) {
                            xw8Var3.m1();
                        }
                    } else if (i == yt7.C4) {
                        j4(false, false);
                    } else if (i == yt7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        p4();
                        vy8 vy8Var2 = this.d;
                        if (vy8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                vy8Var2.f();
                            }
                        }
                    } else if (i == yt7.v5) {
                        if (this.q1) {
                            o4(false);
                        }
                    } else if (i == yt7.F1) {
                        gz8 gz8Var = this.e;
                        if (gz8Var != null) {
                            gz8Var.c = gz8.I(this);
                            this.e.w.clear();
                            this.e.K();
                            gz8 gz8Var2 = this.e;
                            gz8Var2.J(gz8Var2.E);
                        }
                    } else if (i == yt7.e0) {
                        o4(false);
                    } else if (i != yt7.A5 && i != yt7.K5) {
                        if (i == yt7.l3) {
                            hta htaVar2 = this.T0;
                            if (htaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                htaVar2.Q(20, z3);
                            }
                            V3();
                        } else if (i == yt7.k5) {
                            V3();
                        } else if (i == yt7.B3) {
                            j4(false, false);
                        } else if (i == yt7.F3) {
                            j4(false, false);
                        } else if (i == yt7.G3) {
                            j4(false, false);
                        } else if (i == yt7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                fp5 fp5Var2 = this.parentLayout;
                                if (fp5Var2 != null && fp5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == yt7.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                p4();
                                W();
                                vy8 vy8Var3 = this.d;
                                if (vy8Var3 != null) {
                                    vy8Var3.f();
                                }
                            }
                        } else if (i == yt7.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !C2()) {
                                if (this.N4 < 0) {
                                    p4();
                                    W();
                                    vy8 vy8Var4 = this.d;
                                    if (vy8Var4 != null) {
                                        vy8Var4.f();
                                    }
                                    ul.e3(new ma6(this, (byte) 21));
                                    return;
                                }
                                vw8 vw8Var5 = this.O;
                                if (vw8Var5 != null) {
                                    vw8Var5.S1(true);
                                }
                            }
                        } else if (i == yt7.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                p4();
                                W();
                                xw8 xw8Var4 = this.a;
                                if (xw8Var4 != null && xw8Var4.e0()) {
                                    this.a.post(new ma6(this, (byte) 22));
                                    return;
                                }
                                vy8 vy8Var5 = this.d;
                                if (vy8Var5 != null) {
                                    vy8Var5.f();
                                }
                            }
                        } else if (i == yt7.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                qm6 qm6Var = this.C1;
                                if (qm6Var != null && (chatParticipant = (TLRPC.ChatParticipant) qm6Var.f(longValue5)) != null) {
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
                                        ul.X3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        gx8 gx8Var4 = this.f0;
                        if (gx8Var4 != null) {
                            gx8Var4.setHasStories(X2());
                            this.f0.setRoundRadiusForExpand((int) ul.T1(v2(), 0.0f, this.l2));
                        }
                        jx8 jx8Var4 = this.v0;
                        if (jx8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                jx8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                jx8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Q1(true);
            }
        } else if (se2.R(qh7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new en0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        is5 is5Var = this.r0;
        if (is5Var != null && is5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        is5 is5Var = this.r0;
        if ((is5Var == null || dialog != is5Var.c) && super.dismissDialogOnPause(dialog)) {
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
        if (imageReceiver.t() instanceof flc) {
            return ((flc) imageReceiver.t()).a.a();
        }
        return ul.p(this.f0.getImageReceiver().n());
    }

    public final void e3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new jw6(this, z, zArr, (byte) 16), new og(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        yt7.e().k(yt7.N4, new Object[0]);
    }

    public final void e4() {
        int i;
        vw8 vw8Var = this.O;
        if (vw8Var != null && this.s6 != 0) {
            int i2 = 0;
            if (vw8Var.isAttachedToWindow()) {
                if (this.H5) {
                    i = ul.M(44.0f);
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
                int w0 = svb.w0(svb.a7, this.A0);
                float f22 = f2();
                if (f22 > 0.0f) {
                    Bitmap bitmap = this.G5.a;
                    if (bitmap == null) {
                        pixel = 0;
                    } else {
                        pixel = bitmap.getPixel(bitmap.getWidth() / 2, 0);
                    }
                    w0 = qo2.f(f22, w0, pixel);
                }
                n35 n35Var = this.R5;
                if (n35Var.b != w0) {
                    n35Var.a(w0);
                    z25[] z25VarArr = {this.S5, this.T5};
                    for (int i2 = 0; i2 < 2; i2++) {
                        z25 z25Var = z25VarArr[i2];
                        if (z25Var != null) {
                            z25Var.updateColors();
                            z25Var.invalidateSelf();
                        }
                    }
                }
            }
            vw8 vw8Var = this.O;
            z = (vw8Var != null && vw8Var.getParent() == this.a && this.O.isAttachedToWindow()) ? false : false;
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
                    if (se2.T(this.F2)) {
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
                        z10 = se2.w(4, this.F2);
                        if (se2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && se2.h(this.F2)) {
                            z11 = true;
                        }
                        if (se2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!se2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((se2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && se2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!se2.h(chat) && (!z7 || !se2.w(25, this.F2))) {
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
                        yv8 yv8Var = new yv8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof ce9) {
                            drawable = ((ce9) view.getParent()).a1(view, false);
                        } else {
                            drawable = null;
                        }
                        sy5 K = sy5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232121, fg6.M0(2131745274, null), new zv8(this, X1, (byte) 0), !z4);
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
                            i2 = 2131751260;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751233;
                        }
                        K.l(i4, fg6.M0(i2, null), new a37(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751262;
                        } else {
                            i3 = 2131745220;
                        }
                        K.l(2131232057, fg6.M0(i3, null), new dk8(yv8Var, (byte) 14), z10);
                        K.l(2131232284, fg6.M0(2131752514, null), new rv7(this, channelParticipant2, chatParticipant, X1, yv8Var, (byte) 10), z12);
                        K.m(2131232336, new yo8(this, chatParticipant, (byte) 16), fg6.M0(2131748802, null), z13, true);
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

    public final hm g2(long j) {
        if (this.H == null) {
            hm hmVar = new hm(ul.M(17.0f), 2, this.f, false);
            this.H = hmVar;
            int M = ul.M(1.0f);
            hmVar.J = 0;
            hmVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        hm hmVar2 = this.H;
        if (i != 0) {
            hmVar2.j(j, false);
        } else {
            hmVar2.g(null, false);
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
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, ijc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", ijc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, se2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", se2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, fg6.M0(2131752956, null)), 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void g4() {
        if (this.simpleActionBar != null && this.a6 != null) {
            sz8 sz8Var = this.f6;
            if (sz8Var != null) {
                float m2 = m2();
                if (sz8Var.n != m2) {
                    sz8Var.n = m2;
                    sz8Var.b();
                }
                sz8 sz8Var2 = this.f6;
                float f2 = f2();
                if (sz8Var2.o != f2) {
                    sz8Var2.o = f2;
                    sz8Var2.b();
                }
            }
            int f = qo2.f(Math.max(this.U5, this.n6), this.W5, i2(svb.G6));
            if (this.Z5 != f) {
                this.Z5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int a2 = this.b6.a2();
            if (this.h6 != a2) {
                this.h6 = a2;
                this.simpleActionBar.h0();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final dm0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final nvb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        x10 x10Var = new x10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            arrayList.addAll(vw8Var.getThemeDescriptions());
        }
        arrayList.add(new swb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        arrayList.add(new swb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (rwb) null, svb.d8));
        arrayList.add(new swb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.li));
        arrayList.add(new swb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.mi));
        arrayList.add(new swb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ni));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.x6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.o6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.u6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.v6));
        arrayList.add(new swb(this.a, 0, new Class[]{lja.class}, new String[]{"detailTextView"}, (Drawable[]) null, (rwb) null, svb.z6));
        int i = svb.Hi;
        arrayList.add(new swb(this.a, 0, new Class[]{lja.class}, new String[]{"yesButton"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.Di;
        arrayList.add(new swb(this.a, 131072, new Class[]{lja.class}, new String[]{"yesButton"}, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.Fi;
        arrayList.add(new swb(this.a, 196608, new Class[]{lja.class}, new String[]{"yesButton"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.a, 0, new Class[]{lja.class}, new String[]{"noButton"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.a, 131072, new Class[]{lja.class}, new String[]{"noButton"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.a, 196608, new Class[]{lja.class}, new String[]{"noButton"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
        arrayList.add(new swb(this.a, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, x10Var, svb.n6));
        boolean z = this.o6;
        tt1 tt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new swb(tt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (rwb) null, svb.Dj));
            arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (rwb) null, svb.d6));
            return arrayList;
        }
        arrayList.add(new swb(tt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (rwb) null, svb.pi));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (rwb) null, svb.oi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return svb.w0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        nvb nvbVar = this.A0;
        if (nvbVar != null) {
            drawable = nvbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final void h2(boolean z) {
        qm6 qm6Var;
        final int i;
        if (!this.B1 && (qm6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (qm6Var.m() != 0 && z) {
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
                    ul.f3(new bw8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
            presentFragment(new u69(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (ijc.c(this.w2)) {
                f10.v(fg6.a0(null, null, 2131743339, ai3.s(this.e1)), h41.b0(this), 2131624012, 36);
            } else {
                showDialog(new w15(getParentActivity(), this.currentAccount, this.e1, null, null));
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
        vw8 vw8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.o6 && ((vw8Var = this.O) == null || !vw8Var.s0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            hta htaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            F3(htaVar, z3, z);
            hta htaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            F3(htaVar2, z4, z);
            hta htaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            F3(htaVar3, z5, z);
            vw8 vw8Var2 = this.O;
            if (vw8Var2 != null && vw8Var2.J != null && vw8Var2.h0(vw8Var2.getClosestTab()) && !this.O.s0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            hta htaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            F3(htaVar4, z2, z7);
            vw8 vw8Var3 = this.O;
            if (vw8Var3 != null) {
                boolean z10 = this.o6;
                if (z && !z6) {
                    z8 = true;
                }
                if (vw8Var3.v2 != z10) {
                    vw8Var3.v2 = z10;
                    vw8Var3.C(z, z8);
                }
            }
        }
    }

    public final int i2(int i) {
        int i2;
        int w0 = svb.w0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i != svb.G6 && i != svb.j5 && i != svb.n6 && i != svb.o6 && i != svb.p6 && i != svb.q6 && i != svb.r6 && i != svb.s6 && i != svb.t6 && i != svb.u6 && i != svb.v6 && i != svb.X8 && i != svb.J6 && i != svb.v8 && i != svb.V6 && i != svb.ui && i != svb.Xc && i != svb.Xl && i != svb.zi && i != svb.xi && i != svb.u7 && i != svb.t7 && i != svb.w7 && i != svb.Wl) {
                i2 = -922746881;
                if (i != svb.o9 && i != svb.p9 && i != svb.m9 && i != svb.x7) {
                    if (i != svb.ji && i != svb.ce && i != svb.Ji) {
                        if (i != svb.Ce && i != svb.K6) {
                            if (i == svb.M6) {
                                i2 = 1090519039;
                            } else if (i == svb.c7) {
                                i2 = 452984831;
                            } else if (i == svb.yi) {
                                i2 = 352321535;
                            } else if (i == svb.e7) {
                                i2 = 268435455;
                            } else if (i == svb.ti) {
                                i2 = -1275068417;
                            } else if (i == svb.l8) {
                                i2 = -4655688;
                            } else if (i == svb.p7) {
                                i2 = -18248;
                            } else if (i != svb.L6 && i != svb.I6) {
                                if (i != svb.y6 && i != svb.z6 && i != svb.A6 && i != svb.B6 && i != svb.C6 && i != svb.D6 && i != svb.E6 && i != svb.F6 && i != svb.H6 && i != svb.m6 && i != svb.p5 && i != svb.q5 && i != svb.r5 && i != svb.g9 && i != svb.q9 && i != svb.f7) {
                                    if (i == svb.d7) {
                                        i2 = 620756991;
                                    } else if (i != svb.i6 && i != svb.j6) {
                                        if (i != svb.G8 && i != svb.Ai) {
                                            if (i == svb.a6) {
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
            return qo2.f(f, w0, i2);
        }
        return w0;
    }

    public final void i3() {
        boolean z;
        d99 d99Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = uic.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    is5 is5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    is5Var.n(z, new ma6(this, (byte) 25), new yg8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    wv8 wv8Var = this.a0;
                    if (wv8Var != null) {
                        tv8 i = wv8.i(14, wv8Var.a);
                        if (i != null && (d99Var = i.k) != null) {
                            d99Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    ksb ksbVar = this.N2;
                    if (ksbVar != null) {
                        ksbVar.getImageView().d();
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
            if (ijc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            c8 c8Var = this.X0;
            if (z) {
                i = 2131231916;
            } else {
                i = 2131231917;
            }
            c8Var.setIcon(i);
            c8 c8Var2 = this.X0;
            if (z) {
                i2 = 2131746295;
            } else {
                i2 = 2131746294;
            }
            c8Var2.setText(fg6.M0(i2, null));
            c8 c8Var3 = this.W0;
            if (ijc.p(X1) == null) {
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
                w0 = svb.w0(svb.w8, this.A0);
            } else if (!this.L5 || f2() <= 0.5f) {
                if (!this.o6 && this.U5 <= 0.5f) {
                    gh7 gh7Var = this.F6;
                    if (gh7Var != null) {
                        w0 = gh7Var.d(svb.I.o());
                    } else {
                        w0 = svb.w0(svb.s8, this.A0);
                    }
                } else {
                    w0 = svb.w0(svb.d6, this.A0);
                }
            } else {
                return false;
            }
            if (qo2.h(w0) > 0.699999988079071d) {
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
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final hm j2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            hm hmVar = new hm(ul.M(24.0f), 2, this.f, false);
            this.G = hmVar;
            if (this.H0) {
                hmVar.a();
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
        Bundle k = gu2.k("addToGroup", true);
        k.putLong("chatId", this.F2.id);
        ah5 ah5Var = new ah5(k);
        TLRPC.ChatFull chatFull = this.v2;
        ah5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            qm6 qm6Var = new qm6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                qm6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ah5Var.K = qm6Var;
        }
        ah5Var.y = new xv8(this, (byte) 9);
        presentFragment(ah5Var);
    }

    public final void j4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                m4(false);
            }
            p4();
        } else if (!z2 && this.a.isInLayout()) {
            xw8 xw8Var = this.a;
            if (!xw8Var.H) {
                return;
            }
            xw8Var.post(new ga8((byte) 2, this, z));
        } else {
            iy8 iy8Var = new iy8(this);
            iy8Var.a = this.O2;
            iy8Var.e(iy8Var.b);
            ArrayList arrayList = iy8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = iy8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            iy8Var.f = this.x4;
            iy8Var.g = this.y4;
            if (z) {
                m4(false);
            }
            t3();
            p4();
            iy8Var.e(iy8Var.c);
            try {
                p48.a(iy8Var, true).c(this.d);
            } catch (Exception e) {
                if4.g(e, true);
                this.d.f();
            }
            int i = this.J6;
            if (i >= 0) {
                this.c.g1(i, this.K6 - this.a.getPaddingTop());
            }
            ul.X3(this.a);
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
                i = ul.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.G1;
            if (z && this.J1 == 2 && this.Y != null) {
                this.c0.setAlpha(this.T1);
                this.c0.f(ul.M(74.0f) + this.a.getMeasuredWidth(), d2() - ul.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + ul.M(74.0f);
            float min = Math.min(d2(), M - f);
            this.c0.f(M - min, min - ul.M(74.0f));
        }
    }

    public final int l2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = ul.m;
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
                if (!ul.Q1() && z) {
                    yt7 notificationCenter = getNotificationCenter();
                    int i = yt7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                gw1 gw1Var = new gw1(bundle);
                yw6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                gw1Var.aa = document;
                gw1Var.ba = false;
                presentFragment(gw1Var, z);
                if (ul.Q1() && !this.J0) {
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
                presentFragment(new gw1(bundle));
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
                i2 = xg4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = xg4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new ap1(arrayList, (byte) 1))));
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            ul.X3(this.a);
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
                yx8 yx8Var = new yx8(3, (byte) 0);
                yx8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                yx8Var.V0 = false;
                yx8Var.G0(new k97(uic.t0, tL_message, false, false));
                presentFragment(yx8Var);
                return;
            }
            boolean z2 = j21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void n4() {
        CharSequence charSequence;
        ix8 ix8Var = this.r;
        if (ix8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (ix8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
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
            return ul.M(168.0f);
        }
        return ul.M(152.0f);
    }

    public final void o3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        sx8 sx8Var = new sx8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        sx8Var.Y0 = new ux8(this, i, chatParticipant, z, zArr);
        presentFragment(sx8Var);
    }

    public final void o4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.o4(boolean):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        vw8 vw8Var;
        loa loaVar;
        if (super.onBackPressed(z)) {
            vw8 vw8Var2 = this.O;
            if (vw8Var2 != null && (loaVar = vw8Var2.L0) != null && loaVar.o0) {
                if (z) {
                    P3();
                    return false;
                }
            } else if (vw8Var2 != null && vw8Var2.s0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = fg6.M0(2131745951, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131745952, null);
                            alertDialog$Builder.j(fg6.M0(2131751364, null), new xv8(this, (byte) 7));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (vw8Var = this.O) != null && vw8Var.F1) {
                if (z) {
                    vw8Var.F(true);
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
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            vw8Var.onConfigurationChanged(configuration);
        }
        y2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - n2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 10));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        xw8 xw8Var = this.a;
        if (xw8Var != null) {
            xw8Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            vw8Var.P0();
        }
        gqa gqaVar = this.R;
        if (gqaVar != null) {
            gqaVar.b(this);
        }
        gqa gqaVar2 = this.R;
        if (gqaVar2 != null) {
            gqaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.s);
        getNotificationCenter().n(this, yt7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yt7.v5);
        getNotificationCenter().n(this, yt7.F1);
        getNotificationCenter().n(this, yt7.e0);
        getNotificationCenter().n(this, yt7.A5);
        getNotificationCenter().n(this, yt7.K5);
        getNotificationCenter().n(this, yt7.l3);
        getNotificationCenter().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.B3);
        getNotificationCenter().n(this, yt7.F3);
        getNotificationCenter().n(this, yt7.G3);
        getNotificationCenter().n(this, yt7.A1);
        getNotificationCenter().n(this, yt7.i3);
        getNotificationCenter().n(this, yt7.J3);
        getNotificationCenter().n(this, yt7.Z3);
        getNotificationCenter().n(this, yt7.a4);
        yt7.e().n(this, yt7.n4);
        hx8 hx8Var = this.o0;
        if (hx8Var != null) {
            hx8Var.K();
        }
        yz8 yz8Var = this.n0;
        if (yz8Var != null) {
            yz8Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, yt7.u1);
            getNotificationCenter().n(this, yt7.N);
            getNotificationCenter().n(this, yt7.c0);
            getNotificationCenter().n(this, yt7.a0);
            getNotificationCenter().n(this, yt7.i0);
            getNotificationCenter().n(this, yt7.F0);
            getNotificationCenter().n(this, yt7.G0);
            getNotificationCenter().n(this, yt7.m0);
            yt7.e().n(this, yt7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            yt7.e().n(this, yt7.G5);
            getNotificationCenter().n(this, yt7.s3);
            getNotificationCenter().n(this, yt7.V);
            getNotificationCenter().n(this, yt7.i1);
            getNotificationCenter().n(this, yt7.x2);
            getNotificationCenter().n(this, yt7.d1);
        }
        gx8 gx8Var = this.f0;
        if (gx8Var != null) {
            gx8Var.setImageDrawable(null);
        }
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.c();
        }
        mx8 mx8Var = this.Z4;
        if (mx8Var != null) {
            mx8Var.c();
        }
        mz8 mz8Var = this.z2;
        if (mz8Var != null && this.y2) {
            mz8Var.b(true);
            this.z2 = null;
        }
        n71 n71Var = this.D5;
        if (n71Var != null) {
            this.D5 = null;
            ul.e3(n71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        woa woaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.i();
        }
        k54 k54Var = this.Y1;
        if (k54Var != null) {
            k54Var.g();
        }
        vw8 vw8Var = this.O;
        if (vw8Var != null && (woaVar = vw8Var.W) != null) {
            woaVar.e = false;
            if (woaVar.c != null) {
                woaVar.a.onPause();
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
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.j(i, strArr, iArr);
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
                    qe2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    xsc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                xsc.h(getParentActivity(), null, i);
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
            xsc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        xsc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        ox8 ox8Var;
        super.onResume();
        vw8 vw8Var = this.O;
        if (vw8Var != null) {
            vw8Var.e1 = true;
            voa voaVar = vw8Var.K;
            if (voaVar != null) {
                voaVar.f();
            }
            bqa bqaVar = vw8Var.N;
            if (bqaVar != null) {
                bqaVar.f();
            }
            cqa cqaVar = vw8Var.M;
            if (cqaVar != null) {
                cqaVar.X(false);
            }
            for (int i = 0; i < vw8Var.n0.length; i++) {
                vw8Var.P(i);
            }
            woa woaVar = vw8Var.W;
            if (woaVar != null) {
                woaVar.e = true;
                if (woaVar.c != null) {
                    woaVar.a.onResume();
                }
            }
        }
        y2();
        vy8 vy8Var = this.d;
        if (vy8Var != null) {
            this.X4 = true;
            vy8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (ox8Var = this.U) != null && ox8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.k();
            setParentActivityTitle(fg6.M0(2131745168, null));
        }
        o4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 10));
        }
        tt1 tt1Var = this.f;
        if (tt1Var != null) {
            setParentActivityTitle(tt1Var.getText());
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
        k54 k54Var = this.Y1;
        if (k54Var != null) {
            k54Var.a();
        }
        i4();
        Y2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(svb.w0(svb.i6, this.A0));
            Q3();
            t4();
            G1();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ata ataVar;
        if (z && (ataVar = this.simpleActionBar) != null) {
            ataVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        y2b y2bVar = this.T;
                        if (y2bVar != null) {
                            y2bVar.setParentExpanded(0.0f);
                        }
                        wv8 wv8Var = this.a0;
                        if (wv8Var != null) {
                            wv8Var.setParentExpanded(0.0f);
                        }
                        A3(0.0f);
                        u19 u19Var = this.c0;
                        if (u19Var != null) {
                            u19Var.setParentExpanded(0.0f);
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
            ox8 ox8Var = this.U;
            if (ox8Var != null && ox8Var.getVisibility() == 0) {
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
        ox8 ox8Var = this.U;
        if (ox8Var != null && ox8Var.getVisibility() == 0) {
            ox8 ox8Var2 = this.U;
            if (z) {
                ox8Var2.setAlpha(1.0f - f);
            } else {
                ox8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hz8 hz8Var;
        ImageView imageView;
        wv8 wv8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (wv8Var = this.a0) != null) {
            ArrayList arrayList = wv8Var.a;
            if (wv8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tv8 tv8Var = (tv8) arrayList.get(i);
                    d99 d99Var = tv8Var.k;
                    if (d99Var != null) {
                        if (tv8Var.a == 15) {
                            d99Var.I(14);
                        } else {
                            d99Var.I(0);
                        }
                        tv8Var.k.start();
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
                    wv8 wv8Var2 = this.a0;
                    if (wv8Var2 != null) {
                        this.w6[3] = wv8Var2.getAlpha();
                    }
                    h19 h19Var = this.w0;
                    if (h19Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = h19Var.h;
                        fArr2[5] = h19Var.n;
                    }
                    if (this.Y6 != null) {
                        this.w6[6] = hz8Var.getAlpha();
                    }
                    this.w6[7] = this.f.getScaleX();
                    this.w6[8] = this.f.getTranslationY();
                    this.w6[9] = this.r.getTranslationY();
                    this.w6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.w6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.w6[13] = this.r.getTranslationX();
                    uk5 uk5Var = this.a7;
                    if (uk5Var != null) {
                        uk5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{yt7.r, yt7.s, yt7.Y, yt7.Z, yt7.G0, yt7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{yt7.r, yt7.s, yt7.Y, yt7.Z, yt7.w4}, this.T4, true);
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
        y2b y2bVar = this.T;
        if (y2bVar != null) {
            f4 = y2bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (u2() + this.u5) * l) + xg4.A(1.0f, l, f2 * f4, f);
    }

    public final void p3(String str, q1 q1Var) {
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
            xl3 xl3Var = new xl3(null);
            xl3Var.p2 = str;
            presentFragment(xl3Var);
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
            f3 = this.T.getVisibilityFactor() * ul.M(3.0f);
        }
        return xg4.A(1.0f, l, f3, f);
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
        ce9 ce9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ce9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        h19 h19Var = this.w0;
        if (h19Var != null) {
            h19Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        jx8 jx8Var = this.v0;
        if (jx8Var != null) {
            jx8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        hta htaVar = this.T0;
        if (htaVar != null) {
            htaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        jx8 jx8Var2 = this.v0;
        if (jx8Var2 != null) {
            jx8Var2.setAlpha(1.0f);
        }
        h19 h19Var2 = this.w0;
        if (h19Var2 != null) {
            h19Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        ix8 ix8Var = this.r;
        if (this.o6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ix8Var.setAlpha(f);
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

    public final h63 r2() {
        h63 h63Var = this.K;
        if (h63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232315).mutate();
            this.E = mutate;
            mutate.setColorFilter(svb.w0(svb.oi, this.A0), PorterDuff.Mode.MULTIPLY);
            h63 h63Var2 = new h63(this.E, getParentActivity().getDrawable(2131232318).mutate());
            this.K = h63Var2;
            return h63Var2;
        }
        return h63Var;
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
            i = ul.m;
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
        is5 is5Var = this.r0;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        long j = ((fk7) arrayList.get(0)).a;
        Bundle k = gu2.k("scrollToTopOnResume", true);
        if (ai3.B(j)) {
            k.putInt("enc_id", (int) (4294967295L & j));
        } else if (ai3.D(j)) {
            k.putLong("user_id", j);
        } else if (ai3.y(j)) {
            k.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(k, xl3Var, null, null)) {
            return false;
        }
        yt7 notificationCenter = getNotificationCenter();
        int i3 = yt7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new gw1(k), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(tea.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            vea.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float s2(int i) {
        View subtitleTextView;
        tta ttaVar;
        q02 q02Var = this.m5;
        if (q02Var != null && !(q02Var instanceof gw1) && q02Var.r() != null) {
            y92 r = this.m5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                ttaVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                ttaVar = this.r;
            }
            float textSize = ttaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof tta) && textSize > 0.0f) {
                return ((tta) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void s3(float f, float f2) {
        float T1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - n2()) / ((this.a.getMeasuredWidth() - f2) - o2())));
        if (this.Q1 < n2() && max < 0.33f) {
            T1 = f10.z(f, 72.0f, 24.0f, 42.0f);
        } else {
            T1 = ul.T1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = ul.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((ul.O(8.0f) + (ul.M(42.0f) * T1)) * f) + ((float) Math.floor(translationY + (to9.v(f, 1.0f, currentActionBarHeight, i) - (ul.p * 21.0f))));
        this.f2 = (ul.M(7.0f) * f) + ul.M(1.3f) + O;
        this.h2 = (((float) Math.floor(ul.p * 11.0f)) * f) + O + ul.M(24.0f);
    }

    public final void s4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.v0 != null || this.w0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = ul.m;
            } else {
                f = 0.0f;
            }
            int M = ul.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            jx8 jx8Var = this.v0;
            boolean z3 = false;
            if (jx8Var != null) {
                float y = iq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - jx8Var.g0) <= 0.1f && Math.abs(menuPillLeft - jx8Var.h0) <= 0.1f && Math.abs(y - jx8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                jx8Var.g0 = right;
                jx8Var.h0 = menuPillLeft;
                if (z) {
                    jx8Var.n0.e(true, menuPillLeft);
                }
                jx8Var.i0 = y;
                if (z2) {
                    jx8Var.invalidate();
                }
            }
            h19 h19Var = this.w0;
            if (h19Var != null) {
                float y2 = iq1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int o2 = o2();
                if (Math.abs(right - h19Var.w) > 0.1f || Math.abs(menuPillLeft - h19Var.x) > 0.1f || Math.abs(y2 - h19Var.y) > 0.1f) {
                    z3 = true;
                }
                h19Var.w = right;
                h19Var.x = menuPillLeft;
                if (z) {
                    h19Var.G.e(true, menuPillLeft);
                }
                h19Var.y = y2;
                h19Var.F = o2 + y2;
                if (z3) {
                    h19Var.invalidate();
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.r0;
        if (is5Var != null && (str = is5Var.f) != null) {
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
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(ul.T1(t2(ul.M(2.0f), 2, this.actionBar.getBackButton()), ul.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            wv8 wv8Var = this.a0;
            if (wv8Var != null) {
                wv8Var.setParentExpanded(f);
            }
            A3(f);
            u19 u19Var = this.c0;
            if (u19Var != null) {
                u19Var.setParentExpanded(f);
            }
            y2b y2bVar = this.T;
            if (y2bVar != null) {
                y2bVar.setParentExpanded(f);
            }
            R3();
            k4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(ul.M(48.0f) - (ul.M(48.0f) * f));
        if (this.J1 != 2 || (w0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (se2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            nvb nvbVar = this.A0;
            int[][] iArr = uc0.L;
            w0 = svb.w0(svb.a7, nvbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = svb.w0(svb.s8, this.A0);
        }
        this.d1.setBackgroundColor(qo2.f(f, qo2.o(i2, 0), w0));
        l0c l0cVar = this.m0;
        int f2 = qo2.f(f, i2, w0);
        l0cVar.k = true;
        l0cVar.b.setColor(f2);
        int i3 = -1;
        if (this.F6 != null) {
            w02 = -1;
        } else {
            if (this.e1 == 0) {
                if (se2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            nvb nvbVar2 = this.A0;
            int[][] iArr2 = uc0.L;
            w02 = svb.w0(svb.g8, nvbVar2);
        }
        this.actionBar.L(qo2.f(this.T1, svb.w0(svb.v8, this.A0), w02), false);
        if (this.F6 == null) {
            i3 = svb.w0(svb.ki, this.A0);
        }
        int w04 = svb.w0(svb.A8, this.A0);
        tt1 tt1Var = this.f;
        if (tt1Var != null && this.J1 != 2) {
            tt1Var.setTextColor(qo2.f(f, w04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            w03 = svb.w0(svb.qi, this.A0);
        } else {
            if (this.e1 == 0) {
                if (se2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            nvb nvbVar3 = this.A0;
            int[][] iArr3 = uc0.L;
            w03 = svb.w0(svb.h8, nvbVar3);
        }
        if (zArr[0]) {
            i = svb.pa;
        } else {
            i = svb.B8;
        }
        int w05 = svb.w0(i, this.A0);
        ix8 ix8Var = this.r;
        if (ix8Var != null && this.J1 != 2) {
            ix8Var.setTextColor(qo2.f(f, w05, F1(w03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        nvb nvbVar4 = this.A0;
        int[][] iArr4 = uc0.L;
        int w06 = svb.w0(svb.p8[uc0.d(j)], nvbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = uc0.c(j2);
        if (w06 != c) {
            this.q0.g(qo2.f(f, c, w06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(qo2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Y2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        py8 py8Var = this.B6;
        if (py8Var != null) {
            py8Var.invalidate();
        }
        if (a() > 0) {
            gx8 gx8Var = this.f0;
            if (gx8Var != null) {
                gx8Var.setProgressToStoriesInsets(this.T1);
            }
            jx8 jx8Var = this.v0;
            if (jx8Var != null) {
                jx8Var.setProgressToStoriesInsets(this.T1);
            }
            h19 h19Var = this.w0;
            if (h19Var != null) {
                h19Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(fp5 fp5Var) {
        super.setParentLayout(fp5Var);
        k54 k54Var = this.Y1;
        if (k54Var != null) {
            k54Var.g();
            this.Y1 = null;
        }
        if (fp5Var != null && fp5Var.getParentActivity() != null) {
            this.Y1 = new k54(fp5Var.getParentActivity().getWindow(), new xv8(this, (byte) 0));
        }
    }

    public final float t2(float f, int i, View view) {
        View D;
        float left;
        int paddingLeft;
        q02 q02Var = this.m5;
        if (q02Var != null && !(q02Var instanceof gw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            y92 r = this.m5.r();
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
                xl3 xl3Var = this.l5;
                if (xl3Var != null && xl3Var.getFragmentView() != null) {
                    D = this.l5.getFragmentView();
                } else {
                    D = this.m5.D();
                }
                RectF rectF = this.D6;
                if (wqc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (wqc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        xw8 xw8Var = this.a;
        if (xw8Var != null && this.c != null && xw8Var.getChildCount() > 0 && !this.L6) {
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
            ox8 ox8Var = this.U;
            if (ox8Var != null && (ox8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(qo2.o(svb.w0(svb.d6, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int S0 = ul.S0(f, 1.0f, svb.w0(svb.oi, this.A0), svb.w0(svb.Dj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int i2 = i2(svb.V6);
                int i3 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (i2 != i3) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode2));
                }
                iArr[3] = i2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int i22 = i2(svb.v8);
                int i4 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (i22 != i4) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(i22, mode3));
                }
                iArr[4] = i22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int w0 = svb.w0(svb.F8, this.A0);
                int i5 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (w0 != i5) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(w0, mode4));
                }
                iArr[5] = w0;
            }
            ro2 ro2Var = this.q7;
            if (ro2Var != null) {
                ro2Var.y = svb.w0(svb.lk, this.A0);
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
            if4.g(e, true);
        }
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public final float u2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * ul.M(22.0f);
        }
        return 0.0f;
    }

    public final void u3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                n96 n96Var = new n96(getParentActivity(), 2, 0.6f);
                n96Var.a = this.N4;
                n96Var.p = -this.a.getPaddingTop();
                this.c.v0(n96Var);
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
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && se2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        ul.V3(this.Y0, z, 0.8f, true, this.r5);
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
        if (this.f1 != 0 && se2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (X2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return ul.M(f);
        }
        return ul.M(50.0f);
    }

    public final ValueAnimator v3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            ul.X2(getParentActivity(), this.classGuid);
            ul.i3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        h19 h19Var = this.w0;
        if (h19Var != null) {
            h19Var.setActive(!z);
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
        aVar.F(z2);
        int i2 = 8;
        if (this.V1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        hta htaVar = this.T0;
        if (htaVar != null) {
            htaVar.setVisibility(i);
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
        ofFloat.addListener(new xx8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            t3();
            ul.W2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(n63.f);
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
        g99 g99Var = this.s;
        if (g99Var != null && g99Var.getVisibility() != 8) {
            g99 g99Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = ul.m;
            } else {
                i2 = 0;
            }
            g99Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - ul.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (se2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    g99 g99Var3 = this.s;
                    if (z3) {
                        g99Var3.setTag(null);
                    } else {
                        g99Var3.setTag(0);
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
                        this.w.addListener(new lx8(this, (byte) 3));
                        this.w.start();
                    } else {
                        g99 g99Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        g99Var4.setScaleX(f);
                        g99 g99Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        g99Var5.setScaleY(f2);
                        g99 g99Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        g99Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        jx8 jx8Var = this.v0;
        if (jx8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - ul.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = ul.m;
            } else {
                i = 0;
            }
            jx8Var.j0 = measuredWidth;
            jx8Var.l0 = z3;
            jx8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            jx8Var.invalidate();
        }
        h19 h19Var = this.w0;
        if (h19Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = ul.m;
            }
            h19Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    @Override
    public final void w() {
        this.a.C0(0);
    }

    public final h63 w2() {
        int i;
        float f;
        h63 h63Var = this.J;
        if (h63Var == null) {
            this.y = svb.Q1.getConstantState().newDrawable().mutate();
            this.I = svb.R1.getConstantState().newDrawable().mutate();
            gh7 gh7Var = this.F6;
            if (gh7Var != null) {
                boolean o = gh7Var.o(svb.I.o());
                gh7 gh7Var2 = this.F6;
                if (o) {
                    i = gh7Var2.k();
                } else {
                    i = gh7Var2.i();
                }
                if (svb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = svb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int S0 = ul.S0(this.n6, 1.0f, a, svb.w0(svb.Dj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(S0, mode);
                this.I.setColorFilter(ul.S0(this.n6, 1.0f, -1, svb.w0(svb.d6, this.A0)), mode);
            }
            h63 h63Var2 = new h63(new uo2(this.y, this.I), getParentActivity().getDrawable(2131232825));
            this.J = h63Var2;
            return h63Var2;
        }
        return h63Var;
    }

    public final void w4() {
        mna mnaVar;
        loa loaVar;
        db6 db6Var;
        int w0;
        int w02;
        int w03;
        int i;
        int w04;
        int w05;
        int w06;
        this.G6.clear();
        jz8 jz8Var = this.d1;
        if (jz8Var != null) {
            jz8Var.a(this.F6, true);
        }
        ix8 ix8Var = this.r;
        if (ix8Var != null) {
            if (ix8Var.getTag() instanceof Integer) {
                w06 = svb.w0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                w06 = svb.w0(svb.B8, this.A0);
            }
            this.r.setTextColor(qo2.f(this.l2, F1(w06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        hz8 hz8Var = this.Y6;
        float f = -0.1f;
        if (hz8Var != null) {
            hz8Var.a(qo2.f(this.l2, svb.r1(0.5f, svb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.F6 != null) {
                w04 = -1;
            } else {
                w04 = svb.w0(svb.v8, this.A0);
            }
            aVar.L(qo2.f(this.n6, w04, svb.w0(svb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            gh7 gh7Var = this.F6;
            if (gh7Var != null) {
                w05 = 1090519039;
            } else if (gh7Var != null) {
                w05 = 553648127;
            } else {
                w05 = svb.w0(svb.f8, this.A0);
            }
            aVar2.K(qo2.f(this.n6, w05, svb.w0(svb.z8, this.A0)), false);
        }
        if (this.y != null) {
            gh7 gh7Var2 = this.F6;
            if (gh7Var2 != null) {
                int g = gh7Var2.g();
                boolean o = this.F6.o(svb.I.o());
                gh7 gh7Var3 = this.F6;
                if (o) {
                    i = gh7Var3.k();
                } else {
                    i = gh7Var3.i();
                }
                int f2 = qo2.f(0.4f, g, i);
                if (!svb.I.o()) {
                    f = -0.08f;
                }
                w03 = svb.a(0.1f, f, f2);
            } else {
                w03 = svb.w0(svb.oi, this.A0);
            }
            this.y.setColorFilter(ul.S0(this.n6, 1.0f, w03, svb.w0(svb.Dj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.F6 != null) {
                w02 = -1;
            } else {
                w02 = svb.w0(svb.pi, this.A0);
            }
            this.I.setColorFilter(ul.S0(this.n6, 1.0f, w02, svb.w0(svb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        tt1 tt1Var = this.f;
        if (tt1Var != null) {
            if (this.F6 != null) {
                w0 = -1;
            } else {
                w0 = svb.w0(svb.ki, this.A0);
            }
            tt1Var.setTextColor(qo2.f(this.l2, qo2.f(this.n6, w0, svb.w0(svb.Dj, this.A0)), -1));
        }
        d80 d80Var = this.a1;
        if (d80Var != null && (db6Var = (db6) d80Var.e) != null) {
            db6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.F6 == null) {
                i2 = qo2.f(this.T1, svb.w0(svb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        u19 u19Var = this.c0;
        if (u19Var != null) {
            u19Var.setColor(this.F6);
        }
        ul.e0(this.a, new cw8(this, (byte) 2));
        vw8 vw8Var = this.O;
        if (vw8Var != null && (loaVar = vw8Var.L0) != null) {
            loaVar.updateColors();
        }
        vw8 vw8Var2 = this.O;
        if (vw8Var2 != null && (mnaVar = vw8Var2.b0) != null) {
            mnaVar.p();
        }
        x4();
        W3();
        jx8 jx8Var = this.v0;
        if (jx8Var != null) {
            jx8Var.f(true, true);
        }
        h19 h19Var = this.w0;
        if (h19Var != null) {
            h19Var.c();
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
        wv8 wv8Var = this.a0;
        if (wv8Var != null) {
            if (this.s1) {
                wv8Var.F = (byte) 6;
            } else if (this.q1) {
                wv8Var.F = (byte) 5;
            } else if (this.s2) {
                wv8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                wv8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (se2.T(M0)) {
                    boolean n0 = se2.n0(M0);
                    wv8 wv8Var2 = this.a0;
                    if (n0) {
                        wv8Var2.F = (byte) 3;
                        return;
                    } else if (se2.c0(M0)) {
                        wv8Var2.F = (byte) 4;
                        return;
                    } else {
                        wv8Var2.F = (byte) 1;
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
                int w0 = svb.w0(svb.mi, this.A0);
                int w02 = svb.w0(svb.ni, this.A0);
                int w03 = svb.w0(svb.li, this.A0);
                if (this.F6 != null && svb.e1(w0)) {
                    w0 = svb.a(0.05f, -0.04f, this.F6.c(false));
                    gh7 gh7Var = this.F6;
                    if (gh7Var != null) {
                        int d = gh7Var.d(svb.I.o());
                        w02 = svb.C(svb.I.o(), svb.w0(svb.v6, this.A0), d, w02, d);
                    }
                    w03 = -1;
                }
                g99 g99Var = this.O6;
                g99 g99Var2 = this.s;
                int[] iArr = this.P6;
                if (g99Var != g99Var2 || iArr[0] != w0 || iArr[1] != w02 || iArr[2] != w03) {
                    this.O6 = g99Var2;
                    iArr[0] = w0;
                    iArr[1] = w02;
                    iArr[2] = w03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    uo2 uo2Var = new uo2(mutate, svb.h0(ul.M(56.0f), w0, w02), 0, 0);
                    int M = ul.M(56.0f);
                    int M2 = ul.M(56.0f);
                    uo2Var.e = M;
                    uo2Var.f = M2;
                    this.s.setBackground(uo2Var);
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
    public final void G() {
    }

    @Override
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
