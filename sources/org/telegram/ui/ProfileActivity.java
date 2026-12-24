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
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.tlgen.TLMethod_account_updateBusinessWorkHours;
import org.telegram.tlgen.TLMethod_account_updatePersonalChannel;
import org.telegram.tlgen.TLMethod_agent_setActiveProvider;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements f38, aq3, t1b, l06, q0b, rw6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = cn.M(16.0f);
    public View A0;
    public boolean A1;
    public ea9 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final p79 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public m89 B5;
    public fq7 B6;
    public final Paint C0;
    public boolean C1;
    public v99 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public h8c D0;
    public boolean D1;
    public String D2;
    public int D3;
    public int D4;
    public float D5;
    public int D6;
    public byte E0;
    public boolean E1;
    public long E2;
    public int E3;
    public int E4;
    public boolean E5;
    public AnimatorSet E6;
    public xz5 F0;
    public mv6 F1;
    public int F2;
    public int F3;
    public int F4;
    public boolean F5;
    public int F6;
    public int G0;
    public boolean G1;
    public ArrayList G2;
    public int G3;
    public int G4;
    public ImageReceiver G5;
    public int G6;
    public Drawable H;
    public int H0;
    public long H1;
    public TLRPC.EncryptedChat H2;
    public int H3;
    public int H4;
    public FrameLayout H5;
    public boolean H6;
    public Long I;
    public int I0;
    public float I1;
    public TLRPC.Chat I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public pn J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public pn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public yj9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public f81[] L5;
    public final int[] L6;
    public g93 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public m91 M5;
    public float M6;
    public g93 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public cca O;
    public boolean O0;
    public boolean O1;
    public xz5 O2;
    public int O3;
    public int O4;
    public f81 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public g99 Q;
    public boolean Q0;
    public boolean Q1;
    public c5c Q2;
    public int Q3;
    public int Q4;
    public final dw8 Q5;
    public float Q6;
    public f79 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public omb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public c5b T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public s1b U;
    public c5b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public r99 U6;
    public boolean V;
    public c5b V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public y99 V6;
    public yeb W;
    public c5b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ws5 W6;
    public x79 X;
    public c5b X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public no0 X5;
    public int X6;
    public vj9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final zp8 Y5;
    public Boolean Y6;
    public vj9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public p89[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public h79 a;
    public ws5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public ba9 a6;
    public int a7;
    public uo9 b;
    public if6 b0;
    public ImageView b1;
    public da4 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public j79 c;
    public wga c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public e99 d;
    public f69 d0;
    public u90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public q99 e;
    public kq7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final fp0 e6;
    public int e7;
    public kv1 f;
    public lc9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public z79 f6;
    public final gb5 f7;
    public u99 g0;
    public t99 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final ko0 g7;
    public String h;
    public ap h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public w79 h5;
    public AnimatorSet h6;
    public yi0 h7;
    public q79 i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public View i5;
    public float i6;
    public final Paint i7;
    public AnimatorSet j0;
    public long j1;
    public float j2;
    public int j3;
    public int j4;
    public float j5;
    public boolean j6;
    public Drawable j7;
    public io5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public p5b k5;
    public final v79 k6;
    public Drawable k7;
    public ImageView l0;
    public long l1;
    public float l2;
    public int l3;
    public int l4;
    public int l5;
    public View l6;
    public Drawable l7;
    public ImageView m0;
    public boolean m1;
    public float m2;
    public int m3;
    public int m4;
    public int m5;
    public int m6;
    public pr2 m7;
    public String n;
    public ImageView n0;
    public boolean n1;
    public ValueAnimator n2;
    public int n3;
    public int n4;
    public int n5;
    public int n6;
    public final int[] n7;
    public ImageView o0;
    public boolean o1;
    public float o2;
    public int o3;
    public int o4;
    public long o5;
    public CharSequence o6;
    public rdc p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public ha9 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final u79 q6;
    public s79 r;
    public r79 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public yj9 s;
    public i99 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public le0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public m06 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public gq3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public q22 v5;
    public final float[] v6;
    public AnimatorSet w;
    public rdc w0;
    public boolean w1;
    public st0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public zb9 x0;
    public int x1;
    public tr0 x2;
    public int x3;
    public int x4;
    public w89 x5;
    public y89 x6;
    public Drawable y;
    public t79 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public final v79 y5;
    public float y6;
    public vb9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public final d89 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, s1b s1bVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new p79(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new mv6();
        this.P1 = true;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.U1 = 1.0f;
        this.c2 = new HashMap();
        this.q2 = new float[]{0.0f, 1.0f};
        this.u2 = new Paint();
        this.F2 = -1;
        this.P2 = new Rect();
        this.c5 = new ArrayList();
        this.d5 = new ArrayList();
        this.e5 = (byte) 0;
        this.f5 = true;
        this.g5 = true;
        this.l5 = 0;
        this.m5 = 0;
        this.n5 = 0;
        this.o5 = 0L;
        this.w5 = new HashSet();
        this.y5 = new v79(this, (byte) 0);
        this.z5 = new d89(this);
        if (yxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new dw8(this, (byte) 3);
        this.Y5 = new zp8(this, (byte) 6);
        this.d6 = 1.0f;
        this.e6 = new fp0(0, new g69(this, (byte) 7), m93.h, 380L, true);
        this.k6 = new v79(this, (byte) 1);
        this.q6 = new u79(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        gb5 gb5Var = new gb5();
        this.f7 = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.g7 = ko0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = s1bVar;
        ko0Var.g = new hq9(0, false);
    }

    public static float D2(p5b p5bVar) {
        return (p5bVar.getScaleY() * (p5bVar.getTextOffsetY() - p5bVar.getPivotY())) + p5bVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ef efVar = new ef(3, null, activity);
        efVar.m0 = false;
        efVar.show();
        Utilities.e.b(new f57(efVar, z, activity, (byte) 17));
    }

    public static boolean L2(ec2 ec2Var) {
        if ((ec2Var.getSubtitleTextView() instanceof p5b) && O2((p5b) ec2Var.getSubtitleTextView())) {
            return true;
        }
        return false;
    }

    public static void M3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public static boolean O2(p5b p5bVar) {
        CharSequence text = p5bVar.getText();
        if (text != null && p5bVar.getMeasuredWidth() > 0 && p5bVar.getPaint().measureText(text.toString()) > (p5bVar.getMaxTextWidth() - p5bVar.getPaddingLeft()) - p5bVar.getPaddingRight()) {
            return true;
        }
        return false;
    }

    public static void R3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void S1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = o7;
            if (c6d.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                vn0.b(new ud0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(c5b c5bVar, boolean z, boolean z2) {
        int i;
        if (j19.B(c5bVar)) {
            c5bVar.Y(z, z2);
        } else if (c5bVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            c5bVar.setVisibility(i);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, h8c h8cVar) {
        int u0 = l8c.u0(i, h8cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        eo4 eo4Var = new eo4(9);
        eo4Var.w = str;
        if (eo4Var.c != null) {
            eo4Var.c = null;
            eo4Var.a();
        }
        eo4Var.f = u0;
        eo4Var.n = false;
        spannableStringBuilder.setSpan(eo4Var, 0, spannableStringBuilder.length(), 0);
        eo4[] eo4VarArr = (eo4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), eo4.class);
        if (eo4VarArr != null) {
            for (eo4 eo4Var2 : eo4VarArr) {
                eo4Var2.getClass();
                eo4Var2.f = l8c.u0(i, h8cVar);
                eo4Var2.r = i;
                eo4Var2.s = h8cVar;
                eo4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void i3(String str, StringBuilder sb) {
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

    public static ProfileActivity m3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public final View A2() {
        gq3 gq3Var = this.u5;
        if (gq3Var != null && gq3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.H();
    }

    public final void A3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                g89 g89Var = new g89(3, (byte) 0);
                g89Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().B1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                g89Var.Y0 = false;
                g89Var.O0(new fi7(hwc.w0, tL_message, false, false));
                presentFragment(g89Var);
                return;
            }
            boolean z2 = g41.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        s79 s79Var = this.r;
        if (s79Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (s79Var.o(charSequence, !this.J1) && this.fragmentView != null) {
                k3(false);
            }
        }
    }

    public final float B2() {
        if (this.W != null) {
            return this.W.getVisibilityFactor() * cn.M(22.0f);
        }
        return 0.0f;
    }

    public final void B3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        a89 a89Var = new a89(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        a89Var.b1 = new b89(this, i, chatParticipant, z, zArr);
        presentFragment(a89Var);
    }

    public final void B4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B4(boolean):void");
    }

    @Override
    public final boolean C() {
        return false;
    }

    public final int C2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && hh2.c0(getMessagesController().N0(Long.valueOf(this.i1)))) {
            if (j3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return cn.M(f);
        }
        return cn.M(50.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof yx1) {
                    finishFragment();
                    ((yx1) eVar).e0.R1(null, str, false, false);
                }
            }
        } else {
            gq3 gq3Var = new gq3(null);
            gq3Var.s2 = str;
            presentFragment(gq3Var);
        }
    }

    public final void C4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.C4():void");
    }

    public final boolean D3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.D3(float, float, int, android.view.View):boolean");
    }

    public final void D4(boolean z) {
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
        uo9 uo9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        uo9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            c5bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        t79 t79Var2 = this.y0;
        if (t79Var2 != null) {
            t79Var2.setAlpha(1.0f);
        }
        vb9 vb9Var2 = this.z0;
        if (vb9Var2 != null) {
            vb9Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        s79 s79Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        s79Var.setAlpha(f);
        this.X0.setAlpha(1.0f);
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.S.setAlpha(1.0f);
        if (z) {
            this.b.setEmptyView(this.S);
        } else {
            this.S.setVisibility(8);
        }
    }

    public final float E2() {
        if (this.i5 == null) {
            return 0.0f;
        }
        return this.r.getPaddingLeft() - this.i5.getPaddingLeft();
    }

    public final void E3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.t2 && (valueAnimator = this.n2) != null && valueAnimator.isRunning()) {
            this.i2 = this.s6;
            this.k2 = this.t6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        F3(Q1(), currentActionBarHeight + i);
    }

    public final void E4() {
        ImageView imageView;
        TLRPC.Chat chat;
        if (this.n0 != null && (imageView = this.o0) != null) {
            if (this.O1 && (chat = this.I2) != null && (chat.flags2 & 2048) != 0) {
                imageView.setTag(1);
                this.o0.setVisibility(0);
                this.n0.setTag(1);
                this.n0.setVisibility(0);
                return;
            }
            imageView.setTag(null);
            this.o0.setVisibility(8);
            this.n0.setTag(null);
            this.n0.setVisibility(8);
        }
    }

    @Override
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final p5b F2() {
        q22 q22Var;
        p5b titleTextView;
        if (this.M1 != 2 && (q22Var = this.v5) != null && q22Var.r() != null && (titleTextView = this.v5.r().getTitleTextView()) != null) {
            if ((titleTextView.getRightDrawable2() != null && this.f.getRightDrawable2() == null) || O2(titleTextView)) {
                return titleTextView;
            }
            return null;
        }
        return null;
    }

    public final void F3(float f, float f2) {
        float V1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        if (this.T1 < r2() && max < 0.33f) {
            V1 = y50.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            V1 = cn.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((cn.O(8.0f) + (cn.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (xyb.f(f, 1.0f, currentActionBarHeight, i) - (cn.p * 21.0f))));
        this.i2 = (cn.M(7.0f) * f) + cn.M(1.3f) + O;
        this.k2 = (((float) Math.floor(cn.p * 11.0f)) * f) + O + cn.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.y0 != null || this.z0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = cn.m;
            } else {
                f = 0.0f;
            }
            int M = cn.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            t79 t79Var = this.y0;
            boolean z3 = false;
            if (t79Var != null) {
                float x = ds1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - t79Var.j0) <= 0.1f && Math.abs(menuPillLeft - t79Var.k0) <= 0.1f && Math.abs(x - t79Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                t79Var.j0 = right;
                t79Var.k0 = menuPillLeft;
                if (z) {
                    t79Var.q0.f(true, menuPillLeft);
                }
                t79Var.l0 = x;
                if (z2) {
                    t79Var.invalidate();
                }
            }
            vb9 vb9Var = this.z0;
            if (vb9Var != null) {
                float x2 = ds1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - vb9Var.y) > 0.1f || Math.abs(menuPillLeft - vb9Var.H) > 0.1f || Math.abs(x2 - vb9Var.I) > 0.1f) {
                    z3 = true;
                }
                vb9Var.y = right;
                vb9Var.H = menuPillLeft;
                if (z) {
                    vb9Var.L.f(true, menuPillLeft);
                }
                vb9Var.I = x2;
                vb9Var.K = s2 + x2;
                if (z3) {
                    vb9Var.invalidate();
                }
            }
        }
    }

    public final g93 G2() {
        int i;
        float f;
        g93 g93Var = this.M;
        if (g93Var == null) {
            this.y = l8c.O1.getConstantState().newDrawable().mutate();
            this.L = l8c.P1.getConstantState().newDrawable().mutate();
            fq7 fq7Var = this.B6;
            if (fq7Var != null) {
                boolean o = fq7Var.o(l8c.I.o());
                fq7 fq7Var2 = this.B6;
                if (o) {
                    i = fq7Var2.k();
                } else {
                    i = fq7Var2.i();
                }
                if (l8c.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = l8c.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = cn.U0(this.i6, 1.0f, a, l8c.u0(l8c.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(cn.U0(this.i6, 1.0f, -1, l8c.u0(l8c.X5, this.D0)), mode);
            }
            g93 g93Var2 = new g93(new sr2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = g93Var2;
            return g93Var2;
        }
        return g93Var;
    }

    public final void G3() {
        h79 h79Var = this.a;
        if (h79Var != null && this.c != null && h79Var.getChildCount() > 0 && !this.H6) {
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
                this.F6 = i2;
                int top = view.getTop();
                this.G6 = top;
                if (this.F6 == 0 && !this.s2 && top > r2()) {
                    this.G6 = r2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void G4() {
        try {
            x79 x79Var = this.X;
            if (x79Var != null && (x79Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(or2.p(l8c.u0(l8c.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = cn.U0(f, 1.0f, l8c.u0(l8c.ii, this.D0), l8c.u0(l8c.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = l8c.u0(l8c.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = l8c.u0(l8c.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = l8c.u0(l8c.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            pr2 pr2Var = this.m7;
            if (pr2Var != null) {
                pr2Var.y = l8c.u0(l8c.fk, this.D0);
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
            tk4.g(e, true);
        }
    }

    public final boolean H2() {
        TLRPC.UserFull userFull;
        TL_bots.BotInfo botInfo;
        int i = 0;
        if (!this.v2 || (userFull = this.z2) == null || (botInfo = userFull.bot_info) == null) {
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

    public final void H3(boolean z) {
        int i = this.V4;
        if (i >= 0) {
            if (z) {
                fi6 fi6Var = new fi6(getParentActivity(), 2, 0.6f);
                fi6Var.a = this.V4;
                fi6Var.p = -this.a.getPaddingTop();
                this.c.v0(fi6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void H4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.b1 == null) {
            return;
        }
        if (this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && hh2.y(13, this.I2) && this.y2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        cn.X3(this.b1, z, 0.8f, true, this.A5);
    }

    public final void I2() {
        boolean z;
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        this.r2 = z;
    }

    public final ValueAnimator I3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            cn.Z2(getParentActivity(), this.classGuid);
            cn.k3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.setActive(!z);
        }
        float f2 = this.Y1;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        final float f3 = this.T1;
        this.b.setTranslationY(f3);
        this.b.setVisibility(0);
        this.X0.setVisibility(0);
        this.a.setVisibility(0);
        k3(true);
        this.b0.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        aVar.G(z2);
        int i2 = 8;
        if (this.Y1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            c5bVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (this.Y1 <= 0.5f) {
            i2 = 0;
        }
        searchContainer.setVisibility(i2);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new f89(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            cn.Y2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(m93.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        float f;
        TLRPC.ChatFull chatFull;
        float f2 = 0.2f;
        int i3 = (Q1() > 0.2f ? 1 : (Q1() == 0.2f ? 0 : -1));
        int i4 = 0;
        if (i3 > 0 && !this.a2 && (this.u0 == null || this.S2 == -1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p6 = z2;
        W1();
        yj9 yj9Var = this.s;
        if (yj9Var != null && yj9Var.getVisibility() != 8) {
            yj9 yj9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = cn.m;
            } else {
                i2 = 0;
            }
            yj9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - cn.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (hh2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (!this.J1) {
                if (this.s.getTag() == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 != z4) {
                    yj9 yj9Var3 = this.s;
                    if (z3) {
                        yj9Var3.setTag(null);
                    } else {
                        yj9Var3.setTag(0);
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
                        this.w.addListener(new u79(this, (byte) 3));
                        this.w.start();
                    } else {
                        yj9 yj9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        yj9Var4.setScaleX(f);
                        yj9 yj9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        yj9Var5.setScaleY(f2);
                        yj9 yj9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        yj9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        t79 t79Var = this.y0;
        if (t79Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - cn.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            t79Var.m0 = measuredWidth;
            t79Var.o0 = z3;
            t79Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            t79Var.invalidate();
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = cn.m;
            }
            vb9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final boolean J2() {
        if (this.h1 != 0 && getMessagesController().D0().f(this.h1)) {
            return true;
        }
        return false;
    }

    public final void J4() {
        dza dzaVar;
        yza yzaVar;
        vj6 vj6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        t99 t99Var = this.g1;
        if (t99Var != null) {
            t99Var.a(this.B6, true);
        }
        s79 s79Var = this.r;
        if (s79Var != null) {
            if (s79Var.getTag() instanceof Integer) {
                u06 = l8c.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = l8c.u0(l8c.v8, this.D0);
            }
            this.r.setTextColor(or2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        r99 r99Var = this.U6;
        float f = -0.1f;
        if (r99Var != null) {
            r99Var.a(or2.f(this.o2, l8c.q1(0.5f, l8c.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = l8c.u0(l8c.p8, this.D0);
            }
            aVar.L(or2.f(this.i6, u04, l8c.u0(l8c.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            fq7 fq7Var = this.B6;
            if (fq7Var != null) {
                u05 = 1090519039;
            } else if (fq7Var != null) {
                u05 = 553648127;
            } else {
                u05 = l8c.u0(l8c.Z7, this.D0);
            }
            aVar2.K(or2.f(this.i6, u05, l8c.u0(l8c.t8, this.D0)), false);
        }
        if (this.y != null) {
            fq7 fq7Var2 = this.B6;
            if (fq7Var2 != null) {
                int g = fq7Var2.g();
                boolean o = this.B6.o(l8c.I.o());
                fq7 fq7Var3 = this.B6;
                if (o) {
                    i = fq7Var3.k();
                } else {
                    i = fq7Var3.i();
                }
                int f2 = or2.f(0.4f, g, i);
                if (!l8c.I.o()) {
                    f = -0.08f;
                }
                u03 = l8c.a(0.1f, f, f2);
            } else {
                u03 = l8c.u0(l8c.ii, this.D0);
            }
            this.y.setColorFilter(cn.U0(this.i6, 1.0f, u03, l8c.u0(l8c.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = l8c.u0(l8c.ji, this.D0);
            }
            this.L.setColorFilter(cn.U0(this.i6, 1.0f, u02, l8c.u0(l8c.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = l8c.u0(l8c.ei, this.D0);
            }
            kv1Var.setTextColor(or2.f(this.o2, or2.f(this.i6, u0, l8c.u0(l8c.xj, this.D0)), -1));
        }
        u90 u90Var = this.d1;
        if (u90Var != null && (vj6Var = (vj6) u90Var.e) != null) {
            vj6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = or2.f(this.W1, l8c.u0(l8c.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            lc9Var.setColor(this.B6);
        }
        cn.e0(this.a, new i69(this, (byte) 3));
        f79 f79Var = this.R;
        if (f79Var != null && (yzaVar = f79Var.z0) != null) {
            yzaVar.updateColors();
        }
        f79 f79Var2 = this.R;
        if (f79Var2 != null && (dzaVar = f79Var2.O) != null) {
            dzaVar.p();
        }
        K4();
        j4();
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.f(true, true);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().p2(this.I2);
        }
        pq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return pq7.T2(userFull);
    }

    public final void K3() {
        f69 f69Var = this.d0;
        if (f69Var != null) {
            if (this.v1) {
                f69Var.I = (byte) 6;
            } else if (this.t1) {
                f69Var.I = (byte) 5;
            } else if (this.v2) {
                f69Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                f69Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                if (hh2.T(N0)) {
                    boolean n0 = hh2.n0(N0);
                    f69 f69Var2 = this.d0;
                    if (n0) {
                        f69Var2.I = (byte) 3;
                        return;
                    } else if (hh2.c0(N0)) {
                        f69Var2.I = (byte) 4;
                        return;
                    } else {
                        f69Var2.I = (byte) 1;
                        return;
                    }
                }
                this.d0.I = (byte) 3;
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = l8c.u0(l8c.gi, this.D0);
                int u02 = l8c.u0(l8c.hi, this.D0);
                int u03 = l8c.u0(l8c.fi, this.D0);
                if (this.B6 != null && l8c.d1(u0)) {
                    u0 = l8c.a(0.05f, -0.04f, this.B6.c(false));
                    fq7 fq7Var = this.B6;
                    if (fq7Var != null) {
                        int d = fq7Var.d(l8c.I.o());
                        u02 = l8c.z(l8c.I.o(), l8c.u0(l8c.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                yj9 yj9Var = this.K6;
                yj9 yj9Var2 = this.s;
                int[] iArr = this.L6;
                if (yj9Var != yj9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = yj9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    sr2 sr2Var = new sr2(mutate, l8c.g0(cn.M(56.0f), u0, u02), 0, 0);
                    int M = cn.M(56.0f);
                    int M2 = cn.M(56.0f);
                    sr2Var.e = M;
                    sr2Var.f = M2;
                    this.s.setBackground(sr2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void L3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.L3(float):void");
    }

    @Override
    public final void M(float f) {
        io5 io5Var = this.k0;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.R != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = a2b.i2;
            int y = yz6.y(6.666f, zi0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = zi0.g(i) + currentActionBarHeight + y;
            this.m6 = g;
            this.R.o1(y, g, zi0.g(this.e7), this.e7 + this.c7);
            if (!this.P5) {
                currentActionBarHeight += cn.M(44.0f);
            }
            this.n6 = currentActionBarHeight;
            r4();
            U1();
        }
    }

    public final boolean M2(ec2 ec2Var) {
        String str;
        q22 q22Var = this.v5;
        if (((q22Var instanceof yx1) && !((yx1) q22Var).B4) || !(ec2Var.getSubtitleTextView() instanceof p5b)) {
            return false;
        }
        CharSequence text = ((p5b) ec2Var.getSubtitleTextView()).getText();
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

    @Override
    public final void N() {
        H3(false);
    }

    public final int N1(int i, Boolean bool) {
        int i2;
        if (this.B6 != null) {
            int u0 = l8c.u0(l8c.m8, this.D0);
            int f = or2.f(0.5f, this.B6.m(l8c.I.o()), this.B6.n(l8c.I.o()));
            if (!l8c.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return l8c.a(-0.2f, 0.2f, l8c.q1(0.7f, f));
                }
                return f;
            }
            boolean o = l8c.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = l8c.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return l8c.z(o, u0, f, i, i2);
        }
        return i;
    }

    public final boolean N2() {
        if (this.u0 != null && !this.v1) {
            return true;
        }
        return false;
    }

    public final void N3(float f) {
        this.b6 = f;
        ba9 ba9Var = this.a6;
        if (ba9Var != null) {
            ba9Var.c(f);
        }
        t4();
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            Float valueOf = Float.valueOf(this.i6);
            v79 v79Var = this.k6;
            v79Var.getClass();
            v79Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                kv1 kv1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = or2.f(this.o2, l8c.u0(l8c.ei, this.D0), -1);
                }
                kv1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = or2.f(this.o2, l8c.u0(l8c.p8, this.D0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void O3(TLRPC.ChatFull chatFull) {
        boolean z;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.y2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.setChatInfo(this.y2);
        }
        r79 r79Var = this.r0;
        if (r79Var != null && !this.t1) {
            r79Var.setChatInfo(this.y2);
        }
        t79 t79Var = this.y0;
        if (t79Var != null && (chatFull3 = this.y2) != null) {
            t79Var.setStories(chatFull3.stories);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = g41.a;
            if (!getMessagesController().S3() && (chatFull2 = this.y2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.Q(38, z);
            f69 f69Var = this.d0;
            if (f69Var != null) {
                f69Var.o(3, z);
            }
        }
    }

    public final void P1() {
        int i;
        int i2;
        if (this.r6 != null) {
            ValueAnimator valueAnimator = this.n2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.n2.cancel();
            }
            float l = Utilities.l(this.T1 / this.I1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                int i3 = 0;
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - cn.M(21.0f));
                this.f2 = cn.V1(0.42f, this.r6[0], l);
                this.d2 = cn.V1(this.y6, this.r6[1], l);
                this.e2 = cn.V1(translationY, this.r6[2], l);
                this.g2 = cn.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                yeb yebVar = this.W;
                if (yebVar != null) {
                    yebVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                t79 t79Var = this.y0;
                if (t79Var != null) {
                    t79Var.invalidate();
                }
                vb9 vb9Var = this.z0;
                if (vb9Var != null) {
                    vb9Var.r = cn.V1(0.0f, this.r6[4], f);
                    this.z0.s = cn.V1(0.0f, this.r6[5], l);
                    vb9 vb9Var2 = this.z0;
                    vb9Var2.w = true;
                    vb9Var2.invalidate();
                }
                r99 r99Var = this.U6;
                if (r99Var != null) {
                    r99Var.setAlpha((int) cn.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * cn.M(42.0f)) - cn.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                float V1 = cn.V1(y2(0), this.r6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = cn.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (cn.p * 21.0f)))) + cn.M(1.3f);
                float O = cn.O(22.7f) + floor;
                this.i2 = cn.V1(floor, this.r6[8], l);
                this.k2 = cn.V1(O, this.r6[9], l);
                float M2 = (this.y6 - cn.M(109.0f)) + cn.M(48.0f);
                float V12 = cn.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = cn.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = cn.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = cn.m;
                }
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                l3((int) this.r6[10], l, true);
                f69 f69Var = this.d0;
                if (f69Var != null) {
                    f69Var.setAlpha(cn.V1(0.0f, this.r6[3], f));
                }
            }
        }
    }

    public final void P2() {
        boolean z;
        TLRPC.Document document;
        if (this.e0 == null) {
            if (MediaController.x().U0 != null && MediaController.x().U0.a == this.currentAccount && MediaController.x().U0.b == a()) {
                this.e0 = MediaController.x().U0;
            } else {
                kq7 kq7Var = new kq7(this.currentAccount, a());
                this.e0 = kq7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = kq7Var.c;
                    arrayList.clear();
                    kq7Var.b();
                    arrayList.add(0, kq7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((fi7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((fi7) this.e0.c.get(0));
            }
            showDialog(new a50(getParentActivity(), this.D0));
        }
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.Z6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.Z6 = tL_emojiStatusCollectible;
                ws5 ws5Var = this.W6;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Y6 = null;
                    this.W6 = new ws5(getParentActivity(), 3);
                    this.X6 = l8c.s(tL_emojiStatusCollectible.center_color | (-16777216), l8c.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.W6.setPadding(cn.M(4.0f), 0, cn.M(4.0f), cn.M(2.0f));
                    this.W6.k(l8c.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.W6, mgf.c(24.0f, -1));
                    this.W6.x(9.33f);
                    ws5 ws5Var2 = this.W6;
                    Typeface o = cn.o();
                    ws5Var2.L.x(o);
                    ws5Var2.N.setTypeface(o);
                    this.W6.v(tL_emojiStatusCollectible.title);
                    ws5 ws5Var3 = this.W6;
                    ws5Var3.d = -1L;
                    ws5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    ws5 ws5Var4 = this.W6;
                    ws5Var4.getClass();
                    ws5Var4.H = cn.O(4.0f);
                    ws5Var4.I = cn.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new u69(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < cn.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    ws5 ws5Var5 = this.W6;
                    Objects.requireNonNull(ws5Var5);
                    cn.h3(new pi(ws5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final float Q1() {
        return Utilities.l((this.T1 - k2()) / s2());
    }

    public final void Q2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.t1;
                if (z) {
                    if (z) {
                        i2();
                        return;
                    }
                    return;
                } else if (this.h1 != 0) {
                    y3();
                    return;
                } else if (this.i1 != 0) {
                    if (hh2.c0(getMessagesController().N0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new yx1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!i2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new yx1(bundle2), false);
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
                r3(this.d0, f, f2, true);
                return;
            case 2:
                z3();
                return;
            case 3:
                p3();
                return;
            case 4:
                s3();
                return;
            case 5:
            case 10:
            case 11:
                o3(false);
                return;
            case 6:
                o3(true);
                return;
            case 7:
                q3(true);
                return;
            case 8:
                gt9.B0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ef efVar = new ef(3, this.D0, getParentActivity());
                efVar.r(200L);
                pq7.v1(this.currentAccount).R1().j(a(), new je5(this, efVar, (byte) 27), true, this.D0);
                return;
            case 13:
                n3(true);
                return;
            case 14:
                u3();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    g76 K = g76.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, xo6.M0(2131746061, null), new fj6(this, (byte) 28), false);
                    K.b(2131232118, xo6.M0(2131746239, null), new c79(f3, (byte) 0), false);
                    K.b(2131232131, xo6.M0(2131746181, null), new bgb(this, (byte) 1), false);
                    K.o0 = true;
                    K.d0(f - cn.M(8.0f), this.d0.getMeasuredHeight() - cn.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new rua(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof dzc) {
            this.i0.w(null, null, s);
        } else if (s instanceof ho) {
            ho hoVar = (ho) s;
            this.i0.w(null, null, hoVar);
            if (z) {
                hoVar.f(this.i0);
            }
        } else {
            xz5 D = this.r0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.i0.w(D, str, s);
        }
    }

    public final void R1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - cn.M(21.0f));
        this.f2 = 1.38f;
        float f = 0.0f;
        this.g2 = 0.0f;
        j2();
        E3();
        l3(0, 1.0f, true);
        this.h2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        float measuredWidth = this.a.getMeasuredWidth() / 2.0f;
        int i3 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
        if (!this.E5) {
            i2 = this.r.getPaddingLeft();
        }
        this.j2 = measuredWidth - ((this.r.getExactWidth() * 0.5f) + (i3 + i2));
        if (!this.E5) {
            f = this.r.getPaddingLeft();
        }
        this.R6 = f;
        if (this.M1 != 2) {
            this.y0.setAlpha(1.0f);
        }
        this.b0.setAlpha(1.0f);
        this.i0.setAlpha(1.0f);
    }

    public final void R2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            rj1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            rj1.S0(context, i, connectedbotstarref, j, this.D0);
        }
    }

    public final void S2(Boolean bool) {
        long j = this.h1;
        if (j == 0) {
            long j2 = this.i1;
            if (j2 != 0) {
                j = -j2;
            } else {
                j = this.l1;
            }
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            pq7.v1(i).U(this.o5, j3);
        } else {
            pq7.v1(i).f0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        d51 d51Var = new d51(getParentActivity(), this.D0);
        d51Var.h(2131623982, new String[0]);
        d51Var.b.setText(xo6.M0(2131745965, null));
        d61.b0(this).b(d51Var, 1500).j();
    }

    public final void T1() {
        vp9 vp9Var;
        View view;
        int top;
        int i;
        int i2;
        float a;
        boolean z;
        if (this.a.getVisibility() == 0) {
            if (this.T) {
                this.R.setVisibleHeight(this.a.getMeasuredHeight() - this.R.getTop());
            }
            if (this.a.getChildCount() > 0 && !this.J1) {
                boolean z2 = false;
                int i3 = 0;
                while (true) {
                    vp9Var = null;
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
                    h79 h79Var = this.a;
                    View I = h79Var.I(view);
                    if (I != null) {
                        vp9Var = h79Var.W(I);
                    }
                    vp9Var = (eo9) vp9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (vp9Var != null) {
                    i = vp9Var.b();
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
                    a = qhf.a((-top) / cn.M(12.0f), 0.0f, 1.0f);
                }
                if (this.d6 != a) {
                    this.d6 = a;
                    s4();
                }
                if (this.u0 == null && this.actionBar.r0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.V4;
                if (i4 != -1 && !z) {
                    eo9 eo9Var = (eo9) this.a.N(i4);
                    if (eo9Var != null && eo9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.j6 != z) {
                    this.j6 = z;
                    U1();
                    AnimatorSet animatorSet = this.g6;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.h6;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    u4(true);
                    A4();
                    F4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.k6, f));
                    this.R.z0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.y5, 0.0f));
                    }
                    if (this.y0 != null || this.z0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new l69(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(m93.f);
                    this.g6.addListener(new u79(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    j38.e().k(j38.A4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.T1 != f2 && !this.K1) {
                    this.T1 = f2;
                    this.g1.invalidate();
                    if (this.M1 != 0) {
                        if (this.T1 > k2()) {
                            z2 = true;
                        }
                        this.P1 = z2;
                    }
                    k3(true);
                }
            }
        }
    }

    public final void T2(jl2[] jl2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().r1(this.h1);
        tL_messages_reportReaction.peer = getMessagesController().m1(this.o5);
        tL_messages_reportReaction.id = this.n5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new lj2((byte) 4));
        jl2 jl2Var = jl2VarArr[0];
        if (jl2Var != null && jl2Var.b()) {
            getMessagesController().d0(-this.o5, getMessagesController().a2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        d61.b0(this).E(this.D0).j();
    }

    public final void T3(w89 w89Var) {
        if (this.x5 == w89Var) {
            return;
        }
        this.x5 = w89Var;
        cn.e0(this.a, new i69(this, (byte) 1));
    }

    @Override
    public final void U(boolean z, boolean z2) {
        io5 io5Var = this.k0;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(0.0f);
    }

    public final void U1() {
        int i;
        f79 f79Var = this.R;
        if (f79Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            f79Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User a2;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        e99 e99Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i >= this.q4 && i < this.r4) {
                qc D0 = getMessagesController().D0();
                int i2 = i - this.q4;
                TL_agent.settings settingsVar = D0.d;
                if (settingsVar != null && i2 < settingsVar.keys.size()) {
                    String str = D0.d.keys.get(i2).provider;
                    if (!TextUtils.equals(str, D0.d.active_provider)) {
                        TL_agent.settings settingsVar2 = D0.d;
                        if (settingsVar2 != null) {
                            settingsVar2.active_provider = str;
                            D0.i();
                        }
                        TLMethod_agent_setActiveProvider tLMethod_agent_setActiveProvider = new TLMethod_agent_setActiveProvider();
                        tLMethod_agent_setActiveProvider.provider = str;
                        ConnectionsManager.getInstance(D0.a).sendRequestTyped(tLMethod_agent_setActiveProvider, new oc((byte) 0), new pc(D0, (byte) 2));
                    }
                }
            } else if (i == this.s4) {
                w3();
            } else if (i == this.W3) {
                TLRPC.User a22 = getMessagesController().a2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    gw0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new vpc(this, context, e, (byte) 7));
                } else if (a22 != null && a22.bot_can_edit) {
                    presentFragment(new fc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().s2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                d61.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (e99Var = this.d) != null) {
                    e99Var.g(i3);
                }
            } else if (i == this.d4) {
                TLRPC.User a23 = getMessagesController().a2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", a23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                bz2 bz2Var = new bz2(bundle, this.D0);
                bz2Var.S = new a79(this, a23);
                presentFragment(bz2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) el.f0(getParentActivity(), xo6.M0(2131751431, null), xo6.M0(2131751515, null), xo6.M0(2131751514, null), xo6.M0(2131751521, null), new i69(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = xo6.M0(2131745770, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131745791, null);
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.o5));
                jl2[] jl2VarArr = new jl2[1];
                if (N0 != null && hh2.w(2, N0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    jl2 jl2Var = new jl2(1, this.D0, getParentActivity());
                    jl2VarArr[0] = jl2Var;
                    jl2Var.setBackgroundDrawable(l8c.L0(false));
                    jl2VarArr[0].e(xo6.M0(2131753681, null), "", true, false, false);
                    jl2 jl2Var2 = jl2VarArr[0];
                    if (xo6.a0) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(8.0f);
                    }
                    if (xo6.a0) {
                        M2 = cn.M(8.0f);
                    } else {
                        M2 = cn.M(16.0f);
                    }
                    jl2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(jl2VarArr[0], mgf.o(-1, -2));
                    jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(xo6.M0(2131745789, null), new ol8(this, jl2VarArr, (byte) 16));
                alertDialog$Builder.g(xo6.M0(2131752532, null), new qf8((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    n9c.X(textView2, l8c.k7, null);
                }
            } else if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.B4) {
                showDialog(el.S(getParentActivity(), this.H2, this.D0).a);
            } else if (i == this.R3) {
                r3(view, f, f2, false);
            } else if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (d61.a(this)) {
                    d61.d(this, false).j();
                }
            } else if (i == this.e4) {
                jt0.a(this, this.currentAccount, getMessagesController().a2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                gt9.B0(a(), this);
            } else if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                TLRPC.ChatFull chatFull = this.y2;
                if (!isEmpty) {
                    chatParticipant = chatFull.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue());
                } else {
                    chatParticipant = chatFull.participants.participants.get(i - this.F4);
                }
                h(chatParticipant, false, false, view);
            } else if (i == this.H4) {
                v3();
            } else if (i == this.P3) {
                D3(f, f2, i, view);
            } else if (i == this.w4) {
                if (this.I2 != null) {
                    showDialog(new qt2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null) {
                    showDialog(new qt2(this, a2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                    eq6 eq6Var = new eq6(5);
                    eq6Var.p0 = -this.i1;
                    eq6Var.K0 = (TLRPC.TL_channelLocation) this.y2.location;
                    presentFragment(eq6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                qk2 qk2Var = new qk2(bundle3);
                qk2Var.J0(this.y2);
                presentFragment(qk2Var);
            } else if (i == this.J4) {
                presentFragment(new mx0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                qk2 qk2Var2 = new qk2(bundle4);
                qk2Var2.J0(this.y2);
                presentFragment(qk2Var2);
            } else if (i == this.L4) {
                this.V0.performClick();
            } else if (i == this.M4) {
                presentFragment(new wv0(0, this.h1));
            } else if (i == this.N4) {
                presentFragment(new wv0(1, this.h1));
            } else if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new llb(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                qk2 qk2Var3 = new qk2(bundle6);
                qk2Var3.J0(this.y2);
                presentFragment(qk2Var3);
            } else if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.L2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.J0();
                }
                presentFragment(privacySettingsActivity);
            } else if (i == this.m3) {
                presentFragment(new DataSettingsActivity());
            } else if (i == this.n3) {
                presentFragment(new ThemeActivity(0));
            } else if (i == this.o3) {
                presentFragment(new FiltersSetupActivity());
            } else if (i == this.q3) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.p3) {
                presentFragment(new wl6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(el.R(this, this.D0));
            } else if (i == this.v3) {
                m31.u(getParentActivity(), xo6.M0(2131743686, null));
            } else if (i == this.w3) {
                m31.u(getParentActivity(), xo6.M0(2131746344, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                tk4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = xo6.M0(2131754073, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.X = M02;
                    efVar2.V = xo6.M0(2131689472, null);
                    alertDialog$Builder2.j(xo6.M0(2131747393, null), new g69(this, (byte) 2));
                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                    showDialog(efVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new ai1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new x8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new djb());
            } else if (i == this.k4) {
                presentFragment(new d2c());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                g85.c1(false, km0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                st0 st0Var = this.w2;
                if (st0Var != null) {
                    st0Var.k(!st0Var.f(), new l49(this, view, (byte) 8));
                }
            } else if (i == this.botPermissionBiometry) {
                tr0 tr0Var = this.x2;
                if (tr0Var != null) {
                    tr0Var.f = true;
                    tr0Var.e = !tr0Var.e;
                    tr0Var.i();
                    ((c5c) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                c5c c5cVar = (c5c) view;
                c5cVar.setChecked(!c5cVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = getMessagesController().r1(this.h1);
                boolean d = c5cVar.d();
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new al7(this, r1, (byte) 16));
                this.z4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.S3) {
                this.Z4 = !this.Z4;
                G3();
                view.requestLayout();
                this.d.g(this.S3);
                int i4 = this.F6;
                if (i4 >= 0) {
                    this.c.g1(i4, this.G6 - this.a.getPaddingTop());
                }
            } else if (i == this.T3) {
                A3(false);
            } else if (i == this.U2) {
                if (this.z2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.z2.personal_channel_id);
                    presentFragment(new yx1(bundle7));
                }
            } else if (i == this.Y2) {
                y99 y99Var = this.V6;
                if ((y99Var == null || !y99Var.a()) && !f2(i, view)) {
                    m5c m5cVar = (m5c) view;
                    if (m5cVar.d.getDrawable() != null) {
                        t3(m5cVar.getImageView());
                    }
                }
            } else if (i == this.L3) {
                e2(i, view);
            } else {
                D3(f, f2, i, view);
            }
        }
    }

    public final void U3(CharSequence charSequence) {
        this.o6 = charSequence;
        A4();
    }

    public final void V1() {
        float alpha;
        boolean z;
        byte b = this.M1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.A5 || this.J1)) {
            this.M6 = 0.0f;
        } else if (b == 2 && (!this.A5 || this.J1)) {
            s79 s79Var = this.r;
            if (s79Var == null) {
                alpha = 0.0f;
            } else {
                alpha = s79Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > hwc.h(this.currentAccount).n ? 1 : (this.h1 == hwc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == hwc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = cn.M(28.0f) * this.M6;
            s79 s79Var2 = this.r;
            if (s79Var2 != null) {
                s79Var2.setTranslationX(u2(this.Q6, this.S6));
                this.c0.invalidate();
            }
        }
        if (z) {
            if (this.E5) {
                f = this.o2;
            }
        } else if (this.F5) {
            f = this.M6;
        }
        r99 r99Var = this.U6;
        if (r99Var != null) {
            r99Var.e = 1.0f - f;
            r99Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.P6 = z2;
        A4();
    }

    public final void V2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.V2(int):void");
    }

    public final void V3(int i) {
        boolean z;
        SharedPreferences f1 = pq7.f1();
        if (!cn.S1()) {
            boolean z2 = false;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            this.N1 = z;
            if (i != 0) {
                z2 = true;
            }
            this.O1 = z2;
            E4();
            if (f1.getBoolean("view_animations", true)) {
                this.M1 = i;
            } else if (i == 2) {
                this.q1 = true;
            }
        }
    }

    @Override
    public final void W() {
        s1b s1bVar;
        f79 f79Var = this.R;
        if (f79Var != null && (s1bVar = this.U) != null) {
            f79Var.setNewMediaCounts(s1bVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        c0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void W1() {
        boolean z;
        yeb yebVar = this.W;
        if (yebVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            yebVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        w51 h;
        if (this.N2 == null) {
            int i = 0;
            if (this.t1 && !getMessagesController().R3()) {
                ArrayList m = getMessagesController().m4.m(this.i1);
                if (m != null) {
                    TLRPC.TL_forumTopic tL_forumTopic = null;
                    while (tL_forumTopic == null) {
                        if (i < m.size()) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i);
                            if (tL_forumTopic2 != null && tL_forumTopic2.id == this.j1) {
                                tL_forumTopic = tL_forumTopic2;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                    long j = tL_forumTopic.icon_emoji_id;
                    if (j != 0 && (e = rn.e(this.currentAccount, j)) != null && (h = d61.b0(this).h(e, 1, new i69(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(TLRPC.UserFull userFull, ea9 ea9Var, v99 v99Var) {
        boolean z;
        this.z2 = userFull;
        yeb yebVar = this.W;
        if (yebVar != null) {
            yebVar.set(userFull.stars_rating);
        }
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setStories(this.z2.stories);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setHasStories(j3());
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.setUserInfo(this.z2);
        }
        ea9 ea9Var2 = this.A2;
        if (ea9Var2 == null) {
            this.A2 = ea9Var;
        } else {
            ea9Var = ea9Var2;
        }
        if (ea9Var == null) {
            ea9Var = new ea9(this.currentAccount);
            this.A2 = ea9Var;
        }
        fj6 fj6Var = new fj6(this, (byte) 25);
        if (ea9Var.c) {
            fj6Var.run();
        } else {
            ea9Var.h.add(fj6Var);
        }
        this.A2.b(this.z2);
        v99 v99Var2 = this.C2;
        if (v99Var2 == null) {
            this.C2 = v99Var;
        } else {
            v99Var = v99Var2;
        }
        boolean z2 = true;
        if (v99Var == null) {
            v99Var = v99.c(this.currentAccount, this.z2, v99Var);
            this.C2 = v99Var;
            if (v99Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (v99Var != null) {
            fj6 fj6Var2 = new fj6(this, (byte) 20);
            if (v99Var.b) {
                fj6Var2.run();
            } else {
                v99Var.h.add(fj6Var2);
            }
        }
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            TL_account.RequirementToContact S2 = getMessagesController().S2(this.h1);
            if (S2 != null && !(S2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            c5bVar.Q(20, z2);
            boolean H2 = H2();
            c5b c5bVar2 = this.W0;
            if (H2) {
                c5bVar2.S(44);
            } else {
                c5bVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean z0 = a2b.z0(this.R.getClosestTab());
        if (i == this.a7 && z0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = z0;
        if (z0) {
            f81[] f81VarArr = this.L5;
            if (i > 0) {
                f81VarArr[0].i(xo6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                f81VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && pq7.v1(this.currentAccount).p5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(xo6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize z2;
        if (tL_error == null) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(getUserConfig().e()));
            if (a2 == null) {
                a2 = getUserConfig().f();
                if (a2 == null) {
                    return;
                }
                getMessagesController().n4(a2, false, false);
            } else {
                getUserConfig().v(a2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = ok4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            a2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                ok4.I(this.currentAccount);
                File M = ok4.M(y, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String i = xyb.i(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                wz5.z().P(i, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.m(this.currentAccount, 1, a2));
            }
            if (z2 != null && str != null) {
                ok4.I(this.currentAccount);
                new File(str).renameTo(ok4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                ok4.I(this.currentAccount);
                File M2 = ok4.M(y2, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().V0(a2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull b2 = getMessagesController().b2(this.h1);
            if (b2 != null) {
                b2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(b2, false);
            }
        }
        if (!cn.S1() && !this.r2 && this.i0.getImageReceiver().D() && !cn.E1()) {
            z = true;
        } else {
            z = false;
        }
        this.s2 = z;
        this.M2 = null;
        this.N2 = null;
        r79 r79Var = this.r0;
        r79Var.L0 = true;
        r79Var.O0 = this.O2;
        r79Var.u1 = null;
        r79Var.v1 = null;
        r79Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(pq7.A5));
        getNotificationCenter().k(j38.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        boolean z;
        int i;
        if (this.s2) {
            if (this.t2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, m93.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), m93.h);
            return;
        }
        if (k2() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), m93.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, m93.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, m93.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), m93.h);
        }
    }

    public final void Y1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Y1(boolean):void");
    }

    public final void Y2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(xz5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                e99 e99Var = this.d;
                if (e99Var != null) {
                    e99Var.f();
                }
                k3(true);
            }
            r79 r79Var = this.r0;
            xz5 e = xz5.e(this.N2);
            this.O2 = e;
            r79Var.A(e, xz5.e(this.M2));
            Z3(true, false);
        } else if (this.M2 == null) {
            return;
        } else {
            if (photoSize != null) {
                this.M2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.N2 = photoSize2.location;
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
            this.D6 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new al7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        p89[] p89VarArr;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new ba9(this.glassEngine, baseSimpleGlass);
        no0 m = fie.m(this.D0);
        boolean z = this.P5;
        if (z) {
            f79 f79Var = this.R;
            ko0 ko0Var = this.a6.g;
            jq3 jq3Var = f79Var.G0;
            yza yzaVar = f79Var.z0;
            if (yzaVar != null) {
                io0 c = ko0Var.c(yzaVar, m, false);
                c.s(cn.M(18.0f));
                c.r(cn.M(6.666f));
                yzaVar.setBlurredBackground(c);
                yzaVar.invalidate();
                if (jq3Var != null) {
                    io0 c2 = ko0Var.c(jq3Var, m, false);
                    c2.s(cn.M(24.0f));
                    c2.r(cn.M(7.0f));
                    jq3Var.setBlurredBackground(c2);
                    jq3Var.invalidate();
                }
                f79Var.P1 = ko0Var;
                f79Var.Q1 = m;
                dza dzaVar = f79Var.O;
                if (dzaVar != null) {
                    dzaVar.k(ko0Var, m);
                }
            }
        }
        if (z && (p89VarArr = this.Z5) != null) {
            for (p89 p89Var : p89VarArr) {
                io0 c3 = this.a6.g.c(p89Var, m, false);
                c3.r(cn.M(8.0f));
                c3.s(cn.M(22.0f));
                p89Var.setBackground(c3);
            }
        }
        t99 t99Var = this.g1;
        if (t99Var != null) {
            ba9 ba9Var = this.a6;
            int i = t99Var.L;
            boolean z2 = t99Var.c;
            if (ba9Var.j != i || ba9Var.k != z2) {
                ba9Var.j = i;
                ba9Var.k = z2;
                ba9Var.b();
            }
        }
        this.a6.c(this.b6);
        f69 f69Var = this.d0;
        if (f69Var != null) {
            f69Var.setGlassFactory(this.a6.c);
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            lc9Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        v4b v4bVar = this.simpleActionBar;
        ba9 ba9Var2 = this.a6;
        ko0 ko0Var2 = ba9Var2.e;
        ib5 ib5Var = ba9Var2.f;
        v4bVar.E0 = ko0Var2;
        v4bVar.F0 = ib5Var;
        v4bVar.setBackground(null);
        this.X5 = fie.m(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.Y5);
        t4();
        baseSimpleGlass.p = this.h7;
        View view = new View(getParentActivity());
        this.l6 = view;
        view.setAlpha(0.0f);
        this.B5.getViewTreeObserver().addOnPreDrawListener(new gc(this, (byte) 9));
        this.R.f(this.l6);
        View view2 = this.l6;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.S5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        m89 m89Var = this.B5;
        m89Var.addView(this.S5, m89Var.indexOfChild(this.c0), mgf.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new fj6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new u90(context, this.W0.getPopupLayout().getSwipeBack(), new g79(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = l8c.u0(l8c.h6, this.D0);
            u90 u90Var = this.d1;
            vj6 vj6Var = (vj6) u90Var.e;
            if (vj6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xo6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) cn.O2(xo6.M0(2131753801, null), u0, new h00(u90Var, (byte) 9)));
                vj6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.y2;
            if (chatFull != null) {
                i = chatFull.ttl_period;
            } else {
                i = 0;
            }
        } else {
            i = userFull.ttl_period;
        }
        rdc a = rdc.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, xo6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w51 Q = d61.b0(this).Q(2131623990, 36, xo6.M0(2131746419, null));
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
                String M0 = xo6.M0(2131746415, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131746416, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                showDialog(efVar);
                return;
            }
            return;
        }
        ax2.v(null, 2131743325, d61.b0(this), 2131624012, 36);
    }

    public final void Z3(boolean z, boolean z2) {
        if (this.k0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.j0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.j0 = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j0 = animatorSet2;
            io5 io5Var = this.k0;
            if (z) {
                io5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(io5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new f89(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        io5 io5Var2 = this.k0;
        if (z) {
            io5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        io5Var2.setAlpha(0.0f);
        this.k0.setVisibility(4);
    }

    public final long a() {
        long j = this.l1;
        if (j != 0) {
            return j;
        }
        long j2 = this.h1;
        if (j2 != 0) {
            return j2;
        }
        return -this.i1;
    }

    public final void a2() {
        if (this.fragmentView != null && this.J6 && this.C2 != null && getParentActivity() != null) {
            y99 y99Var = this.V6;
            if (y99Var != null) {
                y99Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            y99 y99Var2 = new y99(this, this.C2);
            this.V6 = y99Var2;
            ((FrameLayout) this.fragmentView).addView(y99Var2, mgf.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        pq7.v1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (hh2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = l96.s1;
        l96.A0(parentActivity, this, d61.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            e99 e99Var = this.d;
            if (e99Var != null) {
                e99Var.f();
            }
        }
        if (eVar instanceof yx1) {
            ((yx1) eVar).hc(false, true);
        }
        return false;
    }

    public final void a4() {
        boolean z;
        i01 i01Var;
        vz0 vz0Var;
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
        final TLRPC.UserFull userFull = this.z2;
        if (userFull != null && userFull.stars_rating != null) {
            byte b3 = 0;
            i01 j2 = j19.j(getParentActivity(), false, 1, null);
            vz0 vz0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != hwc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-cn.M(14.0f));
            linearLayout.addView(limitPreviewView, mgf.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, mgf.t(-1, -2, 17, 40, -12, 40, 20));
                int i2 = 2;
                vj6[] vj6VarArr = new vj6[2];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2;
                    byte b4 = b3;
                    c51 c51Var = new c51(parentActivity, null, (byte) 6);
                    vj6VarArr[i3] = c51Var;
                    c51Var.setGravity(17);
                    vj6VarArr[i3].setTextSize(1, 12.0f);
                    n9c.X(vj6VarArr[i3], l8c.s6, null);
                    n9c.G(vj6VarArr[i3], l8c.Rc, null);
                    frameLayout.addView(vj6VarArr[i3], mgf.e(-1, -1, 119));
                    vj6 vj6Var = vj6VarArr[i3];
                    if (i3 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    vj6Var.setAlpha(f);
                    vj6 vj6Var2 = vj6VarArr[i3];
                    if (i3 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    vj6Var2.setScaleX(f2);
                    vj6 vj6Var3 = vj6VarArr[i3];
                    if (i3 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    vj6Var3.setScaleY(f3);
                    i3++;
                    i2 = i4;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i5 = i2;
                final sj7 sj7Var = new sj7(vj6VarArr, (byte) 20);
                if (a() == hwc.h(this.currentAccount).e()) {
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
                    objArr = vj6VarArr;
                    i01Var = j2;
                    n9c.X(vj6VarArr[b5], l8c.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(cn.W2(xo6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                    } else {
                        CheckedTextView checkedTextView = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = km3.k(hwc.w0, a());
                        checkedTextView.setText(cn.W2(xo6.a0(null, null, 2131744622, objArr2)));
                    }
                    vz0Var = vz0Var2;
                    b2 = b5;
                } else {
                    i01Var = j2;
                    objArr = vj6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = xo6.H(',', "StarRatingFuture", max);
                    String H2 = xo6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i5] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    vz0Var = vz0Var2;
                    spannableStringBuilder.append((CharSequence) cn.H2(cn.R2(xo6.M0(2131744636, null), -1, i5, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            sj7 sj7Var2 = sj7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    sj7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    sj7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            sj7 sj7Var2 = sj7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    sj7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    sj7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = xo6.H(',', "StarRatingFuturePreview1", max);
                String H4 = xo6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cn.H2(cn.R2(xo6.M0(2131744635, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                i01Var = j2;
                vz0Var = vz0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setText(xo6.M0(2131744617, null));
            textView.setTextSize(1, 20.0f);
            int i6 = l8c.A6;
            n9c.X(textView, i6, this.D0);
            linearLayout.addView(textView, mgf.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == hwc.h(this.currentAccount).e()) {
                textView2.setText(cn.W2(xo6.M0(2131744618, null)));
                i = 1;
            } else {
                i = 1;
                dg9.r(null, null, 2131744648, new Object[]{km3.k(hwc.w0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            n9c.X(textView2, i6, this.D0);
            linearLayout.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 12));
            a29 a29Var = new a29(parentActivity, this.D0);
            a29Var.a.l(xo6.M0(2131744616, null), false);
            String M0 = xo6.M0(2131744651, null);
            int i7 = l8c.xi;
            a29Var.b.setText(xo6.V(null, null, 2131744647, c2(M0, i7, this.D0)));
            a29Var.d.setVisibility(8);
            ImageView imageView = a29Var.c;
            imageView.setImageResource(2131231840);
            h8c h8cVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            n9c.s(imageView, i6, h8cVar, mode);
            linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            a29 a29Var2 = new a29(parentActivity, this.D0);
            a29Var2.a.l(xo6.M0(2131744615, null), false);
            a29Var2.b.setText(xo6.V(null, null, 2131744646, c2(xo6.M0(2131744651, null), i7, this.D0)));
            a29Var2.d.setVisibility(8);
            ImageView imageView2 = a29Var2.c;
            imageView2.setImageResource(2131231904);
            n9c.s(imageView2, i6, this.D0, mode);
            linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            a29 a29Var3 = new a29(parentActivity, this.D0);
            a29Var3.a.l(xo6.M0(2131744614, null), false);
            String M02 = xo6.M0(2131744649, null);
            if (l8c.I.o()) {
                u0 = or2.f(0.25f, l8c.u0(l8c.g6, this.D0), -16777216);
            } else {
                u0 = l8c.u0(l8c.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            eo4 eo4Var = new eo4(9);
            eo4Var.w = M02;
            if (eo4Var.c != null) {
                eo4Var.c = null;
                eo4Var.a();
            }
            eo4Var.f = u0;
            eo4Var.n = false;
            spannableStringBuilder3.setSpan(eo4Var, 0, spannableStringBuilder3.length(), 0);
            a29Var3.b.setText(xo6.V(null, null, 2131744645, spannableStringBuilder3));
            a29Var3.d.setVisibility(8);
            ImageView imageView3 = a29Var3.c;
            imageView3.setImageResource(2131231888);
            n9c.s(imageView3, i6, this.D0, mode);
            linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            f81 f81Var = new f81(this.D0, parentActivity, true);
            f81Var.setOnClickListener(new n10(vz0Var, (byte) 1));
            f81Var.i(meb.k2(xo6.M0(2131743334, null)), false, true);
            linearLayout.addView(f81Var, mgf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            i01 i01Var2 = i01Var;
            i01Var2.Q = linearLayout;
            i01Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.di));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.b8));
        hashSet.add(Integer.valueOf(l8c.ki));
        hashSet.add(Integer.valueOf(l8c.ei));
        hashSet.add(Integer.valueOf(l8c.ad));
        hashSet.add(Integer.valueOf(l8c.Z7));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            cn.F2(v4bVar);
        }
        e89 e89Var = new e89(this, context, this.D0);
        this.simpleActionBar = e89Var;
        e89Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new si0(this, (byte) 5));
        boolean z = this.M0;
        v4b v4bVar2 = this.simpleActionBar;
        if (z) {
            v4bVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(xo6.M0(2131746061, null));
        } else {
            v4bVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 4));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(TLRPC.User user, String str, boolean z, boolean z2) {
        b4c.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        oja[] ojaVarArr = new oja[1];
        Rect rect = cn.Q;
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            Drawable rightDrawable = kv1Var.getRightDrawable();
            kv1 kv1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(kv1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(kv1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.c0.getHeight() - rect.centerY())) - cn.M(i3);
        Point point = cn.q;
        int min = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = qhf.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        y79 y79Var = new y79(this, this, parentActivity, valueOf, i2, this.D0, i3, ojaVarArr);
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 != null) {
            y79Var.setExpireDateHint(km3.g(a2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            y79Var.setSelected(l2);
        } else {
            pn pnVar = this.J;
            if (pnVar != null) {
                Drawable drawable = pnVar.f[0];
                if (drawable instanceof rn) {
                    l = Long.valueOf(((rn) drawable).h());
                    y79Var.setSelected(l);
                }
            }
            l = null;
            y79Var.setSelected(l);
        }
        y79Var.setSaveState(3);
        y79Var.x(this.J, this.f);
        z79 z79Var = new z79(this, y79Var);
        this.f6 = z79Var;
        ojaVarArr[0] = z79Var;
        int[] iArr = new int[2];
        kv1 kv1Var3 = this.f;
        if (kv1Var3 != null) {
            kv1Var3.getLocationOnScreen(iArr);
        }
        ojaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        ojaVarArr[0].a();
    }

    @Override
    public final void c0() {
        int i;
        String str;
        int size;
        int i2;
        f79 f79Var = this.R;
        if (f79Var != null && this.r != null) {
            int closestTab = f79Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(xo6.M0(2131744962, null));
                    } else {
                        U3(xo6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(xo6.G(i2, "Photos", new Object[0]) + ", " + xo6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(xo6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(xo6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(xo6.M0(2131750749, null));
                } else {
                    U3(xo6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(xo6.M0(2131742966, null));
                } else {
                    U3(xo6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(xo6.M0(2131744964, null));
                } else {
                    U3(xo6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(xo6.M0(2131747950, null));
                } else {
                    U3(xo6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(xo6.M0(2131754875, null));
                } else {
                    U3(xo6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(xo6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !a2b.z0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(xo6.G(this.R.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    qp7 M0 = pq7.v1(this.currentAccount).M0(a());
                    if (this.v2) {
                        str = "Bots";
                    } else {
                        str = "Channels";
                    }
                    if (M0 == null) {
                        size = 0;
                    } else {
                        size = M0.b.size() + M0.c;
                    }
                    U3(xo6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    qba I1 = getMessagesController().I1();
                    long a = a();
                    ArrayList arrayList = I1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            pba pbaVar = (pba) arrayList.get(i10);
                            if (pbaVar.a == a) {
                                i = pbaVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(xo6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    dza dzaVar = this.R.O;
                    if (dzaVar != null) {
                        i3 = dzaVar.getGiftsCount();
                    }
                    U3(xo6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(xo6.M0(2131744956, null));
                    } else {
                        U3(xo6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                f79 f79Var2 = this.R;
                if (z) {
                    U3(f79Var2.P(false));
                } else if (f79Var2.X(closestTab) > 0) {
                    U3(xo6.G(this.R.X(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(xo6.M0(2131746186, null));
                }
            }
        }
    }

    public final void c3() {
        pq7.v1(this.currentAccount).j0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        f79 f79Var = this.R;
        yza yzaVar = f79Var.z0;
        if (f79Var.k1 != null && yzaVar != null) {
            boolean p0 = f79Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = yzaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Z = a2b.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.R.S1(true);
        this.N5.animate().translationY(cn.M(69.0f)).setDuration(180L).setInterpolator(m93.h).withEndAction(new fj6(this, (byte) 18)).start();
        d61.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.R.A0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final void clearViews() {
        this.B6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        int u0;
        hx5 hx5Var;
        hx5 hx5Var2;
        LaunchActivity launchActivity;
        wx1 wx1Var;
        h64 h64Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yx1) && (wx1Var = ((yx1) lastFragment).Ma) != null && (h64Var = wx1Var.f) != null && (h64Var == null || h64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        p40 p40Var = new p40(this, context, this.D0, (byte) 5);
        boolean z = true;
        p40Var.setForceSkipTouches(true);
        p40Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = l8c.u0(l8c.Z7, this.D0);
        }
        p40Var.K(u0, false);
        int i = l8c.p8;
        p40Var.L(l8c.u0(i, this.D0), false);
        p40Var.L(l8c.u0(i, this.D0), true);
        p40Var.setCastShadows(false);
        p40Var.setAddToContainer(false);
        p40Var.setClipContent(true);
        if (!this.M0 && (((hx5Var = this.parentLayout) == null || !((ActionBarLayout) hx5Var).b) && ((cn.S1() || this.inBubbleMode) && (!cn.S1() || this.inBubbleMode || (hx5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.O1) == null || hx5Var2 != launchActivity.u0)))) {
            z = false;
        }
        p40Var.setOccupyStatusBar(z);
        if (this.M0) {
            p40Var.setBackButtonDrawable(new ag0(false));
            p40Var.getBackButton().setTranslationX(cn.M(2.0f));
            p40Var.e.setContentDescription(xo6.M0(2131746061, null));
            p40Var.e.setImageResource(2131232516);
            p40Var.e.setColorFilter(l8c.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            p40Var.e.setOnClickListener(new k69(this, (byte) 5));
            return p40Var;
        }
        p40Var.setBackButtonDrawable(new ag0(false));
        p40Var.getBackButton().setTranslationX(cn.M(2.0f));
        ImageView backButton = p40Var.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
        return p40Var;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        int i2;
        ?? r12;
        TLRPC.Document document;
        int i3;
        Object obj;
        Object obj2;
        ?? r5;
        int i4;
        int i5;
        TLRPC.UserFull userFull2;
        float f;
        TLRPC.ChatParticipants chatParticipants;
        wx1 wx1Var;
        h64 h64Var;
        l8c.V(context);
        ?? r0 = 0;
        l8c.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yx1) && (wx1Var = ((yx1) lastFragment).Ma) != null && (h64Var = wx1Var.f) != null && (h64Var == null || h64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new k89(this, context));
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.R0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new m89(this, context);
        ko0 ko0Var = this.g7;
        ko0Var.e(new c6d(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new f81[2];
            this.Z5 = new p89[2];
            int i6 = 0;
            for (int i7 = 2; i6 < i7; i7 = 2) {
                p89[] p89VarArr = this.Z5;
                p89 p89Var = new p89(context);
                p89VarArr[i6] = p89Var;
                io0 b = getBaseSimpleGlass().c.b(p89Var, new bo0(l8c.X5, this.D0));
                b.r(cn.M(8.0f));
                b.s(cn.M(22.0f));
                p89Var.setBackground(b);
                this.I5[i6] = new FrameLayout(context);
                this.L5[i6] = new f81(context, this.D0);
                this.L5[i6].setRoundRadius(cn.M(19.0f));
                this.L5[i6].setUseWrapContent(true);
                this.L5[i6].setPadding(cn.M(16.0f), r0, cn.M(16.0f), r0);
                if (i6 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new pr2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) xo6.L0(2131744259));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new pr2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) xo6.L0(2131744254));
                    this.L5[i6].h(this.J5, r0);
                } else {
                    this.L5[i6].h(xo6.L0(2131743933), r0);
                }
                p89Var.setOnClickListener(new v0(this, i6, (byte) 21));
                anf.b(p89Var, 0.02f, 1.2f);
                this.L5[i6].setStateListAnimator(null);
                p89Var.addView(this.L5[i6], mgf.e(-2, -1, 17));
                this.I5[i6].addView(p89Var, mgf.e(-2, 60, 1));
                this.H5.addView(this.I5[i6], mgf.e(-1, -1, 87));
                if (i6 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i6], 1.0f);
                }
                i6++;
                r0 = 0;
            }
        }
        TLRPC.ChatFull chatFull2 = this.y2;
        if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null && chatParticipants.participants.size() > 5) {
            arrayList = this.G2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        if (this.A1) {
            i = 6;
        } else if (this.w1 && (((userFull = this.z2) != null && userFull.stargifts_count > 0) || ((chatFull = this.y2) != null && chatFull.stargifts_count > 0))) {
            this.z1 = true;
            i = 14;
        } else if (this.u1) {
            i = 10;
        } else if (arrayList2 != null) {
            i = 7;
        } else {
            i = -1;
        }
        b2(context);
        long j2 = j;
        s1b s1bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        if (userFull3 != null) {
            i2 = userFull3.common_chats_count;
        } else {
            i2 = 0;
        }
        f79 f79Var2 = new f79(this, context, j2, s1bVar, i2, this.G2, this.y2, userFull3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = f79Var2;
        f79Var2.setLayoutParams(new hp9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new lc9(context);
            u99 u99Var = new u99(context);
            this.g0 = u99Var;
            this.f0.setTrailingView(u99Var);
            ba9 ba9Var = this.a6;
            if (ba9Var != null) {
                this.f0.setGlassFactory(ba9Var.c);
            }
            this.g0.setOnClickListener(new k69(this, (byte) 3));
            this.f0.setColor(this.B6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new k69(this, (byte) 4));
            this.d0 = new f69(context, cn.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new g69(this, (byte) 4));
        }
        b5b E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && j03.r(this.currentAccount).v(7) == null) {
            j03.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            c5b a = E.a(32, 2131232517);
            a.M();
            a.K(new j40(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(xo6.L0(2131745318));
            this.X0.setSearchFieldHint(xo6.L0(2131745318));
            this.R.getSearchItem().setVisibility(8);
            if (this.R.getSearchOptionsItem() != null) {
                this.R.getSearchOptionsItem().setVisibility(8);
            }
            if (this.R.getSaveItem() != null) {
                this.R.getSaveItem().setVisibility(8);
            }
            if (this.q1) {
                this.X0.setVisibility(8);
            }
        }
        c5b a2 = E.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(xo6.L0(2131743057));
        if (this.i1 != 0) {
            this.T0 = E.a(15, 2131232448);
            boolean W = hh2.W(this.I2);
            c5b c5bVar = this.T0;
            if (W) {
                c5bVar.setContentDescription(xo6.L0(2131742889));
            } else {
                c5bVar.setContentDescription(xo6.L0(2131742748));
            }
        } else {
            c5b a3 = E.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(xo6.L0(2131752577));
        }
        if (this.v1) {
            c5b a4 = E.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(xo6.L0(2131751258));
        } else {
            c5b a5 = E.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(xo6.L0(2131751258));
        }
        c5b a6 = E.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new g79(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        n9c.s(imageView, l8c.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        cn.U3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, mgf.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(xo6.L0(2131754834));
        this.W0.L(ko0Var, fie.h(this.resourceProvider));
        if (this.a != null && this.u0 != null) {
            int K0 = this.c.K0();
            View m = this.c.m(K0);
            if (m != null) {
                m.getTop();
                this.a.getPaddingTop();
            } else {
                K0 = -1;
            }
            obj = this.s.getTag();
            i3 = K0;
        } else {
            i3 = -1;
            obj = null;
        }
        Y1(r12);
        this.d = new e99(this, context);
        this.e = new q99(this, context);
        le0 le0Var = new le0();
        this.t0 = le0Var;
        le0Var.p = 2.3809524f;
        le0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        m89 m89Var = (m89) this.fragmentView;
        this.B5 = m89Var;
        m89Var.setClipChildren(r12);
        h79 h79Var = new h79(this, context, this.D0);
        this.a = h79Var;
        h79Var.setLegacySections(r12);
        this.a.z1();
        h79 h79Var2 = this.a;
        h79Var2.getClass();
        h79Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m);
        this.a.setVerticalScrollBarEnabled(r12);
        p4d p4dVar = new p4d(this.a, (ViewGroup) this.fragmentView, new uo5(this, (byte) 1));
        p4dVar.h = true;
        i79 i79Var = new i79(this);
        this.a.setItemAnimator(i79Var);
        i79Var.e = (short) 320;
        i79Var.d = (short) 320;
        i79Var.c = (short) 320;
        i79Var.m = r12;
        i79Var.C = r12;
        m93 m93Var = m93.h;
        i79Var.o(m93Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        j79 j79Var = new j79(this);
        this.c = j79Var;
        j79Var.i1(1);
        j79 j79Var2 = this.c;
        j79Var2.r = r12;
        this.a.setLayoutManager(j79Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, mgf.e(-1, -1, 51));
        this.a.setOnItemClickListener(new mv0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new m79(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            N();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            uo9 uo9Var = new uo9(context);
            this.b = uo9Var;
            uo9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new di6(1, r12));
            n9c.H(this.b, l8c.Y7, this.D0);
            this.b.setAdapter(this.e);
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            n9c.h(l8c.X5, this.D0, this.b);
            frameLayout.addView(this.b, mgf.e(-1, -1, 51));
            this.b.setOnItemClickListener(new ep4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new g69(this, (byte) 5));
            this.b.setOnScrollListener(new n79(this, r12));
            this.b.x1(1, true);
            omb ombVar = new omb(context);
            this.S = ombVar;
            ombVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        }
        if (this.H1 != 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = pq7.j1(N0);
                obj2 = obj;
                tLMethod_channels_getParticipant.participant = getMessagesController().m1(this.h1);
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new r69(this, (byte) 4));
            } else {
                obj2 = obj;
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r12);
            b6Var.setPadding(r12, r12, r12, cn.n);
            frameLayout.addView(b6Var, mgf.a(-1.0f, (cn.n / cn.p) + 51.0f, 83));
            b6Var.setOnClickListener(new s69(this, N0, (byte) 1));
            TextView textView = new TextView(context);
            n9c.X(textView, l8c.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(cn.o());
            textView.setText(xo6.L0(2131753682));
            b6Var.addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, cn.M(48.0f));
            this.a.setBottomGlowOffset(cn.M(48.0f));
        } else {
            obj2 = obj;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        t99 t99Var = new t99(this, context);
        this.g1 = t99Var;
        t99Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(l8c.U6));
        frameLayout.addView(this.g1);
        ap apVar = new ap(context);
        this.h0 = apVar;
        apVar.setPivotX(cn.M(30.0f));
        this.h0.setPivotY(cn.M(30.0f));
        this.b0 = new if6((byte) 16, context, this);
        this.c0 = new wga((byte) 24, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.p0(cn.M(11.0f));
        cn.U3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, mgf.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        zb9 zb9Var = new zb9(context);
        this.x0 = zb9Var;
        zb9Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, mgf.e(100, 100, 51));
        this.c0.addView(this.x0, mgf.c(-1.0f, -1));
        ?? o89Var = new o89(context);
        this.i0 = o89Var;
        o89Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, mgf.c(-1.0f, -1));
        this.i0.setOnClickListener(new k69(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new av(this, (byte) 12));
        io5 io5Var = new io5(this, context);
        this.k0 = io5Var;
        io5Var.setSize(cn.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, mgf.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(5.0f), cn.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        rdc rdcVar = new rdc(context, null);
        this.p0 = rdcVar;
        imageView4.setImageDrawable(rdcVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, mgf.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new un0());
        frameLayout.addView(this.m0, mgf.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        n9c.s(this.n0, l8c.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, mgf.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, mgf.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        r79 r79Var = this.r0;
        if (r79Var != null) {
            r79Var.K();
        }
        ha9 ha9Var = this.q0;
        if (ha9Var != null) {
            ha9Var.c();
        }
        this.Q = new g99(this, context);
        ha9 ha9Var2 = new ha9(context);
        this.q0 = ha9Var2;
        ha9Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        h79 h79Var3 = this.a;
        q79 q79Var = this.i0;
        getClassGuid();
        this.r0 = new r79(this, context, j3, aVar, h79Var3, q79Var, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (userFull2 = this.z2) != null) {
            if (userFull2.profile_photo == null) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.C5 = f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, mgf.c(138.0f, -1));
        this.c0.addView(this.Q);
        f69 f69Var = this.d0;
        if (f69Var != null) {
            this.c0.addView(f69Var, mgf.c(-1.0f, -1));
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            this.c0.addView(lc9Var, mgf.c(-1.0f, -1));
            this.c0.addView(this.g0, mgf.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        i99 i99Var = new i99(this, context);
        this.s0 = i99Var;
        this.c0.addView(i99Var, mgf.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        kv1 kv1Var = new kv1((byte) 3, context, this);
        this.f = kv1Var;
        kv1Var.setTextColor(getThemedColor(l8c.ei));
        this.f.setPadding(0, cn.M(6.0f), 0, cn.M(4.0f));
        this.f.setTextSizePx(cn.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(cn.o());
        this.f.setLeftDrawableTopPadding(-cn.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, mgf.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        s79 s79Var = new s79(this, context);
        this.r = s79Var;
        s79Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(l8c.v8), null));
        this.r.setTextSizePx(cn.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(cn.M(8.0f));
        this.r.setPivotY(cn.M(8.0f));
        this.r.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, mgf.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        yeb yebVar = new yeb(context);
        this.W = yebVar;
        yebVar.setLayoutParams(mgf.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new g69(this, (byte) 8));
        this.W.setOnClickListener(new k69(this, (byte) 11));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new t79(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(false);
        TLRPC.UserFull userFull6 = this.z2;
        if (userFull6 != null) {
            this.y0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.y2;
            if (chatFull3 != null) {
                this.y0.setStories(chatFull3.stories);
            }
        }
        q79 q79Var2 = this.i0;
        if (q79Var2 != null) {
            q79Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, mgf.c(-1.0f, -1));
        vb9 vb9Var = new vb9(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = vb9Var;
        vb9Var.setBubbles(this.P5);
        this.z0.setClubColor(new b79(this, (byte) 0));
        this.z0.setLensBackground(new g69(this, (byte) 12));
        this.c0.addView(this.z0, 0, mgf.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            wga wgaVar = this.c0;
            r5 = 1;
            wgaVar.addView(frontLayer, wgaVar.indexOfChild(this.x0) + 1, mgf.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        ?? imageView8 = new ImageView(context);
        this.s = imageView8;
        if (this.d0 != null) {
            imageView8.setVisibility(8);
        }
        K4();
        if (this.h1 != 0) {
            if (this.u0 != null) {
                this.Y = new vj9(2131623965, cn.M(56.0f), cn.M(56.0f), false, null);
                this.Z = new vj9(2131623965, cn.M(42.0f), cn.M(42.0f), false, null);
                f69 f69Var2 = this.d0;
                if (f69Var2 != null) {
                    f69Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    f69 f69Var3 = this.d0;
                    if (f69Var3.J) {
                        f69Var3.J = false;
                        f69Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(xo6.L0(2131754901));
                    this.s.setPadding(cn.M(2.0f), 0, 0, cn.M(2.0f));
                }
            } else {
                f69 f69Var4 = this.d0;
                if (f69Var4 != 0) {
                    f69Var4.o(0, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(xo6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(xo6.L0(2131742998));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, mgf.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new k69(this, (byte) 0));
        k3(false);
        if (i3 != -1 && obj2 != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new n79(this, r5));
        UndoView undoView = new UndoView(context, null, false, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new l69(this, (byte) 0));
        this.n2.setInterpolator(m93Var);
        this.n2.addListener(new u79(this, (byte) 0));
        C4();
        c0();
        ws5 ws5Var = new ws5(getContext(), 3);
        ws5Var.r(r5);
        ws5Var.h = cn.M(310.0f);
        ws5Var.d = 2300L;
        ws5Var.a0 = r5;
        ws5Var.e = r5;
        ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ws5Var.y0 = cn.M(4.0f);
        this.a0 = ws5Var;
        ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, mgf.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        w79 w79Var = new w79(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.h5 = w79Var;
        w79Var.E = new r39(this, (byte) r5);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(0);
        this.C0.setColor(getThemedColor(l8c.c6));
        H4();
        x79 x79Var = new x79((byte) 0, context, this);
        this.X = x79Var;
        int i8 = l8c.X5;
        x79Var.setForeground(new ColorDrawable(or2.p(getThemedColor(i8), 100)));
        this.X.setFocusable(false);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new k69(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, mgf.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, mgf.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        f69 f69Var5 = this.d0;
        if (f69Var5 != null && f69Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(2131230915);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(cn.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            if (this.actionBar.getOccupyStatusBar()) {
                i5 = cn.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        n9c.h(i8, this.D0, frameLayout2);
        View view = new View(context);
        n9c.h(l8c.X6, this.D0, view);
        this.N5.addView(view, mgf.d(-1, 1.0f / cn.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new f81(context, this.D0);
        this.O5.h(xo6.L0(2131745505), false);
        this.N5.addView(this.O5, mgf.d(-1, 48.0f, 119, 10.0f, (1.0f / cn.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new k69(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(cn.M(69.0f));
        this.B5.addView(this.N5, mgf.e(-1, -2, i4));
        this.h7 = new yi0(this, p4dVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        g69 g69Var = new g69(this, (byte) 3);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view2, g69Var);
        return this.fragmentView;
    }

    @Override
    public final uo9 d() {
        return this.a;
    }

    public final void d2(float f) {
        boolean z;
        ValueAnimator ofFloat;
        long j;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.E6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.E6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.B0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new l69(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new u79(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(TLRPC.User user) {
        int i;
        if (this.d4 >= 0) {
            if (this.V4 == -1) {
                C4();
                this.d.f();
            } else {
                w4(false, false);
            }
        }
        if (this.V4 == -1) {
            if (!this.r2 && !cn.S1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    e99 e99Var = this.d;
                    if (i3 >= e99Var.e.R2) {
                        break;
                    }
                    vp9 a = e99Var.a(null, e99Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                h79 h79Var = this.a;
                h79Var.setPadding(0, h79Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, r2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                L3(1.0f);
                this.T1 = r2();
            }
        }
        this.P.m(this.l1, user, 8);
    }

    public final void d4() {
        int u0;
        int u02;
        if (!this.t2) {
            s79 s79Var = this.r;
            if (s79Var != null) {
                Object tag = s79Var.getTag();
                boolean z = tag instanceof Integer;
                s79 s79Var2 = this.r;
                if (z) {
                    s79Var2.setTextColor(N1(l8c.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    s79Var2.setTextColor(N1(l8c.u0(l8c.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = l8c.u0(l8c.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            cca ccaVar = this.O;
            if (ccaVar != null) {
                ccaVar.b(l8c.u0(l8c.b8, this.D0));
            }
            kv1 kv1Var = this.f;
            if (kv1Var != null) {
                kv1Var.setTextColor(l8c.u0(l8c.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = l8c.u0(l8c.p8, this.D0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = l8c.u0(l8c.Z7, this.D0);
                }
                aVar2.K(u0, false);
            }
        }
        j4();
        J4();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        e99 e99Var;
        boolean z;
        hx5 hx5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User a2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        h79 h79Var;
        h79 h79Var2;
        eo9 eo9Var;
        if (i != j38.K5 && i != j38.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = pq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (h79Var2 = this.a) != null && (eo9Var = (eo9) h79Var2.O(this.K3, false)) != null) {
                        this.d.t(eo9Var, this.K3);
                    }
                } else if (this.i1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            w4(true, false);
                        } else {
                            z4(true);
                        }
                        B4(true);
                    }
                    if (objArr3 != null && (h79Var = this.a) != null) {
                        int childCount = h79Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof ewc) {
                                ((ewc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == j38.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (chat = this.I2) != null && chat.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != j38.N && i != j38.d1) {
                if (i == j38.c0) {
                    if (this.m1) {
                        cn.g3(new l49(this, objArr, (byte) 13));
                    }
                } else if (i == j38.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        da4 da4Var = this.b2;
                        if (da4Var != null) {
                            da4Var.j();
                        }
                    }
                } else if (i == j38.i0) {
                    boolean z5 = this.n1;
                    if (getMessagesController().C0.indexOfKey(this.h1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.n1 = z2;
                    if (z5 != z2) {
                        Y1(true);
                        w4(false, false);
                    }
                } else if (i == j38.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.I2;
                        if (longValue == chat2.id && hh2.w(14, chat2)) {
                            TLRPC.ChatFull O0 = pq7.v1(this.currentAccount).O0(l2.longValue());
                            if (O0 != null) {
                                TLRPC.ChatFull chatFull4 = this.y2;
                                if (chatFull4 != null) {
                                    O0.participants = chatFull4.participants;
                                }
                                this.y2 = O0;
                            }
                            f79 f79Var = this.R;
                            if (f79Var != null) {
                                f79Var.setChatInfo(this.y2);
                            }
                            TLRPC.ChatFull chatFull5 = this.y2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.s1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            t79 t79Var = this.y0;
                            if (t79Var != null && (chatFull3 = this.y2) != null) {
                                t79Var.setStories(chatFull3.stories);
                            }
                            vb9 vb9Var = this.z0;
                            if (vb9Var != null) {
                                vb9Var.c();
                            }
                            q79 q79Var = this.i0;
                            if (q79Var != null) {
                                q79Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = g41.a;
                                z3 = (getMessagesController().S3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.W0.Q(38, z3);
                                f69 f69Var = this.d0;
                                if (f69Var != null) {
                                    f69Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == j38.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.h1 != 0 && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null && chatFull6.id == a2.linked_community_id) {
                        w4(true, false);
                    }
                    TLRPC.Chat chat3 = this.I2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        w4(true, false);
                    }
                    if (chatFull6.id == this.i1) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        TLRPC.ChatFull chatFull7 = this.y2;
                        if ((chatFull7 instanceof TLRPC.TL_channelFull) && chatFull6.participants == null) {
                            chatFull6.participants = chatFull7.participants;
                        }
                        if (chatFull7 == null && (chatFull6 instanceof TLRPC.TL_channelFull)) {
                            objArr2 = 1;
                        } else {
                            objArr2 = null;
                        }
                        this.y2 = chatFull6;
                        if (this.p1 == 0) {
                            long j = chatFull6.migrated_from_chat_id;
                            if (j != 0) {
                                this.p1 = -j;
                                getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                            }
                        }
                        h2();
                        r79 r79Var = this.r0;
                        if (r79Var != null && !this.t1) {
                            r79Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                        if (N0 != null) {
                            this.I2 = N0;
                            Y1(true);
                        }
                        da4 da4Var2 = this.b2;
                        if (da4Var2 != null) {
                            da4Var2.j();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        t79 t79Var2 = this.y0;
                        if (t79Var2 != null && (chatFull = this.y2) != null) {
                            t79Var2.setStories(chatFull.stories);
                        }
                        vb9 vb9Var2 = this.z0;
                        if (vb9Var2 != null) {
                            vb9Var2.c();
                        }
                        q79 q79Var2 = this.i0;
                        if (q79Var2 != null) {
                            q79Var2.setHasStories(j3());
                        }
                        f79 f79Var2 = this.R;
                        if (f79Var2 != null) {
                            f79Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == j38.s) {
                    removeSelfFromStack(true);
                } else if (i == j38.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (hx5Var = this.parentLayout) != null && hx5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == j38.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.h1) {
                        this.J2 = botInfo;
                        w4(false, false);
                    }
                } else if (i == j38.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.z2 = userFull;
                        yeb yebVar = this.W;
                        if (yebVar != null) {
                            yebVar.set(userFull.stars_rating);
                        }
                        t79 t79Var3 = this.y0;
                        if (t79Var3 != null) {
                            t79Var3.setStories(this.z2.stories);
                        }
                        vb9 vb9Var3 = this.z0;
                        if (vb9Var3 != null) {
                            vb9Var3.c();
                        }
                        q79 q79Var3 = this.i0;
                        if (q79Var3 != null) {
                            q79Var3.setHasStories(j3());
                        }
                        f79 f79Var3 = this.R;
                        if (f79Var3 != null) {
                            f79Var3.setUserInfo(this.z2);
                        }
                        if (this.u0 != null) {
                            if (this.d != null && !TextUtils.equals(this.z2.about, this.D2)) {
                                this.d.g(this.a3);
                            }
                            if (this.v1) {
                                w4(false, false);
                            }
                        } else {
                            if (!this.J1 && !this.O0) {
                                Y1(true);
                            } else {
                                this.L1 = true;
                            }
                            w4(false, false);
                            f79 f79Var4 = this.R;
                            if (f79Var4 != null) {
                                f79Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                c0();
                                s1b s1bVar = this.U;
                                if (s1bVar == null || s1bVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            ea9 ea9Var = new ea9(this.currentAccount);
                            this.A2 = ea9Var;
                            fj6 fj6Var = new fj6(this, (byte) 19);
                            if (ea9Var.c) {
                                fj6Var.run();
                            } else {
                                ea9Var.h.add(fj6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            v99 v99Var = this.C2;
                            v99 c = v99.c(this.currentAccount, this.z2, v99Var);
                            this.C2 = c;
                            if (c != v99Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                fj6 fj6Var2 = new fj6(this, (byte) 20);
                                if (c.b) {
                                    fj6Var2.run();
                                } else {
                                    c.h.add(fj6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            c5b c5bVar = this.W0;
                            if (H2) {
                                c5bVar.S(44);
                            } else {
                                c5bVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.z2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.Q(46, z4);
                            this.W0.Q(47, !z4);
                        }
                    }
                } else if (i != j38.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                fi7 fi7Var = (fi7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    TLRPC.MessageAction messageAction = fi7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (e99Var = this.d) != null) {
                                        e99Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == j38.r4) {
                        h79 h79Var3 = this.a;
                        if (h79Var3 != null) {
                            h79Var3.n1();
                        }
                    } else if (i == j38.G4) {
                        w4(false, false);
                    } else if (i == j38.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        e99 e99Var2 = this.d;
                        if (e99Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                e99Var2.f();
                            }
                        }
                    } else if (i == j38.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == j38.F1) {
                        q99 q99Var = this.e;
                        if (q99Var != null) {
                            q99Var.c = q99.I(this);
                            this.e.w.clear();
                            this.e.K();
                            q99 q99Var2 = this.e;
                            q99Var2.J(q99Var2.H);
                        }
                    } else if (i == j38.e0) {
                        B4(false);
                    } else if (i != j38.E5 && i != j38.O5) {
                        if (i == j38.o3) {
                            c5b c5bVar2 = this.W0;
                            if (c5bVar2 != null) {
                                TL_account.RequirementToContact S2 = getMessagesController().S2(this.h1);
                                if (S2 != null && !(S2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                c5bVar2.Q(20, z3);
                            }
                            i4();
                        } else if (i == j38.o5) {
                            i4();
                        } else if (i == j38.E3) {
                            w4(false, false);
                        } else if (i == j38.I3) {
                            w4(false, false);
                        } else if (i == j38.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == j38.J3) {
                            w4(false, false);
                        } else if (i == j38.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                hx5 hx5Var2 = this.parentLayout;
                                if (hx5Var2 != null && hx5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == j38.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                c0();
                                e99 e99Var3 = this.d;
                                if (e99Var3 != null) {
                                    e99Var3.f();
                                }
                            }
                        } else if (i == j38.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    c0();
                                    e99 e99Var4 = this.d;
                                    if (e99Var4 != null) {
                                        e99Var4.f();
                                    }
                                    cn.g3(new fj6(this, (byte) 21));
                                    return;
                                }
                                f79 f79Var5 = this.R;
                                if (f79Var5 != null) {
                                    f79Var5.S1(true);
                                }
                            }
                        } else if (i == j38.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                TLRPC.UserFull b2 = getMessagesController().b2(this.h1);
                                if (b2 != null) {
                                    this.z2 = b2;
                                }
                                C4();
                                c0();
                                h79 h79Var4 = this.a;
                                if (h79Var4 != null && h79Var4.g0()) {
                                    this.a.post(new fj6(this, (byte) 22));
                                    return;
                                }
                                e99 e99Var5 = this.d;
                                if (e99Var5 != null) {
                                    e99Var5.f();
                                }
                            }
                        } else if (i == j38.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.I2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                mv6 mv6Var = this.F1;
                                if (mv6Var != null && (chatParticipant = (TLRPC.ChatParticipant) mv6Var.f(longValue5)) != null) {
                                    chatParticipant.setRank(longValue5, str);
                                }
                                TLRPC.ChannelParticipant channelParticipant = this.K2;
                                if (channelParticipant != null && channelParticipant.user_id == longValue5) {
                                    channelParticipant.rank = str;
                                }
                                while (true) {
                                    ArrayList arrayList2 = this.c5;
                                    if (i3 < arrayList2.size()) {
                                        ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                                        i3++;
                                    } else {
                                        cn.Z3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        q79 q79Var4 = this.i0;
                        if (q79Var4 != null) {
                            q79Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, this.o2));
                        }
                        t79 t79Var4 = this.y0;
                        if (t79Var4 != null) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null) {
                                t79Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.y2;
                            if (chatFull8 != null) {
                                t79Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (hh2.R(pq7.v1(this.currentAccount).N0(Long.valueOf(this.i1)))) {
            getMessagesController().R1().j(a(), new ap0((byte) 21), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        m06 m06Var = this.u0;
        if (m06Var != null && m06Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        m06 m06Var = this.u0;
        if ((m06Var == null || dialog != m06Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final TLRPC.Chat e() {
        return this.I2;
    }

    @Override
    public final boolean e0() {
        return this.D1;
    }

    public final void e2(int i, View view) {
        boolean z;
        g76 K = g76.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, xo6.M0(2131751690, null), new fj6(this, (byte) 5), z);
        K.b(2131232131, xo6.M0(2131751258, null), new fj6(this, (byte) 6), false);
        K.b(2131232123, xo6.M0(2131745882, null), new ds7(this, i, (byte) 11), true);
        K.c0();
    }

    public final void e3(ValueAnimator valueAnimator, float f, boolean z) {
        int i;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.Y1 = floatValue;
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
        this.X1 = (int) ((1.0f - floatValue) * f5);
        this.b.setTranslationY(floatValue * f);
        this.S.setTranslationY(f * this.Y1);
        this.a.setTranslationY((1.0f - this.Y1) * f5);
        this.a.setScaleX(1.0f - ((1.0f - this.Y1) * 0.01f));
        this.a.setScaleY(1.0f - ((1.0f - this.Y1) * 0.01f));
        this.a.setAlpha(this.Y1);
        boolean z2 = true;
        k3(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.Y1);
        this.b.setScaleX((this.Y1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.Y1 * 0.05f) + 1.0f);
        this.S.setAlpha(1.0f - f2);
        this.b0.setAlpha(f2);
        this.i0.setAlpha(f2);
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        s79 s79Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        s79Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            c5b c5bVar = this.X0;
            if (c5bVar.J.getWidth() != 0 && !c5bVar.e.isFocused()) {
                c5bVar.e.requestFocus();
                cn.I3(c5bVar.e);
            }
        }
        FrameLayout searchContainer = this.X0.getSearchContainer();
        int i2 = 8;
        if (this.Y1 < 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        searchContainer.setVisibility(i);
        if (this.Y1 > 0.5f) {
            i2 = 0;
        }
        c5b c5bVar2 = this.W0;
        if (c5bVar2 != null) {
            c5bVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        c5b c5bVar3 = this.W0;
        if (c5bVar3 != null) {
            c5bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        if6 if6Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            f69 f69Var = this.d0;
            boolean z = this.J1;
            f69Var.e = z;
            if (z && this.M1 == 2 && (if6Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * if6Var.getHeight());
                this.d0.setAlpha(this.W1);
                f69 f69Var2 = this.d0;
                f69Var2.x = cn.M(74.0f);
                f69Var2.setTranslationY(this.a.getMeasuredWidth());
                f69Var2.invalidate();
            } else {
                f69Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - cn.M(f);
                float min = Math.min(cn.M(74.0f), M - f2);
                f69 f69Var3 = this.d0;
                f69Var3.x = min;
                f69Var3.setTranslationY(M - min);
                f69Var3.invalidate();
            }
            ImageView imageView = this.S0;
            if (imageView != null && imageView.getTag() != null) {
                this.d0.getClass();
                if (this.S0.getVisibility() == 0) {
                    this.S0.setVisibility(8);
                }
                if (this.S0.getTag() instanceof t7) {
                    ((t7) this.S0.getTag()).setAlpha(1.0f);
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final boolean f2(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.z2;
            if (userFull == null) {
                userFull = getMessagesController().b2(f.id);
            }
            if (userFull != null) {
                String M0 = xo6.M0(2131751690, null);
                String M02 = xo6.M0(2131743640, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = la8.r0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = xo6.M0(2131746226, null);
                        M02 = xo6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = userFull.business_location.address;
                        M0 = xo6.M0(2131746221, null);
                        M02 = xo6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = uwc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = xo6.M0(2131746239, null);
                        M02 = xo6.M0(2131743111, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = xo6.M0(2131746857, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.k0(this.z2.birthday);
                        M02 = xo6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = xo6.M0(2131753675, null);
                    }
                }
                g76 K = g76.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232435, xo6.M0(2131746217, null), new fj6(this, (byte) 8), false);
                    }
                    K.b(2131232228, xo6.M0(2131746219, null), new fj6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new r98((byte) 24, this, M02, str), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, xo6.M0(2131746225, null), new fj6(this, (byte) 11), false);
                    K.b(2131232123, xo6.M0(2131746224, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131752706, null);
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                        @Override
                                        public final void y(ef efVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() {
                                        @Override
                                        public final void y(ef efVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, xo6.M0(2131746220, null), new fj6(this, (byte) 12), false);
                    K.b(2131232123, xo6.M0(2131746218, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131752706, null);
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                        @Override
                                        public final void y(ef efVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() {
                                        @Override
                                        public final void y(ef efVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, xo6.M0(2131746181, null), new fj6(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, xo6.M0(2131746207, null), new fj6(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, xo6.M0(2131746286, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = xo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = xo6.M0(2131753672, null);
                                        alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = xo6.M0(2131746243, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = xo6.M0(2131746244, null);
                                        alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, xo6.M0(2131745882, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = xo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = xo6.M0(2131753672, null);
                                        alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = xo6.M0(2131746243, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = xo6.M0(2131746244, null);
                                        alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(userFull.personal_channel_id));
                        if (N0 != null && hh2.K(N0, false) != null) {
                            K.b(2131232118, xo6.M0(2131746242, null), new l49(this, N0, (byte) 9), false);
                        }
                        K.b(2131232131, xo6.M0(2131746245, null), new fj6(this, (byte) 9), false);
                        K.b(2131232123, xo6.M0(2131745882, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = xo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = xo6.M0(2131753672, null);
                                        alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = xo6.M0(2131746243, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = xo6.M0(2131746244, null);
                                        alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() {
                                            @Override
                                            public final void y(ef efVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                        tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().m2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, xo6.M0(2131746238, null), new fj6(this, (byte) 14), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void f3() {
        ij7.b(getParentActivity(), this.currentAccount, a(), true, null, new fj6(this, (byte) 23), this.D0);
    }

    public final void f4() {
        int i;
        if (this.c1 != null && this.d1 != null) {
            TLRPC.UserFull userFull = this.z2;
            if (userFull == null && this.y2 == null) {
                i = 0;
            } else if (userFull != null) {
                i = userFull.ttl_period;
            } else {
                i = this.y2.ttl_period;
            }
            this.w0.b(i);
            this.d1.u(i);
        }
    }

    public final boolean g2() {
        vp9 vp9Var;
        View view;
        if ((this.M0 || (!cn.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !cn.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                vp9Var = null;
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
                h79 h79Var = this.a;
                View I = h79Var.I(view);
                if (I != null) {
                    vp9Var = h79Var.W(I);
                }
                if (vp9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(vp9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), m93.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, kv1 kv1Var) {
        xz5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            m31.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        n29 n29Var = new n29(this, this.currentAccount, user, null, null, this.D0);
        kv1Var.getLocationOnScreen(new int[2]);
        n29Var.p2 = kv1Var.m0;
        n29Var.q2 = kv1Var.n0;
        n29Var.t2 = kv1Var.getScaleX();
        n29Var.r2 = kv1Var.getLeft();
        n29Var.s2 = kv1Var.getTop();
        n29Var.u2 = kv1Var;
        Drawable rightDrawable = kv1Var.getRightDrawable();
        pn pnVar = this.J;
        if (rightDrawable == pnVar && pnVar != null) {
            Drawable drawable = pnVar.f[0];
            if (drawable instanceof rn) {
                n29Var.t2 *= 0.98f;
                TLRPC.Document document = ((rn) drawable).e;
                if (document != null) {
                    yg0 yg0Var = new yg0(getParentActivity());
                    q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = xz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && fi7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = xz5.b(document);
                        str = "160_160";
                    }
                    xz5 xz5Var = b;
                    String str2 = str;
                    yg0Var.setLayerNum(7);
                    yg0Var.setRoundRadius(cn.M(4.0f));
                    yg0Var.k(xz5Var, str2, xz5.c(y, document), "140_140", d, document);
                    if (((rn) this.J.f[0]).c()) {
                        yg0Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        n29Var.w2 = fi7.m1(document);
                    } else {
                        n29Var.w2 = fi7.m1(document);
                    }
                    n29Var.v2 = yg0Var;
                    n29Var.y2 = true;
                }
            }
        }
        showDialog(n29Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            f79 f79Var = this.R;
            if (f79Var != null && f79Var.isAttachedToWindow()) {
                M = cn.M(232.0f) - (this.a.getMeasuredHeight() - this.R.getY());
            } else {
                M = cn.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            fp0 fp0Var = this.e6;
            fp0Var.a(z, true);
            float f = fp0Var.e;
            this.H5.setTranslationY(cn.Y1(f, cn.M(60.0f), 0));
            this.H5.setAlpha(f);
            FrameLayout frameLayout = this.H5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            w51 w51Var = w51.x;
            if (w51Var != null) {
                w51Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ao0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final h8c getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        m30 m30Var = new m30(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        f79 f79Var = this.R;
        if (f79Var != null) {
            arrayList.addAll(f79Var.getThemeDescriptions());
        }
        arrayList.add(new p9c(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        arrayList.add(new p9c(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (o9c) null, l8c.X7));
        arrayList.add(new p9c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.fi));
        arrayList.add(new p9c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.gi));
        arrayList.add(new p9c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hi));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.r6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.i6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.o6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.p6));
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"detailTextView"}, (Drawable[]) null, (o9c) null, l8c.t6));
        int i = l8c.Bi;
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.xi;
        arrayList.add(new p9c(this.a, 131072, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.zi;
        arrayList.add(new p9c(this.a, 196608, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 131072, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.a, 196608, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.a, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, l8c.h6));
        boolean z = this.j6;
        kv1 kv1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new p9c(kv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (o9c) null, l8c.xj));
            arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (o9c) null, l8c.X5));
            return arrayList;
        }
        arrayList.add(new p9c(kv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (o9c) null, l8c.ji));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (o9c) null, l8c.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return l8c.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        h8c h8cVar = this.D0;
        if (h8cVar != null) {
            drawable = h8cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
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
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(chatParticipant.user_id));
                if (a2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (hh2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str2 = channelParticipant.rank;
                        boolean z15 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z15 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        z4 = z3;
                        getMessagesController().a2(Long.valueOf(chatParticipant.user_id));
                        z8 = hh2.w(4, this.I2);
                        if (hh2.w(25, this.I2) && (!z6 || ((!z15 && channelParticipant.can_edit) || z4))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z15 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z8 = false;
                            z9 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && hh2.h(this.I2)) {
                            z9 = true;
                        }
                        if (hh2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z15) || channelParticipant.can_edit)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        chat = this.I2;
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
                        TLRPC.Chat chat2 = this.I2;
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!hh2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        TLRPC.Chat chat3 = this.I2;
                        z8 = chat3.creator;
                        if ((hh2.w(25, chat3) && (!z6 || ((!z17 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && hh2.h(this.I2))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        chat = this.I2;
                        z10 = chat.creator;
                        str = str3;
                        z11 = z16;
                        z12 = z17;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!hh2.h(chat) && (!z6 || !hh2.w(25, this.I2))) {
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
                        e79 e79Var = new e79(this, channelParticipant2, a2, chatParticipant, z11, str);
                        String str4 = str;
                        boolean z18 = z11;
                        if (view.getParent() instanceof uo9) {
                            drawable = ((uo9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        g76 K = g76.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, xo6.M0(2131745154, null), new h69(this, a2, (byte) 0), !z4);
                        if (!z4 && (z8 || z9 || z10 || z13)) {
                            K.k();
                        }
                        if (!z6 && TextUtils.isEmpty(str4)) {
                            i = 2131231913;
                        } else {
                            i = 2131231911;
                        }
                        int i4 = i;
                        if (z6) {
                            i2 = 2131751225;
                        } else if (TextUtils.isEmpty(str4)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751198;
                        }
                        K.l(i4, xo6.M0(i2, null), new wb7(this, a2, str4, z6, z12), z9);
                        if (z18) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745100;
                        }
                        K.l(2131232064, xo6.M0(i3, null), new aq8(e79Var, (byte) 25), z8);
                        K.l(2131232291, xo6.M0(2131752483, null), new tz7(this, channelParticipant2, chatParticipant, a2, e79Var, (byte) 11), z10);
                        K.m(2131232343, new l49(this, chatParticipant, (byte) 6), xo6.M0(2131748694, null), z13, true);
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

    public final void h2() {
        TLRPC.Chat chat = this.I2;
        if (chat != null && chat.megagroup) {
            TLRPC.ChatFull chatFull = this.y2;
            if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants != null) {
                for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = this.y2.participants.participants.get(i);
                    this.F1.k(chatParticipant.user_id, chatParticipant);
                }
            }
        }
    }

    public final void h3(boolean z) {
        boolean z2;
        boolean c0 = hh2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        el.r(this, false, chat, null, false, z2, z, !c0, new g69(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        ws5 ws5Var = this.W6;
        if (ws5Var != null) {
            float f = 0.0f;
            ws5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ws5Var.getPaddingLeft()));
            float W1 = cn.W1(this.p2, this.q2);
            ws5 ws5Var2 = this.W6;
            ws5Var2.setTranslationY(((this.f.getY() + (-ws5Var2.getPaddingBottom())) - cn.M(24.0f)) + cn.Y1(W1, cn.M(6.0f), -cn.M(12.0f)));
            this.W6.i(or2.f(W1, this.X6, 1342177280));
            if (this.T1 >= cn.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.Y6;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.W6.animate();
            this.Y6 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            j19.u(animate.alpha(f), m93.g, 200L);
        }
    }

    public final boolean i2() {
        hx5 hx5Var;
        if (this.M1 != 0 && (hx5Var = this.parentLayout) != null && hx5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof yx1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void i4() {
        if (getParentActivity() != null && this.Y0 != null) {
            if (getUserConfig().p()) {
                this.Y0.setIcon(2131231875);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231876);
            drawable.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new zl8(drawable, drawable2, cn.M(1.0f), -cn.M(1.0f)));
        }
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.t2;
    }

    @Override
    public final boolean isLightStatusBar() {
        int u0;
        if (!this.t2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.D()) {
                u0 = l8c.u0(l8c.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                fq7 fq7Var = this.B6;
                if (fq7Var != null) {
                    u0 = fq7Var.d(l8c.I.o());
                } else {
                    u0 = l8c.u0(l8c.m8, this.D0);
                }
            } else {
                u0 = l8c.u0(l8c.X5, this.D0);
            }
            if (or2.h(u0) > 0.699999988079071d) {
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

    public final void j2() {
        if (this.a == null) {
            return;
        }
        float f = ds1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = cn.V1(this.y6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final boolean j3() {
        if (getMessagesController().R1().J(a()) && !this.t1) {
            return true;
        }
        return false;
    }

    public final void j4() {
        k4(this.A6);
    }

    @Override
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        int i = 0;
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            return 0;
        }
        return cn.M(74 + ((this.T4 || this.U4) ? 25 : 25));
    }

    public final void k3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float W1;
        yg0 currentItemView;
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
        kv1 kv1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float Q1 = Q1();
        p4();
        h79 h79Var = this.a;
        if (h79Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) h79Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            h79 h79Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            h79Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (hh2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.d0.o(2, z2);
            }
            I4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = cn.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (xyb.f(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - cn.M(21.0f));
            if (!this.J1) {
                zb9 zb9Var = this.x0;
                if (zb9Var != null) {
                    f12 = -cn.M(29.0f);
                    s28 s28Var = zb9Var.n;
                    if (s28Var != null && s28Var.c) {
                        f12 = s28Var.e.centerY();
                    }
                } else {
                    f12 = -cn.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = cn.m;
                } else {
                    i6 = 0;
                }
                this.e2 = cn.V1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - cn.M(21.0f)), Q1);
            } else {
                this.e2 = translationY;
            }
            if (this.J1) {
                f = this.V1;
            } else {
                f = this.T1;
            }
            float f13 = r2;
            if (f <= f13 && !this.t2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float x = yz6.x(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = x;
                f3 = 18.0f;
                this.f2 = (cn.V1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                t79 t79Var = this.y0;
                if (t79Var != null) {
                    t79Var.invalidate();
                }
                vb9 vb9Var = this.z0;
                if (vb9Var != null) {
                    vb9Var.invalidate();
                }
                float min = Math.min(cn.O(2000.0f), Math.max(cn.O(1100.0f), Math.abs(this.m2))) / cn.O(1100.0f);
                k2();
                boolean z3 = this.s2;
                int i8 = j38.A4;
                float[] fArr = this.q2;
                if (z3 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            c5b c5bVar = this.W0;
                            if (!K2) {
                                c5bVar.S(21);
                            } else {
                                c5bVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        c5b c5bVar2 = this.X0;
                        if (c5bVar2 != null) {
                            c5bVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        j38.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = cn.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        t79 t79Var2 = this.y0;
                        if (t79Var2 != null && !t79Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new mg4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(m93.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new u79(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = cn.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight2 + i3, (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
                            this.a.S0 = false;
                        }
                        this.s6 = this.f.getTranslationY();
                        this.t6 = this.r.getTranslationY();
                        this.n2.start();
                        this.r0.setAlpha(0.0f);
                        this.r0.setVisibility(0);
                        try {
                            this.b0.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                    ViewGroup.LayoutParams layoutParams3 = this.r0.getLayoutParams();
                    int i9 = layoutParams3.height;
                    layoutParams3.width = this.a.getMeasuredWidth();
                    float f14 = currentActionBarHeight + f;
                    int i10 = (int) f14;
                    layoutParams3.height = i10;
                    if (i9 != i10) {
                        this.r0.requestLayout();
                    }
                    if (!this.n2.isRunning()) {
                        if (this.J1 && this.M1 == 2) {
                            f4 = (-(1.0f - this.W1)) * cn.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(cn.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - k2()) - cn.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(u2(cn.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f14 - k2()) - cn.O(10.0f)) - this.r.getBottom()) + f4));
                        h4();
                    }
                } else {
                    if (this.t2) {
                        this.t2 = false;
                        j38.e().k(i8, Boolean.TRUE);
                        u4(true);
                        c5b c5bVar3 = this.W0;
                        if (c5bVar3 != null) {
                            c5bVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        c5b c5bVar4 = this.X0;
                        if (c5bVar4 != null) {
                            c5bVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        fArr[0] = cn.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(m93.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z4) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(l8c.u0(l8c.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof dzc;
                            q79 q79Var = this.i0;
                            if (z5) {
                                q79Var.e0 = false;
                            } else {
                                q79Var.e0 = true;
                                q79Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new u79(this, (byte) 5));
                        this.i0.setForegroundAlpha(1.0f);
                        this.b0.setVisibility(0);
                        this.r0.setAlpha(0.0f);
                        this.n2.start();
                        this.S1 = false;
                        try {
                            this.b0.performHapticFeedback(3, 1);
                        } catch (Exception unused2) {
                        }
                    }
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    ValueAnimator valueAnimator2 = this.n2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        E3();
                        this.f.setTranslationY(this.i2);
                        this.r.setTranslationX(u2(this.j2, this.R6));
                        this.r.setTranslationY(v2(this.k2));
                        h4();
                    }
                }
            }
            boolean z6 = this.J1;
            if (z6 && this.M1 == 2) {
                float f15 = this.y6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = cn.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (cn.p * 21.0f));
                this.f.setPivotY(kv1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = cn.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                t79 t79Var3 = this.y0;
                if (t79Var3 != null) {
                    t79Var3.setExpandProgress(1.0f);
                }
                vb9 vb9Var2 = this.z0;
                if (vb9Var2 != null) {
                    vb9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(cn.V1(f15, 0.0f, this.W1));
                this.b0.setTranslationY(cn.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - cn.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                q79 q79Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                q79Var2.L = f16;
                q79Var2.M = f17;
                q79Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = l8c.u0(l8c.p8, this.D0);
                }
                aVar.L(or2.f(this.W1, u0, -1), false);
                cca ccaVar = this.O;
                if (ccaVar != null) {
                    ccaVar.b(or2.f(this.W1, l8c.u0(l8c.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = or2.f(this.W1, l8c.u0(l8c.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                g93 g93Var = this.M;
                if (g93Var != null) {
                    g93Var.a(this.W1);
                    this.f.invalidate();
                }
                g93 g93Var2 = this.N;
                if (g93Var2 != null) {
                    g93Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams4.width = (int) cn.V1(cn.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams4.height = (int) cn.V1(cn.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f <= f13) {
                if (z6) {
                    this.f2 = cn.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    zb9 zb9Var2 = this.x0;
                    if (zb9Var2 != null) {
                        f5 = zb9Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = cn.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                f69 f69Var = this.d0;
                if (f69Var != null) {
                    if (this.J1) {
                        f69Var.setAlpha(this.W1);
                    } else {
                        f69Var.setAlpha(f6);
                    }
                }
                t79 t79Var4 = this.y0;
                if (t79Var4 != null) {
                    t79Var4.invalidate();
                }
                vb9 vb9Var3 = this.z0;
                if (vb9Var3 != null) {
                    vb9Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (vb9Var3.s != l) {
                        vb9Var3.s = l;
                        vb9Var3.invalidate();
                    }
                }
                if (this.J1) {
                    f7 = cn.V1(y2(0), 1.12f, Q1);
                } else {
                    f7 = (0.12f * Q1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.n2;
                    u79 u79Var = this.q6;
                    valueAnimator4.removeListener(u79Var);
                    this.n2.addListener(u79Var);
                } else {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M = (((this.f2 * 100.0f) / 42.0f) * cn.M(42.0f)) - cn.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + M);
                    this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + M);
                    this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                    this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + M);
                    this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                    this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                    this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                    this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = cn.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight());
                if (this.J1) {
                    f8 = this.W1;
                } else {
                    f8 = Q1;
                }
                float f18 = (O * f8) + floor;
                this.i2 = rl4.z(1.0f, this.W1, 0.0f, (cn.M(7.0f) * Q1) + cn.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(cn.p * 11.0f)) * Q1) + f18 + cn.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - cn.M(109.0f)) + cn.M(48.0f);
                } else {
                    f9 = -cn.O(46.0f);
                }
                r99 r99Var = this.U6;
                if (r99Var != null) {
                    r99Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.J1) {
                    f10 = cn.V1(y2(1), 1.0f, Q1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                l3(0, Q1, false);
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f19 = measuredWidth2 / f2;
                float min2 = f19 - (((Math.min(this.f.getExactWidth(), layoutParams5.width) * f7) * 0.5f) + layoutParams5.leftMargin);
                float f20 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                if (!this.E5 && this.r.getExactWidth() <= (f20 - this.r.getPaddingLeft()) - this.r.getPaddingRight()) {
                    f11 = this.r.getPaddingLeft();
                } else {
                    f11 = 0.0f;
                }
                float min3 = f19 - ((Math.min(this.r.getExactWidth(), f20) * 0.5f) + (layoutParams.leftMargin + f11));
                this.h2 = min2;
                this.j2 = min3;
                this.R6 = f11;
                if (this.J1) {
                    min2 = cn.V1(z2(f9, 0, this.f), min2, Q1);
                    min3 = cn.V1(z2(f9, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        s79 s79Var = this.r;
                        s79Var.setTranslationY(((1.0f - Q1) * x2()) + s79Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (cn.S1()) {
                    i4 = cn.M(490.0f);
                } else {
                    i4 = cn.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - cn.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                h4();
            }
            ValueAnimator valueAnimator6 = this.n2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                l3(0, Q1, true);
            }
        }
        n4(currentActionBarHeight);
        if (Q1 >= 1.0f) {
            this.i0.setAlpha(1.0f);
        }
    }

    public final void k4(float f) {
        int U0;
        fq7 fq7Var = this.B6;
        if (fq7Var != null) {
            U0 = or2.f(0.25f, fq7Var.m(l8c.I.o()), -1);
        } else {
            U0 = cn.U0(this.i6, 1.0f, l8c.u0(l8c.ii, this.D0), l8c.u0(l8c.xj, this.D0));
        }
        int f2 = or2.f(f, U0, -1);
        int i = l8c.xj;
        int f3 = or2.f(Math.max(this.i6, this.R5), f2, l8c.u0(i, this.D0));
        pn pnVar = this.J;
        if (pnVar != null) {
            pnVar.k(Integer.valueOf(f3));
        }
        pn pnVar2 = this.K;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(or2.f(this.i6, or2.f(f, U0, -1711276033), l8c.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof dzc) {
            return ((dzc) imageReceiver.s()).a.a();
        }
        return cn.p(this.i0.getImageReceiver().m());
    }

    public final void l3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l3(int, float, boolean):void");
    }

    public final void l4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final pn m2(long j) {
        if (this.K == null) {
            pn pnVar = new pn(cn.M(17.0f), 2, this.f, false);
            this.K = pnVar;
            int M = cn.M(1.0f);
            pnVar.M = 0;
            pnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar2 = this.K;
        if (i != 0) {
            pnVar2.j(j, false);
        } else {
            pnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (!this.t1 && hh2.c0(this.I2)) {
            h58 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new ij2(notificationsController, -this.i1, new y69(this, (byte) 0), (byte) 6));
        }
    }

    public final void n2(boolean z) {
        mv6 mv6Var;
        final int i;
        if (!this.E1 && (mv6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (mv6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
            tLMethod_channels_getParticipants.channel = getMessagesController().i1(this.i1);
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            if (!z) {
                i2 = this.F1.m();
            }
            tLMethod_channels_getParticipants.offset = i2;
            tLMethod_channels_getParticipants.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.o7;
                    cn.h3(new j69(ProfileActivity.this, tL_error, tLObject, tLMethod_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 != null) {
            if (this.v2 && !pq7.N2(a2)) {
                if (this.n1 && !z) {
                    getMessagesController().y5(new fj6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                el.r(this, false, chat, a2, z2, true, false, true, new a79(this, a2));
            } else if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (d61.a(this)) {
                    d61.d(this, false).j();
                }
            } else if (this.o1) {
                el.g0(this, this.h1, a2, null, this.H2, false, null, new ei1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = xo6.M0(2131753646, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(xo6.a0("AreYouSureBlockContact2", null, 2131754072, j03.m(0, a2.first_name, a2.last_name)));
                alertDialog$Builder.j(xo6.M0(2131753647, null), new g69(this, (byte) 10));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        g99 g99Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((g99Var = this.Q) != null && (valueAnimator = g99Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        t99 t99Var = this.g1;
        if (t99Var != null) {
            t99Var.I.setTranslate(0.0f, this.e2 - t99Var.y);
            t99 t99Var2 = this.g1;
            RadialGradient radialGradient = t99Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(t99Var2.I);
            }
            this.g1.invalidate();
        }
        l4();
        e4();
        x4();
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.M1 == 0) {
            return true;
        }
        return false;
    }

    public final pn o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            pn pnVar = new pn(cn.M(24.0f), 2, this.f, false);
            this.J = pnVar;
            if (this.K0) {
                pnVar.a();
            }
        }
        if (this.J.d()) {
            z = false;
        }
        this.I = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(w2(), z);
                this.J.m(false, z);
            } else {
                this.J.j(tL_emojiStatus.document_id, z);
                this.J.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(w2(), z);
                this.J.m(false, z);
            } else {
                this.I = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.J.j(tL_emojiStatusCollectible.document_id, z);
                this.J.m(true, z);
            }
        } else {
            this.J.g(w2(), z);
            this.J.m(false, z);
        }
        j4();
        return this.J;
    }

    public final void o3(boolean z) {
        boolean z2 = false;
        if (this.h1 != 0) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
            if (a2 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                d8d.m(a2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            fh2 h1 = getMessagesController().h1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (h1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    d96.z0(getParentActivity(), -chat.id, accountInstance, new kl8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            d8d.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        zb9 zb9Var = this.x0;
        float f = 1.0f;
        if (z) {
            zb9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            zb9 zb9Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            zb9Var2.setVisibility(i);
        } else {
            zb9Var.setHideProgress(this.g2);
        }
        t79 t79Var = this.y0;
        if (t79Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = cn.V1(1.0f, 0.0f, cn.B1(f2, 0.0f, 0.5f));
            }
            t79Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        f79 f79Var;
        yza yzaVar;
        if (super.onBackPressed(z)) {
            f79 f79Var2 = this.R;
            if (f79Var2 != null && (yzaVar = f79Var2.z0) != null && yzaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (f79Var2 != null && f79Var2.u0()) {
                if (z) {
                    if (this.R.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = xo6.M0(2131745837, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131745838, null);
                            alertDialog$Builder.j(xo6.M0(2131751329, null), new g69(this, (byte) 6));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (f79Var = this.R) != null && f79Var.r1) {
                if (z) {
                    f79Var.E(true);
                }
            } else {
                return this.actionBar.isEnabled();
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(0, true);
        }
        super.onBecomeFullyHidden();
        this.J6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        K4();
        this.J6 = true;
        a2();
        if (this.M0 && !this.A5 && (view = this.fragmentView) != null) {
            this.A5 = true;
            this.g5 = true;
            view.requestLayout();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.onConfigurationChanged(configuration);
        }
        I2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - r2());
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
        h79 h79Var = this.a;
        if (h79Var != null) {
            h79Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.R0();
        }
        s1b s1bVar = this.U;
        if (s1bVar != null) {
            s1bVar.b(this);
        }
        s1b s1bVar2 = this.U;
        if (s1bVar2 != null) {
            s1bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.s);
        getNotificationCenter().n(this, j38.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.z5);
        getNotificationCenter().n(this, j38.F1);
        getNotificationCenter().n(this, j38.e0);
        getNotificationCenter().n(this, j38.E5);
        getNotificationCenter().n(this, j38.O5);
        getNotificationCenter().n(this, j38.o3);
        getNotificationCenter().n(this, j38.o5);
        getNotificationCenter().n(this, j38.E3);
        getNotificationCenter().n(this, j38.I3);
        getNotificationCenter().n(this, j38.g4);
        getNotificationCenter().n(this, j38.J3);
        getNotificationCenter().n(this, j38.A1);
        getNotificationCenter().n(this, j38.l3);
        getNotificationCenter().n(this, j38.M3);
        getNotificationCenter().n(this, j38.c4);
        getNotificationCenter().n(this, j38.d4);
        j38.e().n(this, j38.r4);
        r79 r79Var = this.r0;
        if (r79Var != null) {
            r79Var.K();
        }
        ha9 ha9Var = this.q0;
        if (ha9Var != null) {
            ha9Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, j38.u1);
            getNotificationCenter().n(this, j38.N);
            getNotificationCenter().n(this, j38.c0);
            getNotificationCenter().n(this, j38.a0);
            getNotificationCenter().n(this, j38.i0);
            getNotificationCenter().n(this, j38.F0);
            getNotificationCenter().n(this, j38.G0);
            getNotificationCenter().n(this, j38.m0);
            j38.e().n(this, j38.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            j38.e().n(this, j38.K5);
            getNotificationCenter().n(this, j38.v3);
            getNotificationCenter().n(this, j38.V);
            getNotificationCenter().n(this, j38.i1);
            getNotificationCenter().n(this, j38.x2);
            getNotificationCenter().n(this, j38.d1);
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setImageDrawable(null);
        }
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.c();
        }
        w79 w79Var = this.h5;
        if (w79Var != null) {
            w79Var.c();
        }
        v99 v99Var = this.C2;
        if (v99Var != null && this.B2) {
            v99Var.b(true);
            this.C2 = null;
        }
        m91 m91Var = this.M5;
        if (m91Var != null) {
            this.M5 = null;
            cn.g3(m91Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(0, true);
        }
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.i();
        }
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.h();
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.w();
            i0b i0bVar = f79Var.M;
            if (i0bVar != null) {
                i0bVar.e = false;
                if (i0bVar.c != null) {
                    i0bVar.a.onPause();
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
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.j(i, strArr, iArr);
        }
        if (i != 101 && i != 102) {
            if (i == 103 && this.I2 != null) {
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
                    fh2 h1 = getMessagesController().h1(this.i1, false, null);
                    TLRPC.Chat chat = this.I2;
                    if (h1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    d8d.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                d8d.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 == null) {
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
            TLRPC.UserFull userFull = this.z2;
            if (userFull != null && userFull.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            d8d.m(a2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        d8d.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User a2;
        x79 x79Var;
        super.onResume();
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.U0 = true;
            u1b u1bVar = f79Var.n;
            if (u1bVar != null) {
                u1bVar.f();
            }
            n1b n1bVar = f79Var.s;
            if (n1bVar != null) {
                n1bVar.f();
            }
            o1b o1bVar = f79Var.r;
            if (o1bVar != null) {
                o1bVar.X(false);
            }
            for (int i = 0; i < f79Var.b0.length; i++) {
                f79Var.O(i);
            }
            i0b i0bVar = f79Var.M;
            if (i0bVar != null) {
                i0bVar.e = true;
                if (i0bVar.c != null) {
                    i0bVar.a.onResume();
                }
            }
        }
        I2();
        e99 e99Var = this.d;
        if (e99Var != null) {
            this.f5 = true;
            e99Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (x79Var = this.X) != null && x79Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.k();
            setParentActivityTitle(xo6.M0(2131745048, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            setParentActivityTitle(kv1Var.getText());
        }
        if (this.h1 != 0 && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null && a2.photo == null && this.T1 >= r2()) {
            this.n2.cancel();
            float[] fArr = this.q2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            L3(1.0f);
            this.r0.setVisibility(8);
            this.T1 = r2();
            this.s2 = false;
            this.c.g1(0, r2() - this.a.getPaddingTop());
        }
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(l8c.u0(l8c.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        v4b v4bVar;
        if (z && (v4bVar = this.simpleActionBar) != null) {
            v4bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        yeb yebVar = this.W;
                        if (yebVar != null) {
                            yebVar.setParentExpanded(0.0f);
                        }
                        f69 f69Var = this.d0;
                        if (f69Var != null) {
                            f69Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        lc9 lc9Var = this.f0;
                        if (lc9Var != null) {
                            lc9Var.setParentExpanded(0.0f);
                        }
                    }
                    this.J1 = false;
                    T1();
                    if (this.L1) {
                        Y1(true);
                    }
                }
                if (!this.A5) {
                    this.A5 = true;
                    this.g5 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.b5);
            x79 x79Var = this.X;
            if (x79Var != null && x79Var.getVisibility() == 0) {
                this.X.setVisibility(8);
                this.X.setBackground(null);
            }
        }
        this.K1 = false;
        V1();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        x79 x79Var = this.X;
        if (x79Var != null && x79Var.getVisibility() == 0) {
            x79 x79Var2 = this.X;
            if (z) {
                x79Var2.setAlpha(1.0f - f);
            } else {
                x79Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        r99 r99Var;
        ImageView imageView;
        f69 f69Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (f69Var = this.d0) != null) {
            ArrayList arrayList = f69Var.a;
            if (f69Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    c69 c69Var = (c69) arrayList.get(i);
                    vj9 vj9Var = c69Var.k;
                    if (vj9Var != null) {
                        if (c69Var.a == 15) {
                            vj9Var.I(14);
                        } else {
                            vj9Var.I(0);
                        }
                        c69Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.S0) != null && imageView.getTag() != null && (this.S0.getTag() instanceof t7)) {
            ((t7) this.S0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.M1 != 0 && this.P1 && !this.t2) {
                this.J1 = true;
                if (!z) {
                    float[] fArr = this.r6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.r6 = fArr;
                    }
                    this.I1 = this.T1;
                    fArr[0] = this.b0.getScaleX();
                    this.r6[1] = this.b0.getTranslationX();
                    this.r6[2] = this.b0.getTranslationY();
                    f69 f69Var2 = this.d0;
                    if (f69Var2 != null) {
                        this.r6[3] = f69Var2.getAlpha();
                    }
                    vb9 vb9Var = this.z0;
                    if (vb9Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = vb9Var.r;
                        fArr2[5] = vb9Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = r99Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    ws5 ws5Var = this.W6;
                    if (ws5Var != null) {
                        ws5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{j38.r, j38.s, j38.Y, j38.Z, j38.G0, j38.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{j38.r, j38.s, j38.Y, j38.Z, j38.A4}, this.b5, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.m5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    public final void p2(float[] fArr) {
        View view = this.z0;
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

    public final void p3() {
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && uwc.c(userFull)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                y50.w(xo6.a0(null, null, 2131743188, km3.s(a())), d61.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            ys5.h.a();
        }
        showDialog(new c95(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            wga wgaVar = this.c0;
            if (wgaVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                wgaVar.invalidate();
            }
        }
    }

    public final int q2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new f57(this, z, zArr, (byte) 16), new vh(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        j38.e().k(j38.R4, new Object[0]);
    }

    public final void q4() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            if (k2 > 0) {
                a = qhf.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = qhf.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.R5;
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
            this.R5 = f;
            kv1 kv1Var = this.f;
            if (kv1Var != null) {
                kv1Var.setTextColor(this.U5);
            }
            s79 s79Var = this.r;
            if (s79Var != null) {
                s79Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                j38.e().k(j38.A4, Boolean.TRUE);
            }
            t99 t99Var = this.g1;
            if (t99Var != null) {
                t99Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        t4();
        s4();
    }

    public final int r2() {
        return k2() + s2();
    }

    public final void r3(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.r3(android.view.View, float, float, boolean):void");
    }

    public final void r4() {
        int i;
        f79 f79Var = this.R;
        if (f79Var != null && this.n6 != 0) {
            int i2 = 0;
            if (f79Var.isAttachedToWindow()) {
                if (this.P5) {
                    i = cn.M(44.0f);
                } else {
                    i = 0;
                }
                int max = Math.max(0, this.R.getTopPanelShift()) + i;
                if (this.R.getParent() == this.a) {
                    i2 = Math.max(0, max - Math.max(0, (int) this.R.getY()));
                } else {
                    i2 = max;
                }
            }
            int i3 = this.n6 + i2;
            R3(i3, this.S5);
            R3(i3, this.l6);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        if (k2() == 0) {
            return cn.M(168.0f);
        }
        return cn.M(152.0f);
    }

    public final void s3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
                if (a2 != null) {
                    if (this.J2 != null && (userFull = this.z2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, uwc.p(a2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", uwc.p(a2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                if (N0 != null) {
                    TLRPC.ChatFull chatFull = this.y2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, hh2.K(N0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", hh2.K(N0, false));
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
            startActivityForResult(Intent.createChooser(intent, xo6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            f79 f79Var = this.R;
            int i = 0;
            if (f79Var != null && f79Var.getParent() == this.a && this.R.isAttachedToWindow()) {
                z = true;
            } else {
                z = false;
            }
            float max = Math.max(Math.min(this.R5, this.d6), this.i6);
            View view = this.S5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.S5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.l6;
            if (!z) {
                max = 0.0f;
            }
            view2.setAlpha(max);
            if (z) {
                this.l6.setTranslationY(-(this.R.getY() + this.a.getY()));
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        m06 m06Var = this.u0;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
    }

    public void setAvatarAnimationProgress(float f) {
        int u0;
        int u02;
        int u03;
        int i;
        this.o2 = f;
        this.W1 = f;
        V1();
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(cn.V1(z2(cn.M(2.0f), 2, this.actionBar.getBackButton()), cn.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            f69 f69Var = this.d0;
            if (f69Var != null) {
                f69Var.setParentExpanded(f);
            }
            N3(f);
            lc9 lc9Var = this.f0;
            if (lc9Var != null) {
                lc9Var.setParentExpanded(f);
            }
            yeb yebVar = this.W;
            if (yebVar != null) {
                yebVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(cn.M(48.0f) - (cn.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            h8c h8cVar = this.D0;
            int[][] iArr = le0.L;
            u0 = l8c.u0(l8c.U6, h8cVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = l8c.u0(l8c.m8, this.D0);
        }
        this.g1.setBackgroundColor(or2.f(f, or2.p(i2, 0), u0));
        rdc rdcVar = this.p0;
        int f2 = or2.f(f, i2, u0);
        rdcVar.k = true;
        rdcVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            h8c h8cVar2 = this.D0;
            int[][] iArr2 = le0.L;
            u02 = l8c.u0(l8c.a8, h8cVar2);
        }
        this.actionBar.L(or2.f(this.W1, l8c.u0(l8c.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = l8c.u0(l8c.ei, this.D0);
        }
        int u04 = l8c.u0(l8c.u8, this.D0);
        kv1 kv1Var = this.f;
        if (kv1Var != null && this.M1 != 2) {
            kv1Var.setTextColor(or2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = l8c.u0(l8c.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            h8c h8cVar3 = this.D0;
            int[][] iArr3 = le0.L;
            u03 = l8c.u0(l8c.b8, h8cVar3);
        }
        if (zArr[0]) {
            i = l8c.ja;
        } else {
            i = l8c.v8;
        }
        int u05 = l8c.u0(i, this.D0);
        s79 s79Var = this.r;
        if (s79Var != null && this.M1 != 2) {
            s79Var.setTextColor(or2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        h8c h8cVar4 = this.D0;
        int[][] iArr4 = le0.L;
        int u06 = l8c.u0(l8c.j8[le0.d(j)], h8cVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = le0.c(j2);
        if (u06 != c) {
            this.t0.g(or2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(or2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        y89 y89Var = this.x6;
        if (y89Var != null) {
            y89Var.invalidate();
        }
        if (a() > 0) {
            q79 q79Var = this.i0;
            if (q79Var != null) {
                q79Var.setProgressToStoriesInsets(this.W1);
            }
            t79 t79Var = this.y0;
            if (t79Var != null) {
                t79Var.setProgressToStoriesInsets(this.W1);
            }
            vb9 vb9Var = this.z0;
            if (vb9Var != null) {
                vb9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(hx5 hx5Var) {
        super.setParentLayout(hx5Var);
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.h();
            this.b2 = null;
        }
        if (hx5Var != null && hx5Var.getParentActivity() != null) {
            this.b2 = new da4(hx5Var.getParentActivity().getWindow(), new g69(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        long j = ((dt7) arrayList.get(0)).a;
        Bundle m = ax2.m("scrollToTopOnResume", true);
        if (km3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (km3.D(j)) {
            m.putLong("user_id", j);
        } else if (km3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, gq3Var, null, null)) {
            return false;
        }
        j38 notificationCenter = getNotificationCenter();
        int i3 = j38.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new yx1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(cqa.g(getMessagesController().a2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            eqa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float t2() {
        return Math.max(this.R5, this.i6);
    }

    public final void t3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.P3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.i1);
            bundle.putLong("user_id", this.h1);
            presentFragment(new mh9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (uwc.c(this.z2)) {
                y50.w(xo6.a0(null, null, 2131743188, km3.s(this.h1)), d61.b0(this), 2131624012, 36);
            } else {
                showDialog(new c95(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            ba9 ba9Var = this.a6;
            if (ba9Var != null) {
                float t2 = t2();
                if (ba9Var.m != t2) {
                    ba9Var.m = t2;
                    ba9Var.b();
                }
            }
            int f = or2.f(t2(), this.T5, l8c.u0(l8c.A6, this.D0));
            if (this.W5 != f) {
                this.W5 = f;
                this.simpleActionBar.c0(f, false);
            }
            int i = this.Y5.i();
            if (this.c6 != i) {
                this.c6 = i;
                this.simpleActionBar.g0();
            }
        }
    }

    public final float u2(float f, float f2) {
        float f3;
        float f4;
        this.Q6 = f;
        this.S6 = f2;
        byte b = this.M1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.W1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.o2;
        }
        float l = Utilities.l(f3);
        yeb yebVar = this.W;
        if (yebVar != null) {
            f4 = yebVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + rl4.z(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        vj9 vj9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
                if (a2 == null) {
                    a2 = hwc.h(this.currentAccount).f();
                }
                if (a2 != null) {
                    m06 m06Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m06Var.n(z, new fj6(this, (byte) 26), new fr8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    f69 f69Var = this.d0;
                    if (f69Var != null) {
                        c69 i = f69.i(14, f69Var.a);
                        if (i != null && (vj9Var = i.k) != null) {
                            vj9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    c5c c5cVar = this.Q2;
                    if (c5cVar != null) {
                        c5cVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            y3();
            return;
        }
        z3();
    }

    public final void u4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        f79 f79Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((f79Var = this.R) == null || !f79Var.u0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            c5b c5bVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(c5bVar, z3, z);
            c5b c5bVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(c5bVar2, z4, z);
            c5b c5bVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(c5bVar3, z5, z);
            f79 f79Var2 = this.R;
            if (f79Var2 != null && f79Var2.h != null && f79Var2.h0(f79Var2.getClosestTab()) && !this.R.u0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            c5b c5bVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(c5bVar4, z2, z7);
            f79 f79Var3 = this.R;
            if (f79Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (f79Var3.f2 != z10) {
                    f79Var3.f2 = z10;
                    f79Var3.B(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    public final float v2(float f) {
        float f2;
        this.T6 = f;
        byte b = this.M1;
        float f3 = 0.0f;
        if (b == 2) {
            f2 = 1.0f;
        } else if (this.W1 < 1.0f && b != 0) {
            f2 = 0.0f;
        } else {
            f2 = this.o2;
        }
        float l = Utilities.l(f2);
        if (this.W != null) {
            f3 = this.W.getVisibilityFactor() * cn.M(3.0f);
        }
        return rl4.z(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = ax2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        ep5 ep5Var = new ep5(m);
        TLRPC.ChatFull chatFull = this.y2;
        ep5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            mv6 mv6Var = new mv6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                mv6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            ep5Var.N = mv6Var;
        }
        ep5Var.y = new g69(this, (byte) 9);
        presentFragment(ep5Var);
    }

    public final void v4() {
        TLRPC.User a2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (uwc.p(a2) != null) {
                z = true;
            } else {
                z = false;
            }
            c8 c8Var = this.a1;
            if (z) {
                i = 2131231922;
            } else {
                i = 2131231923;
            }
            c8Var.setIcon(i);
            c8 c8Var2 = this.a1;
            if (z) {
                i2 = 2131746181;
            } else {
                i2 = 2131746180;
            }
            c8Var2.setText(xo6.M0(i2, null));
            c8 c8Var3 = this.Z0;
            if (uwc.p(a2) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final g93 w2() {
        g93 g93Var = this.N;
        if (g93Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(l8c.u0(l8c.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            g93 g93Var2 = new g93(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = g93Var2;
            return g93Var2;
        }
        return g93Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new nc(getParentActivity(), this.currentAccount, new i69(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            h79 h79Var = this.a;
            if (!h79Var.K) {
                return;
            }
            h79Var.post(new ad8((byte) 3, this, z));
        } else {
            q89 q89Var = new q89(this);
            q89Var.a = this.R2;
            q89Var.e(q89Var.b);
            ArrayList arrayList = q89Var.d;
            arrayList.clear();
            ArrayList arrayList2 = q89Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            q89Var.f = this.F4;
            q89Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            q89Var.e(q89Var.c);
            try {
                v28.a(q89Var, true).c(this.d);
            } catch (Exception e) {
                tk4.g(e, true);
                this.d.f();
            }
            int i = this.F6;
            if (i >= 0) {
                this.c.g1(i, this.G6 - this.a.getPaddingTop());
            }
            cn.Z3(this.a);
        }
    }

    @Override
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        ec2 r;
        p5b titleTextView;
        q22 q22Var = this.v5;
        if (q22Var != null && q22Var.r() != null && this.f != null && this.r != null && (titleTextView = (r = this.v5.r()).getTitleTextView()) != null && (r.getSubtitleTextView() instanceof p5b)) {
            p5b p5bVar = (p5b) r.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (c6d.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (c6d.c(p5bVar, A2, rectF)) {
                    return ((rectF.top + p5bVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
                }
                return 0.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void x3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.x3(boolean):void");
    }

    public final void x4() {
        int i;
        if (this.f0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.J1;
            if (z && this.M1 == 2 && this.b0 != null) {
                this.f0.setAlpha(this.W1);
                this.f0.f(cn.M(74.0f) + this.a.getMeasuredWidth(), k2() - cn.M(74.0f));
                return;
            }
            if (z) {
                this.f0.setAlpha(this.W1);
            }
            float f = i2;
            float M = this.T1 + f + cn.M(74.0f);
            float min = Math.min(k2(), M - f);
            this.f0.f(M - min, min - cn.M(74.0f));
        }
    }

    @Override
    public final void y() {
        this.a.E0(0);
    }

    public final float y2(int i) {
        View subtitleTextView;
        p5b p5bVar;
        q22 q22Var = this.v5;
        if (q22Var != null && !(q22Var instanceof yx1) && q22Var.r() != null) {
            ec2 r = this.v5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                p5bVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                p5bVar = this.r;
            }
            float textSize = p5bVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof p5b) && textSize > 0.0f) {
                return ((p5b) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void y3() {
        TLRPC.User a2;
        if (this.h1 != 0 && !i2() && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null && !(a2 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!cn.S1() && z) {
                    j38 notificationCenter = getNotificationCenter();
                    int i = j38.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                yx1 yx1Var = new yx1(bundle);
                x57 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.q1();
                yx1Var.ja = document;
                yx1Var.ka = false;
                presentFragment(yx1Var, z);
                if (cn.S1() && !this.M0) {
                    finishFragment();
                }
            }
        }
    }

    public final void y4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.y4(boolean):void");
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        q22 q22Var = this.v5;
        if (q22Var != null && ((!(q22Var instanceof yx1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            ec2 r = this.v5.r();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.v5).getActionBar();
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
                View A2 = A2();
                RectF rectF = this.z6;
                if (c6d.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (c6d.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void z3() {
        TLRPC.ChatFull chatFull = this.y2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.y2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new yx1(bundle));
            }
        }
    }

    public final void z4(boolean z) {
        int i;
        TLRPC.UserStatus userStatus;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        TLRPC.ChatFull chatFull = this.y2;
        if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z2 = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
            if (z2 && chatFull.participants_count > 200) {
                this.F2 = chatFull.online_count;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < this.y2.participants.participants.size()) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (a2 != null && (userStatus = a2.status) != null && ((userStatus.expires > currentTime || a2.id == getUserConfig().e()) && a2.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
            if (a2 != null) {
                if (a2.bot) {
                    i = -110;
                } else if (a2.self) {
                    i = 50000 + currentTime;
                } else {
                    TLRPC.UserStatus userStatus2 = a2.status;
                    if (userStatus2 != null) {
                        i = userStatus2.expires;
                    }
                }
                i2 = yz6.e(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = yz6.e(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new pq1(arrayList, (byte) 1))));
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (z && this.d != null && this.F4 > 0) {
            cn.Z3(this.a);
        }
        if (this.R != null && this.V4 != -1) {
            if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
                this.R.n1(this.G2, this.y2);
            }
        }
    }

    @Override
    public final void K() {
    }

    @Override
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
