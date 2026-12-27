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
import android.widget.CompoundButton;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements a38, tp3, l1b, d06, i0b, kw6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = an.M(16.0f);
    public View A0;
    public boolean A1;
    public aa9 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final m79 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public k89 B5;
    public aq7 B6;
    public final Paint C0;
    public boolean C1;
    public r99 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public krd D0;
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
    public oz5 F0;
    public fv6 F1;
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
    public nn J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public nn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public tj9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public z71[] L5;
    public final int[] L6;
    public x83 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public g91 M5;
    public float M6;
    public x83 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public uba O;
    public boolean O0;
    public boolean O1;
    public oz5 O2;
    public int O3;
    public int O4;
    public z71 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public c99 Q;
    public boolean Q0;
    public boolean Q1;
    public hod Q2;
    public int Q3;
    public int Q4;
    public final c89 Q5;
    public float Q6;
    public a79 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public hmb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public u4b T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public k1b U;
    public u4b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public n99 U6;
    public boolean V;
    public u4b V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public u99 V6;
    public seb W;
    public u4b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ns5 W6;
    public u79 X;
    public u4b X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public jo0 X5;
    public int X6;
    public qj9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final qs8 Y5;
    public Boolean Y6;
    public qj9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public k79[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public c79 a;
    public ns5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public x99 a6;
    public int a7;
    public oo9 b;
    public af6 b0;
    public ImageView b1;
    public x94 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public f79 c;
    public pga c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public b99 d;
    public a69 d0;
    public s90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public m99 e;
    public fq7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final bp0 e6;
    public int e7;
    public dv1 f;
    public hc9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public w79 f6;
    public final ab5 f7;
    public q99 g0;
    public p99 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final go0 g7;
    public String h;
    public yo h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public t79 h5;
    public AnimatorSet h6;
    public vi0 h7;
    public n79 i0;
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
    public zn5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public i5b k5;
    public final s79 k6;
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
    public hr2 m7;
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
    public vwd p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public da9 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final r79 q6;
    public p79 r;
    public o79 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public tj9 s;
    public e99 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public je0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public e06 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public zp3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public j22 v5;
    public final float[] v6;
    public AnimatorSet w;
    public vwd w0;
    public boolean w1;
    public nt0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public vb9 x0;
    public int x1;
    public or0 x2;
    public int x3;
    public int x4;
    public t89 x5;
    public v89 x6;
    public Drawable y;
    public q79 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public final s79 y5;
    public float y6;
    public rb9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public final a89 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, k1b k1bVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new m79(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new fv6();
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
        this.y5 = new s79(this, (byte) 0);
        this.z5 = new a89(this);
        if (pxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new c89(this, (byte) 0);
        this.Y5 = new qs8(this, (byte) 3);
        this.d6 = 1.0f;
        this.e6 = new bp0(0, new b69(this, (byte) 7), d93.h, 380L, true);
        this.k6 = new s79(this, (byte) 1);
        this.q6 = new r79(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        ab5 ab5Var = new ab5();
        this.f7 = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.g7 = go0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = k1bVar;
        go0Var.g = new bq9(0, false);
    }

    public static float D2(i5b i5bVar) {
        return (i5bVar.getScaleY() * (i5bVar.getTextOffsetY() - i5bVar.getPivotY())) + i5bVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        df dfVar = new df(3, null, activity);
        dfVar.m0 = false;
        dfVar.show();
        Utilities.e.b(new y47(dfVar, z, activity, (byte) 17));
    }

    public static boolean L2(wb2 wb2Var) {
        if ((wb2Var.getSubtitleTextView() instanceof i5b) && O2((i5b) wb2Var.getSubtitleTextView())) {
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

    public static boolean O2(i5b i5bVar) {
        CharSequence text = i5bVar.getText();
        if (text != null && i5bVar.getMeasuredWidth() > 0 && i5bVar.getPaint().measureText(text.toString()) > (i5bVar.getMaxTextWidth() - i5bVar.getPaddingLeft()) - i5bVar.getPaddingRight()) {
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
            if (ipe.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                rn0.b(new sd0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(u4b u4bVar, boolean z, boolean z2) {
        int i;
        if (g19.B(u4bVar)) {
            u4bVar.Y(z, z2);
        } else if (u4bVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            u4bVar.setVisibility(i);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, krd krdVar) {
        int u0 = ord.u0(i, krdVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        xn4 xn4Var = new xn4(9);
        xn4Var.w = str;
        if (xn4Var.c != null) {
            xn4Var.c = null;
            xn4Var.a();
        }
        xn4Var.f = u0;
        xn4Var.n = false;
        spannableStringBuilder.setSpan(xn4Var, 0, spannableStringBuilder.length(), 0);
        xn4[] xn4VarArr = (xn4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xn4.class);
        if (xn4VarArr != null) {
            for (xn4 xn4Var2 : xn4VarArr) {
                xn4Var2.getClass();
                xn4Var2.f = ord.u0(i, krdVar);
                xn4Var2.r = i;
                xn4Var2.s = krdVar;
                xn4Var2.n = true;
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

    @Override
    public final boolean A() {
        return false;
    }

    public final View A2() {
        zp3 zp3Var = this.u5;
        if (zp3Var != null && zp3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.G();
    }

    public final void A3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                e89 e89Var = new e89(3, (byte) 0);
                e89Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().C1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                e89Var.Y0 = false;
                e89Var.O0(new vh7(mfe.w0, tL_message, false, false));
                presentFragment(e89Var);
                return;
            }
            boolean z2 = a41.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        p79 p79Var = this.r;
        if (p79Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (p79Var.o(charSequence, !this.J1) && this.fragmentView != null) {
                k3(false);
            }
        }
    }

    public final float B2() {
        if (this.W != null) {
            return this.W.getVisibilityFactor() * an.M(22.0f);
        }
        return 0.0f;
    }

    public final void B3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        x79 x79Var = new x79(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        x79Var.b1 = new y79(this, i, chatParticipant, z, zArr);
        presentFragment(x79Var);
    }

    public final void B4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B4(boolean):void");
    }

    public final int C2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && yg2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            if (j3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return an.M(f);
        }
        return an.M(50.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().O3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof rx1) {
                    finishFragment();
                    ((rx1) eVar).e0.R1(null, str, false, false);
                }
            }
        } else {
            zp3 zp3Var = new zp3(null);
            zp3Var.s2 = str;
            presentFragment(zp3Var);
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
        oo9 oo9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        oo9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            rb9Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        q79 q79Var = this.y0;
        if (q79Var != null) {
            q79Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        u4b u4bVar = this.W0;
        if (u4bVar != null) {
            u4bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        q79 q79Var2 = this.y0;
        if (q79Var2 != null) {
            q79Var2.setAlpha(1.0f);
        }
        rb9 rb9Var2 = this.z0;
        if (rb9Var2 != null) {
            rb9Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        p79 p79Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        p79Var.setAlpha(f);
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

    @Override
    public final fb5 E() {
        return getBaseSimpleGlass().f();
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
            i = an.m;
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

    public final i5b F2() {
        j22 j22Var;
        i5b titleTextView;
        if (this.M1 != 2 && (j22Var = this.v5) != null && j22Var.r() != null && (titleTextView = this.v5.r().getTitleTextView()) != null) {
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
            V1 = w50.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            V1 = an.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((an.O(8.0f) + (an.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (ayb.f(f, 1.0f, currentActionBarHeight, i) - (an.p * 21.0f))));
        this.i2 = (an.M(7.0f) * f) + an.M(1.3f) + O;
        this.k2 = (((float) Math.floor(an.p * 11.0f)) * f) + O + an.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.y0 != null || this.z0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = an.m;
            } else {
                f = 0.0f;
            }
            int M = an.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            q79 q79Var = this.y0;
            boolean z3 = false;
            if (q79Var != null) {
                float x = xr1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - q79Var.j0) <= 0.1f && Math.abs(menuPillLeft - q79Var.k0) <= 0.1f && Math.abs(x - q79Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                q79Var.j0 = right;
                q79Var.k0 = menuPillLeft;
                if (z) {
                    q79Var.q0.f(true, menuPillLeft);
                }
                q79Var.l0 = x;
                if (z2) {
                    q79Var.invalidate();
                }
            }
            rb9 rb9Var = this.z0;
            if (rb9Var != null) {
                float x2 = xr1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - rb9Var.y) > 0.1f || Math.abs(menuPillLeft - rb9Var.H) > 0.1f || Math.abs(x2 - rb9Var.I) > 0.1f) {
                    z3 = true;
                }
                rb9Var.y = right;
                rb9Var.H = menuPillLeft;
                if (z) {
                    rb9Var.L.f(true, menuPillLeft);
                }
                rb9Var.I = x2;
                rb9Var.K = s2 + x2;
                if (z3) {
                    rb9Var.invalidate();
                }
            }
        }
    }

    public final x83 G2() {
        int i;
        float f;
        x83 x83Var = this.M;
        if (x83Var == null) {
            this.y = ord.O1.getConstantState().newDrawable().mutate();
            this.L = ord.P1.getConstantState().newDrawable().mutate();
            aq7 aq7Var = this.B6;
            if (aq7Var != null) {
                boolean o = aq7Var.o(ord.I.o());
                aq7 aq7Var2 = this.B6;
                if (o) {
                    i = aq7Var2.k();
                } else {
                    i = aq7Var2.i();
                }
                if (ord.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = ord.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = an.U0(this.i6, 1.0f, a, ord.u0(ord.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(an.U0(this.i6, 1.0f, -1, ord.u0(ord.X5, this.D0)), mode);
            }
            x83 x83Var2 = new x83(new kr2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = x83Var2;
            return x83Var2;
        }
        return x83Var;
    }

    public final void G3() {
        c79 c79Var = this.a;
        if (c79Var != null && this.c != null && c79Var.getChildCount() > 0 && !this.H6) {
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
            u79 u79Var = this.X;
            if (u79Var != null && (u79Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(gr2.p(ord.u0(ord.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = an.U0(f, 1.0f, ord.u0(ord.ii, this.D0), ord.u0(ord.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = ord.u0(ord.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = ord.u0(ord.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = ord.u0(ord.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            hr2 hr2Var = this.m7;
            if (hr2Var != null) {
                hr2Var.y = ord.u0(ord.fk, this.D0);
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
            mk4.g(e, true);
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
                zh6 zh6Var = new zh6(getParentActivity(), 2, 0.6f);
                zh6Var.a = this.V4;
                zh6Var.p = -this.a.getPaddingTop();
                this.c.v0(zh6Var);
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
        if (this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && yg2.y(13, this.I2) && this.y2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        an.Y3(this.b1, z, 0.8f, true, this.A5);
    }

    @Override
    public final boolean I() {
        return false;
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
            an.a3(getParentActivity(), this.classGuid);
            an.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            rb9Var.setActive(!z);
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
        u4b u4bVar = this.W0;
        if (u4bVar != null) {
            u4bVar.setVisibility(i);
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
        ofFloat.addListener(new d89(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            an.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(d93.f);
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
        tj9 tj9Var = this.s;
        if (tj9Var != null && tj9Var.getVisibility() != 8) {
            tj9 tj9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = an.m;
            } else {
                i2 = 0;
            }
            tj9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - an.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (yg2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    tj9 tj9Var3 = this.s;
                    if (z3) {
                        tj9Var3.setTag(null);
                    } else {
                        tj9Var3.setTag(0);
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
                        this.w.addListener(new r79(this, (byte) 3));
                        this.w.start();
                    } else {
                        tj9 tj9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        tj9Var4.setScaleX(f);
                        tj9 tj9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        tj9Var5.setScaleY(f2);
                        tj9 tj9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        tj9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        q79 q79Var = this.y0;
        if (q79Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - an.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = an.m;
            } else {
                i = 0;
            }
            q79Var.m0 = measuredWidth;
            q79Var.o0 = z3;
            q79Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            q79Var.invalidate();
        }
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = an.m;
            }
            rb9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        if (this.h1 != 0 && getMessagesController().E0().f(this.h1)) {
            return true;
        }
        return false;
    }

    public final void J4() {
        uya uyaVar;
        pza pzaVar;
        pj6 pj6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        p99 p99Var = this.g1;
        if (p99Var != null) {
            p99Var.a(this.B6, true);
        }
        p79 p79Var = this.r;
        if (p79Var != null) {
            if (p79Var.getTag() instanceof Integer) {
                u06 = ord.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = ord.u0(ord.v8, this.D0);
            }
            this.r.setTextColor(gr2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        n99 n99Var = this.U6;
        float f = -0.1f;
        if (n99Var != null) {
            n99Var.a(gr2.f(this.o2, ord.q1(0.5f, ord.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = ord.u0(ord.p8, this.D0);
            }
            aVar.L(gr2.f(this.i6, u04, ord.u0(ord.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            aq7 aq7Var = this.B6;
            if (aq7Var != null) {
                u05 = 1090519039;
            } else if (aq7Var != null) {
                u05 = 553648127;
            } else {
                u05 = ord.u0(ord.Z7, this.D0);
            }
            aVar2.K(gr2.f(this.i6, u05, ord.u0(ord.t8, this.D0)), false);
        }
        if (this.y != null) {
            aq7 aq7Var2 = this.B6;
            if (aq7Var2 != null) {
                int g = aq7Var2.g();
                boolean o = this.B6.o(ord.I.o());
                aq7 aq7Var3 = this.B6;
                if (o) {
                    i = aq7Var3.k();
                } else {
                    i = aq7Var3.i();
                }
                int f2 = gr2.f(0.4f, g, i);
                if (!ord.I.o()) {
                    f = -0.08f;
                }
                u03 = ord.a(0.1f, f, f2);
            } else {
                u03 = ord.u0(ord.ii, this.D0);
            }
            this.y.setColorFilter(an.U0(this.i6, 1.0f, u03, ord.u0(ord.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = ord.u0(ord.ji, this.D0);
            }
            this.L.setColorFilter(an.U0(this.i6, 1.0f, u02, ord.u0(ord.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        dv1 dv1Var = this.f;
        if (dv1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = ord.u0(ord.ei, this.D0);
            }
            dv1Var.setTextColor(gr2.f(this.o2, gr2.f(this.i6, u0, ord.u0(ord.xj, this.D0)), -1));
        }
        s90 s90Var = this.d1;
        if (s90Var != null && (pj6Var = (pj6) s90Var.e) != null) {
            pj6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = gr2.f(this.W1, ord.u0(ord.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        hc9 hc9Var = this.f0;
        if (hc9Var != null) {
            hc9Var.setColor(this.B6);
        }
        an.e0(this.a, new d69(this, (byte) 3));
        a79 a79Var = this.R;
        if (a79Var != null && (pzaVar = a79Var.z0) != null) {
            pzaVar.updateColors();
        }
        a79 a79Var2 = this.R;
        if (a79Var2 != null && (uyaVar = a79Var2.O) != null) {
            uyaVar.p();
        }
        K4();
        j4();
        q79 q79Var = this.y0;
        if (q79Var != null) {
            q79Var.f(true, true);
        }
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            rb9Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        kq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return kq7.U2(userFull);
    }

    public final void K3() {
        a69 a69Var = this.d0;
        if (a69Var != null) {
            if (this.v1) {
                a69Var.I = (byte) 6;
            } else if (this.t1) {
                a69Var.I = (byte) 5;
            } else if (this.v2) {
                a69Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                a69Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (yg2.T(O0)) {
                    boolean n0 = yg2.n0(O0);
                    a69 a69Var2 = this.d0;
                    if (n0) {
                        a69Var2.I = (byte) 3;
                        return;
                    } else if (yg2.c0(O0)) {
                        a69Var2.I = (byte) 4;
                        return;
                    } else {
                        a69Var2.I = (byte) 1;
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
                int u0 = ord.u0(ord.gi, this.D0);
                int u02 = ord.u0(ord.hi, this.D0);
                int u03 = ord.u0(ord.fi, this.D0);
                if (this.B6 != null && ord.d1(u0)) {
                    u0 = ord.a(0.05f, -0.04f, this.B6.c(false));
                    aq7 aq7Var = this.B6;
                    if (aq7Var != null) {
                        int d = aq7Var.d(ord.I.o());
                        u02 = ord.z(ord.I.o(), ord.u0(ord.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                tj9 tj9Var = this.K6;
                tj9 tj9Var2 = this.s;
                int[] iArr = this.L6;
                if (tj9Var != tj9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = tj9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    kr2 kr2Var = new kr2(mutate, ord.g0(an.M(56.0f), u0, u02), 0, 0);
                    int M = an.M(56.0f);
                    int M2 = an.M(56.0f);
                    kr2Var.e = M;
                    kr2Var.f = M2;
                    this.s.setBackground(kr2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void L(float f) {
        zn5 zn5Var = this.k0;
        if (zn5Var == null) {
            return;
        }
        zn5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void L3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.L3(float):void");
    }

    @Override
    public final void M() {
        H3(false);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.R != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = an.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = s1b.i2;
            int z = qz6.z(6.666f, wi0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = wi0.g(i) + currentActionBarHeight + z;
            this.m6 = g;
            this.R.o1(z, g, wi0.g(this.e7), this.e7 + this.c7);
            if (!this.P5) {
                currentActionBarHeight += an.M(44.0f);
            }
            this.n6 = currentActionBarHeight;
            r4();
            U1();
        }
    }

    public final boolean M2(wb2 wb2Var) {
        String str;
        j22 j22Var = this.v5;
        if (((j22Var instanceof rx1) && !((rx1) j22Var).B4) || !(wb2Var.getSubtitleTextView() instanceof i5b)) {
            return false;
        }
        CharSequence text = ((i5b) wb2Var.getSubtitleTextView()).getText();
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

    public final int N1(int i, Boolean bool) {
        int i2;
        if (this.B6 != null) {
            int u0 = ord.u0(ord.m8, this.D0);
            int f = gr2.f(0.5f, this.B6.m(ord.I.o()), this.B6.n(ord.I.o()));
            if (!ord.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return ord.a(-0.2f, 0.2f, ord.q1(0.7f, f));
                }
                return f;
            }
            boolean o = ord.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = ord.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return ord.z(o, u0, f, i, i2);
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
        x99 x99Var = this.a6;
        if (x99Var != null) {
            x99Var.c(f);
        }
        t4();
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            Float valueOf = Float.valueOf(this.i6);
            s79 s79Var = this.k6;
            s79Var.getClass();
            s79Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                dv1 dv1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = gr2.f(this.o2, ord.u0(ord.ei, this.D0), -1);
                }
                dv1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = gr2.f(this.o2, ord.u0(ord.p8, this.D0), -1);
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
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.setChatInfo(this.y2);
        }
        o79 o79Var = this.r0;
        if (o79Var != null && !this.t1) {
            o79Var.setChatInfo(this.y2);
        }
        q79 q79Var = this.y0;
        if (q79Var != null && (chatFull3 = this.y2) != null) {
            q79Var.setStories(chatFull3.stories);
        }
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            rb9Var.c();
        }
        n79 n79Var = this.i0;
        if (n79Var != null) {
            n79Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = a41.a;
            if (!getMessagesController().U3() && (chatFull2 = this.y2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.Q(38, z);
            a69 a69Var = this.d0;
            if (a69Var != null) {
                a69Var.o(3, z);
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
                    i = an.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - an.M(21.0f));
                this.f2 = an.V1(0.42f, this.r6[0], l);
                this.d2 = an.V1(this.y6, this.r6[1], l);
                this.e2 = an.V1(translationY, this.r6[2], l);
                this.g2 = an.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                seb sebVar = this.W;
                if (sebVar != null) {
                    sebVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                q79 q79Var = this.y0;
                if (q79Var != null) {
                    q79Var.invalidate();
                }
                rb9 rb9Var = this.z0;
                if (rb9Var != null) {
                    rb9Var.r = an.V1(0.0f, this.r6[4], f);
                    this.z0.s = an.V1(0.0f, this.r6[5], l);
                    rb9 rb9Var2 = this.z0;
                    rb9Var2.w = true;
                    rb9Var2.invalidate();
                }
                n99 n99Var = this.U6;
                if (n99Var != null) {
                    n99Var.setAlpha((int) an.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * an.M(42.0f)) - an.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                float V1 = an.V1(y2(0), this.r6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = an.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (an.p * 21.0f)))) + an.M(1.3f);
                float O = an.O(22.7f) + floor;
                this.i2 = an.V1(floor, this.r6[8], l);
                this.k2 = an.V1(O, this.r6[9], l);
                float M2 = (this.y6 - an.M(109.0f)) + an.M(48.0f);
                float V12 = an.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = an.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = an.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = an.m;
                }
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                l3((int) this.r6[10], l, true);
                a69 a69Var = this.d0;
                if (a69Var != null) {
                    a69Var.setAlpha(an.V1(0.0f, this.r6[3], f));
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
                fq7 fq7Var = new fq7(this.currentAccount, a());
                this.e0 = fq7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = fq7Var.c;
                    arrayList.clear();
                    fq7Var.b();
                    arrayList.add(0, fq7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((vh7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((vh7) this.e0.c.get(0));
            }
            showDialog(new y40(getParentActivity(), this.D0));
        }
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.Z6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.Z6 = tL_emojiStatusCollectible;
                ns5 ns5Var = this.W6;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Y6 = null;
                    this.W6 = new ns5(getParentActivity(), 3);
                    this.X6 = ord.s(tL_emojiStatusCollectible.center_color | (-16777216), ord.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.W6.setPadding(an.M(4.0f), 0, an.M(4.0f), an.M(2.0f));
                    this.W6.k(ord.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.W6, tzg.c(24.0f, -1));
                    this.W6.x(9.33f);
                    ns5 ns5Var2 = this.W6;
                    Typeface o = an.o();
                    ns5Var2.L.x(o);
                    ns5Var2.N.setTypeface(o);
                    this.W6.v(tL_emojiStatusCollectible.title);
                    ns5 ns5Var3 = this.W6;
                    ns5Var3.d = -1L;
                    ns5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    ns5 ns5Var4 = this.W6;
                    ns5Var4.getClass();
                    ns5Var4.H = an.O(4.0f);
                    ns5Var4.I = an.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new p69(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < an.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    ns5 ns5Var5 = this.W6;
                    Objects.requireNonNull(ns5Var5);
                    an.i3(new oi(ns5Var5, (byte) 7), 6000L);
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
                    if (yg2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new rx1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!i2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new rx1(bundle2), false);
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
                zs9.B0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                df dfVar = new df(3, this.D0, getParentActivity());
                dfVar.r(200L);
                kq7.w1(this.currentAccount).S1().j(a(), new ee5(this, dfVar, (byte) 26), true, this.D0);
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
                    y66 K = y66.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, qo6.M0(2131746064, null), new zi6(this, (byte) 28), false);
                    K.b(2131232118, qo6.M0(2131746242, null), new x69(f3, (byte) 0), false);
                    K.b(2131232131, qo6.M0(2131746184, null), new vfb(this, (byte) 1), false);
                    K.o0 = true;
                    K.d0(f - an.M(8.0f), this.d0.getMeasuredHeight() - an.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new jua(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof jie) {
            this.i0.w(null, null, s);
        } else if (s instanceof fo) {
            fo foVar = (fo) s;
            this.i0.w(null, null, foVar);
            if (z) {
                foVar.f(this.i0);
            }
        } else {
            oz5 D = this.r0.D(0);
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
            i = an.m;
        } else {
            i = 0;
        }
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - an.M(21.0f));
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

    public final void R2(Context context, long j, j2c j2cVar) {
        int i = this.currentAccount;
        if (j2cVar == null) {
            lj1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            lj1.S0(context, i, j2cVar, j, this.D0);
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
            kq7.w1(i).U(this.o5, j3);
        } else {
            kq7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        x41 x41Var = new x41(getParentActivity(), this.D0);
        x41Var.h(2131623982, new String[0]);
        x41Var.b.setText(qo6.M0(2131745968, null));
        x51.b0(this).b(x41Var, 1500).j();
    }

    public final void T1() {
        pp9 pp9Var;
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
                    pp9Var = null;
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
                    c79 c79Var = this.a;
                    View I = c79Var.I(view);
                    if (I != null) {
                        pp9Var = c79Var.W(I);
                    }
                    pp9Var = (yn9) pp9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (pp9Var != null) {
                    i = pp9Var.b();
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
                    a = x0h.a((-top) / an.M(12.0f), 0.0f, 1.0f);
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
                    yn9 yn9Var = (yn9) this.a.N(i4);
                    if (yn9Var != null && yn9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new g69(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(d93.f);
                    this.g6.addListener(new r79(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    e38.e().k(e38.A4, Boolean.TRUE);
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

    public final void T2(al2[] al2VarArr) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.o5);
        tLMethod.id = this.n5;
        tLMethod.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new cj2((byte) 4));
        al2 al2Var = al2VarArr[0];
        if (al2Var != null && al2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        x51.b0(this).E(this.D0).j();
    }

    public final void T3(t89 t89Var) {
        if (this.x5 == t89Var) {
            return;
        }
        this.x5 = t89Var;
        an.e0(this.a, new d69(this, (byte) 1));
    }

    @Override
    public final void U(boolean z, boolean z2) {
        zn5 zn5Var = this.k0;
        if (zn5Var == null) {
            return;
        }
        zn5Var.setProgress(0.0f);
    }

    public final void U1() {
        int i;
        a79 a79Var = this.R;
        if (a79Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            a79Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User b2;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        b99 b99Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i >= this.q4 && i < this.r4) {
                qc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                TL_agent.settings settingsVar = E0.d;
                if (settingsVar != null && i2 < settingsVar.keys.size()) {
                    String str = E0.d.keys.get(i2).provider;
                    if (!TextUtils.equals(str, E0.d.active_provider)) {
                        TL_agent.settings settingsVar2 = E0.d;
                        if (settingsVar2 != null) {
                            settingsVar2.active_provider = str;
                            E0.i();
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.provider = str;
                        ConnectionsManager.getInstance(E0.a).sendRequestTyped(tLMethod, new oc((byte) 0), new pc(E0, (byte) 3));
                    }
                }
            } else if (i == this.s4) {
                w3();
            } else if (i == this.W3) {
                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    bw0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new z8e(this, context, e, (byte) 7));
                } else if (b22 != null && b22.bot_can_edit) {
                    presentFragment(new fc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                x51.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (b99Var = this.d) != null) {
                    b99Var.g(i3);
                }
            } else if (i == this.d4) {
                TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                ty2 ty2Var = new ty2(bundle, this.D0);
                ty2Var.S = new v69(this, b23);
                presentFragment(ty2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) dl.f0(getParentActivity(), qo6.M0(2131751431, null), qo6.M0(2131751515, null), qo6.M0(2131751514, null), qo6.M0(2131751521, null), new d69(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = qo6.M0(2131745773, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745794, null);
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                al2[] al2VarArr = new al2[1];
                if (O0 != null && yg2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    al2 al2Var = new al2(1, this.D0, getParentActivity());
                    al2VarArr[0] = al2Var;
                    al2Var.setBackgroundDrawable(ord.L0(false));
                    al2VarArr[0].e(qo6.M0(2131753681, null), "", true, false, false);
                    al2 al2Var2 = al2VarArr[0];
                    if (qo6.a0) {
                        M = an.M(16.0f);
                    } else {
                        M = an.M(8.0f);
                    }
                    if (qo6.a0) {
                        M2 = an.M(8.0f);
                    } else {
                        M2 = an.M(16.0f);
                    }
                    al2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(al2VarArr[0], tzg.o(-1, -2));
                    al2VarArr[0].setOnClickListener(new eg(al2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(qo6.M0(2131745792, null), new il8(this, al2VarArr, (byte) 17));
                alertDialog$Builder.g(qo6.M0(2131752532, null), new lf8((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    qsd.X(textView2, ord.k7, null);
                }
            } else if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.B4) {
                showDialog(dl.S(getParentActivity(), this.H2, this.D0).a);
            } else if (i == this.R3) {
                r3(view, f, f2, false);
            } else if (i == this.W4) {
                getMessagesController().A5(null, this.h1);
                if (x51.a(this)) {
                    x51.d(this, false).j();
                }
            } else if (i == this.e4) {
                et0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                zs9.B0(a(), this);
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
                    showDialog(new it2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
                    showDialog(new it2(this, b2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof b2c) {
                    xp6 xp6Var = new xp6(5);
                    xp6Var.p0 = -this.i1;
                    xp6Var.K0 = (b2c) this.y2.location;
                    presentFragment(xp6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                hk2 hk2Var = new hk2(bundle3);
                hk2Var.J0(this.y2);
                presentFragment(hk2Var);
            } else if (i == this.J4) {
                presentFragment(new hx0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                hk2 hk2Var2 = new hk2(bundle4);
                hk2Var2.J0(this.y2);
                presentFragment(hk2Var2);
            } else if (i == this.L4) {
                this.V0.performClick();
            } else if (i == this.M4) {
                presentFragment(new rv0(0, this.h1));
            } else if (i == this.N4) {
                presentFragment(new rv0(1, this.h1));
            } else if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new elb(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                hk2 hk2Var3 = new hk2(bundle6);
                hk2Var3.J0(this.y2);
                presentFragment(hk2Var3);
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
                presentFragment(new ql6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(dl.R(this, this.D0));
            } else if (i == this.v3) {
                g31.u(getParentActivity(), qo6.M0(2131743689, null));
            } else if (i == this.w3) {
                g31.u(getParentActivity(), qo6.M0(2131746347, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                mk4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = qo6.M0(2131754073, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.X = M02;
                    dfVar2.V = qo6.M0(2131689472, null);
                    alertDialog$Builder2.j(qo6.M0(2131747396, null), new b69(this, (byte) 2));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                    showDialog(dfVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new uh1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new x8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new wib());
            } else if (i == this.k4) {
                presentFragment(new ild());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                b85.c1(false, hm0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                nt0 nt0Var = this.w2;
                if (nt0Var != null) {
                    nt0Var.k(!nt0Var.f(), new g49(this, view, (byte) 8));
                }
            } else if (i == this.botPermissionBiometry) {
                or0 or0Var = this.x2;
                if (or0Var != null) {
                    or0Var.f = true;
                    or0Var.e = !or0Var.e;
                    or0Var.i();
                    ((hod) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                hod hodVar = (hod) view;
                hodVar.setChecked(!hodVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = getMessagesController().s1(this.h1);
                boolean d = hodVar.d();
                tLMethod2.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod2, new pk7(this, r1, (byte) 16));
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
                    presentFragment(new rx1(bundle7));
                }
            } else if (i == this.Y2) {
                u99 u99Var = this.V6;
                if ((u99Var == null || !u99Var.a()) && !f2(i, view)) {
                    rod rodVar = (rod) view;
                    if (rodVar.d.getDrawable() != null) {
                        t3(rodVar.getImageView());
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
            p79 p79Var = this.r;
            if (p79Var == null) {
                alpha = 0.0f;
            } else {
                alpha = p79Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > mfe.h(this.currentAccount).n ? 1 : (this.h1 == mfe.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == mfe.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = an.M(28.0f) * this.M6;
            p79 p79Var2 = this.r;
            if (p79Var2 != null) {
                p79Var2.setTranslationX(u2(this.Q6, this.S6));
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
        n99 n99Var = this.U6;
        if (n99Var != null) {
            n99Var.e = 1.0f - f;
            n99Var.invalidateSelf();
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
        SharedPreferences g1 = kq7.g1();
        if (!an.S1()) {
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
            if (g1.getBoolean("view_animations", true)) {
                this.M1 = i;
            } else if (i == 2) {
                this.q1 = true;
            }
        }
    }

    @Override
    public final void W() {
        k1b k1bVar;
        a79 a79Var = this.R;
        if (a79Var != null && (k1bVar = this.U) != null) {
            a79Var.setNewMediaCounts(k1bVar.c);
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
        seb sebVar = this.W;
        if (sebVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            sebVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        q51 h;
        if (this.N2 == null) {
            int i = 0;
            if (this.t1 && !getMessagesController().T3()) {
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
                    if (j != 0 && (e = pn.e(this.currentAccount, j)) != null && (h = x51.b0(this).h(e, 1, new d69(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(TLRPC.UserFull userFull, aa9 aa9Var, r99 r99Var) {
        boolean z;
        this.z2 = userFull;
        seb sebVar = this.W;
        if (sebVar != null) {
            sebVar.set(userFull.stars_rating);
        }
        q79 q79Var = this.y0;
        if (q79Var != null) {
            q79Var.setStories(this.z2.stories);
        }
        rb9 rb9Var = this.z0;
        if (rb9Var != null) {
            rb9Var.c();
        }
        n79 n79Var = this.i0;
        if (n79Var != null) {
            n79Var.setHasStories(j3());
        }
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.setUserInfo(this.z2);
        }
        aa9 aa9Var2 = this.A2;
        if (aa9Var2 == null) {
            this.A2 = aa9Var;
        } else {
            aa9Var = aa9Var2;
        }
        if (aa9Var == null) {
            aa9Var = new aa9(this.currentAccount);
            this.A2 = aa9Var;
        }
        zi6 zi6Var = new zi6(this, (byte) 25);
        if (aa9Var.c) {
            zi6Var.run();
        } else {
            aa9Var.h.add(zi6Var);
        }
        this.A2.b(this.z2);
        r99 r99Var2 = this.C2;
        if (r99Var2 == null) {
            this.C2 = r99Var;
        } else {
            r99Var = r99Var2;
        }
        boolean z2 = true;
        if (r99Var == null) {
            r99Var = r99.c(this.currentAccount, this.z2, r99Var);
            this.C2 = r99Var;
            if (r99Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (r99Var != null) {
            zi6 zi6Var2 = new zi6(this, (byte) 20);
            if (r99Var.b) {
                zi6Var2.run();
            } else {
                r99Var.h.add(zi6Var2);
            }
        }
        u4b u4bVar = this.W0;
        if (u4bVar != null) {
            TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
            if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            u4bVar.Q(20, z2);
            boolean H2 = H2();
            u4b u4bVar2 = this.W0;
            if (H2) {
                u4bVar2.S(44);
            } else {
                u4bVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean z0 = s1b.z0(this.R.getClosestTab());
        if (i == this.a7 && z0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = z0;
        if (z0) {
            z71[] z71VarArr = this.L5;
            if (i > 0) {
                z71VarArr[0].i(qo6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                z71VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && kq7.w1(this.currentAccount).r5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(qo6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize z2;
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().p4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            lpc lpcVar = (lpc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 800, false, null, false);
            if (lpcVar.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = hk4.z(1000, lpcVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = lpcVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                hk4.I(this.currentAccount);
                File M = hk4.M(y, null, true, true);
                hk4.I(this.currentAccount);
                hk4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String j = ayb.j(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@50_50"), oz5.m(this.currentAccount, 1, b2));
            }
            if (z2 != null && str != null) {
                hk4.I(this.currentAccount);
                new File(str).renameTo(hk4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                hk4.I(this.currentAccount);
                File M2 = hk4.M(y2, null, true, true);
                hk4.I(this.currentAccount);
                hk4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = lpcVar.photo;
                getMessagesStorage().q2(c2, false);
            }
        }
        if (!an.S1() && !this.r2 && this.i0.getImageReceiver().D() && !an.E1()) {
            z = true;
        } else {
            z = false;
        }
        this.s2 = z;
        this.M2 = null;
        this.N2 = null;
        o79 o79Var = this.r0;
        o79Var.L0 = true;
        o79Var.O0 = this.O2;
        o79Var.u1 = null;
        o79Var.v1 = null;
        o79Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(kq7.A5));
        getNotificationCenter().k(e38.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        boolean z;
        int i;
        if (this.s2) {
            if (this.t2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = an.m;
                } else {
                    i = 0;
                }
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, d93.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), d93.h);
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
                this.a.C0(0, (int) (this.T1 - k2()), d93.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, d93.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, d93.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), d93.h);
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
            this.i0.m(oz5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                b99 b99Var = this.d;
                if (b99Var != null) {
                    b99Var.f();
                }
                k3(true);
            }
            o79 o79Var = this.r0;
            oz5 e = oz5.e(this.N2);
            this.O2 = e;
            o79Var.A(e, oz5.e(this.M2));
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
            ?? tLMethod = new TLMethod();
            if (inputFile != null) {
                tLMethod.file = inputFile;
                tLMethod.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod.video = inputFile2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod.video_emoji_markup = videoSize;
                tLMethod.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(tLMethod, new pk7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        k79[] k79VarArr;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new x99(this.glassEngine, baseSimpleGlass);
        jo0 m = r1g.m(this.D0);
        boolean z = this.P5;
        if (z) {
            a79 a79Var = this.R;
            go0 go0Var = this.a6.g;
            cq3 cq3Var = a79Var.G0;
            pza pzaVar = a79Var.z0;
            if (pzaVar != null) {
                eo0 c = go0Var.c(pzaVar, m, false);
                c.s(an.M(18.0f));
                c.r(an.M(6.666f));
                pzaVar.setBlurredBackground(c);
                pzaVar.invalidate();
                if (cq3Var != null) {
                    eo0 c2 = go0Var.c(cq3Var, m, false);
                    c2.s(an.M(24.0f));
                    c2.r(an.M(7.0f));
                    cq3Var.setBlurredBackground(c2);
                    cq3Var.invalidate();
                }
                a79Var.P1 = go0Var;
                a79Var.Q1 = m;
                uya uyaVar = a79Var.O;
                if (uyaVar != null) {
                    uyaVar.k(go0Var, m);
                }
            }
        }
        if (z && (k79VarArr = this.Z5) != null) {
            for (k79 k79Var : k79VarArr) {
                eo0 c3 = this.a6.g.c(k79Var, m, false);
                c3.r(an.M(8.0f));
                c3.s(an.M(22.0f));
                k79Var.setBackground(c3);
            }
        }
        p99 p99Var = this.g1;
        if (p99Var != null) {
            x99 x99Var = this.a6;
            int i = p99Var.L;
            boolean z2 = p99Var.c;
            if (x99Var.j != i || x99Var.k != z2) {
                x99Var.j = i;
                x99Var.k = z2;
                x99Var.b();
            }
        }
        this.a6.c(this.b6);
        a69 a69Var = this.d0;
        if (a69Var != null) {
            a69Var.setGlassFactory(this.a6.c);
        }
        hc9 hc9Var = this.f0;
        if (hc9Var != null) {
            hc9Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        n4b n4bVar = this.simpleActionBar;
        x99 x99Var2 = this.a6;
        go0 go0Var2 = x99Var2.e;
        cb5 cb5Var = x99Var2.f;
        n4bVar.E0 = go0Var2;
        n4bVar.F0 = cb5Var;
        n4bVar.setBackground(null);
        this.X5 = r1g.m(this.D0);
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
        k89 k89Var = this.B5;
        k89Var.addView(this.S5, k89Var.indexOfChild(this.c0), tzg.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new zi6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new s90(context, this.W0.getPopupLayout().getSwipeBack(), new b79(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = ord.u0(ord.h6, this.D0);
            s90 s90Var = this.d1;
            pj6 pj6Var = (pj6) s90Var.e;
            if (pj6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) qo6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) an.P2(qo6.M0(2131753801, null), u0, new f00(s90Var, (byte) 9)));
                pj6Var.setText(spannableStringBuilder);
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
        vwd a = vwd.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, qo6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            q51 Q = x51.b0(this).Q(2131623990, 36, qo6.M0(2131746422, null));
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
        getMessagesStorage().q2(userFull, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = qo6.M0(2131746418, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131746419, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                showDialog(dfVar);
                return;
            }
            return;
        }
        sw2.v(null, 2131743328, x51.b0(this), 2131624012, 36);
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
            zn5 zn5Var = this.k0;
            if (z) {
                zn5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(zn5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new d89(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        zn5 zn5Var2 = this.k0;
        if (z) {
            zn5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        zn5Var2.setAlpha(0.0f);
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
            u99 u99Var = this.V6;
            if (u99Var != null) {
                u99Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            u99 u99Var2 = new u99(this, this.C2);
            this.V6 = u99Var2;
            ((FrameLayout) this.fragmentView).addView(u99Var2, tzg.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        kq7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (yg2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = d96.s1;
        d96.A0(parentActivity, this, x51.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            b99 b99Var = this.d;
            if (b99Var != null) {
                b99Var.f();
            }
        }
        if (eVar instanceof rx1) {
            ((rx1) eVar).lc(false, true);
        }
        return false;
    }

    public final void a4() {
        boolean z;
        d01 d01Var;
        qz0 qz0Var;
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
            d01 j2 = g19.j(getParentActivity(), false, 1, null);
            qz0 qz0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != mfe.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-an.M(14.0f));
            linearLayout.addView(limitPreviewView, tzg.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, tzg.t(-1, -2, 17, 40, -12, 40, 20));
                int i2 = 2;
                pj6[] pj6VarArr = new pj6[2];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2;
                    byte b4 = b3;
                    w41 w41Var = new w41(parentActivity, null, (byte) 6);
                    pj6VarArr[i3] = w41Var;
                    w41Var.setGravity(17);
                    pj6VarArr[i3].setTextSize(1, 12.0f);
                    qsd.X(pj6VarArr[i3], ord.s6, null);
                    qsd.G(pj6VarArr[i3], ord.Rc, null);
                    frameLayout.addView(pj6VarArr[i3], tzg.e(-1, -1, 119));
                    pj6 pj6Var = pj6VarArr[i3];
                    if (i3 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    pj6Var.setAlpha(f);
                    pj6 pj6Var2 = pj6VarArr[i3];
                    if (i3 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    pj6Var2.setScaleX(f2);
                    pj6 pj6Var3 = pj6VarArr[i3];
                    if (i3 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    pj6Var3.setScaleY(f3);
                    i3++;
                    i2 = i4;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i5 = i2;
                final gi7 gi7Var = new gi7(pj6VarArr, (byte) 21);
                if (a() == mfe.h(this.currentAccount).e()) {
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
                    objArr = pj6VarArr;
                    d01Var = j2;
                    qsd.X(pj6VarArr[b5], ord.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(an.X2(qo6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                    } else {
                        CompoundButton compoundButton = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = dm3.k(mfe.w0, a());
                        compoundButton.setText(an.X2(qo6.a0(null, null, 2131744625, objArr2)));
                    }
                    qz0Var = qz0Var2;
                    b2 = b5;
                } else {
                    d01Var = j2;
                    objArr = pj6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = qo6.H(',', "StarRatingFuture", max);
                    String H2 = qo6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i5] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    qz0Var = qz0Var2;
                    spannableStringBuilder.append((CharSequence) an.I2(an.S2(qo6.M0(2131744639, null), -1, i5, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            gi7 gi7Var2 = gi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    gi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    gi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            gi7 gi7Var2 = gi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    gi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    gi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = qo6.H(',', "StarRatingFuturePreview1", max);
                String H4 = qo6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) an.I2(an.S2(qo6.M0(2131744638, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        gi7 gi7Var2 = gi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                gi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                gi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        gi7 gi7Var2 = gi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                gi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                gi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                d01Var = j2;
                qz0Var = qz0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(an.o());
            textView.setGravity(17);
            textView.setText(qo6.M0(2131744620, null));
            textView.setTextSize(1, 20.0f);
            int i6 = ord.A6;
            qsd.X(textView, i6, this.D0);
            linearLayout.addView(textView, tzg.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == mfe.h(this.currentAccount).e()) {
                textView2.setText(an.X2(qo6.M0(2131744621, null)));
                i = 1;
            } else {
                i = 1;
                de9.q(null, null, 2131744651, new Object[]{dm3.k(mfe.w0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            qsd.X(textView2, i6, this.D0);
            linearLayout.addView(textView2, tzg.t(-1, -2, 17, 20, 0, 20, 12));
            x19 x19Var = new x19(parentActivity, this.D0);
            x19Var.a.l(qo6.M0(2131744619, null), false);
            String M0 = qo6.M0(2131744654, null);
            int i7 = ord.xi;
            x19Var.b.setText(qo6.V(null, null, 2131744650, c2(M0, i7, this.D0)));
            x19Var.d.setVisibility(8);
            ImageView imageView = x19Var.c;
            imageView.setImageResource(2131231840);
            krd krdVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            qsd.s(imageView, i6, krdVar, mode);
            linearLayout.addView(x19Var, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x19 x19Var2 = new x19(parentActivity, this.D0);
            x19Var2.a.l(qo6.M0(2131744618, null), false);
            x19Var2.b.setText(qo6.V(null, null, 2131744649, c2(qo6.M0(2131744654, null), i7, this.D0)));
            x19Var2.d.setVisibility(8);
            ImageView imageView2 = x19Var2.c;
            imageView2.setImageResource(2131231904);
            qsd.s(imageView2, i6, this.D0, mode);
            linearLayout.addView(x19Var2, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x19 x19Var3 = new x19(parentActivity, this.D0);
            x19Var3.a.l(qo6.M0(2131744617, null), false);
            String M02 = qo6.M0(2131744652, null);
            if (ord.I.o()) {
                u0 = gr2.f(0.25f, ord.u0(ord.g6, this.D0), -16777216);
            } else {
                u0 = ord.u0(ord.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            xn4 xn4Var = new xn4(9);
            xn4Var.w = M02;
            if (xn4Var.c != null) {
                xn4Var.c = null;
                xn4Var.a();
            }
            xn4Var.f = u0;
            xn4Var.n = false;
            spannableStringBuilder3.setSpan(xn4Var, 0, spannableStringBuilder3.length(), 0);
            x19Var3.b.setText(qo6.V(null, null, 2131744648, spannableStringBuilder3));
            x19Var3.d.setVisibility(8);
            ImageView imageView3 = x19Var3.c;
            imageView3.setImageResource(2131231888);
            qsd.s(imageView3, i6, this.D0, mode);
            linearLayout.addView(x19Var3, tzg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            z71 z71Var = new z71(this.D0, parentActivity, true);
            z71Var.setOnClickListener(new l10(qz0Var, (byte) 1));
            z71Var.i(geb.k2(qo6.M0(2131743337, null)), false, true);
            linearLayout.addView(z71Var, tzg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            d01 d01Var2 = d01Var;
            d01Var2.Q = linearLayout;
            d01Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.E6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.di));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.b8));
        hashSet.add(Integer.valueOf(ord.ki));
        hashSet.add(Integer.valueOf(ord.ei));
        hashSet.add(Integer.valueOf(ord.ad));
        hashSet.add(Integer.valueOf(ord.Z7));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            an.F2(n4bVar);
        }
        b89 b89Var = new b89(this, context, this.D0);
        this.simpleActionBar = b89Var;
        b89Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new pi0(this, (byte) 5));
        boolean z = this.M0;
        n4b n4bVar2 = this.simpleActionBar;
        if (z) {
            n4bVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(qo6.M0(2131746064, null));
        } else {
            n4bVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 4));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(TLRPC.User user, String str, boolean z, boolean z2) {
        gnd.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        gja[] gjaVarArr = new gja[1];
        Rect rect = an.Q;
        dv1 dv1Var = this.f;
        if (dv1Var != null) {
            Drawable rightDrawable = dv1Var.getRightDrawable();
            dv1 dv1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(dv1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(dv1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.c0.getHeight() - rect.centerY())) - an.M(i3);
        Point point = an.q;
        int min = (int) Math.min(an.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = x0h.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        v79 v79Var = new v79(this, this, parentActivity, valueOf, i2, this.D0, i3, gjaVarArr);
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            v79Var.setExpireDateHint(dm3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            v79Var.setSelected(l2);
        } else {
            nn nnVar = this.J;
            if (nnVar != null) {
                Drawable drawable = nnVar.f[0];
                if (drawable instanceof pn) {
                    l = Long.valueOf(((pn) drawable).h());
                    v79Var.setSelected(l);
                }
            }
            l = null;
            v79Var.setSelected(l);
        }
        v79Var.setSaveState(3);
        v79Var.x(this.J, this.f);
        w79 w79Var = new w79(this, v79Var);
        this.f6 = w79Var;
        gjaVarArr[0] = w79Var;
        int[] iArr = new int[2];
        dv1 dv1Var3 = this.f;
        if (dv1Var3 != null) {
            dv1Var3.getLocationOnScreen(iArr);
        }
        gjaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        gjaVarArr[0].a();
    }

    @Override
    public final void c0() {
        int i;
        String str;
        int size;
        int i2;
        a79 a79Var = this.R;
        if (a79Var != null && this.r != null) {
            int closestTab = a79Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(qo6.M0(2131744965, null));
                    } else {
                        U3(qo6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(qo6.G(i2, "Photos", new Object[0]) + ", " + qo6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(qo6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(qo6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(qo6.M0(2131750749, null));
                } else {
                    U3(qo6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(qo6.M0(2131742969, null));
                } else {
                    U3(qo6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(qo6.M0(2131744967, null));
                } else {
                    U3(qo6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(qo6.M0(2131747953, null));
                } else {
                    U3(qo6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(qo6.M0(2131754875, null));
                } else {
                    U3(qo6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(qo6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !s1b.z0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(qo6.G(this.R.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    lp7 N0 = kq7.w1(this.currentAccount).N0(a());
                    if (this.v2) {
                        str = "Bots";
                    } else {
                        str = "Channels";
                    }
                    if (N0 == null) {
                        size = 0;
                    } else {
                        size = N0.b.size() + N0.c;
                    }
                    U3(qo6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    iba J1 = getMessagesController().J1();
                    long a = a();
                    ArrayList arrayList = J1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            hba hbaVar = (hba) arrayList.get(i10);
                            if (hbaVar.a == a) {
                                i = hbaVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(qo6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    uya uyaVar = this.R.O;
                    if (uyaVar != null) {
                        i3 = uyaVar.getGiftsCount();
                    }
                    U3(qo6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(qo6.M0(2131744959, null));
                    } else {
                        U3(qo6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                a79 a79Var2 = this.R;
                if (z) {
                    U3(a79Var2.P(false));
                } else if (a79Var2.X(closestTab) > 0) {
                    U3(qo6.G(this.R.X(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(qo6.M0(2131746189, null));
                }
            }
        }
    }

    public final void c3() {
        kq7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        a79 a79Var = this.R;
        pza pzaVar = a79Var.z0;
        if (a79Var.k1 != null && pzaVar != null) {
            boolean p0 = a79Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = pzaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                e7c Z = s1b.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.R.S1(true);
        this.N5.animate().translationY(an.M(69.0f)).setDuration(180L).setInterpolator(d93.h).withEndAction(new zi6(this, (byte) 18)).start();
        x51.b0(this).Q(2131623990, 36, "Tab order changed.").j();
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
        yw5 yw5Var;
        yw5 yw5Var2;
        LaunchActivity launchActivity;
        px1 px1Var;
        b64 b64Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof rx1) && (px1Var = ((rx1) lastFragment).Na) != null && (b64Var = px1Var.f) != null && (b64Var == null || b64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        n40 n40Var = new n40(this, context, this.D0, (byte) 5);
        boolean z = true;
        n40Var.setForceSkipTouches(true);
        n40Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = ord.u0(ord.Z7, this.D0);
        }
        n40Var.K(u0, false);
        int i = ord.p8;
        n40Var.L(ord.u0(i, this.D0), false);
        n40Var.L(ord.u0(i, this.D0), true);
        n40Var.setCastShadows(false);
        n40Var.setAddToContainer(false);
        n40Var.setClipContent(true);
        if (!this.M0 && (((yw5Var = this.parentLayout) == null || !((ActionBarLayout) yw5Var).b) && ((an.S1() || this.inBubbleMode) && (!an.S1() || this.inBubbleMode || (yw5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || yw5Var2 != launchActivity.u0)))) {
            z = false;
        }
        n40Var.setOccupyStatusBar(z);
        if (this.M0) {
            n40Var.setBackButtonDrawable(new yf0(false));
            n40Var.getBackButton().setTranslationX(an.M(2.0f));
            n40Var.e.setContentDescription(qo6.M0(2131746064, null));
            n40Var.e.setImageResource(2131232516);
            n40Var.e.setColorFilter(ord.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            n40Var.e.setOnClickListener(new f69(this, (byte) 5));
            return n40Var;
        }
        n40Var.setBackButtonDrawable(new yf0(false));
        n40Var.getBackButton().setTranslationX(an.M(2.0f));
        ImageView backButton = n40Var.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
        return n40Var;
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
        krd krdVar;
        Object obj2;
        ?? r5;
        int i4;
        int i5;
        TLRPC.UserFull userFull2;
        float f;
        TLRPC.ChatParticipants chatParticipants;
        px1 px1Var;
        b64 b64Var;
        ord.V(context);
        ?? r0 = 0;
        ord.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof rx1) && (px1Var = ((rx1) lastFragment).Na) != null && (b64Var = px1Var.f) != null && (b64Var == null || b64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new i89(this, context));
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.R0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new k89(this, context);
        go0 go0Var = this.g7;
        go0Var.e(new ipe(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new z71[2];
            this.Z5 = new k79[2];
            int i6 = 0;
            for (int i7 = 2; i6 < i7; i7 = 2) {
                k79[] k79VarArr = this.Z5;
                k79 k79Var = new k79(context);
                k79VarArr[i6] = k79Var;
                eo0 b = getBaseSimpleGlass().c.b(k79Var, new xn0(ord.X5, this.D0));
                b.r(an.M(8.0f));
                b.s(an.M(22.0f));
                k79Var.setBackground(b);
                this.I5[i6] = new FrameLayout(context);
                this.L5[i6] = new z71(context, this.D0);
                this.L5[i6].setRoundRadius(an.M(19.0f));
                this.L5[i6].setUseWrapContent(true);
                this.L5[i6].setPadding(an.M(16.0f), r0, an.M(16.0f), r0);
                if (i6 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new hr2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) qo6.L0(2131744262));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new hr2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) qo6.L0(2131744257));
                    this.L5[i6].h(this.J5, r0);
                } else {
                    this.L5[i6].h(qo6.L0(2131743936), r0);
                }
                k79Var.setOnClickListener(new v0(this, i6, (byte) 21));
                m6h.b(k79Var, 0.02f, 1.2f);
                this.L5[i6].setStateListAnimator(null);
                k79Var.addView(this.L5[i6], tzg.e(-2, -1, 17));
                this.I5[i6].addView(k79Var, tzg.e(-2, 60, 1));
                this.H5.addView(this.I5[i6], tzg.e(-1, -1, 87));
                if (i6 == 1 || !getMessagesController().r5()) {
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
        k1b k1bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        if (userFull3 != null) {
            i2 = userFull3.common_chats_count;
        } else {
            i2 = 0;
        }
        a79 a79Var2 = new a79(this, context, j2, k1bVar, i2, this.G2, this.y2, userFull3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = a79Var2;
        a79Var2.setLayoutParams(new bp9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new hc9(context);
            q99 q99Var = new q99(context);
            this.g0 = q99Var;
            this.f0.setTrailingView(q99Var);
            x99 x99Var = this.a6;
            if (x99Var != null) {
                this.f0.setGlassFactory(x99Var.c);
            }
            this.g0.setOnClickListener(new f69(this, (byte) 3));
            this.f0.setColor(this.B6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new f69(this, (byte) 4));
            this.d0 = new a69(context, an.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new b69(this, (byte) 4));
        }
        t4b E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && b03.r(this.currentAccount).v(7) == null) {
            b03.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            u4b a = E.a(32, 2131232517);
            a.M();
            a.K(new h40(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(qo6.L0(2131745321));
            this.X0.setSearchFieldHint(qo6.L0(2131745321));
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
        u4b a2 = E.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(qo6.L0(2131743060));
        if (this.i1 != 0) {
            this.T0 = E.a(15, 2131232448);
            boolean W = yg2.W(this.I2);
            u4b u4bVar = this.T0;
            if (W) {
                u4bVar.setContentDescription(qo6.L0(2131742892));
            } else {
                u4bVar.setContentDescription(qo6.L0(2131742751));
            }
        } else {
            u4b a3 = E.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(qo6.L0(2131752577));
        }
        if (this.v1) {
            u4b a4 = E.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(qo6.L0(2131751258));
        } else {
            u4b a5 = E.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(qo6.L0(2131751258));
        }
        u4b a6 = E.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new b79(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        qsd.s(imageView, ord.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        an.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, tzg.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(qo6.L0(2131754834));
        this.W0.L(go0Var, r1g.h(this.resourceProvider));
        if (this.a != null && this.u0 != null) {
            int K0 = this.c.K0();
            View m = this.c.m(K0);
            if (m != null) {
                m.getTop();
                this.a.getPaddingTop();
            } else {
                K0 = -1;
            }
            i3 = K0;
            obj = this.s.getTag();
        } else {
            i3 = -1;
            obj = null;
        }
        Y1(r12);
        this.d = new b99(this, context);
        this.e = new m99(this, context);
        je0 je0Var = new je0();
        this.t0 = je0Var;
        je0Var.p = 2.3809524f;
        je0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        k89 k89Var = (k89) this.fragmentView;
        this.B5 = k89Var;
        k89Var.setClipChildren(r12);
        c79 c79Var = new c79(this, context, this.D0);
        this.a = c79Var;
        c79Var.setLegacySections(r12);
        this.a.z1();
        c79 c79Var2 = this.a;
        c79Var2.getClass();
        c79Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m);
        this.a.setVerticalScrollBarEnabled(r12);
        vne vneVar = new vne(this.a, (ViewGroup) this.fragmentView, new lo5(this, (byte) 1));
        vneVar.h = true;
        e79 e79Var = new e79(this);
        this.a.setItemAnimator(e79Var);
        e79Var.e = (short) 320;
        e79Var.d = (short) 320;
        e79Var.c = (short) 320;
        e79Var.m = r12;
        e79Var.C = r12;
        d93 d93Var = d93.h;
        e79Var.o(d93Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        f79 f79Var = new f79(this);
        this.c = f79Var;
        f79Var.i1(1);
        f79 f79Var2 = this.c;
        f79Var2.r = r12;
        this.a.setLayoutManager(f79Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, tzg.e(-1, -1, 51));
        this.a.setOnItemClickListener(new hv0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new i79(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            M();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            oo9 oo9Var = new oo9(context);
            this.b = oo9Var;
            oo9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new xh6(1, r12));
            qsd.H(this.b, ord.Y7, this.D0);
            this.b.setAdapter(this.e);
            krdVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            qsd.h(ord.X5, this.D0, this.b);
            frameLayout.addView(this.b, tzg.e(-1, -1, 51));
            this.b.setOnItemClickListener(new uo4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new b69(this, (byte) 5));
            this.b.setOnScrollListener(new j79(this, r12));
            this.b.x1(1, true);
            hmb hmbVar = new hmb(context);
            this.S = hmbVar;
            hmbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            krdVar = null;
        }
        if (this.H1 != 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.channel = kq7.k1(O0);
                obj2 = obj;
                tLMethod.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(tLMethod, new m69(this, (byte) 4));
            } else {
                obj2 = obj;
            }
            k79 k79Var2 = new k79(context, r12);
            k79Var2.setWillNotDraw(r12);
            k79Var2.setPadding(r12, r12, r12, an.n);
            frameLayout.addView(k79Var2, tzg.a(-1.0f, (an.n / an.p) + 51.0f, 83));
            k79Var2.setOnClickListener(new n69(this, O0, (byte) 1));
            TextView textView = new TextView(context);
            qsd.X(textView, ord.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(an.o());
            textView.setText(qo6.L0(2131753682));
            k79Var2.addView(textView, tzg.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, an.M(48.0f));
            this.a.setBottomGlowOffset(an.M(48.0f));
        } else {
            obj2 = obj;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        p99 p99Var = new p99(this, context);
        this.g1 = p99Var;
        p99Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(ord.U6));
        frameLayout.addView(this.g1);
        yo yoVar = new yo(context);
        this.h0 = yoVar;
        yoVar.setPivotX(an.M(30.0f));
        this.h0.setPivotY(an.M(30.0f));
        this.b0 = new af6((byte) 16, context, this);
        this.c0 = new pga((byte) 24, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.p0(an.M(11.0f));
        an.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, tzg.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        vb9 vb9Var = new vb9(context);
        this.x0 = vb9Var;
        vb9Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, tzg.e(100, 100, 51));
        this.c0.addView(this.x0, tzg.c(-1.0f, -1));
        ?? m89Var = new m89(context);
        this.i0 = m89Var;
        m89Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, tzg.c(-1.0f, -1));
        this.i0.setOnClickListener(new f69(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new yu(this, (byte) 12));
        zn5 zn5Var = new zn5(this, context);
        this.k0 = zn5Var;
        zn5Var.setSize(an.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, tzg.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(an.M(10.0f), an.M(10.0f), an.M(5.0f), an.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        vwd vwdVar = new vwd(context, krdVar);
        this.p0 = vwdVar;
        imageView4.setImageDrawable(vwdVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, tzg.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new qn0());
        frameLayout.addView(this.m0, tzg.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        qsd.s(this.n0, ord.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, tzg.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, tzg.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        o79 o79Var = this.r0;
        if (o79Var != null) {
            o79Var.K();
        }
        da9 da9Var = this.q0;
        if (da9Var != null) {
            da9Var.c();
        }
        this.Q = new c99(this, context);
        da9 da9Var2 = new da9(context);
        this.q0 = da9Var2;
        da9Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        c79 c79Var3 = this.a;
        n79 n79Var = this.i0;
        getClassGuid();
        this.r0 = new o79(this, context, j3, aVar, c79Var3, n79Var, this.Q, this.q0);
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
        this.c0.addView(this.q0, tzg.c(138.0f, -1));
        this.c0.addView(this.Q);
        a69 a69Var = this.d0;
        if (a69Var != null) {
            this.c0.addView(a69Var, tzg.c(-1.0f, -1));
        }
        hc9 hc9Var = this.f0;
        if (hc9Var != null) {
            this.c0.addView(hc9Var, tzg.c(-1.0f, -1));
            this.c0.addView(this.g0, tzg.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        e99 e99Var = new e99(this, context);
        this.s0 = e99Var;
        this.c0.addView(e99Var, tzg.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        dv1 dv1Var = new dv1((byte) 3, context, this);
        this.f = dv1Var;
        dv1Var.setTextColor(getThemedColor(ord.ei));
        this.f.setPadding(r12, an.M(6.0f), r12, an.M(4.0f));
        this.f.setTextSizePx(an.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(an.o());
        this.f.setLeftDrawableTopPadding(-an.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, tzg.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        p79 p79Var = new p79(this, context);
        this.r = p79Var;
        p79Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(ord.v8), null));
        this.r.setTextSizePx(an.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(an.M(8.0f));
        this.r.setPivotY(an.M(8.0f));
        this.r.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, tzg.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        seb sebVar = new seb(context);
        this.W = sebVar;
        sebVar.setLayoutParams(tzg.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new b69(this, (byte) 8));
        this.W.setOnClickListener(new f69(this, (byte) 11));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new q79(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        TLRPC.UserFull userFull6 = this.z2;
        if (userFull6 != null) {
            this.y0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.y2;
            if (chatFull3 != null) {
                this.y0.setStories(chatFull3.stories);
            }
        }
        n79 n79Var2 = this.i0;
        if (n79Var2 != null) {
            n79Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, tzg.c(-1.0f, -1));
        rb9 rb9Var = new rb9(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = rb9Var;
        rb9Var.setBubbles(this.P5);
        this.z0.setClubColor(new w69(this, r12));
        this.z0.setLensBackground(new b69(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, tzg.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            pga pgaVar = this.c0;
            r5 = 1;
            pgaVar.addView(frontLayer, pgaVar.indexOfChild(this.x0) + 1, tzg.c(-1.0f, -1));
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
                this.Y = new qj9(2131623965, an.M(56.0f), an.M(56.0f), false, null);
                this.Z = new qj9(2131623965, an.M(42.0f), an.M(42.0f), false, null);
                a69 a69Var2 = this.d0;
                if (a69Var2 != null) {
                    a69Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    a69 a69Var3 = this.d0;
                    if (a69Var3.J) {
                        a69Var3.J = r12;
                        a69Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(qo6.L0(2131754901));
                    this.s.setPadding(an.M(2.0f), r12, r12, an.M(2.0f));
                }
            } else {
                a69 a69Var4 = this.d0;
                if (a69Var4 != 0) {
                    a69Var4.o(r12, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(qo6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(qo6.L0(2131743001));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, tzg.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new f69(this, r12));
        k3(r12);
        if (i3 != -1 && obj2 != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new j79(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new g69(this, r12));
        this.n2.setInterpolator(d93Var);
        this.n2.addListener(new r79(this, r12));
        C4();
        c0();
        ns5 ns5Var = new ns5(getContext(), 3);
        ns5Var.r(r5);
        ns5Var.h = an.M(310.0f);
        ns5Var.d = 2300L;
        ns5Var.a0 = r5;
        ns5Var.e = r5;
        ns5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ns5Var.y0 = an.M(4.0f);
        this.a0 = ns5Var;
        ns5Var.setPadding(an.M(8.0f), r12, an.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, tzg.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        t79 t79Var = new t79(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.h5 = t79Var;
        t79Var.E = new zl8(this, (byte) 7);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(ord.c6));
        H4();
        u79 u79Var = new u79(r12, context, this);
        this.X = u79Var;
        int i8 = ord.X5;
        u79Var.setForeground(new ColorDrawable(gr2.p(getThemedColor(i8), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new f69(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, tzg.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, tzg.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        a69 a69Var5 = this.d0;
        if (a69Var5 != null && a69Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(2131230915);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(an.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            if (this.actionBar.getOccupyStatusBar()) {
                i5 = an.m;
            } else {
                i5 = r12;
            }
            layoutParams.topMargin = i5;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        qsd.h(i8, this.D0, frameLayout2);
        View view = new View(context);
        qsd.h(ord.X6, this.D0, view);
        this.N5.addView(view, tzg.d(-1, 1.0f / an.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new z71(context, this.D0);
        this.O5.h(qo6.L0(2131745508), r12);
        this.N5.addView(this.O5, tzg.d(-1, 48.0f, 119, 10.0f, (1.0f / an.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new f69(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(an.M(69.0f));
        this.B5.addView(this.N5, tzg.e(-1, -2, i4));
        this.h7 = new vi0(this, vneVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        b69 b69Var = new b69(this, (byte) 3);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view2, b69Var);
        return this.fragmentView;
    }

    @Override
    public final oo9 d() {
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
        ofFloat.addUpdateListener(new g69(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new r79(this, (byte) 6));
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
            if (!this.r2 && !an.S1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = an.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    b99 b99Var = this.d;
                    if (i3 >= b99Var.e.R2) {
                        break;
                    }
                    pp9 a = b99Var.a(null, b99Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                c79 c79Var = this.a;
                c79Var.setPadding(0, c79Var.getPaddingTop(), 0, max);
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
            p79 p79Var = this.r;
            if (p79Var != null) {
                Object tag = p79Var.getTag();
                boolean z = tag instanceof Integer;
                p79 p79Var2 = this.r;
                if (z) {
                    p79Var2.setTextColor(N1(ord.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    p79Var2.setTextColor(N1(ord.u0(ord.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = ord.u0(ord.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            uba ubaVar = this.O;
            if (ubaVar != null) {
                ubaVar.b(ord.u0(ord.b8, this.D0));
            }
            dv1 dv1Var = this.f;
            if (dv1Var != null) {
                dv1Var.setTextColor(ord.u0(ord.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = ord.u0(ord.p8, this.D0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = ord.u0(ord.Z7, this.D0);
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
        b99 b99Var;
        boolean z;
        yw5 yw5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        c79 c79Var;
        c79 c79Var2;
        yn9 yn9Var;
        if (i != e38.K5 && i != e38.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = kq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (c79Var2 = this.a) != null && (yn9Var = (yn9) c79Var2.O(this.K3, false)) != null) {
                        this.d.t(yn9Var, this.K3);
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
                    if (objArr3 != null && (c79Var = this.a) != null) {
                        int childCount = c79Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof jfe) {
                                ((jfe) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == e38.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (chat = this.I2) != null && chat.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != e38.N && i != e38.d1) {
                if (i == e38.c0) {
                    if (this.m1) {
                        an.h3(new g49(this, objArr, (byte) 13));
                    }
                } else if (i == e38.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        x94 x94Var = this.b2;
                        if (x94Var != null) {
                            x94Var.j();
                        }
                    }
                } else if (i == e38.i0) {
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
                } else if (i == e38.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.I2;
                        if (longValue == chat2.id && yg2.w(14, chat2)) {
                            TLRPC.ChatFull P0 = kq7.w1(this.currentAccount).P0(l2.longValue());
                            if (P0 != null) {
                                TLRPC.ChatFull chatFull4 = this.y2;
                                if (chatFull4 != null) {
                                    P0.participants = chatFull4.participants;
                                }
                                this.y2 = P0;
                            }
                            a79 a79Var = this.R;
                            if (a79Var != null) {
                                a79Var.setChatInfo(this.y2);
                            }
                            TLRPC.ChatFull chatFull5 = this.y2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.s1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            q79 q79Var = this.y0;
                            if (q79Var != null && (chatFull3 = this.y2) != null) {
                                q79Var.setStories(chatFull3.stories);
                            }
                            rb9 rb9Var = this.z0;
                            if (rb9Var != null) {
                                rb9Var.c();
                            }
                            n79 n79Var = this.i0;
                            if (n79Var != null) {
                                n79Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = a41.a;
                                z3 = (getMessagesController().U3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.W0.Q(38, z3);
                                a69 a69Var = this.d0;
                                if (a69Var != null) {
                                    a69Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == e38.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && chatFull6.id == b2.linked_community_id) {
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
                        o79 o79Var = this.r0;
                        if (o79Var != null && !this.t1) {
                            o79Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                        if (O0 != null) {
                            this.I2 = O0;
                            Y1(true);
                        }
                        x94 x94Var2 = this.b2;
                        if (x94Var2 != null) {
                            x94Var2.j();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        q79 q79Var2 = this.y0;
                        if (q79Var2 != null && (chatFull = this.y2) != null) {
                            q79Var2.setStories(chatFull.stories);
                        }
                        rb9 rb9Var2 = this.z0;
                        if (rb9Var2 != null) {
                            rb9Var2.c();
                        }
                        n79 n79Var2 = this.i0;
                        if (n79Var2 != null) {
                            n79Var2.setHasStories(j3());
                        }
                        a79 a79Var2 = this.R;
                        if (a79Var2 != null) {
                            a79Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == e38.s) {
                    removeSelfFromStack(true);
                } else if (i == e38.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (yw5Var = this.parentLayout) != null && yw5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == e38.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.h1) {
                        this.J2 = botInfo;
                        w4(false, false);
                    }
                } else if (i == e38.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.z2 = userFull;
                        seb sebVar = this.W;
                        if (sebVar != null) {
                            sebVar.set(userFull.stars_rating);
                        }
                        q79 q79Var3 = this.y0;
                        if (q79Var3 != null) {
                            q79Var3.setStories(this.z2.stories);
                        }
                        rb9 rb9Var3 = this.z0;
                        if (rb9Var3 != null) {
                            rb9Var3.c();
                        }
                        n79 n79Var3 = this.i0;
                        if (n79Var3 != null) {
                            n79Var3.setHasStories(j3());
                        }
                        a79 a79Var3 = this.R;
                        if (a79Var3 != null) {
                            a79Var3.setUserInfo(this.z2);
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
                            a79 a79Var4 = this.R;
                            if (a79Var4 != null) {
                                a79Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                c0();
                                k1b k1bVar = this.U;
                                if (k1bVar == null || k1bVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            aa9 aa9Var = new aa9(this.currentAccount);
                            this.A2 = aa9Var;
                            zi6 zi6Var = new zi6(this, (byte) 19);
                            if (aa9Var.c) {
                                zi6Var.run();
                            } else {
                                aa9Var.h.add(zi6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            r99 r99Var = this.C2;
                            r99 c = r99.c(this.currentAccount, this.z2, r99Var);
                            this.C2 = c;
                            if (c != r99Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                zi6 zi6Var2 = new zi6(this, (byte) 20);
                                if (c.b) {
                                    zi6Var2.run();
                                } else {
                                    c.h.add(zi6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            u4b u4bVar = this.W0;
                            if (H2) {
                                u4bVar.S(44);
                            } else {
                                u4bVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.z2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.Q(46, z4);
                            this.W0.Q(47, !z4);
                        }
                    }
                } else if (i != e38.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                vh7 vh7Var = (vh7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    TLRPC.MessageAction messageAction = vh7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (b99Var = this.d) != null) {
                                        b99Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == e38.r4) {
                        c79 c79Var3 = this.a;
                        if (c79Var3 != null) {
                            c79Var3.n1();
                        }
                    } else if (i == e38.G4) {
                        w4(false, false);
                    } else if (i == e38.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        b99 b99Var2 = this.d;
                        if (b99Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                b99Var2.f();
                            }
                        }
                    } else if (i == e38.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == e38.F1) {
                        m99 m99Var = this.e;
                        if (m99Var != null) {
                            m99Var.c = m99.I(this);
                            this.e.w.clear();
                            this.e.K();
                            m99 m99Var2 = this.e;
                            m99Var2.J(m99Var2.H);
                        }
                    } else if (i == e38.e0) {
                        B4(false);
                    } else if (i != e38.E5 && i != e38.O5) {
                        if (i == e38.o3) {
                            u4b u4bVar2 = this.W0;
                            if (u4bVar2 != null) {
                                TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
                                if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                u4bVar2.Q(20, z3);
                            }
                            i4();
                        } else if (i == e38.o5) {
                            i4();
                        } else if (i == e38.E3) {
                            w4(false, false);
                        } else if (i == e38.I3) {
                            w4(false, false);
                        } else if (i == e38.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == e38.J3) {
                            w4(false, false);
                        } else if (i == e38.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                yw5 yw5Var2 = this.parentLayout;
                                if (yw5Var2 != null && yw5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == e38.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                c0();
                                b99 b99Var3 = this.d;
                                if (b99Var3 != null) {
                                    b99Var3.f();
                                }
                            }
                        } else if (i == e38.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    c0();
                                    b99 b99Var4 = this.d;
                                    if (b99Var4 != null) {
                                        b99Var4.f();
                                    }
                                    an.h3(new zi6(this, (byte) 21));
                                    return;
                                }
                                a79 a79Var5 = this.R;
                                if (a79Var5 != null) {
                                    a79Var5.S1(true);
                                }
                            }
                        } else if (i == e38.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
                                if (c2 != null) {
                                    this.z2 = c2;
                                }
                                C4();
                                c0();
                                c79 c79Var4 = this.a;
                                if (c79Var4 != null && c79Var4.g0()) {
                                    this.a.post(new zi6(this, (byte) 22));
                                    return;
                                }
                                b99 b99Var5 = this.d;
                                if (b99Var5 != null) {
                                    b99Var5.f();
                                }
                            }
                        } else if (i == e38.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.I2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                fv6 fv6Var = this.F1;
                                if (fv6Var != null && (chatParticipant = (TLRPC.ChatParticipant) fv6Var.f(longValue5)) != null) {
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
                                        an.a4(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        n79 n79Var4 = this.i0;
                        if (n79Var4 != null) {
                            n79Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) an.V1(C2(), 0.0f, this.o2));
                        }
                        q79 q79Var4 = this.y0;
                        if (q79Var4 != null) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null) {
                                q79Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.y2;
                            if (chatFull8 != null) {
                                q79Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (yg2.R(kq7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
            getMessagesController().S1().j(a(), new wo0((byte) 21), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        e06 e06Var = this.u0;
        if (e06Var != null && e06Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        e06 e06Var = this.u0;
        if ((e06Var == null || dialog != e06Var.c) && super.dismissDialogOnPause(dialog)) {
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

    public final void e2(int i, View view) {
        boolean z;
        y66 K = y66.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, qo6.M0(2131751690, null), new zi6(this, (byte) 5), z);
        K.b(2131232131, qo6.M0(2131751258, null), new zi6(this, (byte) 6), false);
        K.b(2131232123, qo6.M0(2131745885, null), new xr7(this, i, (byte) 11), true);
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
        q79 q79Var = this.y0;
        if (q79Var != null) {
            q79Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        p79 p79Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        p79Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            u4b u4bVar = this.X0;
            if (u4bVar.J.getWidth() != 0 && !u4bVar.e.isFocused()) {
                u4bVar.e.requestFocus();
                an.J3(u4bVar.e);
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
        u4b u4bVar2 = this.W0;
        if (u4bVar2 != null) {
            u4bVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        u4b u4bVar3 = this.W0;
        if (u4bVar3 != null) {
            u4bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        af6 af6Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = an.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            a69 a69Var = this.d0;
            boolean z = this.J1;
            a69Var.e = z;
            if (z && this.M1 == 2 && (af6Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * af6Var.getHeight());
                this.d0.setAlpha(this.W1);
                a69 a69Var2 = this.d0;
                a69Var2.x = an.M(74.0f);
                a69Var2.setTranslationY(this.a.getMeasuredWidth());
                a69Var2.invalidate();
            } else {
                a69Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - an.M(f);
                float min = Math.min(an.M(74.0f), M - f2);
                a69 a69Var3 = this.d0;
                a69Var3.x = min;
                a69Var3.setTranslationY(M - min);
                a69Var3.invalidate();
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
    public final boolean f0() {
        return this.D1;
    }

    public final boolean f2(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.z2;
            if (userFull == null) {
                userFull = getMessagesController().c2(f.id);
            }
            if (userFull != null) {
                String M0 = qo6.M0(2131751690, null);
                String M02 = qo6.M0(2131743643, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = ga8.s0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = qo6.M0(2131746229, null);
                        M02 = qo6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = userFull.business_location.address;
                        M0 = qo6.M0(2131746224, null);
                        M02 = qo6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = zfe.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = qo6.M0(2131746242, null);
                        M02 = qo6.M0(2131743114, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = qo6.M0(2131746860, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.l0(this.z2.birthday);
                        M02 = qo6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = qo6.M0(2131753675, null);
                    }
                }
                y66 K = y66.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232435, qo6.M0(2131746220, null), new zi6(this, (byte) 8), false);
                    }
                    K.b(2131232228, qo6.M0(2131746222, null), new zi6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new m98((byte) 24, this, M02, str), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, qo6.M0(2131746228, null), new zi6(this, (byte) 11), false);
                    K.b(2131232123, qo6.M0(2131746227, null), new Runnable(this) {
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
                                    String M03 = qo6.M0(2131752705, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = qo6.M0(2131752706, null);
                                    alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                        @Override
                                        public final void o(df dfVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = qo6.M0(2131752637, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = qo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(qo6.M0(2131745885, null), new ve() {
                                        @Override
                                        public final void o(df dfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, qo6.M0(2131746223, null), new zi6(this, (byte) 12), false);
                    K.b(2131232123, qo6.M0(2131746221, null), new Runnable(this) {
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
                                    String M03 = qo6.M0(2131752705, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = qo6.M0(2131752706, null);
                                    alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                        @Override
                                        public final void o(df dfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = qo6.M0(2131752637, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = qo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(qo6.M0(2131745885, null), new ve() {
                                        @Override
                                        public final void o(df dfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, qo6.M0(2131746184, null), new zi6(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, qo6.M0(2131746210, null), new zi6(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, qo6.M0(2131746289, null), new Runnable(this) {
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
                                        profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), userFull2.birthday, new ee5(profileActivity, userFull2, (byte) 25), new zi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = qo6.M0(2131753671, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M03;
                                        dfVar.X = qo6.M0(2131753672, null);
                                        alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qo6.M0(2131746246, null);
                                        df dfVar2 = alertDialog$Builder2.a;
                                        dfVar2.V = M04;
                                        dfVar2.X = qo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, qo6.M0(2131745885, null), new Runnable(this) {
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
                                        profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), userFull2.birthday, new ee5(profileActivity, userFull2, (byte) 25), new zi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = qo6.M0(2131753671, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M03;
                                        dfVar.X = qo6.M0(2131753672, null);
                                        alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qo6.M0(2131746246, null);
                                        df dfVar2 = alertDialog$Builder2.a;
                                        dfVar2.V = M04;
                                        dfVar2.X = qo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(userFull.personal_channel_id));
                        if (O0 != null && yg2.K(O0, false) != null) {
                            K.b(2131232118, qo6.M0(2131746245, null), new g49(this, O0, (byte) 9), false);
                        }
                        K.b(2131232131, qo6.M0(2131746248, null), new zi6(this, (byte) 9), false);
                        K.b(2131232123, qo6.M0(2131745885, null), new Runnable(this) {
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
                                        profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), userFull2.birthday, new ee5(profileActivity, userFull2, (byte) 25), new zi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = qo6.M0(2131753671, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M03;
                                        dfVar.X = qo6.M0(2131753672, null);
                                        alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = qo6.M0(2131746246, null);
                                        df dfVar2 = alertDialog$Builder2.a;
                                        dfVar2.V = M04;
                                        dfVar2.X = qo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(qo6.M0(2131745885, null), new ve() {
                                            @Override
                                            public final void o(df dfVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new m69(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new m69(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(dfVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, qo6.M0(2131746241, null), new zi6(this, (byte) 14), false);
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
        zi7.b(getParentActivity(), this.currentAccount, a(), true, null, new zi6(this, (byte) 23), this.D0);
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

    @Override
    public final boolean g() {
        return true;
    }

    public final boolean g2() {
        pp9 pp9Var;
        View view;
        if ((this.M0 || (!an.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !an.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                pp9Var = null;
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
                c79 c79Var = this.a;
                View I = c79Var.I(view);
                if (I != null) {
                    pp9Var = c79Var.W(I);
                }
                if (pp9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(pp9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), d93.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, dv1 dv1Var) {
        oz5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            g31.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        j29 j29Var = new j29(this, this.currentAccount, user, null, null, this.D0);
        dv1Var.getLocationOnScreen(new int[2]);
        j29Var.p2 = dv1Var.m0;
        j29Var.q2 = dv1Var.n0;
        j29Var.t2 = dv1Var.getScaleX();
        j29Var.r2 = dv1Var.getLeft();
        j29Var.s2 = dv1Var.getTop();
        j29Var.u2 = dv1Var;
        Drawable rightDrawable = dv1Var.getRightDrawable();
        nn nnVar = this.J;
        if (rightDrawable == nnVar && nnVar != null) {
            Drawable drawable = nnVar.f[0];
            if (drawable instanceof pn) {
                j29Var.t2 *= 0.98f;
                TLRPC.Document document = ((pn) drawable).e;
                if (document != null) {
                    vg0 vg0Var = new vg0(getParentActivity());
                    j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                    TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = oz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && vh7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = oz5.b(document);
                        str = "160_160";
                    }
                    oz5 oz5Var = b;
                    String str2 = str;
                    vg0Var.setLayerNum(7);
                    vg0Var.setRoundRadius(an.M(4.0f));
                    vg0Var.k(oz5Var, str2, oz5.c(y, document), "140_140", d, document);
                    if (((pn) this.J.f[0]).c()) {
                        vg0Var.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        j29Var.w2 = vh7.m1(document);
                    } else {
                        j29Var.w2 = vh7.m1(document);
                    }
                    j29Var.v2 = vg0Var;
                    j29Var.y2 = true;
                }
            }
        }
        showDialog(j29Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            a79 a79Var = this.R;
            if (a79Var != null && a79Var.isAttachedToWindow()) {
                M = an.M(232.0f) - (this.a.getMeasuredHeight() - this.R.getY());
            } else {
                M = an.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            bp0 bp0Var = this.e6;
            bp0Var.a(z, true);
            float f = bp0Var.e;
            this.H5.setTranslationY(an.Y1(f, an.M(60.0f), 0));
            this.H5.setAlpha(f);
            FrameLayout frameLayout = this.H5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            q51 q51Var = q51.x;
            if (q51Var != null) {
                q51Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final wn0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final krd getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        k30 k30Var = new k30(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        a79 a79Var = this.R;
        if (a79Var != null) {
            arrayList.addAll(a79Var.getThemeDescriptions());
        }
        arrayList.add(new ssd(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (rsd) null, ord.X7));
        arrayList.add(new ssd(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.fi));
        arrayList.add(new ssd(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.gi));
        arrayList.add(new ssd(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.hi));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.r6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.i6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.o6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.p6));
        arrayList.add(new ssd(this.a, 0, new Class[]{wua.class}, new String[]{"detailTextView"}, (Drawable[]) null, (rsd) null, ord.t6));
        int i = ord.Bi;
        arrayList.add(new ssd(this.a, 0, new Class[]{wua.class}, new String[]{"yesButton"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.xi;
        arrayList.add(new ssd(this.a, 131072, new Class[]{wua.class}, new String[]{"yesButton"}, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.zi;
        arrayList.add(new ssd(this.a, 196608, new Class[]{wua.class}, new String[]{"yesButton"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.a, 0, new Class[]{wua.class}, new String[]{"noButton"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a, 131072, new Class[]{wua.class}, new String[]{"noButton"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.a, 196608, new Class[]{wua.class}, new String[]{"noButton"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.a, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, ord.h6));
        boolean z = this.j6;
        dv1 dv1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new ssd(dv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (rsd) null, ord.xj));
            arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (rsd) null, ord.X5));
            return arrayList;
        }
        arrayList.add(new ssd(dv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (rsd) null, ord.ji));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (rsd) null, ord.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return ord.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        krd krdVar = this.D0;
        if (krdVar != null) {
            drawable = krdVar.getDrawable(str);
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (b2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (yg2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str2 = channelParticipant.rank;
                        boolean z15 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z15 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        z4 = z3;
                        getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                        z8 = yg2.w(4, this.I2);
                        if (yg2.w(25, this.I2) && (!z6 || ((!z15 && channelParticipant.can_edit) || z4))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z15 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z8 = false;
                            z9 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && yg2.h(this.I2)) {
                            z9 = true;
                        }
                        if (yg2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z15) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!yg2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        TLRPC.Chat chat3 = this.I2;
                        z8 = chat3.creator;
                        if ((yg2.w(25, chat3) && (!z6 || ((!z17 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && yg2.h(this.I2))) {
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
                        if (!yg2.h(chat) && (!z6 || !yg2.w(25, this.I2))) {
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
                        z69 z69Var = new z69(this, channelParticipant2, b2, chatParticipant, z11, str);
                        String str4 = str;
                        boolean z18 = z11;
                        if (view.getParent() instanceof oo9) {
                            drawable = ((oo9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        y66 K = y66.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, qo6.M0(2131745157, null), new c69(this, b2, (byte) 0), !z4);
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
                        K.l(i4, qo6.M0(i2, null), new ob7(this, b2, str4, z6, z12), z9);
                        if (z18) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745103;
                        }
                        K.l(2131232064, qo6.M0(i3, null), new vp8(z69Var, (byte) 25), z8);
                        K.l(2131232291, qo6.M0(2131752483, null), new qs7(this, channelParticipant2, chatParticipant, b2, z69Var, (byte) 12), z10);
                        K.m(2131232343, new g49(this, chatParticipant, (byte) 6), qo6.M0(2131748697, null), z13, true);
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
        boolean c0 = yg2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        dl.r(this, false, chat, null, false, z2, z, !c0, new b69(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        ns5 ns5Var = this.W6;
        if (ns5Var != null) {
            float f = 0.0f;
            ns5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ns5Var.getPaddingLeft()));
            float W1 = an.W1(this.p2, this.q2);
            ns5 ns5Var2 = this.W6;
            ns5Var2.setTranslationY(((this.f.getY() + (-ns5Var2.getPaddingBottom())) - an.M(24.0f)) + an.Y1(W1, an.M(6.0f), -an.M(12.0f)));
            this.W6.i(gr2.f(W1, this.X6, 1342177280));
            if (this.T1 >= an.M(82.0f)) {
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
            g19.u(animate.alpha(f), d93.g, 200L);
        }
    }

    public final boolean i2() {
        yw5 yw5Var;
        if (this.M1 != 0 && (yw5Var = this.parentLayout) != null && yw5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof rx1)) {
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
            drawable.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new ul8(drawable, drawable2, an.M(1.0f), -an.M(1.0f)));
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
                u0 = ord.u0(ord.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                aq7 aq7Var = this.B6;
                if (aq7Var != null) {
                    u0 = aq7Var.d(ord.I.o());
                } else {
                    u0 = ord.u0(ord.m8, this.D0);
                }
            } else {
                u0 = ord.u0(ord.X5, this.D0);
            }
            if (gr2.h(u0) > 0.699999988079071d) {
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
        float f = xr1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = an.V1(this.y6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final boolean j3() {
        if (getMessagesController().S1().J(a()) && !this.t1) {
            return true;
        }
        return false;
    }

    public final void j4() {
        k4(this.A6);
    }

    @Override
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        int i = 0;
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            return 0;
        }
        return an.M(74 + ((this.T4 || this.U4) ? 25 : 25));
    }

    public final void k3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float W1;
        vg0 currentItemView;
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
        dv1 dv1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float Q1 = Q1();
        p4();
        c79 c79Var = this.a;
        if (c79Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c79Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            c79 c79Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            c79Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (yg2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.d0.o(2, z2);
            }
            I4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = an.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (ayb.f(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - an.M(21.0f));
            if (!this.J1) {
                vb9 vb9Var = this.x0;
                if (vb9Var != null) {
                    f12 = -an.M(29.0f);
                    n28 n28Var = vb9Var.n;
                    if (n28Var != null && n28Var.c) {
                        f12 = n28Var.e.centerY();
                    }
                } else {
                    f12 = -an.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = an.m;
                } else {
                    i6 = 0;
                }
                this.e2 = an.V1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - an.M(21.0f)), Q1);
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
                float y = qz6.y(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = y;
                f3 = 18.0f;
                this.f2 = (an.V1(2.2857144f, 3.2857144f, Math.min(1.0f, y * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                q79 q79Var = this.y0;
                if (q79Var != null) {
                    q79Var.invalidate();
                }
                rb9 rb9Var = this.z0;
                if (rb9Var != null) {
                    rb9Var.invalidate();
                }
                float min = Math.min(an.O(2000.0f), Math.max(an.O(1100.0f), Math.abs(this.m2))) / an.O(1100.0f);
                k2();
                boolean z3 = this.s2;
                int i8 = e38.A4;
                float[] fArr = this.q2;
                if (z3 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            u4b u4bVar = this.W0;
                            if (!K2) {
                                u4bVar.S(21);
                            } else {
                                u4bVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        u4b u4bVar2 = this.X0;
                        if (u4bVar2 != null) {
                            u4bVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        e38.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = an.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        q79 q79Var2 = this.y0;
                        if (q79Var2 != null && !q79Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new fg4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(d93.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new r79(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = an.m;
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
                            f4 = (-(1.0f - this.W1)) * an.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(an.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - k2()) - an.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(u2(an.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f14 - k2()) - an.O(10.0f)) - this.r.getBottom()) + f4));
                        h4();
                    }
                } else {
                    if (this.t2) {
                        this.t2 = false;
                        e38.e().k(i8, Boolean.TRUE);
                        u4(true);
                        u4b u4bVar3 = this.W0;
                        if (u4bVar3 != null) {
                            u4bVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        u4b u4bVar4 = this.X0;
                        if (u4bVar4 != null) {
                            u4bVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        fArr[0] = an.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(d93.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z4) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(ord.u0(ord.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof jie;
                            n79 n79Var = this.i0;
                            if (z5) {
                                n79Var.e0 = false;
                            } else {
                                n79Var.e0 = true;
                                n79Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new r79(this, (byte) 5));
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
                    i5 = an.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (an.p * 21.0f));
                this.f.setPivotY(dv1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = an.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                q79 q79Var3 = this.y0;
                if (q79Var3 != null) {
                    q79Var3.setExpandProgress(1.0f);
                }
                rb9 rb9Var2 = this.z0;
                if (rb9Var2 != null) {
                    rb9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) an.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(an.V1(f15, 0.0f, this.W1));
                this.b0.setTranslationY(an.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - an.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                n79 n79Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                n79Var2.L = f16;
                n79Var2.M = f17;
                n79Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = ord.u0(ord.p8, this.D0);
                }
                aVar.L(gr2.f(this.W1, u0, -1), false);
                uba ubaVar = this.O;
                if (ubaVar != null) {
                    ubaVar.b(gr2.f(this.W1, ord.u0(ord.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = gr2.f(this.W1, ord.u0(ord.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                x83 x83Var = this.M;
                if (x83Var != null) {
                    x83Var.a(this.W1);
                    this.f.invalidate();
                }
                x83 x83Var2 = this.N;
                if (x83Var2 != null) {
                    x83Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams4.width = (int) an.V1(an.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams4.height = (int) an.V1(an.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f <= f13) {
                if (z6) {
                    this.f2 = an.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    vb9 vb9Var2 = this.x0;
                    if (vb9Var2 != null) {
                        f5 = vb9Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = an.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                a69 a69Var = this.d0;
                if (a69Var != null) {
                    if (this.J1) {
                        a69Var.setAlpha(this.W1);
                    } else {
                        a69Var.setAlpha(f6);
                    }
                }
                q79 q79Var4 = this.y0;
                if (q79Var4 != null) {
                    q79Var4.invalidate();
                }
                rb9 rb9Var3 = this.z0;
                if (rb9Var3 != null) {
                    rb9Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (rb9Var3.s != l) {
                        rb9Var3.s = l;
                        rb9Var3.invalidate();
                    }
                }
                if (this.J1) {
                    f7 = an.V1(y2(0), 1.12f, Q1);
                } else {
                    f7 = (0.12f * Q1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.n2;
                    r79 r79Var = this.q6;
                    valueAnimator4.removeListener(r79Var);
                    this.n2.addListener(r79Var);
                } else {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M = (((this.f2 * 100.0f) / 42.0f) * an.M(42.0f)) - an.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + M);
                    this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + M);
                    this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                    this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + M);
                    this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                    this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                    this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                    this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = an.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight());
                if (this.J1) {
                    f8 = this.W1;
                } else {
                    f8 = Q1;
                }
                float f18 = (O * f8) + floor;
                this.i2 = kl4.z(1.0f, this.W1, 0.0f, (an.M(7.0f) * Q1) + an.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(an.p * 11.0f)) * Q1) + f18 + an.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - an.M(109.0f)) + an.M(48.0f);
                } else {
                    f9 = -an.O(46.0f);
                }
                n99 n99Var = this.U6;
                if (n99Var != null) {
                    n99Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.J1) {
                    f10 = an.V1(y2(1), 1.0f, Q1);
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
                    min2 = an.V1(z2(f9, 0, this.f), min2, Q1);
                    min3 = an.V1(z2(f9, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        p79 p79Var = this.r;
                        p79Var.setTranslationY(((1.0f - Q1) * x2()) + p79Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (an.S1()) {
                    i4 = an.M(490.0f);
                } else {
                    i4 = an.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - an.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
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
        aq7 aq7Var = this.B6;
        if (aq7Var != null) {
            U0 = gr2.f(0.25f, aq7Var.m(ord.I.o()), -1);
        } else {
            U0 = an.U0(this.i6, 1.0f, ord.u0(ord.ii, this.D0), ord.u0(ord.xj, this.D0));
        }
        int f2 = gr2.f(f, U0, -1);
        int i = ord.xj;
        int f3 = gr2.f(Math.max(this.i6, this.R5), f2, ord.u0(i, this.D0));
        nn nnVar = this.J;
        if (nnVar != null) {
            nnVar.k(Integer.valueOf(f3));
        }
        nn nnVar2 = this.K;
        if (nnVar2 != null) {
            nnVar2.k(Integer.valueOf(gr2.f(this.i6, gr2.f(f, U0, -1711276033), ord.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof jie) {
            return ((jie) imageReceiver.s()).a.a();
        }
        return an.p(this.i0.getImageReceiver().m());
    }

    public final void l3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l3(int, float, boolean):void");
    }

    public final void l4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final nn m2(long j) {
        if (this.K == null) {
            nn nnVar = new nn(an.M(17.0f), 2, this.f, false);
            this.K = nnVar;
            int M = an.M(1.0f);
            nnVar.M = 0;
            nnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nn nnVar2 = this.K;
        if (i != 0) {
            nnVar2.j(j, false);
        } else {
            nnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (!this.t1 && yg2.c0(this.I2)) {
            c58 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new zi2(notificationsController, -this.i1, new t69(this, (byte) 0), (byte) 6));
        }
    }

    public final void n2(boolean z) {
        fv6 fv6Var;
        final int i;
        if (!this.E1 && (fv6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (fv6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final ?? tLMethod = new TLMethod();
            tLMethod.channel = getMessagesController().j1(this.i1);
            tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
            if (!z) {
                i2 = this.F1.m();
            }
            tLMethod.offset = i2;
            tLMethod.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.o7;
                    an.i3(new e69(ProfileActivity.this, tL_error, tLObject, tLMethod, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !kq7.O2(b2)) {
                if (this.n1 && !z) {
                    getMessagesController().A5(new zi6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dl.r(this, false, chat, b2, z2, true, false, true, new v69(this, b2));
            } else if (this.n1) {
                getMessagesController().A5(null, this.h1);
                if (x51.a(this)) {
                    x51.d(this, false).j();
                }
            } else if (this.o1) {
                dl.g0(this, this.h1, b2, null, this.H2, false, null, new yh1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = qo6.M0(2131753646, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(qo6.a0("AreYouSureBlockContact2", null, 2131754072, b03.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(qo6.M0(2131753647, null), new b69(this, (byte) 10));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        c99 c99Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((c99Var = this.Q) != null && (valueAnimator = c99Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        p99 p99Var = this.g1;
        if (p99Var != null) {
            p99Var.I.setTranslate(0.0f, this.e2 - p99Var.y);
            p99 p99Var2 = this.g1;
            RadialGradient radialGradient = p99Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(p99Var2.I);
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

    public final nn o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            nn nnVar = new nn(an.M(24.0f), 2, this.f, false);
            this.J = nnVar;
            if (this.K0) {
                nnVar.a();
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
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                lre.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            wg2 i1 = getMessagesController().i1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (i1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    v86.z0(getParentActivity(), -chat.id, accountInstance, new fl8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            lre.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        vb9 vb9Var = this.x0;
        float f = 1.0f;
        if (z) {
            vb9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            vb9 vb9Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            vb9Var2.setVisibility(i);
        } else {
            vb9Var.setHideProgress(this.g2);
        }
        q79 q79Var = this.y0;
        if (q79Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = an.V1(1.0f, 0.0f, an.B1(f2, 0.0f, 0.5f));
            }
            q79Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        a79 a79Var;
        pza pzaVar;
        if (super.onBackPressed(z)) {
            a79 a79Var2 = this.R;
            if (a79Var2 != null && (pzaVar = a79Var2.z0) != null && pzaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (a79Var2 != null && a79Var2.u0()) {
                if (z) {
                    if (this.R.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = qo6.M0(2131745840, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131745841, null);
                            alertDialog$Builder.j(qo6.M0(2131751329, null), new b69(this, (byte) 6));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (a79Var = this.R) != null && a79Var.r1) {
                if (z) {
                    a79Var.E(true);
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
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.onConfigurationChanged(configuration);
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
        c79 c79Var = this.a;
        if (c79Var != null) {
            c79Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.R0();
        }
        k1b k1bVar = this.U;
        if (k1bVar != null) {
            k1bVar.b(this);
        }
        k1b k1bVar2 = this.U;
        if (k1bVar2 != null) {
            k1bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.s);
        getNotificationCenter().n(this, e38.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, e38.z5);
        getNotificationCenter().n(this, e38.F1);
        getNotificationCenter().n(this, e38.e0);
        getNotificationCenter().n(this, e38.E5);
        getNotificationCenter().n(this, e38.O5);
        getNotificationCenter().n(this, e38.o3);
        getNotificationCenter().n(this, e38.o5);
        getNotificationCenter().n(this, e38.E3);
        getNotificationCenter().n(this, e38.I3);
        getNotificationCenter().n(this, e38.g4);
        getNotificationCenter().n(this, e38.J3);
        getNotificationCenter().n(this, e38.A1);
        getNotificationCenter().n(this, e38.l3);
        getNotificationCenter().n(this, e38.M3);
        getNotificationCenter().n(this, e38.c4);
        getNotificationCenter().n(this, e38.d4);
        e38.e().n(this, e38.r4);
        o79 o79Var = this.r0;
        if (o79Var != null) {
            o79Var.K();
        }
        da9 da9Var = this.q0;
        if (da9Var != null) {
            da9Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, e38.u1);
            getNotificationCenter().n(this, e38.N);
            getNotificationCenter().n(this, e38.c0);
            getNotificationCenter().n(this, e38.a0);
            getNotificationCenter().n(this, e38.i0);
            getNotificationCenter().n(this, e38.F0);
            getNotificationCenter().n(this, e38.G0);
            getNotificationCenter().n(this, e38.m0);
            e38.e().n(this, e38.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            e38.e().n(this, e38.K5);
            getNotificationCenter().n(this, e38.v3);
            getNotificationCenter().n(this, e38.V);
            getNotificationCenter().n(this, e38.i1);
            getNotificationCenter().n(this, e38.x2);
            getNotificationCenter().n(this, e38.d1);
        }
        n79 n79Var = this.i0;
        if (n79Var != null) {
            n79Var.setImageDrawable(null);
        }
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.c();
        }
        t79 t79Var = this.h5;
        if (t79Var != null) {
            t79Var.c();
        }
        r99 r99Var = this.C2;
        if (r99Var != null && this.B2) {
            r99Var.b(true);
            this.C2 = null;
        }
        g91 g91Var = this.M5;
        if (g91Var != null) {
            this.M5 = null;
            an.h3(g91Var);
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
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.i();
        }
        x94 x94Var = this.b2;
        if (x94Var != null) {
            x94Var.h();
        }
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.w();
            a0b a0bVar = a79Var.M;
            if (a0bVar != null) {
                a0bVar.e = false;
                if (a0bVar.c != null) {
                    a0bVar.a.onPause();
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
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.j(i, strArr, iArr);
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
                    wg2 i1 = getMessagesController().i1(this.i1, false, null);
                    TLRPC.Chat chat = this.I2;
                    if (i1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    lre.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                lre.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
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
            lre.m(b2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        lre.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User b2;
        u79 u79Var;
        super.onResume();
        a79 a79Var = this.R;
        if (a79Var != null) {
            a79Var.U0 = true;
            m1b m1bVar = a79Var.n;
            if (m1bVar != null) {
                m1bVar.f();
            }
            f1b f1bVar = a79Var.s;
            if (f1bVar != null) {
                f1bVar.f();
            }
            g1b g1bVar = a79Var.r;
            if (g1bVar != null) {
                g1bVar.X(false);
            }
            for (int i = 0; i < a79Var.b0.length; i++) {
                a79Var.O(i);
            }
            a0b a0bVar = a79Var.M;
            if (a0bVar != null) {
                a0bVar.e = true;
                if (a0bVar.c != null) {
                    a0bVar.a.onResume();
                }
            }
        }
        I2();
        b99 b99Var = this.d;
        if (b99Var != null) {
            this.f5 = true;
            b99Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (u79Var = this.X) != null && u79Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.k();
            setParentActivityTitle(qo6.M0(2131745051, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        dv1 dv1Var = this.f;
        if (dv1Var != null) {
            setParentActivityTitle(dv1Var.getText());
        }
        if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && b2.photo == null && this.T1 >= r2()) {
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
        x94 x94Var = this.b2;
        if (x94Var != null) {
            x94Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(ord.u0(ord.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        n4b n4bVar;
        if (z && (n4bVar = this.simpleActionBar) != null) {
            n4bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        seb sebVar = this.W;
                        if (sebVar != null) {
                            sebVar.setParentExpanded(0.0f);
                        }
                        a69 a69Var = this.d0;
                        if (a69Var != null) {
                            a69Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        hc9 hc9Var = this.f0;
                        if (hc9Var != null) {
                            hc9Var.setParentExpanded(0.0f);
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
            u79 u79Var = this.X;
            if (u79Var != null && u79Var.getVisibility() == 0) {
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
        u79 u79Var = this.X;
        if (u79Var != null && u79Var.getVisibility() == 0) {
            u79 u79Var2 = this.X;
            if (z) {
                u79Var2.setAlpha(1.0f - f);
            } else {
                u79Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        n99 n99Var;
        ImageView imageView;
        a69 a69Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (a69Var = this.d0) != null) {
            ArrayList arrayList = a69Var.a;
            if (a69Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    x59 x59Var = (x59) arrayList.get(i);
                    qj9 qj9Var = x59Var.k;
                    if (qj9Var != null) {
                        if (x59Var.a == 15) {
                            qj9Var.I(14);
                        } else {
                            qj9Var.I(0);
                        }
                        x59Var.k.start();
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
                    a69 a69Var2 = this.d0;
                    if (a69Var2 != null) {
                        this.r6[3] = a69Var2.getAlpha();
                    }
                    rb9 rb9Var = this.z0;
                    if (rb9Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = rb9Var.r;
                        fArr2[5] = rb9Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = n99Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    ns5 ns5Var = this.W6;
                    if (ns5Var != null) {
                        ns5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{e38.r, e38.s, e38.Y, e38.Z, e38.G0, e38.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{e38.r, e38.s, e38.Y, e38.Z, e38.A4}, this.b5, true);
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
        if (userFull != null && zfe.c(userFull)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                w50.w(qo6.a0(null, null, 2131743191, dm3.s(a())), x51.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            ps5.h.a();
        }
        showDialog(new x85(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            pga pgaVar = this.c0;
            if (pgaVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                pgaVar.invalidate();
            }
        }
    }

    public final int q2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new y47(this, z, zArr, (byte) 16), new uh(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        e38.e().k(e38.R4, new Object[0]);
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
                a = x0h.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = x0h.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            dv1 dv1Var = this.f;
            if (dv1Var != null) {
                dv1Var.setTextColor(this.U5);
            }
            p79 p79Var = this.r;
            if (p79Var != null) {
                p79Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                e38.e().k(e38.A4, Boolean.TRUE);
            }
            p99 p99Var = this.g1;
            if (p99Var != null) {
                p99Var.invalidate();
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
        a79 a79Var = this.R;
        if (a79Var != null && this.n6 != 0) {
            int i2 = 0;
            if (a79Var.isAttachedToWindow()) {
                if (this.P5) {
                    i = an.M(44.0f);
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
        e06 e06Var = this.u0;
        if (e06Var != null) {
            e06Var.f = bundle.getString("path");
        }
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        long j = ((zs7) arrayList.get(0)).a;
        Bundle m = sw2.m("scrollToTopOnResume", true);
        if (dm3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (dm3.D(j)) {
            m.putLong("user_id", j);
        } else if (dm3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, zp3Var, null, null)) {
            return false;
        }
        e38 notificationCenter = getNotificationCenter();
        int i3 = e38.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new rx1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(upa.g(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            wpa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final int s2() {
        if (k2() == 0) {
            return an.M(168.0f);
        }
        return an.M(152.0f);
    }

    public final void s3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 != null) {
                    if (this.J2 != null && (userFull = this.z2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, zfe.p(b2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", zfe.p(b2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    TLRPC.ChatFull chatFull = this.y2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, yg2.K(O0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", yg2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, qo6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            a79 a79Var = this.R;
            int i = 0;
            if (a79Var != null && a79Var.getParent() == this.a && this.R.isAttachedToWindow()) {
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
        e06 e06Var = this.u0;
        if (e06Var != null && (str = e06Var.f) != null) {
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
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(an.V1(z2(an.M(2.0f), 2, this.actionBar.getBackButton()), an.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            a69 a69Var = this.d0;
            if (a69Var != null) {
                a69Var.setParentExpanded(f);
            }
            N3(f);
            hc9 hc9Var = this.f0;
            if (hc9Var != null) {
                hc9Var.setParentExpanded(f);
            }
            seb sebVar = this.W;
            if (sebVar != null) {
                sebVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(an.M(48.0f) - (an.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (yg2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            krd krdVar = this.D0;
            int[][] iArr = je0.L;
            u0 = ord.u0(ord.U6, krdVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = ord.u0(ord.m8, this.D0);
        }
        this.g1.setBackgroundColor(gr2.f(f, gr2.p(i2, 0), u0));
        vwd vwdVar = this.p0;
        int f2 = gr2.f(f, i2, u0);
        vwdVar.k = true;
        vwdVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (yg2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            krd krdVar2 = this.D0;
            int[][] iArr2 = je0.L;
            u02 = ord.u0(ord.a8, krdVar2);
        }
        this.actionBar.L(gr2.f(this.W1, ord.u0(ord.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = ord.u0(ord.ei, this.D0);
        }
        int u04 = ord.u0(ord.u8, this.D0);
        dv1 dv1Var = this.f;
        if (dv1Var != null && this.M1 != 2) {
            dv1Var.setTextColor(gr2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = ord.u0(ord.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (yg2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            krd krdVar3 = this.D0;
            int[][] iArr3 = je0.L;
            u03 = ord.u0(ord.b8, krdVar3);
        }
        if (zArr[0]) {
            i = ord.ja;
        } else {
            i = ord.v8;
        }
        int u05 = ord.u0(i, this.D0);
        p79 p79Var = this.r;
        if (p79Var != null && this.M1 != 2) {
            p79Var.setTextColor(gr2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        krd krdVar4 = this.D0;
        int[][] iArr4 = je0.L;
        int u06 = ord.u0(ord.j8[je0.d(j)], krdVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = je0.c(j2);
        if (u06 != c) {
            this.t0.g(gr2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(gr2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        v89 v89Var = this.x6;
        if (v89Var != null) {
            v89Var.invalidate();
        }
        if (a() > 0) {
            n79 n79Var = this.i0;
            if (n79Var != null) {
                n79Var.setProgressToStoriesInsets(this.W1);
            }
            q79 q79Var = this.y0;
            if (q79Var != null) {
                q79Var.setProgressToStoriesInsets(this.W1);
            }
            rb9 rb9Var = this.z0;
            if (rb9Var != null) {
                rb9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(yw5 yw5Var) {
        super.setParentLayout(yw5Var);
        x94 x94Var = this.b2;
        if (x94Var != null) {
            x94Var.h();
            this.b2 = null;
        }
        if (yw5Var != null && yw5Var.getParentActivity() != null) {
            this.b2 = new x94(yw5Var.getParentActivity().getWindow(), new b69(this, (byte) 0));
        }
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
            presentFragment(new hh9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (zfe.c(this.z2)) {
                w50.w(qo6.a0(null, null, 2131743191, dm3.s(this.h1)), x51.b0(this), 2131624012, 36);
            } else {
                showDialog(new x85(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            x99 x99Var = this.a6;
            if (x99Var != null) {
                float t2 = t2();
                if (x99Var.m != t2) {
                    x99Var.m = t2;
                    x99Var.b();
                }
            }
            int f = gr2.f(t2(), this.T5, ord.u0(ord.A6, this.D0));
            if (this.W5 != f) {
                this.W5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int l = this.Y5.l();
            if (this.c6 != l) {
                this.c6 = l;
                this.simpleActionBar.i0();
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
        seb sebVar = this.W;
        if (sebVar != null) {
            f4 = sebVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + kl4.z(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        qj9 qj9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(mfe.h(this.currentAccount).e()));
                if (b2 == null) {
                    b2 = mfe.h(this.currentAccount).f();
                }
                if (b2 != null) {
                    e06 e06Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e06Var.n(z, new zi6(this, (byte) 26), new ar8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    a69 a69Var = this.d0;
                    if (a69Var != null) {
                        x59 i = a69.i(14, a69Var.a);
                        if (i != null && (qj9Var = i.k) != null) {
                            qj9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    hod hodVar = this.Q2;
                    if (hodVar != null) {
                        hodVar.getImageView().d();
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
        a79 a79Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((a79Var = this.R) == null || !a79Var.u0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            u4b u4bVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(u4bVar, z3, z);
            u4b u4bVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(u4bVar2, z4, z);
            u4b u4bVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(u4bVar3, z5, z);
            a79 a79Var2 = this.R;
            if (a79Var2 != null && a79Var2.h != null && a79Var2.h0(a79Var2.getClosestTab()) && !this.R.u0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            u4b u4bVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(u4bVar4, z2, z7);
            a79 a79Var3 = this.R;
            if (a79Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (a79Var3.f2 != z10) {
                    a79Var3.f2 = z10;
                    a79Var3.B(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean v() {
        return this.w6;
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
            f3 = this.W.getVisibilityFactor() * an.M(3.0f);
        }
        return kl4.z(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = sw2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        vo5 vo5Var = new vo5(m);
        TLRPC.ChatFull chatFull = this.y2;
        vo5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            fv6 fv6Var = new fv6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                fv6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            vo5Var.N = fv6Var;
        }
        vo5Var.y = new b69(this, (byte) 9);
        presentFragment(vo5Var);
    }

    public final void v4() {
        TLRPC.User b2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (zfe.p(b2) != null) {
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
                i2 = 2131746184;
            } else {
                i2 = 2131746183;
            }
            c8Var2.setText(qo6.M0(i2, null));
            c8 c8Var3 = this.Z0;
            if (zfe.p(b2) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public final x83 w2() {
        x83 x83Var = this.N;
        if (x83Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(ord.u0(ord.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            x83 x83Var2 = new x83(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = x83Var2;
            return x83Var2;
        }
        return x83Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new nc(getParentActivity(), this.currentAccount, new d69(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            c79 c79Var = this.a;
            if (!c79Var.K) {
                return;
            }
            c79Var.post(new vc8((byte) 3, this, z));
        } else {
            n89 n89Var = new n89(this);
            n89Var.a = this.R2;
            n89Var.e(n89Var.b);
            ArrayList arrayList = n89Var.d;
            arrayList.clear();
            ArrayList arrayList2 = n89Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            n89Var.f = this.F4;
            n89Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            n89Var.e(n89Var.c);
            try {
                re8.a(n89Var, true).c(this.d);
            } catch (Exception e) {
                mk4.g(e, true);
                this.d.f();
            }
            int i = this.F6;
            if (i >= 0) {
                this.c.g1(i, this.G6 - this.a.getPaddingTop());
            }
            an.a4(this.a);
        }
    }

    @Override
    public final void x() {
        this.a.E0(0);
    }

    public final float x2() {
        wb2 r;
        i5b titleTextView;
        j22 j22Var = this.v5;
        if (j22Var != null && j22Var.r() != null && this.f != null && this.r != null && (titleTextView = (r = this.v5.r()).getTitleTextView()) != null && (r.getSubtitleTextView() instanceof i5b)) {
            i5b i5bVar = (i5b) r.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (ipe.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (ipe.c(i5bVar, A2, rectF)) {
                    return ((rectF.top + i5bVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
                i = an.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.J1;
            if (z && this.M1 == 2 && this.b0 != null) {
                this.f0.setAlpha(this.W1);
                this.f0.f(an.M(74.0f) + this.a.getMeasuredWidth(), k2() - an.M(74.0f));
                return;
            }
            if (z) {
                this.f0.setAlpha(this.W1);
            }
            float f = i2;
            float M = this.T1 + f + an.M(74.0f);
            float min = Math.min(k2(), M - f);
            this.f0.f(M - min, min - an.M(74.0f));
        }
    }

    public final float y2(int i) {
        View subtitleTextView;
        i5b i5bVar;
        j22 j22Var = this.v5;
        if (j22Var != null && !(j22Var instanceof rx1) && j22Var.r() != null) {
            wb2 r = this.v5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                i5bVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                i5bVar = this.r;
            }
            float textSize = i5bVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof i5b) && textSize > 0.0f) {
                return ((i5b) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void y3() {
        TLRPC.User b2;
        if (this.h1 != 0 && !i2() && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && !(b2 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!an.S1() && z) {
                    e38 notificationCenter = getNotificationCenter();
                    int i = e38.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                rx1 rx1Var = new rx1(bundle);
                q57 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.q1();
                rx1Var.ka = document;
                rx1Var.la = false;
                presentFragment(rx1Var, z);
                if (an.S1() && !this.M0) {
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
        j22 j22Var = this.v5;
        if (j22Var != null && ((!(j22Var instanceof rx1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            wb2 r = this.v5.r();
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
                if (ipe.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (ipe.c((View) view.getParent(), this.fragmentView, rectF)) {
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
                presentFragment(new rx1(bundle));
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
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (b2 != null && (userStatus = b2.status) != null && ((userStatus.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
            if (b2 != null) {
                if (b2.bot) {
                    i = -110;
                } else if (b2.self) {
                    i = 50000 + currentTime;
                } else {
                    TLRPC.UserStatus userStatus2 = b2.status;
                    if (userStatus2 != null) {
                        i = userStatus2.expires;
                    }
                }
                i2 = qz6.f(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = qz6.f(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new jq1(arrayList, (byte) 1))));
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (z && this.d != null && this.F4 > 0) {
            an.a4(this.a);
        }
        if (this.R != null && this.V4 != -1) {
            if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
                this.R.n1(this.G2, this.y2);
            }
        }
    }

    @Override
    public final void J() {
    }

    @Override
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
