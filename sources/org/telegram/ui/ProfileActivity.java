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
import android.widget.CheckedTextView;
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
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.tlgen.TLMethod_account_updateBusinessWorkHours;
import org.telegram.tlgen.TLMethod_account_updatePersonalChannel;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements tw7, im3, dua, uu5, ata, pq6 {
    public static final RectF g7 = new RectF();
    public static final int h7 = bm.M(16.0f);
    public k0c A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public FrameLayout[] A5;
    public boolean A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public SpannableStringBuilder B5;
    public boolean B6;
    public gu5 C0;
    public kp6 C1;
    public int C2;
    public int C3;
    public int C4;
    public SpannableStringBuilder C5;
    public fd9 C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public l61[] D5;
    public final int[] D6;
    public Drawable E;
    public int E0;
    public long E1;
    public TLRPC.EncryptedChat E2;
    public int E3;
    public int E4;
    public s71 E5;
    public float E6;
    public Long F;
    public int F0;
    public float F1;
    public TLRPC.Chat F2;
    public int F3;
    public int F4;
    public FrameLayout F5;
    public CharSequence F6;
    public om G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public l61 G5;
    public CharSequence G6;
    public om H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public final boolean H5;
    public boolean H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public final hm8 I5;
    public float I6;
    public u63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public float J6;
    public u63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public View K5;
    public float K6;
    public s4a L;
    public boolean L0;
    public boolean L1;
    public gu5 L2;
    public int L3;
    public boolean L4;
    public int L5;
    public float L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public int M5;
    public z29 M6;
    public p29 N;
    public boolean N0;
    public boolean N1;
    public gxb N2;
    public int N3;
    public int N4;
    public int N5;
    public g39 N6;
    public o09 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public int O5;
    public in5 O6;
    public teb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public vm0 P5;
    public int P6;
    public boolean Q;
    public kxa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final pr4 Q5;
    public Boolean Q6;
    public cua R;
    public kxa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public y19[] R5;
    public TLRPC.TL_emojiStatusCollectible R6;
    public boolean S;
    public kxa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public j39 S5;
    public int S6;
    public a7b T;
    public kxa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public float T5;
    public boolean T6;
    public g19 U;
    public kxa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public int U5;
    public int U6;
    public cd9 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public float V5;
    public int V6;
    public cd9 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public final mn0 W5;
    public int W6;
    public in5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public i19 X5;
    public final t55 X6;
    public bm6 Y;
    public ImageView Y0;
    public b64 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public AnimatorSet Y5;
    public final sm0 Y6;
    public k9a Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public f19 Z4;
    public AnimatorSet Z5;
    public nh0 Z6;
    public q09 a;
    public nz8 a0;
    public j80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public float a6;
    public final Paint a7;
    public bi9 b;
    public kk7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public boolean b6;
    public Drawable b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public s09 c;
    public v59 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public xxa c5;
    public final e19 c6;
    public Drawable c7;
    public n29 d;
    public c39 d0;
    public b39 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public View d6;
    public Drawable d7;
    public y29 e;
    public yn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public int e6;
    public gp2 e7;
    public nt1 f;
    public z09 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public int f5;
    public int f6;
    public final int[] f7;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public long g5;
    public CharSequence g6;
    public String h;
    public ti5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public boolean h6;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public boolean i5;
    public final d19 i6;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public float[] j6;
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
    public String l5;
    public float l6;
    public t5c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public om3 m5;
    public final float[] m6;
    public String n;
    public p39 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public k02 n5;
    public final float[] n6;
    public a19 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public final HashSet o5;
    public boolean o6;
    public q29 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public f29 p5;
    public h29 p6;
    public ad0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final e19 q5;
    public float q6;
    public b19 r;
    public vu5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public final m19 r5;
    public final RectF r6;
    public fd9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public boolean s5;
    public float s6;
    public t5c t0;
    public boolean t1;
    public as0 t2;
    public int t3;
    public int t4;
    public v19 t5;
    public fk7 t6;
    public i59 u0;
    public int u1;
    public bq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public final SparseIntArray u6;
    public c19 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public float v5;
    public int v6;
    public AnimatorSet w;
    public e59 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public AnimatorSet w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public m39 x2;
    public int x3;
    public int x4;
    public boolean x5;
    public int x6;
    public Drawable y;
    public final y09 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public ImageReceiver y5;
    public int y6;
    public final Paint z0;
    public boolean z1;
    public d39 z2;
    public int z3;
    public int z4;
    public FrameLayout z5;
    public boolean z6;

    public ProfileActivity(Bundle bundle, cua cuaVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new y09(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new kp6();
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
        this.d5 = 0;
        this.e5 = 0;
        this.f5 = 0;
        this.g5 = 0L;
        this.o5 = new HashSet();
        this.q5 = new e19(this, (byte) 0);
        this.r5 = new m19(this);
        if (hqa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.H5 = z;
        this.I5 = new hm8(this, (byte) 3);
        this.Q5 = new pr4(this, (byte) 29);
        this.V5 = 1.0f;
        this.W5 = new mn0(0, new oz8(this, (byte) 7), a73.h, 380L, true);
        this.c6 = new e19(this, (byte) 1);
        this.i6 = new d19(this, (byte) 2);
        this.j6 = null;
        this.m6 = new float[2];
        this.n6 = new float[2];
        this.r6 = new RectF();
        this.u6 = new SparseIntArray();
        this.w6 = null;
        this.x6 = -1;
        this.D6 = new int[3];
        this.E6 = -1.0f;
        t55 t55Var = new t55();
        this.X6 = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.Y6 = sm0Var;
        this.a7 = new Paint();
        this.f7 = new int[7];
        this.R = cuaVar;
        sm0Var.g = new oj9(0, false);
    }

    public static boolean C2(z92 z92Var) {
        if ((z92Var.getSubtitleTextView() instanceof xxa) && F2((xxa) z92Var.getSubtitleTextView())) {
            return true;
        }
        return false;
    }

    public static void C3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(h7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public static boolean F2(xxa xxaVar) {
        CharSequence text = xxaVar.getText();
        if (text != null && xxaVar.getMeasuredWidth() > 0 && xxaVar.getPaint().measureText(text.toString()) > (xxaVar.getMaxTextWidth() - xxaVar.getPaddingLeft()) - xxaVar.getPaddingRight()) {
            return true;
        }
        return false;
    }

    public static void H3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void I3(kxa kxaVar, boolean z, boolean z2) {
        int i;
        if (vu8.B(kxaVar)) {
            kxaVar.Y(z, z2);
        } else if (kxaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            kxaVar.setVisibility(i);
        }
    }

    public static void K1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = g7;
            if (rwc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                dm0.b(new jc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder U1(String str, int i, k0c k0cVar) {
        int u0 = p0c.u0(i, k0cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ij4 ij4Var = new ij4(9);
        ij4Var.w = str;
        if (ij4Var.c != null) {
            ij4Var.c = null;
            ij4Var.a();
        }
        ij4Var.f = u0;
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, 0, spannableStringBuilder.length(), 0);
        ij4[] ij4VarArr = (ij4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ij4.class);
        if (ij4VarArr != null) {
            for (ij4 ij4Var2 : ij4VarArr) {
                ij4Var2.getClass();
                ij4Var2.f = p0c.u0(i, k0cVar);
                ij4Var2.r = i;
                ij4Var2.s = k0cVar;
                ij4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void Z2(String str, StringBuilder sb) {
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

    public static ProfileActivity d3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static float v2(xxa xxaVar) {
        return (xxaVar.getScaleY() * (xxaVar.getTextOffsetY() - xxaVar.getPivotY())) + xxaVar.getPivotY();
    }

    public static void z3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        de deVar = new de(3, null, activity);
        deVar.j0 = false;
        deVar.show();
        Utilities.e.b(new kz6(deVar, z, activity, (byte) 16));
    }

    public final void A2() {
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

    public final void A3() {
        nz8 nz8Var = this.a0;
        if (nz8Var != null) {
            if (this.s1) {
                nz8Var.F = (byte) 6;
            } else if (this.q1) {
                nz8Var.F = (byte) 5;
            } else if (this.s2) {
                nz8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                nz8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (bf2.T(M0)) {
                    boolean n0 = bf2.n0(M0);
                    nz8 nz8Var2 = this.a0;
                    if (n0) {
                        nz8Var2.F = (byte) 3;
                        return;
                    } else if (bf2.c0(M0)) {
                        nz8Var2.F = (byte) 4;
                        return;
                    } else {
                        nz8Var2.F = (byte) 1;
                        return;
                    }
                }
                this.a0.F = (byte) 3;
            }
        }
    }

    public final void A4() {
        if (this.s != null) {
            try {
                int u0 = p0c.u0(p0c.gi, this.A0);
                int u02 = p0c.u0(p0c.hi, this.A0);
                int u03 = p0c.u0(p0c.fi, this.A0);
                if (this.t6 != null && p0c.c1(u0)) {
                    u0 = p0c.a(0.05f, -0.04f, this.t6.c(false));
                    fk7 fk7Var = this.t6;
                    if (fk7Var != null) {
                        int d = fk7Var.d(p0c.I.o());
                        u02 = p0c.z(p0c.I.o(), p0c.u0(p0c.p6, this.A0), d, u02, d);
                    }
                    u03 = -1;
                }
                fd9 fd9Var = this.C6;
                fd9 fd9Var2 = this.s;
                int[] iArr = this.D6;
                if (fd9Var != fd9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.C6 = fd9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231206).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    jp2 jp2Var = new jp2(mutate, p0c.g0(bm.M(56.0f), u0, u02), 0, 0);
                    int M = bm.M(56.0f);
                    int M2 = bm.M(56.0f);
                    jp2Var.e = M;
                    jp2Var.f = M2;
                    this.s.setBackground(jp2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2() {
        if (this.F2 != null) {
            return getMessagesController().o2(this.F2);
        }
        pk7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return pk7.R2(userFull);
    }

    public final void B3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B3(float):void");
    }

    public final boolean D2(z92 z92Var) {
        String str;
        k02 k02Var = this.n5;
        if (((k02Var instanceof zv1) && !((zv1) k02Var).y4) || !(z92Var.getSubtitleTextView() instanceof xxa)) {
            return false;
        }
        CharSequence text = ((xxa) z92Var.getSubtitleTextView()).getText();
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

    public final void D3(float f) {
        this.T5 = f;
        j39 j39Var = this.S5;
        if (j39Var != null) {
            j39Var.c(f);
        }
        j4();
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
            int[] iArr = kua.f2;
            int x = j47.x(6.666f, oh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = oh0.g(i) + currentActionBarHeight + x;
            this.e6 = g;
            this.O.o1(x, g, oh0.g(this.W6), this.W6 + this.U6);
            if (!this.H5) {
                currentActionBarHeight += bm.M(44.0f);
            }
            this.f6 = currentActionBarHeight;
            h4();
            M1();
        }
    }

    public final boolean E2() {
        if (this.r0 != null && !this.s1) {
            return true;
        }
        return false;
    }

    public final void E3(TLRPC.ChatFull chatFull) {
        boolean z;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.v2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.m1 == 0) {
                this.m1 = -j;
                getMediaDataController().h0(this.m1, this.classGuid, this.g1);
            }
        }
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.setChatInfo(this.v2);
        }
        a19 a19Var = this.o0;
        if (a19Var != null && !this.q1) {
            a19Var.setChatInfo(this.v2);
        }
        c19 c19Var = this.v0;
        if (c19Var != null && (chatFull3 = this.v2) != null) {
            c19Var.setStories(chatFull3.stories);
        }
        e59 e59Var = this.w0;
        if (e59Var != null) {
            e59Var.c();
        }
        z09 z09Var = this.f0;
        if (z09Var != null) {
            z09Var.setHasStories(a3());
        }
        Z1();
        if (this.f1 != 0) {
            boolean z2 = l21.a;
            if (!getMessagesController().Q3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            nz8 nz8Var = this.a0;
            if (nz8Var != null) {
                nz8Var.o(3, z);
            }
        }
    }

    public final int F1(int i, Boolean bool) {
        int i2;
        if (this.t6 != null) {
            int u0 = p0c.u0(p0c.m8, this.A0);
            int f = fp2.f(0.5f, this.t6.m(p0c.I.o()), this.t6.n(p0c.I.o()));
            if (!p0c.c1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return p0c.a(-0.2f, 0.2f, p0c.p1(0.7f, f));
                }
                return f;
            }
            boolean o = p0c.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = p0c.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return p0c.z(o, u0, f, i, i2);
        }
        return i;
    }

    public final void F3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z != null && (tL_emojiStatusCollectible2 = this.R6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.R6 = tL_emojiStatusCollectible;
                in5 in5Var = this.O6;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Q6 = null;
                    this.O6 = new in5(getParentActivity(), 3);
                    this.P6 = p0c.s(tL_emojiStatusCollectible.center_color | (-16777216), p0c.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.O6.setPadding(bm.M(4.0f), 0, bm.M(4.0f), bm.M(2.0f));
                    this.O6.k(p0c.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.O6, o6f.c(24.0f, -1));
                    this.O6.w(9.33f);
                    in5 in5Var2 = this.O6;
                    Typeface o = bm.o();
                    in5Var2.I.x(o);
                    in5Var2.K.setTypeface(o);
                    this.O6.u(tL_emojiStatusCollectible.title);
                    in5 in5Var3 = this.O6;
                    in5Var3.d = -1L;
                    in5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    in5 in5Var4 = this.O6;
                    in5Var4.getClass();
                    in5Var4.E = bm.O(4.0f);
                    in5Var4.F = bm.O(2.66f);
                    this.O6.s();
                    this.O6.r(16.0f);
                    this.O6.x();
                    this.O6.setOnClickListener(new e09(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < bm.M(82.0f)) {
                        this.Q6 = Boolean.FALSE;
                        this.O6.setAlpha(0.0f);
                    }
                    X3();
                    in5 in5Var5 = this.O6;
                    Objects.requireNonNull(in5Var5);
                    bm.h3(new oh(in5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void G1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.a6);
            e19 e19Var = this.c6;
            e19Var.getClass();
            e19Var.a(aVar, valueOf);
            if (this.a6 <= 0.0f && this.l2 > 0.0f) {
                nt1 nt1Var = this.f;
                int i = -1;
                if (this.t6 != null) {
                    f = -1;
                } else {
                    f = fp2.f(this.l2, p0c.u0(p0c.ei, this.A0), -1);
                }
                nt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.t6 == null) {
                    i = fp2.f(this.l2, p0c.u0(p0c.p8, this.A0), -1);
                }
                aVar2.K(i, false);
            }
        }
    }

    public final void G2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.y().R0 != null && MediaController.y().R0.a == this.currentAccount && MediaController.y().R0.b == a()) {
                this.b0 = MediaController.y().R0;
            } else {
                kk7 kk7Var = new kk7(this.currentAccount, a());
                this.b0 = kk7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = kk7Var.c;
                    arrayList.clear();
                    kk7Var.b();
                    arrayList.add(0, kk7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.y().R0 == this.b0 && MediaController.y().H((fc7) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.y().j();
                z = false;
            }
            MediaController.y().R0 = this.b0;
            MediaController.y().S0.clear();
            MediaController.y().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.y().Q((fc7) this.b0.c.get(0));
            }
            showDialog(new p30(getParentActivity(), this.A0));
        }
    }

    public final void G3(boolean z) {
        Drawable s = this.f0.getImageReceiver().s();
        String str = null;
        if (s instanceof vqc) {
            this.f0.w(null, null, s);
        } else if (s instanceof fn) {
            fn fnVar = (fn) s;
            this.f0.w(null, null, fnVar);
            if (z) {
                fnVar.f(this.f0);
            }
        } else {
            gu5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, s);
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    public final void H1() {
        int i;
        int i2;
        if (this.j6 != null) {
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
                this.c2 = bm.V1(0.42f, this.j6[0], l);
                this.a2 = bm.V1(this.q6, this.j6[1], l);
                this.b2 = bm.V1(translationY, this.j6[2], l);
                this.d2 = bm.V1(this.j6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                a7b a7bVar = this.T;
                if (a7bVar != null) {
                    a7bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                c19 c19Var = this.v0;
                if (c19Var != null) {
                    c19Var.invalidate();
                }
                e59 e59Var = this.w0;
                if (e59Var != null) {
                    e59Var.r = bm.V1(0.0f, this.j6[4], f);
                    this.w0.s = bm.V1(0.0f, this.j6[5], l);
                    e59 e59Var2 = this.w0;
                    e59Var2.w = true;
                    e59Var2.invalidate();
                }
                z29 z29Var = this.M6;
                if (z29Var != null) {
                    z29Var.setAlpha((int) bm.V1(0.0f, this.j6[6], l));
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
                float V1 = bm.V1(q2(0), this.j6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = bm.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (bm.p * 21.0f)))) + bm.M(1.3f);
                float O = bm.O(22.7f) + floor;
                this.f2 = bm.V1(floor, this.j6[8], l);
                this.h2 = bm.V1(O, this.j6[9], l);
                float M2 = (this.q6 - bm.M(109.0f)) + bm.M(48.0f);
                float V12 = bm.V1(r2(M2, 0, this.f), this.j6[12], l);
                float V13 = bm.V1(r2(M2 + this.v5, 1, this.r) - this.v5, this.j6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.v5 + V13);
                this.r.setTranslationY(this.h2);
                this.e2 = V12;
                this.g2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = bm.V1(q2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * p2()) + this.h2);
                X3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = bm.m;
                }
                d4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                c3((int) this.j6[10], l, true);
                nz8 nz8Var = this.a0;
                if (nz8Var != null) {
                    nz8Var.setAlpha(bm.V1(0.0f, this.j6[3], f));
                }
            }
        }
    }

    public final void H2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (z) {
                    if (z) {
                        a2();
                        return;
                    }
                    return;
                } else if (this.e1 != 0) {
                    o3();
                    return;
                } else if (this.f1 != 0) {
                    if (bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new zv1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!a2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new zv1(bundle2), false);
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
                i3(this.a0, f, f2, true);
                return;
            case 2:
                p3();
                return;
            case 3:
                g3();
                return;
            case 4:
                j3();
                return;
            case 5:
            case 10:
            case 11:
                f3(false);
                return;
            case 6:
                f3(true);
                return;
            case 7:
                h3(true);
                return;
            case 8:
                mm9.B0(a(), this);
                return;
            case 9:
                Y2(false);
                return;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                de deVar = new de(3, this.A0, getParentActivity());
                deVar.r(200L);
                pk7.u1(this.currentAccount).Q1().j(a(), new w85(this, deVar, (byte) 26), true, this.A0);
                return;
            case 13:
                e3(true);
                return;
            case 14:
                l3();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    g16 K = g16.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232334, wi6.M0(2131746092, null), new ed6(this, (byte) 27), false);
                    K.b(2131232117, wi6.M0(2131746270, null), new m09(f3, (byte) 0), false);
                    K.b(2131232130, wi6.M0(2131746212, null), new ed6(this, (byte) 28), false);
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
                presentFragment(new bna(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void I(float f) {
        ti5 ti5Var = this.h0;
        if (ti5Var == null) {
            return;
        }
        ti5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final float I1() {
        return Utilities.l((this.Q1 - c2()) / k2());
    }

    public final void I2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            wh1.K0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            wh1.L0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    @Override
    public final void J() {
        x3(false);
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
        b2();
        u3();
        c3(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        float measuredWidth = this.a.getMeasuredWidth() / 2.0f;
        int i3 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
        if (!this.w5) {
            i2 = this.r.getPaddingLeft();
        }
        this.g2 = measuredWidth - ((this.r.getExactWidth() * 0.5f) + (i3 + i2));
        if (!this.w5) {
            f = this.r.getPaddingLeft();
        }
        this.J6 = f;
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final void J2(Boolean bool) {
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
            pk7.u1(i).U(this.g5, j3);
        } else {
            pk7.u1(i).f0(this.g5, this.f5, j3);
        }
        this.f5 = 0;
        m4(false, false);
        i31 i31Var = new i31(getParentActivity(), this.A0);
        i31Var.h(2131623982, new String[0]);
        i31Var.b.setText(wi6.M0(2131745996, null));
        j41.b0(this).b(i31Var, 1500).j();
    }

    public final void J3(f29 f29Var) {
        if (this.p5 == f29Var) {
            return;
        }
        this.p5 = f29Var;
        bm.e0(this.a, new tz8(this, (byte) 0));
    }

    public final void K2(dj2[] dj2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().q1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().l1(this.g5);
        tL_messages_reportReaction.id = this.f5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new eh2((byte) 4));
        dj2 dj2Var = dj2VarArr[0];
        if (dj2Var != null && dj2Var.b()) {
            getMessagesController().d0(-this.g5, getMessagesController().Z1(Long.valueOf(this.e1)));
        }
        this.f5 = 0;
        m4(false, false);
        j41.b0(this).E(this.A0).j();
    }

    public final void K3(CharSequence charSequence) {
        this.g6 = charSequence;
        q4();
    }

    public final void L1() {
        cj9 cj9Var;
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
                    cj9Var = null;
                    if (i3 < this.a.getChildCount()) {
                        if (RecyclerView.U(this.a.getChildAt(i3)) == 0) {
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
                    q09 q09Var = this.a;
                    View I = q09Var.I(view);
                    if (I != null) {
                        cj9Var = q09Var.W(I);
                    }
                    cj9Var = (lh9) cj9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (cj9Var != null) {
                    i = cj9Var.b();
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
                    a = u7f.a((-top) / bm.M(12.0f), 0.0f, 1.0f);
                }
                if (this.V5 != a) {
                    this.V5 = a;
                    i4();
                }
                if (this.r0 == null && this.actionBar.o0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.N4;
                if (i4 != -1 && !z) {
                    lh9 lh9Var = (lh9) this.a.N(i4);
                    if (lh9Var != null && lh9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.b6 != z) {
                    this.b6 = z;
                    M1();
                    AnimatorSet animatorSet = this.Y5;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.Z5;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    k4(true);
                    q4();
                    v4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.c6, f));
                    this.O.w0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.q5, 0.0f));
                    }
                    if (this.v0 != null || this.w0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new uz8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    O1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.Y5 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.Y5.setInterpolator(a73.f);
                    this.Y5.addListener(new d19(this, (byte) 1));
                    this.Y5.setDuration(150L);
                    this.Y5.start();
                    xw7.e().k(xw7.z4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.Q1 != f2 && !this.H1) {
                    this.Q1 = f2;
                    this.d1.invalidate();
                    if (this.J1 != 0) {
                        if (this.Q1 > c2()) {
                            z2 = true;
                        }
                        this.M1 = z2;
                    }
                    b3(true);
                }
            }
        }
    }

    public final void L2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User Z1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        n29 n29Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i == this.T3) {
                TLRPC.User Z12 = getMessagesController().Z1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    pu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new ohc(this, context, e, (byte) 7));
                } else if (Z12 != null && Z12.bot_can_edit) {
                    presentFragment(new fc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().r2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                j41.A(this, z, null).j();
                c4();
                int i2 = this.R3;
                if (i2 >= 0 && (n29Var = this.d) != null) {
                    n29Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User Z13 = getMessagesController().Z1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Z13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.j5);
                bundle.putString("first_name_card", this.k5);
                bundle.putString("last_name_card", this.l5);
                qw2 qw2Var = new qw2(bundle, this.A0);
                qw2Var.P = new k09(this, Z13);
                presentFragment(qw2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) dk.f0(getParentActivity(), wi6.M0(2131751464, null), wi6.M0(2131751548, null), wi6.M0(2131751547, null), wi6.M0(2131751554, null), new tz8(this, (byte) 1), this.A0, false).d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = wi6.M0(2131745801, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745822, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.g5));
                dj2[] dj2VarArr = new dj2[1];
                if (M02 != null && bf2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    dj2 dj2Var = new dj2(1, this.A0, getParentActivity());
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackgroundDrawable(p0c.L0(false));
                    dj2VarArr[0].e(wi6.M0(2131753713, null), "", true, false, false);
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (wi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (wi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(dj2VarArr[0], o6f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(wi6.M0(2131745820, null), new if8(this, dj2VarArr, (byte) 15));
                alertDialog$Builder.g(wi6.M0(2131752564, null), new ze8((byte) 10));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    r1c.X(textView2, p0c.k7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(dk.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                i3(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().w5(null, this.e1);
                if (j41.a(this)) {
                    j41.d(this, false).j();
                }
            } else if (i == this.b4) {
                rr0.a(this, this.currentAccount, getMessagesController().Z1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            } else if (i == this.V3) {
                l3();
            } else if (i == this.W3) {
                mm9.B0(a(), this);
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
                m3();
            } else if (i == this.M3) {
                t3(f, f2, i, view);
            } else if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new gr2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (Z1 = getMessagesController().Z1(Long.valueOf(this.e1))) != null) {
                    showDialog(new gr2(this, Z1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    ck6 ck6Var = new ck6(5);
                    ck6Var.m0 = -this.f1;
                    ck6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(ck6Var);
                }
            } else if (i == this.P4) {
                h3(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                ji2 ji2Var = new ji2(bundle3);
                ji2Var.C0(this.v2);
                presentFragment(ji2Var);
            } else if (i == this.B4) {
                presentFragment(new vv0(this.f1));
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
                presentFragment(new fu0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new fu0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new pdb(bundle5));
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
                presentFragment(new vf6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(dk.R(this, this.A0));
            } else if (i == this.s3) {
                s11.u(getParentActivity(), wi6.M0(2131743717, null));
            } else if (i == this.t3) {
                s11.u(getParentActivity(), wi6.M0(2131746375, null));
            } else if (i == this.w3) {
                z3(getParentActivity(), false);
            } else if (i == this.x3) {
                z3(getParentActivity(), true);
            } else if (i == this.y3) {
                zf4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = wi6.M0(2131754105, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M03;
                    deVar2.S = wi6.M0(2131689472, null);
                    alertDialog$Builder2.j(wi6.M0(2131747424, null), new oz8(this, (byte) 2));
                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                    showDialog(deVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new fg1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new x8(3));
            } else if (i == this.P2) {
                l3();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new fbb());
            } else if (i == this.h4) {
                presentFragment(new hub());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                e35.c1(false, yk0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                as0 as0Var = this.t2;
                if (as0Var != null) {
                    as0Var.k(!as0Var.f(), new vk8(this, view, (byte) 26));
                }
            } else if (i == this.botPermissionBiometry) {
                bq0 bq0Var = this.u2;
                if (bq0Var != null) {
                    bq0Var.f = true;
                    bq0Var.e = !bq0Var.e;
                    bq0Var.i();
                    ((gxb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                gxb gxbVar = (gxb) view;
                gxbVar.setChecked(!gxbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = getMessagesController().q1(this.e1);
                boolean d = gxbVar.d();
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new ze7(this, r0, (byte) 16));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.P3) {
                this.R4 = !this.R4;
                w3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.x6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.y6 - this.a.getPaddingTop());
                }
            } else if (i == this.Q3) {
                q3(false);
            } else if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new zv1(bundle7));
                }
            } else if (i == this.V2) {
                g39 g39Var = this.N6;
                if ((g39Var == null || !g39Var.a()) && !X1(i, view)) {
                    qxb qxbVar = (qxb) view;
                    if (qxbVar.d.getDrawable() != null) {
                        k3(qxbVar.getImageView());
                    }
                }
            } else if (i == this.I3) {
                W1(i, view);
            } else {
                t3(f, f2, i, view);
            }
        }
    }

    public final void L3(int i) {
        boolean z;
        SharedPreferences e1 = pk7.e1();
        if (!bm.S1()) {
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
            u4();
            if (e1.getBoolean("view_animations", true)) {
                this.J1 = i;
            } else if (i == 2) {
                this.n1 = true;
            }
        }
    }

    public final void M1() {
        int i;
        o09 o09Var = this.O;
        if (o09Var != null) {
            if (!this.b6 && this.a6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            o09Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void M2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.M2(int):void");
    }

    public final void M3(TLRPC.UserFull userFull, m39 m39Var, d39 d39Var) {
        boolean z;
        this.w2 = userFull;
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            a7bVar.set(userFull.stars_rating);
        }
        c19 c19Var = this.v0;
        if (c19Var != null) {
            c19Var.setStories(this.w2.stories);
        }
        e59 e59Var = this.w0;
        if (e59Var != null) {
            e59Var.c();
        }
        z09 z09Var = this.f0;
        if (z09Var != null) {
            z09Var.setHasStories(a3());
        }
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.setUserInfo(this.w2);
        }
        m39 m39Var2 = this.x2;
        if (m39Var2 == null) {
            this.x2 = m39Var;
        } else {
            m39Var = m39Var2;
        }
        if (m39Var == null) {
            m39Var = new m39(this.currentAccount);
            this.x2 = m39Var;
        }
        ed6 ed6Var = new ed6(this, (byte) 24);
        if (m39Var.c) {
            ed6Var.run();
        } else {
            m39Var.h.add(ed6Var);
        }
        this.x2.b(this.w2);
        d39 d39Var2 = this.z2;
        if (d39Var2 == null) {
            this.z2 = d39Var;
        } else {
            d39Var = d39Var2;
        }
        boolean z2 = true;
        if (d39Var == null) {
            d39Var = d39.c(this.currentAccount, this.w2, d39Var);
            this.z2 = d39Var;
            if (d39Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (d39Var != null) {
            ed6 ed6Var2 = new ed6(this, (byte) 20);
            if (d39Var.b) {
                ed6Var2.run();
            } else {
                d39Var.h.add(ed6Var2);
            }
        }
        kxa kxaVar = this.T0;
        if (kxaVar != null) {
            TL_account.RequirementToContact Q2 = getMessagesController().Q2(this.e1);
            if (Q2 != null && !(Q2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            kxaVar.Q(20, z2);
            boolean z22 = z2();
            kxa kxaVar2 = this.T0;
            if (z22) {
                kxaVar2.S(44);
            } else {
                kxaVar2.u(44);
            }
        }
    }

    public final void N1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.s5 || this.G1)) {
            this.E6 = 0.0f;
        } else if (b == 2 && (!this.s5 || this.G1)) {
            b19 b19Var = this.r;
            if (b19Var == null) {
                alpha = 0.0f;
            } else {
                alpha = b19Var.getAlpha();
            }
            this.E6 = alpha;
        } else {
            int i = (this.e1 > znc.h(this.currentAccount).n ? 1 : (this.e1 == znc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.u5;
            if (i == 0) {
                this.E6 = (1.0f - f3) * f2;
            } else {
                this.E6 = f2 * f3;
            }
        }
        if (this.e1 == znc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.w5) {
            this.v5 = bm.M(28.0f) * this.E6;
            b19 b19Var2 = this.r;
            if (b19Var2 != null) {
                b19Var2.setTranslationX(m2(this.I6, this.K6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.w5) {
                f = this.l2;
            }
        } else if (this.x5) {
            f = this.E6;
        }
        z29 z29Var = this.M6;
        if (z29Var != null) {
            z29Var.e = 1.0f - f;
            z29Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.H6 = z2;
        q4();
    }

    public final void N2() {
        TLRPC.Document e;
        b41 h;
        if (this.K2 == null) {
            int i = 0;
            if (this.q1 && !getMessagesController().P3()) {
                ArrayList m = getMessagesController().j4.m(this.f1);
                if (m != null) {
                    TLRPC.TL_forumTopic tL_forumTopic = null;
                    while (tL_forumTopic == null) {
                        if (i < m.size()) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i);
                            if (tL_forumTopic2 != null && tL_forumTopic2.id == this.g1) {
                                tL_forumTopic = tL_forumTopic2;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                    long j = tL_forumTopic.icon_emoji_id;
                    if (j != 0 && (e = qm.e(this.currentAccount, j)) != null && (h = j41.b0(this).h(e, 1, new tz8(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (Y1()) {
            } else {
                n3(false);
            }
        }
    }

    public final void N3(View view, float f) {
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
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - c2()) + currentActionBarHeight + i, a73.h);
                return;
            }
            this.a.C0(0, view.getTop() - j2(), a73.h);
            return;
        }
        if (c2() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < j2() * 0.6f || f < -1000.0f) && this.Q1 > c2() * 0.6f)) {
                this.a.C0(0, (int) (this.Q1 - c2()), a73.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < c2() * 0.6f) {
                this.a.C0(0, (int) this.Q1, a73.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, a73.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.C0(0, view.getTop() - j2(), a73.h);
        }
    }

    @Override
    public final void O(boolean z, boolean z2) {
        ti5 ti5Var = this.h0;
        if (ti5Var == null) {
            return;
        }
        ti5Var.setProgress(0.0f);
    }

    public final void O1() {
        boolean z;
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            if (!this.b6 && this.h6) {
                z = true;
            } else {
                z = false;
            }
            a7bVar.setVisibility(z);
        }
    }

    public final void O2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize z2;
        if (tL_error == null) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(getUserConfig().e()));
            if (Z1 == null) {
                Z1 = getUserConfig().f();
                if (Z1 == null) {
                    return;
                }
                getMessagesController().l4(Z1, false, false);
            } else {
                getUserConfig().v(Z1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = uf4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = uf4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Z1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.J2 != null) {
                uf4.I(this.currentAccount);
                File M = uf4.M(y, null, true, true);
                uf4.I(this.currentAccount);
                uf4.M(this.J2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = nu9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                fu5.z().P(l, nu9.l(sb2, y.location.local_id, "@50_50"), gu5.m(this.currentAccount, 1, Z1));
            }
            if (z2 != null && str != null) {
                uf4.I(this.currentAccount);
                new File(str).renameTo(uf4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.K2 != null) {
                uf4.I(this.currentAccount);
                File M2 = uf4.M(y2, null, true, true);
                uf4.I(this.currentAccount);
                uf4.M(this.K2, null, true, true).renameTo(M2);
            }
            getMessagesController().U0(Z1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Z1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull a2 = getMessagesController().a2(this.e1);
            if (a2 != null) {
                a2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(a2, false);
            }
        }
        if (!bm.S1() && !this.o2 && this.f0.getImageReceiver().D() && !bm.E1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        a19 a19Var = this.o0;
        a19Var.I0 = true;
        a19Var.L0 = this.L2;
        a19Var.r1 = null;
        a19Var.s1 = null;
        a19Var.setCreateThumbFromParent(false);
        r4(true);
        P3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(pk7.w5));
        getNotificationCenter().k(xw7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void O3() {
        y19[] y19VarArr;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        this.S5 = new j39(this.glassEngine, baseSimpleGlass);
        vm0 m = v7e.m(this.A0);
        boolean z = this.H5;
        if (z) {
            o09 o09Var = this.O;
            sm0 sm0Var = this.S5.g;
            rm3 rm3Var = o09Var.D0;
            hsa hsaVar = o09Var.w0;
            if (hsaVar != null) {
                qm0 c = sm0Var.c(hsaVar, m, false);
                c.s(bm.M(18.0f));
                c.r(bm.M(6.666f));
                hsaVar.setBlurredBackground(c);
                hsaVar.invalidate();
                if (rm3Var != null) {
                    qm0 c2 = sm0Var.c(rm3Var, m, false);
                    c2.s(bm.M(24.0f));
                    c2.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(c2);
                    rm3Var.invalidate();
                }
                o09Var.M1 = sm0Var;
                o09Var.N1 = m;
                mra mraVar = o09Var.L;
                if (mraVar != null) {
                    mraVar.k(sm0Var, m);
                }
            }
        }
        if (z && (y19VarArr = this.R5) != null) {
            for (y19 y19Var : y19VarArr) {
                qm0 c3 = this.S5.g.c(y19Var, m, false);
                c3.r(bm.M(8.0f));
                c3.s(bm.M(22.0f));
                y19Var.setBackground(c3);
            }
        }
        b39 b39Var = this.d1;
        if (b39Var != null) {
            j39 j39Var = this.S5;
            int i = b39Var.I;
            boolean z2 = b39Var.c;
            if (j39Var.j != i || j39Var.k != z2) {
                j39Var.j = i;
                j39Var.k = z2;
                j39Var.b();
            }
        }
        this.S5.c(this.T5);
        nz8 nz8Var = this.a0;
        if (nz8Var != null) {
            nz8Var.setGlassFactory(this.S5.c);
        }
        v59 v59Var = this.c0;
        if (v59Var != null) {
            v59Var.setGlassFactory(this.S5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.S5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.t5, this.simpleActionBar, this.A0);
        dxa dxaVar = this.simpleActionBar;
        j39 j39Var2 = this.S5;
        sm0 sm0Var2 = j39Var2.e;
        v55 v55Var = j39Var2.f;
        dxaVar.B0 = sm0Var2;
        dxaVar.C0 = v55Var;
        dxaVar.setBackground(null);
        this.P5 = v7e.m(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.Q5);
        j4();
        baseSimpleGlass.p = this.Z6;
        View view = new View(getParentActivity());
        this.d6 = view;
        view.setAlpha(0.0f);
        this.t5.getViewTreeObserver().addOnPreDrawListener(new nd(this, (byte) 7));
        this.O.f(this.d6);
        View view2 = this.d6;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.K5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        v19 v19Var = this.t5;
        v19Var.addView(this.K5, v19Var.indexOfChild(this.Z), o6f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new ed6(this, (byte) 23));
        E1();
        g4();
    }

    public final void P1(int i) {
        boolean z0 = kua.z0(this.O.getClosestTab());
        if (i == this.S6 && z0 == this.T6) {
            return;
        }
        this.S6 = i;
        this.T6 = z0;
        if (z0) {
            l61[] l61VarArr = this.D5;
            if (i > 0) {
                l61VarArr[0].i(wi6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                l61VarArr[0].i(this.C5, true, true);
            }
        } else if (i <= 0 && pk7.u1(this.currentAccount).n5()) {
            this.D5[0].i(this.B5, true, true);
        } else {
            this.D5[0].i(wi6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void P2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(gu5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                s4();
                n29 n29Var = this.d;
                if (n29Var != null) {
                    n29Var.f();
                }
                b3(true);
            }
            a19 a19Var = this.o0;
            gu5 e = gu5.e(this.K2);
            this.L2 = e;
            a19Var.A(e, gu5.e(this.J2));
            P3(true, false);
        } else if (this.J2 == null) {
            return;
        } else {
            if (photoSize != null) {
                this.J2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.K2 = photoSize2.location;
            }
            TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tLMethod_photos_uploadProfilePhoto.file = inputFile;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod_photos_uploadProfilePhoto.video = inputFile2;
                int i = tLMethod_photos_uploadProfilePhoto.flags;
                tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                tLMethod_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tLMethod_photos_uploadProfilePhoto.flags |= 16;
            }
            this.v6 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ze7(this, str, (byte) 17));
        }
        this.actionBar.w().requestLayout();
    }

    public final void P3(boolean z, boolean z2) {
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
            ti5 ti5Var = this.h0;
            if (z) {
                ti5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ti5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new o19(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        ti5 ti5Var2 = this.h0;
        if (z) {
            ti5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        ti5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    @Override
    public final void Q() {
        cua cuaVar;
        o09 o09Var = this.O;
        if (o09Var != null && (cuaVar = this.R) != null) {
            o09Var.setNewMediaCounts(cuaVar.c);
        }
        if (this.d != null) {
            m4(false, false);
        }
        V();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void Q1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Q1(boolean):void");
    }

    public final void Q2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            b41 Q = j41.b0(this).Q(2131623990, 36, wi6.M0(2131746450, null));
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
                String M0 = wi6.M0(2131746446, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131746447, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        xu2.u(null, 2131743356, j41.b0(this), 2131624012, 36);
    }

    public final void Q3() {
        boolean z;
        ry0 ry0Var;
        ey0 ey0Var;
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
            ry0 j2 = vu8.j(getParentActivity(), false, 1, null);
            ey0 ey0Var2 = j2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != znc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-bm.M(14.0f));
            linearLayout.addView(limitPreviewView, o6f.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, o6f.t(-1, -2, 17, 40, -12, 40, 20));
                int i2 = 2;
                ud6[] ud6VarArr = new ud6[2];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2;
                    byte b4 = b3;
                    h31 h31Var = new h31(parentActivity, null, (byte) 6);
                    ud6VarArr[i3] = h31Var;
                    h31Var.setGravity(17);
                    ud6VarArr[i3].setTextSize(1, 12.0f);
                    r1c.X(ud6VarArr[i3], p0c.s6, null);
                    r1c.G(ud6VarArr[i3], p0c.Rc, null);
                    frameLayout.addView(ud6VarArr[i3], o6f.e(-1, -1, 119));
                    ud6 ud6Var = ud6VarArr[i3];
                    if (i3 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ud6Var.setAlpha(f);
                    ud6 ud6Var2 = ud6VarArr[i3];
                    if (i3 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    ud6Var2.setScaleX(f2);
                    ud6 ud6Var3 = ud6VarArr[i3];
                    if (i3 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    ud6Var3.setScaleY(f3);
                    i3++;
                    i2 = i4;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i5 = i2;
                final qc7 qc7Var = new qc7(ud6VarArr, (byte) 21);
                if (a() == znc.h(this.currentAccount).e()) {
                    b = 1;
                } else {
                    b = b5;
                }
                long j3 = userFull.stars_rating.stars;
                TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
                byte b6 = b;
                if (tl_starsRating != null) {
                    j = tl_starsRating.stars - j3;
                } else {
                    j = 0;
                }
                long j4 = (-j3) - j;
                int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
                long j5 = userFull.stars_my_pending_rating.stars;
                long j6 = userFull.stars_rating.stars;
                long j7 = j5 - j6;
                if ((j6 < 0 && b6 == 0) || (b6 != 0 && j4 > 0)) {
                    objArr = ud6VarArr;
                    ry0Var = j2;
                    r1c.X(ud6VarArr[b5], p0c.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(bm.W2(wi6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                    } else {
                        CheckedTextView checkedTextView = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = qi3.k(znc.t0, a());
                        checkedTextView.setText(bm.W2(wi6.a0(null, null, 2131744653, objArr2)));
                    }
                    ey0Var = ey0Var2;
                    b2 = b5;
                } else {
                    ry0Var = j2;
                    objArr = ud6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = wi6.H(',', "StarRatingFuture", max);
                    String H2 = wi6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i5] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    ey0Var = ey0Var2;
                    spannableStringBuilder.append((CharSequence) bm.H2(bm.R2(wi6.M0(2131744667, null), -1, i5, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            qc7 qc7Var2 = qc7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.g7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    qc7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.g7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    qc7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            qc7 qc7Var2 = qc7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.g7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    qc7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.g7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    qc7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = wi6.H(',', "StarRatingFuturePreview1", max);
                String H4 = wi6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) bm.H2(bm.R2(wi6.M0(2131744666, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        qc7 qc7Var2 = qc7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.g7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                qc7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.g7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                qc7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        qc7 qc7Var2 = qc7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.g7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                qc7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.g7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                qc7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                ry0Var = j2;
                ey0Var = ey0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(wi6.M0(2131744648, null));
            textView.setTextSize(1, 20.0f);
            int i6 = p0c.A6;
            r1c.X(textView, i6, this.A0);
            linearLayout.addView(textView, o6f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == znc.h(this.currentAccount).e()) {
                textView2.setText(bm.W2(wi6.M0(2131744649, null)));
                i = 1;
            } else {
                i = 1;
                nu9.r(null, null, 2131744679, new Object[]{qi3.k(znc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            r1c.X(textView2, i6, this.A0);
            linearLayout.addView(textView2, o6f.t(-1, -2, 17, 20, 0, 20, 12));
            mv8 mv8Var = new mv8(parentActivity, this.A0);
            mv8Var.a.l(wi6.M0(2131744647, null), false);
            String M0 = wi6.M0(2131744682, null);
            int i7 = p0c.xi;
            mv8Var.b.setText(wi6.V(null, null, 2131744678, U1(M0, i7, this.A0)));
            mv8Var.d.setVisibility(8);
            ImageView imageView = mv8Var.c;
            imageView.setImageResource(2131231839);
            k0c k0cVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            r1c.s(imageView, i6, k0cVar, mode);
            linearLayout.addView(mv8Var, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mv8 mv8Var2 = new mv8(parentActivity, this.A0);
            mv8Var2.a.l(wi6.M0(2131744646, null), false);
            mv8Var2.b.setText(wi6.V(null, null, 2131744677, U1(wi6.M0(2131744682, null), i7, this.A0)));
            mv8Var2.d.setVisibility(8);
            ImageView imageView2 = mv8Var2.c;
            imageView2.setImageResource(2131231903);
            r1c.s(imageView2, i6, this.A0, mode);
            linearLayout.addView(mv8Var2, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mv8 mv8Var3 = new mv8(parentActivity, this.A0);
            mv8Var3.a.l(wi6.M0(2131744645, null), false);
            String M02 = wi6.M0(2131744680, null);
            if (p0c.I.o()) {
                u0 = fp2.f(0.25f, p0c.u0(p0c.g6, this.A0), -16777216);
            } else {
                u0 = p0c.u0(p0c.s6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            ij4 ij4Var = new ij4(9);
            ij4Var.w = M02;
            if (ij4Var.c != null) {
                ij4Var.c = null;
                ij4Var.a();
            }
            ij4Var.f = u0;
            ij4Var.n = false;
            spannableStringBuilder3.setSpan(ij4Var, 0, spannableStringBuilder3.length(), 0);
            mv8Var3.b.setText(wi6.V(null, null, 2131744676, spannableStringBuilder3));
            mv8Var3.d.setVisibility(8);
            ImageView imageView3 = mv8Var3.c;
            imageView3.setImageResource(2131231887);
            r1c.s(imageView3, i6, this.A0, mode);
            linearLayout.addView(mv8Var3, o6f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            l61 l61Var = new l61(this.A0, parentActivity, true);
            l61Var.setOnClickListener(new i00(ey0Var, (byte) 1));
            l61Var.i(o6b.k2(wi6.M0(2131743365, null)), false, true);
            linearLayout.addView(l61Var, o6f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            ry0 ry0Var2 = ry0Var;
            ry0Var2.N = linearLayout;
            ry0Var2.show();
        }
    }

    public final void R1(Context context) {
        int i;
        this.a1 = new j80(context, this.T0.getPopupLayout().getSwipeBack(), new p09(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int u0 = p0c.u0(p0c.h6, this.A0);
            j80 j80Var = this.a1;
            ud6 ud6Var = (ud6) j80Var.e;
            if (ud6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) wi6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) bm.O2(wi6.M0(2131753833, null), u0, new vz(j80Var, (byte) 7)));
                ud6Var.setText(spannableStringBuilder);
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
        t5c a = t5c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, wi6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        V3();
    }

    public final boolean R2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        pk7.u1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (bf2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = j36.p1;
        j36.A0(parentActivity, this, j41.b0(this), z2);
        if (!z || this.P4 != -1) {
            s4();
            n29 n29Var = this.d;
            if (n29Var != null) {
                n29Var.f();
            }
        }
        if (eVar instanceof zv1) {
            ((zv1) eVar).Yb(false, true);
        }
        return false;
    }

    public final void R3() {
        int i;
        int i2;
        Long l;
        if (this.X5 != null) {
            return;
        }
        zba[] zbaVarArr = new zba[1];
        Rect rect = bm.Q;
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            Drawable rightDrawable = nt1Var.getRightDrawable();
            nt1 nt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(nt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(nt1Var2.getRightDrawable().getBounds());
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
        int b = u7f.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        h19 h19Var = new h19(this, this, parentActivity, valueOf, i2, this.A0, i3, zbaVarArr);
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e1));
        if (Z1 != null) {
            h19Var.setExpireDateHint(qi3.g(Z1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            h19Var.setSelected(l2);
        } else {
            om omVar = this.G;
            if (omVar != null) {
                Drawable drawable = omVar.f[0];
                if (drawable instanceof qm) {
                    l = Long.valueOf(((qm) drawable).h());
                    h19Var.setSelected(l);
                }
            }
            l = null;
            h19Var.setSelected(l);
        }
        h19Var.setSaveState(3);
        h19Var.x(this.G, this.f);
        i19 i19Var = new i19(this, h19Var);
        this.X5 = i19Var;
        zbaVarArr[0] = i19Var;
        int[] iArr = new int[2];
        nt1 nt1Var3 = this.f;
        if (nt1Var3 != null) {
            nt1Var3.getLocationOnScreen(iArr);
        }
        zbaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        zbaVarArr[0].a();
    }

    public final void S1() {
        if (this.fragmentView != null && this.B6 && this.z2 != null && getParentActivity() != null) {
            g39 g39Var = this.N6;
            if (g39Var != null) {
                g39Var.b(this.z2);
                this.N6.invalidate();
                return;
            }
            g39 g39Var2 = new g39(this, this.z2);
            this.N6 = g39Var2;
            ((FrameLayout) this.fragmentView).addView(g39Var2, o6f.e(-1, -1, 55));
        }
    }

    public final void S2(TLRPC.User user, String str, boolean z, boolean z2) {
        gwb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void S3() {
        int i = 0;
        this.O.w0.setReordering(false);
        o09 o09Var = this.O;
        hsa hsaVar = o09Var.w0;
        if (o09Var.h1 != null && hsaVar != null) {
            boolean p0 = o09Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = hsaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Z = kua.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.O.S1(true);
        this.F5.animate().translationY(bm.M(69.0f)).setDuration(180L).setInterpolator(a73.h).withEndAction(new ed6(this, (byte) 17)).start();
        j41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void T1(Context context) {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            bm.F2(dxaVar);
        }
        n19 n19Var = new n19(this, context, this.A0);
        this.simpleActionBar = n19Var;
        n19Var.setTitlesAlpha(0.0f);
        if (!this.s5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        dxa dxaVar2 = this.simpleActionBar;
        if (z) {
            dxaVar2.setBackButtonImage(2131232515);
            this.simpleActionBar.setBackButtonContentDescription(wi6.M0(2131746092, null));
        } else {
            dxaVar2.setBackButtonImage(2131231248);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 4));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
        }
    }

    public final void T2() {
        pk7.u1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void T3() {
        int u0;
        int u02;
        if (!this.q2) {
            b19 b19Var = this.r;
            if (b19Var != null) {
                Object tag = b19Var.getTag();
                boolean z = tag instanceof Integer;
                b19 b19Var2 = this.r;
                if (z) {
                    b19Var2.setTextColor(F1(p0c.u0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    b19Var2.setTextColor(F1(p0c.u0(p0c.v8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.t6 != null) {
                    u02 = -1;
                } else {
                    u02 = p0c.u0(p0c.ad, this.A0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            s4a s4aVar = this.L;
            if (s4aVar != null) {
                s4aVar.b(p0c.u0(p0c.b8, this.A0));
            }
            nt1 nt1Var = this.f;
            if (nt1Var != null) {
                nt1Var.setTextColor(p0c.u0(p0c.ei, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.t6 == null) {
                    i = p0c.u0(p0c.p8, this.A0);
                }
                aVar.K(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.t6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = p0c.u0(p0c.Z7, this.A0);
                }
                aVar2.J(u0, false);
            }
        }
        Z3();
        z4();
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void U2(TLRPC.User user) {
        int i;
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                s4();
                this.d.f();
            } else {
                m4(false, false);
            }
        }
        if (this.N4 == -1) {
            if (!this.o2 && !bm.S1()) {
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
                    n29 n29Var = this.d;
                    if (i3 >= n29Var.e.O2) {
                        break;
                    }
                    cj9 a = n29Var.a(null, n29Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((j2() + i4) + i2));
                q09 q09Var = this.a;
                q09Var.setPadding(0, q09Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, j2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                B3(1.0f);
                this.Q1 = j2();
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void U3() {
        int i;
        float f;
        bm6 bm6Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            nz8 nz8Var = this.a0;
            boolean z = this.G1;
            nz8Var.e = z;
            if (z && this.J1 == 2 && (bm6Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * bm6Var.getHeight());
                this.a0.setAlpha(this.T1);
                nz8 nz8Var2 = this.a0;
                nz8Var2.x = bm.M(74.0f);
                nz8Var2.setTranslationY(this.a.getMeasuredWidth());
                nz8Var2.invalidate();
            } else {
                nz8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - bm.M(f);
                float min = Math.min(bm.M(74.0f), M - f2);
                nz8 nz8Var3 = this.a0;
                nz8Var3.x = min;
                nz8Var3.setTranslationY(M - min);
                nz8Var3.invalidate();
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

    @Override
    public final void V() {
        int i;
        String str;
        int size;
        int i2;
        o09 o09Var = this.O;
        if (o09Var != null && this.r != null) {
            int closestTab = o09Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        K3(wi6.M0(2131744993, null));
                    } else {
                        K3(wi6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        K3(wi6.G(i2, "Photos", new Object[0]) + ", " + wi6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    K3(wi6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    K3(wi6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    K3(wi6.M0(2131750782, null));
                } else {
                    K3(wi6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    K3(wi6.M0(2131742997, null));
                } else {
                    K3(wi6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    K3(wi6.M0(2131744995, null));
                } else {
                    K3(wi6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    K3(wi6.M0(2131747981, null));
                } else {
                    K3(wi6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    K3(wi6.M0(2131754875, null));
                } else {
                    K3(wi6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                K3(wi6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                K3(this.r.getText());
            } else if (closestTab != 8 && !kua.z0(closestTab)) {
                if (closestTab == 13) {
                    K3(this.O.P(true));
                } else if (closestTab == 9) {
                    K3(wi6.G(this.O.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    qj7 L0 = pk7.u1(this.currentAccount).L0(a());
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
                    K3(wi6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    h4a H1 = getMessagesController().H1();
                    long a = a();
                    ArrayList arrayList = H1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            g4a g4aVar = (g4a) arrayList.get(i10);
                            if (g4aVar.a == a) {
                                i = g4aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    K3(wi6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    mra mraVar = this.O.L;
                    if (mraVar != null) {
                        i3 = mraVar.getGiftsCount();
                    }
                    K3(wi6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        K3(wi6.M0(2131744987, null));
                    } else {
                        K3(wi6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                o09 o09Var2 = this.O;
                if (z) {
                    K3(o09Var2.P(false));
                } else if (o09Var2.X(closestTab) > 0) {
                    K3(wi6.G(this.O.X(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    K3(wi6.M0(2131746217, null));
                }
            }
        }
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
        AnimatorSet animatorSet = this.w6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.w6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new uz8(this, (byte) 3));
        this.w6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.w6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.w6.addListener(new d19(this, (byte) 6));
        }
        this.w6.start();
    }

    public final void V2(ValueAnimator valueAnimator, float f, boolean z) {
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
        b3(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        c19 c19Var = this.v0;
        if (c19Var != null) {
            c19Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        b19 b19Var = this.r;
        if (!this.b6) {
            f4 = f2;
        }
        b19Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            kxa kxaVar = this.U0;
            if (kxaVar.G.getWidth() != 0 && !kxaVar.e.isFocused()) {
                kxaVar.e.requestFocus();
                bm.I3(kxaVar.e);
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
        kxa kxaVar2 = this.T0;
        if (kxaVar2 != null) {
            kxaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.F(z2);
        kxa kxaVar3 = this.T0;
        if (kxaVar3 != null) {
            kxaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void V3() {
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

    public final void W1(int i, View view) {
        boolean z;
        g16 K = g16.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232117, wi6.M0(2131751723, null), new ed6(this, (byte) 5), z);
        K.b(2131232130, wi6.M0(2131751291, null), new ed6(this, (byte) 6), false);
        K.b(2131232122, wi6.M0(2131745913, null), new cm7(this, i, (byte) 11), true);
        K.c0();
    }

    public final void W2() {
        jd7.b(getParentActivity(), this.currentAccount, a(), true, null, new ed6(this, (byte) 18), this.A0);
    }

    public final void W3() {
        float M;
        boolean z;
        if (this.z5 != null) {
            o09 o09Var = this.O;
            if (o09Var != null && o09Var.isAttachedToWindow()) {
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
            mn0 mn0Var = this.W5;
            mn0Var.a(z, true);
            float f = mn0Var.e;
            this.z5.setTranslationY(bm.Y1(f, bm.M(60.0f), 0));
            this.z5.setAlpha(f);
            FrameLayout frameLayout = this.z5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            b41 b41Var = b41.x;
            if (b41Var != null) {
                b41Var.l();
            }
        }
    }

    @Override
    public final boolean X() {
        return this.A1;
    }

    public final boolean X1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().a2(f.id);
            }
            if (userFull != null) {
                String M0 = wi6.M0(2131751723, null);
                String M02 = wi6.M0(2131743671, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = y38.k0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = wi6.M0(2131746257, null);
                        M02 = wi6.M0(2131752736, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = wi6.M0(2131746252, null);
                        M02 = wi6.M0(2131752668, null);
                    } else if (i == this.M3) {
                        str = moc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = wi6.M0(2131746270, null);
                        M02 = wi6.M0(2131743142, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = wi6.M0(2131746888, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.d0(this.w2.birthday);
                        M02 = wi6.M0(2131753702, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = wi6.M0(2131753707, null);
                    }
                }
                g16 K = g16.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232434, wi6.M0(2131746248, null), new ed6(this, (byte) 7), false);
                    }
                    K.b(2131232227, wi6.M0(2131746250, null), new ed6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(2131232117, M0, new w38(this, str, M02, (byte) 22), false);
                }
                if (i == this.P3) {
                    K.b(2131232130, wi6.M0(2131746256, null), new ed6(this, (byte) 10), false);
                    K.b(2131232122, wi6.M0(2131746255, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.g7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = wi6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = wi6.M0(2131752738, null);
                                    alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                        @Override
                                        public final void u(de deVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new a09(profileActivity2, (byte) 2));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new a09(profileActivity2, (byte) 1));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.g7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = wi6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = wi6.M0(2131752670, null);
                                    alertDialog$Builder2.j(wi6.M0(2131745913, null), new vd() {
                                        @Override
                                        public final void u(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new a09(profileActivity2, (byte) 2));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new a09(profileActivity2, (byte) 1));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232130, wi6.M0(2131746251, null), new ed6(this, (byte) 11), false);
                    K.b(2131232122, wi6.M0(2131746249, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.g7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = wi6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = wi6.M0(2131752738, null);
                                    alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                        @Override
                                        public final void u(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new a09(profileActivity2, (byte) 2));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new a09(profileActivity2, (byte) 1));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.g7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = wi6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = wi6.M0(2131752670, null);
                                    alertDialog$Builder2.j(wi6.M0(2131745913, null), new vd() {
                                        @Override
                                        public final void u(de deVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new a09(profileActivity2, (byte) 2));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.g7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new a09(profileActivity2, (byte) 1));
                                                    profileActivity2.s4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232130, wi6.M0(2131746212, null), new ed6(this, (byte) 12), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231906, wi6.M0(2131746238, null), new ed6(this, (byte) 14), false);
                    } else if (i == this.V2) {
                        K.b(2131232130, wi6.M0(2131746317, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.g7;
                                        profileActivity.showDialog((ry0) dk.l(profileActivity.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), userFull2.birthday, new w85(profileActivity, userFull2, (byte) 25), new ed6(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = wi6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = wi6.M0(2131753704, null);
                                        alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = wi6.M0(2131746274, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = wi6.M0(2131746275, null);
                                        alertDialog$Builder2.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232122, wi6.M0(2131745913, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.g7;
                                        profileActivity.showDialog((ry0) dk.l(profileActivity.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), userFull2.birthday, new w85(profileActivity, userFull2, (byte) 25), new ed6(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = wi6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M03;
                                        deVar.U = wi6.M0(2131753704, null);
                                        alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = wi6.M0(2131746274, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = wi6.M0(2131746275, null);
                                        alertDialog$Builder2.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && bf2.K(M03, false) != null) {
                            K.b(2131232117, wi6.M0(2131746273, null), new vk8(this, M03, (byte) 27), false);
                        }
                        K.b(2131232130, wi6.M0(2131746276, null), new ed6(this, (byte) 8), false);
                        K.b(2131232122, wi6.M0(2131745913, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.g7;
                                        profileActivity.showDialog((ry0) dk.l(profileActivity.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), userFull2.birthday, new w85(profileActivity, userFull2, (byte) 25), new ed6(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = wi6.M0(2131753703, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = wi6.M0(2131753704, null);
                                        alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.g7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = wi6.M0(2131746274, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M04;
                                        deVar2.U = wi6.M0(2131746275, null);
                                        alertDialog$Builder2.j(wi6.M0(2131745913, null), new vd() {
                                            @Override
                                            public final void u(de deVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.g7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new a09(profileActivity2, (byte) 0));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.g7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().l2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new a09(profileActivity2, (byte) 3));
                                                        profileActivity2.m4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                        profileActivity.showDialog(deVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232130, wi6.M0(2131746269, null), new ed6(this, (byte) 13), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void X2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, nt1 nt1Var) {
        gu5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            s11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        yv8 yv8Var = new yv8(this, this.currentAccount, user, null, null, this.A0);
        nt1Var.getLocationOnScreen(new int[2]);
        yv8Var.m2 = nt1Var.j0;
        yv8Var.n2 = nt1Var.k0;
        yv8Var.q2 = nt1Var.getScaleX();
        yv8Var.o2 = nt1Var.getLeft();
        yv8Var.p2 = nt1Var.getTop();
        yv8Var.r2 = nt1Var;
        Drawable rightDrawable = nt1Var.getRightDrawable();
        om omVar = this.G;
        if (rightDrawable == omVar && omVar != null) {
            Drawable drawable = omVar.f[0];
            if (drawable instanceof qm) {
                yv8Var.q2 *= 0.98f;
                TLRPC.Document document = ((qm) drawable).e;
                if (document != null) {
                    mf0 mf0Var = new mf0(getParentActivity());
                    tsb d = os3.d(document.thumbs, p0c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = gu5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && fc7.Q2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = gu5.b(document);
                        str = "160_160";
                    }
                    gu5 gu5Var = b;
                    String str2 = str;
                    mf0Var.setLayerNum(7);
                    mf0Var.setRoundRadius(bm.M(4.0f));
                    mf0Var.k(gu5Var, str2, gu5.c(y, document), "140_140", d, document);
                    if (((qm) this.G.f[0]).c()) {
                        mf0Var.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.p6, this.A0), PorterDuff.Mode.SRC_IN));
                        yv8Var.t2 = fc7.m1(document);
                    } else {
                        yv8Var.t2 = fc7.m1(document);
                    }
                    yv8Var.s2 = mf0Var;
                    yv8Var.v2 = true;
                }
            }
        }
        showDialog(yv8Var);
    }

    public final void X3() {
        boolean z;
        in5 in5Var = this.O6;
        if (in5Var != null) {
            float f = 0.0f;
            in5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-in5Var.getPaddingLeft()));
            float W1 = bm.W1(this.m2, this.n2);
            in5 in5Var2 = this.O6;
            in5Var2.setTranslationY(((this.f.getY() + (-in5Var2.getPaddingBottom())) - bm.M(24.0f)) + bm.Y1(W1, bm.M(6.0f), -bm.M(12.0f)));
            this.O6.i(fp2.f(W1, this.P6, 1342177280));
            if (this.Q1 >= bm.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.Q6;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.O6.animate();
            this.Q6 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            vu8.u(animate.alpha(f), a73.g, 200L);
        }
    }

    public final boolean Y1() {
        cj9 cj9Var;
        View view;
        if ((this.J0 || (!bm.S1() && !this.o2)) && this.f0.getImageReceiver().D() && !bm.E1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                cj9Var = null;
                if (i < this.a.getChildCount()) {
                    if (RecyclerView.U(this.a.getChildAt(i)) == 0) {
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
                q09 q09Var = this.a;
                View I = q09Var.I(view);
                if (I != null) {
                    cj9Var = q09Var.W(I);
                }
                if (cj9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(cj9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), a73.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Y2(boolean z) {
        boolean z2;
        boolean c0 = bf2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        dk.r(this, false, chat, null, false, z2, z, !c0, new oz8(this, (byte) 11));
    }

    public final void Y3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231874);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231875);
            drawable.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.z8, this.A0), PorterDuff.Mode.SRC_IN));
            this.d7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232183);
            drawable2.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new lf8(drawable, drawable2, bm.M(1.0f), -bm.M(1.0f)));
        }
    }

    public final void Z1() {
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

    public final void Z3() {
        a4(this.s6);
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
        tr5 tr5Var;
        if (this.J1 != 0 && (tr5Var = this.parentLayout) != null && tr5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof zv1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final boolean a3() {
        if (getMessagesController().Q1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void a4(float f) {
        int U0;
        fk7 fk7Var = this.t6;
        if (fk7Var != null) {
            U0 = fp2.f(0.25f, fk7Var.m(p0c.I.o()), -1);
        } else {
            U0 = bm.U0(this.a6, 1.0f, p0c.u0(p0c.ii, this.A0), p0c.u0(p0c.xj, this.A0));
        }
        int f2 = fp2.f(f, U0, -1);
        int i = p0c.xj;
        int f3 = fp2.f(Math.max(this.a6, this.J5), f2, p0c.u0(i, this.A0));
        om omVar = this.G;
        if (omVar != null) {
            omVar.k(Integer.valueOf(f3));
        }
        om omVar2 = this.H;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(fp2.f(this.a6, fp2.f(f, U0, -1711276033), p0c.u0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.s6 = f;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.E6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.di));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.b8));
        hashSet.add(Integer.valueOf(p0c.ki));
        hashSet.add(Integer.valueOf(p0c.ei));
        hashSet.add(Integer.valueOf(p0c.ad));
        hashSet.add(Integer.valueOf(p0c.Z7));
    }

    public final void b2() {
        if (this.a == null) {
            return;
        }
        float i = xr1.i(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = i;
        if (this.G1) {
            i = bm.V1(this.q6, i, this.T1);
            this.a2 = i;
        }
        this.Y.setTranslationX(i);
    }

    public final void b3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float W1;
        mf0 currentItemView;
        float f4;
        float W12;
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
        nt1 nt1Var;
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
        float I1 = I1();
        f4();
        q09 q09Var = this.a;
        if (q09Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) q09Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        y4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            q09 q09Var2 = this.a;
            if (this.Q1 > j2() && this.Q1 < (c2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            q09Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.o6 && this.G1) {
            H1();
            return;
        }
        int j2 = j2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (bf2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            y4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (nu9.v(I1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - bm.M(21.0f));
            if (!this.G1) {
                i59 i59Var = this.u0;
                if (i59Var != null) {
                    f12 = -bm.M(29.0f);
                    hw7 hw7Var = i59Var.n;
                    if (hw7Var != null && hw7Var.c) {
                        f12 = hw7Var.e.centerY();
                    }
                } else {
                    f12 = -bm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = bm.m;
                } else {
                    i6 = 0;
                }
                this.b2 = bm.V1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - bm.M(21.0f)), I1);
            } else {
                this.b2 = translationY;
            }
            if (this.G1) {
                f = this.S1;
            } else {
                f = this.Q1;
            }
            float f13 = j2;
            if (f <= f13 && !this.q2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float d = j47.d(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - k2(), 1.0f, 0.0f);
                this.i2 = d;
                f3 = 18.0f;
                this.c2 = (bm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, d * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                c19 c19Var = this.v0;
                if (c19Var != null) {
                    c19Var.invalidate();
                }
                e59 e59Var = this.w0;
                if (e59Var != null) {
                    e59Var.invalidate();
                }
                float min = Math.min(bm.O(2000.0f), Math.max(bm.O(1100.0f), Math.abs(this.j2))) / bm.O(1100.0f);
                c2();
                boolean z3 = this.p2;
                int i8 = xw7.z4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean B2 = B2();
                            kxa kxaVar = this.T0;
                            if (!B2) {
                                kxaVar.S(21);
                            } else {
                                kxaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        kxa kxaVar2 = this.U0;
                        if (kxaVar2 != null) {
                            kxaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        xw7.e().k(i8, Boolean.TRUE);
                        k4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = bm.W1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        c19 c19Var2 = this.v0;
                        if (c19Var2 != null && !c19Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new sb4((byte) 1));
                            this.k2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(a73.j);
                            this.k2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.k2.addListener(new d19(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = bm.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - c2()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.k6 = this.f.getTranslationY();
                        this.l6 = this.r.getTranslationY();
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
                        this.f.setTranslationY((((f14 - c2()) - bm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(m2(bm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(n2((((f14 - c2()) - bm.O(10.0f)) - this.r.getBottom()) + f4));
                        X3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        xw7.e().k(i8, Boolean.TRUE);
                        k4(true);
                        kxa kxaVar3 = this.T0;
                        if (kxaVar3 != null) {
                            kxaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        kxa kxaVar4 = this.U0;
                        if (kxaVar4 != null) {
                            kxaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().u0(false);
                        fArr[0] = bm.W1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(a73.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(p0c.u0(p0c.U6, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof vqc;
                            z09 z09Var = this.f0;
                            if (z5) {
                                z09Var.b0 = false;
                            } else {
                                z09Var.b0 = true;
                                z09Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.k2.addListener(new d19(this, (byte) 5));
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
                    b2();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        u3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(m2(this.g2, this.J6));
                        this.r.setTranslationY(n2(this.h2));
                        X3();
                    }
                }
            }
            boolean z6 = this.G1;
            if (z6 && this.J1 == 2) {
                float f15 = this.q6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = bm.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (bm.p * 21.0f));
                this.f.setPivotY(nt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = bm.Y1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                c19 c19Var3 = this.v0;
                if (c19Var3 != null) {
                    c19Var3.setExpandProgress(1.0f);
                }
                e59 e59Var2 = this.w0;
                if (e59Var2 != null) {
                    e59Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) bm.V1(u2(), 0.0f, this.T1));
                this.Y.setTranslationX(bm.V1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(bm.V1((float) Math.ceil(translationY2), 0.0f, this.T1));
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
                z09 z09Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                z09Var2.I = f16;
                z09Var2.J = f17;
                z09Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.t6 != null) {
                    u0 = -1;
                } else {
                    u0 = p0c.u0(p0c.p8, this.A0);
                }
                aVar.K(fp2.f(this.T1, u0, -1), false);
                s4a s4aVar = this.L;
                if (s4aVar != null) {
                    s4aVar.b(fp2.f(this.T1, p0c.u0(p0c.b8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.t6 == null) {
                        i11 = fp2.f(this.T1, p0c.u0(p0c.ad, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                u63 u63Var = this.J;
                if (u63Var != null) {
                    u63Var.a(this.T1);
                    this.f.invalidate();
                }
                u63 u63Var2 = this.K;
                if (u63Var2 != null) {
                    u63Var2.a(this.T1);
                    this.f.invalidate();
                }
                a4(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) bm.V1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) bm.V1(bm.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                X3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = bm.Y1(I1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    i59 i59Var2 = this.u0;
                    if (i59Var2 != null) {
                        f5 = i59Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = bm.V1(f5, 96.0f, I1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - I1;
                }
                nz8 nz8Var = this.a0;
                if (nz8Var != null) {
                    if (this.G1) {
                        nz8Var.setAlpha(this.T1);
                    } else {
                        nz8Var.setAlpha(f6);
                    }
                }
                c19 c19Var4 = this.v0;
                if (c19Var4 != null) {
                    c19Var4.invalidate();
                }
                e59 e59Var3 = this.w0;
                if (e59Var3 != null) {
                    e59Var3.w = this.G1;
                    float l = Utilities.l((I1 - 0.3f) / 0.7f);
                    if (e59Var3.s != l) {
                        e59Var3.s = l;
                        e59Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = bm.V1(q2(0), 1.12f, I1);
                } else {
                    f7 = (0.12f * I1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    d19 d19Var = this.i6;
                    valueAnimator4.removeListener(d19Var);
                    this.k2.addListener(d19Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    b2();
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
                this.f2 = ho4.z(1.0f, this.T1, 0.0f, (bm.M(7.0f) * I1) + bm.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(bm.p * 11.0f)) * I1) + f18 + bm.M(24.0f);
                if (this.G1) {
                    f9 = (this.q6 - bm.M(109.0f)) + bm.M(48.0f);
                } else {
                    f9 = -bm.O(46.0f);
                }
                z29 z29Var = this.M6;
                if (z29Var != null) {
                    z29Var.setAlpha((int) (255.0f * I1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = bm.V1(q2(1), 1.0f, I1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                c3(0, I1, false);
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f19 = measuredWidth2 / f2;
                float min2 = f19 - (((Math.min(this.f.getExactWidth(), layoutParams5.width) * f7) * 0.5f) + layoutParams5.leftMargin);
                float f20 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                if (!this.w5 && this.r.getExactWidth() <= (f20 - this.r.getPaddingLeft()) - this.r.getPaddingRight()) {
                    f11 = this.r.getPaddingLeft();
                } else {
                    f11 = 0.0f;
                }
                float min3 = f19 - ((Math.min(this.r.getExactWidth(), f20) * 0.5f) + (layoutParams.leftMargin + f11));
                this.e2 = min2;
                this.g2 = min3;
                this.J6 = f11;
                if (this.G1) {
                    min2 = bm.V1(r2(f9, 0, this.f), min2, I1);
                    min3 = bm.V1(r2(f9, 1, this.r), min3, I1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(m2(min3, this.J6 * I1));
                    this.r.setTranslationY(n2(this.h2));
                    if (this.G1) {
                        b19 b19Var = this.r;
                        b19Var.setTranslationY(((1.0f - I1) * p2()) + b19Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (bm.S1()) {
                    i4 = bm.M(490.0f);
                } else {
                    i4 = bm.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - bm.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                X3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                c3(0, I1, true);
            }
        }
        d4(currentActionBarHeight);
        if (I1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void b4() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final int c2() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return bm.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void c3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.c3(int, float, boolean):void");
    }

    public final void c4() {
        if (!this.q1 && bf2.c0(this.F2)) {
            vy7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new bh2(notificationsController, -this.f1, new i09(this, (byte) 0), (byte) 6));
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.O.A0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final void clearViews() {
        this.t6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createActionBar(android.content.Context):org.telegram.ui.ActionBar.a");
    }

    @Override
    public final android.view.View createView(android.content.Context r53) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final int d2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof vqc) {
            return ((vqc) imageReceiver.s()).a.a();
        }
        return bm.p(this.f0.getImageReceiver().m());
    }

    public final void d4(float f) {
        p29 p29Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((p29Var = this.N) != null && (valueAnimator = p29Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        b39 b39Var = this.d1;
        if (b39Var != null) {
            b39Var.F.setTranslate(0.0f, this.b2 - b39Var.y);
            b39 b39Var2 = this.d1;
            RadialGradient radialGradient = b39Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(b39Var2.F);
            }
            this.d1.invalidate();
        }
        b4();
        U3();
        n4();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        n29 n29Var;
        boolean z;
        tr5 tr5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User Z1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        q09 q09Var;
        q09 q09Var2;
        lh9 lh9Var;
        if (i != xw7.J5 && i != xw7.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = pk7.w5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        r4(true);
                    }
                    if ((intValue & 1024) != 0 && (q09Var2 = this.a) != null && (lh9Var = (lh9) q09Var2.O(this.H3, false)) != null) {
                        this.d.t(lh9Var, this.H3);
                    }
                } else if (this.f1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            m4(true, false);
                        } else {
                            p4(true);
                        }
                        r4(true);
                    }
                    if (objArr3 != null && (q09Var = this.a) != null) {
                        int childCount = q09Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof wnc) {
                                ((wnc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == xw7.i1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    p4(true);
                    r4(false);
                }
            } else if (i != xw7.N && i != xw7.d1) {
                if (i == xw7.c0) {
                    if (this.j1) {
                        bm.g3(new d09(this, objArr, (byte) 1));
                    }
                } else if (i == xw7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        m4(false, false);
                        b64 b64Var = this.Y1;
                        if (b64Var != null) {
                            b64Var.i();
                        }
                    }
                } else if (i == xw7.i0) {
                    boolean z5 = this.k1;
                    if (getMessagesController().z0.indexOfKey(this.e1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.k1 = z2;
                    if (z5 != z2) {
                        Q1(true);
                        m4(false, false);
                    }
                } else if (i == xw7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && bf2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = pk7.u1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            o09 o09Var = this.O;
                            if (o09Var != null) {
                                o09Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Q1(false);
                                }
                            }
                            c19 c19Var = this.v0;
                            if (c19Var != null && (chatFull3 = this.v2) != null) {
                                c19Var.setStories(chatFull3.stories);
                            }
                            e59 e59Var = this.w0;
                            if (e59Var != null) {
                                e59Var.c();
                            }
                            z09 z09Var = this.f0;
                            if (z09Var != null) {
                                z09Var.setHasStories(a3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = l21.a;
                                z3 = (getMessagesController().Q3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                nz8 nz8Var = this.a0;
                                if (nz8Var != null) {
                                    nz8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == xw7.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.e1 != 0 && (Z1 = getMessagesController().Z1(Long.valueOf(this.e1))) != null && chatFull6.id == Z1.linked_community_id) {
                        m4(true, false);
                    }
                    TLRPC.Chat chat3 = this.F2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        m4(true, false);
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
                                getMediaDataController().g0(0, this.classGuid, this.m1, this.g1, true);
                            }
                        }
                        Z1();
                        a19 a19Var = this.o0;
                        if (a19Var != null && !this.q1) {
                            a19Var.setChatInfo(this.v2);
                        }
                        m4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            Q1(true);
                        }
                        b64 b64Var2 = this.Y1;
                        if (b64Var2 != null) {
                            b64Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            f2(true);
                        }
                        V3();
                        x4();
                        c19 c19Var2 = this.v0;
                        if (c19Var2 != null && (chatFull = this.v2) != null) {
                            c19Var2.setStories(chatFull.stories);
                        }
                        e59 e59Var2 = this.w0;
                        if (e59Var2 != null) {
                            e59Var2.c();
                        }
                        z09 z09Var2 = this.f0;
                        if (z09Var2 != null) {
                            z09Var2.setHasStories(a3());
                        }
                        o09 o09Var2 = this.O;
                        if (o09Var2 != null) {
                            o09Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == xw7.s) {
                    removeSelfFromStack(true);
                } else if (i == xw7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (tr5Var = this.parentLayout) != null && tr5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == xw7.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        m4(false, false);
                    }
                } else if (i == xw7.G0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        a7b a7bVar = this.T;
                        if (a7bVar != null) {
                            a7bVar.set(userFull.stars_rating);
                        }
                        c19 c19Var3 = this.v0;
                        if (c19Var3 != null) {
                            c19Var3.setStories(this.w2.stories);
                        }
                        e59 e59Var3 = this.w0;
                        if (e59Var3 != null) {
                            e59Var3.c();
                        }
                        z09 z09Var3 = this.f0;
                        if (z09Var3 != null) {
                            z09Var3.setHasStories(a3());
                        }
                        o09 o09Var3 = this.O;
                        if (o09Var3 != null) {
                            o09Var3.setUserInfo(this.w2);
                        }
                        if (this.r0 != null) {
                            if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                                this.d.g(this.X2);
                            }
                            if (this.s1) {
                                m4(false, false);
                            }
                        } else {
                            if (!this.G1 && !this.L0) {
                                Q1(true);
                            } else {
                                this.I1 = true;
                            }
                            m4(false, false);
                            o09 o09Var4 = this.O;
                            if (o09Var4 != null) {
                                o09Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                V();
                                cua cuaVar = this.R;
                                if (cuaVar == null || cuaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    b3(true);
                                }
                            }
                        }
                        V3();
                        x4();
                        if (this.x2 == null && !E2()) {
                            m39 m39Var = new m39(this.currentAccount);
                            this.x2 = m39Var;
                            ed6 ed6Var = new ed6(this, (byte) 19);
                            if (m39Var.c) {
                                ed6Var.run();
                            } else {
                                m39Var.h.add(ed6Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!E2()) {
                            d39 d39Var = this.z2;
                            d39 c = d39.c(this.currentAccount, this.w2, d39Var);
                            this.z2 = c;
                            if (c != d39Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                ed6 ed6Var2 = new ed6(this, (byte) 20);
                                if (c.b) {
                                    ed6Var2.run();
                                } else {
                                    c.h.add(ed6Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean z22 = z2();
                            kxa kxaVar = this.T0;
                            if (z22) {
                                kxaVar.S(44);
                            } else {
                                kxaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != xw7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                fc7 fc7Var = (fc7) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = fc7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (n29Var = this.d) != null) {
                                        n29Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == xw7.q4) {
                        q09 q09Var3 = this.a;
                        if (q09Var3 != null) {
                            q09Var3.n1();
                        }
                    } else if (i == xw7.F4) {
                        m4(false, false);
                    } else if (i == xw7.u1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        s4();
                        n29 n29Var2 = this.d;
                        if (n29Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                n29Var2.f();
                            }
                        }
                    } else if (i == xw7.y5) {
                        if (this.q1) {
                            r4(false);
                        }
                    } else if (i == xw7.F1) {
                        y29 y29Var = this.e;
                        if (y29Var != null) {
                            y29Var.c = y29.I(this);
                            this.e.w.clear();
                            this.e.K();
                            y29 y29Var2 = this.e;
                            y29Var2.J(y29Var2.E);
                        }
                    } else if (i == xw7.e0) {
                        r4(false);
                    } else if (i != xw7.D5 && i != xw7.N5) {
                        if (i == xw7.o3) {
                            kxa kxaVar2 = this.T0;
                            if (kxaVar2 != null) {
                                TL_account.RequirementToContact Q2 = getMessagesController().Q2(this.e1);
                                if (Q2 != null && !(Q2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                kxaVar2.Q(20, z3);
                            }
                            Y3();
                        } else if (i == xw7.n5) {
                            Y3();
                        } else if (i == xw7.E3) {
                            m4(false, false);
                        } else if (i == xw7.I3) {
                            m4(false, false);
                        } else if (i == xw7.J3) {
                            m4(false, false);
                        } else if (i == xw7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                tr5 tr5Var2 = this.parentLayout;
                                if (tr5Var2 != null && tr5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == xw7.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                s4();
                                V();
                                n29 n29Var3 = this.d;
                                if (n29Var3 != null) {
                                    n29Var3.f();
                                }
                            }
                        } else if (i == xw7.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !E2()) {
                                if (this.N4 < 0) {
                                    s4();
                                    V();
                                    n29 n29Var4 = this.d;
                                    if (n29Var4 != null) {
                                        n29Var4.f();
                                    }
                                    bm.g3(new ed6(this, (byte) 21));
                                    return;
                                }
                                o09 o09Var5 = this.O;
                                if (o09Var5 != null) {
                                    o09Var5.S1(true);
                                }
                            }
                        } else if (i == xw7.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull a2 = getMessagesController().a2(this.e1);
                                if (a2 != null) {
                                    this.w2 = a2;
                                }
                                s4();
                                V();
                                q09 q09Var4 = this.a;
                                if (q09Var4 != null && q09Var4.g0()) {
                                    this.a.post(new ed6(this, (byte) 22));
                                    return;
                                }
                                n29 n29Var5 = this.d;
                                if (n29Var5 != null) {
                                    n29Var5.f();
                                }
                            }
                        } else if (i == xw7.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                kp6 kp6Var = this.C1;
                                if (kp6Var != null && (chatParticipant = (TLRPC.ChatParticipant) kp6Var.f(longValue5)) != null) {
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
                                        bm.Z3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        z09 z09Var4 = this.f0;
                        if (z09Var4 != null) {
                            z09Var4.setHasStories(a3());
                            this.f0.setRoundRadiusForExpand((int) bm.V1(u2(), 0.0f, this.l2));
                        }
                        c19 c19Var4 = this.v0;
                        if (c19Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                c19Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                c19Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Q1(true);
            }
        } else if (bf2.R(pk7.u1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().Q1().j(a(), new hn0((byte) 21), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        vu5 vu5Var = this.r0;
        if (vu5Var != null && vu5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        vu5 vu5Var = this.r0;
        if ((vu5Var == null || dialog != vu5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final bi9 e() {
        return this.a;
    }

    public final om e2(long j) {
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
        Z3();
        return this.H;
    }

    public final void e3(boolean z) {
        boolean z2;
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e1));
        if (Z1 != null) {
            if (this.s2 && !pk7.L2(Z1)) {
                if (this.k1 && !z) {
                    getMessagesController().w5(new ed6(this, (byte) 26), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dk.r(this, false, chat, Z1, z2, true, false, true, new k09(this, Z1));
            } else if (this.k1) {
                getMessagesController().w5(null, this.e1);
                if (j41.a(this)) {
                    j41.d(this, false).j();
                }
            } else if (this.l1) {
                dk.g0(this, this.e1, Z1, null, this.E2, false, null, new jg1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = wi6.M0(2131753678, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.W2(wi6.a0("AreYouSureBlockContact2", null, 2131754104, yx2.m(0, Z1.first_name, Z1.last_name)));
                alertDialog$Builder.j(wi6.M0(2131753679, null), new oz8(this, (byte) 10));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, this.A0);
                }
            }
        }
    }

    public final void e4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        i59 i59Var = this.u0;
        float f = 1.0f;
        if (z) {
            i59Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            i59 i59Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            i59Var2.setVisibility(i);
        } else {
            i59Var.setHideProgress(this.d2);
        }
        c19 c19Var = this.v0;
        if (c19Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = bm.V1(1.0f, 0.0f, bm.B1(f2, 0.0f, 0.5f));
            }
            c19Var.setAlpha(f);
        }
        g4();
    }

    @Override
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final void f2(boolean z) {
        kp6 kp6Var;
        final int i;
        if (!this.B1 && (kp6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (kp6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
            tLMethod_channels_getParticipants.channel = getMessagesController().h1(this.f1);
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            if (!z) {
                i2 = this.C1.m();
            }
            tLMethod_channels_getParticipants.offset = i2;
            tLMethod_channels_getParticipants.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.g7;
                    bm.h3(new sz8(ProfileActivity.this, tL_error, tLObject, tLMethod_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void f3(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e1));
            if (Z1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                syc.m(Z1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            ze2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    b36.z0(getParentActivity(), -chat.id, accountInstance, new ve8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            syc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void f4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float I1 = 1.0f - ((1.0f - I1()) * this.simpleActionBar.getActionModeFactor());
            k9a k9aVar = this.Z;
            if (k9aVar != null && this.R1 != I1) {
                this.R1 = I1;
                k9aVar.invalidate();
            }
        }
    }

    @Override
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        TLRPC.Chat chat;
        boolean z10;
        String str;
        boolean z11;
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
                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(chatParticipant.user_id));
                if (Z1 != null) {
                    long j = chatParticipant.user_id;
                    this.B2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (bf2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str2 = channelParticipant.rank;
                        boolean z15 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z15 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        z4 = z3;
                        getMessagesController().Z1(Long.valueOf(chatParticipant.user_id));
                        z8 = bf2.w(4, this.F2);
                        if (bf2.w(25, this.F2) && (!z6 || ((!z15 && channelParticipant.can_edit) || z4))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z15 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z8 = false;
                            z9 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && bf2.h(this.F2)) {
                            z9 = true;
                        }
                        if (bf2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z15) || channelParticipant.can_edit)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        chat = this.F2;
                        z5 = true;
                        if (chat.gigagroup) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        str = str2;
                        z11 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                        z12 = z15;
                    } else {
                        z4 = z3;
                        z5 = true;
                        String str3 = chatParticipant.rank;
                        boolean z16 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        if (!z16 && !(chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        boolean z17 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        TLRPC.Chat chat2 = this.F2;
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!bf2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z8 = chat3.creator;
                        if ((bf2.w(25, chat3) && (!z6 || ((!z17 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && bf2.h(this.F2))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        chat = this.F2;
                        z10 = chat.creator;
                        str = str3;
                        z11 = z16;
                        z12 = z17;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!bf2.h(chat) && (!z6 || !bf2.w(25, this.F2))) {
                            z8 = false;
                            z10 = false;
                            z13 = false;
                        } else {
                            z8 = false;
                            z10 = false;
                            z13 = false;
                            z9 = z5;
                        }
                    } else {
                        z13 = z7;
                    }
                    if (!z8 && !z9 && !z10 && !z13) {
                        z14 = false;
                    } else {
                        z14 = z5;
                    }
                    if (!z2 && z14) {
                        TLRPC.ChannelParticipant channelParticipant2 = channelParticipant;
                        pz8 pz8Var = new pz8(this, channelParticipant2, Z1, chatParticipant, z11, str);
                        String str4 = str;
                        boolean z18 = z11;
                        if (view.getParent() instanceof bi9) {
                            drawable = ((bi9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        g16 K = g16.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232127, wi6.M0(2131745185, null), new qz8(this, Z1, (byte) 0), !z4);
                        if (!z4 && (z8 || z9 || z10 || z13)) {
                            K.k();
                        }
                        if (!z6 && TextUtils.isEmpty(str4)) {
                            i = 2131231912;
                        } else {
                            i = 2131231910;
                        }
                        int i4 = i;
                        if (z6) {
                            i2 = 2131751258;
                        } else if (TextUtils.isEmpty(str4)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751231;
                        }
                        K.l(i4, wi6.M0(i2, null), new w57(this, Z1, str4, z6, z12), z9);
                        if (z18) {
                            i3 = 2131751260;
                        } else {
                            i3 = 2131745131;
                        }
                        K.l(2131232063, wi6.M0(i3, null), new zm8(pz8Var, (byte) 18), z8);
                        K.l(2131232290, wi6.M0(2131752515, null), new ht7(this, channelParticipant2, chatParticipant, Z1, pz8Var, (byte) 11), z10);
                        K.m(2131232342, new vk8(this, chatParticipant, (byte) 25), wi6.M0(2131748727, null), z13, true);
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

    public final om g2(TLRPC.EmojiStatus emojiStatus, boolean z) {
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
                this.G.g(o2(), z);
                this.G.m(false, z);
            } else {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(o2(), z);
                this.G.m(false, z);
            } else {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            }
        } else {
            this.G.g(o2(), z);
            this.G.m(false, z);
        }
        Z3();
        return this.G;
    }

    public final void g3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && moc.c(userFull)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                o40.w(wi6.a0(null, null, 2131743219, qi3.s(a())), j41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            kn5.h.a();
        }
        showDialog(new a45(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void g4() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int c2 = c2();
            if (c2 > 0) {
                a = u7f.a(1.0f - (this.Q1 / c2), 0.0f, 1.0f);
            } else {
                a = u7f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.J5;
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
            this.J5 = f;
            nt1 nt1Var = this.f;
            if (nt1Var != null) {
                nt1Var.setTextColor(this.M5);
            }
            b19 b19Var = this.r;
            if (b19Var != null) {
                b19Var.setTextColor(this.N5);
            }
            Z3();
            if (z3) {
                xw7.e().k(xw7.z4, Boolean.TRUE);
            }
            b39 b39Var = this.d1;
            if (b39Var != null) {
                b39Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        j4();
        i4();
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final im0 getItemOptionsGlassColors() {
        return this.I5;
    }

    @Override
    public final k0c getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        b20 b20Var = new b20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        o09 o09Var = this.O;
        if (o09Var != null) {
            arrayList.addAll(o09Var.getThemeDescriptions());
        }
        arrayList.add(new t1c(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        arrayList.add(new t1c(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (s1c) null, p0c.X7));
        arrayList.add(new t1c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.fi));
        arrayList.add(new t1c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.gi));
        arrayList.add(new t1c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hi));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.r6));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.i6));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.o6));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.p6));
        arrayList.add(new t1c(this.a, 0, new Class[]{ona.class}, new String[]{"detailTextView"}, (Drawable[]) null, (s1c) null, p0c.t6));
        int i = p0c.Bi;
        arrayList.add(new t1c(this.a, 0, new Class[]{ona.class}, new String[]{"yesButton"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.xi;
        arrayList.add(new t1c(this.a, 131072, new Class[]{ona.class}, new String[]{"yesButton"}, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.zi;
        arrayList.add(new t1c(this.a, 196608, new Class[]{ona.class}, new String[]{"yesButton"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.a, 0, new Class[]{ona.class}, new String[]{"noButton"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, 131072, new Class[]{ona.class}, new String[]{"noButton"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.a, 196608, new Class[]{ona.class}, new String[]{"noButton"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.a, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.a, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.a, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, p0c.h6));
        boolean z = this.b6;
        nt1 nt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new t1c(nt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (s1c) null, p0c.xj));
            arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (s1c) null, p0c.X5));
            return arrayList;
        }
        arrayList.add(new t1c(nt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (s1c) null, p0c.ji));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (s1c) null, p0c.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return p0c.u0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        k0c k0cVar = this.A0;
        if (k0cVar != null) {
            drawable = k0cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final void h2(float[] fArr) {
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

    public final void h3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new kz6(this, z, zArr, (byte) 15), new ug(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        xw7.e().k(xw7.Q4, new Object[0]);
    }

    public final void h4() {
        int i;
        o09 o09Var = this.O;
        if (o09Var != null && this.f6 != 0) {
            int i2 = 0;
            if (o09Var.isAttachedToWindow()) {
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
            int i3 = this.f6 + i2;
            H3(i3, this.K5);
            H3(i3, this.d6);
        }
    }

    public final int i2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void i3(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.i3(android.view.View, float, float, boolean):void");
    }

    public final void i4() {
        boolean z;
        float f;
        if (this.K5 != null && this.d6 != null) {
            o09 o09Var = this.O;
            int i = 0;
            if (o09Var != null && o09Var.getParent() == this.a && this.O.isAttachedToWindow()) {
                z = true;
            } else {
                z = false;
            }
            float max = Math.max(Math.min(this.J5, this.V5), this.a6);
            View view = this.K5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.K5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.d6;
            if (!z) {
                max = 0.0f;
            }
            view2.setAlpha(max);
            if (z) {
                this.d6.setTranslationY(-(this.O.getY() + this.a.getY()));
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
                u0 = p0c.u0(p0c.q8, this.A0);
            } else if (!this.b6 && this.J5 <= 0.5f) {
                fk7 fk7Var = this.t6;
                if (fk7Var != null) {
                    u0 = fk7Var.d(p0c.I.o());
                } else {
                    u0 = p0c.u0(p0c.m8, this.A0);
                }
            } else {
                u0 = p0c.u0(p0c.X5, this.A0);
            }
            if (fp2.h(u0) > 0.699999988079071d) {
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
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final int j2() {
        return c2() + k2();
    }

    public final void j3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e1));
                if (Z1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, moc.p(Z1));
                    } else {
                        str = String.format("https://" + getMessagesController().P2 + "/%s", moc.p(Z1));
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
            startActivityForResult(Intent.createChooser(intent, wi6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void j4() {
        if (this.simpleActionBar != null && this.P5 != null) {
            j39 j39Var = this.S5;
            if (j39Var != null) {
                float l2 = l2();
                if (j39Var.m != l2) {
                    j39Var.m = l2;
                    j39Var.b();
                }
            }
            int f = fp2.f(l2(), this.L5, p0c.u0(p0c.A6, this.A0));
            if (this.O5 != f) {
                this.O5 = f;
                this.simpleActionBar.b0(f, false);
            }
            int j = this.Q5.j();
            if (this.U5 != j) {
                this.U5 = j;
                this.simpleActionBar.f0();
            }
        }
    }

    public final int k2() {
        if (c2() == 0) {
            return bm.M(168.0f);
        }
        return bm.M(152.0f);
    }

    public final void k3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new sa9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (moc.c(this.w2)) {
                o40.w(wi6.a0(null, null, 2131743219, qi3.s(this.e1)), j41.b0(this), 2131624012, 36);
            } else {
                showDialog(new a45(getParentActivity(), this.currentAccount, this.e1, null, null));
            }
        }
    }

    public final void k4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        o09 o09Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.b6 && ((o09Var = this.O) == null || !o09Var.u0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            kxa kxaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            I3(kxaVar, z3, z);
            kxa kxaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            I3(kxaVar2, z4, z);
            kxa kxaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            I3(kxaVar3, z5, z);
            o09 o09Var2 = this.O;
            if (o09Var2 != null && o09Var2.h != null && o09Var2.h0(o09Var2.getClosestTab()) && !this.O.u0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            kxa kxaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            I3(kxaVar4, z2, z7);
            o09 o09Var3 = this.O;
            if (o09Var3 != null) {
                boolean z10 = this.b6;
                if (z && !z6) {
                    z8 = true;
                }
                if (o09Var3.c2 != z10) {
                    o09Var3.c2 = z10;
                    o09Var3.B(z, z8);
                }
            }
        }
    }

    public final float l2() {
        return Math.max(this.J5, this.a6);
    }

    public final void l3() {
        boolean z;
        cd9 cd9Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(znc.h(this.currentAccount).e()));
                if (Z1 == null) {
                    Z1 = znc.h(this.currentAccount).f();
                }
                if (Z1 != null) {
                    vu5 vu5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vu5Var.n(z, new ed6(this, (byte) 25), new qk8(this, (byte) 3), 0);
                    this.V.I(0);
                    this.V.L(43);
                    this.W.I(0);
                    this.W.L(43);
                    nz8 nz8Var = this.a0;
                    if (nz8Var != null) {
                        kz8 i = nz8.i(14, nz8Var.a);
                        if (i != null && (cd9Var = i.k) != null) {
                            cd9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    gxb gxbVar = this.N2;
                    if (gxbVar != null) {
                        gxbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            o3();
            return;
        }
        p3();
    }

    public final void l4() {
        TLRPC.User Z1;
        boolean z;
        int i;
        int i2;
        if (this.s1 && this.X0 != null && this.W0 != null && (Z1 = getMessagesController().Z1(Long.valueOf(this.e1))) != null) {
            int i3 = 0;
            if (moc.p(Z1) != null) {
                z = true;
            } else {
                z = false;
            }
            c8 c8Var = this.X0;
            if (z) {
                i = 2131231921;
            } else {
                i = 2131231922;
            }
            c8Var.setIcon(i);
            c8 c8Var2 = this.X0;
            if (z) {
                i2 = 2131746212;
            } else {
                i2 = 2131746211;
            }
            c8Var2.setText(wi6.M0(i2, null));
            c8 c8Var3 = this.W0;
            if (moc.p(Z1) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final float m2(float f, float f2) {
        float f3;
        float f4;
        this.I6 = f;
        this.K6 = f2;
        byte b = this.J1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.T1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.l2;
        }
        float l = Utilities.l(f3);
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            f4 = a7bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (t2() + this.v5) * l) + ho4.z(1.0f, l, f2 * f4, f);
    }

    public final void m3() {
        Bundle j = xu2.j("addToGroup", true);
        j.putLong("chatId", this.F2.id);
        pj5 pj5Var = new pj5(j);
        TLRPC.ChatFull chatFull = this.v2;
        pj5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            kp6 kp6Var = new kp6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                kp6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            pj5Var.K = kp6Var;
        }
        pj5Var.y = new oz8(this, (byte) 9);
        presentFragment(pj5Var);
    }

    public final void m4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                p4(false);
            }
            s4();
        } else if (!z2 && this.a.isInLayout()) {
            q09 q09Var = this.a;
            if (!q09Var.H) {
                return;
            }
            q09Var.post(new n68((byte) 3, this, z));
        } else {
            z19 z19Var = new z19(this);
            z19Var.a = this.O2;
            z19Var.e(z19Var.b);
            ArrayList arrayList = z19Var.d;
            arrayList.clear();
            ArrayList arrayList2 = z19Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            z19Var.f = this.x4;
            z19Var.g = this.y4;
            if (z) {
                p4(false);
            }
            w3();
            s4();
            z19Var.e(z19Var.c);
            try {
                kw7.a(z19Var, true).c(this.d);
            } catch (Exception e) {
                zf4.g(e, true);
                this.d.f();
            }
            int i = this.x6;
            if (i >= 0) {
                this.c.g1(i, this.y6 - this.a.getPaddingTop());
            }
            bm.Z3(this.a);
        }
    }

    public final float n2(float f) {
        float f2;
        this.L6 = f;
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
        return ho4.z(1.0f, l, f3, f);
    }

    public final void n3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.n3(boolean):void");
    }

    public final void n4() {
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
                this.c0.f(bm.M(74.0f) + this.a.getMeasuredWidth(), c2() - bm.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + bm.M(74.0f);
            float min = Math.min(c2(), M - f);
            this.c0.f(M - min, min - bm.M(74.0f));
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.J1 == 0) {
            return true;
        }
        return false;
    }

    public final u63 o2() {
        u63 u63Var = this.K;
        if (u63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232321).mutate();
            this.E = mutate;
            mutate.setColorFilter(p0c.u0(p0c.ii, this.A0), PorterDuff.Mode.MULTIPLY);
            u63 u63Var2 = new u63(this.E, getParentActivity().getDrawable(2131232324).mutate());
            this.K = u63Var2;
            return u63Var2;
        }
        return u63Var;
    }

    public final void o3() {
        TLRPC.User Z1;
        if (this.e1 != 0 && !a2() && (Z1 = getMessagesController().Z1(Long.valueOf(this.e1))) != null && !(Z1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.e1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!bm.S1() && z) {
                    xw7 notificationCenter = getNotificationCenter();
                    int i = xw7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                zv1 zv1Var = new zv1(bundle);
                uz6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.q1();
                zv1Var.fa = document;
                zv1Var.ga = false;
                presentFragment(zv1Var, z);
                if (bm.S1() && !this.J0) {
                    finishFragment();
                }
            }
        }
    }

    public final void o4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.o4(boolean):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        o09 o09Var;
        hsa hsaVar;
        if (super.onBackPressed(z)) {
            o09 o09Var2 = this.O;
            if (o09Var2 != null && (hsaVar = o09Var2.w0) != null && hsaVar.p0) {
                if (z) {
                    S3();
                    return false;
                }
            } else if (o09Var2 != null && o09Var2.u0()) {
                if (z) {
                    if (this.O.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                            String M0 = wi6.M0(2131745868, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131745869, null);
                            alertDialog$Builder.j(wi6.M0(2131751362, null), new oz8(this, (byte) 6));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, this.A0);
                                return false;
                            }
                        }
                    } else {
                        this.O.J();
                        return false;
                    }
                }
            } else if (this.N4 != -1 && (o09Var = this.O) != null && o09Var.o1) {
                if (z) {
                    o09Var.E(true);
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
        this.B6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        A4();
        this.B6 = true;
        S1();
        if (this.J0 && !this.s5 && (view = this.fragmentView) != null) {
            this.s5 = true;
            this.Y4 = true;
            view.requestLayout();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.onConfigurationChanged(configuration);
        }
        A2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - j2());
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
        q09 q09Var = this.a;
        if (q09Var != null) {
            q09Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.R0();
        }
        cua cuaVar = this.R;
        if (cuaVar != null) {
            cuaVar.b(this);
        }
        cua cuaVar2 = this.R;
        if (cuaVar2 != null) {
            cuaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.s);
        getNotificationCenter().n(this, xw7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, xw7.y5);
        getNotificationCenter().n(this, xw7.F1);
        getNotificationCenter().n(this, xw7.e0);
        getNotificationCenter().n(this, xw7.D5);
        getNotificationCenter().n(this, xw7.N5);
        getNotificationCenter().n(this, xw7.o3);
        getNotificationCenter().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.E3);
        getNotificationCenter().n(this, xw7.I3);
        getNotificationCenter().n(this, xw7.J3);
        getNotificationCenter().n(this, xw7.A1);
        getNotificationCenter().n(this, xw7.l3);
        getNotificationCenter().n(this, xw7.M3);
        getNotificationCenter().n(this, xw7.c4);
        getNotificationCenter().n(this, xw7.d4);
        xw7.e().n(this, xw7.q4);
        a19 a19Var = this.o0;
        if (a19Var != null) {
            a19Var.K();
        }
        p39 p39Var = this.n0;
        if (p39Var != null) {
            p39Var.c();
        }
        this.j6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, xw7.u1);
            getNotificationCenter().n(this, xw7.N);
            getNotificationCenter().n(this, xw7.c0);
            getNotificationCenter().n(this, xw7.a0);
            getNotificationCenter().n(this, xw7.i0);
            getNotificationCenter().n(this, xw7.F0);
            getNotificationCenter().n(this, xw7.G0);
            getNotificationCenter().n(this, xw7.m0);
            xw7.e().n(this, xw7.F4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            xw7.e().n(this, xw7.J5);
            getNotificationCenter().n(this, xw7.v3);
            getNotificationCenter().n(this, xw7.V);
            getNotificationCenter().n(this, xw7.i1);
            getNotificationCenter().n(this, xw7.x2);
            getNotificationCenter().n(this, xw7.d1);
        }
        z09 z09Var = this.f0;
        if (z09Var != null) {
            z09Var.setImageDrawable(null);
        }
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.c();
        }
        f19 f19Var = this.Z4;
        if (f19Var != null) {
            f19Var.c();
        }
        d39 d39Var = this.z2;
        if (d39Var != null && this.y2) {
            d39Var.b(true);
            this.z2 = null;
        }
        s71 s71Var = this.E5;
        if (s71Var != null) {
            this.E5 = null;
            bm.g3(s71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.i();
        }
        b64 b64Var = this.Y1;
        if (b64Var != null) {
            b64Var.g();
        }
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.w();
            rsa rsaVar = o09Var.J;
            if (rsaVar != null) {
                rsaVar.e = false;
                if (rsaVar.c != null) {
                    rsaVar.a.onPause();
                }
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
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.j(i, strArr, iArr);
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
                    syc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                syc.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e1));
        if (Z1 == null) {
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
            syc.m(Z1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        syc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User Z1;
        g19 g19Var;
        super.onResume();
        o09 o09Var = this.O;
        if (o09Var != null) {
            o09Var.R0 = true;
            eua euaVar = o09Var.n;
            if (euaVar != null) {
                euaVar.f();
            }
            xta xtaVar = o09Var.s;
            if (xtaVar != null) {
                xtaVar.f();
            }
            yta ytaVar = o09Var.r;
            if (ytaVar != null) {
                ytaVar.X(false);
            }
            for (int i = 0; i < o09Var.V.length; i++) {
                o09Var.O(i);
            }
            rsa rsaVar = o09Var.J;
            if (rsaVar != null) {
                rsaVar.e = true;
                if (rsaVar.c != null) {
                    rsaVar.a.onResume();
                }
            }
        }
        A2();
        n29 n29Var = this.d;
        if (n29Var != null) {
            this.X4 = true;
            n29Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (g19Var = this.U) != null && g19Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.k();
            setParentActivityTitle(wi6.M0(2131745079, null));
        }
        r4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            setParentActivityTitle(nt1Var.getText());
        }
        if (this.e1 != 0 && (Z1 = getMessagesController().Z1(Long.valueOf(this.e1))) != null && Z1.photo == null && this.Q1 >= j2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            B3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = j2();
            this.p2 = false;
            this.c.g1(0, j2() - this.a.getPaddingTop());
        }
        b64 b64Var = this.Y1;
        if (b64Var != null) {
            b64Var.a();
        }
        l4();
        b3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(p0c.u0(p0c.c6, this.A0));
            T3();
            w4();
            G1();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        dxa dxaVar;
        if (z && (dxaVar = this.simpleActionBar) != null) {
            dxaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        a7b a7bVar = this.T;
                        if (a7bVar != null) {
                            a7bVar.setParentExpanded(0.0f);
                        }
                        nz8 nz8Var = this.a0;
                        if (nz8Var != null) {
                            nz8Var.setParentExpanded(0.0f);
                        }
                        D3(0.0f);
                        v59 v59Var = this.c0;
                        if (v59Var != null) {
                            v59Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    L1();
                    if (this.I1) {
                        Q1(true);
                    }
                }
                if (!this.s5) {
                    this.s5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            g19 g19Var = this.U;
            if (g19Var != null && g19Var.getVisibility() == 0) {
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
        g19 g19Var = this.U;
        if (g19Var != null && g19Var.getVisibility() == 0) {
            g19 g19Var2 = this.U;
            if (z) {
                g19Var2.setAlpha(1.0f - f);
            } else {
                g19Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        z29 z29Var;
        ImageView imageView;
        nz8 nz8Var;
        super.onTransitionAnimationStart(z, z2);
        this.o6 = z;
        if (z && (nz8Var = this.a0) != null) {
            ArrayList arrayList = nz8Var.a;
            if (nz8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    kz8 kz8Var = (kz8) arrayList.get(i);
                    cd9 cd9Var = kz8Var.k;
                    if (cd9Var != null) {
                        if (kz8Var.a == 15) {
                            cd9Var.I(14);
                        } else {
                            cd9Var.I(0);
                        }
                        kz8Var.k.start();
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
                    float[] fArr = this.j6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.j6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.j6[1] = this.Y.getTranslationX();
                    this.j6[2] = this.Y.getTranslationY();
                    nz8 nz8Var2 = this.a0;
                    if (nz8Var2 != null) {
                        this.j6[3] = nz8Var2.getAlpha();
                    }
                    e59 e59Var = this.w0;
                    if (e59Var != null) {
                        float[] fArr2 = this.j6;
                        fArr2[4] = e59Var.r;
                        fArr2[5] = e59Var.s;
                    }
                    if (this.M6 != null) {
                        this.j6[6] = z29Var.getAlpha();
                    }
                    this.j6[7] = this.f.getScaleX();
                    this.j6[8] = this.f.getTranslationY();
                    this.j6[9] = this.r.getTranslationY();
                    this.j6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.j6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.j6[13] = this.r.getTranslationX();
                    in5 in5Var = this.O6;
                    if (in5Var != null) {
                        in5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{xw7.r, xw7.s, xw7.Y, xw7.Z, xw7.G0, xw7.z4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{xw7.r, xw7.s, xw7.Y, xw7.Z, xw7.z4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.e5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        N1();
    }

    public final float p2() {
        z92 q;
        xxa titleTextView;
        k02 k02Var = this.n5;
        if (k02Var != null && k02Var.q() != null && this.f != null && this.r != null && (titleTextView = (q = this.n5.q()).getTitleTextView()) != null && (q.getSubtitleTextView() instanceof xxa)) {
            xxa xxaVar = (xxa) q.getSubtitleTextView();
            View s2 = s2();
            RectF rectF = this.r6;
            if (rwc.c(titleTextView, s2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (rwc.c(xxaVar, s2, rectF)) {
                    return ((rectF.top + xxaVar.getTextOffsetY()) - textOffsetY) - ((v2(this.r) + this.r.getY()) - (v2(this.f) + this.f.getY()));
                }
                return 0.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void p3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.v2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new zv1(bundle));
            }
        }
    }

    public final void p4(boolean z) {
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
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.v2.participants.participants.get(i2).user_id));
            if (Z1 != null && (userStatus = Z1.status) != null && ((userStatus.expires > currentTime || Z1.id == getUserConfig().e()) && Z1.status.expires > 10000)) {
                this.C2++;
            }
            this.D2.add(Integer.valueOf(i2));
            if (Z1 != null) {
                if (Z1.bot) {
                    i = -110;
                } else if (Z1.self) {
                    i = 50000 + currentTime;
                } else {
                    TLRPC.UserStatus userStatus2 = Z1.status;
                    if (userStatus2 != null) {
                        i = userStatus2.expires;
                    }
                }
                i2 = ho4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = ho4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new wo1(arrayList, (byte) 1))));
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            bm.Z3(this.a);
        }
        if (this.O != null && this.N4 != -1) {
            if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
                this.O.n1(this.D2, this.v2);
            }
        }
    }

    public final float q2(int i) {
        View subtitleTextView;
        xxa xxaVar;
        k02 k02Var = this.n5;
        if (k02Var != null && !(k02Var instanceof zv1) && k02Var.q() != null) {
            z92 q = this.n5.q();
            if (i == 0) {
                subtitleTextView = q.getTitleTextView();
                xxaVar = this.f;
            } else {
                subtitleTextView = q.getSubtitleTextView();
                xxaVar = this.r;
            }
            float textSize = xxaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof xxa) && textSize > 0.0f) {
                return ((xxa) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void q3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                p19 p19Var = new p19(3, (byte) 0);
                p19Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().A1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                p19Var.V0 = false;
                p19Var.H0(new fc7(znc.t0, tL_message, false, false));
                presentFragment(p19Var);
                return;
            }
            boolean z2 = l21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void q4() {
        CharSequence charSequence;
        b19 b19Var = this.r;
        if (b19Var != null) {
            if ((!this.b6 || (charSequence = this.g6) == null) && (!this.H6 || (charSequence = this.G6) == null)) {
                charSequence = this.F6;
            }
            if (b19Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                b3(false);
            }
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        long j = ((dn7) arrayList.get(0)).a;
        Bundle j2 = xu2.j("scrollToTopOnResume", true);
        if (qi3.B(j)) {
            j2.putInt("enc_id", (int) (4294967295L & j));
        } else if (qi3.D(j)) {
            j2.putLong("user_id", j);
        } else if (qi3.y(j)) {
            j2.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(j2, om3Var, null, null)) {
            return false;
        }
        xw7 notificationCenter = getNotificationCenter();
        int i3 = xw7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new zv1(j2), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(nia.g(getMessagesController().Z1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            pia.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float r2(float f, int i, View view) {
        float left;
        int paddingLeft;
        k02 k02Var = this.n5;
        if (k02Var != null && ((!(k02Var instanceof zv1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            z92 q = this.n5.q();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.n5).getActionBar();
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
                View s2 = s2();
                RectF rectF = this.r6;
                if (rwc.c(view2, s2, rectF)) {
                    float f2 = rectF.left;
                    if (rwc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void r3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        j19 j19Var = new j19(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        j19Var.Y0 = new k19(this, i, chatParticipant, z, zArr);
        presentFragment(j19Var);
    }

    public final void r4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.r4(boolean):void");
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.r0;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
    }

    public final View s2() {
        om3 om3Var = this.m5;
        if (om3Var != null && om3Var.getFragmentView() != null) {
            return this.m5.getFragmentView();
        }
        return this.n5.D();
    }

    public final void s3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().K3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof zv1) {
                    finishFragment();
                    ((zv1) eVar).b0.L1(null, str, false, false);
                }
            }
        } else {
            om3 om3Var = new om3(null);
            om3Var.p2 = str;
            presentFragment(om3Var);
        }
    }

    public final void s4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.s4():void");
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.r0;
        if (vu5Var != null && (str = vu5Var.f) != null) {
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
        N1();
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(bm.V1(r2(bm.M(2.0f), 2, this.actionBar.getBackButton()), bm.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            nz8 nz8Var = this.a0;
            if (nz8Var != null) {
                nz8Var.setParentExpanded(f);
            }
            D3(f);
            v59 v59Var = this.c0;
            if (v59Var != null) {
                v59Var.setParentExpanded(f);
            }
            a7b a7bVar = this.T;
            if (a7bVar != null) {
                a7bVar.setParentExpanded(f);
            }
            U3();
            n4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(bm.M(48.0f) - (bm.M(48.0f) * f));
        if (this.J1 != 2 || (u0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            k0c k0cVar = this.A0;
            int[][] iArr = ad0.L;
            u0 = p0c.u0(p0c.U6, k0cVar);
        }
        int i2 = this.d5;
        if (i2 == 0) {
            i2 = p0c.u0(p0c.m8, this.A0);
        }
        this.d1.setBackgroundColor(fp2.f(f, fp2.p(i2, 0), u0));
        t5c t5cVar = this.m0;
        int f2 = fp2.f(f, i2, u0);
        t5cVar.k = true;
        t5cVar.b.setColor(f2);
        int i3 = -1;
        if (this.t6 != null) {
            u02 = -1;
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            k0c k0cVar2 = this.A0;
            int[][] iArr2 = ad0.L;
            u02 = p0c.u0(p0c.a8, k0cVar2);
        }
        this.actionBar.K(fp2.f(this.T1, p0c.u0(p0c.p8, this.A0), u02), false);
        if (this.t6 == null) {
            i3 = p0c.u0(p0c.ei, this.A0);
        }
        int u04 = p0c.u0(p0c.u8, this.A0);
        nt1 nt1Var = this.f;
        if (nt1Var != null && this.J1 != 2) {
            nt1Var.setTextColor(fp2.f(f, u04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            u03 = p0c.u0(p0c.ki, this.A0);
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            k0c k0cVar3 = this.A0;
            int[][] iArr3 = ad0.L;
            u03 = p0c.u0(p0c.b8, k0cVar3);
        }
        if (zArr[0]) {
            i = p0c.ja;
        } else {
            i = p0c.v8;
        }
        int u05 = p0c.u0(i, this.A0);
        b19 b19Var = this.r;
        if (b19Var != null && this.J1 != 2) {
            b19Var.setTextColor(fp2.f(f, u05, F1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        k0c k0cVar4 = this.A0;
        int[][] iArr4 = ad0.L;
        int u06 = p0c.u0(p0c.j8[ad0.d(j)], k0cVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = ad0.c(j2);
        if (u06 != c) {
            this.q0.g(fp2.f(f, c, u06));
            this.f0.invalidate();
        }
        int i4 = this.e5;
        if (i4 != 0) {
            setNavigationBarColor(fp2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        b3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h29 h29Var = this.p6;
        if (h29Var != null) {
            h29Var.invalidate();
        }
        if (a() > 0) {
            z09 z09Var = this.f0;
            if (z09Var != null) {
                z09Var.setProgressToStoriesInsets(this.T1);
            }
            c19 c19Var = this.v0;
            if (c19Var != null) {
                c19Var.setProgressToStoriesInsets(this.T1);
            }
            e59 e59Var = this.w0;
            if (e59Var != null) {
                e59Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(tr5 tr5Var) {
        super.setParentLayout(tr5Var);
        b64 b64Var = this.Y1;
        if (b64Var != null) {
            b64Var.g();
            this.Y1 = null;
        }
        if (tr5Var != null && tr5Var.getParentActivity() != null) {
            this.Y1 = new b64(tr5Var.getParentActivity().getWindow(), new oz8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    public final float t2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * bm.M(22.0f);
        }
        return 0.0f;
    }

    public final boolean t3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.t3(float, float, int, android.view.View):boolean");
    }

    public final void t4(boolean z) {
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
        bi9 bi9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        bi9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        e59 e59Var = this.w0;
        if (e59Var != null) {
            e59Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        c19 c19Var = this.v0;
        if (c19Var != null) {
            c19Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        kxa kxaVar = this.T0;
        if (kxaVar != null) {
            kxaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        c19 c19Var2 = this.v0;
        if (c19Var2 != null) {
            c19Var2.setAlpha(1.0f);
        }
        e59 e59Var2 = this.w0;
        if (e59Var2 != null) {
            e59Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        b19 b19Var = this.r;
        if (this.b6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b19Var.setAlpha(f);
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
    public final boolean u() {
        return this.o6;
    }

    public final int u2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (a3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return bm.M(f);
        }
        return bm.M(50.0f);
    }

    public final void u3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.q2 && (valueAnimator = this.k2) != null && valueAnimator.isRunning()) {
            this.f2 = this.k6;
            this.h2 = this.l6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        v3(I1(), currentActionBarHeight + i);
    }

    public final void u4() {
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
    public final void v() {
        this.a.E0(0);
    }

    public final void v3(float f, float f2) {
        float V1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - j2()) / ((this.a.getMeasuredWidth() - f2) - k2())));
        if (this.Q1 < j2() && max < 0.33f) {
            V1 = o40.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            V1 = bm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((bm.O(8.0f) + (bm.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (nu9.v(f, 1.0f, currentActionBarHeight, i) - (bm.p * 21.0f))));
        this.f2 = (bm.M(7.0f) * f) + bm.M(1.3f) + O;
        this.h2 = (((float) Math.floor(bm.p * 11.0f)) * f) + O + bm.M(24.0f);
    }

    public final void v4(boolean z) {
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
            c19 c19Var = this.v0;
            boolean z3 = false;
            if (c19Var != null) {
                float y = xr1.y(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - c19Var.g0) <= 0.1f && Math.abs(menuPillLeft - c19Var.h0) <= 0.1f && Math.abs(y - c19Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c19Var.g0 = right;
                c19Var.h0 = menuPillLeft;
                if (z) {
                    c19Var.n0.f(true, menuPillLeft);
                }
                c19Var.i0 = y;
                if (z2) {
                    c19Var.invalidate();
                }
            }
            e59 e59Var = this.w0;
            if (e59Var != null) {
                float y2 = xr1.y(this.actionBar.getHeight(), f, 2.0f, f);
                int k2 = k2();
                if (Math.abs(right - e59Var.y) > 0.1f || Math.abs(menuPillLeft - e59Var.E) > 0.1f || Math.abs(y2 - e59Var.F) > 0.1f) {
                    z3 = true;
                }
                e59Var.y = right;
                e59Var.E = menuPillLeft;
                if (z) {
                    e59Var.I.f(true, menuPillLeft);
                }
                e59Var.F = y2;
                e59Var.H = k2 + y2;
                if (z3) {
                    e59Var.invalidate();
                }
            }
        }
    }

    public final float w2() {
        if (this.a5 == null) {
            return 0.0f;
        }
        return this.r.getPaddingLeft() - this.a5.getPaddingLeft();
    }

    public final void w3() {
        q09 q09Var = this.a;
        if (q09Var != null && this.c != null && q09Var.getChildCount() > 0 && !this.z6) {
            View view = null;
            int i = Integer.MAX_VALUE;
            int i2 = -1;
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                int U = RecyclerView.U(this.a.getChildAt(i3));
                View childAt = this.a.getChildAt(i3);
                if (U != -1 && childAt.getTop() < i) {
                    i = childAt.getTop();
                    i2 = U;
                    view = childAt;
                }
            }
            if (view != null) {
                this.x6 = i2;
                int top = view.getTop();
                this.y6 = top;
                if (this.x6 == 0 && !this.p2 && top > j2()) {
                    this.y6 = j2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void w4() {
        try {
            g19 g19Var = this.U;
            if (g19Var != null && (g19Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(fp2.p(p0c.u0(p0c.X5, this.A0), 100));
            }
            float f = this.a6;
            Drawable drawable = this.E;
            int[] iArr = this.f7;
            if (drawable != null) {
                int U0 = bm.U0(f, 1.0f, p0c.u0(p0c.ii, this.A0), p0c.u0(p0c.xj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.b7;
            if (drawable2 != null) {
                int u0 = p0c.u0(p0c.P6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.c7;
            if (drawable3 != null) {
                int u02 = p0c.u0(p0c.p8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.d7;
            if (drawable4 != null) {
                int u03 = p0c.u0(p0c.z8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            gp2 gp2Var = this.e7;
            if (gp2Var != null) {
                gp2Var.y = p0c.u0(p0c.fk, this.A0);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final xxa x2() {
        k02 k02Var;
        xxa titleTextView;
        if (this.J1 != 2 && (k02Var = this.n5) != null && k02Var.q() != null && (titleTextView = this.n5.q().getTitleTextView()) != null) {
            if ((titleTextView.getRightDrawable2() != null && this.f.getRightDrawable2() == null) || F2(titleTextView)) {
                return titleTextView;
            }
            return null;
        }
        return null;
    }

    public final void x3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                ec6 ec6Var = new ec6(getParentActivity(), 2, 0.6f);
                ec6Var.a = this.N4;
                ec6Var.p = -this.a.getPaddingTop();
                this.c.v0(ec6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void x4() {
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
        bm.X3(this.Y0, z, 0.8f, true, this.s5);
    }

    public final u63 y2() {
        int i;
        float f;
        u63 u63Var = this.J;
        if (u63Var == null) {
            this.y = p0c.O1.getConstantState().newDrawable().mutate();
            this.I = p0c.P1.getConstantState().newDrawable().mutate();
            fk7 fk7Var = this.t6;
            if (fk7Var != null) {
                boolean o = fk7Var.o(p0c.I.o());
                fk7 fk7Var2 = this.t6;
                if (o) {
                    i = fk7Var2.k();
                } else {
                    i = fk7Var2.i();
                }
                if (p0c.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = p0c.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = bm.U0(this.a6, 1.0f, a, p0c.u0(p0c.xj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.I.setColorFilter(bm.U0(this.a6, 1.0f, -1, p0c.u0(p0c.X5, this.A0)), mode);
            }
            u63 u63Var2 = new u63(new jp2(this.y, this.I), getParentActivity().getDrawable(2131232832));
            this.J = u63Var2;
            return u63Var2;
        }
        return u63Var;
    }

    public final ValueAnimator y3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            bm.Z2(getParentActivity(), this.classGuid);
            bm.k3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        e59 e59Var = this.w0;
        if (e59Var != null) {
            e59Var.setActive(!z);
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
        b3(true);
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
        kxa kxaVar = this.T0;
        if (kxaVar != null) {
            kxaVar.setVisibility(i);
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
                RectF rectF = ProfileActivity.g7;
                ProfileActivity.this.V2(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new o19(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            w3();
            bm.Y2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(a73.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void y4(boolean z) {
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
        this.h6 = z2;
        O1();
        fd9 fd9Var = this.s;
        if (fd9Var != null && fd9Var.getVisibility() != 8) {
            fd9 fd9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            fd9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - bm.M(29.5f));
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
                    fd9 fd9Var3 = this.s;
                    if (z3) {
                        fd9Var3.setTag(null);
                    } else {
                        fd9Var3.setTag(0);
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
                        this.w.addListener(new d19(this, (byte) 3));
                        this.w.start();
                    } else {
                        fd9 fd9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        fd9Var4.setScaleX(f);
                        fd9 fd9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        fd9Var5.setScaleY(f2);
                        fd9 fd9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        fd9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        c19 c19Var = this.v0;
        if (c19Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - bm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            c19Var.j0 = measuredWidth;
            c19Var.l0 = z3;
            c19Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            c19Var.invalidate();
        }
        e59 e59Var = this.w0;
        if (e59Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = bm.m;
            }
            e59Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final boolean z2() {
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

    public final void z4() {
        mra mraVar;
        hsa hsaVar;
        ud6 ud6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.u6.clear();
        b39 b39Var = this.d1;
        if (b39Var != null) {
            b39Var.a(this.t6, true);
        }
        b19 b19Var = this.r;
        if (b19Var != null) {
            if (b19Var.getTag() instanceof Integer) {
                u06 = p0c.u0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                u06 = p0c.u0(p0c.v8, this.A0);
            }
            this.r.setTextColor(fp2.f(this.l2, F1(u06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        z29 z29Var = this.M6;
        float f = -0.1f;
        if (z29Var != null) {
            z29Var.a(fp2.f(this.l2, p0c.p1(0.5f, p0c.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.t6 != null) {
                u04 = -1;
            } else {
                u04 = p0c.u0(p0c.p8, this.A0);
            }
            aVar.K(fp2.f(this.a6, u04, p0c.u0(p0c.s8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            fk7 fk7Var = this.t6;
            if (fk7Var != null) {
                u05 = 1090519039;
            } else if (fk7Var != null) {
                u05 = 553648127;
            } else {
                u05 = p0c.u0(p0c.Z7, this.A0);
            }
            aVar2.J(fp2.f(this.a6, u05, p0c.u0(p0c.t8, this.A0)), false);
        }
        if (this.y != null) {
            fk7 fk7Var2 = this.t6;
            if (fk7Var2 != null) {
                int g = fk7Var2.g();
                boolean o = this.t6.o(p0c.I.o());
                fk7 fk7Var3 = this.t6;
                if (o) {
                    i = fk7Var3.k();
                } else {
                    i = fk7Var3.i();
                }
                int f2 = fp2.f(0.4f, g, i);
                if (!p0c.I.o()) {
                    f = -0.08f;
                }
                u03 = p0c.a(0.1f, f, f2);
            } else {
                u03 = p0c.u0(p0c.ii, this.A0);
            }
            this.y.setColorFilter(bm.U0(this.a6, 1.0f, u03, p0c.u0(p0c.xj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.t6 != null) {
                u02 = -1;
            } else {
                u02 = p0c.u0(p0c.ji, this.A0);
            }
            this.I.setColorFilter(bm.U0(this.a6, 1.0f, u02, p0c.u0(p0c.X5, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            if (this.t6 != null) {
                u0 = -1;
            } else {
                u0 = p0c.u0(p0c.ei, this.A0);
            }
            nt1Var.setTextColor(fp2.f(this.l2, fp2.f(this.a6, u0, p0c.u0(p0c.xj, this.A0)), -1));
        }
        j80 j80Var = this.a1;
        if (j80Var != null && (ud6Var = (ud6) j80Var.e) != null) {
            ud6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.t6 == null) {
                i2 = fp2.f(this.T1, p0c.u0(p0c.ad, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        v59 v59Var = this.c0;
        if (v59Var != null) {
            v59Var.setColor(this.t6);
        }
        bm.e0(this.a, new tz8(this, (byte) 2));
        o09 o09Var = this.O;
        if (o09Var != null && (hsaVar = o09Var.w0) != null) {
            hsaVar.updateColors();
        }
        o09 o09Var2 = this.O;
        if (o09Var2 != null && (mraVar = o09Var2.L) != null) {
            mraVar.p();
        }
        A4();
        Z3();
        c19 c19Var = this.v0;
        if (c19Var != null) {
            c19Var.f(true, true);
        }
        e59 e59Var = this.w0;
        if (e59Var != null) {
            e59Var.c();
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void T() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
